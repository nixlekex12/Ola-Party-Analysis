package com.inmobi.media;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.PowerManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class ha {

    @NotNull
    public static final ha a = null;

    static {
        a = new ha();
    }

    public ha() {
    }

    @JvmStatic
    public static final void a(@Nullable Closeable r0) {
        if (r0 == null) goto L9;
        r0.close();     // Catch: Throwable -> L6
        return;
    L10:
        return;
    }

    @Nullable
    public final g4 a() {
        Context r0 = vc.d();
        if (r0 != null) goto L34;
        return g4.p;
    L34:
        Object r1 = r0.getSystemService("connectivity");     // Catch: Exception -> L26
        if (r1 == null) goto L25;
        ConnectivityManager r2 = (ConnectivityManager) r1;     // Catch: Exception -> L26
        if (Build.VERSION.SDK_INT < 23) goto L17;
        NetworkCapabilities r3 = r2.getNetworkCapabilities(androidx.work.impl.constraints.trackers.e.a(r2));     // Catch: Exception -> L26
        if (r3 != null) goto L14;
    L16:
        g4 r4 = g4.r;     // Catch: Exception -> L26
    L28:
        if (r4 != null) goto L33;
        if (a.b() == true) goto L36;
        return null;
    L36:
        return g4.q;
    L33:
        return r4;
    L14:
        if (r3.hasCapability(16) == false) goto L16;
    L19:
        r4 = null;
        goto L28
    L17:
        NetworkInfo r5 = r2.getActiveNetworkInfo();     // Catch: Exception -> L26
        if (r5 == null) goto L19;
        if (r5.isConnected() == true) goto L19;
        r4 = g4.s;     // Catch: Exception -> L26
        goto L28
    L25:
        throw new NullPointerException("null cannot be cast to non-null type android.net.ConnectivityManager");     // Catch: Exception -> L26
    L26:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("ha", "TAG");
        Intrinsics.o("SDK encountered unexpected error in checking network availability; ", e.getMessage());
        r4 = g4.t;
        goto L28
    }

    @NotNull
    public final String a(@NotNull String r7, @Nullable Map<String, String> r8) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.URL);
        if (r8 != null) goto L5;
        return r7;
    L5:
        if ((!r8.isEmpty()) == false) goto L14;
        Iterator<Map.Entry<String, String>> r9 = r8.entrySet().iterator();
        String r0 = r7;
    L8:
        if (r9.hasNext() == false) goto L11;
        Map.Entry<String, String> r10 = r9.next();
        r0 = kotlin.text.h.J(r0, r10.getKey(), r10.getValue(), false, 4, null);
        goto L8
    L11:
        return r0;
    L14:
        return r7;
    }

    @NotNull
    public final String a(@Nullable Map<String, String> r12, @NotNull String r13) {
        Intrinsics.checkNotNullParameter(r13, "delimiter");
        StringBuilder r3 = new StringBuilder();
        if (r12 == null) goto L22;
        Iterator<Map.Entry<String, String>> r14 = r12.entrySet().iterator();
    L6:
        if (r14.hasNext() == false) goto L22;
        Map.Entry<String, String> r4 = r14.next();
        String r5 = r4.getKey();
        String r6 = r4.getValue();
        if (r3.length() <= 0) goto L10;
        boolean r7 = true;
    L11:
        if (r7 == false) goto L13;
        r3.append(r13);
    L13:
        kotlin.jvm.internal.d0 r8 = kotlin.jvm.internal.d0.a;
        Locale r9 = Locale.US;
        Object[] r10 = new Object[2];
        String r11 = URLEncoder.encode(r5, "UTF-8");     // Catch: UnsupportedEncodingException -> L16
        Intrinsics.checkNotNullExpressionValue(r11, "encode(value, \"UTF-8\")");     // Catch: UnsupportedEncodingException -> L16
    L17:
        r10[0] = r11;
        String r15 = URLEncoder.encode(r6, "UTF-8");     // Catch: UnsupportedEncodingException -> L20
        Intrinsics.checkNotNullExpressionValue(r15, "encode(value, \"UTF-8\")");     // Catch: UnsupportedEncodingException -> L20
    L21:
        r10[1] = r15;
        String r16 = String.format(r9, "%s=%s", Arrays.copyOf(r10, 2));
        Intrinsics.checkNotNullExpressionValue(r16, "java.lang.String.format(locale, format, *args)");
        r3.append(r16);
    L20:
        r15 = "";
    L16:
        r11 = "";
        goto L17
    L10:
        r7 = false;
    L22:
        String r17 = r3.toString();
        Intrinsics.checkNotNullExpressionValue(r17, "sb.toString()");
        return r17;
    }

    @NotNull
    public final HashMap<String, String> a(@Nullable JSONObject r6) {
        HashMap<String, String> r0 = new HashMap();
        if (r6 != null) goto L11;
    L9:
        return r0;
    L11:
        Iterator<String> r1 = r6.keys();     // Catch: Exception -> L10
    L6:
        if (r1.hasNext() == false) goto L9;
        String r2 = r1.next();     // Catch: Exception -> L10
        Intrinsics.checkNotNullExpressionValue(r2, "key");     // Catch: Exception -> L10
        String r3 = r6.getString(r2);     // Catch: Exception -> L10
        Intrinsics.checkNotNullExpressionValue(r3, "macros.getString(key)");     // Catch: Exception -> L10
        r0.put(r2, r3);     // Catch: Exception -> L10
        goto L6
    }

    public final void a(@Nullable HttpURLConnection r3) {
        InputStream r0 = null;
        if (r3 != null) goto L16;
        InputStream r1 = null;
    L6:
        a(r1);     // Catch: Throwable -> L15
        if (r3 == null) goto L10;
        r0 = r3.getErrorStream();     // Catch: Throwable -> L15
    L10:
        a(r0);     // Catch: Throwable -> L15
        if (r3 == null) goto L18;
        r3.disconnect();     // Catch: Throwable -> L15
        return;
    L19:
        return;
    L18:
        return;
    L16:
        r1 = r3.getInputStream();     // Catch: Throwable -> L15
        goto L6
    }

    public final void a(@Nullable Map<String, String> r12) {
        if (r12 == null) goto L139;
        Iterator<Map.Entry<String, String>> r0 = r12.entrySet().iterator();
        HashMap r1 = new HashMap();
    L5:
        if (r0.hasNext() == false) goto L86;
        Map.Entry<String, String> r2 = r0.next();
        if (r2.getValue() == null) goto L5;
        String r3 = r2.getValue();
        int r4 = r3.length() - 1;
        int r7 = 0;
        boolean r8 = false;
    L10:
        if (r7 > r4) goto L26;
        if (r8 == true) goto L13;
        int r10 = r7;
    L15:
        if (Intrinsics.h(r3.charAt(r10), 32) > 0) goto L17;
        boolean r11 = true;
    L18:
        if (r8 == false) goto L19;
        if (r11 == false) goto L26;
        r4 = r4 - 1;
        goto L10
    L19:
        if (r11 == false) goto L20;
        r7 = r7 + 1;
        goto L10
    L20:
        r8 = true;
        goto L10
    L17:
        r11 = false;
        goto L18
    L13:
        r10 = r4;
    L26:
        if (r3.subSequence(r7, r4 + 1).toString().length() <= 0) goto L28;
        boolean r5 = true;
    L29:
        if (r5 == false) goto L5;
        if (r2.getKey() == null) goto L5;
        String r6 = r2.getKey();
        int r9 = r6.length() - 1;
        int r13 = 0;
        boolean r14 = false;
    L33:
        if (r13 > r9) goto L49;
        if (r14 == true) goto L36;
        int r15 = r13;
    L38:
        if (Intrinsics.h(r6.charAt(r15), 32) > 0) goto L40;
        boolean r16 = true;
    L41:
        if (r14 == false) goto L42;
        if (r16 == false) goto L49;
        r9 = r9 - 1;
        goto L33
    L42:
        if (r16 == false) goto L43;
        r13 = r13 + 1;
        goto L33
    L43:
        r14 = true;
        goto L33
    L40:
        r16 = false;
        goto L41
    L36:
        r15 = r9;
    L49:
        if (r6.subSequence(r13, r9 + 1).toString().length() <= 0) goto L51;
        boolean r17 = true;
    L52:
        if (r17 == false) goto L5;
        String r18 = r2.getKey();
        int r19 = r18.length() - 1;
        int r20 = 0;
        boolean r21 = false;
    L54:
        if (r20 > r19) goto L69;
        if (r21 == true) goto L57;
        int r110 = r20;
    L59:
        if (Intrinsics.h(r18.charAt(r110), 32) > 0) goto L61;
        boolean r111 = true;
    L62:
        if (r21 == false) goto L63;
        if (r111 == false) goto L69;
        r19 = r19 - 1;
        goto L54
    L63:
        if (r111 == false) goto L64;
        r20 = r20 + 1;
        goto L54
    L64:
        r21 = true;
        goto L54
    L61:
        r111 = false;
        goto L62
    L57:
        r110 = r19;
    L69:
        String r22 = r18.subSequence(r20, r19 + 1).toString();
        String r23 = r2.getValue();
        int r24 = r23.length() - 1;
        int r25 = 0;
        boolean r26 = false;
    L70:
        if (r25 > r24) goto L85;
        if (r26 == true) goto L73;
        int r112 = r25;
    L75:
        if (Intrinsics.h(r23.charAt(r112), 32) > 0) goto L77;
        boolean r113 = true;
    L78:
        if (r26 == false) goto L79;
        if (r113 == false) goto L85;
        r24 = r24 - 1;
        goto L70
    L79:
        if (r113 == false) goto L80;
        r25 = r25 + 1;
        goto L70
    L80:
        r26 = true;
        goto L70
    L77:
        r113 = false;
        goto L78
    L73:
        r112 = r24;
    L85:
        r1.put(r22, r23.subSequence(r25, r24 + 1).toString());
        goto L5
    L51:
        r17 = false;
        goto L52
    L28:
        r5 = false;
        goto L29
    L86:
        r12.clear();
        r12.putAll(r1);
        return;
    }

    @NotNull
    public final byte[] a(@NotNull InputStream r6) throws IOException {
        Intrinsics.checkNotNullParameter(r6, "input");
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        byte[] r1 = new byte[4096];
    L13:
        int r3 = r6.read(r1);     // Catch: Throwable -> L10
        Unit r4 = Unit.a;     // Catch: Throwable -> L10
        if ((-1) == r3) goto L7;
        r0.write(r1, 0, r3);     // Catch: Throwable -> L10
        goto L13
    L7:
        byte[] r7 = r0.toByteArray();     // Catch: Throwable -> L10
        Intrinsics.checkNotNullExpressionValue(r7, "{\n            while (-1 …m.toByteArray()\n        }");     // Catch: Throwable -> L10
        a(r0);
        return r7;
    L10:
        th = move-exception;
        a(r0);
        throw th;
    }

    @Nullable
    public final byte[] a(@NotNull byte[] r8) {
        Intrinsics.checkNotNullParameter(r8, "compressedData");
        ByteArrayInputStream r0 = new ByteArrayInputStream(r8);
        GZIPInputStream r1 = null;
        GZIPInputStream r2 = new GZIPInputStream(r0);     // Catch: Throwable -> L10 IOException -> L12
        r8 = a(r2);     // Catch: Throwable -> L6 IOException -> L8
    L16:
        a(r0);
        a(r2);
        return r8;
    L8:
        e = move-exception;
        e = e;
        r1 = r2;
    L14:
        p7.a((byte) 2, "ha", "Failed to decompress response", e);     // Catch: Throwable -> L10
        r2 = r1;
    L6:
        th = th;
    L19:
        a(r0);
        a(r2);
        throw th;
    L10:
        th = th;
        r2 = r1;
    L12:
        e = e;
        goto L14
    }

    public final boolean b() {
        Context r0 = vc.d();
        if (r0 != null) goto L17;
        return false;
    L17:
        Object r1 = r0.getSystemService("power");     // Catch: Exception -> L14
        if ((r1 instanceof PowerManager) == false) goto L8;
        PowerManager r2 = (PowerManager) r1;     // Catch: Exception -> L14
    L10:
        if (Build.VERSION.SDK_INT <= 22) goto L19;
        if (r2 == null) goto L20;
        return com.huawei.hms.framework.common.s.a(r2);
    L20:
        return false;
    L19:
        return false;
    L8:
        r2 = null;
    L14:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("ha", "TAG");
        Intrinsics.o("SDK encountered unexpected error in checking idle mode; ", e.getMessage());
        return false;
    }
}
