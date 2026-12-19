package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.nio.ByteBuffer;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfrx {
    private final Context zza;
    private final Executor zzb;
    private final zzfre zzc;
    private final zzfrg zzd;
    private final zzfrw zze;
    private final zzfrw zzf;
    private Task zzg;
    private Task zzh;

    @VisibleForTesting
    zzfrx(Context r1, Executor r2, zzfre r3, zzfrg r4, zzfru r5, zzfrv r6) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
    }

    public static zzfrx zze(@NonNull Context r8, @NonNull Executor r9, @NonNull zzfre r10, @NonNull zzfrg r11) {
        final zzfrx r7 = new zzfrx(r8, r9, r10, r11, new zzfru(), new zzfrv());
        if (r7.zzd.zzd() == false) goto L5;
        Task r12 = r7.zzh(new zzfrr(r7));
    L6:
        r7.zzg = r12;
        r7.zzh = r7.zzh(new zzfrs(r7));
        return r7;
    L5:
        r12 = Tasks.forResult(r7.zze.zza());
        goto L6
    }

    private static zzaus zzg(@NonNull Task r1, @NonNull zzaus r2) {
        if (r1.isSuccessful() == true) goto L6;
        return r2;
    L6:
        return (zzaus) r1.getResult();
    }

    private final Task zzh(@NonNull Callable r3) {
        Task r4 = Tasks.call(this.zzb, r3);
        OnFailureListener r0 = new zzfrt(this);
        return r4.addOnFailureListener(this.zzb, r0);
    }

    public final zzaus zza() {
        zzfrw r0 = this.zze;
        return zzg(this.zzg, r0.zza());
    }

    public final zzaus zzb() {
        zzfrw r0 = this.zzf;
        return zzg(this.zzh, r0.zza());
    }

    final /* synthetic */ zzaus zzc() throws Exception {
        zzatp r0 = zzaus.zza();
        AdvertisingIdClient.Info r1 = AdvertisingIdClient.getAdvertisingIdInfo(this.zza);
        String r2 = r1.getId();
        if (r2 != null) goto L5;
    L7:
        if (r2 == null) goto L10;
        r0.zzt(r2);
        r0.zzs(r1.isLimitAdTrackingEnabled());
        r0.zzu(zzatx.zzf);
    L10:
        return (zzaus) r0.zzbn();
    L5:
        if (r2.matches("^[a-fA-F0-9]{8}-([a-fA-F0-9]{4}-){3}[a-fA-F0-9]{12}$") == false) goto L7;
        UUID r3 = UUID.fromString(r2);
        byte[] r4 = new byte[16];
        ByteBuffer r5 = ByteBuffer.wrap(r4);
        r5.putLong(r3.getMostSignificantBits());
        r5.putLong(r3.getLeastSignificantBits());
        r2 = Base64.encodeToString(r4, 11);
        goto L7
    }

    final /* synthetic */ zzaus zzd() throws Exception {
        Context r0 = this.zza;
        PackageInfo r1 = r0.getPackageManager().getPackageInfo(r0.getPackageName(), 0);
        return zzfrm.zza(r0, r0.getPackageName(), Integer.toString(r1.versionCode));
    }

    final /* synthetic */ void zzf(Exception r5) {
        if ((r5 instanceof InterruptedException) == false) goto L5;
        Thread.currentThread().interrupt();
    L5:
        this.zzc.zzc(2025, -1, r5);
    }
}
