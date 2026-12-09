package dev.poom.promoguard.campaign;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/campaigns")

public class CampaignController {

    private final CampaignService service;

    public CampaignController(CampaignService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CampaignResponse create(@Valid @RequestBody CreateCampaignRequest request){
        Campaign c = service.create(request.code(), request.discountAmount(), request.totalBudget());
        return CampaignResponse.from(c);
    }

    @GetMapping("/{code}")
    public CampaignResponse get(@PathVariable String code){
        return CampaignResponse.from(service.get(code));
    }




}
