package com.pmnato.fortus.equipment.controller;

import com.pmnato.fortus.shared.controller.BaseController;

import com.pmnato.fortus.equipment.dto.EquipmentDto;
import com.pmnato.fortus.equipment.service.EquipmentService;
import com.pmnato.fortus.equipment.service.request.EquipmentRequest;
import com.pmnato.fortus.shared.service.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.pmnato.fortus.shared.commons.constants.EntityRoutes.EQUIPMENT_ROUTE;
import static com.pmnato.fortus.shared.commons.constants.RestRoutes.*;

@RestController
@RequestMapping(EQUIPMENT_ROUTE)
public class EquipmentController extends BaseController<EquipmentDto, EquipmentRequest>
{
    public EquipmentController(EquipmentService service) { super(service); }

    @Override
    @GetMapping(ALL)
    public ResponseEntity<ApiResponse<List<EquipmentDto>>> getAll(){
        return super.getAll();
    }

    @Override
    @PostMapping(CREATE)
    public ResponseEntity<ApiResponse<Long>> create(@RequestBody EquipmentRequest request) {
        return super.create(request);
    }

    @Override
    @GetMapping(ID)
    public ResponseEntity<ApiResponse<EquipmentDto>> getById(@PathVariable long id) {
        return super.getById(id);
    }

    @Override
    @PutMapping(EDIT)
    public ResponseEntity<ApiResponse<EquipmentDto>> edit(@PathVariable Long id, @RequestBody EquipmentRequest request) {
        return super.edit(id, request);
    }

    @Override
    @DeleteMapping(DELETE)
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        return super.delete(id);
    }
}
