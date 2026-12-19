package com.tp.vast;

import android.content.Context;
import com.tp.adx.sdk.util.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public class VastManagerFactory {
    public static VastManagerFactory instance;

    static {
        instance = new VastManagerFactory();
    }

    public VastManagerFactory() {
    }

    public static VastManager create(Context r2) {
        Preconditions.checkNotNull(r2, "context cannot be null");
        return instance.internalCreate(r2, true);
    }

    public static VastManager create(Context r1, boolean r2) {
        Preconditions.checkNotNull(r1, "context cannot be null");
        return instance.internalCreate(r1, r2);
    }

    @Deprecated
    public static void setInstance(VastManagerFactory r0) {
        instance = r0;
    }

    public VastManager internalCreate(Context r2, boolean r3) {
        Preconditions.checkNotNull(r2, "context cannot be null");
        return new VastManager(r2, r3);
    }
}
