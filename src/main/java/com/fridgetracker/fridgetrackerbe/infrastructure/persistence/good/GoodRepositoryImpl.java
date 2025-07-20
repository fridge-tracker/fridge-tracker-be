package com.fridgetracker.fridgetrackerbe.infrastructure.persistence.good;

import com.fridgetracker.fridgetrackerbe.good.Good;
import com.fridgetracker.fridgetrackerbe.good.model.FindGoodsOverview;
import com.fridgetracker.fridgetrackerbe.good.model.GoodDTO;
import com.fridgetracker.fridgetrackerbe.good.port.GoodRepository;
import com.fridgetracker.fridgetrackerbe.shared.GoodStatusPresentation;
import com.fridgetracker.fridgetrackerbe.shared.PageDTO;
import com.fridgetracker.fridgetrackerbe.shared.Translator;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
@RequiredArgsConstructor(access = AccessLevel.PACKAGE)
public class GoodRepositoryImpl implements GoodRepository {
    private final GoodJpaRepository goodJpaRepository;
    private final Translator translator;
    private final GoodStatusPresentation goodStatusPresentation;
    private static final String SORT_BY_BEST_BEFORE_DATE = "bestBeforeDate";
    private static final String SORT_BY_TIME_STORED = "timeStored";

    @Override
    public Good save(Good good) {
        return  goodJpaRepository.save(good);
    }

    @Override
    public Optional<Good> findById(String id) {
        return goodJpaRepository.findById(id);
    }

    @Override
    public PageDTO<GoodDTO> findGoodsOverview(FindGoodsOverview command) {

        var goods = goodJpaRepository.findByUserId(command.userId(), pageRequest(command));
        var goodDTOs = goods.stream().map(good -> mapTo(good,command.currentDate())).toList();
        return new PageDTO<>(command.page(), command.size(), goods.getTotalPages(), goods.getTotalElements(), goodDTOs);
    }

    private PageRequest pageRequest(FindGoodsOverview command) {
        var sort = Sort.by(Sort.Direction.ASC, SORT_BY_BEST_BEFORE_DATE, SORT_BY_TIME_STORED);
        return PageRequest.of(command.page(), command.size(), sort);
    }

    private GoodDTO mapTo(Good good, LocalDate currentDate) {
        var status = good.getStatus(currentDate);
        var statusCode = goodStatusPresentation.getMessageCode(status);
        var translatedStatus = translator.toLocale(statusCode);
        return new GoodDTO(good.getId(), good.getName(), good.getDescription(), good.getTimeStored(), good.getBestBeforeDate(), translatedStatus);
    }

    @Override
    public void remove(String id) {
       goodJpaRepository.deleteById(id);
    }
}
