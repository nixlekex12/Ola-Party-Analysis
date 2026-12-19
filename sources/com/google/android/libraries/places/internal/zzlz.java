package com.google.android.libraries.places.internal;

import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes3.dex */
public final class zzlz implements zzlt {
    private final String zza;
    private final Level zzb;
    private final Set zzc;
    private final zzlj zzd;

    public zzlz() {
        this("", true, false, Level.ALL, false, zzmc.zzc(), zzmc.zzb());
    }

    private zzlz(String r1, boolean r2, boolean r3, Level r4, boolean r5, Set r6, zzlj r7) {
        this.zza = "";
        this.zzb = r4;
        this.zzc = r6;
        this.zzd = r7;
    }

    @Override // com.google.android.libraries.places.internal.zzlt
    public final zzky zza(String r11) {
        return new zzmc(this.zza, r11, true, false, this.zzb, this.zzc, this.zzd, null);
    }

    public final zzlz zzb(boolean r9) {
        return new zzlz(this.zza, true, false, Level.OFF, false, this.zzc, this.zzd);
    }
}
