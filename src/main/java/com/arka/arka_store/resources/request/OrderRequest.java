package com.arka.arka_store.resources.request;

import com.arka.arka_store.models.Item;

import java.util.List;

public record OrderRequest(List<Item> items) {
}
