package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgft extends zzgfv {
    /* JADX WARN: Multi-variable type inference failed */
    public static zzgfs zza(Iterable r3) {
        boolean r1 = false;
        return new zzgfs(r1, zzgbc.zzk(r3), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zzgfs zzb(Iterable r3) {
        int r1 = zzgbc.zzd;
        r3.getClass();
        return new zzgfs(true, zzgbc.zzk(r3), null);
    }

    @SafeVarargs
    public static zzgfs zzc(com.google.common.util.concurrent.m... r3) {
        boolean r1 = true;
        return new zzgfs(r1, zzgbc.zzl(r3), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static com.google.common.util.concurrent.m zzd(Iterable r2) {
        return new zzgfb(zzgbc.zzk(r2), true);
    }

    public static com.google.common.util.concurrent.m zze(com.google.common.util.concurrent.m r1, Class r2, zzfxu r3, Executor r4) {
        zzgee r0 = new zzgee(r1, r2, r3);
        r1.addListener(r0, zzggk.zzc(r4, r0));
        return r0;
    }

    public static com.google.common.util.concurrent.m zzf(com.google.common.util.concurrent.m r1, Class r2, zzgfa r3, Executor r4) {
        zzged r0 = new zzged(r1, r2, r3);
        r1.addListener(r0, zzggk.zzc(r4, r0));
        return r0;
    }

    public static com.google.common.util.concurrent.m zzg(Throwable r1) {
        r1.getClass();
        return new zzgfw(r1);
    }

    public static com.google.common.util.concurrent.m zzh(Object r1) {
        if (r1 != null) goto L6;
        return zzgfx.zza;
    L6:
        return new zzgfx(r1);
    }

    public static com.google.common.util.concurrent.m zzi() {
        return zzgfx.zza;
    }

    public static com.google.common.util.concurrent.m zzj(Callable r1, Executor r2) {
        zzggt r0 = new zzggt(r1);
        r2.execute(r0);
        return r0;
    }

    public static com.google.common.util.concurrent.m zzk(zzgez r1, Executor r2) {
        zzggt r0 = new zzggt(r1);
        r2.execute(r0);
        return r0;
    }

    @SafeVarargs
    public static com.google.common.util.concurrent.m zzl(com.google.common.util.concurrent.m... r2) {
        return new zzgfb(zzgbc.zzl(r2), false);
    }

    public static com.google.common.util.concurrent.m zzm(com.google.common.util.concurrent.m r1, zzfxu r2, Executor r3) {
        zzgeo r0 = new zzgeo(r1, r2);
        r1.addListener(r0, zzggk.zzc(r3, r0));
        return r0;
    }

    public static com.google.common.util.concurrent.m zzn(com.google.common.util.concurrent.m r1, zzgfa r2, Executor r3) {
        int r0 = zzgep.zzc;
        r3.getClass();
        zzgen r4 = new zzgen(r1, r2);
        r1.addListener(r4, zzggk.zzc(r3, r4));
        return r4;
    }

    public static com.google.common.util.concurrent.m zzo(com.google.common.util.concurrent.m r1, long r2, TimeUnit r4, ScheduledExecutorService r5) {
        if (r1.isDone() == false) goto L6;
        return r1;
    L6:
        return zzggq.zzf(r1, r2, r4, r5);
    }

    public static Object zzp(Future r3) throws ExecutionException {
        if (r3.isDone() == false) goto L7;
        return zzggv.zza(r3);
    L7:
        throw new IllegalStateException(zzfyv.zzb("Future was expected to be done: %s", new Object[]{r3}));
    }

    public static Object zzq(Future r1) {
        return zzggv.zza(r1);
    L4:
        e = move-exception;
        Throwable r2 = e.getCause();
        if ((r2 instanceof Error) == false) goto L10;
        throw new zzgfi((Error) r2);
    L10:
        throw new zzggu(r2);
    }

    public static void zzr(com.google.common.util.concurrent.m r1, zzgfp r2, Executor r3) {
        r2.getClass();
        r1.addListener(new zzgfq(r1, r2), r3);
    }
}
