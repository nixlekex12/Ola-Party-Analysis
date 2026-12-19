package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaiy implements zzadu {

    @Deprecated
    public static final zzaea zza = null;
    private static final byte[] zzb = null;
    private static final byte[] zzc = null;
    private static final byte[] zzd = null;
    private static final byte[] zze = null;
    private static final UUID zzf = null;
    private static final Map zzg = null;
    private long zzA;
    private long zzB;

    @Nullable
    private zzaix zzC;
    private boolean zzD;
    private int zzE;
    private long zzF;
    private boolean zzG;
    private long zzH;
    private long zzI;
    private long zzJ;

    @Nullable
    private zzfl zzK;

    @Nullable
    private zzfl zzL;
    private boolean zzM;
    private boolean zzN;
    private int zzO;
    private long zzP;
    private long zzQ;
    private int zzR;
    private int zzS;
    private int[] zzT;
    private int zzU;
    private int zzV;
    private int zzW;
    private int zzX;
    private boolean zzY;
    private long zzZ;
    private int zzaa;
    private int zzab;
    private int zzac;
    private boolean zzad;
    private boolean zzae;
    private boolean zzaf;
    private int zzag;
    private byte zzah;
    private boolean zzai;
    private zzadx zzaj;
    private final zzait zzh;
    private final zzaja zzi;
    private final SparseArray zzj;
    private final boolean zzk;
    private final zzalt zzl;
    private final zzfu zzm;
    private final zzfu zzn;
    private final zzfu zzo;
    private final zzfu zzp;
    private final zzfu zzq;
    private final zzfu zzr;
    private final zzfu zzs;
    private final zzfu zzt;
    private final zzfu zzu;
    private final zzfu zzv;
    private ByteBuffer zzw;
    private long zzx;
    private long zzy;
    private long zzz;

    static {
        zza = new zzaiu();
        zzb = new byte[]{49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
        int r1 = zzgd.zza;
        zzc = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(zzfxs.zzc);
        zzd = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        zze = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        zzf = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap r0 = new HashMap();
        r0.put("htc_video_rotA-000", 0);
        r0.put("htc_video_rotA-090", 90);
        r0.put("htc_video_rotA-180", 180);
        r0.put("htc_video_rotA-270", 270);
        zzg = Collections.unmodifiableMap(r0);
    }

    @Deprecated
    public zzaiy() {
        this(new zzair(), 2, zzalt.zza);
    }

    zzaiy(zzait r5, int r6, zzalt r7) {
        this.zzy = -1;
        this.zzz = -9223372036854775807L;
        this.zzA = -9223372036854775807L;
        this.zzB = -9223372036854775807L;
        this.zzH = -1;
        this.zzI = -1;
        this.zzJ = -9223372036854775807L;
        this.zzh = r5;
        r5.zza(new zzaiw(this, null));
        this.zzl = r7;
        this.zzk = true;
        this.zzi = new zzaja();
        this.zzj = new SparseArray();
        this.zzo = new zzfu(4);
        this.zzp = new zzfu(ByteBuffer.allocate(4).putInt(-1).array());
        this.zzq = new zzfu(4);
        this.zzm = new zzfu(zzgr.zza);
        this.zzn = new zzfu(4);
        this.zzr = new zzfu();
        this.zzs = new zzfu();
        this.zzt = new zzfu(8);
        this.zzu = new zzfu();
        this.zzv = new zzfu();
        this.zzT = new int[1];
    }

    public zzaiy(zzalt r2, int r3) {
        this(new zzair(), 2, r2);
    }

    static /* bridge */ /* synthetic */ Map zza() {
        return zzg;
    }

    static /* bridge */ /* synthetic */ UUID zzg() {
        return zzf;
    }

    static /* bridge */ /* synthetic */ byte[] zzn() {
        return zzc;
    }

    @RequiresNonNull
    private final int zzo(zzadv r11, zzaix r12, int r13, boolean r14) throws IOException {
        if ("S_TEXT/UTF8".equals(r12.zzb) == false) goto L8;
        zzw(r11, zzb, r13);
    L5:
        int r15 = this.zzab;
        zzv();
        return r15;
    L8:
        if ("S_TEXT/ASS".equals(r12.zzb) == false) goto L11;
        zzw(r11, zzd, r13);
        goto L5
    L11:
        if ("S_TEXT/WEBVTT".equals(r12.zzb) == false) goto L13;
        zzw(r11, zze, r13);
        goto L5
    L13:
        zzafa r0 = r12.zzW;
        boolean r4 = true;
        if (this.zzad == false) goto L16;
    L66:
        int r16 = r13 + this.zzr.zze();
        if ("V_MPEG4/ISO/AVC".equals(r12.zzb) == false) goto L69;
    L82:
        byte[] r17 = this.zzn.zzM();
        r17[0] = 0;
        r17[1] = 0;
        r17[2] = 0;
        int r1 = r12.zzX;
        int r2 = 4 - r1;
    L84:
        if (this.zzaa >= r16) goto L93;
        int r5 = this.zzac;
        if (r5 == 0) goto L87;
        int r6 = zzp(r11, r0, r5);
        this.zzaa += r6;
        this.zzab += r6;
        this.zzac -= r6;
        goto L84
    L87:
        int r7 = Math.min(r1, this.zzr.zzb());
        ((zzadi) r11).zzn(r17, r2 + r7, r1 - r7, false);
        if (r7 <= 0) goto L90;
        this.zzr.zzG(r17, r2, r7);
    L90:
        this.zzaa += r1;
        this.zzn.zzK(0);
        this.zzac = this.zzn.zzp();
        this.zzm.zzK(0);
        zzaey.zzb(r0, this.zzm, 4);
        this.zzab += 4;
    L93:
        if ("A_VORBIS".equals(r12.zzb) == false) goto L5;
        this.zzp.zzK(0);
        zzaey.zzb(r0, this.zzp, 4);
        this.zzab += 4;
        goto L5
    L69:
        if ("V_MPEGH/ISO/HEVC".equals(r12.zzb) == true) goto L82;
        if (r12.zzT == null) goto L79;
        if (this.zzr.zze() == 0) goto L78;
        r4 = false;
    L78:
        zzeq.zzf(r4);
        r12.zzT.zzd(r11);
    L79:
        int r18 = this.zzaa;
        if (r18 >= r16) goto L93;
        int r19 = zzp(r11, r0, r16 - r18);
        this.zzaa += r19;
        this.zzab += r19;
        goto L79
    L16:
        if (r12.zzg == false) goto L55;
        this.zzW &= -1073741825;
        boolean r3 = this.zzae;
        int r8 = TJ.FLAG_FORCESSE3;
        if (r3 == true) goto L24;
        ((zzadi) r11).zzn(this.zzo.zzM(), 0, 1, false);
        this.zzaa++;
        if ((this.zzo.zzM()[0] & 128) == 128) goto L23;
        this.zzah = this.zzo.zzM()[0];
        this.zzae = true;
        goto L24
    L23:
        throw zzch.zza("Extension bit is set in signal byte", null);
    L24:
        byte r9 = this.zzah;
        if ((r9 & 1) != 1) goto L59;
        int r10 = r9 & 2;
        this.zzW |= 1073741824;
        if (this.zzai == true) goto L33;
        ((zzadi) r11).zzn(this.zzt.zzM(), 0, 8, false);
        this.zzaa += 8;
        this.zzai = true;
        zzfu r20 = this.zzo;
        if (r10 == 2) goto L32;
        r8 = 0;
    L32:
        r20.zzM()[0] = (byte) (r8 | 8);
        this.zzo.zzK(0);
        r0.zzr(this.zzo, 1, 1);
        this.zzab++;
        this.zzt.zzK(0);
        r0.zzr(this.zzt, 8, 1);
        this.zzab += 8;
    L33:
        if (r10 != 2) goto L59;
        if (this.zzaf == true) goto L37;
        ((zzadi) r11).zzn(this.zzo.zzM(), 0, 1, false);
        this.zzaa++;
        this.zzo.zzK(0);
        this.zzag = this.zzo.zzm();
        this.zzaf = true;
    L37:
        int r21 = this.zzag * 4;
        this.zzo.zzH(r21);
        ((zzadi) r11).zzn(this.zzo.zzM(), 0, r21, false);
        this.zzaa += r21;
        int r22 = (this.zzag >> 1) + 1;
        int r23 = (r22 * 6) + 2;
        ByteBuffer r24 = this.zzw;
        if (r24 != null) goto L40;
    L41:
        this.zzw = ByteBuffer.allocate(r23);
    L42:
        this.zzw.position(0);
        this.zzw.putShort((short) r22);
        int r25 = 0;
        int r26 = 0;
    L43:
        int r27 = this.zzag;
        if (r25 >= r27) goto L50;
        int r28 = this.zzo.zzp();
        int r29 = r28 - r26;
        if ((r25 % 2) != 0) goto L48;
        this.zzw.putShort((short) r29);
    L49:
        r25 = r25 + 1;
        r26 = r28;
        goto L43
    L48:
        this.zzw.putInt(r29);
        goto L49
    L50:
        int r30 = (r13 - this.zzaa) - r26;
        if ((r27 & 1) != 1) goto L53;
        this.zzw.putInt(r30);
    L54:
        this.zzu.zzI(this.zzw.array(), r23);
        r0.zzr(this.zzu, r23, 1);
        this.zzab += r23;
        goto L59
    L53:
        this.zzw.putShort((short) r30);
        this.zzw.putInt(0);
        goto L54
    L40:
        if (r24.capacity() >= r23) goto L42;
    L59:
        if ("A_OPUS".equals(r12.zzb) == false) goto L63;
        if (r14 == true) goto L64;
    L65:
        this.zzad = true;
    L64:
        this.zzW |= 268435456;
        this.zzv.zzH(0);
        int r110 = (this.zzr.zze() + r13) - this.zzaa;
        this.zzo.zzH(4);
        this.zzo.zzM()[0] = (byte) ((r110 >> 24) & 255);
        this.zzo.zzM()[1] = (byte) ((r110 >> 16) & 255);
        this.zzo.zzM()[2] = (byte) ((r110 >> 8) & 255);
        this.zzo.zzM()[3] = (byte) (r110 & 255);
        r0.zzr(this.zzo, 4, 2);
        this.zzab += 4;
        goto L65
    L63:
        if (r12.zzf <= 0) goto L65;
    L55:
        byte[] r31 = r12.zzh;
        if (r31 == null) goto L59;
        this.zzr.zzI(r31, r31.length);
        goto L59
    }

    private final int zzp(zzadv r2, zzafa r3, int r4) throws IOException {
        int r0 = this.zzr.zzb();
        if (r0 <= 0) goto L6;
        int r5 = Math.min(r4, r0);
        zzaey.zzb(r3, this.zzr, r5);
        return r5;
    L6:
        return zzaey.zza(r3, r2, r4, false);
    }

    private final long zzq(long r8) throws zzch {
        long r2 = this.zzz;
        if (r2 == (-9223372036854775807L)) goto L7;
        return zzgd.zzt(r8, r2, 1000, RoundingMode.FLOOR);
    L7:
        throw zzch.zza("Can't scale timecode prior to timecodeScale being set.", null);
    }

    @EnsuresNonNull
    private final void zzr(int r3) throws zzch {
        if (this.zzK == null) goto L8;
        if (this.zzL == null) goto L8;
        return;
    L8:
        throw zzch.zza("Element " + r3 + " must be in a Cues", null);
    }

    @EnsuresNonNull
    private final void zzs(int r3) throws zzch {
        if (this.zzC == null) goto L6;
        return;
    L6:
        throw zzch.zza("Element " + r3 + " must be in a TrackEntry", null);
    }

    @RequiresNonNull
    private final void zzt(zzaix r18, long r19, int r21, int r22, int r23) {
        zzafb r2 = r18.zzT;
        if (r2 == null) goto L6;
        r2.zzc(r18.zzW, r19, r21, r22, r23, r18.zzi);
    L60:
        this.zzN = true;
        return;
    L6:
        if ("S_TEXT/UTF8".equals(r18.zzb) == true) goto L12;
        if ("S_TEXT/ASS".equals(r18.zzb) == true) goto L12;
        if ("S_TEXT/WEBVTT".equals(r18.zzb) == true) goto L12;
    L18:
        int r3 = r22;
    L54:
        if ((r21 & 268435456) != 0) goto L56;
    L59:
        zzafa r10 = r18.zzW;
        r10.zzs(r19, r21, r3, r23, r18.zzi);
        goto L60
    L56:
        if (this.zzS <= 1) goto L58;
        this.zzv.zzH(0);
        goto L59
    L58:
        int r4 = this.zzv.zze();
        r18.zzW.zzr(this.zzv, r4, 2);
        r3 = r3 + r4;
    L12:
        if (this.zzS <= 1) goto L15;
        String r5 = "Skipping subtitle sample in laced block.";
    L14:
        zzfk.zzf("MatroskaExtractor", r5);
        goto L18
    L15:
        long r11 = this.zzQ;
        if (r11 != (-9223372036854775807L)) goto L19;
        r5 = "Skipping subtitle sample with no duration.";
        goto L14
    L19:
        String r6 = r18.zzb;
        byte[] r8 = this.zzs.zzM();
        int r12 = r6.hashCode();
        if (r12 == 738597099) goto L33;
        if (r12 == 1045209816) goto L30;
        if (r12 == 1422270023) goto L27;
    L35:
        byte r7 = -1;
    L36:
        long r9 = 1000;
        if (r7 == 0) goto L44;
        if (r7 == 1) goto L43;
        if (r7 != 2) goto L42;
        int r13 = 25;
        String r14 = "%02d:%02d:%02d.%03d";
    L45:
        byte[] r15 = zzx(r11, r14, r9);
        System.arraycopy(r15, 0, r8, r13, r15.length);
        int r16 = this.zzs.zzd();
    L47:
        if (r16 >= this.zzs.zze()) goto L52;
        if (this.zzs.zzM()[r16] == 0) goto L50;
        r16 = r16 + 1;
        goto L47
    L50:
        this.zzs.zzJ(r16);
    L52:
        zzafa r17 = r18.zzW;
        zzfu r20 = this.zzs;
        zzaey.zzb(r17, r20, r20.zze());
        r3 = r22 + this.zzs.zze();
        goto L54
    L42:
        throw new IllegalArgumentException();
    L43:
        r13 = 21;
        r9 = 10000;
        r14 = "%01d:%02d:%02d:%02d";
        goto L45
    L44:
        r13 = 19;
        r14 = "%02d:%02d:%02d,%03d";
        goto L45
    L27:
        if (r6.equals("S_TEXT/UTF8") == false) goto L35;
        r7 = 0;
        goto L36
    L30:
        if (r6.equals("S_TEXT/WEBVTT") == false) goto L35;
        r7 = 2;
        goto L36
    L33:
        if (r6.equals("S_TEXT/ASS") == false) goto L35;
        r7 = 1;
        goto L36
    }

    private final void zzu(zzadv r5, int r6) throws IOException {
        if (this.zzo.zze() < r6) goto L6;
        return;
    L6:
        if (this.zzo.zzc() >= r6) goto L8;
        zzfu r0 = this.zzo;
        int r1 = r0.zzc();
        r0.zzE(Math.max(r1 + r1, r6));
    L8:
        zzfu r2 = this.zzo;
        zzadi r7 = (zzadi) r5;
        r7.zzn(r2.zzM(), r2.zze(), r6 - r2.zze(), false);
        this.zzo.zzJ(r6);
    }

    private final void zzv() {
        this.zzaa = 0;
        this.zzab = 0;
        this.zzac = 0;
        this.zzad = false;
        this.zzae = false;
        this.zzaf = false;
        this.zzag = 0;
        this.zzah = 0;
        this.zzai = false;
        this.zzr.zzH(0);
    }

    private final void zzw(zzadv r6, byte[] r7, int r8) throws IOException {
        int r0 = r7.length;
        int r1 = r0 + r8;
        if (this.zzs.zzc() >= r1) goto L5;
        zzfu r2 = this.zzs;
        byte[] r9 = Arrays.copyOf(r7, r1 + r8);
        r2.zzI(r9, r9.length);
    L6:
        zzadi r10 = (zzadi) r6;
        r10.zzn(this.zzs.zzM(), r0, r8, false);
        this.zzs.zzK(0);
        this.zzs.zzJ(r1);
        return;
    L5:
        System.arraycopy(r7, 0, this.zzs.zzM(), 0, r0);
        goto L6
    }

    private static byte[] zzx(long r10, String r12, long r13) {
        if (r10 == (-9223372036854775807L)) goto L5;
        boolean r2 = true;
    L6:
        zzeq.zzd(r2);
        int r5 = (int) (r10 / 3600000000L);
        long r11 = r10 - (((long) r5) * 3600000000L);
        int r4 = (int) (r11 / 60000000);
        long r14 = r11 - (((long) r4) * 60000000);
        int r3 = (int) (r14 / 1000000);
        String r15 = String.format(Locale.US, r12, new Object[]{Integer.valueOf(r5), Integer.valueOf(r4), Integer.valueOf(r3), Integer.valueOf((int) ((r14 - (((long) r3) * 1000000)) / r13))});
        int r16 = zzgd.zza;
        return r15.getBytes(zzfxs.zzc);
    L5:
        r2 = false;
        goto L6
    }

    private static int[] zzy(@Nullable int[] r1, int r2) {
        if (r1 == null) goto L4;
        int r0 = r1.length;
        if (r0 < r2) goto L9;
        return r1;
    L9:
        return new int[Math.max(r0 + r0, r2)];
    L4:
        return new int[r2];
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final int zzb(zzadv r7, zzaeq r8) throws IOException {
        int r0 = 0;
        this.zzN = false;
    L4:
        if (this.zzN == true) goto L25;
        if (this.zzh.zzc(r7) == false) goto L18;
        long r1 = r7.zzf();
        if (this.zzG == true) goto L9;
        if (this.zzD == false) goto L4;
        long r2 = this.zzI;
        if (r2 == (-1)) goto L4;
        r8.zza = r2;
        this.zzI = -1;
        return 1;
    L9:
        this.zzI = r1;
        r8.zza = this.zzH;
        this.zzG = false;
        return 1;
    L18:
        if (r0 >= this.zzj.size()) goto L23;
        zzaix r9 = (zzaix) this.zzj.valueAt(r0);
        zzaix.zzd(r9);
        zzafb r10 = r9.zzT;
        if (r10 == null) goto L22;
        r10.zza(r9.zzW, r9.zzi);
    L22:
        r0 = r0 + 1;
        goto L18
    L23:
        return -1;
    L25:
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final /* synthetic */ List zzc() {
        return zzgbc.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zzd(zzadx r1) {
        this.zzaj = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    @CallSuper
    public final void zze(long r1, long r3) {
        this.zzJ = -9223372036854775807L;
        int r2 = 0;
        this.zzO = 0;
        this.zzh.zzb();
        this.zzi.zze();
        zzv();
    L4:
        if (r2 >= this.zzj.size()) goto L9;
        zzafb r4 = ((zzaix) this.zzj.valueAt(r2)).zzT;
        if (r4 == null) goto L8;
        r4.zzb();
    L8:
        r2 = r2 + 1;
        goto L4
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final boolean zzf(zzadv r2) throws IOException {
        return new zzaiz().zza(r2);
    }

    @CallSuper
    protected final void zzh(int r20, int r21, zzadv r22) throws IOException {
        int r0 = r20;
        int r9 = 1;
        int r10 = 0;
        if (r0 == 161) goto L51;
        if (r0 == 163) goto L51;
        if (r0 == 165) goto L41;
        if (r0 != 16877) goto L10;
        zzs(r20);
        zzaix r1 = this.zzC;
        if (zzaix.zza(r1) != 1685485123) goto L34;
    L38:
        byte[] r2 = new byte[r21];
        r1.zzN = r2;
        ((zzadi) r22).zzn(r2, 0, r21, false);
        return;
    L34:
        if (zzaix.zza(r1) == 1685480259) goto L38;
        ((zzadi) r22).zzo(r21, false);
        return;
    L10:
        if (r0 != 16981) goto L12;
        zzs(r20);
        byte[] r3 = new byte[r21];
        this.zzC.zzh = r3;
        ((zzadi) r22).zzn(r3, 0, r21, false);
        return;
    L12:
        if (r0 != 18402) goto L14;
        byte[] r4 = new byte[r21];
        ((zzadi) r22).zzn(r4, 0, r21, false);
        zzs(r20);
        this.zzC.zzi = new zzaez(1, r4, 0, 0);
        return;
    L14:
        if (r0 != 21419) goto L16;
        Arrays.fill(this.zzq.zzM(), (byte) 0);
        zzadi r5 = (zzadi) r22;
        r5.zzn(this.zzq.zzM(), 4 - r21, r21, false);
        this.zzq.zzK(0);
        this.zzE = (int) this.zzq.zzu();
        return;
    L16:
        if (r0 != 25506) goto L18;
        zzs(r20);
        byte[] r6 = new byte[r21];
        this.zzC.zzj = r6;
        ((zzadi) r22).zzn(r6, 0, r21, false);
        return;
    L18:
        if (r0 != 30322) goto L22;
        zzs(r20);
        byte[] r7 = new byte[r21];
        this.zzC.zzv = r7;
        ((zzadi) r22).zzn(r7, 0, r21, false);
        return;
    L22:
        throw zzch.zza("Unexpected id: " + r0, null);
    L41:
        if (this.zzO != 2) goto L129;
        zzaix r8 = (zzaix) this.zzj.get(this.zzU);
        if (this.zzX == 4) goto L46;
    L49:
        ((zzadi) r22).zzo(r21, false);
        return;
    L46:
        if ("V_VP9".equals(r8.zzb) == false) goto L49;
        this.zzv.zzH(r21);
        ((zzadi) r22).zzn(this.zzv.zzM(), 0, r21, false);
        return;
    L129:
        return;
    L51:
        int r11 = 8;
        if (this.zzO != 0) goto L54;
        this.zzU = (int) this.zzi.zzd(r22, false, true, 8);
        this.zzV = this.zzi.zza();
        this.zzQ = -9223372036854775807L;
        this.zzO = 1;
        this.zzo.zzH(0);
    L54:
        zzaix r12 = (zzaix) this.zzj.get(this.zzU);
        if (r12 != null) goto L58;
        ((zzadi) r22).zzo(r21 - this.zzV, false);
        this.zzO = 0;
        return;
    L58:
        zzaix.zzd(r12);
        if (this.zzO != 1) goto L119;
        zzu(r22, 3);
        int r13 = (this.zzo.zzM()[2] & 6) >> 1;
        if (r13 != 0) goto L63;
        this.zzS = 1;
        int[] r14 = zzy(this.zzT, 1);
        this.zzT = r14;
        r14[0] = (r21 - this.zzV) - 3;
    L105:
        this.zzP = this.zzJ + zzq((this.zzo.zzM()[0] << 8) | (this.zzo.zzM()[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        if (r12.zzd != 2) goto L108;
    L114:
        int r15 = 1;
    L115:
        this.zzW = r15;
        this.zzO = 2;
        this.zzR = 0;
        goto L119
    L108:
        if (r0 == 163) goto L110;
    L113:
        r15 = 0;
        goto L115
    L110:
        if ((this.zzo.zzM()[2] & 128) != 128) goto L112;
        r0 = 163;
        goto L114
    L112:
        r0 = 163;
        goto L113
    L63:
        zzu(r22, 4);
        int r16 = (this.zzo.zzM()[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + 1;
        this.zzS = r16;
        int[] r17 = zzy(this.zzT, r16);
        this.zzT = r17;
        if (r13 != 2) goto L66;
        int r18 = (r21 - this.zzV) - 4;
        int r19 = this.zzS;
        Arrays.fill(r17, 0, r19, r18 / r19);
        goto L105
    L66:
        if (r13 != 1) goto L75;
        int r23 = 0;
        int r24 = 0;
        int r25 = 4;
    L68:
        int r110 = this.zzS - 1;
        if (r23 >= r110) goto L74;
        this.zzT[r23] = 0;
    L71:
        r25 = r25 + 1;
        zzu(r22, r25);
        int r111 = this.zzo.zzM()[r25 - 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int[] r112 = this.zzT;
        int r113 = r112[r23] + r111;
        r112[r23] = r113;
        if (r111 == 255) goto L71;
        r24 = r24 + r113;
        r23 = r23 + 1;
        goto L68
    L74:
        this.zzT[r110] = ((r21 - this.zzV) - r25) - r24;
        goto L105
    L75:
        if (r13 != 3) goto L117;
        int r26 = 0;
        int r27 = 4;
        int r114 = 0;
    L77:
        int r115 = this.zzS - 1;
        if (r26 >= r115) goto L104;
        this.zzT[r26] = r10;
        r27 = r27 + 1;
        zzu(r22, r27);
        int r116 = r27 - 1;
        if (this.zzo.zzM()[r116] == 0) goto L103;
        int r117 = 0;
    L82:
        if (r117 >= r11) goto L91;
        int r28 = r9 << (7 - r117);
        if ((this.zzo.zzM()[r116] & r28) != 0) goto L85;
        r117 = r117 + 1;
        r9 = 1;
        r11 = 8;
        goto L82
    L85:
        r27 = r27 + r117;
        zzu(r22, r27);
        long r29 = (~r28) & (this.zzo.zzM()[r116] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        int r30 = r116 + 1;
    L86:
        if (r30 >= r27) goto L88;
        r29 = (r29 << r11) | ((long) (this.zzo.zzM()[r30] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        r30 = r30 + 1;
        r11 = 8;
        goto L86
    L88:
        if (r26 <= 0) goto L93;
        r29 = r29 - ((1 << ((r117 * 7) + 6)) - 1);
    L93:
        if (r29 < (-2147483648L)) goto L101;
        if (r29 > 2147483647L) goto L101;
        int[] r31 = this.zzT;
        int r32 = (int) r29;
        if (r26 == 0) goto L99;
        r32 = r32 + r31[r26 - 1];
    L99:
        r31[r26] = r32;
        r114 = r114 + r32;
        r26 = r26 + 1;
        r9 = 1;
        r10 = 0;
        r11 = 8;
    L101:
        throw zzch.zza("EBML lacing sample size out of range.", null);
    L91:
        r29 = 0;
        goto L93
    L103:
        throw zzch.zza("No valid varint length mask found", null);
    L104:
        this.zzT[r115] = ((r21 - this.zzV) - r27) - r114;
        goto L105
    L117:
        throw zzch.zza("Unexpected lacing value: 2", null);
    L119:
        if (r0 != 163) goto L126;
    L120:
        int r33 = this.zzR;
        if (r33 >= this.zzS) goto L123;
        zzt(r12, ((long) ((this.zzR * r12.zze) / 1000)) + this.zzP, this.zzW, zzo(r22, r12, this.zzT[r33], false), 0);
        this.zzR++;
        goto L120
    L123:
        this.zzO = 0;
        return;
    L126:
        int r34 = this.zzR;
        if (r34 >= this.zzS) goto L144;
        int[] r35 = this.zzT;
        r35[r34] = zzo(r22, r12, r35[r34], true);
        this.zzR++;
        goto L126
    }

    @CallSuper
    protected final void zzi(int r22) throws zzch {
        zzeq.zzb(this.zzaj);
        byte r2 = 8;
        if (r22 == 160) goto L196;
        if (r22 != 174) goto L7;
        zzaix r0 = this.zzC;
        zzeq.zzb(r0);
        String r5 = r0.zzb;
        if (r5 == null) goto L194;
        switch(r5.hashCode()) {
            case -2095576542: goto L185;
            case -2095575984: goto L182;
            case -1985379776: goto L179;
            case -1784763192: goto L176;
            case -1730367663: goto L173;
            case -1482641358: goto L170;
            case -1482641357: goto L167;
            case -1373388978: goto L164;
            case -933872740: goto L161;
            case -538363189: goto L158;
            case -538363109: goto L155;
            case -425012669: goto L152;
            case -356037306: goto L149;
            case 62923557: goto L146;
            case 62923603: goto L143;
            case 62927045: goto L140;
            case 82318131: goto L137;
            case 82338133: goto L134;
            case 82338134: goto L131;
            case 99146302: goto L128;
            case 444813526: goto L125;
            case 542569478: goto L122;
            case 635596514: goto L119;
            case 725948237: goto L116;
            case 725957860: goto L113;
            case 738597099: goto L110;
            case 855502857: goto L107;
            case 1045209816: goto L104;
            case 1422270023: goto L101;
            case 1809237540: goto L98;
            case 1950749482: goto L95;
            case 1950789798: goto L92;
            case 1951062397: goto L89;
            default: goto L187;
        };
    L187:
        r2 = -1;
    L188:
        switch(r2) {
            case 0: goto L190;
            case 1: goto L190;
            case 2: goto L190;
            case 3: goto L190;
            case 4: goto L190;
            case 5: goto L190;
            case 6: goto L190;
            case 7: goto L190;
            case 8: goto L190;
            case 9: goto L190;
            case 10: goto L190;
            case 11: goto L190;
            case 12: goto L190;
            case 13: goto L190;
            case 14: goto L190;
            case 15: goto L190;
            case 16: goto L190;
            case 17: goto L190;
            case 18: goto L190;
            case 19: goto L190;
            case 20: goto L190;
            case 21: goto L190;
            case 22: goto L190;
            case 23: goto L190;
            case 24: goto L190;
            case 25: goto L190;
            case 26: goto L190;
            case 27: goto L190;
            case 28: goto L190;
            case 29: goto L190;
            case 30: goto L190;
            case 31: goto L190;
            case 32: goto L190;
            default: goto L191;
        };
    L190:
        r0.zze(this.zzaj, r0.zzc);
        this.zzj.put(r0.zzc, r0);
    L191:
        this.zzC = null;
        return;
    L89:
        if (r5.equals("A_OPUS") == false) goto L187;
        r2 = 11;
        goto L188
    L92:
        if (r5.equals("A_FLAC") == false) goto L187;
        r2 = 22;
        goto L188
    L95:
        if (r5.equals("A_EAC3") == false) goto L187;
        r2 = 17;
        goto L188
    L98:
        if (r5.equals("V_MPEG2") == false) goto L187;
        r2 = 3;
        goto L188
    L101:
        if (r5.equals("S_TEXT/UTF8") == false) goto L187;
        r2 = 27;
        goto L188
    L104:
        if (r5.equals("S_TEXT/WEBVTT") == false) goto L187;
        r2 = 29;
        goto L188
    L107:
        if (r5.equals("V_MPEGH/ISO/HEVC") == false) goto L187;
    L110:
        if (r5.equals("S_TEXT/ASS") == false) goto L187;
        r2 = 28;
        goto L188
    L113:
        if (r5.equals("A_PCM/INT/LIT") == false) goto L187;
        r2 = 24;
        goto L188
    L116:
        if (r5.equals("A_PCM/INT/BIG") == false) goto L187;
        r2 = 25;
        goto L188
    L119:
        if (r5.equals("A_PCM/FLOAT/IEEE") == false) goto L187;
        r2 = 26;
        goto L188
    L122:
        if (r5.equals("A_DTS/EXPRESS") == false) goto L187;
        r2 = 20;
        goto L188
    L125:
        if (r5.equals("V_THEORA") == false) goto L187;
        r2 = 10;
        goto L188
    L128:
        if (r5.equals("S_HDMV/PGS") == false) goto L187;
        r2 = 31;
        goto L188
    L131:
        if (r5.equals("V_VP9") == false) goto L187;
        r2 = 1;
        goto L188
    L134:
        if (r5.equals("V_VP8") == false) goto L187;
        r2 = 0;
        goto L188
    L137:
        if (r5.equals("V_AV1") == false) goto L187;
        r2 = 2;
        goto L188
    L140:
        if (r5.equals("A_DTS") == false) goto L187;
        r2 = 19;
        goto L188
    L143:
        if (r5.equals("A_AC3") == false) goto L187;
        r2 = 16;
        goto L188
    L146:
        if (r5.equals("A_AAC") == false) goto L187;
        r2 = 13;
        goto L188
    L149:
        if (r5.equals("A_DTS/LOSSLESS") == false) goto L187;
        r2 = 21;
        goto L188
    L152:
        if (r5.equals("S_VOBSUB") == false) goto L187;
        r2 = 30;
        goto L188
    L155:
        if (r5.equals("V_MPEG4/ISO/AVC") == false) goto L187;
        r2 = 7;
        goto L188
    L158:
        if (r5.equals("V_MPEG4/ISO/ASP") == false) goto L187;
        r2 = 5;
        goto L188
    L161:
        if (r5.equals("S_DVBSUB") == false) goto L187;
        r2 = 32;
        goto L188
    L164:
        if (r5.equals("V_MS/VFW/FOURCC") == false) goto L187;
        r2 = 9;
        goto L188
    L167:
        if (r5.equals("A_MPEG/L3") == false) goto L187;
        r2 = 15;
        goto L188
    L170:
        if (r5.equals("A_MPEG/L2") == false) goto L187;
        r2 = 14;
        goto L188
    L173:
        if (r5.equals("A_VORBIS") == false) goto L187;
        r2 = 12;
        goto L188
    L176:
        if (r5.equals("A_TRUEHD") == false) goto L187;
        r2 = 18;
        goto L188
    L179:
        if (r5.equals("A_MS/ACM") == false) goto L187;
        r2 = 23;
        goto L188
    L182:
        if (r5.equals("V_MPEG4/ISO/SP") == false) goto L187;
        r2 = 4;
        goto L188
    L185:
        if (r5.equals("V_MPEG4/ISO/AP") == false) goto L187;
        r2 = 6;
        goto L188
    L194:
        throw zzch.zza("CodecId is missing in TrackEntry element", null);
    L7:
        if (r22 != 19899) goto L9;
        int r1 = this.zzE;
        if (r1 == (-1)) goto L82;
        long r6 = this.zzF;
        if (r6 == (-1)) goto L82;
        if (r1 != 475249515) goto L228;
        this.zzH = r6;
        return;
    L228:
        return;
    L82:
        throw zzch.zza("Mandatory element SeekID or SeekPosition not found", null);
    L9:
        if (r22 != 25152) goto L11;
        zzs(r22);
        zzaix r3 = this.zzC;
        if (r3.zzg == true) goto L69;
        return;
    L69:
        if (r3.zzi == null) goto L73;
        r3.zzk = new zzae(null, new zzad[]{new zzad(zzo.zza, null, "video/webm", this.zzC.zzi.zzb)});
        return;
    L73:
        throw zzch.zza("Encrypted Track found but ContentEncKeyID was not found", null);
    L11:
        if (r22 != 28032) goto L13;
        zzs(r22);
        zzaix r4 = this.zzC;
        if (r4.zzg == true) goto L62;
        return;
    L62:
        if (r4.zzh != null) goto L65;
        return;
    L65:
        throw zzch.zza("Combining encryption and compression is not supported", null);
    L13:
        if (r22 == 357149030) goto L53;
        if (r22 == 374648427) goto L47;
        if (r22 == 475249515) goto L19;
        return;
    L19:
        if (this.zzD == true) goto L44;
        zzadx r7 = this.zzaj;
        zzfl r8 = this.zzK;
        zzfl r9 = this.zzL;
        if (this.zzy != (-1)) goto L23;
    L42:
        zzaet r10 = new zzaes(this.zzB, 0);
    L43:
        r7.zzO(r10);
        this.zzD = true;
        goto L44
    L23:
        if (this.zzB == (-9223372036854775807L)) goto L42;
        if (r8 == null) goto L42;
        if (r8.zza() == 0) goto L42;
        if (r9 == null) goto L42;
        if (r9.zza() != r8.zza()) goto L42;
        int r11 = r8.zza();
        int[] r12 = new int[r11];
        long[] r13 = new long[r11];
        long[] r14 = new long[r11];
        long[] r15 = new long[r11];
        int r16 = 0;
    L32:
        if (r16 >= r11) goto L34;
        r15[r16] = r8.zzb(r16);
        r13[r16] = this.zzy + r9.zzb(r16);
        r16 = r16 + 1;
        goto L32
    L34:
        int r17 = 0;
    L35:
        int r18 = r11 - 1;
        if (r17 >= r18) goto L38;
        int r19 = r17 + 1;
        r12[r17] = (int) (r13[r19] - r13[r17]);
        r14[r17] = r15[r19] - r15[r17];
        r17 = r19;
        goto L35
    L38:
        r12[r18] = (int) ((this.zzy + this.zzx) - r13[r18]);
        long r20 = this.zzB - r15[r18];
        r14[r18] = r20;
        if (r20 > 0) goto L41;
        zzfk.zzf("MatroskaExtractor", "Discarding last cue point with unexpected duration: " + r20);
        r12 = Arrays.copyOf(r12, r18);
        r13 = Arrays.copyOf(r13, r18);
        r14 = Arrays.copyOf(r14, r18);
        r15 = Arrays.copyOf(r15, r18);
    L41:
        r10 = new zzadg(r12, r13, r14, r15);
    L44:
        this.zzK = null;
        this.zzL = null;
        return;
    L47:
        if (this.zzj.size() == 0) goto L51;
        this.zzaj.zzD();
        return;
    L51:
        throw zzch.zza("No valid tracks were found", null);
    L53:
        if (this.zzz != (-9223372036854775807L)) goto L55;
        this.zzz = 1000000;
    L55:
        long r21 = this.zzA;
        if (r21 == (-9223372036854775807L)) goto L225;
        this.zzB = zzq(r21);
        return;
    L225:
        return;
    L196:
        if (this.zzO != 2) goto L229;
        zzaix r23 = (zzaix) this.zzj.get(this.zzU);
        zzaix.zzd(r23);
        if (this.zzZ > 0) goto L200;
    L202:
        int r24 = 0;
        int r25 = 0;
    L204:
        if (r25 >= this.zzS) goto L206;
        r24 = r24 + this.zzT[r25];
        r25 = r25 + 1;
        goto L204
    L206:
        int r26 = 0;
    L208:
        if (r26 >= this.zzS) goto L217;
        long r27 = this.zzP + ((long) ((r23.zze * r26) / 1000));
        int r28 = this.zzW;
        if (r26 == 0) goto L212;
        int r29 = r26;
        int r30 = r28;
    L216:
        int r31 = this.zzT[r29];
        int r110 = r24 - r31;
        zzt(r23, r27, r30, r31, r110);
        r26 = r29 + 1;
        r24 = r110;
        goto L208
    L212:
        if (this.zzY == true) goto L214;
        r28 = r28 | 1;
    L214:
        r30 = r28;
        r29 = 0;
        goto L216
    L217:
        this.zzO = 0;
        return;
    L200:
        if ("A_OPUS".equals(r23.zzb) == false) goto L202;
        zzfu r32 = this.zzv;
        byte[] r33 = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.zzZ).array();
        r32.zzI(r33, r33.length);
        goto L202
    }

    @CallSuper
    protected final void zzj(int r2, double r3) throws zzch {
        if (r2 != 181) goto L5;
        zzs(r2);
        int r4 = (int) r3;
        this.zzC.zzQ = r4;
        return;
    L5:
        if (r2 == 17545) goto L35;
        switch(r2) {
            case 21969: goto L33;
            case 21970: goto L31;
            case 21971: goto L29;
            case 21972: goto L27;
            case 21973: goto L25;
            case 21974: goto L23;
            case 21975: goto L21;
            case 21976: goto L19;
            case 21977: goto L17;
            case 21978: goto L15;
            default: goto L7;
        };
    L7:
        switch(r2) {
            case 30323: goto L13;
            case 30324: goto L11;
            case 30325: goto L9;
            default: goto L8;
        };
    L8:
        return;
    L9:
        zzs(r2);
        this.zzC.zzu = (float) r3;
        return;
    L11:
        zzs(r2);
        this.zzC.zzt = (float) r3;
        return;
    L13:
        zzs(r2);
        this.zzC.zzs = (float) r3;
        return;
    L15:
        zzs(r2);
        this.zzC.zzM = (float) r3;
        return;
    L17:
        zzs(r2);
        this.zzC.zzL = (float) r3;
        return;
    L19:
        zzs(r2);
        this.zzC.zzK = (float) r3;
        return;
    L21:
        zzs(r2);
        this.zzC.zzJ = (float) r3;
        return;
    L23:
        zzs(r2);
        this.zzC.zzI = (float) r3;
        return;
    L25:
        zzs(r2);
        this.zzC.zzH = (float) r3;
        return;
    L27:
        zzs(r2);
        this.zzC.zzG = (float) r3;
        return;
    L29:
        zzs(r2);
        this.zzC.zzF = (float) r3;
        return;
    L31:
        zzs(r2);
        this.zzC.zzE = (float) r3;
        return;
    L33:
        zzs(r2);
        this.zzC.zzD = (float) r3;
        return;
    L35:
        this.zzA = (long) r3;
    }

    @CallSuper
    protected final void zzk(int r9, long r10) throws zzch {
        if (r9 == 20529) goto L153;
        if (r9 == 20530) goto L148;
        boolean r0 = false;
        switch(r9) {
            case 131: goto L145;
            case 136: goto L141;
            case 155: goto L138;
            case 159: goto L136;
            case 176: goto L134;
            case 179: goto L132;
            case 186: goto L130;
            case 215: goto L128;
            case 231: goto L126;
            case 238: goto L124;
            case 241: goto L121;
            case 251: goto L118;
            case 16871: goto L116;
            case 16980: goto L112;
            case 17029: goto L105;
            case 17143: goto L100;
            case 18401: goto L95;
            case 18408: goto L90;
            case 21420: goto L87;
            case 21432: goto L72;
            case 21680: goto L70;
            case 21682: goto L68;
            case 21690: goto L66;
            case 21930: goto L62;
            case 21938: goto L59;
            case 21998: goto L57;
            case 22186: goto L55;
            case 22203: goto L53;
            case 25188: goto L51;
            case 30114: goto L49;
            case 30321: goto L35;
            case 2352003: goto L33;
            case 2807729: goto L31;
            default: goto L9;
        };
    L31:
        this.zzz = r10;
        return;
    L33:
        zzs(r9);
        this.zzC.zze = (int) r10;
        return;
    L35:
        int r11 = (int) r10;
        zzs(r9);
        if (r11 == 0) goto L47;
        if (r11 == 1) goto L45;
        if (r11 == 2) goto L43;
        if (r11 != 3) goto L162;
        this.zzC.zzr = 3;
        return;
    L162:
        return;
    L43:
        this.zzC.zzr = 2;
        return;
    L45:
        this.zzC.zzr = 1;
        return;
    L47:
        this.zzC.zzr = 0;
        return;
    L49:
        this.zzZ = r10;
        return;
    L51:
        zzs(r9);
        this.zzC.zzP = (int) r10;
        return;
    L53:
        zzs(r9);
        this.zzC.zzS = r10;
        return;
    L55:
        zzs(r9);
        this.zzC.zzR = r10;
        return;
    L57:
        zzs(r9);
        this.zzC.zzf = (int) r10;
        return;
    L59:
        zzs(r9);
        zzaix r12 = this.zzC;
        r12.zzx = true;
        r12.zzn = (int) r10;
        return;
    L66:
        zzs(r9);
        this.zzC.zzp = (int) r10;
        return;
    L68:
        zzs(r9);
        this.zzC.zzq = (int) r10;
        return;
    L70:
        zzs(r9);
        this.zzC.zzo = (int) r10;
        return;
    L72:
        int r13 = (int) r10;
        zzs(r9);
        if (r13 == 0) goto L85;
        if (r13 == 1) goto L83;
        if (r13 != 3) goto L77;
        this.zzC.zzw = 1;
        return;
    L77:
        if (r13 != 15) goto L163;
        this.zzC.zzw = 3;
        return;
    L163:
        return;
    L83:
        this.zzC.zzw = 2;
        return;
    L85:
        this.zzC.zzw = 0;
        return;
    L87:
        this.zzF = r10 + this.zzy;
        return;
    L116:
        zzs(r9);
        zzaix.zzb(this.zzC, (int) r10);
        return;
    L118:
        this.zzY = true;
        return;
    L124:
        this.zzX = (int) r10;
        return;
    L126:
        this.zzJ = zzq(r10);
        return;
    L128:
        zzs(r9);
        this.zzC.zzc = (int) r10;
        return;
    L130:
        zzs(r9);
        this.zzC.zzm = (int) r10;
        return;
    L132:
        zzr(r9);
        this.zzK.zzc(zzq(r10));
        return;
    L134:
        zzs(r9);
        this.zzC.zzl = (int) r10;
        return;
    L136:
        zzs(r9);
        this.zzC.zzO = (int) r10;
        return;
    L138:
        this.zzQ = zzq(r10);
        return;
    L145:
        zzs(r9);
        this.zzC.zzd = (int) r10;
        return;
    L9:
        switch(r9) {
            case 21945: goto L23;
            case 21946: goto L19;
            case 21947: goto L15;
            case 21948: goto L13;
            case 21949: goto L11;
            default: goto L160;
        };
    L11:
        zzs(r9);
        this.zzC.zzC = (int) r10;
        return;
    L13:
        zzs(r9);
        this.zzC.zzB = (int) r10;
        return;
    L15:
        zzs(r9);
        this.zzC.zzx = true;
        int r14 = zzt.zza((int) r10);
        if (r14 == (-1)) goto L154;
        this.zzC.zzy = r14;
        return;
    L154:
        return;
    L19:
        zzs(r9);
        int r15 = zzt.zzb((int) r10);
        if (r15 == (-1)) goto L157;
        this.zzC.zzz = r15;
        return;
    L157:
        return;
    L23:
        int r16 = (int) r10;
        zzs(r9);
        if (r16 == 1) goto L29;
        if (r16 != 2) goto L161;
        this.zzC.zzA = 1;
        return;
    L161:
        return;
    L29:
        this.zzC.zzA = 2;
        return;
    L160:
        return;
    L62:
        if (r10 != 1) goto L64;
        r0 = true;
    L64:
        zzs(r9);
        this.zzC.zzU = r0;
        return;
    L90:
        if (r10 != 1) goto L93;
        return;
    L93:
        throw zzch.zza("AESSettingsCipherMode " + r10 + " not supported", null);
    L95:
        if (r10 != 5) goto L98;
        return;
    L98:
        throw zzch.zza("ContentEncAlgo " + r10 + " not supported", null);
    L100:
        if (r10 != 1) goto L103;
        return;
    L103:
        throw zzch.zza("EBMLReadVersion " + r10 + " not supported", null);
    L105:
        if (r10 < 1) goto L110;
        if (r10 > 2) goto L110;
        return;
    L110:
        throw zzch.zza("DocTypeReadVersion " + r10 + " not supported", null);
    L112:
        if (r10 != 3) goto L115;
        return;
    L115:
        throw zzch.zza("ContentCompAlgo " + r10 + " not supported", null);
    L121:
        if (this.zzM == true) goto L158;
        zzr(r9);
        this.zzL.zzc(r10);
        this.zzM = true;
        return;
    L158:
        return;
    L141:
        if (r10 != 1) goto L143;
        r0 = true;
    L143:
        zzs(r9);
        this.zzC.zzV = r0;
        return;
    L148:
        if (r10 != 1) goto L151;
        return;
    L151:
        throw zzch.zza("ContentEncodingScope " + r10 + " not supported", null);
    L153:
        if (r10 != 0) goto L156;
        return;
    L156:
        throw zzch.zza("ContentEncodingOrder " + r10 + " not supported", null);
    }

    @CallSuper
    protected final void zzl(int r7, long r8, long r10) throws zzch {
        zzeq.zzb(this.zzaj);
        if (r7 != 160) goto L5;
        this.zzY = false;
        this.zzZ = 0;
        return;
    L5:
        if (r7 != 174) goto L7;
        this.zzC = new zzaix();
        return;
    L7:
        if (r7 != 187) goto L9;
        this.zzM = false;
        return;
    L9:
        if (r7 != 19899) goto L11;
        this.zzE = -1;
        this.zzF = -1;
        return;
    L11:
        if (r7 != 20533) goto L13;
        zzs(r7);
        this.zzC.zzg = true;
        return;
    L13:
        if (r7 != 21968) goto L15;
        zzs(r7);
        this.zzC.zzx = true;
        return;
    L15:
        if (r7 != 408125543) goto L17;
        long r0 = this.zzy;
        if (r0 != (-1)) goto L36;
    L40:
        this.zzy = r8;
        this.zzx = r10;
        return;
    L36:
        if (r0 == r8) goto L40;
        throw zzch.zza("Multiple Segment elements not supported", null);
    L17:
        if (r7 != 475249515) goto L19;
        this.zzK = new zzfl(32);
        this.zzL = new zzfl(32);
        return;
    L19:
        if (r7 == 524531317) goto L22;
        return;
    L22:
        if (this.zzD == false) goto L24;
        return;
    L24:
        if (this.zzk == true) goto L26;
    L29:
        this.zzaj.zzO(new zzaes(this.zzB, 0));
        this.zzD = true;
        return;
    L26:
        if (this.zzH == (-1)) goto L29;
        this.zzG = true;
    }

    @CallSuper
    protected final void zzm(int r2, String r3) throws zzch {
        if (r2 != 134) goto L5;
        zzs(r2);
        this.zzC.zzb = r3;
        return;
    L5:
        if (r2 == 17026) goto L16;
        if (r2 != 21358) goto L9;
        zzs(r2);
        this.zzC.zza = r3;
        return;
    L9:
        if (r2 != 2274716) goto L25;
        zzs(r2);
        zzaix.zzc(this.zzC, r3);
        return;
    L25:
        return;
    L16:
        if ("webm".equals(r3) == false) goto L18;
        return;
    L18:
        if ("matroska".equals(r3) == false) goto L21;
        return;
    L21:
        throw zzch.zza("DocType " + r3 + " not supported", null);
    }
}
