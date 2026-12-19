package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes3.dex */
public interface zzcee extends zzcip, zzcis, zzbok {
    Context getContext();

    void setBackgroundColor(int r1);

    void zzA(int r1);

    void zzB(int r1);

    void zzC(zzcif r1);

    String zzdi();

    int zzf();

    int zzg();

    int zzh();

    @Nullable
    Activity zzi();

    @Nullable
    com.google.android.gms.ads.internal.zza zzj();

    @Nullable
    zzbfb zzk();

    zzbfc zzm();

    VersionInfoParcel zzn();

    @Nullable
    zzcdt zzo();

    @Nullable
    zzcfp zzp(String r1);

    @Nullable
    zzcif zzq();

    @Nullable
    String zzr();

    void zzt(String r1, zzcfp r2);

    void zzu();

    void zzv(boolean r1, long r2);

    void zzw();

    void zzx(int r1);

    void zzy(int r1);

    void zzz(boolean r1);
}
