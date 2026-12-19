package com.google.android.gms.common.util.concurrent;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.yy.base.taskexecutor.hook.a;
import com.yy.base.taskexecutor.hook.f;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class NamedThreadFactory implements ThreadFactory {
    private final String zza;
    private final ThreadFactory zzb;

    @KeepForSdk
    public NamedThreadFactory(@NonNull String r2) {
        this.zzb = a.a("\u200bcom.google.android.gms.common.util.concurrent.NamedThreadFactory");
        Preconditions.checkNotNull(r2, "Name must not be null");
        this.zza = r2;
    }

    @Override // java.util.concurrent.ThreadFactory
    @NonNull
    public final Thread newThread(@NonNull Runnable r3) {
        zza r0 = new zza(r3, 0);
        Thread r4 = this.zzb.newThread(r0);
        r4.setName(f.f(this.zza, "\u200bcom.google.android.gms.common.util.concurrent.NamedThreadFactory"));
        return r4;
    }
}
