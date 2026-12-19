package com.google.gson.internal.bind;

import com.google.gson.internal.C$Gson$Types;
import com.google.gson.r;
import com.google.gson.s;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class a<E> extends r<Object> {
    public static final s c = null;
    private final Class<E> a;
    private final r<E> b;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.a$a, reason: collision with other inner class name */
    class C0383a implements s {
        C0383a() {
        }

        @Override // com.google.gson.s
        public <T> r<T> create(com.google.gson.e r3, com.google.gson.reflect.a<T> r4) {
            Type r5 = r4.getType();
            if ((r5 instanceof GenericArrayType) == false) goto L5;
        L10:
            Type r6 = C$Gson$Types.getArrayComponentType(r5);
            return new a(r3, r3.n(com.google.gson.reflect.a.get(r6)), C$Gson$Types.getRawType(r6));
        L5:
            if ((r5 instanceof Class) == true) goto L7;
            return null;
        L7:
            if (((Class) r5).isArray() == true) goto L10;
            return null;
        }
    }

    static {
        c = new C0383a();
    }

    public a(com.google.gson.e r2, r<E> r3, Class<E> r4) {
        this.b = new m(r2, r3, r4);
        this.a = r4;
    }

    @Override // com.google.gson.r
    public Object read(com.google.gson.stream.a r5) throws IOException {
        if (r5.R() != JsonToken.NULL) goto L6;
        r5.C();
        return null;
    L6:
        ArrayList r0 = new ArrayList();
        r5.a();
    L8:
        if (r5.j() == false) goto L10;
        r0.add(this.b.read(r5));
        goto L8
    L10:
        r5.g();
        int r6 = r0.size();
        Object r1 = Array.newInstance(this.a, r6);
        int r2 = 0;
    L11:
        if (r2 >= r6) goto L13;
        Array.set(r1, r2, r0.get(r2));
        r2 = r2 + 1;
        goto L11
    L13:
        return r1;
    }

    @Override // com.google.gson.r
    public void write(com.google.gson.stream.b r5, Object r6) throws IOException {
        if (r6 != null) goto L5;
        r5.p();
        return;
    L5:
        r5.c();
        int r0 = 0;
        int r1 = Array.getLength(r6);
    L6:
        if (r0 >= r1) goto L8;
        Object r2 = Array.get(r6, r0);
        this.b.write(r5, (E) r2);
        r0 = r0 + 1;
        goto L6
    L8:
        r5.g();
    }
}
