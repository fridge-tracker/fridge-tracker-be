package com.fridgetracker.fridgetrackerbe.good;

import com.fridgetracker.fridgetrackerbe.good.model.AddGood;
import com.fridgetracker.fridgetrackerbe.good.model.FindGoodsOverview;
import com.fridgetracker.fridgetrackerbe.good.model.GoodDTO;
import com.fridgetracker.fridgetrackerbe.good.model.UpdateGood;
import com.fridgetracker.fridgetrackerbe.good.port.GoodRepository;
import com.fridgetracker.fridgetrackerbe.shared.AuthenticationService;
import com.fridgetracker.fridgetrackerbe.shared.PageDTO;
import com.fridgetracker.fridgetrackerbe.shared.Translator;
import com.fridgetracker.fridgetrackerbe.shared.exception.ResourceNotFoundException;
import com.fridgetracker.fridgetrackerbe.user.port.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GoodServiceImpl implements GoodService{

    private final AuthenticationService authenticationService;
    private final GoodRepository goodRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public void addGood(AddGood command) {
        var currentUser = authenticationService.findCurrentUser();
        log.info("User with userId: {} is adding new good with command {}",currentUser.id(), command);
        var currentUserId = currentUser.id();
        var user = userRepository.findByReference(currentUserId);
        var good = Good.builder()
              .user(user)
              .name(command.name())
              .description(command.description())
              .bestBeforeDate(command.bestBeforeDate())
              .timeStored(command.timeStored())
              .build();
        goodRepository.save(good);
    }


    @Override
    @Transactional
    public void removeGood(String id) {
        log.info("User is removing good with userId: {}",id);
        goodRepository.remove(id);
    }

    @Override
    @Transactional
    public void updateGood(UpdateGood command) {
        log.info("Good with userId: {} is being updated with command {}", command.id(), command);
       goodRepository.findById(command.id()).ifPresentOrElse(
               good -> update(good, command),
               () -> {throw new ResourceNotFoundException(Translator.RESOURCE_NOT_FOUND);}
       );
    }


    private void update(Good good, UpdateGood command){
        good.setName(command.name());
        good.setDescription(command.description());
        good.setBestBeforeDate(command.bestBeforeDate());
        good.setTimeStored(command.timeStored());
    }

    @Override
    public PageDTO<GoodDTO> finGoodsOverview(FindGoodsOverview command) {
        var currentDate = LocalDate.now();
        var currentUser = authenticationService.findCurrentUser();
        var currentUserId = currentUser.id();
        command = command.withUserIdAndCurrentDate(currentUserId,currentDate);
        log.info("User with userId: {} is fetching his goods with command {} .", command.userId(), command);
        return goodRepository.findGoodsOverview(command);
    }
}
