package com.agrofores.paltform.agroforestry.mapper;

import com.agrofores.paltform.agroforestry.model.dto.request.*;
import com.agrofores.paltform.agroforestry.model.dto.response.*;
import com.agrofores.paltform.agroforestry.model.entity.*;
import com.agrofores.paltform.location.mapper.LocationMapper;
import com.agrofores.paltform.location.model.dto.LocationRequest;
import com.agrofores.paltform.location.model.entity.Location;
import org.mapstruct.*;

import java.util.Base64;
import java.util.List;

@Mapper(
        componentModel = "spring",
        nullValueMappingStrategy = NullValueMappingStrategy.RETURN_DEFAULT,
        uses = {LocationMapper.class}
)

public interface AgroforestrySystemMapper {

    // ================= CREATE MAPPING =================

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "systemCode", ignore = true)
    @Mapping(target = "status", constant = "DRAFT")
    @Mapping(target = "location", ignore = true) // set in service
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "createdAt", ignore = true)

    @Mapping(target = "investigator", source = "investigatorName")

    AgroforestrySystem toEntity(AgroforestrySystemCreateRequest request);


    // ================= CHILD ENTITIES =================

    Tree toEntity(TreeRequest request);
    AnnualCrop toEntity(AnnualCropRequest request);
    Livestock toEntity(LivestockRequest request);
    ManagementPractice toEntity(ManagementPracticeRequest request);

    List<Tree> toTreeEntities(List<TreeRequest> requests);
    List<AnnualCrop> toAnnualCropEntities(List<AnnualCropRequest> requests);
    List<Livestock> toLivestockEntities(List<LivestockRequest> requests);


    // ================= RESPONSE =================
    @Mapping( source= "investigator", target = "investigatorName")
    @Mapping(target = "images", expression = "java(mapImages(system.getImages()))")
    AgroforestrySystemResponse toResponse(AgroforestrySystem system);


    TreeResponse toResponse(Tree tree);
    AnnualCropResponse toResponse(AnnualCrop crop);
    LivestockResponse toResponse(Livestock livestock);
    ManagementPracticeResponse toResponse(ManagementPractice mp);

    default List<SystemImageResponse> mapImages(List<SystemImage> images) {
        if (images == null) return List.of();

        return images.stream().map(img -> {
            SystemImageResponse res = new SystemImageResponse();
            res.setId(img.getId());
            res.setContentType(img.getContentType());
            res.setData(Base64.getEncoder().encodeToString(img.getData()));
            return res;
        }).toList();
    }
}