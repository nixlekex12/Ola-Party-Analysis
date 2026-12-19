package com.appsflyer.internal;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.appsflyer.AFLogger;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
public final class AFf1mSDK extends AFf1pSDK {
    final ProviderInfo valueOf;
    private final AFb1bSDK values;

    public AFf1mSDK(ProviderInfo r3, Runnable r4, AFb1bSDK r5) {
        super("af_referrer", r3.authority, r4);
        this.values = r5;
        this.valueOf = r3;
    }

    @Nullable
    @VisibleForTesting
    public static ContentProviderClient AFInAppEventParameterName(Context r1, Uri r2) {
    L13:
        return r1.getContentResolver().acquireUnstableContentProviderClient(r2);
    L7:
        e = e;
        String r3 = "[Preinstall]: Failed to acquire unstable content providerClient due to SecurityException";
    L9:
        AFLogger.afErrorLog(r3, e, false);
        return null;
    L5:
        e = th;
        r3 = "[Preinstall]: Failed to acquire unstable content providerClient due to unexpected throwable";
        goto L9
    }

    @Override // com.appsflyer.internal.AFf1pSDK
    public final void values(final Context r2) {
        Runnable r0 = new AnonymousClass3(this, r2);
        this.values.AFKeystoreWrapper().execute(r0);
    }
}
