package com.appsflyer.internal;

import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.ProviderInfo;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public abstract class AFb1nSDK<T> {
    private final String[] AFInAppEventParameterName;
    public final String AFInAppEventType;
    public final AFb1bSDK AFKeystoreWrapper;
    public final FutureTask<T> valueOf;
    public final Context values;

    public AFb1nSDK(Context r3, AFb1bSDK r4, String r5, String... r6) {
        this.valueOf = new FutureTask(new AnonymousClass4(this));
        this.values = r3;
        this.AFInAppEventType = r5;
        this.AFInAppEventParameterName = r6;
        this.AFKeystoreWrapper = r4;
    }

    public final boolean AFInAppEventType() {
        ProviderInfo r1 = this.values.getPackageManager().resolveContentProvider(this.AFInAppEventType, TJ.FLAG_FORCESSE3);     // Catch: NoSuchAlgorithmException -> L9 CertificateException -> L11 Throwable -> L13
        if (r1 == null) goto L18;
        if (Arrays.asList(this.AFInAppEventParameterName).contains(AFa1cSDK.valueOf(this.values.getPackageManager(), ((PackageItemInfo) r1).packageName)) == false) goto L19;
        return true;
    L19:
        return false;
    L18:
        return false;
    L13:
        e = move-exception;
        AFLogger.afErrorLog(e.getMessage(), e);
        return false;
    }

    @Nullable
    public T valueOf() {
        return this.valueOf.get(500, TimeUnit.MILLISECONDS);
    L4:
        e = move-exception;
        AFLogger.afErrorLog(e.getMessage(), e);
        return null;
    }

    protected abstract T values();
}
