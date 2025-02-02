package pdp.uz.debt_market.service;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.stereotype.Service;
import pdp.uz.debt_market.controller.market.dto.admin.MarketUserBindRequest;
import pdp.uz.debt_market.controller.user.dto.*;
import pdp.uz.debt_market.entity.*;
import pdp.uz.debt_market.entity.enums.DebtState;
import pdp.uz.debt_market.entity.enums.UserRole;
import pdp.uz.debt_market.exception.RecordNotFoundException;
import pdp.uz.debt_market.repository.*;

import java.io.IOException;
import java.util.*;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final MarketRepository marketRepository;
    private final RoleRepository roleRepository;
    private final ModelMapper modelMapper;
    private final DebtRepository debtRepository;
    private final DebtTraceRepository debtTraceRepository;

    public UserResponse createUser(UserRequest request) {
        UserEntity userEntity = modelMapper.map(request, UserEntity.class);
        if (request.getRoles().isEmpty()) {
            userEntity.setRoles(List.of(
                    roleRepository.findByRole(UserRole.USER).orElseThrow(
                            () -> new RecordNotFoundException("Role not found")
                    )
            ));
        } else {
            userEntity.setRoles(getRoles(request.getRoles()));
        }
        return modelMapper.map(userRepository.save(userEntity), UserResponse.class);
    }

    private List<RoleEntity> getRoles(List<UserRole> userRoles) {
        return userRoles.stream()
                .map(r -> roleRepository.findByRole(r).orElseThrow(
                                () -> new RecordNotFoundException("Role not found")
                        )
                ).toList();
    }

    public UserResponse getUserById(Integer userId) {
        Optional<UserEntity> byId = userRepository.findById(userId);
        return modelMapper.map(byId.get(), UserResponse.class);
    }

    public UserResponse loginUser(LoginRequest loginRequest) {
        Optional<UserEntity> byPhoneNumber = userRepository.findByPhoneNumber(loginRequest.getPhoneNumber());
        if (byPhoneNumber.isEmpty()) {
            throw new RecordNotFoundException("Phone number not found");
        }
        UserEntity userEntity = byPhoneNumber.get();
        if (!userEntity.getPassword().equals(loginRequest.getPassword())) {
            throw new RecordNotFoundException("Wrong password");
        }
        return modelMapper.map(userEntity, UserResponse.class);
    }

    public List<UserResponse> getMarketRoleUsers() {
        List<RoleEntity> allByRoleContains = roleRepository.findAllByRoleContains(new RoleEntity(30, UserRole.MARKET).getRole());
        return modelMapper.map(allByRoleContains, new TypeToken<List<UserResponse>>() {
        }.getType());
    }

    public UserResponse bindUserToMarket(MarketUserBindRequest request) {
        UserEntity userEntity = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RecordNotFoundException("user not found"));
        MarketEntity marketEntity = marketRepository.findById(request.getMarketId()).orElseThrow(
                () -> new RecordNotFoundException("market not found"));

        Set<MarketEntity> markets = userEntity.getMarkets();
        markets.add(marketEntity);
        return modelMapper.map(userRepository.save(userEntity), UserResponse.class);
    }

    public UserResponse uploadUserImage(Integer userId, AttachmetRequest request) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new RecordNotFoundException("User not found"));

        try {
            AttachmentContentEntity contentEntity = new AttachmentContentEntity();
            contentEntity.setId(UUID.randomUUID());
            contentEntity.setContent(request.getMultipartFile().getBytes());

            AttachmentEntity attachmentEntity = new AttachmentEntity();
            attachmentEntity.setId(UUID.randomUUID());
            attachmentEntity.setFileName(request.getMultipartFile().getOriginalFilename());
            attachmentEntity.setContentType(request.getMultipartFile().getContentType());
            attachmentEntity.setSize(request.getMultipartFile().getSize());
            attachmentEntity.setContentEntity(contentEntity);

            user.setAttachmentEntity(attachmentEntity);
            UserEntity userEntity = userRepository.save(user);
            return modelMapper.map(userEntity, UserResponse.class);
        } catch (IOException e) {
            throw new RecordNotFoundException("Failed to upload file");
        }
    }

    public DebtPerUserResponse withdraw(DebtWithdrawRequest request) {
        DebtorEntity debtorEntity = debtRepository.findById(request.getDebtId()).orElseThrow(() -> new RecordNotFoundException("Debt not found"));

        if (debtorEntity.getCurrentAmount() - request.getAmount() == 0) {
            debtorEntity.setDebtState(DebtState.COMPLETED);
        } else {
            debtorEntity.setDebtState(DebtState.PAID);
        }
        debtorEntity.setCurrentAmount(debtorEntity.getCurrentAmount() - request.getAmount());
        debtRepository.save(debtorEntity);
        savedDebtTrace(debtorEntity, request.getAmount());
        return modelMapper.map(debtorEntity, DebtPerUserResponse.class);
    }

    public void savedDebtTrace(DebtorEntity debtorEntity, double amount) {
        DebtorTraceEntity debtorTraceEntity = new DebtorTraceEntity();
        debtorTraceEntity.setDebtor(debtorEntity);
        debtorTraceEntity.setAmount(amount);
        debtTraceRepository.save(debtorTraceEntity);
    }

    public List<UserResponse> listAllUsers() {
        List<UserEntity> entityList = userRepository.findAll();
        List<UserResponse> userResponseList = new ArrayList<>();

        for (UserEntity userEntity : entityList) {
            UserResponse build = UserResponse.builder()
                    .id(userEntity.getId())
                    .phoneNumber(userEntity.getPhoneNumber())
                    .name(userEntity.getName())
                    .password(userEntity.getPassword())
                    .build();
            userResponseList.add(build);
        }
        return userResponseList;
    }
}
