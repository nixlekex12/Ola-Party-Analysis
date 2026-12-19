package com.duowan.hiyo.dress.innner.service;

import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
final class DressMallCategoryUiData {
    private final long a;
    private final int b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final Map<c, TabUiState> d;

    @NotNull
    private final Map<String, TabUiState> e;

    @NotNull
    private final Map<c, ItemUiState> f;
    private boolean g;

    public DressMallCategoryUiData(long r1, int r3) {
        this.a = r1;
        this.b = r3;
        this.c = kotlin.k.b(new DressMallCategoryUiData$mallData$2(this));
        this.d = new LinkedHashMap();
        this.e = new LinkedHashMap();
        this.f = new LinkedHashMap();
    }

    public final int a() {
        return this.b;
    }

    public final boolean b() {
        return this.g;
    }

    @NotNull
    public final Map<c, ItemUiState> c() {
        return this.f;
    }

    @NotNull
    public final DressMallCategoryData d() {
        return (DressMallCategoryData) this.c.getValue();
    }

    @NotNull
    public final Map<String, TabUiState> e() {
        return this.e;
    }

    @NotNull
    public final Map<c, TabUiState> f() {
        return this.d;
    }

    public final long g() {
        return this.a;
    }

    public final void h(boolean r1) {
        this.g = r1;
    }
}
