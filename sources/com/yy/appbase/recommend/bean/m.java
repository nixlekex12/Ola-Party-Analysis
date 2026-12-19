package com.yy.appbase.recommend.bean;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class m {

    @NotNull
    private final List<b> a;
    private int b;
    private boolean c;

    public m() {
        this.a = new ArrayList();
    }

    @NotNull
    public final List<b> a() {
        return this.a;
    }

    public final boolean b() {
        return this.c;
    }

    public final void c(boolean r1) {
        this.c = r1;
    }

    @NotNull
    public String toString() {
        return "Banner(itemList=" + this.a + ", pos=" + this.b + ')';
    }
}
