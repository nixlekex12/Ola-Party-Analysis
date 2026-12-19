package com.google.android.libraries.places.internal;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes3.dex */
public final class zzmc extends zzlr {
    private static final Set zza = null;
    private static final zzlj zzb = null;
    private static final zzlz zzc = null;
    private final String zzd;
    private final Level zze;
    private final Set zzf;
    private final zzlj zzg;

    static {
        Set r0 = Collections.unmodifiableSet(new HashSet(Arrays.asList(new zzkv[]{zzks.zza, zzkx.zza})));
        zza = r0;
        zzb = zzlm.zza(r0).zzd();
        zzc = new zzlz();
    }

    /* synthetic */ zzmc(String r2, String r3, boolean r4, boolean r5, Level r6, Set r7, zzlj r8, zzmb r9) {
        super(r3);
        if (r3.length() <= 23) goto L14;
        int r10 = -1;
        int r11 = r3.length() - 1;
    L5:
        if (r11 < 0) goto L13;
        char r12 = r3.charAt(r11);
        if (r12 == '.') goto L12;
        if (r12 == '$') goto L12;
        r11 = r11 - 1;
    L12:
        r10 = r11;
    L13:
        r3 = r3.substring(r10 + 1);
    L14:
        String r13 = "".concat(String.valueOf(r3));
        this.zzd = r13.substring(0, Math.min(r13.length(), 23));
        this.zze = r6;
        this.zzf = r7;
        this.zzg = r8;
    }

    static /* bridge */ /* synthetic */ zzlj zzb() {
        return zzb;
    }

    static /* bridge */ /* synthetic */ Set zzc() {
        return zza;
    }
}
