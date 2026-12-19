package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Releasable;
import java.lang.ref.WeakReference;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public abstract class zzcfp implements Releasable {
    protected final Context zza;
    protected final String zzb;
    protected final WeakReference zzc;

    public zzcfp(zzcee r4) {
        Context r0 = r4.getContext();
        this.zza = r0;
        this.zzb = com.google.android.gms.ads.internal.zzu.zzp().zzc(r0, r4.zzn().afmaVersion);
        this.zzc = new WeakReference(r4);
    }

    static /* bridge */ /* synthetic */ void zze(zzcfp r0, String r1, Map r2) {
        zzcee r3 = (zzcee) r0.zzc.get();
        if (r3 == null) goto L6;
        r3.zzd("onPrecacheEvent", r2);
        return;
    }

    @Override // com.google.android.gms.common.api.Releasable
    public void release() {
    }

    public abstract void zzf();

    public final void zzg(String r9, @Nullable String r10, String r11, @Nullable String r12) {
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzcfo(this, r9, r10, r11, r12));
    }

    protected final void zzh(String r3, String r4, int r5) {
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzcfm(this, r3, r4, r5));
    }

    public final void zzj(String r9, String r10, long r11) {
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzcfn(this, r9, r10, r11));
    }

    public final void zzn(String r16, String r17, int r18, int r19, long r20, long r22, boolean r24, int r25, int r26) {
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzcfl(this, r16, r17, r18, r19, r20, r22, r24, r25, r26));
    }

    public final void zzo(String r21, String r22, long r23, long r25, boolean r27, long r28, long r30, long r32, int r34, int r35) {
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzcfk(this, r21, r22, r23, r25, r28, r30, r32, r27, r34, r35));
    }

    protected void zzp(int r1) {
    }

    protected void zzq(int r1) {
    }

    protected void zzr(int r1) {
    }

    protected void zzs(int r1) {
    }

    public abstract boolean zzt(String r1);

    public boolean zzu(String r1, String[] r2) {
        return zzt(r1);
    }

    public boolean zzw(String r1, String[] r2, zzcfh r3) {
        return zzt(r1);
    }
}
