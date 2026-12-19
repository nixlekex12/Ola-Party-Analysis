package com.appsflyer.internal;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class AFf1oSDK extends AFf1lSDK {
    private final AFb1bSDK values;

    public AFf1oSDK(Runnable r3, AFb1bSDK r4) {
        super("store", "huawei", r3);
        this.values = r4;
    }

    @Override // com.appsflyer.internal.AFf1pSDK
    public final void values(final Context r8) {
        final AFb1bSDK r3 = this.values;
        final String[] r5 = {"FFE391E0EA186D0734ED601E4E70E3224B7309D48E2075BAC46D8C667EAE7212", "3BAF59A2E5331C30675FAB35FF5FFF0D116142D3D4664F1C3CB804068B40614F"};
        final String r4 = "com.huawei.appmarket.commondata";
        valueOf(r8, new AnonymousClass3(this, r8, r3, r4, r5));
    }
}
