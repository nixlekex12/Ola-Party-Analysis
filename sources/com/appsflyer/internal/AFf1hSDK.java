package com.appsflyer.internal;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class AFf1hSDK extends AFf1lSDK {
    private final AFb1bSDK valueOf;

    public AFf1hSDK(Runnable r3, AFb1bSDK r4) {
        super("store", "samsung", r3);
        this.valueOf = r4;
    }

    @Override // com.appsflyer.internal.AFf1pSDK
    public final void values(final Context r8) {
        final AFb1bSDK r3 = this.valueOf;
        final String[] r5 = {"FBA3AF4E7757D9016E953FB3EE4671CA2BD9AF725F9A53D52ED4A38EAAA08901"};
        final String r4 = "com.sec.android.app.samsungapps.referrer";
        valueOf(r8, new AnonymousClass5(this, r8, r3, r4, r5));
    }
}
