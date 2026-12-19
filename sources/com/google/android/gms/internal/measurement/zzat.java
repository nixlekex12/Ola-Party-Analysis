package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class zzat implements Iterable, zzap {
    private final String zza;

    public zzat(String r2) {
        if (r2 == null) goto L7;
        this.zza = r2;
        return;
    L7:
        throw new IllegalArgumentException("StringValue cannot be null.");
    }

    static /* bridge */ /* synthetic */ String zzb(zzat r0) {
        return r0.zza;
    }

    public final boolean equals(Object r2) {
        if (this != r2) goto L6;
        return true;
    L6:
        if ((r2 instanceof zzat) == true) goto L10;
        return false;
    L10:
        return this.zza.equals(((zzat) r2).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new zzas(this);
    }

    public final String toString() {
        return "\"" + this.zza + "\"";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzap
    public final zzap zzbQ(String r22, zzg r23, List r24) {
        if ("charAt".equals(r22) == false) goto L5;
    L39:
        String r14 = "toLocaleUpperCase";
        String r5 = "toUpperCase";
    L42:
        switch(r22.hashCode()) {
            case -1789698943: goto L96;
            case -1776922004: goto L92;
            case -1464939364: goto L88;
            case -1361633751: goto L85;
            case -1354795244: goto L83;
            case -1137582698: goto L79;
            case -906336856: goto L76;
            case -726908483: goto L73;
            case -467511597: goto L70;
            case -399551817: goto L67;
            case 3568674: goto L64;
            case 103668165: goto L61;
            case 109526418: goto L58;
            case 109648666: goto L55;
            case 530542161: goto L52;
            case 1094496948: goto L49;
            case 1943291465: goto L46;
            default: goto L43;
        };
    L43:
        String r4 = "charAt";
    L44:
        String r3 = "hasOwnProperty";
        String r6 = "toString";
    L99:
        byte r1 = -1;
    L100:
        String r17 = "undefined";
        String r20 = r3;
        String r19 = r4;
        switch(r1) {
            case 0: goto L230;
            case 1: goto L222;
            case 2: goto L211;
            case 3: goto L201;
            case 4: goto L188;
            case 5: goto L180;
            case 6: goto L169;
            case 7: goto L162;
            case 8: goto L145;
            case 9: goto L119;
            case 10: goto L110;
            case 11: goto L109;
            case 12: goto L108;
            case 13: goto L107;
            case 14: goto L106;
            case 15: goto L105;
            case 16: goto L104;
            default: goto L103;
        };
    L104:
        zzh.zzh(r5, 0, r24);
        return new zzat(this.zza.trim());
    L105:
        zzh.zzh(r5, 0, r24);
        return new zzat(this.zza.toUpperCase(Locale.ENGLISH));
    L106:
        zzat r0 = this;
        zzh.zzh(r6, 0, r24);
    L274:
        return r0;
    L107:
        zzh.zzh("toLowerCase", 0, r24);
        return new zzat(this.zza.toLowerCase(Locale.ENGLISH));
    L108:
        zzh.zzh("toLocaleLowerCase", 0, r24);
        return new zzat(this.zza.toLowerCase());
    L109:
        zzh.zzh(r14, 0, r24);
        return new zzat(this.zza.toUpperCase());
    L110:
        zzh.zzj("substring", 2, r24);
        String r2 = this.zza;
        if (r24.isEmpty() == true) goto L113;
        zzg r7 = r23;
        int r8 = (int) zzh.zza(r7.zzb((zzap) r24.get(0)).zzh().doubleValue());
    L115:
        if (r24.size() <= 1) goto L117;
        int r9 = (int) zzh.zza(r7.zzb((zzap) r24.get(1)).zzh().doubleValue());
    L118:
        int r10 = Math.min(Math.max(r8, 0), r2.length());
        int r11 = Math.min(Math.max(r9, 0), r2.length());
        zzap r12 = new zzat(r2.substring(Math.min(r10, r11), Math.max(r10, r11)));
    L270:
        return r12;
    L117:
        r9 = r2.length();
        goto L118
    L113:
        r7 = r23;
        r8 = 0;
        goto L115
    L119:
        zzh.zzj("split", 2, r24);
        String r13 = this.zza;
        if (r13.length() == 0) goto L263;
        ArrayList r15 = new ArrayList();
        if (r24.isEmpty() == false) goto L125;
        r15.add(this);
    L265:
        return new zzae(r15);
    L125:
        String r16 = r23.zzb((zzap) r24.get(0)).zzi();
        if (r24.size() <= 1) goto L128;
        long r18 = zzh.zzd(r23.zzb((zzap) r24.get(1)).zzh().doubleValue());
    L130:
        if (r18 == 0) goto L264;
        String[] r21 = r13.split(Pattern.quote(r16), ((int) r18) + 1);
        int r25 = r21.length;
        if (r16.isEmpty() == false) goto L138;
        if (r25 <= 0) goto L138;
        boolean r110 = r21[0].isEmpty();
        int r26 = r25 - 1;
        int r111 = r110;
        if (r21[r26].isEmpty() == true) goto L140;
        r26 = r25;
        r111 = r110;
    L140:
        if (r25 <= r18) goto L142;
        r26 = r26 - 1;
    L142:
        if (r111 >= r26) goto L265;
        r15.add(new zzat(r21[r111]));
        r111 = r111 + 1;
    L138:
        r26 = r25;
        r111 = 0;
        goto L140
    L264:
        return new zzae();
    L128:
        r18 = 2147483647L;
        goto L130
    L263:
        return new zzae(Arrays.asList(new zzap[]{this}));
    L145:
        zzh.zzj("slice", 2, r24);
        String r27 = this.zza;
        if (r24.isEmpty() == true) goto L148;
        double r28 = r23.zzb((zzap) r24.get(0)).zzh().doubleValue();
    L149:
        double r29 = zzh.zza(r28);
        if (r29 >= 0.0d) goto L152;
        double r30 = Math.max(((double) r27.length()) + r29, 0.0d);
    L153:
        int r31 = (int) r30;
        if (r24.size() <= 1) goto L156;
        double r32 = r23.zzb((zzap) r24.get(1)).zzh().doubleValue();
    L157:
        double r33 = zzh.zza(r32);
        if (r33 >= 0.0d) goto L160;
        double r34 = Math.max(((double) r27.length()) + r33, 0.0d);
    L161:
        r12 = new zzat(r27.substring(r31, Math.max(0, ((int) r34) - r31) + r31));
        goto L270
    L160:
        r34 = Math.min(r33, r27.length());
        goto L161
    L156:
        r32 = r27.length();
        goto L157
    L152:
        r30 = Math.min(r29, r27.length());
        goto L153
    L148:
        r28 = 0.0d;
        goto L149
    L162:
        zzh.zzj("search", 1, r24);
        if (r24.isEmpty() == true) goto L165;
        r17 = r23.zzb((zzap) r24.get(0)).zzi();
    L165:
        Matcher r35 = Pattern.compile(r17).matcher(this.zza);
        if (r35.find() == false) goto L267;
        return new zzah(Double.valueOf(r35.start()));
    L267:
        return new zzah(Double.valueOf(-1.0d));
    L169:
        r0 = this;
        zzh.zzj("replace", 2, r24);
        zzap r36 = zzap.zzf;
        if (r24.isEmpty() == true) goto L174;
        r17 = r23.zzb((zzap) r24.get(0)).zzi();
        if (r24.size() <= 1) goto L174;
        r36 = r23.zzb((zzap) r24.get(1));
    L174:
        String r37 = r17;
        String r38 = r0.zza;
        int r39 = r38.indexOf(r37);
        if (r39 < 0) goto L274;
        if ((r36 instanceof zzai) == false) goto L179;
        r36 = ((zzai) r36).zza(r23, Arrays.asList(new zzap[]{new zzat(r37), new zzah(Double.valueOf(r39)), r0}));
    L179:
        r12 = new zzat(r38.substring(0, r39) + r36.zzi() + r38.substring(r39 + r37.length()));
        goto L270
    L180:
        zzh.zzj("match", 1, r24);
        String r40 = this.zza;
        if (r24.size() > 0) goto L183;
        String r41 = "";
    L184:
        Matcher r42 = Pattern.compile(r41).matcher(r40);
        if (r42.find() == false) goto L269;
        return new zzae(Arrays.asList(new zzap[]{new zzat(r42.group())}));
    L269:
        return zzap.zzg;
    L183:
        r41 = r23.zzb((zzap) r24.get(0)).zzi();
        goto L184
    L188:
        zzh.zzj("lastIndexOf", 2, r24);
        String r43 = this.zza;
        if (r24.size() <= 0) goto L192;
        r17 = r23.zzb((zzap) r24.get(0)).zzi();
    L192:
        String r44 = r17;
        if (r24.size() >= 2) goto L195;
        double r45 = Double.NaN;
    L197:
        if (Double.isNaN(r45) == false) goto L199;
        double r46 = Double.POSITIVE_INFINITY;
    L200:
        r12 = new zzah(Double.valueOf(r43.lastIndexOf(r44, (int) r46)));
        goto L270
    L199:
        r46 = zzh.zza(r45);
        goto L200
    L195:
        r45 = r23.zzb((zzap) r24.get(1)).zzh().doubleValue();
        goto L197
    L201:
        zzh.zzj("indexOf", 2, r24);
        String r47 = this.zza;
        if (r24.size() <= 0) goto L205;
        r17 = r23.zzb((zzap) r24.get(0)).zzi();
    L205:
        String r48 = r17;
        if (r24.size() >= 2) goto L208;
        double r49 = 0.0d;
    L209:
        r12 = new zzah(Double.valueOf(r47.indexOf(r48, (int) zzh.zza(r49))));
        goto L270
    L208:
        r49 = r23.zzb((zzap) r24.get(1)).zzh().doubleValue();
        goto L209
    L211:
        zzh.zzh(r20, 1, r24);
        String r50 = this.zza;
        zzap r51 = r23.zzb((zzap) r24.get(0));
        if ("length".equals(r51.zzi()) == true) goto L271;
        double r52 = r51.zzh().doubleValue();
        if (r52 != Math.floor(r52)) goto L272;
        int r53 = (int) r52;
        if (r53 < 0) goto L272;
        if (r53 < r50.length()) goto L271;
    L272:
        return zzap.zzl;
    L271:
        return zzap.zzk;
    L222:
        r0 = this;
        if (r24.isEmpty() == true) goto L274;
        StringBuilder r54 = new StringBuilder(r0.zza);
        int r112 = 0;
    L226:
        if (r112 >= r24.size()) goto L273;
        r54.append(r23.zzb((zzap) r24.get(r112)).zzi());
        r112 = r112 + 1;
        goto L226
    L273:
        return new zzat(r54.toString());
    L230:
        zzh.zzj(r19, 1, r24);
        if (r24.isEmpty() == true) goto L233;
        int r113 = (int) zzh.zza(r23.zzb((zzap) r24.get(0)).zzh().doubleValue());
    L234:
        String r55 = this.zza;
        if (r113 < 0) goto L241;
        if (r113 >= r55.length()) goto L241;
        return new zzat(String.valueOf(r55.charAt(r113)));
    L241:
        return zzap.zzm;
    L233:
        r113 = 0;
        goto L234
    L103:
        throw new IllegalArgumentException("Command not supported");
    L85:
        r4 = "charAt";
        if (r22.equals(r4) == false) goto L44;
        r3 = r4;
        r6 = "toString";
        r1 = 0;
        goto L100
    L88:
        r4 = "charAt";
        if (r22.equals("toLocaleLowerCase") == false) goto L44;
        r1 = 12;
    L91:
        r3 = r4;
        r6 = "toString";
        goto L100
    L92:
        r4 = "charAt";
        r6 = "toString";
        if (r22.equals(r6) == false) goto L95;
        r1 = 14;
        r3 = r4;
        goto L100
    L95:
        r3 = r4;
        goto L99
    L96:
        r4 = "charAt";
        r3 = r4;
        r6 = "toString";
        if (r22.equals(r3) == false) goto L99;
        r1 = 2;
        goto L100
    L46:
        if (r22.equals("indexOf") == false) goto L245;
        r1 = 3;
    L81:
        r4 = "charAt";
        goto L91
    L245:
        r4 = "charAt";
        goto L44
    L49:
        if (r22.equals("replace") == false) goto L246;
        r1 = 6;
        goto L81
    L246:
        r4 = "charAt";
        goto L44
    L52:
        if (r22.equals("substring") == false) goto L247;
        r1 = 10;
        goto L81
    L247:
        r4 = "charAt";
        goto L44
    L55:
        if (r22.equals("split") == false) goto L248;
        r1 = 9;
        goto L81
    L248:
        r4 = "charAt";
        goto L44
    L58:
        if (r22.equals("slice") == false) goto L249;
        r1 = 8;
        goto L81
    L249:
        r4 = "charAt";
        goto L44
    L61:
        if (r22.equals("match") == false) goto L250;
        r1 = 5;
        goto L81
    L250:
        r4 = "charAt";
        goto L44
    L64:
        if (r22.equals("trim") == false) goto L251;
        r1 = 16;
        goto L81
    L251:
        r4 = "charAt";
        goto L44
    L67:
        if (r22.equals(r5) == false) goto L252;
        r1 = 15;
        goto L81
    L252:
        r4 = "charAt";
        goto L44
    L70:
        if (r22.equals("lastIndexOf") == false) goto L253;
        r1 = 4;
        goto L81
    L253:
        r4 = "charAt";
        goto L44
    L73:
        if (r22.equals(r14) == false) goto L254;
        r1 = 11;
        goto L81
    L254:
        r4 = "charAt";
        goto L44
    L76:
        if (r22.equals("search") == false) goto L255;
        r1 = 7;
        goto L81
    L255:
        r4 = "charAt";
        goto L44
    L79:
        if (r22.equals("toLowerCase") == false) goto L256;
        r1 = 13;
        goto L81
    L256:
        r4 = "charAt";
        goto L44
    L83:
        if (r22.equals("concat") == false) goto L257;
        r4 = "charAt";
        r3 = r4;
        r6 = "toString";
        r1 = 1;
        goto L100
    L257:
        r4 = "charAt";
        goto L44
    L5:
        if ("concat".equals(r22) == true) goto L39;
        if ("hasOwnProperty".equals(r22) == true) goto L39;
        if ("indexOf".equals(r22) == true) goto L39;
        if ("lastIndexOf".equals(r22) == true) goto L39;
        if ("match".equals(r22) == true) goto L39;
        if ("replace".equals(r22) == true) goto L39;
        if ("search".equals(r22) == true) goto L39;
        if ("slice".equals(r22) == true) goto L39;
        if ("split".equals(r22) == true) goto L39;
        if ("substring".equals(r22) == true) goto L39;
        if ("toLowerCase".equals(r22) == true) goto L39;
        if ("toLocaleLowerCase".equals(r22) == true) goto L39;
        if ("toString".equals(r22) == true) goto L39;
        r5 = "toUpperCase";
        r14 = "toLocaleUpperCase";
        if (r5.equals(r22) == true) goto L42;
        if (r14.equals(r22) == true) goto L42;
        if ("trim".equals(r22) == true) goto L42;
        throw new IllegalArgumentException(String.format("%s is not a String function", new Object[]{r22}));
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final zzap zzd() {
        return new zzat(this.zza);
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final Boolean zzg() {
        return Boolean.valueOf(!this.zza.isEmpty());
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final Double zzh() {
        if (this.zza.isEmpty() == false) goto L10;
        double r0 = 0.0d;
    L6:
        return Double.valueOf(r0);
    L10:
        return Double.valueOf(this.zza);
    L9:
        r0 = Double.NaN;
        goto L6
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final String zzi() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final Iterator zzl() {
        return new zzar(this);
    }
}
