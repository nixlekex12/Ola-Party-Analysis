package com.google.gson.internal.bind;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.q;
import com.google.gson.r;
import com.google.gson.s;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements s {
    private final com.google.gson.internal.b a;

    public d(com.google.gson.internal.b r1) {
        this.a = r1;
    }

    r<?> a(com.google.gson.internal.b r9, com.google.gson.e r10, com.google.gson.reflect.a<?> r11, JsonAdapter r12) {
        Object r13 = r9.a(com.google.gson.reflect.a.get(r12.value())).construct();
        if ((r13 instanceof r) == false) goto L6;
        r<?> r14 = (r) r13;
    L23:
        if (r14 != null) goto L25;
        return r14;
    L25:
        if (r12.nullSafe() == true) goto L27;
        return r14;
    L27:
        return r14.nullSafe();
    L6:
        if ((r13 instanceof s) == false) goto L8;
        r14 = ((s) r13).create(r10, r11);
        goto L23
    L8:
        boolean r0 = r13 instanceof q;
        if (r0 == false) goto L11;
    L15:
        com.google.gson.j r1 = null;
        if (r0 == false) goto L18;
        q r3 = (q) r13;
    L20:
        if ((r13 instanceof com.google.gson.j) == false) goto L22;
        r1 = (com.google.gson.j) r13;
    L22:
        r14 = new l(r3, r1, r10, r11, null);
        goto L23
    L18:
        r3 = null;
        goto L20
    L11:
        if ((r13 instanceof com.google.gson.j) == true) goto L15;
        throw new IllegalArgumentException("Invalid attempt to bind an instance of " + r13.getClass().getName() + " as a @JsonAdapter for " + r11.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
    }

    @Override // com.google.gson.s
    public <T> r<T> create(com.google.gson.e r3, com.google.gson.reflect.a<T> r4) {
        JsonAdapter r0 = (JsonAdapter) r4.getRawType().getAnnotation(JsonAdapter.class);
        if (r0 != null) goto L7;
        return null;
    L7:
        return (r<T>) a(this.a, r3, r4, r0);
    }
}
