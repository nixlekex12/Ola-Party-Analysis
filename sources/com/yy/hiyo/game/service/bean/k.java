package com.yy.hiyo.game.service.bean;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class k extends a {
    String a;

    @NonNull
    String b;

    @Nullable
    Object c;

    public k(GameContextDef$JoinFrom r1) {
        super(r1);
    }

    @Nullable
    public Object a() {
        return this.c;
    }

    @NonNull
    public String b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public void d(@Nullable Object r1) {
        this.c = r1;
    }

    public void e(@NonNull String r1) {
        this.b = r1;
    }

    public void f(String r1) {
        this.a = r1;
    }
}
