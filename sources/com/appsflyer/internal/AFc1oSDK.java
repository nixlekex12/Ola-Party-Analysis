package com.appsflyer.internal;

import androidx.annotation.WorkerThread;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerLib;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class AFc1oSDK {

    @NotNull
    public static final AFa1ySDK AFa1ySDK = null;

    @NotNull
    public static String values;

    @NotNull
    public byte[] AFInAppEventParameterName;

    @Nullable
    public Map<String, String> AFInAppEventType;
    public int AFKeystoreWrapper;

    @Metadata
    public static final class AFa1ySDK {
        private AFa1ySDK() {
        }

        public /* synthetic */ AFa1ySDK(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        AFa1ySDK = new AFa1ySDK(null);
        values = "https://%smonitorsdk.%s/remote-debug/exception-manager";
    }

    public AFc1oSDK(@NotNull byte[] r2, @Nullable Map<String, String> r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "");
        this.AFInAppEventParameterName = r2;
        this.AFInAppEventType = r3;
        this.AFKeystoreWrapper = r4;
    }

    @WorkerThread
    public final boolean values() {
        long r7 = System.currentTimeMillis();
        boolean r9 = false;
        HttpURLConnection r10 = null;
        String r0 = String.format(values, new Object[]{AppsFlyerLib.getInstance().getHostPrefix(), AFa1dSDK.AFInAppEventType().getHostName()});     // Catch: Throwable -> L40
        Intrinsics.checkNotNullExpressionValue(r0, "");     // Catch: Throwable -> L40
        Intrinsics.checkNotNullParameter(r0, "");     // Catch: Throwable -> L40
        URLConnection r1 = new URL(r0).openConnection();     // Catch: Throwable -> L40
        if (r1 == null) goto L39;
        HttpURLConnection r11 = (HttpURLConnection) r1;     // Catch: Throwable -> L40
        r11.setRequestMethod("POST");     // Catch: Throwable -> L36
        StringBuilder r12 = new StringBuilder();     // Catch: Throwable -> L36
        r12.append(r11.getRequestMethod());     // Catch: Throwable -> L36
        r12.append(':');     // Catch: Throwable -> L36
        r12.append(r11.getURL());     // Catch: Throwable -> L36
        StringBuilder r2 = new StringBuilder(r12.toString());     // Catch: Throwable -> L36
        r2.append("\n length: ");     // Catch: Throwable -> L36
        r2.append(new String(this.AFInAppEventParameterName, kotlin.text.b.b).length());     // Catch: Throwable -> L36
        Map<String, String> r13 = this.AFInAppEventType;     // Catch: Throwable -> L36
        if (r13 == null) goto L12;
        Iterator<Map.Entry<String, String>> r14 = r13.entrySet().iterator();     // Catch: Throwable -> L36
    L10:
        if (r14.hasNext() == false) goto L12;
        Map.Entry<String, String> r15 = r14.next();     // Catch: Throwable -> L36
        r2.append("\n ");     // Catch: Throwable -> L36
        r2.append(r15.getKey());     // Catch: Throwable -> L36
        r2.append(": ");     // Catch: Throwable -> L36
        r2.append(r15.getValue());     // Catch: Throwable -> L36
    L12:
        StringBuilder r16 = new StringBuilder("HTTP: [");     // Catch: Throwable -> L36
        r16.append(r11.hashCode());     // Catch: Throwable -> L36
        r16.append("] ");     // Catch: Throwable -> L36
        r16.append(r2);     // Catch: Throwable -> L36
        String r3 = r16.toString();     // Catch: Throwable -> L36
        Intrinsics.checkNotNullParameter(r3, "");     // Catch: Throwable -> L36
        AFLogger.afRDLog("[Exception Manager]: ".concat(String.valueOf(r3)));     // Catch: Throwable -> L36
        r11.setInstanceFollowRedirects(false);     // Catch: Throwable -> L36
        r11.setUseCaches(false);     // Catch: Throwable -> L36
        r11.setReadTimeout(this.AFKeystoreWrapper);     // Catch: Throwable -> L36
        r11.setConnectTimeout(this.AFKeystoreWrapper);     // Catch: Throwable -> L36
        r11.addRequestProperty("Content-Type", "application/json");     // Catch: Throwable -> L36
        Map<String, String> r4 = this.AFInAppEventType;     // Catch: Throwable -> L36
        if (r4 == null) goto L18;
        Iterator<Map.Entry<String, String>> r5 = r4.entrySet().iterator();     // Catch: Throwable -> L36
    L16:
        if (r5.hasNext() == false) goto L18;
        Map.Entry<String, String> r17 = r5.next();     // Catch: Throwable -> L36
        r11.addRequestProperty(r17.getKey(), r17.getValue());     // Catch: Throwable -> L36
    L18:
        r11.setDoOutput(true);     // Catch: Throwable -> L36
        r11.setRequestProperty("Content-Length", String.valueOf(this.AFInAppEventParameterName.length));     // Catch: Throwable -> L36
        OutputStream r6 = r11.getOutputStream();     // Catch: Throwable -> L34
        Intrinsics.checkNotNullExpressionValue(r6, "");     // Catch: Throwable -> L34
        if ((r6 instanceof BufferedOutputStream) == false) goto L22;
        BufferedOutputStream r8 = (BufferedOutputStream) r6;     // Catch: Throwable -> L34
    L23:
        r8.write(this.AFInAppEventParameterName);     // Catch: Throwable -> L34
        r8.close();     // Catch: Throwable -> L36
        if (AFc1uSDK.AFa1ySDK.AFInAppEventType(r11) == false) goto L27;
        InputStream r18 = r11.getInputStream();     // Catch: Throwable -> L36
    L28:
        if (r18 == null) goto L31;
        Intrinsics.checkNotNullExpressionValue(r18, "");     // Catch: Throwable -> L36
        BufferedReader r19 = new BufferedReader(new InputStreamReader(r18, kotlin.text.b.b), Segment.SIZE);     // Catch: Throwable -> L36
        String r110 = kotlin.collections.r.r0(TextStreamsKt.e(r19), null, null, null, 0, null, null, 63, null);     // Catch: Throwable -> L36
        r19.close();     // Catch: Throwable -> L36
        if (r110 == null) goto L31;
    L32:
        long r111 = System.currentTimeMillis() - r7;     // Catch: Throwable -> L36
        StringBuilder r20 = new StringBuilder("response code:");     // Catch: Throwable -> L36
        r20.append(r11.getResponseCode());     // Catch: Throwable -> L36
        r20.append(' ');     // Catch: Throwable -> L36
        r20.append(r11.getResponseMessage());     // Catch: Throwable -> L36
        r20.append("\n\tbody:");     // Catch: Throwable -> L36
        r20.append(r110);     // Catch: Throwable -> L36
        r20.append("\n\ttook ");     // Catch: Throwable -> L36
        r20.append(r111);     // Catch: Throwable -> L36
        r20.append("ms");     // Catch: Throwable -> L36
        String r21 = r20.toString();     // Catch: Throwable -> L36
        StringBuilder r112 = new StringBuilder("HTTP: [");     // Catch: Throwable -> L36
        r112.append(r11.hashCode());     // Catch: Throwable -> L36
        r112.append("] ");     // Catch: Throwable -> L36
        r112.append(r21);     // Catch: Throwable -> L36
        String r22 = r112.toString();     // Catch: Throwable -> L36
        Intrinsics.checkNotNullParameter(r22, "");     // Catch: Throwable -> L36
        AFLogger.afRDLog("[Exception Manager]: ".concat(String.valueOf(r22)));     // Catch: Throwable -> L36
        r9 = AFc1uSDK.AFa1ySDK.AFInAppEventType(r11);     // Catch: Throwable -> L36
        r11.disconnect();
    L48:
        return r9;
    L31:
        r110 = "";
        goto L32
    L27:
        r18 = r11.getErrorStream();     // Catch: Throwable -> L36
        goto L28
    L22:
        r8 = new BufferedOutputStream(r6, Segment.SIZE);     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        throw th;     // Catch: Throwable -> L36
    L36:
        th = th;
        r10 = r11;
    L56:
        long r113 = System.currentTimeMillis() - r7;     // Catch: Throwable -> L49
        StringBuilder r23 = new StringBuilder("error: ");     // Catch: Throwable -> L49
        r23.append(th);     // Catch: Throwable -> L49
        r23.append("\n\ttook ");     // Catch: Throwable -> L49
        r23.append(r113);     // Catch: Throwable -> L49
        r23.append("ms\n\t");     // Catch: Throwable -> L49
        r23.append(th.getMessage());     // Catch: Throwable -> L49
        String r24 = r23.toString();     // Catch: Throwable -> L49
        StringBuilder r25 = new StringBuilder("HTTP: [");     // Catch: Throwable -> L49
        if (r10 == null) goto L44;
        int r26 = r10.hashCode();     // Catch: Throwable -> L49
    L45:
        r25.append(r26);     // Catch: Throwable -> L49
        r25.append("] ");     // Catch: Throwable -> L49
        r25.append(r24);     // Catch: Throwable -> L49
        String r27 = r25.toString();     // Catch: Throwable -> L49
        Intrinsics.checkNotNullParameter(r27, "");     // Catch: Throwable -> L49
        AFLogger.afRDLog("[Exception Manager]: ".concat(String.valueOf(r27)));     // Catch: Throwable -> L49
        if (r10 == null) goto L48;
        r10.disconnect();
        goto L48
    L44:
        r26 = 0;
    L49:
        th = move-exception;
        if (r10 == null) goto L52;
        r10.disconnect();
    L52:
        throw th;
    L39:
        throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");     // Catch: Throwable -> L40
    L40:
        th = th;
        goto L56
    }
}
