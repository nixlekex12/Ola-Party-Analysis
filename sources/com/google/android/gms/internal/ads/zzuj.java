package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.media.MediaCodecInfo;
import android.util.Pair;
import androidx.annotation.CheckResult;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.applovin.impl.hy;
import com.applovin.impl.iy;
import com.applovin.impl.jy;
import com.applovin.impl.ky;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okio.Segment;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"InlinedApi"})
public final class zzuj {
    public static final /* synthetic */ int zza = 0;
    private static final Pattern zzb = null;

    @GuardedBy
    private static final HashMap zzc = null;

    static {
        zzb = Pattern.compile("^\\D?(\\d+)$");
        zzc = new HashMap();
    }

    @Nullable
    public static Pair zza(zzan r21) {
        String r1 = r21.zzk;
        if (r1 != null) goto L5;
    L4:
        return null;
    L5:
        String[] r2 = r1.split("\\.");
        int r13 = 3;
        int r3 = 2;
        if ("video/dolby-vision".equals(r21.zzn) == false) goto L107;
        String r0 = r21.zzk;
        if (r2.length >= 3) goto L12;
    L9:
        String r4 = String.valueOf(r0);
        String r5 = "Ignoring malformed Dolby Vision codec string: ";
    L10:
        String r6 = r5.concat(r4);
    L11:
        zzfk.zzf("MediaCodecUtil", r6);
        goto L4
    L12:
        Matcher r7 = zzb.matcher(r2[1]);
        if (r7.matches() == false) goto L9;
        String r8 = r7.group(1);
        if (r8 != null) goto L18;
    L17:
        Integer r9 = null;
    L55:
        if (r9 != null) goto L57;
        r4 = String.valueOf(r8);
        r5 = "Unknown Dolby Vision profile string: ";
        goto L10
    L57:
        String r10 = r2[2];
        if (r10 != null) goto L60;
    L59:
        Integer r11 = null;
    L104:
        if (r11 != null) goto L475;
        r4 = String.valueOf(r10);
        r5 = "Unknown Dolby Vision level string: ";
        goto L10
    L475:
        return new Pair(r9, r11);
    L60:
        int r12 = r10.hashCode();
        switch(r12) {
            case 1537: goto L102;
            case 1538: goto L99;
            case 1539: goto L96;
            case 1540: goto L93;
            case 1541: goto L90;
            case 1542: goto L87;
            case 1543: goto L84;
            case 1544: goto L81;
            case 1545: goto L78;
            default: goto L62;
        };
    L62:
        switch(r12) {
            case 1567: goto L75;
            case 1568: goto L72;
            case 1569: goto L68;
            case 1570: goto L65;
            default: goto L59;
        };
    L65:
        if (r10.equals("13") == false) goto L59;
        int r14 = 4096;
    L70:
        r11 = Integer.valueOf(r14);
        goto L104
    L68:
        if (r10.equals("12") == false) goto L59;
        r14 = 2048;
        goto L70
    L72:
        if (r10.equals("11") == false) goto L59;
        r11 = Integer.valueOf(Segment.SHARE_MINIMUM);
        goto L104
    L75:
        if (r10.equals("10") == false) goto L59;
        r11 = 512;
        goto L104
    L78:
        if (r10.equals("09") == false) goto L59;
        r11 = 256;
        goto L104
    L81:
        if (r10.equals("08") == false) goto L59;
        r11 = Integer.valueOf(TJ.FLAG_FORCESSE3);
        goto L104
    L84:
        if (r10.equals("07") == false) goto L59;
        r11 = 64;
        goto L104
    L87:
        if (r10.equals("06") == false) goto L59;
        r11 = 32;
        goto L104
    L90:
        if (r10.equals("05") == false) goto L59;
        r11 = 16;
        goto L104
    L93:
        if (r10.equals("04") == false) goto L59;
        r11 = 8;
        goto L104
    L96:
        if (r10.equals("03") == false) goto L59;
        r11 = 4;
        goto L104
    L99:
        if (r10.equals("02") == false) goto L59;
        r11 = 2;
        goto L104
    L102:
        if (r10.equals(HiAnalyticsConstant.KeyAndValue.NUMBER_01) == false) goto L59;
        r11 = 1;
        goto L104
    L18:
        int r15 = r8.hashCode();
        if (r15 == 1567) goto L53;
        switch(r15) {
            case 1536: goto L50;
            case 1537: goto L47;
            case 1538: goto L44;
            case 1539: goto L41;
            case 1540: goto L38;
            case 1541: goto L35;
            case 1542: goto L32;
            case 1543: goto L29;
            case 1544: goto L26;
            case 1545: goto L23;
            default: goto L17;
        };
    L23:
        if (r8.equals("09") == false) goto L17;
        r9 = 512;
        goto L55
    L26:
        if (r8.equals("08") == false) goto L17;
        r9 = 256;
        goto L55
    L29:
        if (r8.equals("07") == false) goto L17;
        r9 = Integer.valueOf(TJ.FLAG_FORCESSE3);
        goto L55
    L32:
        if (r8.equals("06") == false) goto L17;
        r9 = 64;
        goto L55
    L35:
        if (r8.equals("05") == false) goto L17;
        r9 = 32;
        goto L55
    L38:
        if (r8.equals("04") == false) goto L17;
        r9 = 16;
        goto L55
    L41:
        if (r8.equals("03") == false) goto L17;
        r9 = 8;
        goto L55
    L44:
        if (r8.equals("02") == false) goto L17;
        r9 = 4;
        goto L55
    L47:
        if (r8.equals(HiAnalyticsConstant.KeyAndValue.NUMBER_01) == false) goto L17;
        r9 = 2;
        goto L55
    L50:
        if (r8.equals("00") == false) goto L17;
        r9 = 1;
        goto L55
    L53:
        if (r8.equals("10") == false) goto L17;
        r9 = Integer.valueOf(Segment.SHARE_MINIMUM);
        goto L55
    L107:
        String r16 = r2[0];
        switch(r16.hashCode()) {
            case 3004662: goto L129;
            case 3006243: goto L126;
            case 3006244: goto L123;
            case 3199032: goto L120;
            case 3214780: goto L117;
            case 3356560: goto L114;
            case 3624515: goto L111;
            default: goto L131;
        };
    L131:
        byte r17 = -1;
    L133:
        switch(r17) {
            case 0: goto L403;
            case 1: goto L403;
            case 2: goto L349;
            case 3: goto L215;
            case 4: goto L215;
            case 5: goto L167;
            case 6: goto L135;
            default: goto L4;
        };
    L135:
        String r18 = r21.zzk;
        if (r2.length == 3) goto L470;
    L137:
        r4 = String.valueOf(r18);
        r5 = "Ignoring malformed MP4A codec string: ";
        goto L10
    L470:
        if ("audio/mp4a-latm".equals(zzcg.zzd(Integer.parseInt(r2[1], 16))) == false) goto L4;
        int r19 = Integer.parseInt(r2[2]);     // Catch: NumberFormatException -> L464
        if (r19 == 17) goto L163;
        if (r19 != 20) goto L144;
        r13 = 20;
    L164:
        if (r13 == (-1)) goto L4;
        Pair r20 = new Pair(Integer.valueOf(r13), 0);     // Catch: NumberFormatException -> L464
    L477:
        return r20;
    L144:
        if (r19 != 23) goto L146;
        r13 = 23;
        goto L164
    L146:
        if (r19 != 29) goto L148;
        r13 = 29;
        goto L164
    L148:
        if (r19 != 39) goto L150;
        r13 = 39;
        goto L164
    L150:
        if (r19 == 42) goto L158;
        switch(r19) {
            case 1: goto L157;
            case 2: goto L156;
            case 3: goto L164;
            case 4: goto L155;
            case 5: goto L154;
            case 6: goto L153;
            default: goto L152;
        };     // Catch: NumberFormatException -> L464
    L152:
        r13 = -1;
        goto L164
    L153:
        r13 = 6;
        goto L164
    L154:
        r13 = 5;
        goto L164
    L155:
        r13 = 4;
        goto L164
    L156:
        r13 = 2;
        goto L164
    L157:
        r13 = 1;
        goto L164
    L158:
        r13 = 42;
        goto L164
    L163:
        r13 = 17;
        goto L164
    L167:
        String r22 = r21.zzk;
        zzt r23 = r21.zzz;
        if (r2.length >= 4) goto L468;
    L169:
        r4 = String.valueOf(r22);
        r5 = "Ignoring malformed AV1 codec string: ";
        goto L10
    L468:
        int r24 = Integer.parseInt(r2[1]);     // Catch: NumberFormatException -> L465
        int r25 = Integer.parseInt(r2[2].substring(0, 2));     // Catch: NumberFormatException -> L465
        int r26 = Integer.parseInt(r2[3]);     // Catch: NumberFormatException -> L465
        if (r24 == 0) goto L173;
        StringBuilder r27 = new StringBuilder();
        r27.append("Unknown AV1 profile: ");
        r27.append(r24);
    L364:
        r6 = r27.toString();
        goto L11
    L173:
        if (r26 != 8) goto L175;
        int r28 = 1;
    L186:
        switch(r25) {
            case 0: goto L211;
            case 1: goto L210;
            case 2: goto L209;
            case 3: goto L208;
            case 4: goto L207;
            case 5: goto L206;
            case 6: goto L205;
            case 7: goto L204;
            case 8: goto L203;
            case 9: goto L202;
            case 10: goto L201;
            case 11: goto L200;
            case 12: goto L199;
            case 13: goto L198;
            case 14: goto L197;
            case 15: goto L196;
            case 16: goto L195;
            case 17: goto L194;
            case 18: goto L193;
            case 19: goto L192;
            case 20: goto L191;
            case 21: goto L190;
            case 22: goto L189;
            case 23: goto L188;
            default: goto L187;
        };
    L187:
        int r29 = -1;
    L212:
        if (r29 != (-1)) goto L476;
        r27 = new StringBuilder();
        String r30 = "Unknown AV1 level: ";
    L435:
        r27.append(r30);
        r27.append(r25);
        goto L364
    L476:
        return new Pair(Integer.valueOf(r28), Integer.valueOf(r29));
    L188:
        r29 = 8388608;
        goto L212
    L189:
        r29 = 4194304;
        goto L212
    L190:
        r29 = 2097152;
        goto L212
    L191:
        r29 = 1048576;
        goto L212
    L192:
        r29 = 524288;
        goto L212
    L193:
        r29 = 262144;
        goto L212
    L194:
        r29 = 131072;
        goto L212
    L195:
        r29 = 65536;
        goto L212
    L196:
        r29 = 32768;
        goto L212
    L197:
        r29 = 16384;
        goto L212
    L198:
        r29 = Segment.SIZE;
        goto L212
    L199:
        r29 = 4096;
        goto L212
    L200:
        r29 = 2048;
        goto L212
    L201:
        r29 = Segment.SHARE_MINIMUM;
        goto L212
    L202:
        r29 = 512;
        goto L212
    L203:
        r29 = 256;
        goto L212
    L204:
        r29 = TJ.FLAG_FORCESSE3;
        goto L212
    L205:
        r29 = 64;
        goto L212
    L206:
        r29 = 32;
        goto L212
    L207:
        r29 = 16;
        goto L212
    L208:
        r29 = 8;
        goto L212
    L209:
        r29 = 4;
        goto L212
    L210:
        r29 = 2;
        goto L212
    L211:
        r29 = 1;
        goto L212
    L175:
        if (r26 == 10) goto L177;
        r27 = new StringBuilder();
        r27.append("Unknown AV1 bit depth: ");
        r27.append(r26);
        goto L364
    L177:
        if (r23 != null) goto L179;
    L184:
        r28 = 2;
        goto L186
    L179:
        if (r23.zzg != null) goto L183;
        int r31 = r23.zzf;
        if (r31 == 7) goto L183;
        if (r31 != 6) goto L184;
    L183:
        r28 = 4096;
        goto L186
    L215:
        String r32 = r21.zzk;
        zzt r33 = r21.zzz;
        if (r2.length >= 4) goto L218;
    L217:
        r4 = String.valueOf(r32);
        r5 = "Ignoring malformed HEVC codec string: ";
        goto L10
    L218:
        Matcher r34 = zzb.matcher(r2[1]);
        if (r34.matches() == false) goto L217;
        String r35 = r34.group(1);
        if ("1".equals(r35) == false) goto L225;
        int r36 = 1;
    L231:
        String r37 = r2[3];
        if (r37 != null) goto L235;
    L233:
        Integer r38 = null;
    L344:
        if (r38 != null) goto L346;
        r4 = String.valueOf(r37);
        r5 = "Unknown HEVC level string: ";
        goto L10
    L346:
        r20 = new Pair(Integer.valueOf(r36), r38);
        goto L477
    L235:
        switch(r37.hashCode()) {
            case 70821: goto L313;
            case 70914: goto L310;
            case 70917: goto L307;
            case 71007: goto L304;
            case 71010: goto L301;
            case 74665: goto L298;
            case 74758: goto L295;
            case 74761: goto L292;
            case 74851: goto L289;
            case 74854: goto L286;
            case 2193639: goto L283;
            case 2193642: goto L280;
            case 2193732: goto L277;
            case 2193735: goto L274;
            case 2193738: goto L271;
            case 2193825: goto L268;
            case 2193828: goto L265;
            case 2193831: goto L262;
            case 2312803: goto L259;
            case 2312806: goto L256;
            case 2312896: goto L253;
            case 2312899: goto L250;
            case 2312902: goto L247;
            case 2312989: goto L244;
            case 2312992: goto L241;
            case 2312995: goto L238;
            default: goto L315;
        };
    L315:
        r13 = -1;
    L316:
        switch(r13) {
            case 0: goto L343;
            case 1: goto L342;
            case 2: goto L340;
            case 3: goto L339;
            case 4: goto L338;
            case 5: goto L337;
            case 6: goto L336;
            case 7: goto L335;
            case 8: goto L334;
            case 9: goto L333;
            case 10: goto L332;
            case 11: goto L331;
            case 12: goto L330;
            case 13: goto L341;
            case 14: goto L329;
            case 15: goto L328;
            case 16: goto L327;
            case 17: goto L326;
            case 18: goto L325;
            case 19: goto L324;
            case 20: goto L323;
            case 21: goto L322;
            case 22: goto L321;
            case 23: goto L320;
            case 24: goto L319;
            case 25: goto L318;
            default: goto L233;
        };
    L318:
        r3 = 33554432;
        goto L341
    L319:
        r3 = 8388608;
        goto L341
    L320:
        r3 = 2097152;
        goto L341
    L321:
        r3 = 524288;
        goto L341
    L322:
        r3 = 131072;
        goto L341
    L323:
        r3 = 32768;
        goto L341
    L324:
        r38 = Integer.valueOf(Segment.SIZE);
        goto L344
    L325:
        r38 = 2048;
        goto L344
    L326:
        r38 = 512;
        goto L344
    L327:
        r38 = Integer.valueOf(TJ.FLAG_FORCESSE3);
        goto L344
    L328:
        r38 = 32;
        goto L344
    L329:
        r38 = 8;
        goto L344
    L330:
        r3 = 16777216;
        goto L341
    L331:
        r3 = 4194304;
        goto L341
    L332:
        r3 = 1048576;
        goto L341
    L333:
        r3 = 262144;
        goto L341
    L334:
        r3 = 65536;
        goto L341
    L335:
        r3 = 16384;
        goto L341
    L336:
        r38 = 4096;
        goto L344
    L337:
        r38 = Integer.valueOf(Segment.SHARE_MINIMUM);
        goto L344
    L338:
        r38 = 256;
        goto L344
    L339:
        r38 = 64;
        goto L344
    L340:
        r3 = 16;
    L341:
        r38 = Integer.valueOf(r3);
        goto L344
    L342:
        r38 = 4;
        goto L344
    L343:
        r38 = 1;
        goto L344
    L238:
        if (r37.equals("L186") == false) goto L315;
        r13 = 12;
        goto L316
    L241:
        if (r37.equals("L183") == false) goto L315;
        r13 = 11;
        goto L316
    L244:
        if (r37.equals("L180") == false) goto L315;
        r13 = 10;
        goto L316
    L247:
        if (r37.equals("L156") == false) goto L315;
        r13 = 9;
        goto L316
    L250:
        if (r37.equals("L153") == false) goto L315;
        r13 = 8;
        goto L316
    L253:
        if (r37.equals("L150") == false) goto L315;
        r13 = 7;
        goto L316
    L256:
        if (r37.equals("L123") == false) goto L315;
        r13 = 6;
        goto L316
    L259:
        if (r37.equals("L120") == false) goto L315;
        r13 = 5;
        goto L316
    L262:
        if (r37.equals("H186") == false) goto L315;
        r13 = 25;
        goto L316
    L265:
        if (r37.equals("H183") == false) goto L315;
        r13 = 24;
        goto L316
    L268:
        if (r37.equals("H180") == false) goto L315;
        r13 = 23;
        goto L316
    L271:
        if (r37.equals("H156") == false) goto L315;
        r13 = 22;
        goto L316
    L274:
        if (r37.equals("H153") == false) goto L315;
        r13 = 21;
        goto L316
    L277:
        if (r37.equals("H150") == false) goto L315;
        r13 = 20;
        goto L316
    L280:
        if (r37.equals("H123") == false) goto L315;
        r13 = 19;
        goto L316
    L283:
        if (r37.equals("H120") == false) goto L315;
        r13 = 18;
        goto L316
    L286:
        if (r37.equals("L93") == false) goto L315;
        r13 = 4;
        goto L316
    L289:
        if (r37.equals("L90") == false) goto L315;
    L292:
        if (r37.equals("L63") == false) goto L315;
        r13 = 2;
        goto L316
    L295:
        if (r37.equals("L60") == false) goto L315;
        r13 = 1;
        goto L316
    L298:
        if (r37.equals("L30") == false) goto L315;
        r13 = 0;
        goto L316
    L301:
        if (r37.equals("H93") == false) goto L315;
        r13 = 17;
        goto L316
    L304:
        if (r37.equals("H90") == false) goto L315;
        r13 = 16;
        goto L316
    L307:
        if (r37.equals("H63") == false) goto L315;
        r13 = 15;
        goto L316
    L310:
        if (r37.equals("H60") == false) goto L315;
        r13 = 14;
        goto L316
    L313:
        if (r37.equals("H30") == false) goto L315;
        r13 = 13;
        goto L316
    L225:
        if ("2".equals(r35) == false) goto L348;
        if (r33 != null) goto L228;
    L230:
        r36 = 2;
        goto L231
    L228:
        if (r33.zzf != 6) goto L230;
        r36 = 4096;
        goto L231
    L348:
        r4 = String.valueOf(r35);
        r5 = "Unknown HEVC profile string: ";
        goto L10
    L349:
        String r39 = r21.zzk;
        if (r2.length >= 3) goto L473;
    L351:
        r4 = String.valueOf(r39);
        r5 = "Ignoring malformed VP9 codec string: ";
        goto L10
    L473:
        int r40 = Integer.parseInt(r2[1]);     // Catch: NumberFormatException -> L466
        int r41 = Integer.parseInt(r2[2]);     // Catch: NumberFormatException -> L466
        if (r40 == 0) goto L361;
        if (r40 == 1) goto L360;
        if (r40 == 2) goto L359;
        if (r40 == 3) goto L358;
        int r42 = -1;
    L362:
        if (r42 != (-1)) goto L366;
        r27 = new StringBuilder();
        r27.append("Unknown VP9 profile: ");
        r27.append(r40);
        goto L364
    L366:
        if (r41 != 10) goto L368;
        r3 = 1;
    L398:
        if (r3 != (-1)) goto L401;
        StringBuilder r43 = new StringBuilder();
        String r44 = "Unknown VP9 level: ";
    L400:
        r43.append(r44);
        r43.append(r41);
        r6 = r43.toString();
        goto L11
    L401:
        Pair r45 = new Pair(Integer.valueOf(r42), Integer.valueOf(r3));
    L478:
        return r45;
    L368:
        if (r41 == 11) goto L398;
        if (r41 != 20) goto L371;
        r3 = 4;
        goto L398
    L371:
        if (r41 != 21) goto L373;
        r3 = 8;
        goto L398
    L373:
        if (r41 != 30) goto L375;
        r3 = 16;
        goto L398
    L375:
        if (r41 != 31) goto L377;
        r3 = 32;
        goto L398
    L377:
        if (r41 != 40) goto L379;
        r3 = 64;
        goto L398
    L379:
        if (r41 != 41) goto L381;
        r3 = TJ.FLAG_FORCESSE3;
        goto L398
    L381:
        if (r41 != 50) goto L383;
        r3 = 256;
        goto L398
    L383:
        if (r41 == 51) goto L389;
        switch(r41) {
            case 60: goto L388;
            case 61: goto L387;
            case 62: goto L386;
            default: goto L385;
        };
    L385:
        r3 = -1;
        goto L398
    L386:
        r3 = Segment.SIZE;
        goto L398
    L387:
        r3 = 4096;
        goto L398
    L388:
        r3 = 2048;
        goto L398
    L389:
        r3 = 512;
        goto L398
    L358:
        r42 = 8;
        goto L362
    L359:
        r42 = 4;
        goto L362
    L360:
        r42 = 2;
        goto L362
    L361:
        r42 = 1;
        goto L362
    L403:
        String r46 = r21.zzk;
        int r47 = r2.length;
        if (r47 >= 2) goto L472;
    L405:
        r4 = String.valueOf(r46);
        r5 = "Ignoring malformed AVC codec string: ";
        goto L10
    L472:
        if (r2[1].length() != 6) goto L410;
        r25 = Integer.parseInt(r2[1].substring(0, 2), 16);     // Catch: NumberFormatException -> L467
        r41 = Integer.parseInt(r2[1].substring(4), 16);     // Catch: NumberFormatException -> L467
    L413:
        if (r25 != 66) goto L415;
        r3 = 1;
    L433:
        if (r3 != (-1)) goto L436;
        r27 = new StringBuilder();
        r30 = "Unknown AVC profile: ";
        goto L435
    L436:
        switch(r41) {
            case 10: goto L457;
            case 11: goto L456;
            case 12: goto L455;
            case 13: goto L454;
            default: goto L437;
        };
    L437:
        switch(r41) {
            case 20: goto L453;
            case 21: goto L452;
            case 22: goto L451;
            default: goto L438;
        };
    L438:
        switch(r41) {
            case 30: goto L450;
            case 31: goto L449;
            case 32: goto L448;
            default: goto L439;
        };
    L439:
        switch(r41) {
            case 40: goto L447;
            case 41: goto L446;
            case 42: goto L445;
            default: goto L440;
        };
    L440:
        switch(r41) {
            case 50: goto L444;
            case 51: goto L443;
            case 52: goto L442;
            default: goto L441;
        };
    L441:
        int r48 = -1;
    L458:
        if (r48 != (-1)) goto L460;
        r43 = new StringBuilder();
        r44 = "Unknown AVC level: ";
        goto L400
    L460:
        r45 = new Pair(Integer.valueOf(r3), Integer.valueOf(r48));
        goto L478
    L442:
        r48 = 65536;
        goto L458
    L443:
        r48 = 32768;
        goto L458
    L444:
        r48 = 16384;
        goto L458
    L445:
        r48 = Segment.SIZE;
        goto L458
    L446:
        r48 = 4096;
        goto L458
    L447:
        r48 = 2048;
        goto L458
    L448:
        r48 = Segment.SHARE_MINIMUM;
        goto L458
    L449:
        r48 = 512;
        goto L458
    L450:
        r48 = 256;
        goto L458
    L451:
        r48 = TJ.FLAG_FORCESSE3;
        goto L458
    L452:
        r48 = 64;
        goto L458
    L453:
        r48 = 32;
        goto L458
    L454:
        r48 = 16;
        goto L458
    L455:
        r48 = 8;
        goto L458
    L456:
        r48 = 4;
        goto L458
    L457:
        r48 = 1;
        goto L458
    L415:
        if (r25 == 77) goto L433;
        if (r25 != 88) goto L419;
        r3 = 4;
        goto L433
    L419:
        if (r25 != 100) goto L421;
        r3 = 8;
        goto L433
    L421:
        if (r25 != 110) goto L423;
        r3 = 16;
        goto L433
    L423:
        if (r25 != 122) goto L425;
        r3 = 32;
        goto L433
    L425:
        if (r25 == 244) goto L427;
        r3 = -1;
        goto L433
    L427:
        r3 = 64;
        goto L433
    L410:
        if (r47 < 3) goto L461;
        r25 = Integer.parseInt(r2[1]);     // Catch: NumberFormatException -> L467
        r41 = Integer.parseInt(r2[2]);     // Catch: NumberFormatException -> L467
        goto L413
    L461:
        zzfk.zzf("MediaCodecUtil", "Ignoring malformed AVC codec string: " + r46);     // Catch: NumberFormatException -> L467
        goto L4
    L111:
        if (r16.equals("vp09") == false) goto L131;
        r17 = 2;
        goto L133
    L114:
        if (r16.equals("mp4a") == false) goto L131;
        r17 = 6;
        goto L133
    L117:
        if (r16.equals("hvc1") == false) goto L131;
        r17 = 4;
        goto L133
    L120:
        if (r16.equals("hev1") == false) goto L131;
        r17 = 3;
        goto L133
    L123:
        if (r16.equals("avc2") == false) goto L131;
        r17 = 1;
        goto L133
    L126:
        if (r16.equals("avc1") == false) goto L131;
        r17 = 0;
        goto L133
    L129:
        if (r16.equals("av01") == false) goto L131;
        r17 = 5;
        goto L133
    }

