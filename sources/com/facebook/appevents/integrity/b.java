package com.facebook.appevents.integrity;

import com.facebook.appevents.ml.ModelManager;
import com.facebook.internal.s;
import com.facebook.w;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class b {

    @NotNull
    public static final b a = null;
    private static boolean b;
    private static boolean c;

    static {
        a = new b();
    }

    private b() {
    }

    @JvmStatic
    public static final void a() {
        if (com.facebook.internal.instrument.crashshield.a.d(b.class) == false) goto L11;
        return;
    L11:
        b = true;     // Catch: Throwable -> L8
        s r1 = s.a;     // Catch: Throwable -> L8
        c = s.d("FBSDKFeatureIntegritySample", w.m(), false);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, b.class);
    }

    private final String b(String r7) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L21;
        return null;
    L21:
        float[] r2 = new float[30];     // Catch: Throwable -> L18
        int r4 = 0;
    L7:
        if (r4 >= 30) goto L9;
        r2[r4] = 0.0f;     // Catch: Throwable -> L18
        r4 = r4 + 1;     // Catch: Throwable -> L18
        goto L7
    L9:
        ModelManager r0 = ModelManager.a;     // Catch: Throwable -> L18
        String[] r8 = ModelManager.q(ModelManager.Task.MTML_INTEGRITY_DETECT, new float[][]{r2}, new String[]{r7});     // Catch: Throwable -> L18
        if (r8 == null) goto L24;
        String r9 = r8[0];     // Catch: Throwable -> L18
        if (r9 != null) goto L17;
        return "none";
    L17:
        return r9;
    L24:
        return "none";
    L18:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @JvmStatic
    public static final void c(@NotNull Map<String, String> r7) {
        if (com.facebook.internal.instrument.crashshield.a.d(b.class) == false) goto L35;
        return;
    L35:
        Intrinsics.checkNotNullParameter(r7, "parameters");     // Catch: Throwable -> L30
        if (b == true) goto L8;
        return;
    L8:
        if (r7.isEmpty() == true) goto L45;
        List r1 = r.U0(r7.keySet());     // Catch: Exception -> L33 Throwable -> L30
        JSONObject r2 = new JSONObject();     // Catch: Exception -> L33 Throwable -> L30
        Iterator r3 = r1.iterator();     // Catch: Exception -> L33 Throwable -> L30
    L12:
        if (r3.hasNext() == false) goto L27;
        String r4 = (String) r3.next();     // Catch: Exception -> L33 Throwable -> L30
        String r5 = r7.get(r4);     // Catch: Exception -> L33 Throwable -> L30
        if (r5 == null) goto L25;
        String r6 = r5;     // Catch: Exception -> L33 Throwable -> L30
        b r8 = a;     // Catch: Exception -> L33 Throwable -> L30
        if (r8.d(r4) == true) goto L19;
        if (r8.d(r6) == false) goto L12;
    L19:
        r7.remove(r4);     // Catch: Exception -> L33 Throwable -> L30
        if (c == true) goto L23;
        r6 = "";
    L23:
        r2.put(r4, r6);     // Catch: Exception -> L33 Throwable -> L30
        goto L12
    L25:
        throw new IllegalStateException("Required value was null.".toString());     // Catch: Exception -> L33 Throwable -> L30
    L27:
        if (r2.length() == 0) goto L44;
        String r9 = r2.toString();     // Catch: Exception -> L33 Throwable -> L30
        Intrinsics.checkNotNullExpressionValue(r9, "restrictiveParamJson.toString()");     // Catch: Exception -> L33 Throwable -> L30
        r7.put("_onDeviceParams", r9);     // Catch: Exception -> L33 Throwable -> L30
        return;
    L44:
        return;
    L46:
        return;
    L45:
        return;
    L30:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, b.class);
    }

    private final boolean d(String r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L11;
        return false;
    L11:
        return !Intrinsics.c("none", b(r3));
    L8:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    }
}
