package com.yy.hiyo.component.publicscreen.theme.themepack;

import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c implements com.yy.hiyo.component.publicscreen.theme.c {
    private final int a;
    private boolean b;

    @NotNull
    private final Map<String, com.yy.hiyo.component.publicscreen.theme.h> c;

    public c(int r1) {
        this.a = r1;
        this.c = new LinkedHashMap();
    }

    @Override // com.yy.hiyo.component.publicscreen.theme.c
    public int C2() {
        return this.a;
    }

    @Override // com.yy.hiyo.component.publicscreen.theme.c
    public void a(boolean r1) {
        this.b = r1;
    }

    @Override // com.yy.hiyo.component.publicscreen.theme.c
    public boolean c() {
        return this.b;
    }

    @Override // com.yy.hiyo.component.publicscreen.theme.c
    @Nullable
    public com.yy.hiyo.component.publicscreen.theme.h d(@Nullable String r2) {
        return this.c.get(r2);
    }

    @NotNull
    protected final Map<String, com.yy.hiyo.component.publicscreen.theme.h> e() {
        return this.c;
    }
}
