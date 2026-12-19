package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class zzsh extends zzea {
    private zzdx zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private long zzh;
    private int zzi;
    private byte[] zzj;
    private int zzk;
    private int zzl;
    private byte[] zzm;

    public zzsh() {
        this.zzd = zzdx.zza;
        byte[] r0 = zzgd.zzf;
        this.zzj = r0;
        this.zzm = r0;
    }

    private final int zzq(int r4) {
        boolean r2 = true;
        int r0 = ((zzr(2000000) - this.zzi) * this.zze) - (this.zzj.length >> 1);
        if (r0 >= 0) goto L6;
        r2 = false;
    L6:
        zzeq.zzf(r2);
        int r5 = (int) Math.min((r4 * 0.2f) + 0.5f, r0);
        int r1 = this.zze;
        return (r5 / r1) * r1;
    }

    private final int zzr(long r3) {
        return (int) ((r3 * ((long) this.zzd.zzb)) / 1000000);
    }

    private static int zzs(byte r0, byte r1) {
        int r2 = r0 << 8;
        return r2 | (r1 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    private final void zzt(boolean r9) {
        int r0 = this.zzl;
        int r1 = this.zzj.length;
        boolean r2 = true;
        if (r0 == r1) goto L8;
        if (r9 == false) goto L6;
        r9 = true;
        goto L8
    L6:
        return;
    L8:
        if (this.zzi != 0) goto L17;
        if (r9 == false) goto L13;
        zzu(r0, 3);
        int r10 = r0;
    L11:
        int r3 = r10;
    L22:
        if ((r10 % this.zze) != 0) goto L24;
        boolean r4 = true;
    L25:
        zzeq.zzg(r4, "bytesConsumed is not aligned to frame size: %s" + r10);
        if (r0 >= r3) goto L29;
        r2 = false;
    L29:
        zzeq.zzf(r2);
        this.zzl -= r10;
        int r5 = this.zzk + r10;
        this.zzk = r5;
        this.zzk = r5 % this.zzj.length;
        int r6 = this.zzi;
        int r7 = this.zze;
        this.zzi = r6 + (r3 / r7);
        this.zzh += (long) ((r10 - r3) / r7);
        return;
    L24:
        r4 = false;
        goto L25
    L13:
        if (r0 < (r1 >> 1)) goto L15;
        boolean r11 = true;
    L16:
        zzeq.zzf(r11);
        r10 = this.zzj.length >> 1;
        zzu(r10, 0);
        goto L11
    L15:
        r11 = false;
        goto L16
    L17:
        int r8 = r1 >> 1;
        int r12 = r0 - r8;
        if (r9 == false) goto L20;
        int r13 = zzq(r12) + (this.zzj.length >> 1);
        zzu(r13, 2);
        int r14 = r8 + r12;
        r3 = r13;
        r10 = r14;
        goto L22
    L20:
        int r15 = zzq(r12);
        zzu(r15, 1);
        r3 = r15;
        r10 = r12;
        goto L22
    }

    private final void zzu(int r10, int r11) {
        if (r10 != 0) goto L4;
        return;
    L4:
        boolean r1 = true;
        if (this.zzl < r10) goto L7;
        boolean r0 = true;
    L8:
        zzeq.zzd(r0);
        int r3 = this.zzk;
        if (r11 != 2) goto L17;
        int r4 = this.zzl;
        int r5 = r3 + r4;
        byte[] r6 = this.zzj;
        int r7 = r6.length;
        if (r5 > r7) goto L13;
        System.arraycopy(r6, r5 - r10, this.zzm, 0, r10);
    L22:
        if ((r10 % this.zze) != 0) goto L24;
        boolean r8 = true;
    L25:
        zzeq.zze(r8, "sizeToOutput is not aligned to frame size: " + r10);
        if (this.zzk >= this.zzj.length) goto L28;
        boolean r9 = true;
    L29:
        zzeq.zzf(r9);
        byte[] r12 = this.zzm;
        String r13 = "byteOutput size is not aligned to frame size " + r10;
        if ((r10 % this.zze) == 0) goto L33;
        r1 = false;
    L33:
        zzeq.zze(r1, r13);
        if (r11 == 3) goto L50;
        int r2 = 0;
    L36:
        if (r2 >= r10) goto L50;
        int r14 = r2 + 1;
        int r15 = zzs(r12[r14], r12[r2]);
        int r16 = 10;
        if (r11 != 0) goto L40;
        r16 = ((((r2 * 1000) / (r10 - 1)) * (-90)) / 1000) + 100;
    L42:
        int r17 = (r15 * r16) / 100;
        if (r17 < 32767) goto L46;
        r12[r2] = -1;
        r12[r14] = 127;
    L49:
        r2 = r2 + 2;
        goto L36
    L46:
        if (r17 > (-32768)) goto L48;
        r12[r2] = 0;
        r12[r14] = -128;
        goto L49
    L48:
        r12[r2] = (byte) (r17 & 255);
        r12[r14] = (byte) (r17 >> 8);
        goto L49
    L40:
        if (r11 != 2) goto L42;
        r16 = 10 + (((90000 * r2) / (r10 - 1)) / 1000);
    L50:
        zzj(r10).put(r12, 0, r10).flip();
        return;
    L28:
        r9 = false;
        goto L29
    L24:
        r8 = false;
        goto L25
    L13:
        int r18 = r4 - (r7 - r3);
        if (r18 < r10) goto L16;
        System.arraycopy(r6, r18 - r10, this.zzm, 0, r10);
        goto L22
    L16:
        int r19 = r10 - r18;
        System.arraycopy(r6, r7 - r19, this.zzm, 0, r19);
        System.arraycopy(this.zzj, 0, this.zzm, r19, r18);
        goto L22
    L17:
        int r20 = r3 + r10;
        byte[] r21 = this.zzj;
        int r22 = r21.length;
        if (r20 > r22) goto L20;
        System.arraycopy(r21, r3, this.zzm, 0, r10);
        goto L22
    L20:
        int r23 = r22 - r3;
        System.arraycopy(r21, r3, this.zzm, 0, r23);
        System.arraycopy(this.zzj, 0, this.zzm, r23, r10 - r23);
        goto L22
    L7:
        r0 = false;
        goto L8
    }

    private static final boolean zzv(byte r0, byte r1) {
        if (Math.abs(zzs(r0, r1)) <= 1024) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    public final void zze(ByteBuffer r10) {
    L3:
        if (r10.hasRemaining() == false) goto L49;
        if (zzn() == true) goto L60;
        boolean r1 = true;
        if (this.zzg != 0) goto L9;
        int r0 = r10.limit();
        r10.limit(Math.min(r0, r10.position() + this.zzj.length));
        int r2 = r10.limit() - 1;
    L38:
        if (r2 < r10.position()) goto L43;
        if (zzv(r10.get(r2), r10.get(r2 - 1)) == true) goto L41;
        r2 = r2 - 2;
        goto L38
    L41:
        int r3 = this.zze;
        int r4 = ((r2 / r3) * r3) + r3;
    L45:
        if (r4 != r10.position()) goto L47;
        this.zzg = 1;
    L48:
        r10.limit(r0);
        goto L3
    L47:
        r10.limit(Math.min(r4, r10.capacity()));
        zzj(r10.remaining()).put(r10).flip();
        goto L48
    L43:
        r4 = r10.position();
        goto L45
    L9:
        if (this.zzk >= this.zzj.length) goto L11;
        boolean r5 = true;
    L12:
        zzeq.zzf(r5);
        r0 = r10.limit();
        int r6 = r10.position() + 1;
    L14:
        if (r6 >= r10.limit()) goto L19;
        if (zzv(r10.get(r6), r10.get(r6 - 1)) == true) goto L17;
        r6 = r6 + 2;
        goto L14
    L17:
        int r7 = this.zze;
        int r8 = r7 * (r6 / r7);
    L20:
        int r9 = r8 - r10.position();
        int r11 = this.zzk;
        int r12 = this.zzl;
        int r13 = r11 + r12;
        int r14 = this.zzj.length;
        if (r13 >= r14) goto L23;
        int r15 = r14 - r13;
    L24:
        int r16 = Math.min(r9, r15);
        r10.limit(r10.position() + r16);
        r10.get(this.zzj, r13, r16);
        int r17 = this.zzl + r16;
        this.zzl = r17;
        if (r17 > this.zzj.length) goto L27;
        boolean r18 = true;
    L28:
        zzeq.zzf(r18);
        if (r8 >= r0) goto L32;
        if (r9 >= r15) goto L32;
    L33:
        zzt(r1);
        if (r1 == false) goto L48;
        this.zzg = 0;
        this.zzi = 0;
    L32:
        r1 = false;
        goto L33
    L27:
        r18 = false;
        goto L28
    L23:
        r13 = r12 - (r14 - r11);
        r15 = r11 - r13;
        goto L24
    L19:
        r8 = r10.limit();
        goto L20
    L11:
        r5 = false;
        goto L12
    L60:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzea, com.google.android.gms.internal.ads.zzdz
    public final boolean zzg() {
        if (this.zzd.zzb != (-1)) goto L5;
        return false;
    L5:
        if (this.zzf == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzea
    protected final zzdx zzi(zzdx r3) throws zzdy {
        if (r3.zzd != 2) goto L7;
        this.zzd = r3;
        int r0 = r3.zzc;
        this.zze = r0 + r0;
        return r3;
    L7:
        throw new zzdy("Unhandled input format:", r3);
    }

    @Override // com.google.android.gms.internal.ads.zzea
    public final void zzk() {
        if (zzg() == false) goto L7;
        int r0 = zzr(100000) / 2;
        int r1 = this.zze;
        int r2 = (r0 / r1) * r1;
        int r3 = r2 + r2;
        if (this.zzj.length == r3) goto L7;
        this.zzj = new byte[r3];
        this.zzm = new byte[r3];
    L7:
        this.zzg = 0;
        this.zzh = 0;
        this.zzi = 0;
        this.zzk = 0;
        this.zzl = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzea
    public final void zzl() {
        if (this.zzl <= 0) goto L6;
        zzt(true);
        this.zzi = 0;
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzea
    public final void zzm() {
        this.zzf = false;
        this.zzd = zzdx.zza;
        byte[] r0 = zzgd.zzf;
        this.zzj = r0;
        this.zzm = r0;
    }

    public final long zzo() {
        return this.zzh;
    }

    public final void zzp(boolean r1) {
        this.zzf = r1;
    }
}