    @Nullable
    public static zztp zzb() throws zzud {
        List r0 = zze("audio/raw", false, false);
        if (r0.isEmpty() == false) goto L7;
        return null;
    L7:
        return (zztp) r0.get(0);
    }

    @Nullable
    public static String zzc(zzan r2) {
        if ("audio/eac3-joc".equals(r2.zzn) == false) goto L7;
        return "audio/eac3";
    L7:
        if ("video/dolby-vision".equals(r2.zzn) == false) goto L21;
        Pair r3 = zza(r2);
        if (r3 == null) goto L24;
        int r4 = ((Integer) r3.first).intValue();
        if (r4 != 16) goto L13;
        return "video/hevc";
    L13:
        if (r4 != 256) goto L16;
        return "video/hevc";
    L16:
        if (r4 != 512) goto L25;
        return "video/avc";
    L25:
        return null;
    L24:
        return null;
    L21:
        return null;
    }

    public static List zzd(zztx r0, zzan r1, boolean r2, boolean r3) throws zzud {
        String r4 = zzc(r1);
        if (r4 != null) goto L7;
        return zzgbc.zzm();
    L7:
        return zze(r4, r2, r3);
    }

    public static synchronized List zze(String r13, boolean r14, boolean r15) throws zzud {
        monitor-enter(zzuj.class);
        zzub r1 = new zzub(r13, r14, r15);     // Catch: Throwable -> L39
        HashMap r2 = zzc;     // Catch: Throwable -> L39
        List r3 = (List) r2.get(r1);     // Catch: Throwable -> L39
        if (r3 == null) goto L8;
        monitor-exit(zzuj.class);
        return r3;
    L8:
        int r4 = zzgd.zza;     // Catch: Throwable -> L39
        ArrayList r16 = zzh(r1, new zzuh(r14, r15));     // Catch: Throwable -> L39
        if (r14 == false) goto L18;
        if (r16.isEmpty() == false) goto L18;
        if (zzgd.zza > 23) goto L18;
        r16 = zzh(r1, new zzug(null));     // Catch: Throwable -> L39
        if (r16.isEmpty() == true) goto L18;
        zzfk.zzf("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + r13 + ". Assuming: " + ((zztp) r16.get(0)).zza);     // Catch: Throwable -> L39
    L18:
        if ("audio/raw".equals(r13) == false) goto L30;
        if (zzgd.zza < 26) goto L22;
    L28:
        zzi(r16, new zztz());     // Catch: Throwable -> L39
        goto L30
    L22:
        if (zzgd.zzb.equals("R9") == false) goto L28;
        if (r16.size() != 1) goto L28;
        if (((zztp) r16.get(0)).zza.equals("OMX.MTK.AUDIO.DECODER.RAW") == false) goto L28;
        r16.add(zztp.zzc("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));     // Catch: Throwable -> L39
    L30:
        if (zzgd.zza < 32) goto L32;
    L36:
        zzgbc r17 = zzgbc.zzk(r16);     // Catch: Throwable -> L39
        r2.put(r1, r17);     // Catch: Throwable -> L39
        monitor-exit(zzuj.class);
        return r17;
    L32:
        if (r16.size() <= 1) goto L36;
        if ("OMX.qti.audio.decoder.flac".equals(((zztp) r16.get(0)).zza) == false) goto L36;
        r16.add((zztp) r16.remove(0));     // Catch: Throwable -> L39
    L39:
        th = move-exception;
        throw th;
    }

    @RequiresNonNull
    public static List zzf(zztx r1, zzan r2, boolean r3, boolean r4) throws zzud {
        List r0 = zze(r2.zzn, r3, r4);
        List r5 = zzd(r1, r2, r3, r4);
        zzgaz r6 = new zzgaz();
        r6.zzh(r0);
        r6.zzh(r5);
        return r6.zzi();
    }

    @CheckResult
    public static List zzg(List r1, final zzan r2) {
        ArrayList r0 = new ArrayList(r1);
        zzi(r0, new zzua(r2));
        return r0;
    }

    private static ArrayList zzh(zzub r23, zzue r24) throws zzud {
        zzub r1 = r23;
        ArrayList r6 = new ArrayList();     // Catch: Exception -> L147
        String r15 = r1.zza;     // Catch: Exception -> L147
        int r14 = r24.zza();     // Catch: Exception -> L147
        boolean r16 = r24.zze();     // Catch: Exception -> L147
        int r13 = 0;
    L4:
        if (r13 >= r14) goto L146;
        MediaCodecInfo r0 = r24.zzb(r13);     // Catch: Exception -> L147
        int r7 = zzgd.zza;     // Catch: Exception -> L147
        if (r7 >= 29) goto L8;
    L10:
        String r12 = r0.getName();     // Catch: Exception -> L147
        if (r0.isEncoder() == false) goto L13;
    L9:
        int r18 = r13;
        int r20 = r14;
        String r2 = r15;
    L145:
        r13 = r18 + 1;
        r1 = r23;
        r15 = r2;
        r14 = r20;
        goto L4
    L13:
        if (r16 == true) goto L17;
        if (r12.endsWith(".secure") == true) goto L9;
    L17:
        if (r7 >= 24) goto L41;
        if ("OMX.SEC.aac.dec".equals(r12) == true) goto L23;
        if ("OMX.Exynos.AAC.Decoder".equals(r12) == false) goto L41;
    L23:
        if ("samsung".equals(zzgd.zzc) == false) goto L41;
        String r10 = zzgd.zzb;     // Catch: Exception -> L147
        if (r10.startsWith("zeroflte") == true) goto L9;
        if (r10.startsWith("zerolte") == true) goto L9;
        if (r10.startsWith("zenlte") == true) goto L9;
        if ("SC-05G".equals(r10) == true) goto L9;
        if ("marinelteatt".equals(r10) == true) goto L9;
        if ("404SC".equals(r10) == true) goto L9;
        if ("SC-04G".equals(r10) == true) goto L9;
        if ("SCV31".equals(r10) == true) goto L9;
    L41:
        if (r7 <= 23) goto L43;
    L46:
        String[] r8 = r0.getSupportedTypes();     // Catch: Exception -> L147
        int r11 = r8.length;     // Catch: Exception -> L147
        int r17 = 0;
    L47:
        if (r17 >= r11) goto L53;
        String r5 = r8[r17];     // Catch: Exception -> L147
        if (r5.equalsIgnoreCase(r15) == true) goto L79;
        r17 = r17 + 1;     // Catch: Exception -> L147
    L79:
        if (r5 == null) goto L9;
        MediaCodecInfo.CodecCapabilities r19 = r0.getCapabilitiesForType(r5);     // Catch: Exception -> L135
        boolean r9 = r24.zzd("tunneled-playback", r5, r19);     // Catch: Exception -> L135
        boolean r110 = r24.zzc("tunneled-playback", r5, r19);     // Catch: Exception -> L135
        if (r1.zzc == true) goto L84;
        if (r110 == true) goto L9;
    L86:
        boolean r21 = r24.zzd("secure-playback", r5, r19);     // Catch: Exception -> L135
        boolean r22 = r24.zzc("secure-playback", r5, r19);     // Catch: Exception -> L135
        if (r1.zzb == true) goto L90;
        if (r22 == true) goto L9;
    L92:
        int r25 = zzgd.zza;     // Catch: Exception -> L135
        if (r25 < 29) goto L96;
        boolean r111 = hy.a(r0);     // Catch: Exception -> L135
    L99:
        boolean r26 = zzj(r0, r15);     // Catch: Exception -> L135
        if (r25 < 29) goto L102;
        boolean r3 = ky.a(r0);     // Catch: Exception -> L135
    L110:
        if (r16 == true) goto L112;
    L113:
        if (r16 == false) goto L150;
    L122:
        String r27 = r12;
        r18 = r13;
        r20 = r14;
        r2 = r15;
        if (r16 == true) goto L145;
        if (r21 == false) goto L145;
        StringBuilder r28 = new StringBuilder();     // Catch: Exception -> L118
        r28.append(r27);     // Catch: Exception -> L133
        r28.append(".secure");     // Catch: Exception -> L133
        String r4 = r27;
        r6.add(zztp.zzc(r28.toString(), r2, r5, r19, r111, r26, r3, false, true));     // Catch: Exception -> L131
    L131:
        e = e;
    L139:
        if (zzgd.zza > 23) goto L143;
        if (r6.isEmpty() == true) goto L143;
        zzfk.zzc("MediaCodecUtil", "Skipping codec " + r4 + " (failed to query capabilities)");     // Catch: Exception -> L147
    L143:
        zzfk.zzc("MediaCodecUtil", "Failed to query codec " + r4 + " (" + r5 + ")");     // Catch: Exception -> L147
        throw e;     // Catch: Exception -> L147
    L133:
        e = e;
        r4 = r27;
    L118:
        e = e;
        r4 = r27;
        goto L139
    L150:
        if (r1.zzb == true) goto L122;
    L116:
        r27 = r12;
        r18 = r13;
        r20 = r14;
        r2 = r15;
        r6.add(zztp.zzc(r12, r15, r5, r19, r111, r26, r3, false, false));     // Catch: Exception -> L118
    L120:
        e = e;
        r18 = r13;
        r20 = r14;
        r2 = r15;
        r4 = r12;
        goto L139
    L112:
        if (r1.zzb == r21) goto L116;
    L102:
        String r29 = zzfxm.zza(r0.getName());     // Catch: Exception -> L135
        if (r29.startsWith("omx.google.") == false) goto L105;
    L109:
        r3 = false;
        goto L110
    L105:
        if (r29.startsWith("c2.android.") == true) goto L109;
        if (r29.startsWith("c2.google.") == true) goto L109;
        r3 = true;
        goto L110
    L96:
        if (zzj(r0, r15) == true) goto L98;
        r111 = true;
        goto L99
    L98:
        r111 = false;
        goto L99
    L90:
        if (r21 == false) goto L9;
        r21 = true;
        goto L92
    L84:
        if (r9 == true) goto L86;
    L135:
        e = e;
        r4 = r12;
        r18 = r13;
        r20 = r14;
        r2 = r15;
        goto L139
    L53:
        if (r15.equals("video/dolby-vision") == false) goto L63;
        if ("OMX.MS.HEVCDV.Decoder".equals(r12) == false) goto L58;
        r5 = "video/hevcdv";
        goto L79
    L58:
        if ("OMX.RTK.video.decoder".equals(r12) == false) goto L60;
    L61:
        r5 = "video/dv_hevc";
        goto L79
    L60:
        if ("OMX.realtek.video.decoder.tunneled".equals(r12) == true) goto L61;
    L78:
        r5 = null;
        goto L79
    L63:
        if (r15.equals("audio/alac") == false) goto L68;
        if ("OMX.lge.alac.decoder".equals(r12) == false) goto L68;
        r5 = "audio/x-lg-alac";
    L68:
        if (r15.equals("audio/flac") == false) goto L73;
        if ("OMX.lge.flac.decoder".equals(r12) == false) goto L73;
        r5 = "audio/x-lg-flac";
    L73:
        if (r15.equals("audio/ac3") == false) goto L78;
        if ("OMX.lge.ac3.decoder".equals(r12) == false) goto L78;
        r5 = "audio/lg-ac3";
        goto L79
    L43:
        if ("audio/eac3-joc".equals(r15) == false) goto L46;
        if ("OMX.MTK.AUDIO.DECODER.DSPAC3".equals(r12) == true) goto L9;
    L8:
        if (iy.a(r0) == false) goto L10;
    L146:
        return r6;
    L147:
        e = move-exception;
        throw new zzud(e, null);
    }

    private static void zzi(List r1, final zzui r2) {
        Collections.sort(r1, new zzty(r2));
    }

    private static boolean zzj(MediaCodecInfo r2, String r3) {
        if (zzgd.zza < 29) goto L7;
        return jy.a(r2);
    L7:
        if (zzcg.zzg(r3) == false) goto L9;
        return true;
    L9:
        String r4 = zzfxm.zza(r2.getName());
        if (r4.startsWith("arc.") == false) goto L13;
        return false;
    L13:
        if (r4.startsWith("omx.google.") == false) goto L15;
        return true;
    L15:
        if (r4.startsWith("omx.ffmpeg.") == false) goto L17;
        return true;
    L17:
        if (r4.startsWith("omx.sec.") == false) goto L21;
        if (r4.contains(".sw.") == false) goto L21;
        return true;
    L21:
        if (r4.equals("omx.qcom.video.decoder.hevcswvdec") == false) goto L23;
        return true;
    L23:
        if (r4.startsWith("c2.android.") == false) goto L25;
        return true;
    L25:
        if (r4.startsWith("c2.google.") == false) goto L27;
        return true;
    L27:
        if (r4.startsWith("omx.") == false) goto L29;
        return false;
    L29:
        if (r4.startsWith("c2.") == false) goto L40;
        return false;
    L40:
        return true;
    }
}
