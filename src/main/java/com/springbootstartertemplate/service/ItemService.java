package com.springbootstartertemplate.service;

import java.util.List;

import com.springbootstartertemplate.exception.AppException;
import com.springbootstartertemplate.model.Item;

public interface ItemService {

    List<Item> getItems();

    void saveItem(Item item) throws AppException;

    void deleteItem(Long itemId) throws AppException;
}
