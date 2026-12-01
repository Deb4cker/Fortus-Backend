package com.pmnato.fortus.category.controller;

import com.pmnato.fortus.shared.controller.BaseController;

import com.pmnato.fortus.category.dto.CategoryDto;
import com.pmnato.fortus.category.service.CategoryService;
import com.pmnato.fortus.category.service.request.CategoryRequest;
import com.pmnato.fortus.shared.service.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.pmnato.fortus.shared.commons.constants.EntityRoutes.CATEGORY_ROUTE;
import static com.pmnato.fortus.shared.commons.constants.RestRoutes.*;

@RestController
@RequestMapping(CATEGORY_ROUTE)
public class CategoryController extends BaseController<CategoryDto, CategoryRequest>
{
    public CategoryController(CategoryService service) { super(service); }

    @Override
    @GetMapping(ALL)
    public ResponseEntity<ApiResponse<List<CategoryDto>>> getAll(){
        return super.getAll();
    }

    @Override
    @PostMapping(CREATE)
    public ResponseEntity<ApiResponse<Long>> create(@RequestBody CategoryRequest request) {
       return super.create(request);
    }

    @Override
    @GetMapping(ID)
    public ResponseEntity<ApiResponse<CategoryDto>> getById(@PathVariable long id) {
        return super.getById(id);
    }
    
    @Override
    @PutMapping(EDIT)
    public ResponseEntity<ApiResponse<CategoryDto>> edit(@PathVariable Long id, @RequestBody CategoryRequest request) {
        return super.edit(id, request);
    }

    @Override
    @DeleteMapping(DELETE)
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        return super.delete(id);
    }
}