package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.inmobi.commons.core.configs.CrashConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import okio.Segment;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaix {
    public int zzA;
    public int zzB;
    public int zzC;
    public float zzD;
    public float zzE;
    public float zzF;
    public float zzG;
    public float zzH;
    public float zzI;
    public float zzJ;
    public float zzK;
    public float zzL;
    public float zzM;
    public byte[] zzN;
    public int zzO;
    public int zzP;
    public int zzQ;
    public long zzR;
    public long zzS;
    public zzafb zzT;
    public boolean zzU;
    public boolean zzV;
    public zzafa zzW;
    public int zzX;
    private int zzY;
    private String zzZ;
    public String zza;
    public String zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public boolean zzg;
    public byte[] zzh;
    public zzaez zzi;
    public byte[] zzj;
    public zzae zzk;
    public int zzl;
    public int zzm;
    public int zzn;
    public int zzo;
    public int zzp;
    public int zzq;
    public int zzr;
    public float zzs;
    public float zzt;
    public float zzu;
    public byte[] zzv;
    public int zzw;
    public boolean zzx;
    public int zzy;
    public int zzz;

    protected zzaix() {
        this.zzl = -1;
        this.zzm = -1;
        this.zzn = -1;
        this.zzo = -1;
        this.zzp = -1;
        this.zzr = -1;
        this.zzw = -1;
        this.zzy = -1;
        this.zzz = -1;
        this.zzA = -1;
        this.zzB = 1000;
        this.zzC = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        this.zzD = -1.0f;
        this.zzE = -1.0f;
        this.zzF = -1.0f;
        this.zzG = -1.0f;
        this.zzH = -1.0f;
        this.zzI = -1.0f;
        this.zzJ = -1.0f;
        this.zzK = -1.0f;
        this.zzL = -1.0f;
        this.zzM = -1.0f;
        this.zzO = 1;
        this.zzP = -1;
        this.zzQ = JosStatusCodes.RTN_CODE_COMMON_ERROR;
        this.zzV = true;
        this.zzZ = "eng";
    }

    static /* bridge */ /* synthetic */ int zza(zzaix r0) {
        return r0.zzY;
    }

    static /* bridge */ /* synthetic */ void zzb(zzaix r0, int r1) {
        r0.zzY = r1;
    }

    static /* bridge */ /* synthetic */ void zzc(zzaix r0, String r1) {
        r0.zzZ = r1;
    }

    static /* synthetic */ void zzd(zzaix r0) {
        r0.zzW.getClass();
    }

    private static Pair zzf(zzfu r6) throws zzch {
        r6.zzL(16);     // Catch: ArrayIndexOutOfBoundsException -> L31
        long r2 = r6.zzs();     // Catch: ArrayIndexOutOfBoundsException -> L31
        if (r2 != 1482049860) goto L8;
        return new Pair("video/divx", null);
    L8:
        if (r2 != 859189832) goto L12;
        return new Pair("video/3gpp", null);
    L12:
        if (r2 != 826496599) goto L29;
        int r0 = r6.zzd() + 20;     // Catch: ArrayIndexOutOfBoundsException -> L31
        byte[] r7 = r6.zzM();     // Catch: ArrayIndexOutOfBoundsException -> L31
    L14:
        int r3 = r7.length;     // Catch: ArrayIndexOutOfBoundsException -> L31
        if (r0 >= (r3 - 4)) goto L28;
        int r4 = r0 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L31
        if (r7[r0] != 0) goto L26;
        if (r7[r4] != 0) goto L26;
        if (r7[r0 + 2] != 1) goto L26;
        if (r7[r0 + 3] != 15) goto L26;
        return new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(r7, r0, r3)));
    L26:
        r0 = r4;
        goto L14
    L28:
        throw zzch.zza("Failed to find FourCC VC1 initialization data", null);     // Catch: ArrayIndexOutOfBoundsException -> L31
    L29:
        zzfk.zzf("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
        return new Pair("video/x-unknown", null);
    L32:
        throw zzch.zza("Error parsing FourCC private data", null);
    }

    private static List zzg(byte[] r10) throws zzch {
        if (r10[0] != 2) goto L28;
        int r5 = 1;
        int r6 = 0;
    L6:
        int r7 = r10[r5];     // Catch: ArrayIndexOutOfBoundsException -> L29
        r5 = r5 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L29
        int r8 = r7 & 255;     // Catch: ArrayIndexOutOfBoundsException -> L29
        if (r8 != 255) goto L9;
        r6 = r6 + 255;     // Catch: ArrayIndexOutOfBoundsException -> L29
        goto L6
    L9:
        int r9 = r6 + r8;     // Catch: ArrayIndexOutOfBoundsException -> L29
        int r11 = 0;
    L10:
        int r12 = r10[r5];     // Catch: ArrayIndexOutOfBoundsException -> L29
        r5 = r5 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L29
        int r13 = r12 & 255;     // Catch: ArrayIndexOutOfBoundsException -> L29
        if (r13 != 255) goto L13;
        r11 = r11 + 255;     // Catch: ArrayIndexOutOfBoundsException -> L29
        goto L10
    L13:
        int r14 = r11 + r13;     // Catch: ArrayIndexOutOfBoundsException -> L29
        if (r10[r5] != 1) goto L26;
        byte[] r3 = new byte[r9];     // Catch: ArrayIndexOutOfBoundsException -> L29
        System.arraycopy(r10, r5, r3, 0, r9);     // Catch: ArrayIndexOutOfBoundsException -> L29
        int r15 = r5 + r9;     // Catch: ArrayIndexOutOfBoundsException -> L29
        if (r10[r15] != 3) goto L24;
        int r16 = r15 + r14;     // Catch: ArrayIndexOutOfBoundsException -> L29
        if (r10[r16] != 5) goto L22;
        int r17 = r10.length - r16;     // Catch: ArrayIndexOutOfBoundsException -> L29
        byte[] r18 = new byte[r17];     // Catch: ArrayIndexOutOfBoundsException -> L29
        System.arraycopy(r10, r16, r18, 0, r17);     // Catch: ArrayIndexOutOfBoundsException -> L29
        ArrayList r19 = new ArrayList(2);     // Catch: ArrayIndexOutOfBoundsException -> L29
        r19.add(r3);     // Catch: ArrayIndexOutOfBoundsException -> L29
        r19.add(r18);     // Catch: ArrayIndexOutOfBoundsException -> L29
        return r19;
    L22:
        throw zzch.zza("Error parsing vorbis codec private", null);     // Catch: ArrayIndexOutOfBoundsException -> L29
    L24:
        throw zzch.zza("Error parsing vorbis codec private", null);     // Catch: ArrayIndexOutOfBoundsException -> L29
    L26:
        throw zzch.zza("Error parsing vorbis codec private", null);     // Catch: ArrayIndexOutOfBoundsException -> L29
    L28:
        throw zzch.zza("Error parsing vorbis codec private", null);     // Catch: ArrayIndexOutOfBoundsException -> L29
    L30:
        throw zzch.zza("Error parsing vorbis codec private", null);
    }

    private static boolean zzh(zzfu r8) throws zzch {
        int r0 = r8.zzk();     // Catch: ArrayIndexOutOfBoundsException -> L14
        if (r0 != 1) goto L6;
        return true;
    L6:
        if (r0 != 65534) goto L13;
        r8.zzK(24);     // Catch: ArrayIndexOutOfBoundsException -> L14
        if (r8.zzt() != zzaiy.zzg().getMostSignificantBits()) goto L13;
        if (r8.zzt() != zzaiy.zzg().getLeastSignificantBits()) goto L13;
        return true;
    L13:
        return false;
    L15:
        throw zzch.zza("Error parsing MS/ACM codec private", null);
    }

    @EnsuresNonNull
    private final byte[] zzi(String r2) throws zzch {
        byte[] r0 = this.zzj;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw zzch.zza("Missing CodecPrivate for codec ".concat(String.valueOf(r2)), null);
    }

    @EnsuresNonNull
    @RequiresNonNull
    public final void zze(zzadx r21, int r22) throws zzch {
        String r1 = this.zzb;
        int r6 = 1;
        int r10 = 4;
        int r11 = 0;
        switch(r1.hashCode()) {
            case -2095576542: goto L102;
            case -2095575984: goto L99;
            case -1985379776: goto L96;
            case -1784763192: goto L93;
            case -1730367663: goto L90;
            case -1482641358: goto L87;
            case -1482641357: goto L84;
            case -1373388978: goto L81;
            case -933872740: goto L78;
            case -538363189: goto L75;
            case -538363109: goto L72;
            case -425012669: goto L69;
            case -356037306: goto L66;
            case 62923557: goto L63;
            case 62923603: goto L60;
            case 62927045: goto L57;
            case 82318131: goto L54;
            case 82338133: goto L51;
            case 82338134: goto L48;
            case 99146302: goto L45;
            case 444813526: goto L42;
            case 542569478: goto L39;
            case 635596514: goto L36;
            case 725948237: goto L33;
            case 725957860: goto L30;
            case 738597099: goto L27;
            case 855502857: goto L24;
            case 1045209816: goto L21;
            case 1422270023: goto L18;
            case 1809237540: goto L15;
            case 1950749482: goto L12;
            case 1950789798: goto L9;
            case 1951062397: goto L6;
            default: goto L104;
        };
    L104:
        byte r2 = -1;
    L105:
        String r17 = "audio/raw";
        zzt r13 = null;
        byte[] r14 = null;
        r14 = null;
        r14 = null;
        r14 = null;
        r14 = null;
        r14 = null;
        r14 = null;
        r14 = null;
        r14 = null;
        r14 = null;
        switch(r2) {
            case 0: goto L167;
            case 1: goto L166;
            case 2: goto L165;
            case 3: goto L164;
            case 4: goto L159;
            case 5: goto L159;
            case 6: goto L159;
            case 7: goto L157;
            case 8: goto L156;
            case 9: goto L154;
            case 10: goto L153;
            case 11: goto L152;
            case 12: goto L151;
            case 13: goto L150;
            case 14: goto L148;
            case 15: goto L147;
            case 16: goto L146;
            case 17: goto L145;
            case 18: goto L144;
            case 19: goto L143;
            case 20: goto L143;
            case 21: goto L142;
            case 22: goto L141;
            case 23: goto L135;
            case 24: goto L129;
            case 25: goto L119;
            case 26: goto L115;
            case 27: goto L114;
            case 28: goto L113;
            case 29: goto L112;
            case 30: goto L111;
            case 31: goto L110;
            case 32: goto L109;
            default: goto L108;
        };
    L109:
        byte[] r3 = new byte[4];
        System.arraycopy(zzi(r1), 0, r3, 0, 4);
        List r4 = zzgbc.zzn(r3);
        r17 = "application/dvbsubs";
    L155:
        String r5 = null;
    L169:
        int r7 = -1;
    L170:
        r10 = -1;
    L172:
        if (this.zzN == null) goto L176;
        zzado r8 = zzado.zza(new zzfu(this.zzN));
        if (r8 == null) goto L176;
        r5 = r8.zza;
        r17 = "video/dolby-vision";
    L176:
        String r9 = r17;
        boolean r12 = this.zzV;
        if (true == this.zzU) goto L179;
        int r15 = 0;
    L180:
        int r16 = (r12 ? 1 : 0) | r15;
        zzal r18 = new zzal();
        if (zzcg.zzg(r9) == false) goto L184;
        r18.zzy(this.zzO);
        r18.zzY(this.zzQ);
        r18.zzR(r10);
    L271:
        if (this.zza != null) goto L273;
    L275:
        r18.zzJ(r22);
        r18.zzX(r9);
        r18.zzP(r7);
        r18.zzO(this.zzZ);
        r18.zzZ(r16);
        r18.zzL(r4);
        r18.zzz(r5);
        r18.zzE(this.zzk);
        zzan r19 = r18.zzad();
        zzafa r20 = r21.zzw(this.zzc, r6);
        this.zzW = r20;
        r20.zzl(r19);
        return;
    L273:
        if (zzaiy.zza().containsKey(this.zza) == true) goto L275;
        r18.zzM(this.zza);
        goto L275
    L184:
        if (zzcg.zzh(r9) == false) goto L255;
        if (this.zzq != 0) goto L194;
        int r23 = this.zzo;
        int r24 = -1;
        if (r23 != (-1)) goto L190;
        r23 = this.zzl;
    L190:
        this.zzo = r23;
        int r25 = this.zzp;
        if (r25 != (-1)) goto L193;
        r25 = this.zzm;
    L193:
        this.zzp = r25;
    L195:
        int r26 = this.zzo;
        if (r26 == r24) goto L200;
        int r110 = this.zzp;
        if (r110 == r24) goto L200;
        float r111 = (this.zzm * r26) / (this.zzl * r110);
    L202:
        if (this.zzx == false) goto L227;
        if (this.zzD != (-1.0f)) goto L206;
    L225:
        zzr r27 = new zzr();
        r27.zzc(this.zzy);
        r27.zzb(this.zzA);
        r27.zzd(this.zzz);
        r27.zze(r14);
        r27.zzf(this.zzn);
        r27.zza(this.zzn);
        r13 = r27.zzg();
        goto L227
    L206:
        if (this.zzE == (-1.0f)) goto L225;
        if (this.zzF == (-1.0f)) goto L225;
        if (this.zzG == (-1.0f)) goto L225;
        if (this.zzH == (-1.0f)) goto L225;
        if (this.zzI == (-1.0f)) goto L225;
        if (this.zzJ == (-1.0f)) goto L225;
        if (this.zzK == (-1.0f)) goto L225;
        if (this.zzL == (-1.0f)) goto L225;
        if (this.zzM == (-1.0f)) goto L225;
        r14 = new byte[25];
        ByteBuffer r28 = ByteBuffer.wrap(r14).order(ByteOrder.LITTLE_ENDIAN);
        r28.put((byte) 0);
        r28.putShort((short) ((this.zzD * 50000.0f) + 0.5f));
        r28.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
        r28.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
        r28.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
        r28.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
        r28.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
        r28.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
        r28.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
        r28.putShort((short) (this.zzL + 0.5f));
        r28.putShort((short) (this.zzM + 0.5f));
        r28.putShort((short) this.zzB);
        r28.putShort((short) this.zzC);
    L227:
        if (this.zza == null) goto L232;
        if (zzaiy.zza().containsKey(this.zza) == false) goto L232;
        r24 = ((Integer) zzaiy.zza().get(this.zza)).intValue();
    L232:
        if (this.zzr == 0) goto L234;
    L252:
        r11 = r24;
    L253:
        r18.zzac(this.zzl);
        r18.zzI(this.zzm);
        r18.zzT(r111);
        r18.zzW(r11);
        r18.zzU(this.zzv);
        r18.zzaa(this.zzw);
        r18.zzA(r13);
        r6 = 2;
        goto L271
    L234:
        if (Float.compare(this.zzs, 0.0f) != 0) goto L252;
        if (Float.compare(this.zzt, 0.0f) != 0) goto L252;
        if (Float.compare(this.zzu, 0.0f) == 0) goto L253;
        if (Float.compare(this.zzu, 90.0f) != 0) goto L244;
        r11 = 90;
        goto L253
    L244:
        if (Float.compare(this.zzu, -180.0f) != 0) goto L246;
    L251:
        r11 = 180;
        goto L253
    L246:
        if (Float.compare(this.zzu, 180.0f) == 0) goto L251;
        if (Float.compare(this.zzu, -90.0f) != 0) goto L252;
        r11 = 270;
    L200:
        r111 = -1.0f;
        goto L202
    L194:
        r24 = -1;
        goto L195
    L255:
        if ("application/x-subrip".equals(r9) == false) goto L257;
    L269:
        r6 = 3;
        goto L271
    L257:
        if ("text/x-ssa".equals(r9) == true) goto L269;
        if ("text/vtt".equals(r9) == true) goto L269;
        if ("application/vobsub".equals(r9) == true) goto L269;
        if ("application/pgs".equals(r9) == true) goto L269;
        if ("application/dvbsubs".equals(r9) == true) goto L269;
        throw zzch.zza("Unexpected MIME type.", null);
    L179:
        r15 = 2;
        goto L180
    L110:
        r17 = "application/pgs";
    L168:
        r4 = null;
        r5 = null;
        goto L169
    L111:
        r4 = zzgbc.zzn(zzi(r1));
        r17 = "application/vobsub";
        goto L155
    L112:
        r17 = "text/vtt";
        goto L168
    L113:
        r4 = zzgbc.zzo(zzaiy.zzn(), zzi(this.zzb));
        r5 = null;
        r17 = "text/x-ssa";
        goto L169
    L114:
        r17 = "application/x-subrip";
        goto L168
    L115:
        int r29 = this.zzP;
        if (r29 == 32) goto L133;
        StringBuilder r30 = new StringBuilder();
        String r31 = "Unsupported floating point PCM bit depth: ";
    L132:
        r30.append(r31);
        r30.append(r29);
        r30.append(". Setting mimeType to audio/x-unknown");
        String r32 = r30.toString();
    L140:
        zzfk.zzf("MatroskaExtractor", r32);
        r4 = null;
        r5 = null;
        r17 = "audio/x-unknown";
    L133:
        r4 = null;
        r5 = null;
        r7 = -1;
        goto L172
    L119:
        r29 = this.zzP;
        if (r29 != 8) goto L122;
        r4 = null;
        r5 = null;
        r7 = -1;
        r10 = 3;
        goto L172
    L122:
        if (r29 != 16) goto L124;
        r10 = 268435456;
        goto L133
    L124:
        if (r29 != 24) goto L126;
        r10 = 1342177280;
        goto L133
    L126:
        if (r29 != 32) goto L128;
        r10 = 1610612736;
        goto L133
    L128:
        r30 = new StringBuilder();
        r31 = "Unsupported big endian PCM bit depth: ";
        goto L132
    L129:
        r10 = zzgd.zzl(this.zzP);
        if (r10 != 0) goto L133;
        r29 = this.zzP;
        r30 = new StringBuilder();
        r31 = "Unsupported little endian PCM bit depth: ";
        goto L132
    L141:
        r4 = Collections.singletonList(zzi(r1));
        r17 = "audio/flac";
        goto L155
    L142:
        r17 = "audio/vnd.dts.hd";
        goto L168
    L143:
        r17 = "audio/vnd.dts";
        goto L168
    L144:
        this.zzT = new zzafb();
        r17 = "audio/true-hd";
        goto L168
    L145:
        r17 = "audio/eac3";
        goto L168
    L146:
        r17 = "audio/ac3";
        goto L168
    L147:
        r17 = "audio/mpeg";
    L149:
        r4 = null;
        r5 = null;
        r7 = 4096;
        goto L170
    L148:
        r17 = "audio/mpeg-L2";
        goto L149
    L150:
        r4 = Collections.singletonList(zzi(r1));
        zzacp r33 = zzacq.zza(this.zzj);
        this.zzQ = r33.zza;
        this.zzO = r33.zzb;
        r5 = r33.zzc;
        r17 = "audio/mp4a-latm";
        goto L169
    L151:
        r4 = new ArrayList(3);
        r4.add(zzi(this.zzb));
        ByteBuffer r34 = ByteBuffer.allocate(8);
        ByteOrder r35 = ByteOrder.LITTLE_ENDIAN;
        r4.add(r34.order(r35).putLong(this.zzR).array());
        r4.add(ByteBuffer.allocate(8).order(r35).putLong(this.zzS).array());
        r17 = "audio/opus";
        r5 = null;
        r7 = 5760;
        goto L170
    L152:
        r4 = zzg(zzi(r1));
        r17 = "audio/vorbis";
        r5 = null;
        r7 = Segment.SIZE;
        goto L170
    L153:
        r17 = "video/x-unknown";
        goto L168
    L154:
        Pair r36 = zzf(new zzfu(zzi(this.zzb)));
        r17 = (String) r36.first;
        r4 = (List) r36.second;
        goto L155
    L156:
        zzaek r37 = zzaek.zza(new zzfu(zzi(this.zzb)));
        List r38 = r37.zza;
        this.zzX = r37.zzb;
        String r39 = r37.zzi;
        r17 = "video/hevc";
    L158:
        r7 = -1;
        r10 = -1;
        List r112 = r38;
        r5 = r39;
        r4 = r112;
        goto L172
    L157:
        zzacx r40 = zzacx.zza(new zzfu(zzi(this.zzb)));
        r38 = r40.zza;
        this.zzX = r40.zzb;
        r39 = r40.zzk;
        r17 = "video/avc";
        goto L158
    L159:
        byte[] r41 = this.zzj;
        if (r41 != null) goto L162;
        r4 = null;
    L163:
        r17 = "video/mp4v-es";
        goto L155
    L162:
        r4 = Collections.singletonList(r41);
        goto L163
    L164:
        r17 = "video/mpeg2";
        goto L168
    L165:
        r17 = "video/av01";
        goto L168
    L166:
        r17 = "video/x-vnd.on2.vp9";
        goto L168
    L167:
        r17 = "video/x-vnd.on2.vp8";
        goto L168
    L108:
        throw zzch.zza("Unrecognized codec identifier.", null);
    L135:
        if (zzh(new zzfu(zzi(this.zzb))) == false) goto L139;
        r10 = zzgd.zzl(this.zzP);
        if (r10 != 0) goto L133;
        r29 = this.zzP;
        r30 = new StringBuilder();
        r31 = "Unsupported PCM bit depth: ";
        goto L132
    L139:
        r32 = "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown";
        goto L140
    L6:
        if (r1.equals("A_OPUS") == false) goto L104;
        r2 = 12;
        goto L105
    L9:
        if (r1.equals("A_FLAC") == false) goto L104;
        r2 = 22;
        goto L105
    L12:
        if (r1.equals("A_EAC3") == false) goto L104;
        r2 = 17;
        goto L105
    L15:
        if (r1.equals("V_MPEG2") == false) goto L104;
        r2 = 3;
        goto L105
    L18:
        if (r1.equals("S_TEXT/UTF8") == false) goto L104;
        r2 = 27;
        goto L105
    L21:
        if (r1.equals("S_TEXT/WEBVTT") == false) goto L104;
        r2 = 29;
        goto L105
    L24:
        if (r1.equals("V_MPEGH/ISO/HEVC") == false) goto L104;
        r2 = 8;
        goto L105
    L27:
        if (r1.equals("S_TEXT/ASS") == false) goto L104;
        r2 = 28;
        goto L105
    L30:
        if (r1.equals("A_PCM/INT/LIT") == false) goto L104;
        r2 = 24;
        goto L105
    L33:
        if (r1.equals("A_PCM/INT/BIG") == false) goto L104;
        r2 = 25;
        goto L105
    L36:
        if (r1.equals("A_PCM/FLOAT/IEEE") == false) goto L104;
        r2 = 26;
        goto L105
    L39:
        if (r1.equals("A_DTS/EXPRESS") == false) goto L104;
        r2 = 20;
        goto L105
    L42:
        if (r1.equals("V_THEORA") == false) goto L104;
        r2 = 10;
        goto L105
    L45:
        if (r1.equals("S_HDMV/PGS") == false) goto L104;
        r2 = 31;
        goto L105
    L48:
        if (r1.equals("V_VP9") == false) goto L104;
        r2 = 1;
        goto L105
    L51:
        if (r1.equals("V_VP8") == false) goto L104;
        r2 = 0;
        goto L105
    L54:
        if (r1.equals("V_AV1") == false) goto L104;
        r2 = 2;
        goto L105
    L57:
        if (r1.equals("A_DTS") == false) goto L104;
        r2 = 19;
        goto L105
    L60:
        if (r1.equals("A_AC3") == false) goto L104;
        r2 = 16;
        goto L105
    L63:
        if (r1.equals("A_AAC") == false) goto L104;
        r2 = 13;
        goto L105
    L66:
        if (r1.equals("A_DTS/LOSSLESS") == false) goto L104;
        r2 = 21;
        goto L105
    L69:
        if (r1.equals("S_VOBSUB") == false) goto L104;
        r2 = 30;
        goto L105
    L72:
        if (r1.equals("V_MPEG4/ISO/AVC") == false) goto L104;
        r2 = 7;
        goto L105
    L75:
        if (r1.equals("V_MPEG4/ISO/ASP") == false) goto L104;
        r2 = 5;
        goto L105
    L78:
        if (r1.equals("S_DVBSUB") == false) goto L104;
        r2 = 32;
        goto L105
    L81:
        if (r1.equals("V_MS/VFW/FOURCC") == false) goto L104;
        r2 = 9;
        goto L105
    L84:
        if (r1.equals("A_MPEG/L3") == false) goto L104;
        r2 = 15;
        goto L105
    L87:
        if (r1.equals("A_MPEG/L2") == false) goto L104;
        r2 = 14;
        goto L105
    L90:
        if (r1.equals("A_VORBIS") == false) goto L104;
        r2 = 11;
        goto L105
    L93:
        if (r1.equals("A_TRUEHD") == false) goto L104;
        r2 = 18;
        goto L105
    L96:
        if (r1.equals("A_MS/ACM") == false) goto L104;
        r2 = 23;
        goto L105
    L99:
        if (r1.equals("V_MPEG4/ISO/SP") == false) goto L104;
        r2 = 4;
        goto L105
    L102:
        if (r1.equals("V_MPEG4/ISO/AP") == false) goto L104;
        r2 = 6;
        goto L105
    }
}
