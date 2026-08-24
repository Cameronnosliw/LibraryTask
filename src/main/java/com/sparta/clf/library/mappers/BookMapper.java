package com.sparta.clf.library.mappers;

import com.sparta.clf.library.dtos.BookDTO;
import com.sparta.clf.library.entities.Book;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BookMapper {


    @Mapping(source = "author.fullName", target = "authorName")
    BookDTO toDto(Book book);

    @Mapping(source = "authorName", target = "author.fullName")
    Book toEntity(BookDTO bookDTO);
}
