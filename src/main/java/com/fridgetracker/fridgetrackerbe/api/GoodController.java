package com.fridgetracker.fridgetrackerbe.api;

import com.fridgetracker.fridgetrackerbe.api.mapper.AddGoodMapper;
import com.fridgetracker.fridgetrackerbe.api.mapper.UpdateGoodMapper;
import com.fridgetracker.fridgetrackerbe.api.request.GoodRequest;
import com.fridgetracker.fridgetrackerbe.good.GoodService;
import com.fridgetracker.fridgetrackerbe.good.model.FindGoodsOverview;
import com.fridgetracker.fridgetrackerbe.good.model.GoodDTO;
import com.fridgetracker.fridgetrackerbe.shared.PageDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping(path = "/v1/goods")
@RequiredArgsConstructor
@Validated
public class GoodController {
    private final GoodService goodService;
    private final AddGoodMapper addMapper;
    private final UpdateGoodMapper updateMapper;

    @PostMapping
    public ResponseEntity<Void> addGood( @Valid @RequestBody GoodRequest request) {
        var command = addMapper.map(request);
        goodService.addGood(command);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateGood(@Valid @RequestBody GoodRequest request, @PathVariable String id) {
        var command = updateMapper.map(request, id);
        goodService.updateGood(command);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeGood(@PathVariable String id) {
        goodService.removeGood(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<PageDTO<GoodDTO>> findGoodsOverview(
            @RequestParam(value = "page", defaultValue = "0") @Min(
                    value = 0,
                    message = "{jakarta.validation.constraints.Min.message.page}"
            ) Integer page,
            @RequestParam(value = "size", defaultValue = "5")
            @Min(
                    value = 1,
                    message = "{jakarta.validation.constraints.Min.message.size}"
            )
            @Max(
                    value = 50,
                    message = "{jakarta.validation.constraints.Max.message.size}"
            ) Integer size
    ) {

        var command = FindGoodsOverview
                .builder()
                .page(page)
                .size(size)
                .build();
        var result = goodService.finGoodsOverview(command);
        return ResponseEntity.ok().body(result);
    }
}
