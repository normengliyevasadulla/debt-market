package pdp.uz.debt_market.service;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.stereotype.Service;
import pdp.uz.debt_market.controller.market.dto.market.DebtorCreateRequest;
import pdp.uz.debt_market.controller.market.dto.market.DebtorResponse;
import pdp.uz.debt_market.controller.user.dto.DebtPerUserResponse;
import pdp.uz.debt_market.controller.user.dto.UserDebtResponse;
import pdp.uz.debt_market.entity.DebtorEntity;
import pdp.uz.debt_market.entity.MarketEntity;
import pdp.uz.debt_market.entity.UserEntity;
import pdp.uz.debt_market.entity.enums.DebtState;
import pdp.uz.debt_market.exception.RecordNotFoundException;
import pdp.uz.debt_market.repository.DebtRepository;
import pdp.uz.debt_market.repository.MarketRepository;
import pdp.uz.debt_market.repository.UserRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DebtorService {
    private final DebtRepository debtRepository;
    private final UserRepository userRepository;
    private final MarketRepository marketRepository;
    private final ModelMapper modelMapper;

    public DebtorResponse createDebtor(DebtorCreateRequest debtorCreateRequest) {
        UserEntity userEntity = userRepository.findById(debtorCreateRequest.getUserId()).orElseThrow(() -> new RecordNotFoundException("User Not Found"));
        MarketEntity marketEntity = marketRepository.findById(debtorCreateRequest.getMarketId()).orElseThrow(() -> new RecordNotFoundException("Market Not Found"));
        DebtorEntity build = DebtorEntity.builder()
                .user(userEntity)
                .market(marketEntity)
                .currentAmount(debtorCreateRequest.getAmount())
                .takenAmount(debtorCreateRequest.getAmount())
                .debtState(DebtState.TAKEN)
                .build();
        DebtorEntity save = debtRepository.save(build);
        return modelMapper.map(save, DebtorResponse.class);
    }

    public List<UserDebtResponse> getUserDebtors(Integer id) {
        List<DebtorEntity> userDebts = debtRepository.findAllDebtorsByUser_id(id);

        return userDebts.stream()
                .collect(Collectors.groupingBy(
                        DebtorEntity::getMarket,
                        Collectors.mapping(debtor -> new DebtPerUserResponse(
                                debtor.getId(),
                                debtor.getTakenAmount(),
                                debtor.getCurrentAmount(),
                                debtor.getDebtState()), Collectors.toList())))
                .entrySet().stream()
                .map(entry -> {
                    MarketEntity marketEntity = entry.getKey();
                    List<DebtPerUserResponse> marketDebtors = entry.getValue();

                    double totalTakenAmount = marketDebtors.stream()
                            .mapToDouble(DebtPerUserResponse::getTakenAmount)
                            .sum();

                    double totalCurrentAmount = marketDebtors.stream()
                            .mapToDouble(DebtPerUserResponse::getCurrentAmount)
                            .sum();

                    UserDebtResponse response = new UserDebtResponse();
                    response.setMarketId(marketEntity.getId());
                    response.setMarketName(marketEntity.getName());
                    response.setDebts(marketDebtors);
                    response.setTotalTakenAmount(totalTakenAmount);
                    response.setTotalCurrentAmount(totalCurrentAmount);

                    return response;
                })
                .collect(Collectors.toList());
    }

    public List<DebtPerUserResponse> getMarketDebtors(Integer userId, Integer marketId) {
        List<DebtorEntity> allDebtorsByUserIdAndMarketId = debtRepository.findAllDebtorsByUser_idAndMarket_id(userId, marketId);
        return modelMapper.map(allDebtorsByUserIdAndMarketId, new TypeToken<List<DebtPerUserResponse>>(){}.getType());
    }

}
