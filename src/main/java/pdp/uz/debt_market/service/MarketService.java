package pdp.uz.debt_market.service;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import pdp.uz.debt_market.controller.market.dto.admin.MarketRequest;
import pdp.uz.debt_market.controller.market.dto.admin.MarketResponse;
import pdp.uz.debt_market.controller.market.dto.admin.MarketRoleToUserRequest;
import pdp.uz.debt_market.controller.market.dto.market.MarketDebtorResponse;
import pdp.uz.debt_market.controller.user.dto.DebtPerUserResponse;
import pdp.uz.debt_market.controller.user.dto.UserResponse;
import pdp.uz.debt_market.entity.DebtorEntity;
import pdp.uz.debt_market.entity.MarketEntity;
import pdp.uz.debt_market.entity.RoleEntity;
import pdp.uz.debt_market.entity.UserEntity;
import pdp.uz.debt_market.entity.enums.UserRole;
import pdp.uz.debt_market.exception.RecordNotFoundException;
import pdp.uz.debt_market.repository.DebtRepository;
import pdp.uz.debt_market.repository.MarketRepository;
import pdp.uz.debt_market.repository.RoleRepository;
import pdp.uz.debt_market.repository.UserRepository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MarketService {
    private final MarketRepository marketRepository;
    private final ModelMapper modelMapper;
    private final DebtRepository debtRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public MarketResponse addMarket(MarketRequest marketRequest) {
        MarketEntity map = modelMapper.map(marketRequest, MarketEntity.class);
        MarketEntity save = marketRepository.save(map);
        return modelMapper.map(save, MarketResponse.class);
    }

    public List<MarketResponse> getAllMarkets() {
        List<MarketEntity> marketEntities = marketRepository.findAll();
        List<MarketResponse> marketResponses = new ArrayList<>();
        for (MarketEntity marketEntity : marketEntities) {
            marketResponses.add(modelMapper.map(marketEntity, MarketResponse.class));
        }
        return marketResponses;
    }

    public MarketResponse getMarketById(Integer id) {
        MarketEntity marketEntity = marketRepository.findById(id).orElseThrow(()->new RuntimeException("Market not found"));
        return modelMapper.map(marketEntity, MarketResponse.class);
    }

    public List<MarketDebtorResponse> getAllDebtorsByMarketId(Integer marketId) {
        List<DebtorEntity> userDebts = debtRepository.findAllDebtorsByMarket_Id(marketId);

        return
                userDebts.stream()
                        .collect(Collectors.groupingBy(
                                DebtorEntity::getUser,
                                Collectors.mapping((d) -> new DebtPerUserResponse(d.getId(), d.getTakenAmount(), d.getCurrentAmount(), d.getDebtState()), Collectors.toList())
                        ))
                        .entrySet().stream()
                        .map(entry -> {
                            UserEntity userEntity = entry.getKey();

                            double totalCurrentAmount = entry.getValue().stream().mapToDouble(DebtPerUserResponse::getCurrentAmount).sum();
                            double totalTakenAmount = entry.getValue().stream().mapToDouble(DebtPerUserResponse::getTakenAmount).sum();

                            MarketDebtorResponse marketDebtorResponse = new MarketDebtorResponse();
                            marketDebtorResponse.setCurrentAmount(totalCurrentAmount);
                            marketDebtorResponse.setTakenAmount(totalTakenAmount);
                            marketDebtorResponse.setId(userEntity.getId());
                            marketDebtorResponse.setName(userEntity.getName());
                            marketDebtorResponse.setPhoneNumber(userEntity.getPhoneNumber());
                            marketDebtorResponse.setDebts(entry.getValue());

                            return marketDebtorResponse;
                        }).sorted(Comparator.comparing(MarketDebtorResponse::getCurrentAmount).reversed()).collect(Collectors.toList());
    }

    public UserResponse assignMarketToUser(MarketRoleToUserRequest marketRoleToUserRequest) {
        UserEntity userEntity = userRepository.findById(marketRoleToUserRequest.getUserId())
                .orElseThrow(() -> new RecordNotFoundException("User not found"));
        MarketEntity marketEntity = marketRepository.findById(marketRoleToUserRequest.getMarketId())
                .orElseThrow(() -> new RecordNotFoundException("Market not found"));

        boolean hasUserRole = userEntity.getRoles().stream()
                .anyMatch(role -> role.getRole().equals(UserRole.USER));
        if (!hasUserRole) {
            throw new RecordNotFoundException("User must have USER role");
        }

        RoleEntity marketRole = roleRepository.findByRole(UserRole.MARKET)
                .orElseThrow(() -> new RecordNotFoundException("Role not found"));

        boolean hasMarketRole = userEntity.getRoles().stream()
                .anyMatch(role -> role.getRole().equals(UserRole.MARKET));
        if (!hasMarketRole) {
            userEntity.getRoles().add(marketRole);
        }

        Set<MarketEntity> markets = userEntity.getMarkets();
        markets.add(marketEntity);
        userEntity.setMarkets(markets);

        UserEntity entity = userRepository.save(userEntity);

        return modelMapper.map(entity, UserResponse.class);
    }

}
