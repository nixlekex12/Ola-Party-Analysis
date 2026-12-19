package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
final class zzajw {
    private static final byte[] zza = null;

    static {
        int r0 = zzgd.zza;
        zza = "OpusHead".getBytes(zzfxs.zzc);
    }

    @Nullable
    public static zzcd zza(zzajm r12) {
        zzajn r0 = r12.zzb(1751411826);
        zzajn r1 = r12.zzb(1801812339);
        zzajn r13 = r12.zzb(1768715124);
        if (r0 == null) goto L34;
        if (r1 == null) goto L34;
        if (r13 == null) goto L34;
        if (zzg(r0.zza) != 1835299937) goto L34;
        zzfu r2 = r1.zza;
        r2.zzK(12);
        int r3 = r2.zzg();
        String[] r4 = new String[r3];
        int r5 = 0;
    L10:
        if (r5 >= r3) goto L12;
        int r6 = r2.zzg();
        r2.zzL(4);
        r4[r5] = r2.zzA(r6 - 8, zzfxs.zzc);
        r5 = r5 + 1;
        goto L10
    L12:
        zzfu r14 = r13.zza;
        r14.zzK(8);
        ArrayList r7 = new ArrayList();
    L14:
        if (r14.zzb() <= 8) goto L31;
        int r8 = r14.zzd() + r14.zzg();
        int r9 = r14.zzg() - 1;
        if (r9 < 0) goto L28;
        if (r9 >= r3) goto L28;
        String r10 = r4[r9];
        int r11 = zzakf.zzb;
    L19:
        int r15 = r14.zzd();
        if (r15 >= r8) goto L25;
        int r16 = r14.zzg();
        if (r14.zzg() == 1684108385) goto L23;
        r14.zzK(r15 + r16);
        goto L19
    L23:
        int r17 = r14.zzg();
        int r18 = r14.zzg();
        int r19 = r16 - 16;
        byte[] r110 = new byte[r19];
        r14.zzG(r110, 0, r19);
        zzgh r20 = new zzgh(r10, r110, r18, r17);
    L26:
        if (r20 == null) goto L29;
        r7.add(r20);
    L29:
        r14.zzK(r8);
        goto L14
    L25:
        r20 = null;
    L28:
        zzfk.zzf("AtomParsers", "Skipped metadata with unknown key index: " + r9);
        goto L29
    L31:
        if (r7.isEmpty() == true) goto L34;
        return new zzcd(r7);
    L34:
        return null;
    }

    public static zzcd zzb(zzajn r14) {
        zzfu r15 = r14.zza;
        r15.zzK(8);
        zzcd r1 = new zzcd(-9223372036854775807L, new zzcc[0]);
    L4:
        if (r15.zzb() < 8) goto L71;
        int r3 = r15.zzd();
        int r6 = r15.zzg() + r3;
        int r7 = r15.zzg();
        zzcd r9 = null;
        if (r7 != 1835365473) goto L25;
        r15.zzK(r3);
        r15.zzL(8);
        zze(r15);
    L9:
        if (r15.zzd() >= r6) goto L23;
        int r4 = r15.zzd();
        int r8 = r15.zzg() + r4;
        if (r15.zzg() == 1768715124) goto L12;
        r15.zzK(r8);
        goto L9
    L12:
        r15.zzK(r4);
        r15.zzL(8);
        ArrayList r5 = new ArrayList();
    L14:
        if (r15.zzd() >= r8) goto L19;
        zzcc r10 = zzakf.zza(r15);
        if (r10 == null) goto L14;
        r5.add(r10);
        goto L14
    L19:
        if (r5.isEmpty() == true) goto L23;
        r9 = new zzcd(r5);
    L23:
        r1 = r1.zzd(r9);
    L70:
        r15.zzK(r6);
        goto L4
    L25:
        if (r7 != 1936553057) goto L68;
        r15.zzK(r3);
        r15.zzL(12);
    L28:
        if (r15.zzd() >= r6) goto L23;
        int r11 = r15.zzd();
        int r12 = r15.zzg();
        if (r15.zzg() == 1935766900) goto L32;
        r15.zzK(r11 + r12);
        goto L28
    L32:
        if (r12 < 16) goto L23;
        r15.zzL(4);
        int r13 = -1;
        int r16 = 0;
        int r17 = 0;
    L36:
        if (r16 >= 2) goto L44;
        int r18 = r15.zzm();
        int r19 = r15.zzm();
        if (r18 != 0) goto L40;
        r13 = r19;
    L42:
        r16 = r16 + 1;
        goto L36
    L40:
        if (r18 != 1) goto L42;
        r17 = r19;
        goto L42
    L44:
        if (r13 != 12) goto L47;
        int r20 = 240;
    L63:
        if (r20 == (-2147483647)) goto L23;
        r9 = new zzcd(-9223372036854775807L, new zzcc[]{new zzaim(r20, r17)});
        goto L23
    L47:
        if (r13 != 13) goto L50;
        r20 = 120;
        goto L63
    L50:
        if (r13 == 21) goto L53;
    L51:
        r20 = -2147483647;
        goto L63
    L53:
        if (r15.zzb() < 8) goto L51;
        if ((r15.zzd() + 8) > r6) goto L51;
        int r21 = r15.zzg();
        int r110 = r15.zzg();
        if (r21 < 12) goto L51;
        if (r110 != 1936877170) goto L51;
        r20 = r15.zzn();
        goto L63
    L68:
        if (r7 != (-1451722374)) goto L70;
        r1 = r1.zzd(zzi(r15));
        goto L70
    L71:
        return r1;
    }

    public static zzgn zzc(zzfu r11) {
        r11.zzK(8);
        if (zzajo.zze(r11.zzg()) != 0) goto L5;
        long r0 = r11.zzu();
        long r2 = r11.zzu();
    L7:
        return new zzgn(r0, r2, r11.zzu());
    L5:
        r0 = r11.zzt();
        r2 = r11.zzt();
        goto L7
    }

