package com.agrofores.paltform.agroforestry.service;

import com.agrofores.paltform.agroforestry.mapper.AgroforestrySystemMapper;
import com.agrofores.paltform.agroforestry.model.dto.UpdateGeneralInfosDto;
import com.agrofores.paltform.agroforestry.model.dto.request.*;
import com.agrofores.paltform.agroforestry.model.dto.response.AgroforestrySystemResponse;
import com.agrofores.paltform.agroforestry.model.entity.*;
import com.agrofores.paltform.agroforestry.repository.*;
import com.agrofores.paltform.agroforestry.service.interfaces.AgroforestrySystemService;
import com.agrofores.paltform.agroforestry.service.SystemCodeGeneratorService;
import com.agrofores.paltform.audit.annotation.Auditable;
import com.agrofores.paltform.audit.model.entity.AuditAction;
import com.agrofores.paltform.audit.model.entity.AuditModule;
import com.agrofores.paltform.common.exception.NotFoundException;
import com.agrofores.paltform.location.mapper.LocationMapper;
import com.agrofores.paltform.location.model.dto.LocationResponse;
import com.agrofores.paltform.location.model.entity.Country;
import com.agrofores.paltform.location.model.entity.Location;
import com.agrofores.paltform.location.repository.CountryRepository;
import com.agrofores.paltform.location.repository.LocationRepository;
import com.agrofores.paltform.user.model.data.UserRole;
import com.agrofores.paltform.user.model.entity.User;
import com.agrofores.paltform.user.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class AgroforestrySystemServiceImpl implements AgroforestrySystemService {

    private final AgroforestrySystemRepository systemRepo;
    private final UserRepository userRepo;
    private final LocationRepository locationRepo;
    private final SystemImageRepository systemImageRepo;
    private final CountryRepository countryRepo;
    private final CountryRepository countryRepository;
    private final LocationMapper locationMapper;

    private final PracticeRepository practiceRepo;
    private final AdvantageRepository advantageRepo;
    private final MainFunctionRepository functionRepo;

    private final AgroforestrySystemMapper mapper;
    private final SystemCodeGeneratorService codeGenerator;

    @Override
    @Transactional
    @Auditable(
            action = AuditAction.CREATE,
            module = AuditModule.AGROFORESTRY,
            description = "Create new agroforestry system"
    )
    public UUID create(AgroforestrySystemCreateRequest request,
                       UUID userId,
                       List<MultipartFile> files) {
        //User

        User user = userRepo.findById(userId).orElseThrow(() -> new NotFoundException("Location not found"));

        // ================== VALIDATE LOCATION ==================
        Location location = locationRepo.findById(request.getLocationId())
                .orElseThrow(() -> new NotFoundException("Location not found"));

        // ================== MAP ENTITY ==================
        AgroforestrySystem system = mapper.toEntity(request);
        system.setLocation(location);

        // ================== GENERATE SYSTEM CODE ==================
        String countryCode = location.getCountry()
                .getCode()
                .toUpperCase();

        system.setSystemCode(codeGenerator.generate(countryCode));
        // ================== GENERATE SYSTEM ORIGIN ==================
            if(Objects.equals(request.getOriginOther(), "Other")){
                system.setSystemOrigin(request.getOriginOther());
            }else {
                system.setSystemOrigin(request.getOrigin());
            }
        // ================== GENERATE SYSTEM TYPE ==================
        if(Objects.equals(request.getSystemType(), "Other")){
            system.setSystemOrigin(request.getSystemTypeOther());
        }else {
            system.setSystemOrigin(request.getSystemType());
        }
        // ================== FIX CHILD RELATIONS ==================
        if (system.getTrees() != null) {
            system.getTrees().forEach(tree -> tree.setSystem(system));
        }

        if (system.getAnnualCrops() != null) {
            system.getAnnualCrops().forEach(crop -> crop.setSystem(system));
        }

        if (system.getLivestock() != null) {
            system.getLivestock().forEach(l -> l.setSystem(system));
        }

        // ================== MANAGEMENT PRACTICE ==================
        ManagementPractice managementPractice = new ManagementPractice();
        managementPractice.setSystem(system);

        managementPractice.setIrrigationType(
                Objects.equals(request.getIrrigation(), "Other")
                        ? request.getIrrigationOther()
                        : request.getIrrigation()
        );

        managementPractice.setPesticideUse(request.getPesticideUse());

        List<String> treeMaintenance = new ArrayList<>();

        if (request.getTreeMaintenance() != null) {
            treeMaintenance.addAll(request.getTreeMaintenance());

            if (treeMaintenance.contains("Other")
                    && request.getTreeMaintenanceOther() != null) {

                treeMaintenance.remove("Other");
                treeMaintenance.add(request.getTreeMaintenanceOther());
            }
        }

        managementPractice.setTreeMaintenance(treeMaintenance);

        managementPractice.setSoilTillage(
                Objects.equals(request.getSoilTillage(), "Other")
                        ? request.getSoilTillageOther()
                        : request.getSoilTillage()
        );

        managementPractice.setFertilizationType(
                Objects.equals(request.getFertilization(), "Other")
                        ? request.getFertilizationOther()
                        : request.getFertilization()
        );

        system.setManagementPractice(managementPractice);

        // ================== IMAGES ==================
        if (files != null && !files.isEmpty()) {

            for (MultipartFile file : files) {

                try {
                    if (!file.getContentType().startsWith("image/")) {
                        throw new RuntimeException("Invalid file type");
                    }

                    if (file.getSize() > 5_000_000) {
                        throw new RuntimeException("Image too large");
                    }

                    SystemImage image = new SystemImage();
                    image.setData(file.getBytes());
                    image.setContentType(file.getContentType());

                    system.addImage(image);

                } catch (IOException e) {
                    throw new RuntimeException("Failed to process image", e);
                }
            }
        }

        AgroforestrySystem saved = systemRepo.save(system);
        saved.setUser(user);
        return saved.getId();
    }

    @Override
    @Transactional(readOnly = true)
    @Auditable(
            action = AuditAction.VIEW,
            module = AuditModule.AGROFORESTRY,
            description = "Get System by ID"
    )
    public AgroforestrySystemResponse getById(UUID systemId, UUID userId) {

        AgroforestrySystem system = systemRepo.findById(systemId).orElseThrow(() -> new NotFoundException("Agroforest System not found"));
        User user = userRepo.findById(userId).orElseThrow(() -> new NotFoundException("User not found"));
        AgroforestrySystemResponse response = mapper.toResponse(system);

        boolean isOwner =
                user.getUserRole() == UserRole.ADMIN || system.getUser().getId() == user.getId() ;
        response.setIsOwner(isOwner);
        return response;
    }

    @Override
    @Transactional(readOnly = true)
    public List<AgroforestrySystemResponse> listByUser(UUID userId) {
        return systemRepo.findAll().stream()
                .filter(s -> s.getUser().getId().equals(userId))
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public List<AgroforestrySystemResponse> getAll() {
        List<AgroforestrySystemResponse> responses = systemRepo.findAllWithLocation().stream()
                .map(mapper::toResponse)
                .toList();
        return responses;
    }

    @Override
    public List<AgroforestrySystemResponse> getAllByUser(UUID userId) {
        System.out.println(userId);
        User user = userRepo.findById(userId).orElseThrow(() -> new NotFoundException("User not found"));
        List<AgroforestrySystemResponse> responses = new ArrayList<>();


        responses = systemRepo.findAllWithLocation().stream()
                .map(system -> {
                    var response = mapper.toResponse(system);

                    boolean isOwner =
                            user.getUserRole() == UserRole.ADMIN || system.getUser().getId() == user.getId() ;
                    response.setIsOwner(isOwner);
                    return response;
                })
                .toList();

        return responses;
    }

    @Override
    @Auditable(
            action = AuditAction.CREATE,
            module = AuditModule.TREE,
            description = "Create new agroforestry system Tree"
    )
    public void addTree(UUID systemId, UUID userId, TreeRequest request) {
        AgroforestrySystem system = getOwnedSystem(systemId, userId);
        Tree tree = mapper.toEntity(request);
        tree.setSystem(system);
        system.getTrees().add(tree);
    }

    @Override
    @Auditable(
            action = AuditAction.UPDATE,
            module = AuditModule.AGROFORESTRY,
            description = "Update agroforestry system"
    )
    public void updateSystemGeneralInfos(UUID systemId,UUID userId, UpdateGeneralInfosDto updateGeneralInfosDto) {
        System.out.println("Admin user already exists.");
        AgroforestrySystem system = getOwnedSystem(systemId,userId);
        if(updateGeneralInfosDto.getFarmName() != null){
            system.setFarmName(updateGeneralInfosDto.getFarmName());
        }
        if(updateGeneralInfosDto.getInvestigatorName() != null){
            system.setInvestigator(updateGeneralInfosDto.getInvestigatorName());
        }
        if(updateGeneralInfosDto.getOrigin() != null){
            if(Objects.equals(updateGeneralInfosDto.getOriginOther(), "Other")){
                system.setSystemOrigin(updateGeneralInfosDto.getOriginOther());
            }else {
                system.setSystemOrigin(updateGeneralInfosDto.getOrigin());
            }

        }
        if(updateGeneralInfosDto.getSystemType() != null){
            if(Objects.equals(updateGeneralInfosDto.getSystemType(), "Other")){
                system.setSystemType(updateGeneralInfosDto.getSystemTypeOther());
            }else {
                system.setSystemType(updateGeneralInfosDto.getSystemType());
            }
        }
        if(updateGeneralInfosDto.getReplicationInterest() != null){
            system.setReplicationInterest(updateGeneralInfosDto.getReplicationInterest());
        }
        if(updateGeneralInfosDto.getSustainabilityLevel() != null){
            system.setSustainabilityLevel(updateGeneralInfosDto.getSustainabilityLevel());
        }
        if(updateGeneralInfosDto.getIsNew() != null){
            system.setIsNew(Boolean.parseBoolean(updateGeneralInfosDto.getIsNew()));
        }
        if(updateGeneralInfosDto.getTraditionalPractices() != null){
            system.setTraditionalPractices(updateGeneralInfosDto.getTraditionalPractices());
        }
        if(updateGeneralInfosDto.getInnovations() != null){
            system.setInnovations(updateGeneralInfosDto.getInnovations());
        }
        if(updateGeneralInfosDto.getMainFunctions() != null){
            system.setMainFunctions(updateGeneralInfosDto.getMainFunctions());
        }

    }

    @Override
    @Auditable(
            action = AuditAction.UPDATE,
            module = AuditModule.TREE,
            description = "Update agroforestry system tree"
    )
    public void updateTree(UUID systemId, UUID treeId, UUID userId, TreeRequest request) {
        AgroforestrySystem system = getOwnedSystem(systemId, userId);

        Tree tree = system.getTrees().stream()
                .filter(t -> t.getId().equals(treeId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Tree not found"));

        tree.setSpecies(request.getSpecies());
        tree.setVarieties(request.getVarieties());
        tree.setNumberOfTrees(request.getNumberOfTrees());
        tree.setTreeAge(request.getTreeAge());
        tree.setSurfaceHa(request.getSurfaceHa());
        tree.setAverageYield(request.getAverageYield());
        tree.setImportanceUse(request.getImportanceUse());
    }

    @Override
    @Auditable(
            action = AuditAction.DELETE,
            module = AuditModule.AGROFORESTRY,
            description = "Delete agroforestry system Tree"
    )
    public void deleteTree(UUID systemId, UUID treeId, UUID userId) {
        AgroforestrySystem system = getOwnedSystem(systemId, userId);
        system.getTrees().removeIf(t -> t.getId().equals(treeId));
    }

    @Override
    @Auditable(
            action = AuditAction.CREATE,
            module = AuditModule.ANNUL_CROP,
            description = "Create new agroforestry system Annul Crop"
    )
    public void addAnnualCrop(UUID systemId, UUID userId, AnnualCropRequest request) {
        AgroforestrySystem system = getOwnedSystem(systemId, userId);
        AnnualCrop crop = mapper.toEntity(request);
        crop.setSystem(system);
        system.getAnnualCrops().add(crop);
    }

    @Override
    @Auditable(
            action = AuditAction.UPDATE,
            module = AuditModule.ANNUL_CROP,
            description = "Update agroforestry system Annul Crop"
    )
    public void updateAnnualCrop(UUID systemId, UUID cropId, UUID userId, AnnualCropRequest request) {
        AgroforestrySystem system = getOwnedSystem(systemId, userId);

        AnnualCrop crop = system.getAnnualCrops().stream()
                .filter(c -> c.getId().equals(cropId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Crop not found"));

        crop.setSpecies(request.getSpecies());
        crop.setVariety(request.getVariety());
        crop.setSurfaceHa(request.getSurfaceHa());
        crop.setSowingDate(request.getSowingDate());
        crop.setHarvestDate(request.getHarvestDate());
        crop.setAverageYield(request.getAverageYield());
        crop.setImportance(request.getImportance());
    }

    @Override
    @Auditable(
            action = AuditAction.DELETE,
            module = AuditModule.ANNUL_CROP,
            description = "Delete agroforestry system Annul Crop "
    )
    public void deleteAnnualCrop(UUID systemId, UUID cropId, UUID userId) {
        AgroforestrySystem system = getOwnedSystem(systemId, userId);
        system.getAnnualCrops().removeIf(c -> c.getId().equals(cropId));
    }


    @Override
    @Auditable(
            action = AuditAction.CREATE,
            module = AuditModule.LIVE_STOCK,
            description = "Add livestock to agroforestry system"
    )
    public void addLivestock(UUID systemId, UUID userId, LivestockRequest request) {
        AgroforestrySystem system = getOwnedSystem(systemId, userId);
        Livestock l = mapper.toEntity(request);
        l.setSystem(system);
        system.getLivestock().add(l);
    }

    @Override
    @Auditable(
            action = AuditAction.UPDATE,
            module = AuditModule.LIVE_STOCK,
            description = "Update livestock in agroforestry system"
    )
    public void updateLivestock(UUID systemId, UUID livestockId, UUID userId, LivestockRequest request) {
        AgroforestrySystem system = getOwnedSystem(systemId, userId);

        Livestock l = system.getLivestock().stream()
                .filter(x -> x.getId().equals(livestockId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Livestock not found"));

        l.setSpecies(request.getSpecies());
        l.setRaces(request.getRaces());
        l.setNumber(request.getNumber());
        l.setImportance(request.getImportance());
    }

    @Override
    @Auditable(
            action = AuditAction.DELETE,
            module = AuditModule.LIVE_STOCK,
            description = "Delete livestock from agroforestry system"
    )
    public void deleteLivestock(UUID systemId, UUID livestockId, UUID userId) {
        AgroforestrySystem system = getOwnedSystem(systemId, userId);
        system.getLivestock().removeIf(l -> l.getId().equals(livestockId));
    }

    @Override
    public void upsertManagementPractice(UUID systemId, UUID userId, ManagementPracticeRequest request) {

        AgroforestrySystem system = getOwnedSystem(systemId, userId);

        if (system.getManagementPractice() == null) {
            ManagementPractice mp = mapper.toEntity(request);
            mp.setSystem(system);
            system.setManagementPractice(mp);
        } else {
            ManagementPractice mp = system.getManagementPractice();
            mp.setIrrigationType(request.getIrrigationType());
            mp.setFertilizationType(request.getFertilizationType());
            mp.setSoilTillage(request.getSoilTillage());
            mp.setPesticideUse(request.getPesticideUse());
            mp.setTreeMaintenance(request.getTreeMaintenance());
        }
    }

    @Override @Auditable(
            action = AuditAction.DELETE,
            module = AuditModule.AGROFORESTRY,
            description = "Delete agroforestry system"
    )
    public void deleteSystem(UUID systemId, UUID userId) {
        AgroforestrySystem system = systemRepo.findById(systemId).orElseThrow(() -> new NotFoundException("System not found"));
        systemRepo.delete(system);
    }

    @Override
    public void submit(UUID systemId, UUID userId) {
        AgroforestrySystem system = getOwnedSystem(systemId, userId);
        system.setStatus(SystemStatus.SUBMITTED);
    }

    @Override
    @Auditable(
            action = AuditAction.DELETE,
            module = AuditModule.IMAGE,
            description = "Delete image of agroforestry system"
    )
    public void deleteImage(UUID systemId, UUID userId, Long imageId) {
        AgroforestrySystem system = getOwnedSystem(systemId, userId);

        SystemImage image = systemImageRepo
                .findByIdAndSystem_Id(imageId, system.getId())
                .orElseThrow(() ->
                        new NotFoundException(
                                "Image not found in this system"
                        )
                );

        systemImageRepo.delete(image);
    }

    @Override
    @Auditable(
            action = AuditAction.CREATE,
            module = AuditModule.IMAGE,
            description = "Create new image to agroforestry system"
    )
    public void addImages(UUID systemId, List<MultipartFile> files, UUID userId) {
        AgroforestrySystem system = getOwnedSystem(systemId, userId);

            if (files != null && !files.isEmpty()) {

            for (MultipartFile file : files) {

                try {
                    if (!file.getContentType().startsWith("image/")) {
                        throw new RuntimeException("Invalid file type");
                    }

                    if (file.getSize() > 5_000_000) {
                        throw new RuntimeException("Image too large");
                    }

                    SystemImage image = new SystemImage();
                    image.setData(file.getBytes());
                    image.setContentType(file.getContentType());

                    system.addImage(image);

                } catch (IOException e) {
                    throw new RuntimeException("Failed to process image", e);
                }
            }
        }

    }

    @Override
    public void approve(UUID systemId, UUID adminUserId) {
        AgroforestrySystem system = systemRepo.findById(systemId)
                .orElseThrow(() -> new RuntimeException("System not found"));
        system.setStatus(SystemStatus.VALIDATED);
    }

    @Override
    public UUID duplicate(UUID systemId, UUID userId) {

        AgroforestrySystem original = getOwnedSystem(systemId, userId);

        AgroforestrySystem copy = new AgroforestrySystem();
        copy.setUser(original.getUser());
        copy.setStatus(SystemStatus.DRAFT);

        copy.setSystemType(original.getSystemType());
        copy.setSystemOrigin(original.getSystemOrigin());
        copy.setSpatialStructure(original.getSpatialStructure());
        copy.setSustainabilityLevel(original.getSustainabilityLevel());
        copy.setReplicationInterest(original.getReplicationInterest());

        Location Location = original.getLocation();

        copy.setLocation(Location);

        String countryCode = Location.getCountry().getCode().toUpperCase();
        copy.setSystemCode(codeGenerator.generate(countryCode));

        systemRepo.save(copy);
        return copy.getId();
    }

    private AgroforestrySystem getOwnedSystem(UUID systemId, UUID userId) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        AgroforestrySystem system = systemRepo.findById(systemId)
                .orElseThrow(() -> new EntityNotFoundException("System not found"));

        if (user.getUserRole() == UserRole.ADMIN) {
            return system;
        }

        if (!system.getUser().getId().equals(userId)) {
            throw new AccessDeniedException("Access denied");
        }

        return system;
    }
}
