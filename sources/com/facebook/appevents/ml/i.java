package com.facebook.appevents.ml;

import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import com.facebook.w;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class i {

    @NotNull
    public static final i a = null;

    static {
        a = new i();
    }

    private i() {
    }

    @JvmStatic
    @Nullable
    public static final File a() {
        if (com.facebook.internal.instrument.crashshield.a.d(i.class) == false) goto L14;
        return null;
    L14:
        File r1 = new File(w.l().getFilesDir(), "facebook_ml/");     // Catch: Throwable -> L11
        if (r1.exists() == true) goto L10;
        if (r1.mkdirs() == true) goto L10;
        return null;
    L10:
        return r1;
    L11:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, i.class);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Map<String, a> c(@NotNull File r17) {
        Map<String, a> r3 = null;
        if (com.facebook.internal.instrument.crashshield.a.d(i.class) == false) goto L48;
        return null;
    L48:
        Intrinsics.checkNotNullParameter(r17, "file");     // Catch: Throwable -> L44
        FileInputStream r2 = new FileInputStream(r17);     // Catch: Exception -> L42 Throwable -> L44
        int r0 = r2.available();     // Catch: Exception -> L42 Throwable -> L44
        DataInputStream r4 = new DataInputStream(r2);     // Catch: Exception -> L42 Throwable -> L44
        byte[] r5 = new byte[r0];     // Catch: Exception -> L42 Throwable -> L44
        r4.readFully(r5);     // Catch: Exception -> L42 Throwable -> L44
        r4.close();     // Catch: Exception -> L42 Throwable -> L44
        if (r0 >= 4) goto L9;
        return null;
    L9:
        int r6 = 0;
        ByteBuffer r7 = ByteBuffer.wrap(r5, 0, 4);     // Catch: Exception -> L42 Throwable -> L44
        r7.order(ByteOrder.LITTLE_ENDIAN);     // Catch: Exception -> L42 Throwable -> L44
        int r8 = r7.getInt();     // Catch: Exception -> L42 Throwable -> L44
        int r9 = r8 + 4;     // Catch: Exception -> L42 Throwable -> L44
        if (r0 >= r9) goto L12;
        return null;
    L12:
        JSONObject r10 = new JSONObject(new String(r5, 4, r8, kotlin.text.b.b));     // Catch: Exception -> L42 Throwable -> L44
        JSONArray r11 = r10.names();     // Catch: Exception -> L42 Throwable -> L44
        int r12 = r11.length();     // Catch: Exception -> L42 Throwable -> L44
        String[] r13 = new String[r12];     // Catch: Exception -> L42 Throwable -> L44
        int r14 = r12 - 1;     // Catch: Exception -> L42 Throwable -> L44
        if (r14 < 0) goto L19;
        int r15 = 0;
    L15:
        int r16 = r15 + 1;     // Catch: Exception -> L42 Throwable -> L44
        r13[r15] = r11.getString(r15);     // Catch: Exception -> L42 Throwable -> L44
        if (r16 > r14) goto L19;
        r15 = r16;
    L19:
        j.s(r13);     // Catch: Exception -> L42 Throwable -> L44
        HashMap r18 = new HashMap();     // Catch: Exception -> L42 Throwable -> L44
        int r19 = 0;
    L20:
        if (r19 >= r12) goto L41;
        String r110 = r13[r19];     // Catch: Exception -> L42 Throwable -> L44
        r19 = r19 + 1;     // Catch: Exception -> L42 Throwable -> L44
        if (r110 == null) goto L20;
        JSONArray r111 = r10.getJSONArray(r110);     // Catch: Exception -> L42 Throwable -> L44
        int r112 = r111.length();     // Catch: Exception -> L42 Throwable -> L44
        int[] r113 = new int[r112];     // Catch: Exception -> L42 Throwable -> L44
        int r114 = r112 - 1;
        int r115 = 1;
        if (r114 < 0) goto L35;
    L27:
        int r20 = r6 + 1;
        int r116 = r111.getInt(r6);     // Catch: Throwable -> L32 Exception -> L34
        r113[r6] = r116;     // Catch: Throwable -> L32 Exception -> L34
        r115 = r115 * r116;     // Catch: Throwable -> L32 Exception -> L34
        if (r20 > r114) goto L35;
        r6 = r20;
        goto L27
    L32:
        th = th;
        Map<String, a> r21 = null;
    L46:
        com.facebook.internal.instrument.crashshield.a.b(th, i.class);
        return r21;
    L62:
        return null;
    L35:
        int r22 = r115 * 4;     // Catch: Throwable -> L32 Exception -> L34
        int r23 = r9 + r22;     // Catch: Throwable -> L32 Exception -> L34
        if (r23 > r0) goto L37;
        ByteBuffer r24 = ByteBuffer.wrap(r5, r9, r22);     // Catch: Throwable -> L32 Exception -> L34
        r24.order(ByteOrder.LITTLE_ENDIAN);     // Catch: Throwable -> L32 Exception -> L34
        a r25 = new a(r113);     // Catch: Throwable -> L32 Exception -> L34
        r24.asFloatBuffer().get(r25.a(), 0, r115);     // Catch: Throwable -> L32 Exception -> L34
        r18.put(r110, r25);     // Catch: Throwable -> L32 Exception -> L34
        r9 = r23;
        r3 = null;
        r6 = 0;
        goto L20
    L37:
        return null;
        goto L43
    L41:
        return r18;
    L43:
        return r3;
    L44:
        th = th;
        r21 = r3;
        goto L46
    }

    @NotNull
    public final String b(@NotNull String r9) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L30;
        return null;
    L30:
        Intrinsics.checkNotNullParameter(r9, "str");     // Catch: Throwable -> L27
        int r0 = r9.length() - 1;     // Catch: Throwable -> L27
        int r4 = 0;
        boolean r5 = false;
    L6:
        if (r4 > r0) goto L21;
        if (r5 == true) goto L9;
        int r6 = r4;
    L11:
        if (Intrinsics.h(r9.charAt(r6), 32) > 0) goto L13;
        boolean r7 = true;
    L14:
        if (r5 == false) goto L15;
        if (r7 == false) goto L21;
        r0 = r0 - 1;     // Catch: Throwable -> L27
        goto L6
    L15:
        if (r7 == false) goto L16;
        r4 = r4 + 1;     // Catch: Throwable -> L27
        goto L6
    L16:
        r5 = true;
        goto L6
    L13:
        r7 = false;
        goto L14
    L9:
        r6 = r0;
    L21:
        Object[] r10 = new Regex("\\s+").split(r9.subSequence(r4, r0 + 1).toString(), 0).toArray(new String[0]);     // Catch: Throwable -> L27
        if (r10 == null) goto L26;
        String r11 = TextUtils.join(" ", (String[]) r10);     // Catch: Throwable -> L27
        Intrinsics.checkNotNullExpressionValue(r11, "join(\" \", strArray)");     // Catch: Throwable -> L27
        return r11;
    L26:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @NotNull
    public final int[] d(@NotNull String r7, int r8) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L23;
        return null;
    L23:
        Intrinsics.checkNotNullParameter(r7, "texts");     // Catch: Throwable -> L20
        int[] r0 = new int[r8];     // Catch: Throwable -> L20
        String r9 = b(r7);     // Catch: Throwable -> L20
        Charset r2 = Charset.forName("UTF-8");     // Catch: Throwable -> L20
        Intrinsics.checkNotNullExpressionValue(r2, "forName(\"UTF-8\")");     // Catch: Throwable -> L20
        if (r9 == null) goto L19;
        byte[] r10 = r9.getBytes(r2);     // Catch: Throwable -> L20
        Intrinsics.checkNotNullExpressionValue(r10, "(this as java.lang.String).getBytes(charset)");     // Catch: Throwable -> L20
        if (r8 <= 0) goto L17;
        int r3 = 0;
    L10:
        int r4 = r3 + 1;     // Catch: Throwable -> L20
        if (r3 >= r10.length) goto L13;
        r0[r3] = r10[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;     // Catch: Throwable -> L20
    L14:
        if (r4 >= r8) goto L17;
        r3 = r4;
        goto L10
    L13:
        r0[r3] = 0;     // Catch: Throwable -> L20
    L17:
        return r0;
    L19:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }
}