    public static List zzd(zzajm r56, zzaej r57, long r58, @Nullable zzae r60, boolean r61, boolean r62, zzfxu r63) throws zzch {
        ArrayList r12 = new ArrayList();
        int r14 = 0;
    L4:
        if (r14 >= r56.zzc.size()) goto L529;
        zzajm r15 = (zzajm) r56.zzc.get(r14);
        if (r15.zzd == 1953653099) goto L8;
        ArrayList r2 = r12;
        int r32 = r14;
    L525:
        r14 = r32 + 1;
        r12 = r2;
        goto L4
    L8:
        zzajn r1 = r56.zzb(1836476516);
        r1.getClass();
        zzajm r3 = r15.zza(1835297121);
        r3.getClass();
        zzajn r4 = r3.zzb(1751411826);
        r4.getClass();
        int r5 = zzg(r4.zza);
        if (r5 != 1936684398) goto L12;
        int r6 = 1;
    L28:
        if (r6 != (-1)) goto L30;
        ArrayList r33 = r12;
        r32 = r14;
        zzajm r7 = r15;
        zzakp r8 = null;
    L521:
        zzakp r9 = (zzakp) r63.apply(r8);
        if (r9 == null) goto L524;
        zzajm r10 = r7.zza(1835297121);
        r10.getClass();
        zzajm r11 = r10.zza(1835626086);
        r11.getClass();
        zzajm r13 = r11.zza(1937007212);
        r13.getClass();
        zzaks r16 = zzk(r9, r13, r57);
        r2 = r33;
        r2.add(r16);
        goto L525
    L524:
        r2 = r33;
        goto L525
    L30:
        zzajn r17 = r15.zzb(1953196132);
        r17.getClass();
        zzfu r18 = r17.zza;
        r18.zzK(8);
        int r19 = zzajo.zze(r18.zzg());
        if (r19 != 0) goto L33;
        int r20 = 8;
    L34:
        r18.zzL(r20);
        int r21 = r18.zzg();
        r18.zzL(4);
        int r22 = r18.zzd();
        int r23 = 0;
    L35:
        if (r19 != 0) goto L37;
        int r24 = 4;
    L38:
        long r25 = -9223372036854775807L;
        if (r23 >= r24) goto L50;
        if (r18.zzM()[r22 + r23] != (-1)) goto L42;
        r23 = r23 + 1;
        goto L35
    L42:
        if (r19 != 0) goto L44;
        long r26 = r18.zzu();
    L46:
        if (r26 == 0) goto L51;
        long r27 = r26;
    L52:
        r18.zzL(16);
        int r28 = r18.zzg();
        int r110 = r18.zzg();
        r18.zzL(4);
        int r29 = r18.zzg();
        int r30 = r18.zzg();
        int r111 = 65536;
        if (r28 != 0) goto L61;
        if (r110 != 65536) goto L60;
        if (r29 != (-65536)) goto L59;
        if (r30 != 0) goto L58;
        int r0 = 90;
    L76:
        zzajv r112 = new zzajv(r21, r27, r0);
        if (r58 != (-9223372036854775807L)) goto L79;
        long r34 = zzajv.zzc(r112);
    L80:
        long r31 = zzc(r1.zza).zzc;
        if (r34 == (-9223372036854775807L)) goto L84;
        r25 = zzgd.zzt(r34, 1000000, r31, RoundingMode.FLOOR);
    L84:
        zzajm r35 = r3.zza(1835626086);
        r35.getClass();
        zzajm r36 = r35.zza(1937007212);
        r36.getClass();
        zzajn r37 = r3.zzb(1835296868);
        r37.getClass();
        zzfu r38 = r37.zza;
        r38.zzK(8);
        int r39 = zzajo.zze(r38.zzg());
        if (r39 != 0) goto L87;
        int r40 = 8;
    L88:
        r38.zzL(r40);
        if (r39 != 0) goto L91;
        int r41 = 4;
    L92:
        long r42 = r38.zzu();
        r38.zzL(r41);
        int r43 = r38.zzq();
        StringBuilder r44 = new StringBuilder();
        r44.append((char) (((r43 >> 10) & 31) + 96));
        r44.append((char) (((r43 >> 5) & 31) + 96));
        r44.append((char) ((r43 & 31) + 96));
        Pair r45 = Pair.create(Long.valueOf(r42), r44.toString());
        zzajn r46 = r36.zzb(1937011556);
        if (r46 == null) goto L527;
        int r47 = zzajv.zza(r112);
        int r48 = zzajv.zzb(r112);
        String r49 = (String) r45.second;
        zzfu r50 = r46.zza;
        r50.zzK(12);
        int r51 = r50.zzg();
        r32 = r14;
        zzajs r113 = new zzajs(r51);
        r33 = r12;
        int r114 = 0;
    L95:
        if (r114 >= r51) goto L490;
        zzajv r115 = r112;
        int r116 = r50.zzd();
        zzajm r310 = r15;
        int r117 = r50.zzg();
        if (r117 <= 0) goto L99;
        boolean r52 = true;
    L100:
        zzady.zzb(r52, "childAtomSize must be positive");
        int r53 = r50.zzg();
        int r210 = r51;
        if (r53 != 1635148593) goto L103;
    L223:
        String r211 = r49;
        int r410 = r48;
        r6 = r6;
        int r411 = r47;
        r45 = r45;
        r31 = r31;
        r210 = r210;
        r50.zzK(r116 + 16);
        r50.zzL(16);
        int r54 = r50.zzq();
        int r55 = r50.zzq();
        r50.zzL(50);
        int r59 = r50.zzd();
        if (r53 != 1701733238) goto L234;
        Pair r64 = zzh(r50, r116, r117);
        if (r64 == null) goto L232;
        int r65 = ((Integer) r64.first).intValue();
        if (r60 != null) goto L230;
        zzae r66 = null;
    L231:
        r113.zza[r114] = (zzakq) r64.second;
        r53 = r65;
    L233:
        r50.zzK(r59);
    L236:
        if (r53 != 1831958048) goto L238;
        int r510 = r53;
        String r67 = "video/mpeg";
        int r68 = r510;
    L242:
        int r69 = r59;
        zzae r311 = r66;
        r114 = r114;
        ByteBuffer r70 = null;
        float r71 = 1.0f;
        String r72 = null;
        byte[] r118 = null;
        int r119 = -1;
        int r120 = -1;
        zzajq r121 = null;
        boolean r212 = false;
        int r213 = 8;
        int r214 = 8;
        int r312 = -1;
        List r313 = null;
        int r314 = -1;
    L244:
        if ((r69 - r116) >= r117) goto L477;
        r50.zzK(r69);
        int r73 = r50.zzd();
        int r315 = r50.zzg();
        if (r315 != 0) goto L251;
        byte[] r316 = r118;
        if ((r50.zzd() - r116) == r117) goto L478;
        int r122 = 0;
    L252:
        int r317 = r116;
        int r412 = r117;
        if (r122 <= 0) goto L255;
        boolean r123 = true;
    L256:
        zzady.zzb(r123, "childAtomSize must be positive");
        int r124 = r50.zzg();
        if (r124 != 1635148611) goto L269;
        int r74 = r73 + 8;
        if (r67 != null) goto L261;
        boolean r75 = true;
    L262:
        zzady.zzb(r75, null);
        r50.zzK(r74);
        zzacx r76 = zzacx.zza(r50);
        List r77 = r76.zza;
        r113.zzc = r76.zzb;
        if (r212 == true) goto L265;
        float r78 = r76.zzj;
        boolean r79 = false;
    L266:
        String r125 = r76.zzk;
        r120 = r76.zzg;
        int r126 = r76.zzh;
        int r127 = r76.zzi;
        r212 = r79;
        int r80 = r76.zze;
        int r81 = r76.zzf;
        String r215 = "video/avc";
    L267:
        int r413 = r68;
        r54 = r54;
        r55 = r55;
        r214 = r80;
        r313 = r77;
        r71 = r78;
        r72 = r125;
        r312 = r126;
        r113 = r113;
        r119 = r127;
        String r511 = r215;
        r213 = r81;
        r67 = r511;
    L476:
        r69 = r69 + r122;
        r116 = r317;
        r118 = r316;
        r117 = r412;
        r68 = r413;
        r113 = r113;
        r55 = r55;
        r54 = r54;
        goto L244
    L265:
        r78 = r71;
        r79 = true;
        goto L266
    L261:
        r75 = false;
        goto L262
    L269:
        if (r124 != 1752589123) goto L280;
        int r82 = r73 + 8;
        if (r67 != null) goto L273;
        boolean r83 = true;
    L274:
        zzady.zzb(r83, null);
        r50.zzK(r82);
        zzaek r84 = zzaek.zza(r50);
        r77 = r84.zza;
        r113.zzc = r84.zzb;
        if (r212 == true) goto L277;
        r78 = r84.zzh;
        boolean r85 = false;
    L278:
        r125 = r84.zzi;
        r120 = r84.zze;
        r126 = r84.zzf;
        r127 = r84.zzg;
        r212 = r85;
        r80 = r84.zzc;
        r81 = r84.zzd;
        r215 = "video/hevc";
        goto L267
    L277:
        r78 = r71;
        r85 = true;
        goto L278
    L273:
        r83 = false;
        goto L274
    L280:
        if (r124 != 1685480259) goto L282;
    L472:
        r413 = r68;
        r54 = r54;
        r55 = r55;
        r71 = r71;
        r72 = r72;
        r113 = r113;
        zzado r86 = zzado.zza(r50);
        if (r86 == null) goto L475;
        r67 = "video/dolby-vision";
        r72 = r86.zza;
        r71 = r71;
    L475:
        r71 = r71;
        r72 = r72;
        goto L476
    L282:
        if (r124 == 1685485123) goto L472;
        if (r124 != 1987076931) goto L298;
        if (r67 != null) goto L288;
        boolean r87 = true;
    L289:
        zzady.zzb(r87, null);
        r50.zzK(r73 + 12);
        r50.zzL(2);
        int r88 = r50.zzm();
        int r89 = r88 >> 4;
        int r90 = r88 & 1;
        int r128 = r50.zzm();
        int r129 = r50.zzm();
        r120 = zzt.zza(r128);
        if (1 == r90) goto L292;
        int r91 = 2;
    L293:
        int r130 = zzt.zzb(r129);
        if (r68 != 1987063864) goto L296;
        String r131 = "video/x-vnd.on2.vp8";
    L297:
        r413 = r68;
        r312 = r91;
        r213 = r89;
        r214 = r213;
        r67 = r131;
        r119 = r130;
        goto L476
    L296:
        r131 = "video/x-vnd.on2.vp9";
        goto L297
    L292:
        r91 = 1;
        goto L293
    L288:
        r87 = false;
        goto L289
    L298:
        r413 = r68;
        if (r124 != 1635135811) goto L392;
        r50.zzK(r73 + 8);
        zzr r92 = new zzr();
        byte[] r132 = r50.zzM();
        zzft r93 = new zzft(r132, r132.length);
        r93.zzk(r50.zzd() * 8);
        r93.zzn(1);
        int r133 = r93.zzd(3);
        r93.zzm(6);
        boolean r134 = r93.zzo();
        boolean r135 = r93.zzo();
        if (r133 != 2) goto L309;
        if (r134 == true) goto L304;
        r134 = false;
        r133 = 2;
        goto L309
    L304:
        if (true == r135) goto L306;
        int r136 = 10;
    L307:
        r92.zzf(r136);
        r92.zza(r136);
        int r137 = 1;
    L315:
        r93.zzm(13);
        r93.zzl();
        int r138 = r93.zzd(4);
        if (r138 == r137) goto L320;
        String r94 = "Unsupported obu_type: " + r138;
    L318:
        zzfk.zze("AtomParsers", r94);
        zzt r95 = r92.zzg();
    L389:
        int r96 = r95.zzf;
        int r97 = r95.zze;
        r120 = r95.zzd;
        int r139 = r95.zzi;
        r214 = r95.zzh;
        r119 = r96;
        r312 = r97;
        r213 = r139;
        r67 = "video/av01";
        goto L476
    L320:
        if (r93.zzo() == false) goto L322;
        r94 = "Unsupported obu_extension_flag";
        goto L318
    L322:
        boolean r140 = r93.zzo();
        r93.zzl();
        if (r140 == true) goto L325;
    L327:
        int r141 = r93.zzd(3);
        r93.zzl();
        if (r93.zzo() == false) goto L331;
        r94 = "Unsupported reduced_still_picture_header";
        goto L318
    L331:
        if (r93.zzo() == false) goto L334;
        r94 = "Unsupported timing_info_present_flag";
        goto L318
    L334:
        if (r93.zzo() == false) goto L336;
        r94 = "Unsupported initial_display_delay_present_flag";
        goto L318
    L336:
        int r98 = 5;
        int r142 = r93.zzd(5);
        int r143 = 0;
    L337:
        if (r143 > r142) goto L342;
        r93.zzm(12);
        if (r93.zzd(r98) <= 7) goto L341;
        r93.zzl();
    L341:
        r143 = r143 + 1;
        r98 = 5;
        goto L337
    L342:
        int r144 = r93.zzd(4);
        int r145 = r93.zzd(4);
        r93.zzm(r144 + 1);
        r93.zzm(r145 + 1);
        if (r93.zzo() == false) goto L345;
        r93.zzm(7);
    L345:
        r93.zzm(7);
        boolean r146 = r93.zzo();
        if (r146 == false) goto L349;
        r93.zzm(2);
    L349:
        if (r93.zzo() == false) goto L351;
        int r147 = 1;
    L354:
        if (r93.zzo() == true) goto L356;
        r93.zzm(r147);
    L356:
        if (r146 == false) goto L358;
        int r148 = 3;
        r93.zzm(3);
    L359:
        r93.zzm(r148);
        boolean r149 = r93.zzo();
        if (r141 != 2) goto L364;
        if (r149 == false) goto L367;
        r93.zzl();
    L367:
        if (r93.zzo() == true) goto L368;
    L365:
        boolean r150 = false;
    L370:
        if (r93.zzo() == false) goto L388;
        int r151 = r93.zzd(8);
        int r99 = r93.zzd(8);
        int r216 = r93.zzd(8);
        if (r150 == true) goto L381;
        int r152 = 1;
        if (r151 != 1) goto L382;
        int r153 = 13;
        if (r99 != 13) goto L380;
        if (r216 != 0) goto L379;
        int r100 = 1;
        r151 = 1;
    L383:
        r92.zzc(zzt.zza(r151));
        if (r100 != r152) goto L386;
        int r101 = 1;
    L387:
        r92.zzb(r101);
        r92.zzd(zzt.zzb(r153));
        goto L388
    L386:
        r101 = 2;
        goto L387
    L379:
        r99 = 13;
    L380:
        r151 = 1;
    L382:
        r100 = r93.zzd(r152);
        r153 = r99;
        goto L383
    L381:
        r152 = 1;
    L388:
        r95 = r92.zzg();
        goto L389
    L368:
        r150 = true;
        goto L370
    L364:
        if (r141 != 1) goto L367;
    L358:
        r148 = 3;
        goto L359
    L351:
        r147 = 1;
        if (r93.zzd(1) <= 0) goto L356;
    L325:
        if (r93.zzd(8) <= 127) goto L327;
        r94 = "Excessive obu_size";
        goto L318
    L306:
        r136 = 12;
    L309:
        r137 = 1;
        if (r133 > 2) goto L315;
        if (true == r134) goto L313;
        int r154 = 8;
    L314:
        r92.zzf(r154);
        r92.zza(r154);
        goto L315
    L313:
        r154 = 10;
        goto L314
    L392:
        if (r124 != 1668050025) goto L398;
        if (r70 != null) goto L395;
        r70 = zzl();
    L395:
        r70.position(21);
        r70.putShort(r50.zzD());
        r70.putShort(r50.zzD());
        r54 = r54;
        r55 = r55;
        r113 = r113;
        goto L476
    L398:
        if (r124 != 1835295606) goto L403;
        if (r70 != null) goto L401;
        r70 = zzl();
    L401:
        short r102 = r50.zzD();
        short r103 = r50.zzD();
        short r155 = r50.zzD();
        short r156 = r50.zzD();
        r113 = r113;
        short r157 = r50.zzD();
        r71 = r71;
        short r104 = r50.zzD();
        r55 = r55;
        short r105 = r50.zzD();
        r54 = r54;
        short r106 = r50.zzD();
        long r512 = r50.zzu();
        long r513 = r50.zzu();
        r72 = r72;
        r70.position(1);
        r70.putShort(r157);
        r70.putShort(r104);
        r70.putShort(r102);
        r70.putShort(r103);
        r70.putShort(r155);
        r70.putShort(r156);
        r70.putShort(r105);
        r70.putShort(r106);
        r70.putShort((short) (r512 / 10000));
        r70.putShort((short) (r513 / 10000));
    L402:
        r71 = r71;
        r72 = r72;
        goto L476
    L403:
        r54 = r54;
        r55 = r55;
        r71 = r71;
        r72 = r72;
        r113 = r113;
        if (r124 != 1681012275) goto L410;
        if (r67 != null) goto L407;
        boolean r107 = true;
    L408:
        zzady.zzb(r107, null);
        r67 = "video/3gpp";
        goto L402
    L407:
        r107 = false;
        goto L408
    L410:
        if (r124 != 1702061171) goto L419;
        if (r67 != null) goto L413;
        boolean r108 = true;
    L414:
        zzady.zzb(r108, null);
        zzajq r109 = zzj(r50, r73);
        r67 = zzajq.zzc(r109);
        byte[] r158 = zzajq.zzd(r109);
        if (r158 == null) goto L417;
        r121 = r109;
        r313 = zzgbc.zzn(r158);
        goto L402
    L417:
        r121 = r109;
        goto L402
    L413:
        r108 = false;
        goto L414
    L419:
        if (r124 != 1885434736) goto L422;
        r50.zzK(r73 + 8);
        r71 = r50.zzp() / r50.zzp();
        r72 = r72;
        r212 = true;
        goto L476
    L422:
        if (r124 != 1937126244) goto L432;
        int r159 = r73 + 8;
    L425:
        if ((r159 - r73) >= r122) goto L430;
        r50.zzK(r159);
        int r160 = r50.zzg() + r159;
        if (r50.zzg() == 1886547818) goto L428;
        r159 = r160;
        goto L425
    L428:
        r316 = Arrays.copyOfRange(r50.zzM(), r159, r160);
        goto L402
    L430:
        r71 = r71;
        r72 = r72;
        r316 = null;
        goto L476
    L432:
        if (r124 != 1936995172) goto L448;
        int r161 = r50.zzm();
        r50.zzL(3);
        if (r161 != 0) goto L475;
        int r162 = r50.zzm();
        if (r162 != 0) goto L438;
        r71 = r71;
        r72 = r72;
        r314 = 0;
        goto L476
    L438:
        if (r162 != 1) goto L440;
        r71 = r71;
        r72 = r72;
        r314 = 1;
        goto L476
    L440:
        if (r162 == 2) goto L444;
        if (r162 != 3) goto L475;
        r71 = r71;
        r72 = r72;
        r314 = 3;
        goto L476
    L444:
        r71 = r71;
        r72 = r72;
        r314 = 2;
        goto L476
    L448:
        if (r124 != 1668246642) goto L475;
        if (r120 != (-1)) goto L475;
        if (r119 != (-1)) goto L470;
        int r163 = r50.zzg();
        if (r163 != 1852009592) goto L455;
    L458:
        int r164 = r50.zzq();
        int r165 = r50.zzq();
        r50.zzL(2);
        if (r122 != 19) goto L463;
        r122 = 19;
        if ((r50.zzm() & TJ.FLAG_FORCESSE3) == 0) goto L463;
        boolean r166 = true;
    L464:
        int r167 = zzt.zza(r164);
        if (true == r166) goto L467;
        int r168 = 2;
    L468:
        r120 = r167;
        r119 = zzt.zzb(r165);
        r312 = r168;
        goto L475
    L467:
        r168 = 1;
    L463:
        r166 = false;
        goto L464
    L455:
        if (r163 == 1852009571) goto L458;
        zzfk.zzf("AtomParsers", "Unsupported color type: ".concat(zzajo.zzf(r163)));
        r119 = -1;
    L470:
        r120 = -1;
        goto L476
    L255:
        r123 = false;
    L478:
        r116 = r116;
        zzajs r414 = r113;
        r117 = r117;
        if (r67 != null) goto L481;
        r48 = r410;
        r47 = r411;
        r113 = r414;
    L489:
        r50.zzK(r116 + r117);
        r114 = r114 + 1;
        r60 = r60;
        r48 = r48;
        r47 = r47;
        r113 = r113;
        r51 = r210;
        r6 = r6;
        r112 = r115;
        r31 = r31;
        r49 = r211;
        r15 = r310;
        r45 = r45;
        goto L95
    L481:
        zzal r169 = new zzal();
        r47 = r411;
        r169.zzJ(r47);
        r169.zzX(r67);
        r169.zzz(r72);
        r169.zzac(r54);
        r169.zzI(r55);
        r169.zzT(r71);
        r48 = r410;
        r169.zzW(r48);
        r169.zzU(r316);
        r169.zzaa(r314);
        r169.zzL(r313);
        r169.zzE(r311);
        zzr r170 = new zzr();
        r170.zzc(r120);
        r170.zzb(r312);
        r170.zzd(r119);
        if (r70 == null) goto L484;
        byte[] r171 = r70.array();
    L485:
        r170.zze(r171);
        r170.zzf(r214);
        r170.zza(r213);
        r169.zzA(r170.zzg());
        if (r121 == null) goto L488;
        r169.zzx(zzgea.zze(zzajq.zza(r121)));
        r169.zzS(zzgea.zze(zzajq.zzb(r121)));
    L488:
        r113 = r414;
        r113.zzb = r169.zzad();
        goto L489
    L484:
        r171 = null;
        goto L485
    L251:
        r316 = r118;
        r122 = r315;
        goto L252
    L477:
        r316 = r118;
        goto L478
    L238:
        r68 = 1211250227;
        if (r53 != 1211250227) goto L241;
        r67 = "video/3gpp";
        goto L242
    L241:
        r68 = r53;
        r67 = null;
        goto L242
    L230:
        r66 = r60.zzb(((zzakq) r64.second).zzb);
        goto L231
    L232:
        r66 = r60;
        r53 = 1701733238;
        goto L233
    L234:
        r66 = r60;
        goto L236
    L103:
        if (r53 == 1635148595) goto L223;
        if (r53 == 1701733238) goto L223;
        if (r53 == 1831958048) goto L223;
        if (r53 == 1836070006) goto L223;
        if (r53 == 1752589105) goto L223;
        if (r53 == 1751479857) goto L223;
        if (r53 == 1932670515) goto L223;
        if (r53 == 1211250227) goto L223;
        if (r53 == 1987063864) goto L223;
        if (r53 == 1987063865) goto L223;
        if (r53 == 1635135537) goto L223;
        if (r53 == 1685479798) goto L223;
        if (r53 == 1685479729) goto L223;
        if (r53 == 1685481573) goto L223;
        if (r53 == 1685481521) goto L223;
        if (r53 != 1836069985) goto L135;
    L221:
        r210 = r210;
        r211 = r49;
        r6 = r6;
        r45 = r45;
        r31 = r31;
        zzm(r50, r53, r116, r117, r47, r211, r62, r60, r113, r114);
        r114 = r114;
        r116 = r116;
        r113 = r113;
        r117 = r117;
        r48 = r48;
        r47 = r47;
        goto L489
    L135:
        if (r53 == 1701733217) goto L221;
        if (r53 == 1633889587) goto L221;
        if (r53 == 1700998451) goto L221;
        if (r53 == 1633889588) goto L221;
        if (r53 == 1835823201) goto L221;
        if (r53 == 1685353315) goto L221;
        if (r53 == 1685353317) goto L221;
        if (r53 == 1685353320) goto L221;
        if (r53 == 1685353324) goto L221;
        if (r53 == 1685353336) goto L221;
        if (r53 == 1935764850) goto L221;
        if (r53 == 1935767394) goto L221;
        if (r53 == 1819304813) goto L221;
        if (r53 == 1936684916) goto L221;
        if (r53 == 1953984371) goto L221;
        if (r53 == 778924082) goto L221;
        if (r53 == 778924083) goto L221;
        if (r53 == 1835557169) goto L221;
        if (r53 == 1835560241) goto L221;
        if (r53 == 1634492771) goto L221;
        if (r53 == 1634492791) goto L221;
        if (r53 == 1970037111) goto L221;
        if (r53 == 1332770163) goto L221;
        if (r53 == 1716281667) goto L221;
        if (r53 != 1414810956) goto L186;
    L204:
        r50.zzK(r116 + 16);
        long r318 = Long.MAX_VALUE;
        if (r53 != 1414810956) goto L210;
    L206:
        String r172 = "application/ttml+xml";
    L207:
        String r173 = r172;
    L208:
        long r319 = r318;
        zzgbc r174 = null;
    L219:
        zzal r175 = new zzal();
        r175.zzJ(r47);
        r175.zzX(r173);
        r175.zzO(r49);
        r175.zzab(r319);
        r175.zzL(r174);
        r113.zzb = r175.zzad();
        r211 = r49;
        goto L489
    L210:
        if (r53 != 1954034535) goto L213;
        int r176 = r117 - 16;
        byte[] r177 = new byte[r176];
        r50.zzG(r177, 0, r176);
        r174 = zzgbc.zzn(r177);
        r173 = "application/x-quicktime-tx3g";
        r319 = Long.MAX_VALUE;
        goto L219
    L213:
        if (r53 != 2004251764) goto L216;
        r172 = "application/x-mp4-vtt";
        goto L207
    L216:
        if (r53 != 1937010800) goto L218;
        r318 = 0;
        goto L206
    L218:
        r113.zzd = 1;
        r173 = "application/x-mp4-cea-608";
        goto L208
    L186:
        if (r53 == 1954034535) goto L204;
        if (r53 == 2004251764) goto L204;
        if (r53 == 1937010800) goto L204;
        if (r53 == 1664495672) goto L204;
        if (r53 != 1835365492) goto L200;
        r50.zzK(r116 + 16);
        r50.zzx(0);
        String r178 = r50.zzx(0);
        if (r178 == null) goto L203;
        zzal r179 = new zzal();
        r179.zzJ(r47);
    L202:
        r179.zzX(r178);
        r113.zzb = r179.zzad();
    L203:
        r211 = r49;
        goto L489
    L200:
        if (r53 != 1667329389) goto L203;
        r179 = new zzal();
        r179.zzJ(r47);
        r178 = "application/x-camera-motion";
        goto L202
    L99:
        r52 = false;
        goto L100
    L490:
        int r180 = r6;
        Pair r415 = r45;
        long r217 = r31;
        zzajv r181 = r112;
        zzajs r182 = r113;
        zzajm r320 = r15;
        if (r61 == true) goto L515;
        r7 = r320;
        zzajm r183 = r7.zza(1701082227);
        if (r183 == null) goto L516;
        zzajn r184 = r183.zzb(1701606260);
        if (r184 != null) goto L497;
        Pair r185 = null;
    L513:
        if (r185 == null) goto L516;
        long[] r218 = (long[]) r185.first;
        long[] r321 = (long[]) r185.second;
    L518:
        if (r182.zzb != null) goto L520;
        r8 = null;
        goto L521
    L520:
        r8 = new zzakp(zzajv.zza(r181), r180, ((Long) r415.first).longValue(), r217, r25, r182.zzb, r182.zzd, r182.zza, r182.zzc, r218, r321);
        goto L521
    L497:
        zzfu r186 = r184.zza;
        r186.zzK(8);
        int r187 = zzajo.zze(r186.zzg());
        int r188 = r186.zzp();
        long[] r189 = new long[r188];
        long[] r190 = new long[r188];
        int r191 = 0;
    L498:
        if (r191 >= r188) goto L512;
        if (r187 != 1) goto L502;
        long r192 = r186.zzv();
    L503:
        r189[r191] = r192;
        if (r187 != 1) goto L506;
        long r193 = r186.zzt();
    L507:
        r190[r191] = r193;
        if (r186.zzD() != 1) goto L511;
        r186.zzL(2);
        r191 = r191 + 1;
        goto L498
    L511:
        throw new IllegalArgumentException("Unsupported media rate.");
    L506:
        r193 = r186.zzg();
        goto L507
    L502:
        r192 = r186.zzu();
        goto L503
    L512:
        r185 = Pair.create(r189, r190);
    L516:
        r218 = null;
        r321 = null;
        goto L518
    L515:
        r7 = r320;
        goto L516
    L527:
        throw zzch.zza("Malformed sample table (stbl) missing sample description (stsd)", null);
    L91:
        r41 = 8;
        goto L92
    L87:
        r40 = 16;
        goto L88
    L79:
        r34 = r58;
        goto L80
    L58:
        r29 = -65536;
    L59:
        r28 = 0;
        r110 = 65536;
        goto L61
    L60:
        r28 = 0;
    L61:
        if (r28 != 0) goto L69;
        if (r110 != (-65536)) goto L68;
        if (r29 != 65536) goto L66;
        if (r30 != 0) goto L67;
        r0 = 270;
    L67:
        r28 = 0;
        r110 = -65536;
    L70:
        if (r28 != (-65536)) goto L75;
        if (r110 != 0) goto L75;
        if (r111 != 0) goto L75;
        if (r30 != (-65536)) goto L75;
        r0 = 180;
    L75:
        r0 = 0;
        goto L76
    L66:
        r111 = r29;
        goto L67
    L68:
        r111 = r29;
        r28 = 0;
        goto L70
    L69:
        r111 = r29;
    L51:
        r27 = -9223372036854775807L;
        goto L52
    L44:
        r26 = r18.zzv();
        goto L46
    L50:
        r18.zzL(r24);
        goto L51
    L37:
        r24 = 8;
        goto L38
    L33:
        r20 = 16;
        goto L34
    L12:
        if (r5 != 1986618469) goto L15;
        r6 = 2;
        goto L28
    L15:
        if (r5 != 1952807028) goto L17;
    L27:
        r6 = 3;
        goto L28
    L17:
        if (r5 == 1935832172) goto L27;
        if (r5 == 1937072756) goto L27;
        if (r5 == 1668047728) goto L27;
        if (r5 != 1835365473) goto L26;
        r6 = 5;
        goto L28
    L26:
        r6 = -1;
        goto L28
    L529:
        return r12;
    }

