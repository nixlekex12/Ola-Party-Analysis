package com.google.android.libraries.places.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzaft {
    private static final zzaft zzb = null;
    final zzaif zza;
    private boolean zzc;
    private boolean zzd;

    static {
        zzb = new zzaft(true);
    }

    private zzaft() {
        this.zza = new zzahv(16);
    }

    private zzaft(boolean r2) {
        this.zza = new zzahv(0);
        zzb();
        zzb();
    }

    public static zzaft zza() {
        throw null;
    }

    private static final void zzd(zzafs r4, Object r5) {
        zzaiy r0 = r4.zzb();
        byte[] r1 = zzagi.zzd;
        r5.getClass();
        zzaiy r2 = zzaiy.zza;
        zzaiz r3 = zzaiz.zza;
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
        if ((r5 instanceof zzahh) == false) goto L8;
        return;
    L8:
        if ((r5 instanceof zzagm) == false) goto L29;
        return;
    L11:
        if ((r5 instanceof Integer) == false) goto L13;
        return;
    L13:
        if ((r5 instanceof zzagb) == false) goto L29;
        return;
    L16:
        if ((r5 instanceof zzafe) == false) goto L18;
        return;
    L18:
        if ((r5 instanceof byte[]) == false) goto L29;
        return;
    L29:
        throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(r4.zza()), r4.zzb().zza(), r5.getClass().getName()}));
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzaft r0 = new zzaft();
        int r1 = 0;
    L4:
        if (r1 >= this.zza.zzb()) goto L6;
        Map.Entry r2 = this.zza.zzg(r1);
        r0.zzc((zzafs) r2.getKey(), r2.getValue());
        r1 = r1 + 1;
        goto L4
    L6:
        Iterator r3 = this.zza.zzc().iterator();
    L8:
        if (r3.hasNext() == false) goto L10;
        Map.Entry r4 = (Map.Entry) r3.next();
        r0.zzc((zzafs) r4.getKey(), r4.getValue());
        goto L8
    L10:
        r0.zzd = this.zzd;
        return r0;
    }

    public final boolean equals(Object r2) {
        if (this != r2) goto L6;
        return true;
    L6:
        if ((r2 instanceof zzaft) == true) goto L10;
        return false;
    L10:
        return this.zza.equals(((zzaft) r2).zza);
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
        if ((r1.getValue() instanceof zzafz) == false) goto L10;
        ((zzafz) r1.getValue()).zzG();
    L10:
        r0 = r0 + 1;
        goto L6
    L11:
        this.zza.zza();
        this.zzc = true;
        return;
    }

    public final void zzc(zzafs r4, Object r5) {
        if (r4.zzc() == true) goto L5;
        zzd(r4, r5);
    L14:
        if ((r5 instanceof zzagm) == false) goto L16;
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
