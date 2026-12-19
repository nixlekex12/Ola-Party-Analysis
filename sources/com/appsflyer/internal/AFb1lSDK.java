package com.appsflyer.internal;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class AFb1lSDK implements AFe1tSDK {

    @Nullable
    public static Application valueOf;

    @NotNull
    private final Application AFKeystoreWrapper;

    public AFb1lSDK() {
    }

    public AFb1lSDK(Context r2) {
        Intrinsics.checkNotNullParameter(r2, "");
        Context r3 = r2.getApplicationContext();
        if (r3 == null) goto L7;
        this.AFKeystoreWrapper = (Application) r3;
        return;
    L7:
        throw new NullPointerException("null cannot be cast to non-null type android.app.Application");
    }

    @Override // com.appsflyer.internal.AFe1tSDK
    @NotNull
    public final String AFKeystoreWrapper() {
        StatFs r0 = new StatFs(Environment.getDataDirectory().getAbsolutePath());
        long r1 = r0.getBlockSizeLong();
        long r3 = r0.getAvailableBlocksLong() * r1;
        long r5 = r0.getBlockCountLong() * r1;
        double r2 = Math.pow(2.0d, 20.0d);
        long r4 = (long) (r3 / r2);
        StringBuilder r6 = new StringBuilder();
        r6.append(r4);
        r6.append('/');
        r6.append((long) (r5 / r2));
        return r6.toString();
    }

    @Override // com.appsflyer.internal.AFe1tSDK
    @org.jetbrains.annotations.Nullable
    public final String valueOf() throws CertificateException, NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        return AFa1cSDK.valueOf(this.AFKeystoreWrapper.getPackageManager(), this.AFKeystoreWrapper.getPackageName());
    }

    @Override // com.appsflyer.internal.AFe1tSDK
    public final long values() {
        return System.currentTimeMillis() - SystemClock.elapsedRealtime();
    }
}
