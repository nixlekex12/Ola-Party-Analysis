package com.google.android.gms.internal.ads;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaej {
    private static final Pattern zzc = null;
    public int zza;
    public int zzb;

    static {
        zzc = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    }

    public zzaej() {
        this.zza = -1;
        this.zzb = -1;
    }

    private final boolean zzc(String r5) {
        Matcher r6 = zzc.matcher(r5);
        if (r6.find() == true) goto L13;
        return false;
    L13:
        String r1 = r6.group(1);     // Catch: NumberFormatException -> L12
        int r2 = zzgd.zza;     // Catch: NumberFormatException -> L12
        int r3 = Integer.parseInt(r1, 16);     // Catch: NumberFormatException -> L12
        int r7 = Integer.parseInt(r6.group(2), 16);     // Catch: NumberFormatException -> L12
        if (r3 > 0) goto L8;
        if (r7 > 0) goto L8;
        return false;
    L8:
        this.zza = r3;     // Catch: NumberFormatException -> L12
        this.zzb = r7;     // Catch: NumberFormatException -> L12
        return true;
    L16:
        return false;
    }

    public final boolean zza() {
        if (this.zza != (-1)) goto L5;
        return false;
    L5:
        if (this.zzb == (-1)) goto L10;
        return true;
    L10:
        return false;
    }

    public final boolean zzb(zzcd r8) {
        int r1 = 0;
    L4:
        if (r1 >= r8.zza()) goto L23;
        zzcc r2 = r8.zzb(r1);
        if ((r2 instanceof zzahk) == false) goto L14;
        zzahk r3 = (zzahk) r2;
        if ("iTunSMPB".equals(r3.zzb) == false) goto L22;
        if (zzc(r3.zzc) == false) goto L22;
        return true;
    L22:
        r1 = r1 + 1;
        goto L4
    L14:
        if ((r2 instanceof zzaht) == false) goto L22;
        zzaht r4 = (zzaht) r2;
        if ("com.apple.iTunes".equals(r4.zza) == false) goto L22;
        if ("iTunSMPB".equals(r4.zzb) == false) goto L22;
        if (zzc(r4.zzc) == false) goto L22;
        return true;
    L23:
        return false;
    }
}
