package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbb {
    public static zzap zza(String r21, zzae r22, zzg r23, List r24) {
        switch(r21.hashCode()) {
            case -1776922004: goto L63;
            case -1354795244: goto L61;
            case -1274492040: goto L58;
            case -934873754: goto L54;
            case -895859076: goto L51;
            case -678635926: goto L48;
            case -467511597: goto L45;
            case -277637751: goto L42;
            case 107868: goto L39;
            case 111185: goto L36;
            case 3267882: goto L33;
            case 3452698: goto L30;
            case 3536116: goto L27;
            case 3536286: goto L24;
            case 96891675: goto L21;
            case 109407362: goto L18;
            case 109526418: goto L15;
            case 965561430: goto L12;
            case 1099846370: goto L9;
            case 1943291465: goto L6;
            default: goto L4;
        };
    L4:
        String r4 = "toString";
    L66:
        byte r0 = -1;
    L67:
        double r1 = 0.0d;
        switch(r0) {
            case 0: goto L315;
            case 1: goto L304;
            case 2: goto L291;
            case 3: goto L281;
            case 4: goto L259;
            case 5: goto L244;
            case 6: goto L219;
            case 7: goto L210;
            case 8: goto L205;
            case 9: goto L198;
            case 10: goto L196;
            case 11: goto L194;
            case 12: goto L180;
            case 13: goto L175;
            case 14: goto L157;
            case 15: goto L141;
            case 16: goto L125;
            case 17: goto L95;
            case 18: goto L92;
            case 19: goto L72;
            default: goto L70;
        };
    L92:
        zzh.zzh(r4, 0, r24);
        return new zzat(r22.zzj(","));
    L125:
        zzh.zzj("sort", 1, r24);
        if (r22.zzc() < 2) goto L140;
        List r2 = r22.zzm();
        if (r24.isEmpty() == true) goto L135;
        zzap r3 = r23.zzb((zzap) r24.get(0));
        if ((r3 instanceof zzai) == false) goto L134;
        zzai r5 = (zzai) r3;
    L136:
        Collections.sort(r2, new zzba(r5, r23));
        r22.zzn();
        Iterator r6 = r2.iterator();
        int r7 = 0;
    L138:
        if (r6.hasNext() == false) goto L140;
        r22.zzq(r7, (zzap) r6.next());
        r7 = r7 + 1;
        goto L138
    L134:
        throw new IllegalArgumentException("Comparator should be a method");
    L135:
        r5 = null;
    L140:
        return r22;
    L141:
        zzh.zzh("some", 1, r24);
        zzap r8 = r23.zzb((zzap) r24.get(0));
        if ((r8 instanceof zzai) == false) goto L156;
        if (r22.zzc() == 0) goto L390;
        zzai r9 = (zzai) r8;
        Iterator r10 = r22.zzk();
    L148:
        if (r10.hasNext() == false) goto L390;
        int r11 = ((Integer) r10.next()).intValue();
        if (r22.zzs(r11) == false) goto L148;
        if (r9.zza(r23, Arrays.asList(new zzap[]{r22.zze(r11), new zzah(Double.valueOf(r11)), r22})).zzg().booleanValue() == false) goto L148;
        return zzap.zzk;
    L390:
        return zzap.zzl;
    L156:
        throw new IllegalArgumentException("Callback should be a method");
    L157:
        zzh.zzj("slice", 2, r24);
        if (r24.isEmpty() == true) goto L174;
        double r12 = r22.zzc();
        double r13 = zzh.zza(r23.zzb((zzap) r24.get(0)).zzh().doubleValue());
        if (r13 >= 0.0d) goto L163;
        double r14 = Math.max(r13 + r12, 0.0d);
    L165:
        if (r24.size() != 2) goto L170;
        double r15 = zzh.zza(r23.zzb((zzap) r24.get(1)).zzh().doubleValue());
        if (r15 >= 0.0d) goto L169;
        r12 = Math.max(r12 + r15, 0.0d);
        goto L170
    L169:
        r12 = Math.min(r12, r15);
    L170:
        zzae r16 = new zzae();
        int r17 = (int) r14;
    L172:
        if (r17 >= r12) goto L391;
        r16.zzq(r16.zzc(), r22.zze(r17));
        r17 = r17 + 1;
        goto L172
    L391:
        return r16;
    L163:
        r14 = Math.min(r13, r12);
        goto L165
    L174:
        return r22.zzd();
    L175:
        zzh.zzh("shift", 0, r24);
        if (r22.zzc() == 0) goto L392;
        zzap r18 = r22.zze(0);
        r22.zzp(0);
        return r18;
    L392:
        return zzap.zzf;
    L180:
        zzh.zzh("reverse", 0, r24);
        int r19 = r22.zzc();
        if (r19 == 0) goto L192;
        int r20 = 0;
    L184:
        if (r20 >= (r19 / 2)) goto L192;
        if (r22.zzs(r20) == false) goto L191;
        zzap r25 = r22.zze(r20);
        r22.zzq(r20, null);
        int r26 = (r19 - 1) - r20;
        if (r22.zzs(r26) == false) goto L190;
        r22.zzq(r20, r22.zze(r26));
    L190:
        r22.zzq(r26, r25);
    L191:
        r20 = r20 + 1;
    L192:
        return r22;
    L205:
        zzh.zzh("pop", 0, r24);
        int r27 = r22.zzc();
        if (r27 == 0) goto L393;
        int r28 = r27 - 1;
        zzap r29 = r22.zze(r28);
        r22.zzp(r28);
        return r29;
    L393:
        return zzap.zzf;
    L210:
        zzh.zzh("map", 1, r24);
        zzap r30 = r23.zzb((zzap) r24.get(0));
        if ((r30 instanceof zzao) == false) goto L218;
        if (r22.zzc() != 0) goto L216;
        return new zzae();
    L216:
        return zzb(r22, r23, (zzao) r30, null, null);
    L218:
        throw new IllegalArgumentException("Callback should be a method");
    L219:
        zzh.zzj("lastIndexOf", 2, r24);
        zzap r31 = zzap.zzf;
        if (r24.isEmpty() == true) goto L222;
        r31 = r23.zzb((zzap) r24.get(0));
    L222:
        double r32 = r22.zzc() - 1;
        if (r24.size() <= 1) goto L232;
        zzap r33 = r23.zzb((zzap) r24.get(1));
        if (Double.isNaN(r33.zzh().doubleValue()) == false) goto L227;
        r32 = r22.zzc() - 1;
    L229:
        if (r32 >= 0.0d) goto L232;
        r32 = r32 + ((double) r22.zzc());
        goto L232
    L227:
        r32 = zzh.zza(r33.zzh().doubleValue());
    L232:
        if (r32 < 0.0d) goto L395;
        int r34 = (int) Math.min(r22.zzc(), r32);
    L235:
        if (r34 < 0) goto L243;
        if (r22.zzs(r34) == false) goto L241;
        if (zzh.zzl(r22.zze(r34), r31) == false) goto L241;
        return new zzah(Double.valueOf(r34));
    L241:
        r34 = r34 - 1;
        goto L235
    L243:
        return new zzah(Double.valueOf(-1.0d));
    L395:
        return new zzah(Double.valueOf(-1.0d));
    L244:
        zzh.zzj("join", 1, r24);
        if (r22.zzc() != 0) goto L248;
        return zzap.zzm;
    L248:
        if (r24.isEmpty() == true) goto L256;
        zzap r35 = r23.zzb((zzap) r24.get(0));
        if ((r35 instanceof zzan) == false) goto L252;
    L255:
        String r36 = "";
    L258:
        return new zzat(r22.zzj(r36));
    L252:
        if ((r35 instanceof zzau) == true) goto L255;
        r36 = r35.zzi();
        goto L258
    L256:
        r36 = ",";
        goto L258
    L259:
        zzh.zzj("indexOf", 2, r24);
        zzap r37 = zzap.zzf;
        if (r24.isEmpty() == true) goto L263;
        r37 = r23.zzb((zzap) r24.get(0));
    L263:
        if (r24.size() <= 1) goto L271;
        double r38 = zzh.zza(r23.zzb((zzap) r24.get(1)).zzh().doubleValue());
        if (r38 < r22.zzc()) goto L268;
        return new zzah(Double.valueOf(-1.0d));
    L268:
        if (r38 >= 0.0d) goto L270;
        r1 = ((double) r22.zzc()) + r38;
        goto L271
    L270:
        r1 = r38;
    L271:
        Iterator r39 = r22.zzk();
    L273:
        if (r39.hasNext() == false) goto L280;
        int r40 = ((Integer) r39.next()).intValue();
        double r41 = r40;
        if (r41 < r1) goto L273;
        if (zzh.zzl(r22.zze(r40), r37) == false) goto L273;
        return new zzah(Double.valueOf(r41));
    L280:
        return new zzah(Double.valueOf(-1.0d));
    L281:
        zzh.zzh("forEach", 1, r24);
        zzap r42 = r23.zzb((zzap) r24.get(0));
        if ((r42 instanceof zzao) == false) goto L290;
        if (r22.zzb() == 0) goto L288;
        zzb(r22, r23, (zzao) r42, null, null);
    L288:
        return zzap.zzf;
    L290:
        throw new IllegalArgumentException("Callback should be a method");
    L291:
        zzh.zzh("filter", 1, r24);
        zzap r43 = r23.zzb((zzap) r24.get(0));
        if ((r43 instanceof zzao) == false) goto L303;
        if (r22.zzb() == 0) goto L400;
        zzap r44 = r22.zzd();
        zzae r45 = zzb(r22, r23, (zzao) r43, null, Boolean.TRUE);
        zzae r46 = new zzae();
        Iterator r47 = r45.zzk();
    L298:
        if (r47.hasNext() == false) goto L301;
        r46.zzq(r46.zzc(), ((zzae) r44).zze(((Integer) r47.next()).intValue()));
        goto L298
    L301:
        return r46;
    L400:
        return new zzae();
    L303:
        throw new IllegalArgumentException("Callback should be a method");
    L304:
        zzh.zzh("every", 1, r24);
        zzap r48 = r23.zzb((zzap) r24.get(0));
        if ((r48 instanceof zzao) == false) goto L314;
        if (r22.zzc() != 0) goto L310;
    L401:
        return zzap.zzk;
    L310:
        if (zzb(r22, r23, (zzao) r48, Boolean.FALSE, Boolean.TRUE).zzc() == r22.zzc()) goto L401;
        return zzap.zzl;
    L314:
        throw new IllegalArgumentException("Callback should be a method");
    L315:
        zzap r49 = r22.zzd();
        if (r24.isEmpty() == true) goto L331;
        Iterator r50 = r24.iterator();
    L319:
        if (r50.hasNext() == false) goto L331;
        zzap r51 = r23.zzb((zzap) r50.next());
        if ((r51 instanceof zzag) == true) goto L330;
        zzae r52 = (zzae) r49;
        int r53 = r52.zzc();
        if ((r51 instanceof zzae) == true) goto L324;
        r52.zzq(r53, r51);
        goto L319
    L324:
        zzae r54 = (zzae) r51;
        Iterator r55 = r54.zzk();
    L326:
        if (r55.hasNext() == false) goto L319;
        Integer r56 = (Integer) r55.next();
        r52.zzq(r56.intValue() + r53, r54.zze(r56.intValue()));
        goto L326
    L330:
        throw new IllegalStateException("Failed evaluation of arguments");
    L331:
        return r49;
    L70:
        throw new IllegalArgumentException("Command not supported");
    L72:
        if (r24.isEmpty() == true) goto L91;
        zzae r57 = new zzae();
        Iterator r58 = r24.iterator();
    L75:
        if (r58.hasNext() == false) goto L81;
        zzap r59 = r23.zzb((zzap) r58.next());
        if ((r59 instanceof zzag) == true) goto L80;
        r57.zzq(r57.zzc(), r59);
        goto L75
    L80:
        throw new IllegalStateException("Argument evaluation failed");
    L81:
        int r60 = r57.zzc();
        Iterator r61 = r22.zzk();
    L83:
        if (r61.hasNext() == false) goto L85;
        Integer r62 = (Integer) r61.next();
        r57.zzq(r62.intValue() + r60, r22.zze(r62.intValue()));
        goto L83
    L85:
        r22.zzn();
        Iterator r63 = r57.zzk();
    L87:
        if (r63.hasNext() == false) goto L91;
        Integer r64 = (Integer) r63.next();
        r22.zzq(r64.intValue(), r57.zze(r64.intValue()));
    L91:
        return new zzah(Double.valueOf(r22.zzc()));
    L95:
        if (r24.isEmpty() == true) goto L389;
        int r65 = (int) zzh.zza(r23.zzb((zzap) r24.get(0)).zzh().doubleValue());
        if (r65 >= 0) goto L101;
        r65 = Math.max(0, r65 + r22.zzc());
    L103:
        int r66 = r22.zzc();
        zzae r67 = new zzae();
        if (r24.size() <= 1) goto L121;
        int r68 = Math.max(0, (int) zzh.zza(r23.zzb((zzap) r24.get(1)).zzh().doubleValue()));
        if (r68 <= 0) goto L112;
        int r69 = r65;
    L109:
        if (r69 >= Math.min(r66, r65 + r68)) goto L112;
        r67.zzq(r67.zzc(), r22.zze(r65));
        r22.zzp(r65);
        r69 = r69 + 1;
    L112:
        if (r24.size() <= 2) goto L124;
        int r70 = 2;
    L115:
        if (r70 >= r24.size()) goto L124;
        zzap r71 = r23.zzb((zzap) r24.get(r70));
        if ((r71 instanceof zzag) == true) goto L120;
        r22.zzo((r65 + r70) - 2, r71);
        r70 = r70 + 1;
        goto L115
    L120:
        throw new IllegalArgumentException("Failed to parse elements to add");
    L124:
        return r67;
    L121:
        if (r65 >= r66) goto L124;
        r67.zzq(r67.zzc(), r22.zze(r65));
        r22.zzq(r65, null);
        r65 = r65 + 1;
        goto L121
    L101:
        if (r65 <= r22.zzc()) goto L103;
        r65 = r22.zzc();
        goto L103
    L389:
        return new zzae();
    L194:
        return zzc(r22, r23, r24, false);
    L196:
        return zzc(r22, r23, r24, true);
    L198:
        if (r24.isEmpty() == true) goto L204;
        Iterator r72 = r24.iterator();
    L201:
        if (r72.hasNext() == false) goto L204;
        r22.zzq(r22.zzc(), r23.zzb((zzap) r72.next()));
    L204:
        return new zzah(Double.valueOf(r22.zzc()));
    L63:
        r4 = "toString";
        if (r21.equals(r4) == false) goto L66;
        r0 = 18;
        goto L67
    L6:
        if (r21.equals("indexOf") == false) goto L370;
        r0 = 4;
    L56:
        r4 = "toString";
        goto L67
    L370:
        r4 = "toString";
        goto L66
    L9:
        if (r21.equals("reverse") == false) goto L371;
        r0 = 12;
        goto L56
    L371:
        r4 = "toString";
        goto L66
    L12:
        if (r21.equals("reduceRight") == false) goto L372;
        r0 = 11;
        goto L56
    L372:
        r4 = "toString";
        goto L66
    L15:
        if (r21.equals("slice") == false) goto L373;
        r0 = 14;
        goto L56
    L373:
        r4 = "toString";
        goto L66
    L18:
        if (r21.equals("shift") == false) goto L374;
        r0 = 13;
        goto L56
    L374:
        r4 = "toString";
        goto L66
    L21:
        if (r21.equals("every") == false) goto L375;
        r4 = "toString";
        r0 = 1;
        goto L67
    L375:
        r4 = "toString";
        goto L66
    L24:
        if (r21.equals("sort") == false) goto L376;
        r0 = 16;
        goto L56
    L376:
        r4 = "toString";
        goto L66
    L27:
        if (r21.equals("some") == false) goto L377;
        r0 = 15;
        goto L56
    L377:
        r4 = "toString";
        goto L66
    L30:
        if (r21.equals("push") == false) goto L378;
        r0 = 9;
        goto L56
    L378:
        r4 = "toString";
        goto L66
    L33:
        if (r21.equals("join") == false) goto L379;
        r0 = 5;
        goto L56
    L379:
        r4 = "toString";
        goto L66
    L36:
        if (r21.equals("pop") == false) goto L380;
        r0 = 8;
        goto L56
    L380:
        r4 = "toString";
        goto L66
    L39:
        if (r21.equals("map") == false) goto L381;
        r0 = 7;
        goto L56
    L381:
        r4 = "toString";
        goto L66
    L42:
        if (r21.equals("unshift") == false) goto L382;
        r0 = 19;
        goto L56
    L382:
        r4 = "toString";
        goto L66
    L45:
        if (r21.equals("lastIndexOf") == false) goto L383;
        r0 = 6;
        goto L56
    L383:
        r4 = "toString";
        goto L66
    L48:
        if (r21.equals("forEach") == false) goto L384;
        r0 = 3;
        goto L56
    L384:
        r4 = "toString";
        goto L66
    L51:
        if (r21.equals("splice") == false) goto L385;
        r0 = 17;
        goto L56
    L385:
        r4 = "toString";
        goto L66
    L54:
        if (r21.equals("reduce") == false) goto L386;
        r0 = 10;
        goto L56
    L386:
        r4 = "toString";
        goto L66
    L58:
        if (r21.equals("filter") == false) goto L387;
        r4 = "toString";
        r0 = 2;
        goto L67
    L387:
        r4 = "toString";
        goto L66
    L61:
        if (r21.equals("concat") == false) goto L388;
        r4 = "toString";
        r0 = 0;
        goto L67
    L388:
        r4 = "toString";
        goto L66
    }

    private static zzae zzb(zzae r7, zzg r8, zzai r9, Boolean r10, Boolean r11) {
        zzae r0 = new zzae();
        Iterator r1 = r7.zzk();
    L4:
        if (r1.hasNext() == false) goto L14;
        int r2 = ((Integer) r1.next()).intValue();
        if (r7.zzs(r2) == false) goto L4;
        zzap r3 = r9.zza(r8, Arrays.asList(new zzap[]{r7.zze(r2), new zzah(Double.valueOf(r2)), r7}));
        if (r3.zzg().equals(r10) == true) goto L9;
        if (r11 == null) goto L13;
        if (r3.zzg().equals(r11) == false) goto L4;
    L13:
        r0.zzq(r2, r3);
        goto L4
    L9:
        return r0;
    L14:
        return r0;
    }

    private static zzap zzc(zzae r9, zzg r10, List r11, boolean r12) {
        zzh.zzi("reduce", 1, r11);
        zzh.zzj("reduce", 2, r11);
        zzap r3 = r10.zzb((zzap) r11.get(0));
        if ((r3 instanceof zzai) == false) goto L41;
        if (r11.size() != 2) goto L12;
        zzap r13 = r10.zzb((zzap) r11.get(1));
        if ((r13 instanceof zzag) == true) goto L10;
    L14:
        zzai r4 = (zzai) r3;
        int r5 = r9.zzc();
        if (r12 == false) goto L17;
        int r6 = 0;
    L18:
        int r7 = -1;
        if (r12 == false) goto L21;
        int r8 = r5 - 1;
    L22:
        if (true != r12) goto L25;
        r7 = 1;
    L25:
        if (r13 != null) goto L28;
        r13 = r9.zze(r6);
        r6 = r6 + r7;
    L28:
        if (((r8 - r6) * r7) < 0) goto L37;
        if (r9.zzs(r6) == true) goto L31;
        r6 = r6 + r7;
        goto L28
    L31:
        r13 = r4.zza(r10, Arrays.asList(new zzap[]{r13, r9.zze(r6), new zzah(Double.valueOf(r6)), r9}));
        if ((r13 instanceof zzag) == true) goto L35;
        r6 = r6 + r7;
        goto L28
    L35:
        throw new IllegalStateException("Reduce operation failed");
    L37:
        return r13;
    L21:
        r8 = 0;
        goto L22
    L17:
        r6 = r5 - 1;
        goto L18
    L10:
        throw new IllegalArgumentException("Failed to parse initial value");
    L12:
        if (r9.zzc() == 0) goto L39;
        r13 = null;
        goto L14
    L39:
        throw new IllegalStateException("Empty array with no initial value error");
    L41:
        throw new IllegalArgumentException("Callback should be a method");
    }
}
