package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public interface zzqv {
    boolean zzA(zzan r1);

    int zza(zzan r1);

    long zzb(boolean r1);

    zzcl zzc();

    zzqa zzd(zzan r1);

    void zze(zzan r1, int r2, @Nullable int[] r3) throws zzqq;

    void zzf();

    void zzg();

    void zzh();

    void zzi();

    void zzj() throws zzqu;

    void zzk();

    void zzl();

    void zzm(zzk r1);

    void zzn(int r1);

    void zzo(zzl r1);

    void zzp(zzer r1);

    void zzq(zzqs r1);

    @RequiresApi
    void zzr(int r1, int r2);

    void zzs(zzcl r1);

    void zzt(@Nullable zzpj r1);

    @RequiresApi
    void zzu(@Nullable AudioDeviceInfo r1);

    void zzv(boolean r1);

    void zzw(float r1);

    boolean zzx(ByteBuffer r1, long r2, int r4) throws zzqr, zzqu;

    boolean zzy();

    boolean zzz();
}
