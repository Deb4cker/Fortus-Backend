package com.pmnato.fortus.shared.commons._interface;

import com.pmnato.fortus.shared.dto.Dto;
import com.pmnato.fortus.shared.service.request.Request;

import java.util.List;

public interface IService<TDto extends Dto, TRequest extends Request>
{
    Long save(TRequest request);
    List<TDto> findAll();
    TDto findById(Long id);
    TDto update(Long id, TRequest request);
    void delete(Long id);
}
