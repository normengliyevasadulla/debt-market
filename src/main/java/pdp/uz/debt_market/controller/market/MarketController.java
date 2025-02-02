package pdp.uz.debt_market.controller.market;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import pdp.uz.debt_market.controller.market.dto.admin.MarketRequest;
import pdp.uz.debt_market.controller.market.dto.admin.MarketResponse;
import pdp.uz.debt_market.controller.market.dto.admin.MarketRoleToUserRequest;
import pdp.uz.debt_market.controller.market.dto.admin.MarketUserBindRequest;
import pdp.uz.debt_market.controller.market.dto.market.MarketDebtorResponse;
import pdp.uz.debt_market.controller.user.dto.UserResponse;
import pdp.uz.debt_market.service.MarketService;
import pdp.uz.debt_market.service.UserService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/market")
public class MarketController {
    private final MarketService marketService;
    private final UserService userService;

    @GetMapping("/list")
    public List<MarketResponse> list(){
       return marketService.getAllMarkets();
    }

    @PostMapping("/add")
    public MarketResponse addMarket(@RequestBody MarketRequest marketRequest){
        return marketService.addMarket(marketRequest);
    }

    @GetMapping("/{id}")
    public MarketResponse getMarketById(@PathVariable int id){
        return marketService.getMarketById(id);
    }

    @GetMapping("/{marketId}/debtors")
    public List<MarketDebtorResponse> getUserMarket(@PathVariable("marketId") Integer marketId) {
        System.out.println("Market ID: " + marketId);
        return marketService.getAllDebtorsByMarketId(marketId);
    }

    @PostMapping("/user/bind")
    public UserResponse userMarketBind(@RequestBody MarketUserBindRequest marketUserBindRequest) {
        return userService.bindUserToMarket(marketUserBindRequest);
    }

    @GetMapping("/users/market-role")
    public List<UserResponse> getUserRoles() {
        return userService.getMarketRoleUsers();
    }

    @PostMapping("/users/assign-market-role")
    public UserResponse assignUserToMarket(@RequestBody MarketRoleToUserRequest request) {
        return marketService.assignMarketToUser(request);
    }

}
