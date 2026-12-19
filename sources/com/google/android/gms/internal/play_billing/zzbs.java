package com.google.android.gms.internal.play_billing;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzbs {
    private static final zzbs zzb = null;
    final zzec zza;
    private boolean zzc;
    private boolean zzd;

    static {
        zzb = new zzbs(true);
    }

    private zzbs() {
        this.zza = new zzds(16);
    }

    private zzbs(boolean r2) {
        this.zza = new zzds(0);
        zzb();
        zzb();
    }

    public static zzbs zza() {
        throw null;
    }

    private static final void zzd(zzbr r4, Object r5) {
        zzew r0 = r4.zzb();
        byte[] r1 = zzcg.zzd;
        r5.getClass();
        zzew r2 = zzew.zza;
        zzex r3 = zzex.zza;
        switch(r0.zza().ordinal()) {
            case 0: goto L25;
            case 1: goto L24;
            case 2: goto L23;
            case 3: goto L22;
            case 4: goto L21;
            case 5: goto L20;
            case 6: goto L16;
            case 7: goto L11;
            case 8: goto L6;
            default: goto L29;
        };
    L20:
        boolean r6 = r5 instanceof String;
    L26:
        if (r6 == false) goto L29;
        return;
    L21:
        r6 = r5 instanceof Boolean;
        goto L26
    L22:
        r6 = r5 instanceof Double;
        goto L26
    L23:
        r6 = r5 instanceof Float;
        goto L26
    L24:
        r6 = r5 instanceof Long;
        goto L26
    L25:
        r6 = r5 instanceof Integer;
        goto L26
    L6:
        if ((r5 instanceof zzdf) == false) goto L8;
        return;
    L8:
        if ((r5 instanceof zzck) == false) goto L29;
        return;
    L11:
        if ((r5 instanceof Integer) == false) goto L13;
        return;
    L13:
        if ((r5 instanceof zzfp) == false) goto L29;
        return;
    L16:
        if ((r5 instanceof zzba) == false) goto L18;
        return;
    L18:
        if ((r5 instanceof byte[]) == false) goto L29;
        return;
    L29:
        throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(r4.zza()), r4.zzb().zza(), r5.getClass().getName()}));
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzbs r0 = new zzbs();
        int r1 = 0;
    L4:
        if (r1 >= this.zza.zzb()) goto L6;
        Map.Entry r2 = this.zza.zzg(r1);
        r0.zzc((zzbr) r2.getKey(), r2.getValue());
        r1 = r1 + 1;
        goto L4
    L6:
        Iterator r3 = this.zza.zzc().iterator();
    L8:
        if (r3.hasNext() == false) goto L10;
        Map.Entry r4 = (Map.Entry) r3.next();
        r0.zzc((zzbr) r4.getKey(), r4.getValue());
        goto L8
    L10:
        r0.zzd = this.zzd;
        return r0;
    }

    public final boolean equals(Object r2) {
        if (this != r2) goto L6;
        return true;
    L6:
        if ((r2 instanceof zzbs) == true) goto L10;
        return false;
    L10:
        return this.zza.equals(((zzbs) r2).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final void zzb() {
        if (this.zzc == true) goto L16;
        int r0 = 0;
    L6:
        if (r0 >= this.zza.zzb()) goto L11;
        Map.Entry r1 = this.zza.zzg(r0);
        if ((r1.getValue() instanceof zzcb) == false) goto L10;
        ((zzcb) r1.getValue()).zzn();
    L10:
        r0 = r0 + 1;
        goto L6
    L11:
        this.zza.zza();
        this.zzc = true;
        return;
    }

    public final void zzc(zzbr r4, Object r5) {
        if (r4.zzc() == true) goto L5;
        zzd(r4, r5);
    L14:
        if ((r5 instanceof zzck) == false) goto L16;
        this.zzd = true;
    L16:
        this.zza.zze(r4, r5);
        return;
    L5:
        if ((r5 instanceof List) == false) goto L11;
        ArrayList r0 = new ArrayList();
        r0.addAll((List) r5);
        int r6 = r0.size();
        int r1 = 0;
    L7:
        if (r1 >= r6) goto L9;
        zzd(r4, r0.get(r1));
        r1 = r1 + 1;
        goto L7
    L9:
        r5 = r0;
        goto L14
    L11:
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }
}
