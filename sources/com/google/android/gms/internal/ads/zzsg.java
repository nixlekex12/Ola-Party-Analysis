package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzsg {
    private static final byte[] zza = null;
    private static final byte[] zzb = null;
    private ByteBuffer zzc;
    private int zzd;
    private int zze;

    static {
        zza = new byte[]{79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, -43, -59, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, 56, 1, -128, -69, 0, 0, 0, 0, 0};
        zzb = new byte[]{79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, 83, 1, 16, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};
    }

    public zzsg() {
        this.zzc = zzdz.zza;
        this.zzd = 2;
    }

    private static final void zzc(ByteBuffer r2, long r3, int r5, int r6, boolean r7) {
        r2.put((byte) 79);
        r2.put((byte) 103);
        r2.put((byte) 103);
        r2.put((byte) 83);
        r2.put((byte) 0);
        if (true == r7) goto L5;
        byte r8 = 0;
    L6:
        r2.put(r8);
        r2.putLong(r3);
        r2.putInt(0);
        r2.putInt(r5);
        r2.putInt(0);
        r2.put(zzgec.zza(r6));
        return;
    L5:
        r8 = 2;
        goto L6
    }

    public final void zza(zzin r22, List r23) {
        ByteBuffer r2 = r22.zzc;
        r2.getClass();
        if ((r2.limit() - r22.zzc.position()) != 0) goto L5;
        return;
    L5:
        byte[] r3 = null;
        if (this.zzd == 2) goto L8;
    L12:
        ByteBuffer r4 = r22.zzc;
        int r7 = r4.position();
        int r8 = r4.limit();
        int r9 = r8 - r7;
        int r11 = (r9 + 255) / 255;
        int r13 = (r11 + 27) + r9;
        if (this.zzd != 2) goto L18;
        if (r3 == null) goto L16;
        int r10 = r3.length + 28;
    L17:
        r13 = r13 + (r10 + 44);
    L20:
        if (this.zzc.capacity() >= r13) goto L22;
        this.zzc = ByteBuffer.allocate(r13).order(ByteOrder.LITTLE_ENDIAN);
    L23:
        ByteBuffer r14 = this.zzc;
        if (this.zzd != 2) goto L29;
        if (r3 == null) goto L27;
        zzc(r14, 0, 0, 1, true);
        int r15 = r3.length;
        r14.put(zzgec.zza(r15));
        r14.put(r3);
        int r16 = r15 + 28;
        r14.putInt(22, zzgd.zze(r14.array(), r14.arrayOffset(), r16, 0));
        r14.position(r16);
    L28:
        r14.put(zzb);
        goto L29
    L27:
        r14.put(zza);
    L29:
        int r5 = this.zze + zzaep.zzc(r4);
        this.zze = r5;
        zzc(r14, r5, this.zzd, r11, false);
        int r6 = 0;
    L30:
        if (r6 >= r11) goto L35;
        if (r9 < 255) goto L33;
        r14.put((byte) -1);
        r9 = r9 - 255;
    L34:
        r6 = r6 + 1;
        goto L30
    L33:
        r14.put((byte) r9);
        r9 = 0;
    L35:
        if (r7 >= r8) goto L37;
        r14.put(r4.get(r7));
        r7 = r7 + 1;
        goto L35
    L37:
        r4.position(r4.limit());
        r14.flip();
        if (this.zzd != 2) goto L40;
        r14.putInt(r10 + 66, zzgd.zze(r14.array(), (r14.arrayOffset() + r10) + 44, r14.limit() - r14.position(), 0));
    L41:
        this.zzd++;
        this.zzc = r14;
        r22.zzb();
        r22.zzi(this.zzc.remaining());
        r22.zzc.put(this.zzc);
        r22.zzj();
        return;
    L40:
        r14.putInt(22, zzgd.zze(r14.array(), r14.arrayOffset(), r14.limit() - r14.position(), 0));
        goto L41
    L22:
        this.zzc.clear();
        goto L23
    L16:
        r10 = 47;
        goto L17
    L18:
        r10 = 0;
        goto L20
    L8:
        if (r23.size() != 1) goto L10;
    L11:
        r3 = (byte[]) r23.get(0);
        goto L12
    L10:
        if (r23.size() != 3) goto L12;
        goto L11
    }

    public final void zzb() {
        this.zzc = zzdz.zza;
        this.zze = 0;
        this.zzd = 2;
    }
}
