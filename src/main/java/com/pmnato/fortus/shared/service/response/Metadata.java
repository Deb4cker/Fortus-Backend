package com.pmnato.fortus.shared.service.response;

public record Metadata(
    int page, 
    int size, 
    int totalItems, 
    int totalPages
){ }
