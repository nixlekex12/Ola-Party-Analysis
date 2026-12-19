package com.google.android.gms.internal.measurement;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzah implements zzap {
    private final Double zza;

    public zzah(Double r3) {
        if (r3 != null) goto L6;
        this.zza = Double.valueOf(Double.NaN);
        return;
    L6:
        this.zza = r3;
    }

    public final boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof zzah) == true) goto L10;
        return false;
    L10:
        return this.zza.equals(((zzah) r2).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return zzi();
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final zzap zzbQ(String r3, zzg r4, List r5) {
        if ("toString".equals(r3) == false) goto L7;
        return new zzat(zzi());
    L7:
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", new Object[]{zzi(), r3}));
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final zzap zzd() {
        return new zzah(this.zza);
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final Boolean zzg() {
        boolean r1 = false;
        if (Double.isNaN(this.zza.doubleValue()) == true) goto L8;
        if (this.zza.doubleValue() == 0.0d) goto L8;
        r1 = true;
    L8:
        return Boolean.valueOf(r1);
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final Double zzh() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final String zzi() {
        if (Double.isNaN(this.zza.doubleValue()) == false) goto L7;
        return "NaN";
    L7:
        if (Double.isInfinite(this.zza.doubleValue()) == true) goto L9;
        BigDecimal r0 = BigDecimal.valueOf(this.zza.doubleValue()).stripTrailingZeros();
        DecimalFormat r1 = new DecimalFormat("0E0");
        r1.setRoundingMode(RoundingMode.HALF_UP);
        if (r0.scale() <= 0) goto L17;
        int r2 = r0.precision();
    L18:
        r1.setMinimumFractionDigits(r2 - 1);
        String r3 = r1.format(r0);
        int r4 = r3.indexOf("E");
        if (r4 <= 0) goto L30;
        int r5 = Integer.parseInt(r3.substring(r4 + 1));
        if (r5 < 0) goto L23;
    L24:
        if (r5 < 0) goto L29;
        if (r5 >= 21) goto L29;
    L31:
        return r0.toPlainString();
    L29:
        return r3.replace("E-", "e-").replace("E", "e+");
    L23:
        if (r5 > (-7)) goto L31;
    L30:
        return r3;
    L17:
        r2 = r0.scale();
        goto L18
    L9:
        if (this.zza.doubleValue() <= 0.0d) goto L12;
        return "Infinity";
    L12:
        return "-Infinity";
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final Iterator zzl() {
        return null;
    }
}
