package com.springbootstartertemplate.service.impl;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.springbootstartertemplate.exception.AppException;
import com.springbootstartertemplate.exception.ValidationException;
import com.springbootstartertemplate.model.Item;
import com.springbootstartertemplate.repository.ItemRepository;
import com.springbootstartertemplate.response.ResponseCode;
import com.springbootstartertemplate.service.ItemService;

@Service
public class ItemServiceImpl extends CommonService implements ItemService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ItemServiceImpl.class);

    @Autowired
    private ItemRepository itemRepository;

    @Override
    public List<Item> getItems() {
        return itemRepository.findAll(Sort.by(Sort.Direction.ASC, "label"));
    }

    @Override
    public void saveItem(Item item) throws AppException {
        if (item.getCode() == null || item.getCode().isBlank()) {
            throw new ValidationException(ResponseCode.VALIDATION_DATA_ERROR.getCode(), "code.mandatory");
        }
        if (item.getLabel() == null || item.getLabel().isBlank()) {
            throw new ValidationException(ResponseCode.VALIDATION_DATA_ERROR.getCode(), "label.mandatory");
        }
        try {
            itemRepository.save(item);
        } catch (Exception e) {
            LOGGER.error("Error saving item: {}", e.getMessage());
            throw new AppException(ResponseCode.ERROR.getCode(), ResponseCode.ERROR.getMessage());
        }
    }

    @Override
    public void deleteItem(Long itemId) throws AppException {
        Optional<Item> entity = itemRepository.findById(itemId);
        if (entity.isEmpty()) {
            throw new ValidationException(ResponseCode.VALIDATION_DATA_ERROR.getCode(), "item.not.exist.error");
        }
        if (entity.get().isReferenced()) {
            throw new ValidationException(ResponseCode.VALIDATION_DATA_ERROR.getCode(), "item.still.referenced");
        }
        itemRepository.delete(entity.get());
    }
}
