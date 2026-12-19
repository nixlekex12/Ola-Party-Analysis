package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzx {
    final String zzb;
    final int zzc;
    Boolean zzd;
    Boolean zze;
    Long zzf;
    Long zzg;

    zzx(String r1, int r2) {
        this.zzb = r1;
        this.zzc = r2;
    }

    private static Boolean zzd(String r2, int r3, boolean r4, String r5, List r6, String r7, zzey r8) {
        if (r3 != 7) goto L9;
        if (r6 != null) goto L6;
    L8:
        return null;
    L6:
        if (r6.size() == 0) goto L8;
    L11:
        if (r4 == true) goto L16;
        if (r3 == 2) goto L16;
        r2 = r2.toUpperCase(Locale.ENGLISH);
    L16:
        switch((r3 - 1)) {
            case 1: goto L27;
            case 2: goto L26;
            case 3: goto L25;
            case 4: goto L24;
            case 5: goto L23;
            case 6: goto L18;
            default: goto L17;
        };
    L17:
        return null;
    L18:
        if (r6 != null) goto L20;
        return null;
    L20:
        boolean r9 = r6.contains(r2);
    L22:
        return Boolean.valueOf(r9);
    L23:
        r9 = r2.equals(r5);
        goto L22
    L24:
        r9 = r2.contains(r5);
        goto L22
    L25:
        r9 = r2.endsWith(r5);
        goto L22
    L26:
        r9 = r2.startsWith(r5);
        goto L22
    L27:
        if (r7 != null) goto L30;
        return null;
    L30:
        if (true == r4) goto L32;
        int r10 = 66;
    L39:
        return Boolean.valueOf(Pattern.compile(r7, r10).matcher(r2).matches());
    L36:
        if (r8 == null) goto L38;
        r8.zzk().zzb("Invalid regular expression in REGEXP audience filter. expression", r7);
    L38:
        return null;
    L32:
        r10 = 0;
        goto L39
    L9:
        if (r5 != null) goto L11;
        return null;
    }

    @VisibleForTesting
    static Boolean zze(BigDecimal r8, com.google.android.gms.internal.measurement.zzeq r9, double r10) {
        Preconditions.checkNotNull(r9);
        if (r9.zzg() == false) goto L83;
        boolean r2 = true;
        if (r9.zzm() == 1) goto L83;
        if (r9.zzm() != 5) goto L16;
        if (r9.zzk() == true) goto L12;
    L14:
        return null;
    L12:
        if (r9.zzj() == false) goto L14;
    L18:
        int r0 = r9.zzm();
        if (r9.zzm() != 5) goto L29;
        if (zzlk.zzx(r9.zze()) == true) goto L23;
    L27:
        return null;
    L23:
        if (zzlk.zzx(r9.zzd()) == false) goto L27;
        BigDecimal r4 = new BigDecimal(r9.zze());     // Catch: NumberFormatException -> L84
        BigDecimal r5 = new BigDecimal(r9.zzd());     // Catch: NumberFormatException -> L84
        BigDecimal r11 = r4;
        BigDecimal r6 = null;
    L33:
        if (r0 != 5) goto L36;
        if (r11 != null) goto L38;
        return null;
    L38:
        int r1 = r0 - 1;
        if (r1 != 1) goto L41;
        if (r6 != null) goto L78;
        return null;
    L78:
        if (r8.compareTo(r6) < 0) goto L82;
        r2 = false;
    L82:
        return Boolean.valueOf(r2);
    L41:
        if (r1 != 2) goto L43;
        if (r6 != null) goto L70;
        return null;
    L70:
        if (r8.compareTo(r6) > 0) goto L74;
        r2 = false;
    L74:
        return Boolean.valueOf(r2);
    L43:
        if (r1 != 3) goto L45;
        if (r6 != null) goto L58;
        return null;
    L58:
        if (r10 == 0.0d) goto L65;
        if (r8.compareTo(r6.subtract(new BigDecimal(r10).multiply(new BigDecimal(2)))) > 0) goto L62;
    L53:
        r2 = false;
    L91:
        return Boolean.valueOf(r2);
    L62:
        if (r8.compareTo(r6.add(new BigDecimal(r10).multiply(new BigDecimal(2)))) >= 0) goto L53;
    L65:
        if (r8.compareTo(r6) != 0) goto L53;
    L45:
        if (r1 != 4) goto L94;
        if (r11 != null) goto L49;
        return null;
    L49:
        if (r8.compareTo(r11) < 0) goto L53;
        if (r8.compareTo(r5) > 0) goto L53;
    L94:
        return null;
    L36:
        if (r6 != null) goto L38;
        return null;
    L29:
        if (zzlk.zzx(r9.zzc()) == true) goto L88;
        return null;
    L88:
        r6 = new BigDecimal(r9.zzc());     // Catch: NumberFormatException -> L85
        r11 = null;
        r5 = null;
        goto L33
    L16:
        if (r9.zzh() == true) goto L18;
        return null;
    L83:
        return null;
    }

    @VisibleForTesting
    static Boolean zzf(String r10, com.google.android.gms.internal.measurement.zzex r11, zzey r12) {
        Preconditions.checkNotNull(r11);
        if (r10 != null) goto L6;
        return null;
    L6:
        if (r11.zzi() == true) goto L8;
    L42:
        return null;
    L8:
        if (r11.zzj() == 1) goto L42;
        if (r11.zzj() != 7) goto L17;
        if (r11.zza() != 0) goto L19;
        return null;
    L19:
        int r4 = r11.zzj();
        boolean r5 = r11.zzf();
        if (r5 == true) goto L25;
        if (r4 == 2) goto L25;
        if (r4 == 7) goto L25;
        String r2 = r11.zzd().toUpperCase(Locale.ENGLISH);
    L26:
        String r6 = r2;
        if (r11.zza() != 0) goto L29;
        List r7 = null;
    L37:
        if (r4 != 2) goto L39;
        String r8 = r6;
    L41:
        return zzd(r10, r4, r5, r6, r7, r8, r12);
    L39:
        r8 = null;
        goto L41
    L29:
        List r13 = r11.zze();
        if (r5 == true) goto L36;
        ArrayList r3 = new ArrayList(r13.size());
        Iterator r14 = r13.iterator();
    L33:
        if (r14.hasNext() == false) goto L35;
        r3.add(((String) r14.next()).toUpperCase(Locale.ENGLISH));
        goto L33
    L35:
        r13 = Collections.unmodifiableList(r3);
    L36:
        r7 = r13;
    L25:
        r2 = r11.zzd();
        goto L26
    L17:
        if (r11.zzh() == true) goto L19;
        return null;
    }

    static Boolean zzg(double r1, com.google.android.gms.internal.measurement.zzeq r3) {
        return zze(new BigDecimal(r1), r3, Math.ulp(r1));
    L4:
        return null;
    }

    static Boolean zzh(long r1, com.google.android.gms.internal.measurement.zzeq r3) {
        return zze(new BigDecimal(r1), r3, 0.0d);
    L4:
        return null;
    }

    static Boolean zzi(String r4, com.google.android.gms.internal.measurement.zzeq r5) {
        if (zzlk.zzx(r4) == true) goto L8;
        return null;
    L8:
        return zze(new BigDecimal(r4), r5, 0.0d);
    L7:
        return null;
    }

    @VisibleForTesting
    static Boolean zzj(Boolean r0, boolean r1) {
        if (r0 != null) goto L6;
        return null;
    L6:
        if (r0.booleanValue() == r1) goto L8;
        boolean r2 = true;
    L10:
        return Boolean.valueOf(r2);
    L8:
        r2 = false;
        goto L10
    }

    abstract int zza();

    abstract boolean zzb();

    abstract boolean zzc();
}
