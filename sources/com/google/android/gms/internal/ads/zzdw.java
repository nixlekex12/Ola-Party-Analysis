package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdw {
    private final zzgbc zza;
    private final List zzb;
    private ByteBuffer[] zzc;
    private zzdx zzd;
    private zzdx zze;
    private boolean zzf;

    public zzdw(zzgbc r2) {
        this.zza = r2;
        this.zzb = new ArrayList();
        this.zzc = new ByteBuffer[0];
        zzdx r0 = zzdx.zza;
        this.zzd = r0;
        this.zze = r0;
        this.zzf = false;
    }

    private final int zzi() {
        return this.zzc.length - 1;
    }

    private final void zzj(ByteBuffer r10) {
    L3:
        int r1 = 0;
        boolean r2 = false;
    L5:
        if (r1 > zzi()) goto L29;
        if (this.zzc[r1].hasRemaining() == true) goto L28;
        zzdz r3 = (zzdz) this.zzb.get(r1);
        if (r3.zzh() == true) goto L11;
        if (r1 <= 0) goto L18;
        ByteBuffer r4 = this.zzc[r1 - 1];
    L21:
        long r5 = r4.remaining();
        r3.zze(r4);
        this.zzc[r1] = r3.zzb();
        boolean r7 = true;
        if ((r5 - ((long) r4.remaining())) <= 0) goto L24;
    L27:
        r2 = r2 | r7;
        goto L28
    L24:
        if (this.zzc[r1].hasRemaining() == true) goto L27;
        r7 = false;
        goto L27
    L18:
        if (r10.hasRemaining() == false) goto L20;
        r4 = r10;
        goto L21
    L20:
        r4 = zzdz.zza;
        goto L21
    L11:
        if (this.zzc[r1].hasRemaining() == true) goto L28;
        if (r1 >= zzi()) goto L28;
        ((zzdz) this.zzb.get(r1 + 1)).zzd();
    L28:
        r1 = r1 + 1;
        goto L5
    L29:
        if (r2 == true) goto L3;
    }

    public final boolean equals(@Nullable Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof zzdw) == true) goto L8;
        return false;
    L8:
        zzdw r7 = (zzdw) r6;
        if (this.zza.size() != r7.zza.size()) goto L18;
        int r1 = 0;
    L12:
        if (r1 >= this.zza.size()) goto L17;
        if (this.zza.get(r1) != r7.zza.get(r1)) goto L15;
        r1 = r1 + 1;
        goto L12
    L15:
        return false;
    L17:
        return true;
    L18:
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final zzdx zza(zzdx r4) throws zzdy {
        if (r4.equals(zzdx.zza) == true) goto L14;
        int r0 = 0;
    L6:
        if (r0 >= this.zza.size()) goto L11;
        zzdz r1 = (zzdz) this.zza.get(r0);
        zzdx r2 = r1.zza(r4);
        if (r1.zzg() == false) goto L10;
        zzeq.zzf(!r2.equals(zzdx.zza));
        r4 = r2;
    L10:
        r0 = r0 + 1;
        goto L6
    L11:
        this.zze = r4;
        return r4;
    L14:
        throw new zzdy("Unhandled input format:", r4);
    }

    public final ByteBuffer zzb() {
        if (zzh() == false) goto L5;
        ByteBuffer r0 = this.zzc[zzi()];
        if (r0.hasRemaining() == false) goto L9;
        return r0;
    L9:
        zzj(zzdz.zza);
        return this.zzc[zzi()];
    L5:
        return zzdz.zza;
    }

    public final void zzc() {
        this.zzb.clear();
        this.zzd = this.zze;
        int r0 = 0;
        this.zzf = false;
        int r1 = 0;
    L4:
        if (r1 >= this.zza.size()) goto L9;
        zzdz r2 = (zzdz) this.zza.get(r1);
        r2.zzc();
        if (r2.zzg() == false) goto L8;
        this.zzb.add(r2);
    L8:
        r1 = r1 + 1;
        goto L4
    L9:
        this.zzc = new ByteBuffer[this.zzb.size()];
    L11:
        if (r0 > zzi()) goto L13;
        this.zzc[r0] = ((zzdz) this.zzb.get(r0)).zzb();
        r0 = r0 + 1;
        goto L11
    }

    public final void zzd() {
        if (zzh() == true) goto L5;
        return;
    L5:
        if (this.zzf == true) goto L10;
        this.zzf = true;
        ((zzdz) this.zzb.get(0)).zzd();
        return;
    }

    public final void zze(ByteBuffer r2) {
        if (zzh() == true) goto L5;
        return;
    L5:
        if (this.zzf == true) goto L10;
        zzj(r2);
        return;
    }

    public final void zzf() {
        int r1 = 0;
    L4:
        if (r1 >= this.zza.size()) goto L6;
        zzdz r2 = (zzdz) this.zza.get(r1);
        r2.zzc();
        r2.zzf();
        r1 = r1 + 1;
        goto L4
    L6:
        this.zzc = new ByteBuffer[0];
        zzdx r3 = zzdx.zza;
        this.zzd = r3;
        this.zze = r3;
        this.zzf = false;
    }

    public final boolean zzg() {
        if (this.zzf == true) goto L5;
        return false;
    L5:
        if (((zzdz) this.zzb.get(zzi())).zzh() == true) goto L7;
        return false;
    L7:
        if (this.zzc[zzi()].hasRemaining() == true) goto L13;
        return true;
    L13:
        return false;
    }

    public final boolean zzh() {
        if (this.zzb.isEmpty() == true) goto L6;
        return true;
    L6:
        return false;
    }
}
