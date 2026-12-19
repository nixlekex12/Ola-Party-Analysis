package com.appsflyer.internal;

import android.net.TrafficStats;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class AFa1rSDK {
    private final AFb1ySDK AFInAppEventType;
    private final AFe1iSDK AFKeystoreWrapper;

    public interface AFa1vSDK {
        void AFKeystoreWrapper(String r1);

        void valueOf(@Nullable String r1, @Nullable String r2, @Nullable String r3);
    }

    AFa1rSDK() {
    }

    public AFa1rSDK(AFe1iSDK r1, AFb1ySDK r2) {
        this.AFKeystoreWrapper = r1;
        this.AFInAppEventType = r2;
    }

    public final HttpURLConnection valueOf(String r18) {
        String r2 = "";
        AFe1iSDK r0 = this.AFKeystoreWrapper;
        String r3 = r0.afErrorLog;
        String r1 = AFa1tSDK.AFInAppEventParameterName(r0.valueOf()).toString();
        boolean r4 = this.AFKeystoreWrapper.AFVersionDeclaration();
        boolean r5 = this.AFKeystoreWrapper.afErrorLogForExcManagerOnly();
        boolean r6 = this.AFKeystoreWrapper.AFLogger$LogLevel();
        boolean r7 = this.AFKeystoreWrapper.values();
        byte[] r8 = r1.getBytes(Charset.defaultCharset());
        HttpURLConnection r9 = null;
        if (r4 == false) goto L5;
        return null;
    L5:
        boolean r10 = true;
        URL r11 = new URL(r3);     // Catch: Throwable -> L45
        if (r6 == false) goto L13;
        this.AFInAppEventType.AFInAppEventType(r11.toString(), r1);     // Catch: Throwable -> L45
        int r12 = r1.getBytes(Charset.defaultCharset()).length;     // Catch: Throwable -> L45
        StringBuilder r13 = new StringBuilder("call = ");     // Catch: Throwable -> L45
        r13.append(r11);     // Catch: Throwable -> L45
        r13.append("; size = ");     // Catch: Throwable -> L45
        r13.append(r12);     // Catch: Throwable -> L45
        r13.append(" byte");     // Catch: Throwable -> L45
        if (r12 <= 1) goto L11;
        String r14 = "s";
    L12:
        r13.append(r14);     // Catch: Throwable -> L45
        r13.append("; body = ");     // Catch: Throwable -> L45
        r13.append(r1);     // Catch: Throwable -> L45
        AFc1qSDK.AFInAppEventParameterName(r13.toString());     // Catch: Throwable -> L45
        goto L13
    L11:
        r14 = "";
    L13:
        TrafficStats.setThreadStatsTag("AppsFlyer".hashCode());     // Catch: Throwable -> L45
        HttpURLConnection r15 = (HttpURLConnection) r11.openConnection();     // Catch: Throwable -> L45
        r15.setReadTimeout(30000);     // Catch: Throwable -> L43
        r15.setConnectTimeout(30000);     // Catch: Throwable -> L43
        r15.setRequestMethod("POST");     // Catch: Throwable -> L43
        r15.setDoInput(true);     // Catch: Throwable -> L43
        r15.setDoOutput(true);     // Catch: Throwable -> L43
        if (r7 == false) goto L18;
        String r16 = "application/octet-stream";
    L19:
        r15.setRequestProperty("Content-Type", r16);     // Catch: Throwable -> L43
        OutputStream r17 = r15.getOutputStream();     // Catch: Throwable -> L43
        if (r7 == true) goto L53;
    L34:
        r17.write(r8);     // Catch: Throwable -> L43
        r17.close();     // Catch: Throwable -> L43
        r15.connect();     // Catch: Throwable -> L43
        int r19 = r15.getResponseCode();     // Catch: Throwable -> L43
        if (r5 == false) goto L37;
        r2 = AFa1dSDK.AFInAppEventType(r15);     // Catch: Throwable -> L43
    L37:
        if (r6 == false) goto L40;
        this.AFInAppEventType.AFInAppEventType(r11.toString(), r19, r2);     // Catch: Throwable -> L43
    L40:
        if (r19 != 200) goto L47;
        AFLogger.afInfoLog("Status 200 ok");     // Catch: Throwable -> L43
        r10 = false;
    L47:
        StringBuilder r20 = new StringBuilder("Connection ");
        if (r10 == false) goto L50;
        String r21 = "error";
    L51:
        r20.append(r21);
        r20.append(": ");
        r20.append(r2);
        AFLogger.afInfoLog(r20.toString());
        return r15;
    L50:
        r21 = "call succeeded";
        goto L51
    L53:
        Object r22 = ((Class) com.appsflyer.internal.AFa1vSDK.AFInAppEventType((ViewConfiguration.getPressedStateDuration() >> 16) + 37, 37 - (ViewConfiguration.getScrollBarSize() >> 8), (char) (24171 - (ViewConfiguration.getFadingEdgeLength() >> 16)))).getMethod("valueOf", new Class[]{String.class}).invoke(null, new Object[]{r18});     // Catch: Throwable -> L29
    L58:
        r8 = (byte[]) ((Class) com.appsflyer.internal.AFa1vSDK.AFInAppEventType(37 - View.MeasureSpec.makeMeasureSpec(0, 0), 37 - (ViewConfiguration.getScrollBarSize() >> 8), (char) (24171 - View.getDefaultSize(0, 0)))).getDeclaredMethod("AFKeystoreWrapper", new Class[]{byte[].class}).invoke(r22, new Object[]{r8});     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        Throwable r23 = th.getCause();     // Catch: Throwable -> L43
        if (r23 == null) goto L28;
        throw r23;     // Catch: Throwable -> L43
    L28:
        throw th;     // Catch: Throwable -> L43
    L29:
        th = move-exception;
        Throwable r24 = th.getCause();     // Catch: Throwable -> L43
        if (r24 == null) goto L33;
        throw r24;     // Catch: Throwable -> L43
    L33:
        throw th;     // Catch: Throwable -> L43
    L18:
        r16 = "application/json";
    L43:
        th = th;
        r9 = r15;
    L46:
        AFLogger.afErrorLog("Error while calling ".concat(String.valueOf(r3)), th);
        r15 = r9;
    L45:
        th = th;
        goto L46
    }
}
