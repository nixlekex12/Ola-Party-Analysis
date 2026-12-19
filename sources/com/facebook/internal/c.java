package com.facebook.internal;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class c {

    @NotNull
    public static final c a = null;

    @NotNull
    private static final Map<Class<?>, h> b = null;

    @Metadata
    public static final class a implements h {
        a() {
        }

        @Override // com.facebook.internal.c.h
        public void a(@NotNull Bundle r2, @NotNull String r3, @NotNull Object r4) throws JSONException {
            Intrinsics.checkNotNullParameter(r2, "bundle");
            Intrinsics.checkNotNullParameter(r3, "key");
            Intrinsics.checkNotNullParameter(r4, "value");
            r2.putBoolean(r3, ((Boolean) r4).booleanValue());
        }
    }

    @Metadata
    public static final class b implements h {
        b() {
        }

        @Override // com.facebook.internal.c.h
        public void a(@NotNull Bundle r2, @NotNull String r3, @NotNull Object r4) throws JSONException {
            Intrinsics.checkNotNullParameter(r2, "bundle");
            Intrinsics.checkNotNullParameter(r3, "key");
            Intrinsics.checkNotNullParameter(r4, "value");
            r2.putInt(r3, ((Integer) r4).intValue());
        }
    }

    /* JADX INFO: renamed from: com.facebook.internal.c$c, reason: collision with other inner class name */
    @Metadata
    public static final class C0328c implements h {
        C0328c() {
        }

        @Override // com.facebook.internal.c.h
        public void a(@NotNull Bundle r3, @NotNull String r4, @NotNull Object r5) throws JSONException {
            Intrinsics.checkNotNullParameter(r3, "bundle");
            Intrinsics.checkNotNullParameter(r4, "key");
            Intrinsics.checkNotNullParameter(r5, "value");
            r3.putLong(r4, ((Long) r5).longValue());
        }
    }

    @Metadata
    public static final class d implements h {
        d() {
        }

        @Override // com.facebook.internal.c.h
        public void a(@NotNull Bundle r3, @NotNull String r4, @NotNull Object r5) throws JSONException {
            Intrinsics.checkNotNullParameter(r3, "bundle");
            Intrinsics.checkNotNullParameter(r4, "key");
            Intrinsics.checkNotNullParameter(r5, "value");
            r3.putDouble(r4, ((Double) r5).doubleValue());
        }
    }

    @Metadata
    public static final class e implements h {
        e() {
        }

        @Override // com.facebook.internal.c.h
        public void a(@NotNull Bundle r2, @NotNull String r3, @NotNull Object r4) throws JSONException {
            Intrinsics.checkNotNullParameter(r2, "bundle");
            Intrinsics.checkNotNullParameter(r3, "key");
            Intrinsics.checkNotNullParameter(r4, "value");
            r2.putString(r3, (String) r4);
        }
    }

    @Metadata
    public static final class f implements h {
        f() {
        }

        @Override // com.facebook.internal.c.h
        public void a(@NotNull Bundle r2, @NotNull String r3, @NotNull Object r4) throws JSONException {
            Intrinsics.checkNotNullParameter(r2, "bundle");
            Intrinsics.checkNotNullParameter(r3, "key");
            Intrinsics.checkNotNullParameter(r4, "value");
            throw new IllegalArgumentException("Unexpected type from JSON");
        }
    }

    @Metadata
    public static final class g implements h {
        g() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.facebook.internal.c.h
        public void a(@NotNull Bundle r6, @NotNull String r7, @NotNull Object r8) throws JSONException {
            Intrinsics.checkNotNullParameter(r6, "bundle");
            Intrinsics.checkNotNullParameter(r7, "key");
            Intrinsics.checkNotNullParameter(r8, "value");
            JSONArray r9 = (JSONArray) r8;
            ArrayList r0 = new ArrayList();
            if (r9.length() != 0) goto L6;
            r6.putStringArrayList(r7, r0);
            return;
        L6:
            int r1 = 0;
            int r2 = r9.length();
            if (r2 <= 0) goto L16;
        L8:
            int r3 = r1 + 1;
            Object r4 = r9.get(r1);
            if ((r4 instanceof String) == false) goto L15;
            r0.add(r4);
            if (r3 >= r2) goto L16;
            r1 = r3;
            goto L8
        L15:
            throw new IllegalArgumentException(Intrinsics.o("Unexpected type in an array: ", r4.getClass()));
        L16:
            r6.putStringArrayList(r7, r0);
        }
    }

    @Metadata
    public interface h {
        void a(@NotNull Bundle r1, @NotNull String r2, @NotNull Object r3) throws JSONException;
    }

    static {
        a = new c();
        HashMap r0 = new HashMap();
        b = r0;
        r0.put(Boolean.class, new a());
        r0.put(Integer.class, new b());
        r0.put(Long.class, new C0328c());
        r0.put(Double.class, new d());
        r0.put(String.class, new e());
        r0.put(String[].class, new f());
        r0.put(JSONArray.class, new g());
    }

    private c() {
    }

    @JvmStatic
    @NotNull
    public static final Bundle a(@NotNull JSONObject r6) throws JSONException {
        Intrinsics.checkNotNullParameter(r6, "jsonObject");
        Bundle r0 = new Bundle();
        Iterator<String> r1 = r6.keys();
    L4:
        if (r1.hasNext() == false) goto L16;
        String r2 = r1.next();
        Object r3 = r6.get(r2);
        if (r3 == JSONObject.NULL) goto L4;
        if ((r3 instanceof JSONObject) == true) goto L10;
        h r4 = b.get(r3.getClass());
        if (r4 == null) goto L15;
        Intrinsics.checkNotNullExpressionValue(r2, "key");
        Intrinsics.checkNotNullExpressionValue(r3, "value");
        r4.a(r0, r2, r3);
        goto L4
    L15:
        throw new IllegalArgumentException(Intrinsics.o("Unsupported type: ", r3.getClass()));
    L10:
        r0.putBundle(r2, a((JSONObject) r3));
        goto L4
    L16:
        return r0;
    }
}
