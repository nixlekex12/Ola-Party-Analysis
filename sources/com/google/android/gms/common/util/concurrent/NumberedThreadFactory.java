package com.google.android.gms.common.util.concurrent;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.yy.base.taskexecutor.hook.a;
import com.yy.base.taskexecutor.hook.f;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class NumberedThreadFactory implements ThreadFactory {
    private final String zza;
    private final AtomicInteger zzb;
    private final ThreadFactory zzc;

    @KeepForSdk
    public NumberedThreadFactory(@NonNull String r2) {
        this.zzb = new AtomicInteger();
        this.zzc = a.a("\u200bcom.google.android.gms.common.util.concurrent.NumberedThreadFactory");
        Preconditions.checkNotNull(r2, "Name must not be null");
        this.zza = r2;
    }

    @Override // java.util.concurrent.ThreadFactory
    @NonNull
    public final Thread newThread(@NonNull Runnable r4) {
        Thread r5 = this.zzc.newThread(new zza(r4, 0));
        r5.setName(f.f(this.zza + "[" + this.zzb.getAndIncrement() + "]", "\u200bcom.google.android.gms.common.util.concurrent.NumberedThreadFactory"));
        return r5;
    }
}