    public static void zze(zzfu r3) {
        int r0 = r3.zzd();
        r3.zzL(4);
        if (r3.zzg() == 1751411826) goto L5;
        r0 = r0 + 4;
    L5:
        r3.zzK(r0);
    }

    private static int zzf(zzfu r3) {
        int r0 = r3.zzm();
        int r1 = r0 & 127;
    L4:
        if ((r0 & TJ.FLAG_FORCESSE3) != 128) goto L6;
        r0 = r3.zzm();
        r1 = (r1 << 7) | (r0 & 127);
        goto L4
    L6:
        return r1;
    }

    private static int zzg(zzfu r1) {
        r1.zzK(16);
        return r1.zzg();
    }

    @Nullable
    private static Pair zzh(zzfu r17, int r18, int r19) throws zzch {
        int r1 = r17.zzd();
    L4:
        if ((r1 - r18) >= r19) goto L70;
        r17.zzK(r1);
        int r2 = r17.zzg();
        boolean r5 = true;
        if (r2 <= 0) goto L8;
        boolean r7 = true;
    L9:
        zzady.zzb(r7, "childAtomSize must be positive");
        if (r17.zzg() != 1936289382) goto L69;
        int r8 = r1 + 8;
        int r9 = -1;
        int r10 = 0;
        String r11 = null;
        Integer r15 = null;
    L13:
        if ((r8 - r1) >= r2) goto L25;
        r17.zzK(r8);
        int r12 = r17.zzg();
        int r14 = r17.zzg();
        if (r14 != 1718775137) goto L18;
        r15 = Integer.valueOf(r17.zzg());
    L23:
        r8 = r8 + r12;
        goto L13
    L18:
        if (r14 != 1935894637) goto L21;
        r17.zzL(4);
        r11 = r17.zzA(4, zzfxs.zzc);
        goto L23
    L21:
        if (r14 != 1935894633) goto L23;
        r9 = r8;
        r10 = r12;
        goto L23
    L25:
        if ("cenc".equals(r11) == false) goto L27;
    L34:
        if (r15 == null) goto L36;
        boolean r3 = true;
    L37:
        zzady.zzb(r3, "frma atom is mandatory");
        if (r9 == (-1)) goto L40;
        boolean r4 = true;
    L41:
        zzady.zzb(r4, "schi atom is mandatory");
        int r6 = r9 + 8;
    L43:
        if ((r6 - r9) >= r10) goto L61;
        r17.zzK(r6);
        int r13 = r17.zzg();
        if (r17.zzg() == 1952804451) goto L46;
        r6 = r6 + r13;
        goto L43
    L46:
        int r16 = zzajo.zze(r17.zzg());
        r17.zzL(1);
        if (r16 != 0) goto L49;
        r17.zzL(1);
        int r20 = 0;
        int r110 = 0;
    L51:
        if (r17.zzm() != 1) goto L53;
        boolean r111 = true;
    L54:
        int r112 = r17.zzm();
        byte[] r113 = new byte[16];
        r17.zzG(r113, 0, 16);
        if (r111 == false) goto L58;
        if (r112 != 0) goto L58;
        int r21 = r17.zzm();
        byte[] r22 = new byte[r21];
        r17.zzG(r22, 0, r21);
        byte[] r114 = r22;
    L59:
        zzakq r23 = new zzakq(r111, r11, r112, r113, r110, r20, r114);
    L62:
        if (r23 != null) goto L65;
        r5 = false;
    L65:
        zzady.zzb(r5, "tenc atom is mandatory");
        int r24 = zzgd.zza;
        Pair r25 = Pair.create(r15, r23);
    L66:
        if (r25 == null) goto L69;
        return r25;
    L58:
        r114 = null;
        goto L59
    L53:
        r111 = false;
        goto L54
    L49:
        int r26 = r17.zzm();
        int r27 = (r26 & 240) >> 4;
        r20 = r26 & 15;
        r110 = r27;
        goto L51
    L61:
        r23 = null;
        goto L62
    L40:
        r4 = false;
        goto L41
    L36:
        r3 = false;
        goto L37
    L27:
        if ("cbc1".equals(r11) == true) goto L34;
        if ("cens".equals(r11) == true) goto L34;
        if ("cbcs".equals(r11) == true) goto L34;
        r25 = null;
    L69:
        r1 = r1 + r2;
        goto L4
    L8:
        r7 = false;
        goto L9
    L70:
        return null;
    }

