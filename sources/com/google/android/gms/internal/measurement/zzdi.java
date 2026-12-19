package com.google.android.gms.internal.measurement;

import com.yy.base.taskexecutor.hook.a;
import com.yy.base.taskexecutor.hook.f;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes3.dex */
final class zzdi implements ThreadFactory {
    private final ThreadFactory zza;

    zzdi(zzee r1) {
        this.zza = a.a("\u200bcom.google.android.gms.internal.measurement.zzdi");
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable r3) {
        Thread r4 = this.zza.newThread(r3);
        r4.setName(f.f("ScionFrontendApi", "\u200bcom.google.android.gms.internal.measurement.zzdi"));
        return r4;
    }
}
