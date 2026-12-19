package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzay extends zzaw {
    public zzay() {
        this.zza.add(zzbl.zzx);
        this.zza.add(zzbl.zzL);
        this.zza.add(zzbl.zzM);
        this.zza.add(zzbl.zzN);
        this.zza.add(zzbl.zzO);
        this.zza.add(zzbl.zzQ);
        this.zza.add(zzbl.zzR);
        this.zza.add(zzbl.zzW);
    }

    private static boolean zzc(zzap r5, zzap r6) {
        if (r5.getClass().equals(r6.getClass()) == false) goto L33;
        if ((r5 instanceof zzau) == false) goto L7;
    L31:
        return true;
    L7:
        if ((r5 instanceof zzan) == true) goto L31;
        if ((r5 instanceof zzah) == false) goto L21;
        if (Double.isNaN(r5.zzh().doubleValue()) == false) goto L14;
    L19:
        return false;
    L14:
        if (Double.isNaN(r6.zzh().doubleValue()) == true) goto L19;
        if (r5.zzh().doubleValue() != r6.zzh().doubleValue()) goto L19;
        return true;
    L21:
        if ((r5 instanceof zzat) == false) goto L25;
        return r5.zzi().equals(r6.zzi());
    L25:
        if ((r5 instanceof zzaf) == true) goto L27;
        if (r5 != r6) goto L30;
        return true;
    L30:
        return false;
    L27:
        return r5.zzg().equals(r6.zzg());
    L33:
        if ((r5 instanceof zzau) == true) goto L37;
        if ((r5 instanceof zzan) == true) goto L37;
    L40:
        boolean r0 = r5 instanceof zzah;
        if (r0 == true) goto L43;
    L47:
        boolean r2 = r5 instanceof zzat;
        if (r2 == false) goto L55;
        if ((r6 instanceof zzah) == false) goto L55;
        return zzc(new zzah(r5.zzh()), r6);
    L55:
        if ((r5 instanceof zzaf) == false) goto L59;
        return zzc(new zzah(r5.zzh()), r6);
    L59:
        if ((r6 instanceof zzaf) == true) goto L61;
        if (r2 == true) goto L65;
        if (r0 == true) goto L65;
    L67:
        if ((r5 instanceof zzal) == true) goto L69;
    L74:
        return false;
    L69:
        if ((r6 instanceof zzat) == true) goto L73;
        if ((r6 instanceof zzah) == false) goto L74;
    L73:
        return zzc(new zzat(r5.zzi()), r6);
    L65:
        if ((r6 instanceof zzal) == false) goto L67;
        return zzc(r5, new zzat(r6.zzi()));
    L79:
        th = move-exception;
        throw th;
    L61:
        return zzc(r5, new zzah(r6.zzh()));
    L43:
        if ((r6 instanceof zzat) == false) goto L47;
        return zzc(r5, new zzah(r6.zzh()));
    L37:
        if ((r6 instanceof zzau) == false) goto L39;
    L78:
        return true;
    L39:
        if ((r6 instanceof zzan) == true) goto L78;
        goto L40
    }

    private static boolean zzd(zzap r8, zzap r9) {
        if ((r8 instanceof zzal) == false) goto L6;
        r8 = new zzat(r8.zzi());
    L6:
        if ((r9 instanceof zzal) == false) goto L9;
        r9 = new zzat(r9.zzi());
    L9:
        if ((r8 instanceof zzat) == true) goto L11;
    L17:
        double r3 = r8.zzh().doubleValue();
        double r10 = r9.zzh().doubleValue();
        if (Double.isNaN(r3) == false) goto L20;
    L34:
        return false;
    L20:
        if (Double.isNaN(r10) == true) goto L34;
        if (r3 == 0.0d) goto L25;
    L26:
        if (r3 != 0.0d) goto L32;
        if (r10 != 0.0d) goto L32;
    L30:
        return false;
    L32:
        if (Double.compare(r3, r10) >= 0) goto L34;
        return true;
    L25:
        if (r10 == 0.0d) goto L30;
    L11:
        if ((r9 instanceof zzat) == false) goto L17;
        if (r8.zzi().compareTo(r9.zzi()) >= 0) goto L16;
        return true;
    L16:
        return false;
    }

    private static boolean zze(zzap r4, zzap r5) {
        if ((r4 instanceof zzal) == false) goto L6;
        r4 = new zzat(r4.zzi());
    L6:
        if ((r5 instanceof zzal) == false) goto L9;
        r5 = new zzat(r5.zzi());
    L9:
        if ((r4 instanceof zzat) == false) goto L13;
        if ((r5 instanceof zzat) == false) goto L13;
    L17:
        if (zzd(r5, r4) == true) goto L20;
        return true;
    L20:
        return false;
    L13:
        if (Double.isNaN(r4.zzh().doubleValue()) == true) goto L20;
        if (Double.isNaN(r5.zzh().doubleValue()) == true) goto L20;
        goto L20
    }

    @Override // com.google.android.gms.internal.measurement.zzaw
    public final zzap zza(String r4, zzg r5, List r6) {
        zzh.zzh(zzh.zze(r4).name(), 2, r6);
        zzap r0 = r5.zzb((zzap) r6.get(0));
        zzap r7 = r5.zzb((zzap) r6.get(1));
        int r8 = zzh.zze(r4).ordinal();
        if (r8 != 23) goto L5;
        boolean r9 = zzc(r0, r7);
    L22:
        if (r9 == false) goto L25;
        return zzap.zzk;
    L25:
        return zzap.zzl;
    L5:
        if (r8 != 48) goto L7;
        boolean r10 = zzc(r0, r7);
    L14:
        r9 = !r10;
        goto L22
    L7:
        if (r8 != 42) goto L9;
        r9 = zzd(r0, r7);
        goto L22
    L9:
        if (r8 == 43) goto L18;
        switch(r8) {
            case 37: goto L17;
            case 38: goto L16;
            case 39: goto L15;
            case 40: goto L13;
            default: goto L12;
        };
    L13:
        r10 = zzh.zzl(r0, r7);
        goto L14
    L15:
        r9 = zzh.zzl(r0, r7);
        goto L22
    L16:
        r9 = zze(r7, r0);
        goto L22
    L17:
        r9 = zzd(r7, r0);
        goto L22
    L12:
        return super.zzb(r4);
    L18:
        r9 = zze(r0, r7);
        goto L22
    }
}
