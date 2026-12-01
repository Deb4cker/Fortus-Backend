package com.pmnato.fortus.user.utils;

public record EncryptedInputData(String salt, String hashedPassword){
}
