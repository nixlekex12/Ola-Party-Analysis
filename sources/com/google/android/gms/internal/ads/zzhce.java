package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
final class zzhce extends InputStream {
    private Iterator zza;
    private ByteBuffer zzb;
    private int zzc;
    private int zzd;
    private int zze;
    private boolean zzf;
    private byte[] zzg;
    private int zzh;
    private long zzi;

    zzhce(Iterable r3) {
        this.zza = r3.iterator();
        this.zzc = 0;
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        ByteBuffer r1 = (ByteBuffer) r4.next();
        this.zzc++;
        goto L4
    L6:
        this.zzd = -1;
        if (zzb() == true) goto L11;
        this.zzb = zzhcb.zze;
        this.zzd = 0;
        this.zze = 0;
        this.zzi = 0;
        return;
    }

    private final void zza(int r2) {
        int r0 = this.zze + r2;
        this.zze = r0;
        if (r0 != this.zzb.limit()) goto L6;
        zzb();
        return;
    }

    private final boolean zzb() {
        this.zzd++;
        if (this.zza.hasNext() == true) goto L5;
        return false;
    L5:
        ByteBuffer r0 = (ByteBuffer) this.zza.next();
        this.zzb = r0;
        this.zze = r0.position();
        if (this.zzb.hasArray() == false) goto L8;
        this.zzf = true;
        this.zzg = this.zzb.array();
        this.zzh = this.zzb.arrayOffset();
    L9:
        return true;
    L8:
        this.zzf = false;
        this.zzi = zzhfa.zze(this.zzb);
        this.zzg = null;
        goto L9
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.zzd != this.zzc) goto L7;
        return -1;
    L7:
        if (this.zzf == false) goto L11;
        byte r0 = this.zzg[this.zze + this.zzh];
    L9:
        int r1 = r0 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        zza(1);
        return r1;
    L11:
        r0 = zzhfa.zza(((long) this.zze) + this.zzi);
        goto L9
    }

    @Override // java.io.InputStream
    public final int read(byte[] r4, int r5, int r6) throws IOException {
        if (this.zzd != this.zzc) goto L6;
        return -1;
    L6:
        int r0 = this.zzb.limit();
        int r1 = this.zze;
        int r2 = r0 - r1;
        if (r6 <= r2) goto L10;
        r6 = r2;
    L10:
        if (this.zzf == false) goto L12;
        System.arraycopy(this.zzg, r1 + this.zzh, r4, r5, r6);
    L13:
        zza(r6);
        return r6;
    L12:
        int r3 = this.zzb.position();
        this.zzb.position(this.zze);
        this.zzb.get(r4, r5, r6);
        this.zzb.position(r3);
        goto L13
    }
}
