package com.springbootstartertemplate.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springbootstartertemplate.exception.AppException;
import com.springbootstartertemplate.model.Item;
import com.springbootstartertemplate.security.services.UserPrinciple;
import com.springbootstartertemplate.service.ItemService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/item")
@Tag(name = "Item", description = "CRUD operations for Item — rename to your domain entity")
@SecurityRequirement(name = "bearerAuth")
public class ItemController extends AbstractController {

    @Autowired
    private ItemService itemService;

    @GetMapping(value = "/list", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Get all items sorted by label")
    public ResponseEntity<List<Item>> getItems(
            @AuthenticationPrincipal UserPrinciple principal) {
        LOGGER.info("Begin get item list");
        setLocaleContextHolder(principal);
        List<Item> items = itemService.getItems();
        LOGGER.info("End get item list — {} items returned", items.size());
        return ResponseEntity.ok(items);
    }

    @PostMapping(value = "/save", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Create or update an item")
    public ResponseEntity<Object> saveItem(
            @AuthenticationPrincipal UserPrinciple principal,
            @RequestBody Item item) throws AppException {
        LOGGER.info("Begin save item: code={}", item.getCode());
        setLocaleContextHolder(principal);
        itemService.saveItem(item);
        LOGGER.info("End save item: code={}", item.getCode());
        return ResponseEntity.ok().build();
    }

    @DeleteMapping(value = "/delete/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Delete an item by ID")
    public ResponseEntity<Object> deleteItem(
            @AuthenticationPrincipal UserPrinciple principal,
            @PathVariable("id") Long itemId) throws AppException {
        LOGGER.info("Begin delete item: id={}", itemId);
        setLocaleContextHolder(principal);
        itemService.deleteItem(itemId);
        LOGGER.info("End delete item: id={}", itemId);
        return ResponseEntity.ok().build();
    }
}
