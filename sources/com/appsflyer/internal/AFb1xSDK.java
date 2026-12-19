package com.appsflyer.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes.dex */
public final class AFb1xSDK {
    private static String valueOf;

    static {
    }

    public AFb1xSDK() {
    }

    private static String AFKeystoreWrapper(File r6) {
        RandomAccessFile r1 = null;
        byte[] r2 = null;
        r1 = null;
        RandomAccessFile r3 = new RandomAccessFile(r6, "r");     // Catch: Throwable -> L13 IOException -> L15
        r2 = new byte[(int) r3.length()];     // Catch: Throwable -> L9 IOException -> L11
        r3.readFully(r2);     // Catch: Throwable -> L9 IOException -> L11
        r3.close();     // Catch: Throwable -> L9 IOException -> L11
        r3.close();     // Catch: IOException -> L7
    L25:
        if (r2 != null) goto L29;
        r2 = new byte[0];
    L29:
        return new String(r2, Charset.defaultCharset());
    L7:
        e = move-exception;
        AFLogger.afErrorLog("Exception while trying to close the InstallationFile", e);
        goto L25
    L11:
        e = e;
        byte[] r4 = r2;
        r1 = r3;
    L17:
        AFLogger.afErrorLog("Exception while reading InstallationFile: ", e);     // Catch: Throwable -> L13
        if (r1 != null) goto L38;
    L23:
        r2 = r4;
        goto L25
    L38:
        r1.close();     // Catch: IOException -> L21
    L21:
        e = move-exception;
        AFLogger.afErrorLog("Exception while trying to close the InstallationFile", e);
    L9:
        th = th;
        r1 = r3;
    L30:
        if (r1 != null) goto L41;
    L35:
        throw th;
    L41:
        r1.close();     // Catch: IOException -> L33
    L33:
        e = move-exception;
        AFLogger.afErrorLog("Exception while trying to close the InstallationFile", e);
    L15:
        e = e;
        r4 = null;
    L13:
        th = th;
        goto L30
    }

    public static synchronized String values(WeakReference<Context> r4) {
        monitor-enter(AFb1xSDK.class);
    L32:
        th = move-exception;
        throw th;
    L5:
        if (r4.get() != null) goto L10;
        String r5 = valueOf;     // Catch: Throwable -> L32
        monitor-exit(AFb1xSDK.class);
        return r5;
    L10:
        if (valueOf != null) goto L29;
        String r2 = null;
        if (r4.get() == null) goto L15;
        r2 = AFa1dSDK.AFInAppEventParameterName(r4.get()).getString("AF_INSTALLATION", null);     // Catch: Throwable -> L32
    L15:
        if (r2 == null) goto L35;
        valueOf = r2;     // Catch: Throwable -> L32
    L27:
        if (valueOf == null) goto L29;
        AppsFlyerProperties.getInstance().set("uid", valueOf);     // Catch: Throwable -> L32
        goto L29
    L35:
        File r1 = new File(r4.get().getFilesDir(), "AF_INSTALLATION");     // Catch: Exception -> L24 Throwable -> L32
        if (r1.exists() == true) goto L21;
        long r3 = System.currentTimeMillis();     // Catch: Exception -> L24 Throwable -> L32
        StringBuilder r6 = new StringBuilder();     // Catch: Exception -> L24 Throwable -> L32
        r6.append(r3);     // Catch: Exception -> L24 Throwable -> L32
        r6.append("-");     // Catch: Exception -> L24 Throwable -> L32
        r6.append(Math.abs(new SecureRandom().nextLong()));     // Catch: Exception -> L24 Throwable -> L32
        valueOf = r6.toString();     // Catch: Exception -> L24 Throwable -> L32
    L22:
        String r7 = valueOf;     // Catch: Exception -> L24 Throwable -> L32
        SharedPreferences.Editor r8 = AFa1dSDK.AFInAppEventParameterName(r4.get()).edit();     // Catch: Exception -> L24 Throwable -> L32
        r8.putString("AF_INSTALLATION", r7);     // Catch: Exception -> L24 Throwable -> L32
        r8.apply();     // Catch: Exception -> L24 Throwable -> L32
    L21:
        valueOf = AFKeystoreWrapper(r1);     // Catch: Exception -> L24 Throwable -> L32
        r1.delete();     // Catch: Exception -> L24 Throwable -> L32
    L24:
        e = move-exception;
        AFLogger.afErrorLog("Error getting AF unique ID", e);     // Catch: Throwable -> L32
    L29:
        String r9 = valueOf;     // Catch: Throwable -> L32
        monitor-exit(AFb1xSDK.class);
        return r9;
    }
}
