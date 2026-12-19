package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.privacysandbox.ads.adservices.java.topics.TopicsManagerFutures;

/* JADX INFO: loaded from: classes3.dex */
public final class zzehj {
    private final Context zza;

    zzehj(Context r1) {
        this.zza = r1;
    }

    public final com.google.common.util.concurrent.m zza(boolean r3) {
        androidx.privacysandbox.ads.adservices.topics.a r4 = new androidx.privacysandbox.ads.adservices.topics.a.C0079a().b("com.google.android.gms.ads").c(r3).a();     // Catch: Exception -> L8
        TopicsManagerFutures r0 = TopicsManagerFutures.a(this.zza);     // Catch: Exception -> L8
        if (r0 == null) goto L7;
        return r0.b(r4);
    L7:
        return zzgft.zzg(new IllegalStateException());
    L8:
        e = move-exception;
        return zzgft.zzg(e);
    }
}
