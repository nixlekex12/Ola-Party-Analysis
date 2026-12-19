package com.facebook.ads.internal.bridge.gms;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.infer.annotation.Nullsafe;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public class AdvertisingId {
    private final String mId;
    private final boolean mLimitAdTracking;

    public AdvertisingId(String r1, boolean r2) {
        this.mId = r1;
        this.mLimitAdTracking = r2;
    }

    @Nullable
    @SuppressLint({"CatchGeneralException"})
    public static AdvertisingId getAdvertisingIdInfoDirectly(Context r2) {
        AdvertisingIdClient.Info r3 = AdvertisingIdClient.getAdvertisingIdInfo(r2);     // Catch: Throwable -> L8
        if (r3 == null) goto L6;
        return new AdvertisingId(r3.getId(), r3.isLimitAdTrackingEnabled());
    L6:
        return null;
    L11:
        return null;
    }

    public String getId() {
        return this.mId;
    }

    public boolean isLimitAdTracking() {
        return this.mLimitAdTracking;
    }
}
