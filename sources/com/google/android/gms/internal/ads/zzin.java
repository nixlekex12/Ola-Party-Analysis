package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public class zzin extends zzih {

    @Nullable
    public zzan zza;
    public final zzik zzb;

    @Nullable
    public ByteBuffer zzc;
    public boolean zzd;
    public long zze;

    @Nullable
    public ByteBuffer zzf;
    private final int zzg;

    static {
        zzbv.zzb("media3.decoder");
    }

    public zzin(int r1, int r2) {
        this.zzb = new zzik();
        this.zzg = r1;
    }

    private final ByteBuffer zzl(int r3) {
        int r0 = this.zzg;
        if (r0 != 1) goto L7;
        return ByteBuffer.allocate(r3);
    L7:
        if (r0 == 2) goto L9;
        ByteBuffer r1 = this.zzc;
        if (r1 != null) goto L13;
        int r2 = 0;
    L15:
        throw new zzim(r2, r3);
    L13:
        r2 = r1.capacity();
        goto L15
    L9:
        return ByteBuffer.allocateDirect(r3);
    }

    @Override // com.google.android.gms.internal.ads.zzih
    public void zzb() {
        super.zzb();
        ByteBuffer r0 = this.zzc;
        if (r0 == null) goto L5;
        r0.clear();
    L5:
        ByteBuffer r1 = this.zzf;
        if (r1 == null) goto L8;
        r1.clear();
    L8:
        this.zzd = false;
    }

    @EnsuresNonNull
    public final void zzi(int r4) {
        ByteBuffer r0 = this.zzc;
        if (r0 != null) goto L6;
        this.zzc = zzl(r4);
        return;
    L6:
        int r1 = r0.capacity();
        int r2 = r0.position();
        int r5 = r4 + r2;
        if (r1 < r5) goto L10;
        this.zzc = r0;
        return;
    L10:
        ByteBuffer r6 = zzl(r5);
        r6.order(r0.order());
        if (r2 <= 0) goto L13;
        r0.flip();
        r6.put(r0);
    L13:
        this.zzc = r6;
    }

    public final void zzj() {
        ByteBuffer r0 = this.zzc;
        if (r0 == null) goto L5;
        r0.flip();
    L5:
        ByteBuffer r1 = this.zzf;
        if (r1 == null) goto L9;
        r1.flip();
        return;
    }

    public final boolean zzk() {
        return zzd(1073741824);
    }
}
