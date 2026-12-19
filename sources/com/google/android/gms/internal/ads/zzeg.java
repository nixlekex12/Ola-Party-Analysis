package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.text.Layout;
import androidx.annotation.Nullable;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeg {

    @Nullable
    private CharSequence zza;

    @Nullable
    private Bitmap zzb;

    @Nullable
    private Layout.Alignment zzc;

    @Nullable
    private Layout.Alignment zzd;
    private float zze;
    private int zzf;
    private int zzg;
    private float zzh;
    private int zzi;
    private int zzj;
    private float zzk;
    private float zzl;
    private float zzm;
    private int zzn;
    private float zzo;

    public zzeg() {
        this.zze = -3.4028235E38f;
        this.zzf = Integer.MIN_VALUE;
        this.zzg = Integer.MIN_VALUE;
        this.zzh = -3.4028235E38f;
        this.zzi = Integer.MIN_VALUE;
        this.zzj = Integer.MIN_VALUE;
        this.zzk = -3.4028235E38f;
        this.zzl = -3.4028235E38f;
        this.zzm = -3.4028235E38f;
        this.zzn = Integer.MIN_VALUE;
    }

    /* synthetic */ zzeg(zzei r1, zzef r2) {
        this.zza = r1.zzc;
        this.zzb = r1.zzf;
        this.zzc = r1.zzd;
        this.zzd = r1.zze;
        this.zze = r1.zzg;
        this.zzf = r1.zzh;
        this.zzg = r1.zzi;
        this.zzh = r1.zzj;
        this.zzi = r1.zzk;
        this.zzj = r1.zzn;
        this.zzk = r1.zzo;
        this.zzl = r1.zzl;
        this.zzm = r1.zzm;
        this.zzn = r1.zzp;
        this.zzo = r1.zzq;
    }

    @Pure
    public final int zza() {
        return this.zzg;
    }

    @Pure
    public final int zzb() {
        return this.zzi;
    }

    public final zzeg zzc(Bitmap r1) {
        this.zzb = r1;
        return this;
    }

    public final zzeg zzd(float r1) {
        this.zzm = r1;
        return this;
    }

    public final zzeg zze(float r1, int r2) {
        this.zze = r1;
        this.zzf = r2;
        return this;
    }

    public final zzeg zzf(int r1) {
        this.zzg = r1;
        return this;
    }

    public final zzeg zzg(@Nullable Layout.Alignment r1) {
        this.zzd = r1;
        return this;
    }

    public final zzeg zzh(float r1) {
        this.zzh = r1;
        return this;
    }

    public final zzeg zzi(int r1) {
        this.zzi = r1;
        return this;
    }

    public final zzeg zzj(float r1) {
        this.zzo = r1;
        return this;
    }

    public final zzeg zzk(float r1) {
        this.zzl = r1;
        return this;
    }

    public final zzeg zzl(CharSequence r1) {
        this.zza = r1;
        return this;
    }

    public final zzeg zzm(@Nullable Layout.Alignment r1) {
        this.zzc = r1;
        return this;
    }

    public final zzeg zzn(float r1, int r2) {
        this.zzk = r1;
        this.zzj = r2;
        return this;
    }

    public final zzeg zzo(int r1) {
        this.zzn = r1;
        return this;
    }

    public final zzei zzp() {
        boolean r15 = false;
        int r16 = -16777216;
        return new zzei(this.zza, this.zzc, this.zzd, this.zzb, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl, this.zzm, r15, r16, this.zzn, this.zzo, null);
    }

    @Nullable
    @Pure
    public final CharSequence zzq() {
        return this.zza;
    }
}
