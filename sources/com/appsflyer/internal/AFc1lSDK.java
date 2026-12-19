package com.appsflyer.internal;

import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.components.network.http.exceptions.HttpException;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class AFc1lSDK {
    private final int values;

    public AFc1lSDK(int r1) {
        this.values = r1;
    }

    @NonNull
    private static String AFInAppEventType(HttpURLConnection r4, boolean r5) throws IOException {
        InputStreamReader r0 = null;
        if (r5 == false) goto L5;
        InputStream r6 = r4.getInputStream();     // Catch: Throwable -> L24
    L6:
        if (r6 != null) goto L9;
        return "";
    L9:
        StringBuilder r7 = new StringBuilder();     // Catch: Throwable -> L24
        InputStreamReader r1 = new InputStreamReader(r6, Charset.defaultCharset());     // Catch: Throwable -> L24
        BufferedReader r8 = new BufferedReader(r1);     // Catch: Throwable -> L22
        boolean r2 = true;
    L31:
        String r3 = r8.readLine();     // Catch: Throwable -> L20
        if (r3 == null) goto L17;
        if (r2 == true) goto L16;
        r7.append('\n');     // Catch: Throwable -> L20
    L16:
        r7.append(r3);     // Catch: Throwable -> L20
        r2 = false;
        goto L31
    L17:
        String r9 = r7.toString();     // Catch: Throwable -> L20
        r1.close();
        r8.close();
        return r9;
    L20:
        th = move-exception;
        r0 = r1;
        BufferedReader r10 = r8;
        th = th;
    L26:
        if (r0 == null) goto L28;
        r0.close();
    L28:
        if (r10 == null) goto L30;
        r10.close();
    L30:
        throw th;
    L22:
        th = th;
        r10 = null;
        r0 = r1;
        goto L26
    L5:
        r6 = r4.getErrorStream();     // Catch: Throwable -> L24
    L24:
        th = th;
        r10 = null;
        goto L26
    }

    public final AFc1fSDK<String> values(AFb1zSDK r21) throws IOException {
        long r6 = System.currentTimeMillis();
        byte[] r0 = r21.valueOf();     // Catch: Throwable -> L73 Exception -> L75
        StringBuilder r11 = new StringBuilder();     // Catch: Throwable -> L73 Exception -> L75
        r11.append(r21.values);     // Catch: Throwable -> L73 Exception -> L75
        r11.append(":");     // Catch: Throwable -> L73 Exception -> L75
        r11.append(r21.AFInAppEventParameterName);     // Catch: Throwable -> L73 Exception -> L75
        StringBuilder r10 = new StringBuilder(r11.toString());     // Catch: Throwable -> L73 Exception -> L75
        byte[] r12 = r21.valueOf();     // Catch: Throwable -> L73 Exception -> L75
        if (r12 != null) goto L91;
    L15:
        Iterator<Map.Entry<String, String>> r13 = r21.valueOf.entrySet().iterator();     // Catch: Throwable -> L73 Exception -> L75
    L17:
        if (r13.hasNext() == false) goto L20;
        Map.Entry<String, String> r14 = r13.next();     // Catch: Throwable -> L11 Exception -> L13
        r10.append("\n ");     // Catch: Throwable -> L11 Exception -> L13
        r10.append(r14.getKey());     // Catch: Throwable -> L11 Exception -> L13
        r10.append(": ");     // Catch: Throwable -> L11 Exception -> L13
        r10.append(r14.getValue());     // Catch: Throwable -> L11 Exception -> L13
    L13:
        e = e;
        HttpURLConnection r8 = null;
    L83:
        AFc1mSDK r7 = new AFc1mSDK(System.currentTimeMillis() - r6);     // Catch: Throwable -> L79
        StringBuilder r9 = new StringBuilder("error: ");     // Catch: Throwable -> L79
        r9.append(e);     // Catch: Throwable -> L79
        r9.append("\n took ");     // Catch: Throwable -> L79
        r9.append(r7.AFInAppEventType);     // Catch: Throwable -> L79
        r9.append("ms");     // Catch: Throwable -> L79
        String r2 = r9.toString();     // Catch: Throwable -> L79
        StringBuilder r3 = new StringBuilder("HTTP: [");     // Catch: Throwable -> L79
        r3.append(r21.hashCode());     // Catch: Throwable -> L79
        r3.append("] ");     // Catch: Throwable -> L79
        r3.append(r2);     // Catch: Throwable -> L79
        AFLogger.afErrorLog(r3.toString(), e, false, false);     // Catch: Throwable -> L79
        throw new HttpException(e, r7);     // Catch: Throwable -> L79
    L79:
        th = th;
    L80:
        if (r8 == null) goto L82;
        r8.disconnect();
    L82:
        throw th;
    L11:
        th = th;
        r8 = null;
        goto L80
    L20:
        StringBuilder r15 = new StringBuilder("HTTP: [");     // Catch: Throwable -> L73 Exception -> L75
        r15.append(r21.hashCode());     // Catch: Throwable -> L73 Exception -> L75
        r15.append("] ");     // Catch: Throwable -> L73 Exception -> L75
        r15.append(r10);     // Catch: Throwable -> L73 Exception -> L75
        AFLogger.afDebugLog(r15.toString());     // Catch: Throwable -> L73 Exception -> L75
        HttpURLConnection r16 = (HttpURLConnection) new URL(r21.AFInAppEventParameterName).openConnection();     // Catch: Throwable -> L73 Exception -> L75
        r16.setRequestMethod(r21.values);     // Catch: Throwable -> L67 Exception -> L70
        if (r21.AFInAppEventParameterName() == false) goto L25;
        r16.setUseCaches(false);     // Catch: Throwable -> L67 Exception -> L70
    L25:
        if (r21.AFInAppEventType() == true) goto L95;
        r16.setInstanceFollowRedirects(false);     // Catch: Throwable -> L67 Exception -> L70
    L95:
        int r17 = this.values;     // Catch: Throwable -> L63 Exception -> L65
        int r18 = r21.afDebugLog;     // Catch: Throwable -> L63 Exception -> L65
        if (r18 == (-1)) goto L31;
        r17 = r18;
    L31:
        r16.setConnectTimeout(r17);     // Catch: Throwable -> L63 Exception -> L65
        r16.setReadTimeout(r17);     // Catch: Throwable -> L63 Exception -> L65
        if (r21.values() == false) goto L34;
        String r19 = "application/octet-stream";
    L35:
        r16.addRequestProperty("Content-Type", r19);     // Catch: Throwable -> L63 Exception -> L65
        Iterator<Map.Entry<String, String>> r110 = r21.valueOf.entrySet().iterator();     // Catch: Throwable -> L63 Exception -> L65
    L37:
        if (r110.hasNext() == false) goto L39;
        Map.Entry<String, String> r111 = r110.next();     // Catch: Throwable -> L63 Exception -> L65
        r16.setRequestProperty(r111.getKey(), r111.getValue());     // Catch: Throwable -> L63 Exception -> L65
        goto L37
    L39:
        boolean r112 = true;
        if (r0 == null) goto L53;
        r16.setDoOutput(true);     // Catch: Throwable -> L63 Exception -> L65
        StringBuilder r113 = new StringBuilder();     // Catch: Throwable -> L63 Exception -> L65
        r113.append(r0.length);     // Catch: Throwable -> L63 Exception -> L65
        r16.setRequestProperty("Content-Length", r113.toString());     // Catch: Throwable -> L63 Exception -> L65
        BufferedOutputStream r114 = new BufferedOutputStream(r16.getOutputStream());     // Catch: Throwable -> L47
        r114.write(r0);     // Catch: Throwable -> L45
        r114.close();     // Catch: Throwable -> L63 Exception -> L65
    L45:
        th = th;
        BufferedOutputStream r20 = r114;
    L49:
        if (r20 == null) goto L51;
        r20.close();     // Catch: Throwable -> L63 Exception -> L65
    L51:
        throw th;     // Catch: Throwable -> L63 Exception -> L65
    L47:
        th = th;
        r20 = null;
    L53:
        if ((r16.getResponseCode() / 100) == 2) goto L57;
        r112 = false;
    L57:
        if (r21.AFKeystoreWrapper() == false) goto L59;
        String r115 = AFInAppEventType(r16, r112);     // Catch: Throwable -> L63 Exception -> L65
    L60:
        AFc1mSDK r1 = new AFc1mSDK(System.currentTimeMillis() - r6);     // Catch: Throwable -> L63 Exception -> L65
        StringBuilder r116 = new StringBuilder("response code:");     // Catch: Throwable -> L63 Exception -> L65
        r116.append(r16.getResponseCode());     // Catch: Throwable -> L63 Exception -> L65
        r116.append(" ");     // Catch: Throwable -> L63 Exception -> L65
        r116.append(r16.getResponseMessage());     // Catch: Throwable -> L63 Exception -> L65
        r116.append("\n body:");     // Catch: Throwable -> L63 Exception -> L65
        r116.append(r115);     // Catch: Throwable -> L63 Exception -> L65
        r116.append("\n took ");     // Catch: Throwable -> L63 Exception -> L65
        r116.append(r1.AFInAppEventType);     // Catch: Throwable -> L63 Exception -> L65
        r116.append("ms");     // Catch: Throwable -> L63 Exception -> L65
        String r22 = r116.toString();     // Catch: Throwable -> L63 Exception -> L65
        StringBuilder r23 = new StringBuilder("HTTP: [");     // Catch: Throwable -> L63 Exception -> L65
        r23.append(r21.hashCode());     // Catch: Throwable -> L63 Exception -> L65
        r23.append("] ");     // Catch: Throwable -> L63 Exception -> L65
        r23.append(r22);     // Catch: Throwable -> L63 Exception -> L65
        AFLogger.afDebugLog(r23.toString());     // Catch: Throwable -> L63 Exception -> L65
        HashMap r24 = new HashMap(r16.getHeaderFields());     // Catch: Throwable -> L63 Exception -> L65
        r24.remove(null);     // Catch: Throwable -> L63 Exception -> L65
        AFc1fSDK<String> r25 = new AFc1fSDK(r115, r16.getResponseCode(), r112, r24, r1);     // Catch: Throwable -> L63 Exception -> L65
        r16.disconnect();
        return r25;
    L59:
        r115 = "";
        goto L60
    L34:
        r19 = "application/json";
    L65:
        e = e;
    L72:
        r8 = r16;
    L63:
        th = th;
    L69:
        r8 = r16;
    L70:
        e = e;
    L67:
        th = th;
        goto L69
    L91:
        if (r21.values() == false) goto L8;
        String r117 = "<encrypted>";
    L9:
        r10.append("\n payload: ");     // Catch: Throwable -> L11 Exception -> L13
        r10.append(r117);     // Catch: Throwable -> L11 Exception -> L13
        goto L15
    L8:
        r117 = new String(r12, Charset.defaultCharset());     // Catch: Throwable -> L11 Exception -> L13
    L75:
        e = e;
        r8 = null;
    L73:
        th = th;
        r8 = null;
        goto L80
    }
}
