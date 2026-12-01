package com.pmnato.fortus.user.controller;

import com.pmnato.fortus.shared.controller.BaseController;

import java.util.List;

import com.pmnato.fortus.user.dto.UserDto;
import com.pmnato.fortus.user.service.UserService;
import com.pmnato.fortus.shared.service.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.pmnato.fortus.user.service.request.UserRequest;
import com.pmnato.fortus.user.service.request.LoginRequest;
import static com.pmnato.fortus.shared.commons.constants.RestRoutes.*;
import static com.pmnato.fortus.shared.commons.constants.EntityRoutes.USER_ROUTE;

@RestController
@RequestMapping(USER_ROUTE)
public class UserController extends BaseController<UserDto, UserRequest>
{
    public UserController(UserService service) { super(service); }

    @Override
    @PostMapping(CREATE)
    public ResponseEntity<ApiResponse<Long>> create(@RequestBody UserRequest request) {
        return super.create(request);
    }

    @Override
    @GetMapping(ALL)
    public ResponseEntity<ApiResponse<List<UserDto>>> getAll() {
        return super.getAll();
    }

    @Override
    @GetMapping(ID)
    public ResponseEntity<ApiResponse<UserDto>> getById(@PathVariable long id) {
        return super.getById(id);
    }

    @Override
    @PutMapping(EDIT)
    public ResponseEntity<ApiResponse<UserDto>> edit(@PathVariable Long id, @RequestBody UserRequest request) {
        return super.edit(id, request);
    }

    @Override
    @DeleteMapping(DELETE)
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        return super.delete(id);
    }

    @PostMapping(LOGIN)
    public ResponseEntity<ApiResponse<UserDto>> login(@RequestBody LoginRequest request) {
        UserService service = (UserService) this.service;

        var result = service.login(request.email(), request.password());
        return ResponseEntity.ok(new ApiResponse<>(result));
    }
}
