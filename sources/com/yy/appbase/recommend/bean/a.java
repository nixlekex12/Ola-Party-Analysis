package com.yy.appbase.recommend.bean;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class a implements o {

    @NotNull
    private final List<b> a;
    private int b;

    @Nullable
    private Object c;

    public a() {
        this.a = new ArrayList();
    }

    @NotNull
    public final List<b> a() {
        return this.a;
    }

    @Nullable
    public final Object b() {
        return this.c;
    }

    public final void c(@Nullable Object r1) {
        this.c = r1;
    }

    public final void d(int r1) {
        this.b = r1;
    }

    @Override // com.yy.appbase.recommend.bean.o
    public int getPosition() {
        return this.b;
    }

    @NotNull
    public String toString() {
        return "Banner(itemList=" + this.a + ", pos=" + this.b + ')';
    }
}