    @Nullable
    private static zzcd zzi(zzfu r5) {
        short r0 = r5.zzD();
        r5.zzL(2);
        String r6 = r5.zzA(r0, zzfxs.zzc);
        int r1 = Math.max(r6.lastIndexOf(43), r6.lastIndexOf(45));
        return new zzcd(-9223372036854775807L, new zzcc[]{new zzgk(Float.parseFloat(r6.substring(0, r1)), Float.parseFloat(r6.substring(r1, r6.length() - 1)))});
    L5:
        return null;
    }

    private static zzajq zzj(zzfu r10, int r11) {
        r10.zzK(r11 + 12);
        r10.zzL(1);
        zzf(r10);
        r10.zzL(2);
        int r1 = r10.zzm();
        if ((r1 & TJ.FLAG_FORCESSE3) == 0) goto L6;
        r10.zzL(2);
    L6:
        if ((r1 & 64) == 0) goto L9;
        r10.zzL(r10.zzm());
    L9:
        if ((r1 & 32) == 0) goto L11;
        r10.zzL(2);
    L11:
        r10.zzL(1);
        zzf(r10);
        String r2 = zzcg.zzd(r10.zzm());
        if ("audio/mpeg".equals(r2) == true) goto L29;
        if ("audio/vnd.dts".equals(r2) == true) goto L29;
        if ("audio/vnd.dts.hd".equals(r2) == true) goto L29;
        r10.zzL(4);
        long r0 = r10.zzu();
        long r3 = r10.zzu();
        r10.zzL(1);
        int r12 = zzf(r10);
        byte[] r5 = new byte[r12];
        r10.zzG(r5, 0, r12);
        if (r3 > 0) goto L21;
        long r8 = -1;
    L23:
        if (r0 <= 0) goto L25;
        long r6 = r0;
    L27:
        return new zzajq(r2, r5, r8, r6);
    L25:
        r6 = -1;
        goto L27
    L21:
        r8 = r3;
    L29:
        return new zzajq(r2, null, -1, -1);
    }

