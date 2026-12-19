package com.huawei.agconnect.config.impl;

import android.util.Log;
import com.huawei.agconnect.AGCRoutePolicy;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class Utils {
    public Utils() {
    }

    public static void closeQuietly(Closeable r1) {
        if (r1 == null) goto L9;
        r1.close();     // Catch: IOException -> L5
        return;
    L5:
        Log.e("Utils", "Exception when closing the 'Closeable'.");
        return;
    }

    public static void copy(Reader r1, Writer r2) throws IOException {
        copy(r1, r2, new char[4096]);
    }

    public static void copy(Reader r2, Writer r3, char[] r4) throws IOException {
    L2:
        int r0 = r2.read(r4);
        if ((-1) == r0) goto L5;
        r3.write(r4, 0, r0);
        goto L2
    }

    public static Map<String, String> fixKeyPathMap(Map<String, String> r3) {
        HashMap r0 = new HashMap();
        Iterator<Map.Entry<String, String>> r4 = r3.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Map.Entry<String, String> r1 = r4.next();
        r0.put(fixPath(r1.getKey()), r1.getValue());
        goto L4
    L6:
        return r0;
    }

    public static String fixPath(String r3) {
        int r1 = 0;
        if (r3.length() <= 0) goto L8;
    L5:
        if (r3.charAt(r1) != '/') goto L8;
        r1 = r1 + 1;
    L8:
        return "/" + r3.substring(r1);
    }

    public static AGCRoutePolicy getRoutePolicyFromJson(String r2, String r3) {
        if (r2 == null) goto L32;
        byte r0 = -1;
        switch(r2.hashCode()) {
            case 2155: goto L19;
            case 2177: goto L15;
            case 2627: goto L11;
            case 2644: goto L7;
            default: goto L22;
        };
    L22:
        switch(r0) {
            case 0: goto L31;
            case 1: goto L29;
            case 2: goto L27;
            case 3: goto L25;
            default: goto L32;
        };
    L25:
        return AGCRoutePolicy.SINGAPORE;
    L27:
        return AGCRoutePolicy.RUSSIA;
    L29:
        return AGCRoutePolicy.GERMANY;
    L31:
        return AGCRoutePolicy.CHINA;
    L7:
        if (r2.equals("SG") == false) goto L22;
        r0 = 3;
        goto L22
    L11:
        if (r2.equals("RU") == false) goto L22;
        r0 = 2;
        goto L22
    L15:
        if (r2.equals("DE") == false) goto L22;
        r0 = 1;
        goto L22
    L19:
        if (r2.equals("CN") == false) goto L22;
        r0 = 0;
    L32:
        if (r3 == null) goto L50;
        if (r3.contains("connect-drcn") == false) goto L38;
        return AGCRoutePolicy.CHINA;
    L38:
        if (r3.contains("connect-dre") == false) goto L42;
        return AGCRoutePolicy.GERMANY;
    L42:
        if (r3.contains("connect-drru") == false) goto L46;
        return AGCRoutePolicy.RUSSIA;
    L46:
        if (r3.contains("connect-dra") == false) goto L50;
        return AGCRoutePolicy.SINGAPORE;
    L50:
        return AGCRoutePolicy.UNKNOWN;
    }

    public static String toString(InputStream r2, String r3) throws UnsupportedEncodingException, IOException {
        StringWriter r0 = new StringWriter();
        copy(new InputStreamReader(r2, r3), r0);
        return r0.toString();
    }
}
