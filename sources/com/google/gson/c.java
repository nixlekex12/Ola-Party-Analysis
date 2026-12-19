package com.google.gson;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public final class c {
    private final Field a;

    public c(Field r1) {
        com.google.gson.internal.a.b(r1);
        this.a = r1;
    }

    public String a() {
        return this.a.getName();
    }
}
