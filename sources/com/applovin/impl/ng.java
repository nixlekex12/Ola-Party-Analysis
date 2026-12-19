package com.applovin.impl;

import com.applovin.impl.sdk.utils.StringUtils;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class ng {
    private static final AtomicReference a = null;

    static {
        a = new AtomicReference();
    }

    public static String a() {
        return "iabtechlab-Applovin";
    }

    public static String a(com.applovin.impl.sdk.k r7) {
        String r0 = (String) a.get();
        if (StringUtils.isValidString(r0) == false) goto L5;
        return r0;
    L5:
        URL r1 = b();
        BufferedReader r2 = null;
        if (r1 != null) goto L8;
        return null;
    L8:
        StringBuilder r3 = new StringBuilder();
        if (((Boolean) r7.a(oj.M)).booleanValue() == false) goto L54;
        InputStream r4 = r7.D().a(r1.toString(), null, false, new s2());     // Catch: Throwable -> L33
        BufferedReader r5 = new BufferedReader(new InputStreamReader(r4));     // Catch: Throwable -> L26
    L58:
        String r6 = r5.readLine();     // Catch: Throwable -> L20
        if (r6 == null) goto L16;
        r3.append(r6);     // Catch: Throwable -> L20
        r3.append("\n");     // Catch: Throwable -> L20
    L16:
        r5.close();     // Catch: Throwable -> L26
        if (r4 == null) goto L45;
        r4.close();     // Catch: Throwable -> L33
    L45:
        String r8 = r3.toString();
        a.set(r8);
        return r8;
    L20:
        th = move-exception;
        r5.close();     // Catch: Throwable -> L23
    L25:
        throw th;     // Catch: Throwable -> L26
    L23:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        if (r4 != null) goto L60;
    L32:
        throw th;     // Catch: Throwable -> L33
    L60:
        r4.close();     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L33
    L33:
        th = move-exception;
        r7.L().a("OpenMeasurementTestParameters", th);
        r7.B().a("OpenMeasurementTestParameters", "getTestValidationJavaScriptContent", th);
        goto L45
    L54:
        InputStream r9 = r7.D().a(r1.toString(), null, false, new s2());     // Catch: Throwable -> L43
        BufferedReader r10 = new BufferedReader(new InputStreamReader(r9));     // Catch: Throwable -> L47
    L51:
        String r11 = r10.readLine();     // Catch: Throwable -> L42
        if (r11 == null) goto L41;
        r3.append(r11);     // Catch: Throwable -> L42
        r3.append("\n");     // Catch: Throwable -> L42
        goto L51
    L41:
        zp.a(r9, r7);
        zp.a(r10, r7);
    L42:
        r2 = r10;
    L44:
        zp.a(r9, r7);
        zp.a(r2, r7);
    L43:
        r9 = null;
        goto L44
    }

    public static URL b() {
        return new URL("https://compliance.iabtechnologylab.com/compliance-js/omid-validation-verification-script-v1-APPLOVIN-01102024.js");
    L4:
        return null;
    }

    public static String c() {
        return "iabtechlab.com-omid";
    }
}