    private static zzaks zzk(zzakp r40, zzajm r41, zzaej r42) throws zzch {
        zzajn r3 = r41.zzb(1937011578);
        if (r3 == null) goto L5;
        zzajr r6 = new zzajt(r3, r40.zzf);
    L8:
        int r4 = r6.zzb();
        if (r4 == 0) goto L11;
        zzajn r7 = r41.zzb(1937007471);
        if (r7 != null) goto L15;
        r7 = r41.zzb(1668232756);
        r7.getClass();
        boolean r9 = true;
    L16:
        zzajn r10 = r41.zzb(1937011555);
        r10.getClass();
        zzajn r11 = r41.zzb(1937011827);
        r11.getClass();
        zzajn r12 = r41.zzb(1937011571);
        if (r12 == null) goto L19;
        zzfu r13 = r12.zza;
    L20:
        zzajn r0 = r41.zzb(1668576371);
        if (r0 == null) goto L23;
        zzfu r1 = r0.zza;
    L24:
        zzfu r14 = r11.zza;
        zzajp r15 = new zzajp(r10.zza, r7.zza, r9);
        r14.zzK(12);
        int r16 = r14.zzp() - 1;
        int r17 = r14.zzp();
        int r18 = r14.zzp();
        if (r1 == null) goto L27;
        r1.zzK(12);
        int r19 = r1.zzp();
    L28:
        if (r13 == null) goto L33;
        r13.zzK(12);
        int r8 = r13.zzp();
        if (r8 <= 0) goto L32;
        int r5 = r13.zzp() - 1;
    L34:
        int r20 = r6.zza();
        String r21 = r40.zzf.zzn;
        if (r20 != (-1)) goto L37;
    L60:
        long[] r2 = new long[r4];
        int[] r22 = new int[r4];
        long[] r23 = new long[r4];
        int[] r24 = new int[r4];
        int r25 = r16;
        int r26 = 0;
        int r27 = 0;
        int r28 = 0;
        int r29 = 0;
        int r210 = 0;
        long r211 = 0;
        long r212 = 0;
    L62:
        if (r26 >= r4) goto L99;
        boolean r213 = true;
    L64:
        if (r27 != 0) goto L69;
        r213 = r15.zza();
        if (r213 == false) goto L68;
        int r31 = r17;
        long r110 = r15.zzd;
        r27 = r15.zzc;
        r211 = r110;
        r17 = r31;
        r18 = r18;
        r4 = r4;
        goto L64
    L68:
        int r30 = 0;
    L70:
        if (r213 == false) goto L71;
        if (r1 != null) goto L74;
    L73:
        int r111 = r29;
        r2[r26] = r211;
        int r112 = r6.zzc();
        r22[r26] = r112;
        int r113 = r210;
        if (r112 <= r113) goto L83;
        r210 = r112;
    L84:
        r23[r26] = r212 + ((long) r111);
        if (r13 != null) goto L87;
        int r114 = 1;
    L88:
        r24[r26] = r114;
        if (r26 != r5) goto L93;
        r24[r26] = 1;
        r8 = r8 - 1;
        if (r8 <= 0) goto L93;
        r13.getClass();
        r5 = r13.zzp() - 1;
    L93:
        int r214 = r5;
        long[] r115 = r23;
        r18 = r18;
        r212 = r212 + ((long) r18);
        int r32 = r17 - 1;
        if (r32 != 0) goto L98;
        if (r25 <= 0) goto L97;
        r32 = r14.zzp();
        r25 = r25 - 1;
        r18 = r14.zzg();
        goto L98
    L97:
        r32 = 0;
    L98:
        int[] r33 = r22;
        r211 = r211 + ((long) r22[r26]);
        int r34 = r30 - 1;
        r26 = r26 + 1;
        r29 = r111;
        r23 = r115;
        r2 = r2;
        r4 = r4;
        r17 = r32;
        r5 = r214;
        r27 = r34;
        r22 = r33;
        goto L62
    L87:
        r114 = 0;
        goto L88
    L83:
        r210 = r113;
    L74:
        if (r28 != 0) goto L79;
        if (r19 <= 0) goto L77;
        r19 = r19 - 1;
        r28 = r1.zzp();
        r29 = r1.zzg();
        goto L74
    L77:
        r28 = 0;
    L79:
        r28 = r28 - 1;
        goto L73
    L71:
        zzfk.zzf("AtomParsers", "Unexpected end of chunk data");
        r2 = Arrays.copyOf(r2, r26);
        r22 = Arrays.copyOf(r22, r26);
        r23 = Arrays.copyOf(r23, r26);
        r24 = Arrays.copyOf(r24, r26);
        r4 = r26;
    L100:
        long r116 = r212 + ((long) r29);
        if (r1 == null) goto L107;
    L102:
        if (r19 <= 0) goto L107;
        if (r1.zzp() != 0) goto L105;
        r1.zzg();
        r19 = r19 - 1;
        goto L102
    L105:
        boolean r35 = false;
    L108:
        if (r8 != 0) goto L123;
        if (r17 != 0) goto L121;
        if (r27 != 0) goto L118;
        if (r25 != 0) goto L117;
        if (r28 != 0) goto L116;
        if (r35 == true) goto L115;
        int r36 = 0;
        int r37 = 0;
        r35 = false;
        int r38 = 0;
        int r117 = 0;
        r28 = 0;
        r40 = r40;
        r2 = r2;
    L124:
        int r39 = r40.zza;
        StringBuilder r43 = new StringBuilder();
        r43.append("Inconsistent stbl box for track ");
        r43.append(r39);
        r43.append(": remainingSynchronizationSamples ");
        r43.append(r36);
        r43.append(", remainingSamplesAtTimestampDelta ");
        r43.append(r37);
        r43.append(", remainingSamplesInChunk ");
        r43.append(r38);
        r43.append(", remainingTimestampDeltaChanges ");
        r43.append(r117);
        r43.append(", remainingSamplesAtTimestampOffset ");
        r43.append(r28);
        if (true == r35) goto L127;
        String r44 = ", ctts invalid";
    L128:
        r43.append(r44);
        zzfk.zzf("AtomParsers", r43.toString());
    L129:
        long[] r45 = r2;
        int[] r46 = r24;
        int r47 = r210;
        int[] r48 = r22;
        int r49 = r4;
        long r118 = r116;
    L130:
        long r50 = zzgd.zzt(r118, 1000000, r40.zzc, RoundingMode.FLOOR);
        long[] r51 = r40.zzh;
        if (r51 != null) goto L135;
        zzgd.zzF(r23, 1000000, r40.zzc);
        return new zzaks(r40, r45, r48, r47, r23, r46, r50);
    L135:
        if (r51.length == 1) goto L137;
    L161:
        int r119 = r49;
    L162:
        long[] r52 = r40.zzh;
        int r53 = r52.length;
        if (r53 != 1) goto L174;
        if (r52[0] != 0) goto L172;
        long[] r54 = r40.zzi;
        r54.getClass();
        long r55 = r54[0];
        int r56 = 0;
    L168:
        if (r56 >= r23.length) goto L171;
        r23[r56] = zzgd.zzt(r23[r56] - r55, 1000000, r40.zzc, RoundingMode.FLOOR);
        r56 = r56 + 1;
        goto L168
    L171:
        return new zzaks(r40, r45, r48, r47, r23, r46, zzgd.zzt(r118 - r55, 1000000, r40.zzc, RoundingMode.FLOOR));
    L172:
        r53 = 1;
    L174:
        if (r40.zzb != 1) goto L176;
        boolean r57 = true;
    L177:
        long[] r58 = r40.zzi;
        int[] r59 = new int[r53];
        int[] r60 = new int[r53];
        r58.getClass();
        int r120 = 0;
        boolean r121 = false;
        int r122 = 0;
        int r123 = 0;
    L178:
        long[] r124 = r40.zzh;
        int r410 = r47;
        int[] r125 = r48;
        if (r122 >= r124.length) goto L195;
        long r61 = r58[r122];
        if (r61 == (-1)) goto L193;
        int r411 = r120;
        boolean r215 = r121;
        long r126 = zzgd.zzt(r124[r122], r40.zzc, r40.zzd, RoundingMode.FLOOR);
        int r127 = 1;
        r59[r122] = zzgd.zzc(r23, r61, true, true);
        r60[r122] = zzgd.zza(r23, r61 + r126, r57, false);
    L183:
        int r62 = r59[r122];
        int r63 = r60[r122];
        if (r62 >= r63) goto L188;
        if ((r46[r62] & r127) != 0) goto L188;
        r59[r122] = r62 + 1;
        r127 = 1;
    L188:
        int r128 = r411 + (r63 - r62);
        if (r123 == r62) goto L191;
        boolean r64 = true;
    L192:
        boolean r65 = r215 | r64;
        r123 = r63;
    L194:
        r122 = r122 + 1;
        r47 = r410;
        r120 = r128;
        r119 = r119;
        r121 = r65;
        r48 = r125;
        goto L178
    L191:
        r64 = false;
        goto L192
    L193:
        boolean r216 = r121;
        r128 = r120;
        r65 = r216;
        goto L194
    L195:
        boolean r217 = r121;
        int r129 = r120;
        int r130 = 0;
        if (r129 == r119) goto L198;
        boolean r66 = true;
    L199:
        boolean r67 = r217 | r66;
        if (r67 == false) goto L202;
        long[] r68 = new long[r129];
    L203:
        if (r67 == false) goto L205;
        int[] r69 = new int[r129];
    L207:
        if (true != r67) goto L209;
        int r70 = 0;
    L210:
        if (r67 == false) goto L212;
        int[] r131 = new int[r129];
    L213:
        long[] r132 = new long[r129];
        int r412 = r70;
        long r133 = 0;
        int r134 = 0;
    L215:
        if (r130 >= r40.zzh.length) goto L234;
        long r218 = r40.zzi[r130];
        int r71 = r59[r130];
        int[] r135 = r59;
        int r72 = r60[r130];
        int[] r310 = r60;
        if (r67 == false) goto L219;
        int r73 = r72 - r71;
        System.arraycopy(r45, r71, r68, r134, r73);
        int[] r74 = r125;
        System.arraycopy(r74, r71, r69, r134, r73);
        System.arraycopy(r46, r71, r131, r134, r73);
    L220:
        int r75 = r412;
    L221:
        if (r71 >= r72) goto L232;
        int r413 = r72;
        int r136 = r130;
        long r76 = zzgd.zzt(r133, 1000000, r40.zzd, RoundingMode.FLOOR);
        long[] r219 = r23;
        int[] r220 = r46;
        long r77 = zzgd.zzt(r23[r71] - r218, 1000000, r40.zzc, RoundingMode.FLOOR);
        int[] r311 = r131;
        long[] r312 = r68;
        if (r40.zzb == 1) goto L226;
        r77 = Math.max(0, r77);
    L226:
        r132[r134] = r76 + r77;
        if (r67 == false) goto L231;
        if (r69[r134] <= r75) goto L231;
        r75 = r74[r71];
    L231:
        r134 = r134 + 1;
        r71 = r71 + 1;
        r72 = r413;
        r69 = r69;
        r130 = r136;
        r23 = r219;
        r46 = r220;
        r131 = r311;
        r68 = r312;
        goto L221
    L232:
        int r137 = r130;
        r133 = r133 + r40.zzh[r137];
        r130 = r137 + 1;
        r412 = r75;
        r125 = r74;
        r69 = r69;
        r59 = r135;
        r23 = r23;
        r60 = r310;
        r45 = r45;
        r131 = r131;
        r68 = r68;
        goto L215
    L219:
        r74 = r125;
        goto L220
    L234:
        return new zzaks(r40, r68, r69, r412, r132, r131, zzgd.zzt(r133, 1000000, r40.zzd, RoundingMode.FLOOR));
    L212:
        r131 = r46;
        goto L213
    L209:
        r70 = r410;
        goto L210
    L205:
        r69 = r125;
        goto L207
    L202:
        r68 = r45;
        goto L203
    L198:
        r66 = false;
        goto L199
    L176:
        r57 = false;
        goto L177
    L137:
        if (r40.zzb != 1) goto L161;
        int r78 = r23.length;
        if (r78 < 2) goto L161;
        long[] r79 = r40.zzi;
        r79.getClass();
        long r138 = r79[0];
        int r80 = r49;
        long r81 = zzgd.zzt(r51[0], r40.zzc, r40.zzd, RoundingMode.FLOOR) + r138;
        int r139 = r78 - 1;
        int r140 = Math.max(0, Math.min(4, r139));
        int r82 = Math.max(0, Math.min(r78 - 4, r139));
        long r221 = r23[0];
        if (r221 <= r138) goto L143;
    L160:
        r119 = r80;
        goto L162
    L143:
        if (r138 >= r23[r140]) goto L160;
        if (r23[r82] >= r81) goto L160;
        if (r81 > r118) goto L160;
        long r141 = zzgd.zzt(r138 - r221, r40.zzf.zzB, r40.zzc, RoundingMode.FLOOR);
        r119 = r80;
        long r83 = zzgd.zzt(r118 - r81, r40.zzf.zzB, r40.zzc, RoundingMode.FLOOR);
        if (r141 != 0) goto L154;
        if (r83 == 0) goto L162;
        r141 = 0;
    L154:
        if (r141 > 2147483647L) goto L162;
        if (r83 > 2147483647L) goto L162;
        r42.zza = (int) r141;
        r42.zzb = (int) r83;
        zzgd.zzF(r23, 1000000, r40.zzc);
        return new zzaks(r40, r45, r48, r47, r23, r46, zzgd.zzt(r40.zzh[0], 1000000, r40.zzd, RoundingMode.FLOOR));
    L127:
        r44 = "";
        goto L128
    L115:
        r40 = r40;
        r2 = r2;
        goto L129
    L116:
        r37 = 0;
        r38 = 0;
        r117 = 0;
        r40 = r40;
        r35 = r35;
        r2 = r2;
    L122:
        r36 = 0;
        goto L124
    L117:
        r37 = 0;
        r38 = 0;
    L119:
        r117 = r25;
        goto L122
    L118:
        r37 = 0;
        r38 = r27;
        goto L119
    L121:
        r40 = r40;
        r35 = r35;
        r2 = r2;
        r38 = r27;
        r117 = r25;
        r37 = r17;
        goto L122
    L123:
        r35 = r35;
        r2 = r2;
        r36 = r8;
        r38 = r27;
        r117 = r25;
        r28 = r28;
        r37 = r17;
        r40 = r40;
    L107:
        r35 = true;
        goto L108
    L69:
        r30 = r27;
        goto L70
    L99:
        r17 = r17;
        goto L100
    L37:
        if ("audio/raw".equals(r21) == false) goto L39;
    L42:
        if (r16 != 0) goto L60;
        if (r19 != 0) goto L59;
        if (r8 != 0) goto L59;
        int r84 = r15.zza;
        long[] r85 = new long[r84];
        int[] r86 = new int[r84];
    L47:
        if (r15.zza() == false) goto L49;
        int r87 = r15.zzb;
        r85[r87] = r15.zzd;
        r86[r87] = r15.zzc;
        goto L47
    L49:
        long r88 = r18;
        int r89 = Segment.SIZE / r20;
        int r90 = 0;
        int r91 = 0;
    L50:
        if (r90 >= r84) goto L52;
        int r142 = r86[r90];
        int r143 = zzgd.zza;
        r91 = r91 + (((r142 + r89) - 1) / r89);
        r90 = r90 + 1;
        goto L50
    L52:
        long[] r92 = new long[r91];
        int[] r144 = new int[r91];
        long[] r145 = new long[r91];
        int[] r93 = new int[r91];
        int r146 = 0;
        int r147 = 0;
        int r148 = 0;
        int r149 = 0;
    L53:
        if (r146 >= r84) goto L58;
        int r150 = r86[r146];
        long r222 = r85[r146];
        int r151 = r84;
        int r94 = r150;
    L55:
        if (r94 <= 0) goto L57;
        int r223 = Math.min(r89, r94);
        r92[r149] = r222;
        long[] r414 = r85;
        int r95 = r20 * r223;
        r144[r149] = r95;
        r148 = Math.max(r148, r95);
        r145[r149] = ((long) r147) * r88;
        r93[r149] = 1;
        r222 = r222 + ((long) r144[r149]);
        r147 = r147 + r223;
        r94 = r94 - r223;
        r149 = r149 + 1;
        r85 = r414;
        r86 = r86;
        goto L55
    L57:
        r146 = r146 + 1;
        r84 = r151;
        goto L53
    L58:
        r49 = r4;
        r118 = r88 * ((long) r147);
        r45 = r92;
        r46 = r93;
        r48 = r144;
        r23 = r145;
        r47 = r148;
        r40 = r40;
    L59:
        r16 = 0;
        goto L60
    L39:
        if ("audio/g711-mlaw".equals(r21) == true) goto L42;
        if ("audio/g711-alaw".equals(r21) == false) goto L60;
    L32:
        r13 = null;
        r5 = -1;
        goto L34
    L33:
        r5 = -1;
        r8 = 0;
        goto L34
    L27:
        r19 = 0;
        goto L28
    L23:
        r1 = null;
        goto L24
    L19:
        r13 = null;
        goto L20
    L15:
        r9 = false;
        goto L16
    L11:
        return new zzaks(r40, new long[0], new int[0], 0, new long[0], new int[0], 0);
    L5:
        zzajn r96 = r41.zzb(1937013298);
        if (r96 == null) goto L236;
        r6 = new zzaju(r96);
        goto L8
    L236:
        throw zzch.zza("Track has no sample table size information", null);
    }

