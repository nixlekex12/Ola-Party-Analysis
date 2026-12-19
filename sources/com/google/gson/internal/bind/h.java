package com.google.gson.internal.bind;

import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.r;
import com.google.gson.s;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends r<Object> {
    public static final s b = null;
    private final com.google.gson.e a;

    class a implements s {
        a() {
        }

        @Override // com.google.gson.s
        public <T> r<T> create(com.google.gson.e r2, com.google.gson.reflect.a<T> r3) {
            if (r3.getRawType() == Object.class) goto L5;
            return null;
        L5:
            return new h(r2);
        }
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[JsonToken.values().length];
            a = r0;
            r0[JsonToken.BEGIN_ARRAY.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L16:
            a[JsonToken.BEGIN_OBJECT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L20:
            a[JsonToken.STRING.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L26:
            a[JsonToken.NUMBER.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L18:
            a[JsonToken.BOOLEAN.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L22:
            a[JsonToken.NULL.ordinal()] = 6;     // Catch: NoSuchFieldError -> L15
            return;
        }
    }

    static {
        b = new a();
    }

    h(com.google.gson.e r1) {
        this.a = r1;
    }

    @Override // com.google.gson.r
    public Object read(com.google.gson.stream.a r4) throws IOException {
        JsonToken r0 = r4.R();
        switch(b.a[r0.ordinal()]) {
            case 1: goto L20;
            case 2: goto L14;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        r4.C();
        return null;
    L14:
        LinkedTreeMap r1 = new LinkedTreeMap();
        r4.b();
    L16:
        if (r4.j() == false) goto L18;
        r1.put(r4.w(), read(r4));
        goto L16
    L18:
        r4.h();
        return r1;
    L20:
        ArrayList r2 = new ArrayList();
        r4.a();
    L22:
        if (r4.j() == false) goto L24;
        r2.add(read(r4));
        goto L22
    L24:
        r4.g();
        return r2;
    L5:
        throw new IllegalStateException();
    L9:
        return Boolean.valueOf(r4.p());
    L11:
        return Double.valueOf(r4.s());
    L13:
        return r4.O();
    }

    @Override // com.google.gson.r
    public void write(com.google.gson.stream.b r3, Object r4) throws IOException {
        if (r4 != null) goto L5;
        r3.p();
        return;
    L5:
        r r0 = this.a.o(r4.getClass());
        if ((r0 instanceof h) == false) goto L9;
        r3.d();
        r3.h();
        return;
    L9:
        r0.write(r3, r4);
    }
}
