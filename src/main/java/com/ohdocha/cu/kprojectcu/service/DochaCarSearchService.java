package com.ohdocha.cu.kprojectcu.service;

import com.ohdocha.cu.kprojectcu.domain.DochaCarInfoDto;
import com.ohdocha.cu.kprojectcu.domain.DochaCarSearchPaymentDetailDto;
import com.ohdocha.cu.kprojectcu.domain.DochaPaymentResultDto;
import com.ohdocha.cu.kprojectcu.util.DochaMap;

import java.util.List;


public interface DochaCarSearchService {

    //결제전 차량정보 상세
    List<DochaCarSearchPaymentDetailDto> selectCarSearchDetail(DochaMap paramMap);

    List<DochaCarInfoDto> selectTargetCarList(DochaMap paramMap);

    DochaPaymentResultDto selectPaymentSuccessDetail(DochaMap param);

    int updateCdtCarInfo(DochaMap param);
    
    //결제페이지 차량 상세정보
    DochaCarInfoDto selectTargetCar(DochaMap param);
}

