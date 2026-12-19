package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
final class zzaly implements zzafa {
    private final zzafa zza;
    private final zzalt zzb;
    private final zzalm zzc;
    private final zzfu zzd;
    private int zze;
    private int zzf;
    private byte[] zzg;

    @Nullable
    private zzalv zzh;
    private zzan zzi;

    public zzaly(zzafa r1, zzalt r2) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = new zzalm();
        this.zze = 0;
        this.zzf = 0;
        this.zzg = zzgd.zzf;
        this.zzd = new zzfu();
    }

    private final void zzb(int r5) {
        int r0 = this.zzg.length;
        int r1 = this.zzf;
        if ((r0 - r1) < r5) goto L5;
        return;
    L5:
        int r2 = r1 - this.zze;
        int r6 = Math.max(r2 + r2, r5 + r2);
        byte[] r3 = this.zzg;
        if (r6 > r3.length) goto L8;
        byte[] r7 = r3;
    L9:
        System.arraycopy(r3, this.zze, r7, 0, r2);
        this.zze = 0;
        this.zzf = r2;
        this.zzg = r7;
        return;
    L8:
        r7 = new byte[r6];
        goto L9
    }

    final /* synthetic */ void zza(long r10, int r12, zzaln r13) {
        zzeq.zzb(this.zzi);
        zzgbc r0 = r13.zza;
        long r1 = r13.zzc;
        ArrayList<? extends Parcelable> r3 = new ArrayList(r0.size());
        Iterator<E> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        r3.add(((zzei) r2.next()).zza());
        goto L4
    L6:
        Bundle r4 = new Bundle();
        r4.putParcelableArrayList("c", r3);
        r4.putLong("d", r1);
        Parcel r5 = Parcel.obtain();
        r5.writeBundle(r4);
        byte[] r6 = r5.marshall();
        r5.recycle();
        zzfu r7 = this.zzd;
        int r8 = r6.length;
        r7.zzI(r6, r8);
        this.zza.zzq(this.zzd, r8);
        long r9 = r13.zzb;
        if (r9 == (-9223372036854775807L)) goto L9;
        long r11 = this.zzi.zzr;
        if (r11 != Long.MAX_VALUE) goto L16;
        r10 = r10 + r9;
    L17:
        zzafa r14 = this.zza;
        r14.zzs(r10, r12, r8, 0, null);
        return;
    L16:
        r10 = r9 + r11;
        goto L17
    L9:
        if (this.zzi.zzr != Long.MAX_VALUE) goto L11;
        boolean r15 = true;
    L12:
        zzeq.zzf(r15);
        goto L17
    L11:
        r15 = false;
        goto L12
    }

    @Override // com.google.android.gms.internal.ads.zzafa
    public final /* synthetic */ int zzf(zzu r1, int r2, boolean r3) {
        return zzaey.zza(this, r1, r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzafa
    public final int zzg(zzu r2, int r3, boolean r4, int r5) throws IOException {
        if (this.zzh == null) goto L5;
        zzb(r3);
        int r6 = r2.zza(this.zzg, this.zzf, r3);
        if (r6 != (-1)) goto L12;
        if (r4 == false) goto L11;
        return -1;
    L11:
        throw new EOFException();
    L12:
        this.zzf += r6;
        return r6;
    L5:
        return this.zza.zzg(r2, r3, r4, 0);
    }

    @Override // com.google.android.gms.internal.ads.zzafa
    public final void zzl(zzan r5) {
        String r0 = r5.zzn;
        r0.getClass();
        if (zzcg.zzb(r0) != 3) goto L5;
        boolean r1 = true;
    L6:
        zzeq.zzd(r1);
        if (r5.equals(this.zzi) == true) goto L14;
        this.zzi = r5;
        if (this.zzb.zzc(r5) == false) goto L11;
        zzalv r2 = this.zzb.zzb(r5);
    L12:
        this.zzh = r2;
        goto L14
    L11:
        r2 = null;
    L14:
        if (this.zzh != null) goto L18;
        zzafa r3 = this.zza;
    L16:
        r3.zzl(r5);
        return;
    L18:
        r3 = this.zza;
        zzal r4 = r5.zzb();
        r4.zzX("application/x-media3-cues");
        r4.zzz(r5.zzn);
        r4.zzab(Long.MAX_VALUE);
        r4.zzD(this.zzb.zza(r5));
        r5 = r4.zzad();
        goto L16
    L5:
        r1 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzafa
    public final /* synthetic */ void zzq(zzfu r1, int r2) {
        zzaey.zzb(this, r1, r2);
    }

    @Override // com.google.android.gms.internal.ads.zzafa
    public final void zzr(zzfu r2, int r3, int r4) {
        if (this.zzh != null) goto L6;
        this.zza.zzr(r2, r3, r4);
        return;
    L6:
        zzb(r3);
        r2.zzG(this.zzg, this.zzf, r3);
        this.zzf += r3;
    }

    @Override // com.google.android.gms.internal.ads.zzafa
    public final void zzs(final long r9, final int r11, int r12, int r13, @Nullable zzaez r14) {
        if (this.zzh != null) goto L7;
        this.zza.zzs(r9, r11, r12, r13, r14);
        return;
    L7:
        if (r14 != null) goto L9;
        boolean r15 = true;
    L10:
        zzeq.zze(r15, "DRM on subtitles is not supported");
        int r16 = (this.zzf - r13) - r12;
        this.zzh.zza(this.zzg, r16, r12, zzalu.zza(), new zzalx(this, r9, r11));
        int r17 = r16 + r12;
        this.zze = r17;
        if (r17 != this.zzf) goto L14;
        this.zze = 0;
        this.zzf = 0;
        return;
    L14:
        return;
    L9:
        r15 = false;
        goto L10
    }
}
