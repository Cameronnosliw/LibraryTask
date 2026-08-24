package com.sparta.clf.library.mappers;

import com.sparta.clf.library.dtos.AuthorDTO;
import com.sparta.clf.library.entities.Author;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthorMapper {

    AuthorDTO toDto(Author author);

    Author toEntity(AuthorDTO authorDTO);
}
