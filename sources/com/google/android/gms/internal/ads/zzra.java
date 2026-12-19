package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
final class zzra extends zzea {

    @Nullable
    private int[] zzd;

    @Nullable
    private int[] zze;

    zzra() {
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    public final void zze(ByteBuffer r8) {
        int[] r0 = this.zze;
        r0.getClass();
        int r1 = r8.position();
        int r2 = r8.limit();
        ByteBuffer r3 = zzj(((r2 - r1) / this.zzb.zze) * this.zzc.zze);
    L3:
        if (r1 >= r2) goto L8;
        int r4 = r0.length;
        int r5 = 0;
    L5:
        if (r5 >= r4) goto L7;
        int r6 = r0[r5];
        r3.putShort(r8.getShort((r6 + r6) + r1));
        r5 = r5 + 1;
        goto L5
    L7:
        r1 = r1 + this.zzb.zze;
        goto L3
    L8:
        r8.position(r2);
        r3.flip();
    }

    @Override // com.google.android.gms.internal.ads.zzea
    public final zzdx zzi(zzdx r10) throws zzdy {
        int[] r0 = this.zzd;
        if (r0 != null) goto L7;
        return zzdx.zza;
    L7:
        if (r10.zzd != 2) goto L28;
        if (r10.zzc == r0.length) goto L11;
        boolean r1 = true;
    L12:
        int r4 = 0;
    L13:
        int r7 = r0.length;
        if (r4 >= r7) goto L23;
        int r8 = r0[r4];
        if (r8 >= r10.zzc) goto L22;
        if (r8 == r4) goto L19;
        boolean r9 = true;
    L20:
        r1 = r1 | r9;
        r4 = r4 + 1;
        goto L13
    L19:
        r9 = false;
        goto L20
    L22:
        throw new zzdy("Unhandled input format:", r10);
    L23:
        if (r1 == false) goto L26;
        return new zzdx(r10.zzb, r7, 2);
    L26:
        return zzdx.zza;
    L11:
        r1 = false;
        goto L12
    L28:
        throw new zzdy("Unhandled input format:", r10);
    }

    @Override // com.google.android.gms.internal.ads.zzea
    protected final void zzk() {
        this.zze = this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzea
    protected final void zzm() {
        this.zze = null;
        this.zzd = null;
    }

    public final void zzo(@Nullable int[] r1) {
        this.zzd = r1;
    }
}
