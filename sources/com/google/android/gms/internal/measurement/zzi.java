package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzi {
    public static zzap zza(zzgx r3) {
        if (r3 == null) goto L4;
        int r0 = r3.zzj() - 1;
        if (r0 == 1) goto L34;
        if (r0 == 2) goto L28;
        if (r0 == 3) goto L22;
        if (r0 != 4) goto L20;
        List r1 = r3.zze();
        ArrayList r2 = new ArrayList();
        Iterator r4 = r1.iterator();
    L15:
        if (r4.hasNext() == false) goto L18;
        r2.add(zza((zzgx) r4.next()));
        goto L15
    L18:
        return new zzaq(r3.zzc(), r2);
    L20:
        throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
    L22:
        if (r3.zzg() == false) goto L26;
        return new zzaf(Boolean.valueOf(r3.zzf()));
    L26:
        return new zzaf(null);
    L28:
        if (r3.zzh() == false) goto L32;
        return new zzah(Double.valueOf(r3.zza()));
    L32:
        return new zzah(null);
    L34:
        if (r3.zzi() == false) goto L38;
        return new zzat(r3.zzd());
    L38:
        return zzap.zzm;
    L4:
        return zzap.zzf;
    }

    public static zzap zzb(Object r5) {
        if (r5 != null) goto L6;
        return zzap.zzg;
    L6:
        if ((r5 instanceof String) == false) goto L10;
        return new zzat((String) r5);
    L10:
        if ((r5 instanceof Double) == false) goto L14;
        return new zzah((Double) r5);
    L14:
        if ((r5 instanceof Long) == false) goto L18;
        return new zzah(Double.valueOf(((Long) r5).doubleValue()));
    L18:
        if ((r5 instanceof Integer) == false) goto L22;
        return new zzah(Double.valueOf(((Integer) r5).doubleValue()));
    L22:
        if ((r5 instanceof Boolean) == false) goto L26;
        return new zzaf((Boolean) r5);
    L26:
        if ((r5 instanceof Map) == false) goto L38;
        zzam r0 = new zzam();
        Map r6 = (Map) r5;
        Iterator r1 = r6.keySet().iterator();
    L29:
        if (r1.hasNext() == false) goto L36;
        Object r2 = r1.next();
        zzap r3 = zzb(r6.get(r2));
        if (r2 == null) goto L29;
        if ((r2 instanceof String) == true) goto L35;
        r2 = r2.toString();
    L35:
        r0.zzr((String) r2, r3);
        goto L29
    L36:
        return r0;
    L38:
        if ((r5 instanceof List) == false) goto L45;
        zzae r4 = new zzae();
        Iterator r7 = ((List) r5).iterator();
    L41:
        if (r7.hasNext() == false) goto L43;
        zzap r8 = zzb(r7.next());
        r4.zzq(r4.zzc(), r8);
        goto L41
    L43:
        return r4;
    L45:
        throw new IllegalArgumentException("Invalid value type");
    }
}
