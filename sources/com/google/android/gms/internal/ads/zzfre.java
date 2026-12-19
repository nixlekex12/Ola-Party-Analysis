package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfre {
    public static final /* synthetic */ int zza = 0;
    private static volatile zzatc zzb;
    private final Context zzc;
    private final Executor zzd;
    private final Task zze;
    private final boolean zzf;

    static {
        zzb = zzatc.zza;
    }

    zzfre(@NonNull Context r1, @NonNull Executor r2, @NonNull Task r3, boolean r4) {
        this.zzc = r1;
        this.zzd = r2;
        this.zze = r3;
        this.zzf = r4;
    }

    public static zzfre zza(@NonNull final Context r2, @NonNull Executor r3, boolean r4) {
        final TaskCompletionSource r0 = new TaskCompletionSource();
        if (r4 == false) goto L5;
        Runnable r1 = new zzfrc(r2, r0);
    L6:
        r3.execute(r1);
        return new zzfre(r2, r3, r0.getTask(), r4);
    L5:
        r1 = new zzfrd(r0);
        goto L6
    }

    static void zzg(zzatc r0) {
        zzb = r0;
    }

    private final Task zzh(final int r2, long r3, Exception r5, String r6, Map r7, String r8) {
        if (this.zzf == false) goto L5;
        Context r9 = this.zzc;
        final zzasx r0 = zzatd.zza();
        r0.zza(r9.getPackageName());
        r0.zzf(r3);
        r0.zze(zzb);
        if (r5 == null) goto L9;
        StringWriter r4 = new StringWriter();
        r5.printStackTrace(new PrintWriter(r4));
        r0.zzg(r4.toString());
        r0.zzd(r5.getClass().getName());
    L9:
        if (r8 == null) goto L11;
        r0.zzb(r8);
    L11:
        if (r6 == null) goto L14;
        r0.zzc(r6);
    L14:
        return this.zze.continueWith(this.zzd, new zzfrb(r0, r2));
    L5:
        return this.zze.continueWith(this.zzd, new zzfra());
    }

    public final Task zzb(int r9, String r10) {
        return zzh(r9, 0, null, null, null, r10);
    }

    public final Task zzc(int r9, long r10, Exception r12) {
        return zzh(r9, r10, r12, null, null, null);
    }

    public final Task zzd(int r9, long r10) {
        return zzh(r9, r10, null, null, null, null);
    }

    public final Task zze(int r9, long r10, String r12) {
        return zzh(r9, r10, null, null, null, r12);
    }

    public final Task zzf(int r9, long r10, String r12, Map r13) {
        return zzh(r9, r10, null, r12, null, null);
    }
}
