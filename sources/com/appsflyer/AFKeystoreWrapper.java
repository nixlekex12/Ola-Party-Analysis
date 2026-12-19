package com.appsflyer;

import android.content.Context;
import android.os.Build;
import android.security.KeyPairGeneratorSpec;
import android.security.keystore.KeyGenParameterSpec$Builder;
import com.appsflyer.internal.AFa1cSDK;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.IOException;
import java.math.BigInteger;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Calendar;
import java.util.Enumeration;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes.dex */
public class AFKeystoreWrapper {
    public final Object AFInAppEventParameterName;
    public int AFInAppEventType;
    public KeyStore AFKeystoreWrapper;
    public String valueOf;
    private Context values;

    public AFKeystoreWrapper(Context r2) {
        this.AFInAppEventParameterName = new Object();
        this.values = r2;
        this.valueOf = "";
        this.AFInAppEventType = 0;
        AFLogger.afInfoLog("Initialising KeyStore..");
        KeyStore r3 = KeyStore.getInstance("AndroidKeyStore");     // Catch: KeyStoreException -> L5 Throwable -> L7 NoSuchAlgorithmException -> L9 IOException -> L11
        this.AFKeystoreWrapper = r3;     // Catch: KeyStoreException -> L5 Throwable -> L7 NoSuchAlgorithmException -> L9 IOException -> L11
        r3.load(null);     // Catch: KeyStoreException -> L5 Throwable -> L7 NoSuchAlgorithmException -> L9 IOException -> L11
        return;
    L7:
        e = move-exception;
        AFLogger.afErrorLog("Couldn't load keystore instance of type: AndroidKeyStore", e);
    }

    private static boolean AFKeystoreWrapper(String r1) {
        return r1.startsWith("com.appsflyer");
    }

    public final String AFInAppEventParameterName() {
        StringBuilder r0 = new StringBuilder();
        r0.append("com.appsflyer,");
        Object r1 = this.AFInAppEventParameterName;
        monitor-enter(r1);
        r0.append("KSAppsFlyerId=");     // Catch: Throwable -> L8
        r0.append(this.valueOf);     // Catch: Throwable -> L8
        r0.append(",");     // Catch: Throwable -> L8
        r0.append("KSAppsFlyerRICounter=");     // Catch: Throwable -> L8
        r0.append(this.AFInAppEventType);     // Catch: Throwable -> L8
        monitor-exit(r1);     // Catch: Throwable -> L8
        return r0.toString();
    L8:
        th = move-exception;
        throw th;
    }

    public final String AFInAppEventType() {
        Object r0 = this.AFInAppEventParameterName;
        monitor-enter(r0);
        String r1 = this.valueOf;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public final boolean AFKeystoreWrapper() {
        Object r0 = this.AFInAppEventParameterName;
        monitor-enter(r0);
        KeyStore r1 = this.AFKeystoreWrapper;     // Catch: Throwable -> L31
        boolean r2 = true;
        if (r1 != null) goto L38;
    L28:
        r2 = false;
    L29:
        monitor-exit(r0);     // Catch: Throwable -> L31
        return r2;
    L38:
        Enumeration<String> r3 = r1.aliases();     // Catch: Throwable -> L25
    L9:
        if (r3.hasMoreElements() == false) goto L28;
        String r4 = r3.nextElement();     // Catch: Throwable -> L25
        if (r4 == null) goto L9;
        if (AFKeystoreWrapper(r4) == false) goto L9;
        String[] r5 = r4.split(",");     // Catch: Throwable -> L25
        if (r5.length != 3) goto L28;
        AFLogger.afInfoLog("Found a matching AF key with alias:\n".concat(r4));     // Catch: Throwable -> L25
        String[] r6 = r5[1].trim().split(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: Throwable -> L23
        String[] r7 = r5[2].trim().split(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: Throwable -> L23
        if (r6.length != 2) goto L29;
        if (r7.length != 2) goto L29;
        this.valueOf = r6[1].trim();     // Catch: Throwable -> L23
        this.AFInAppEventType = Integer.parseInt(r7[1].trim());     // Catch: Throwable -> L23
    L23:
        th = th;
    L27:
        StringBuilder r8 = new StringBuilder("Couldn't list KeyStore Aliases: ");     // Catch: Throwable -> L31
        r8.append(th.getClass().getName());     // Catch: Throwable -> L31
        AFLogger.afErrorLog(r8.toString(), th);     // Catch: Throwable -> L31
    L25:
        th = th;
        r2 = false;
    L31:
        th = move-exception;
        throw th;
    }

    public final int valueOf() {
        Object r0 = this.AFInAppEventParameterName;
        monitor-enter(r0);
        int r1 = this.AFInAppEventType;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public final void valueOf(String r7) {
        AFLogger.afInfoLog("Creating a new key with alias: ".concat(String.valueOf(r7)));
        Calendar r0 = Calendar.getInstance();     // Catch: Throwable -> L20
        Calendar r1 = Calendar.getInstance();     // Catch: Throwable -> L20
        r1.add(1, 5);     // Catch: Throwable -> L20
        AlgorithmParameterSpec r2 = null;
        Object r3 = this.AFInAppEventParameterName;     // Catch: Throwable -> L20
        monitor-enter(r3);     // Catch: Throwable -> L20
    L17:
        th = move-exception;
        throw th;     // Catch: Throwable -> L20
    L6:
        if (this.AFKeystoreWrapper.containsAlias(r7) == false) goto L8;
        AFLogger.afInfoLog("Alias already exists: ".concat(String.valueOf(r7)));     // Catch: Throwable -> L17
    L15:
        monitor-exit(r3);     // Catch: Throwable -> L17
        return;
    L8:
        if (Build.VERSION.SDK_INT < 23) goto L11;
        r2 = e.a(d.a(c.a(b.a(a.a(new KeyGenParameterSpec$Builder(r7, 3), new X500Principal("CN=AndroidSDK, O=AppsFlyer")), BigInteger.ONE), r0.getTime()), r1.getTime()));     // Catch: Throwable -> L17
    L13:
        KeyPairGenerator r8 = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");     // Catch: Throwable -> L17
        r8.initialize(r2);     // Catch: Throwable -> L17
        r8.generateKeyPair();     // Catch: Throwable -> L17
        goto L15
    L11:
        if (AFa1cSDK.valueOf() == true) goto L13;
        r2 = new KeyPairGeneratorSpec.Builder(this.values).setAlias(r7).setSubject(new X500Principal("CN=AndroidSDK, O=AppsFlyer")).setSerialNumber(BigInteger.ONE).setStartDate(r0.getTime()).setEndDate(r1.getTime()).build();     // Catch: Throwable -> L17
    L20:
        th = move-exception;
        StringBuilder r4 = new StringBuilder("Exception ");
        r4.append(th.getMessage());
        r4.append(" occurred");
        AFLogger.afErrorLog(r4.toString(), th);
    }
}
