package com.facebook.share.internal;

import com.facebook.share.model.CameraEffectArguments;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final HashMap<Class<?>, d> b = null;

    /* JADX INFO: renamed from: com.facebook.share.internal.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C0334a implements d {
        C0334a() {
        }

        @Override // com.facebook.share.internal.a.d
        public void a(@NotNull JSONObject r2, @NotNull String r3, @Nullable Object r4) throws JSONException {
            Intrinsics.checkNotNullParameter(r2, "json");
            Intrinsics.checkNotNullParameter(r3, "key");
            r2.put(r3, r4);
        }
    }

    @Metadata
    public static final class b implements d {
        b() {
        }

        @Override // com.facebook.share.internal.a.d
        public void a(@NotNull JSONObject r5, @NotNull String r6, @Nullable Object r7) throws JSONException {
            Intrinsics.checkNotNullParameter(r5, "json");
            Intrinsics.checkNotNullParameter(r6, "key");
            JSONArray r0 = new JSONArray();
            if (r7 == null) goto L10;
            String[] r8 = (String[]) r7;
            int r1 = 0;
            int r2 = r8.length;
        L5:
            if (r1 >= r2) goto L7;
            String r3 = r8[r1];
            r1 = r1 + 1;
            r0.put(r3);
            goto L5
        L7:
            r5.put(r6, r0);
            return;
        L10:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.String?>");
        }
    }

    @Metadata
    public static final class c implements d {
        c() {
        }

        @Override // com.facebook.share.internal.a.d
        public void a(@NotNull JSONObject r1, @NotNull String r2, @Nullable Object r3) throws JSONException {
            Intrinsics.checkNotNullParameter(r1, "json");
            Intrinsics.checkNotNullParameter(r2, "key");
            throw new IllegalArgumentException("JSONArray's are not supported in bundles.");
        }
    }

    @Metadata
    private interface d {
        void a(@NotNull JSONObject r1, @NotNull String r2, @Nullable Object r3) throws JSONException;
    }

    static {
        a = new a();
        b = j0.j(new Pair[]{o.a(String.class, new C0334a()), o.a(String[].class, new b()), o.a(JSONArray.class, new c())});
    }

    private a() {
    }

    @JvmStatic
    @Nullable
    public static final JSONObject a(@Nullable CameraEffectArguments r6) throws JSONException {
        if (r6 != null) goto L5;
        return null;
    L5:
        JSONObject r0 = new JSONObject();
        Iterator<String> r1 = r6.keySet().iterator();
    L7:
        if (r1.hasNext() == false) goto L16;
        String r2 = r1.next();
        Object r3 = r6.get(r2);
        if (r3 == null) goto L7;
        d r4 = b.get(r3.getClass());
        if (r4 == null) goto L15;
        r4.a(r0, r2, r3);
        goto L7
    L15:
        throw new IllegalArgumentException(Intrinsics.o("Unsupported type: ", r3.getClass()));
    L16:
        return r0;
    }
}
