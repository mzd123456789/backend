package com.agrofores.paltform.agroforestry.service.interfaces;

import com.agrofores.paltform.agroforestry.model.dto.UpdateGeneralInfosDto;
import com.agrofores.paltform.agroforestry.model.dto.request.*;
import com.agrofores.paltform.agroforestry.model.dto.response.AgroforestrySystemResponse;
import org.springframework.web.multipart.MultipartFile;


import java.util.List;
import java.util.UUID;

public interface AgroforestrySystemService {


    UUID create(AgroforestrySystemCreateRequest request,
                UUID userId,
                List<MultipartFile> files);



    AgroforestrySystemResponse getById(
            UUID systemId,
            UUID userId
    );


    List<AgroforestrySystemResponse> listByUser(
            UUID userId
    );

    List<AgroforestrySystemResponse> getAll();
    List<AgroforestrySystemResponse> getAllByUser(UUID userId);

//    void patch(
//            UUID systemId,
//            UUID userId,
//            AgroforestrySystemPatchRequest request
//    );

    void addTree(
            UUID systemId,
            UUID userId,
            TreeRequest request
    );

    void updateSystemGeneralInfos(
            UUID systemId,
            UUID userId,
            UpdateGeneralInfosDto  updateGeneralInfosDto
    );

    void updateTree(
            UUID systemId,
            UUID treeId,
            UUID userId,
            TreeRequest request
    );

    void deleteTree(
            UUID systemId,
            UUID treeId,
            UUID userId
    );

    void addAnnualCrop(
            UUID systemId,
            UUID userId,
            AnnualCropRequest request
    );

    void updateAnnualCrop(
            UUID systemId,
            UUID cropId,
            UUID userId,
            AnnualCropRequest request
    );

    void deleteAnnualCrop(
            UUID systemId,
            UUID cropId,
            UUID userId
    );


    void addLivestock(
            UUID systemId,
            UUID userId,
            LivestockRequest request
    );

    void updateLivestock(
            UUID systemId,
            UUID livestockId,
            UUID userId,
            LivestockRequest request
    );

    void deleteLivestock(
            UUID systemId,
            UUID livestockId,
            UUID userId
    );

    void upsertManagementPractice(
            UUID systemId,
            UUID userId,
            ManagementPracticeRequest request
    );

    void deleteSystem(
            UUID systemId,
            UUID userId
    );

    void submit(
            UUID systemId,
            UUID userId
    );
    void deleteImage(
            UUID systemId,
            UUID userId,
            Long imageId
    );
    void addImages(
            UUID systemId,
            List<MultipartFile> files,
            UUID userId
    );
    void approve(
            UUID systemId,
            UUID adminUserId
    );

    UUID duplicate(
            UUID systemId,
            UUID userId
    );

}

