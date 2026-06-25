package com.ltts.employeemanagement.response; // This class belongs to response package

import lombok.AllArgsConstructor; // This creates constructor with all fields
import lombok.Getter; // This creates getter methods
import lombok.NoArgsConstructor; // This creates empty constructor
import lombok.Setter; // This creates setter methods

import java.util.List; // This stores list of data

@Getter // Lombok creates getters
@Setter // Lombok creates setters
@NoArgsConstructor // Lombok creates no-argument constructor
@AllArgsConstructor // Lombok creates all-argument constructor
public class PagedResponse<T> { // T means this class can store any type of list data

    private List<T> content; // This stores actual list data

    private int pageNumber; // This stores current page number

    private int pageSize; // This stores page size

    private long totalElements; // This stores total records in database

    private int totalPages; // This stores total number of pages

    private boolean last; // This tells whether current page is last page or not
}