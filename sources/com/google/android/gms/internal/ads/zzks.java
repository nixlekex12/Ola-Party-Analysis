package com.google.android.gms.internal.ads;

import android.graphics.SurfaceTexture;
import android.view.SurfaceHolder;
import android.view.TextureView;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzks implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener, zzaci, zzqo, zzxu, zzun, zziu, zziq {
    public static final /* synthetic */ int zzb = 0;
    final /* synthetic */ zzkw zza;

    /* synthetic */ zzks(zzkw r1, zzkr r2) {
        this.zza = r1;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture r2, int r3, int r4) {
        zzkw.zzP(this.zza, r2);
        zzkw.zzN(this.zza, r3, r4);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture r2) {
        zzkw.zzQ(this.zza, null);
        zzkw.zzN(this.zza, 0, 0);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture r1, int r2, int r3) {
        zzkw.zzN(this.zza, r2, r3);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture r1) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder r1, int r2, int r3, int r4) {
        zzkw.zzN(this.zza, r3, r4);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder r1) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder r2) {
        zzkw.zzN(this.zza, 0, 0);
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zza(Exception r2) {
        zzkw.zzF(this.zza).zzv(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzb(String r8, long r9, long r11) {
        zzkw.zzF(this.zza).zzw(r8, r9, r11);
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzc(String r2) {
        zzkw.zzF(this.zza).zzx(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzd(zzix r2) {
        zzkw.zzF(this.zza).zzy(r2);
        zzkw.zzI(this.zza, null);
        zzkw.zzH(this.zza, null);
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zze(zzix r2) {
        zzkw.zzH(this.zza, r2);
        zzkw.zzF(this.zza).zzz(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzf(zzan r2, @Nullable zziy r3) {
        zzkw.zzI(this.zza, r2);
        zzkw.zzF(this.zza).zzA(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzg(long r2) {
        zzkw.zzF(this.zza).zzB(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzh(Exception r2) {
        zzkw.zzF(this.zza).zzC(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzi(zzqp r2) {
        zzkw.zzF(this.zza).zzD(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzj(zzqp r2) {
        zzkw.zzF(this.zza).zzE(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzk(int r8, long r9, long r11) {
        zzkw.zzF(this.zza).zzF(r8, r9, r11);
    }

    @Override // com.google.android.gms.internal.ads.zzaci
    public final void zzl(int r2, long r3) {
        zzkw.zzF(this.zza).zzG(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzaci
    public final void zzm(Object r2, long r3) {
        zzkw.zzF(this.zza).zzH(r2, r3);
        zzkw r4 = this.zza;
        if (zzkw.zzG(r4) != r2) goto L6;
        zzfh r5 = zzkw.zzD(r4);
        r5.zzd(26, new zzkq());
        r5.zzc();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzn(final boolean r4) {
        zzkw r0 = this.zza;
        if (zzkw.zzV(r0) != r4) goto L5;
        return;
    L5:
        zzkw.zzJ(r0, r4);
        zzfh r1 = zzkw.zzD(this.zza);
        r1.zzd(23, new zzko(r4));
        r1.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzaci
    public final void zzo(Exception r2) {
        zzkw.zzF(this.zza).zzI(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzaci
    public final void zzp(String r8, long r9, long r11) {
        zzkw.zzF(this.zza).zzJ(r8, r9, r11);
    }

    @Override // com.google.android.gms.internal.ads.zzaci
    public final void zzq(String r2) {
        zzkw.zzF(this.zza).zzK(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzaci
    public final void zzr(zzix r2) {
        zzkw.zzF(this.zza).zzL(r2);
        zzkw.zzL(this.zza, null);
        zzkw.zzK(this.zza, null);
    }

    @Override // com.google.android.gms.internal.ads.zzaci
    public final void zzs(zzix r2) {
        zzkw.zzK(this.zza, r2);
        zzkw.zzF(this.zza).zzM(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzaci
    public final void zzt(long r2, int r4) {
        zzkw.zzF(this.zza).zzN(r2, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzaci
    public final void zzu(zzan r2, @Nullable zziy r3) {
        zzkw.zzL(this.zza, r2);
        zzkw.zzF(this.zza).zzO(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzaci
    public final void zzv(final zzdv r3) {
        zzkw.zzM(this.zza, r3);
        zzfh r0 = zzkw.zzD(this.zza);
        r0.zzd(25, new zzkp(r3));
        r0.zzc();
    }
}
