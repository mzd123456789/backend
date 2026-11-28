package com.agrofores.paltform.agroforestry.controller;

import com.agrofores.paltform.agroforestry.model.dto.UpdateGeneralInfosDto;
import com.agrofores.paltform.agroforestry.model.dto.request.*;
import com.agrofores.paltform.agroforestry.model.dto.response.AgroforestrySystemResponse;
import com.agrofores.paltform.agroforestry.service.interfaces.AgroforestrySystemService;
import com.agrofores.paltform.user.model.entity.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/agroforestry")
@RequiredArgsConstructor
public class AgroforestrySystemController {

    private final AgroforestrySystemService service;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<UUID> createSystem(
            @RequestPart("data") String data,
            @RequestPart(value = "images", required = false) List<MultipartFile> images
    ) throws Exception {

        AgroforestrySystemCreateRequest request =
                new ObjectMapper().readValue(data, AgroforestrySystemCreateRequest.class);
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        User userDetails =
                (User) authentication.getPrincipal();
        System.out.println(userDetails.getId());
        UUID id = service.create(request, userDetails.getId(), images);

        return ResponseEntity.ok(id);
    }

    @GetMapping("/{id}")
    public AgroforestrySystemResponse getById(
            @PathVariable UUID id
    ) {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        User userDetails =
                (User) authentication.getPrincipal();
        System.out.println(userDetails.getId());
        return service.getById(id, userDetails.getId());
    }

//    @GetMapping
//    public List<AgroforestrySystemResponse> listMySystems(
//            @AuthenticationPrincipal UserDetails user
//    ) {
//        return service.listByUser(extractUserId(user));
//    }
    @GetMapping
    public List<AgroforestrySystemResponse> getAllSystems(

    ) {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        assert authentication != null;
        User userDetails =
                (User) authentication.getPrincipal();
        assert userDetails != null;
        System.out.println(userDetails.getId());
        return service.getAllByUser(userDetails.getId());
    }

    @GetMapping("/user/{id}")
    public List<AgroforestrySystemResponse> getAllSystemsByUser(
            @PathVariable UUID id
    ) {
        return service.getAllByUser(id);
    }