    private static ByteBuffer zzl() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    private static void zzm(zzfu r26, int r27, int r28, int r29, int r30, String r31, boolean r32, @Nullable zzae r33, zzajs r34, int r35) throws zzch {
        zzfu r0 = r26;
        int r1 = r28;
        int r2 = r29;
        r0.zzK(r1 + 16);
        if (r32 == false) goto L5;
        int r10 = r26.zzq();
        r0.zzL(6);
    L7:
        if (r10 == 0) goto L32;
        if (r10 == 1) goto L32;
        if (r10 != 2) goto L259;
        r0.zzL(16);
        int r7 = (int) Math.round(Double.longBitsToDouble(r26.zzt()));
        int r9 = r26.zzp();
        r0.zzL(4);
        int r11 = r26.zzp();
        int r19 = r26.zzp();
        int r20 = r19 & 1;
        int r110 = r19 & 2;
        if (r20 != 0) goto L28;
        if (r11 != 8) goto L15;
        int r12 = 3;
    L31:
        r0.zzL(8);
        int r8 = 0;
    L36:
        int r14 = r26.zzd();
        int r15 = 1701733217;
        int r13 = r27;
        if (r13 != 1701733217) goto L47;
        Pair r16 = zzh(r0, r1, r2);
        if (r16 == null) goto L45;
        r15 = ((Integer) r16.first).intValue();
        if (r33 != null) goto L43;
        zzae r17 = null;
    L44:
        r34.zza[r35] = (zzakq) r16.second;
    L46:
        r0.zzK(r14);
        r13 = r15;
    L48:
        String r18 = "audio/mhm1";
        if (r13 != 1633889587) goto L52;
        String r5 = "audio/ac3";
    L121:
        int r111 = r12;
        String r36 = null;
        List r112 = null;
        zzajq r22 = null;
    L123:
        if ((r14 - r1) >= r2) goto L239;
        r0.zzK(r14);
        int r113 = r26.zzg();
        if (r113 <= 0) goto L127;
        boolean r3 = true;
    L128:
        String r4 = "childAtomSize must be positive";
        zzady.zzb(r3, "childAtomSize must be positive");
        int r6 = r26.zzg();
        int r37 = r7;
        if (r6 != 1835557187) goto L138;
        r0.zzK(r14 + 8);
        r0.zzL(1);
        int r21 = r26.zzm();
        r0.zzL(1);
        if (Objects.equals(r5, r18) == false) goto L133;
        int r23 = 0;
        String r24 = String.format("mhm1.%02X", new Object[]{Integer.valueOf(r21)});
    L134:
        int r25 = r26.zzq();
        byte[] r114 = new byte[r25];
        r0.zzG(r114, r23, r25);
        if (r112 != null) goto L137;
        r112 = zzgbc.zzn(r114);
    L147:
        r7 = r37;
        int r210 = r8;
    L238:
        r14 = r14 + r113;
        r0 = r26;
        r1 = r28;
        r36 = r24;
        r18 = r18;
        r8 = r210;
        r2 = r29;
        goto L123
    L137:
        r112 = zzgbc.zzo(r114, (byte[]) r112.get(r23));
        goto L147
    L133:
        r23 = 0;
        r24 = String.format("mha1.%02X", new Object[]{Integer.valueOf(r21)});
        goto L134
    L138:
        r18 = r18;
        if (r6 != 1835557200) goto L151;
        r0.zzK(r14 + 8);
        int r38 = r26.zzm();
        if (r38 <= 0) goto L149;
        byte[] r39 = new byte[r38];
        r0.zzG(r39, 0, r38);
        if (r112 != null) goto L145;
        r112 = zzgbc.zzn(r39);
    L146:
        r24 = r36;
        goto L147
    L145:
        r112 = zzgbc.zzo((byte[]) r112.get(0), r39);
    L149:
        r37 = r37;
        r210 = r8;
    L236:
        r7 = r37;
    L237:
        r24 = r36;
        goto L238
    L151:
        if (r6 == 1702061171) goto L208;
        if (r32 == false) goto L173;
        if (r6 != 2002876005) goto L173;
        int r40 = r26.zzd();
        if (r40 < r14) goto L158;
        boolean r115 = true;
    L159:
        zzady.zzb(r115, null);
    L161:
        if ((r40 - r14) >= r113) goto L170;
        r0.zzK(r40);
        int r41 = r26.zzg();
        if (r41 <= 0) goto L165;
        boolean r116 = true;
    L166:
        zzady.zzb(r116, r4);
        String r211 = r4;
        if (r26.zzg() == 1702061171) goto L171;
        r40 = r40 + r41;
        r4 = r211;
    L171:
        int r42 = -1;
    L209:
        if (r40 == r42) goto L235;
        r22 = zzj(r0, r40);
        String r43 = zzajq.zzc(r22);
        byte[] r44 = zzajq.zzd(r22);
        if (r44 != null) goto L213;
        r210 = r8;
    L234:
        r5 = r43;
        goto L236
    L213:
        if ("audio/vorbis".equals(r43) == false) goto L228;
        zzfu r117 = new zzfu(r44);
        r117.zzL(1);
        int r118 = 0;
    L216:
        if (r117.zzb() <= 0) goto L220;
        if (r117.zzf() != 255) goto L220;
        r117.zzL(1);
        r118 = r118 + 255;
    L220:
        int r119 = r118 + r117.zzm();
        int r45 = 0;
    L222:
        if (r117.zzb() <= 0) goto L226;
        r210 = r8;
        if (r117.zzf() != 255) goto L227;
        r117.zzL(1);
        r45 = r45 + 255;
        r8 = r210;
    L227:
        int r46 = r45 + r117.zzm();
        byte[] r47 = new byte[r119];
        int r120 = r117.zzd();
        System.arraycopy(r44, r120, r47, 0, r119);
        int r121 = (r120 + r119) + r46;
        int r122 = r44.length - r121;
        byte[] r48 = new byte[r122];
        System.arraycopy(r44, r121, r48, 0, r122);
        r112 = zzgbc.zzo(r47, r48);
        goto L234
    L226:
        r210 = r8;
        goto L227
    L228:
        r210 = r8;
        if ("audio/mp4a-latm".equals(r43) == false) goto L231;
        zzacp r49 = zzacq.zza(r44);
        r7 = r49.zza;
        r9 = r49.zzb;
        String r50 = r49.zzc;
    L232:
        r112 = zzgbc.zzn(r44);
        r24 = r50;
        r5 = r43;
        goto L238
    L231:
        r50 = r36;
        r7 = r37;
    L235:
        r210 = r8;
        goto L236
    L165:
        r116 = false;
        goto L166
    L170:
        r40 = -1;
        goto L171
    L158:
        r115 = false;
    L173:
        if (r6 != 1684103987) goto L177;
        r0.zzK(r14 + 8);
        zzan r51 = zzact.zzc(r0, Integer.toString(r30), r31, r17);
    L175:
        r34.zzb = r51;
        goto L149
    L177:
        if (r6 != 1684366131) goto L180;
        r0.zzK(r14 + 8);
        r51 = zzact.zzd(r0, Integer.toString(r30), r31, r17);
        goto L175
    L180:
        if (r6 != 1684103988) goto L187;
        r0.zzK(r14 + 8);
        String r52 = Integer.toString(r30);
        int r53 = zzacw.zza;
        r0.zzL(1);
        int r54 = r26.zzm() & 32;
        zzal r123 = new zzal();
        r123.zzK(r52);
        r123.zzX("audio/ac4");
        r123.zzy(2);
        if (1 == (r54 >> 5)) goto L184;
        int r55 = 44100;
    L185:
        r123.zzY(r55);
        r123.zzE(r17);
        r123.zzO(r31);
        r51 = r123.zzad();
        goto L175
    L184:
        r55 = 48000;
        goto L185
    L187:
        if (r6 != 1684892784) goto L193;
        if (r8 <= 0) goto L191;
        r24 = r36;
        r7 = r8;
        r210 = r7;
        r9 = 2;
        goto L238
    L191:
        throw zzch.zza("Invalid sample rate for Dolby TrueHD MLP stream: " + r8, null);
    L193:
        if (r6 != 1684305011) goto L195;
    L207:
        zzal r56 = new zzal();
        r56.zzJ(r30);
        r56.zzX(r5);
        r56.zzy(r9);
        r37 = r37;
        r56.zzY(r37);
        r56.zzE(r17);
        r56.zzO(r31);
        r34.zzb = r56.zzad();
        goto L235
    L195:
        if (r6 == 1969517683) goto L207;
        if (r6 != 1682927731) goto L201;
        int r57 = r113 - 8;
        byte[] r124 = zza;
        byte[] r125 = Arrays.copyOf(r124, r124.length + r57);
        r0.zzK(r14 + 8);
        r0.zzG(r125, r124.length, r57);
        r112 = zzaep.zze(r125);
        goto L146
    L201:
        if (r6 != 1684425825) goto L204;
        int r58 = r113 - 12;
        byte[] r126 = new byte[r58 + 4];
        r126[0] = 102;
        r126[1] = 76;
        r126[2] = 97;
        r126[3] = 67;
        r0.zzK(r14 + 12);
        r0.zzG(r126, 4, r58);
        r112 = zzgbc.zzn(r126);
        r24 = r36;
        r7 = r37;
        r210 = r8;
        goto L238
    L204:
        if (r6 != 1634492771) goto L206;
        int r59 = r113 - 12;
        byte[] r127 = new byte[r59];
        r0.zzK(r14 + 12);
        r0.zzG(r127, 0, r59);
        int r60 = zzes.zza;
        zzfu r61 = new zzfu(r127);
        r61.zzK(9);
        int r62 = r61.zzm();
        r61.zzK(20);
        Pair r63 = Pair.create(Integer.valueOf(r61.zzp()), Integer.valueOf(r62));
        int r64 = ((Integer) r63.first).intValue();
        int r65 = ((Integer) r63.second).intValue();
        r112 = zzgbc.zzn(r127);
        r9 = r65;
        r7 = r64;
        r210 = r8;
        goto L237
    L206:
        r37 = r37;
        goto L235
    L208:
        r37 = r37;
        r40 = r14;
        r42 = -1;
        goto L209
    L127:
        r3 = false;
        goto L128
    L239:
        int r66 = r7;
        if (r34.zzb != null) goto L260;
        if (r5 == null) goto L261;
        zzal r67 = new zzal();
        r67.zzJ(r30);
        r67.zzX(r5);
        r67.zzz(r36);
        r67.zzy(r9);
        r67.zzY(r66);
        r67.zzR(r111);
        r67.zzL(r112);
        r67.zzE(r17);
        r67.zzO(r31);
        if (r22 == null) goto L245;
        r67.zzx(zzgea.zze(zzajq.zza(r22)));
        r67.zzS(zzgea.zze(zzajq.zzb(r22)));
    L245:
        r34.zzb = r67.zzad();
        return;
    L261:
        return;
    L260:
        return;
    L52:
        if (r13 != 1700998451) goto L55;
        r5 = "audio/eac3";
        goto L121
    L55:
        if (r13 != 1633889588) goto L58;
        r5 = "audio/ac4";
        goto L121
    L58:
        if (r13 != 1685353315) goto L61;
        r5 = "audio/vnd.dts";
        goto L121
    L61:
        if (r13 != 1685353320) goto L63;
    L120:
        r5 = "audio/vnd.dts.hd";
        goto L121
    L63:
        if (r13 == 1685353324) goto L120;
        if (r13 != 1685353317) goto L69;
        r5 = "audio/vnd.dts.hd;profile=lbr";
        goto L121
    L69:
        if (r13 != 1685353336) goto L72;
        r5 = "audio/vnd.dts.uhd;profile=p2";
        goto L121
    L72:
        if (r13 != 1935764850) goto L75;
        r5 = "audio/3gpp";
        goto L121
    L75:
        if (r13 != 1935767394) goto L78;
        r5 = "audio/amr-wb";
        goto L121
    L78:
        if (r13 != 1936684916) goto L81;
    L79:
        r5 = "audio/raw";
        r12 = 2;
        goto L121
    L81:
        if (r13 != 1953984371) goto L84;
        r5 = "audio/raw";
        r12 = 268435456;
        goto L121
    L84:
        if (r13 != 1819304813) goto L90;
        if (r12 == (-1)) goto L79;
        r5 = "audio/raw";
        goto L121
    L90:
        if (r13 != 778924082) goto L92;
    L119:
        r5 = "audio/mpeg";
        goto L121
    L92:
        if (r13 == 778924083) goto L119;
        if (r13 != 1835557169) goto L98;
        r5 = "audio/mha1";
        goto L121
    L98:
        if (r13 != 1835560241) goto L101;
        r5 = "audio/mhm1";
        goto L121
    L101:
        if (r13 != 1634492771) goto L104;
        r5 = "audio/alac";
        goto L121
    L104:
        if (r13 != 1634492791) goto L107;
        r5 = "audio/g711-alaw";
        goto L121
    L107:
        if (r13 != 1970037111) goto L110;
        r5 = "audio/g711-mlaw";
        goto L121
    L110:
        if (r13 != 1332770163) goto L113;
        r5 = "audio/opus";
        goto L121
    L113:
        if (r13 != 1716281667) goto L116;
        r5 = "audio/flac";
        goto L121
    L116:
        if (r13 != 1835823201) goto L118;
        r5 = "audio/true-hd";
        goto L121
    L118:
        r5 = null;
        goto L121
    L43:
        r17 = r33.zzb(((zzakq) r16.second).zzb);
        goto L44
    L45:
        r17 = r33;
        goto L46
    L47:
        r17 = r33;
        goto L48
    L15:
        if (r11 != 16) goto L20;
        if (r110 == 0) goto L18;
        r12 = 268435456;
        goto L31
    L18:
        r12 = 2;
        goto L31
    L20:
        if (r11 != 24) goto L24;
        if (r110 == 0) goto L23;
        r12 = 1342177280;
        goto L31
    L23:
        r12 = 21;
        goto L31
    L24:
        if (r11 != 32) goto L30;
        if (r110 == 0) goto L27;
        r12 = 1610612736;
        goto L31
    L27:
        r12 = 22;
    L30:
        r12 = -1;
        goto L31
    L28:
        if (r11 != 32) goto L30;
        r12 = 4;
        goto L31
    L259:
        return;
    L32:
        r9 = r26.zzq();
        r0.zzL(6);
        r7 = r26.zzn();
        r0.zzK(r26.zzd() - 4);
        r8 = r26.zzg();
        if (r10 != 1) goto L35;
        r0.zzL(16);
    L35:
        r12 = -1;
        goto L36
    L5:
        r0.zzL(8);
        r10 = 0;
        goto L7
    }
}
