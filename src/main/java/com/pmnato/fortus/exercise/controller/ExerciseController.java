package com.pmnato.fortus.exercise.controller;

import com.pmnato.fortus.shared.controller.BaseController;

import com.pmnato.fortus.exercise.dto.ExerciseDto;
import com.pmnato.fortus.exercise.service.ExerciseService;
import com.pmnato.fortus.exercise.service.request.ExerciseRequest;
import com.pmnato.fortus.shared.service.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.pmnato.fortus.shared.commons.constants.EntityRoutes.EXERCISE_ROUTE;
import static com.pmnato.fortus.shared.commons.constants.RestRoutes.*;

@RestController
@RequestMapping(EXERCISE_ROUTE)
public class ExerciseController extends BaseController<ExerciseDto, ExerciseRequest>
{
    public ExerciseController(ExerciseService service) { super(service); }

    @Override
    @GetMapping(ALL)
    public ResponseEntity<ApiResponse<List<ExerciseDto>>> getAll() {
        return super.getAll();
    }

    @Override
    @GetMapping(ID)
    public ResponseEntity<ApiResponse<ExerciseDto>> getById(@PathVariable long id) {
        return super.getById(id);
    }

    @Override
    @PostMapping(CREATE)
    public ResponseEntity<ApiResponse<Long>> create(@RequestBody ExerciseRequest request) {
        return super.create(request);
    }

    @Override
    @PutMapping(EDIT)
    public ResponseEntity<ApiResponse<ExerciseDto>> edit(@PathVariable Long id, @RequestBody ExerciseRequest request) {
        return super.edit(id, request);
    }

    @Override
    @DeleteMapping(DELETE)
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        return super.delete(id);
    }
}