    @PutMapping("/{id}/general")
    public void updateGeneralInfos(
            @PathVariable UUID id,
            @RequestBody UpdateGeneralInfosDto request
    ) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        User userDetails =
                (User) authentication.getPrincipal();
        System.out.println(userDetails.getId());
        service.updateSystemGeneralInfos(id, userDetails.getId(),request);
    }

    @PostMapping("/{id}/trees")
    public void addTree(
            @PathVariable UUID id,
            @RequestBody TreeRequest request
    ) {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        User userDetails =
                (User) authentication.getPrincipal();
        System.out.println(userDetails.getId());
        service.addTree(id, userDetails.getId(), request);
    }
    @PutMapping("/{id}/trees/{treeId}")
    public void updateTree(
            @PathVariable UUID id,
            @PathVariable UUID treeId,
            @RequestBody TreeRequest request
    ) {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        User userDetails =
                (User) authentication.getPrincipal();
        System.out.println(userDetails.getId());
        service.updateTree(id, treeId,userDetails.getId(), request);
    }

    @DeleteMapping("/{id}/trees/{treeId}")
    public void deleteTree(
            @PathVariable UUID id,
            @PathVariable UUID treeId
    ) {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        User userDetails =
                (User) authentication.getPrincipal();
        System.out.println(userDetails.getId());
        service.deleteTree(id, treeId, userDetails.getId());
    }


    @PostMapping("/{id}/annual-crops")
    public void addAnnualCrop(
            @PathVariable UUID id,
            @RequestBody AnnualCropRequest request
    ) {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        User userDetails =
                (User) authentication.getPrincipal();
        System.out.println(userDetails.getId());
        service.addAnnualCrop(id, userDetails.getId(), request);
    }

    @PutMapping("/{id}/annual-crops/{cropId}")
    public void updateAnnualCrop(
            @PathVariable UUID id,
            @PathVariable UUID cropId,
            @RequestBody AnnualCropRequest request
    ) {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        User userDetails =
                (User) authentication.getPrincipal();
        System.out.println(userDetails.getId());
        service.updateAnnualCrop(id, cropId, userDetails.getId(), request);
    }

    @DeleteMapping("/{id}/annual-crops/{cropId}")
    public void deleteAnnualCrop(
            @PathVariable UUID id,
            @PathVariable UUID cropId
    ) {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        User userDetails =
                (User) authentication.getPrincipal();
        System.out.println(userDetails.getId());
        service.deleteAnnualCrop(id, cropId, userDetails.getId());
    }

    @PostMapping("/{id}/livestock")
    public void addLivestock(
            @PathVariable UUID id,
            @RequestBody LivestockRequest request
    ) {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        User userDetails =
                (User) authentication.getPrincipal();
        System.out.println(userDetails.getId());
        service.addLivestock(id, userDetails.getId(), request);
    }
    @PutMapping("/{id}/livestock/{livestockId}")
    public void updateLivestock(
            @PathVariable UUID id,
            @PathVariable UUID livestockId,
            @RequestBody LivestockRequest request
    ) {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        User userDetails =
                (User) authentication.getPrincipal();
        System.out.println(userDetails.getId());
        service.updateLivestock(id, livestockId, userDetails.getId(), request);
    }

    @DeleteMapping("/{id}/livestock/{livestockId}")
    public void deleteLivestock(
            @PathVariable UUID id,
            @PathVariable UUID livestockId
    ) {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        User userDetails =
                (User) authentication.getPrincipal();
        System.out.println(userDetails.getId());
        service.deleteLivestock(id, livestockId, userDetails.getId());
    }

    @PutMapping("/{id}/management-practice")
    public void upsertManagementPractice(
            @PathVariable UUID id,
            @RequestBody ManagementPracticeRequest request
    ) {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        User userDetails =
                (User) authentication.getPrincipal();
        System.out.println(userDetails.getId());
        service.upsertManagementPractice(id, userDetails.getId(), request);
    }


    @DeleteMapping("/{id}")
    public void deleteSystem(
            @PathVariable UUID id
    ) {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        User userDetails =
                (User) authentication.getPrincipal();
        System.out.println(userDetails.getId());
        service.deleteSystem(id, userDetails.getId());
    }

    @PostMapping("/{id}/submit")
    public void submit(
            @PathVariable UUID id,
            @AuthenticationPrincipal UserDetails user
    ) {
        service.submit(id, extractUserId(user));
    }

    @PostMapping("/{id}/approve")
    public void approve(
            @PathVariable UUID id,
            @AuthenticationPrincipal UserDetails admin
    ) {
        service.approve(id, extractUserId(admin));
    }
    @DeleteMapping("/{id}/image/{imageID}")
    public void deleteImage( @PathVariable UUID id, @PathVariable Long imageID){
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        User userDetails =
                (User) authentication.getPrincipal();
        System.out.println(userDetails.getId());
        service.deleteImage(id,userDetails.getId(),imageID);

    }
    @PostMapping(
            value = "/{systemId}/images",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public void addSystemImages(
            @PathVariable UUID systemId,
            @RequestParam("images") List<MultipartFile> images
    ) {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        User userDetails =
                (User) authentication.getPrincipal();
        System.out.println(userDetails.getId());
        service.addImages(systemId,images,userDetails.getId());
    }
    @PostMapping("/{id}/duplicate")
    public UUID duplicate(
            @PathVariable UUID id,
            @AuthenticationPrincipal UserDetails user
    ) {
        return service.duplicate(id, extractUserId(user));
    }

    private UUID extractUserId(UserDetails userDetails) {
        System.out.println(userDetails);
        return UUID.fromString(userDetails.getUsername());
    }

}
