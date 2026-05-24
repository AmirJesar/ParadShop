package com.Codiiing.ParadShop.Service.CatServ;

import com.Codiiing.ParadShop.Repository.CatRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CatServ  {
    private final CatRepo categoryRepo;


}
