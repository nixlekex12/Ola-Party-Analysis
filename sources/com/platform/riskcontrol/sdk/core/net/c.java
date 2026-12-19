package com.platform.riskcontrol.sdk.core.net;

import com.google.protobuf.m0;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class c implements com.platform.riskcontrol.sdk.core.net.a {

    @NotNull
    public static final a a = null;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public c() {
    }

    @Override // com.platform.riskcontrol.sdk.core.net.a
    @NotNull
    public com.platform.riskcontrol.sdk.core.net.a.b a(@NotNull com.platform.riskcontrol.sdk.core.net.a.C0603a r8) throws Exception {
        Intrinsics.checkNotNullParameter(r8, "request");
        HttpURLConnection r0 = null;
        URLConnection r1 = new URL(r8.e()).openConnection();     // Catch: Throwable -> L40
        if (r1 == null) goto L39;
        HttpURLConnection r2 = (HttpURLConnection) r1;     // Catch: Throwable -> L40
        r2.setRequestMethod("POST");     // Catch: Throwable -> L36
        boolean r3 = true;
        r2.setDoInput(true);     // Catch: Throwable -> L36
        r2.setDoOutput(true);     // Catch: Throwable -> L36
        if (r8.a() <= 0) goto L10;
        r2.setConnectTimeout((int) r8.a());     // Catch: Throwable -> L36
    L10:
        if (r8.d() <= 0) goto L12;
        r2.setReadTimeout((int) r8.d());     // Catch: Throwable -> L36
    L12:
        Map<String, String> r4 = r8.b();     // Catch: Throwable -> L36
        if (r4 == null) goto L19;
        Iterator<Map.Entry<String, String>> r5 = r4.entrySet().iterator();     // Catch: Throwable -> L36
    L17:
        if (r5.hasNext() == false) goto L19;
        Map.Entry<String, String> r6 = r5.next();     // Catch: Throwable -> L36
        r2.addRequestProperty(r6.getKey(), r6.getValue());     // Catch: Throwable -> L36
    L19:
        m0 r9 = r8.c();     // Catch: Throwable -> L36
        if (r9 == null) goto L23;
        r9.writeTo(r2.getOutputStream());     // Catch: Throwable -> L36
    L23:
        r2.connect();     // Catch: Throwable -> L36
        int r10 = r2.getResponseCode();     // Catch: Throwable -> L36
        if (200 <= r10) goto L26;
    L28:
        r3 = false;
    L29:
        if (r3 == false) goto L33;
        int r7 = r2.getResponseCode();     // Catch: Throwable -> L36
        InputStream r11 = r2.getInputStream();     // Catch: Throwable -> L36
        Intrinsics.checkNotNullExpressionValue(r11, "conn.inputStream");     // Catch: Throwable -> L36
        com.platform.riskcontrol.sdk.core.net.a.b r12 = new com.platform.riskcontrol.sdk.core.net.a.b(r7, kotlin.io.a.c(r11));     // Catch: Throwable -> L36
        r2.disconnect();
        return r12;
    L33:
        com.platform.riskcontrol.sdk.core.net.a.b r13 = new com.platform.riskcontrol.sdk.core.net.a.b(r2.getResponseCode(), new byte[0]);     // Catch: Throwable -> L36
        r2.disconnect();
        return r13;
    L26:
        if (r10 > 299) goto L28;
    L36:
        th = th;
        r0 = r2;
    L41:
        if (r0 == null) goto L44;
        r0.disconnect();
    L44:
        throw th;
    L39:
        throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");     // Catch: Throwable -> L40
    L40:
        th = th;
        goto L41
    }
}
