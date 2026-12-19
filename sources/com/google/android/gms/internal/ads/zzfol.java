package com.google.android.gms.internal.ads;

import android.webkit.WebView;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfol {
    private final zzfow zza;
    private final WebView zzb;
    private final List zzc;
    private final Map zzd;

    @Nullable
    private final String zze;

    @Nullable
    private final String zzf;
    private final zzfom zzg;

    private zzfol(zzfow r1, WebView r2, String r3, List r4, @Nullable String r5, @Nullable String r6, zzfom r7) {
        this.zzc = new ArrayList();
        this.zzd = new HashMap();
        this.zza = r1;
        this.zzb = r2;
        this.zzg = r7;
        this.zzf = r5;
        this.zze = r6;
    }

    public static zzfol zzb(zzfow r10, WebView r11, @Nullable String r12, @Nullable String r13) {
        if (r13 == null) goto L5;
        zzfqd.zzd(r13, 256, "CustomReferenceData is greater than 256 characters");
    L5:
        return new zzfol(r10, r11, null, null, r12, r13, zzfom.zza);
    }

    public static zzfol zzc(zzfow r8, WebView r9, @Nullable String r10, @Nullable String r11) {
        zzfqd.zzd("", 256, "CustomReferenceData is greater than 256 characters");
        return new zzfol(r8, r9, null, null, r10, "", zzfom.zzc);
    }

    public final WebView zza() {
        return this.zzb;
    }

    public final zzfom zzd() {
        return this.zzg;
    }

    public final zzfow zze() {
        return this.zza;
    }

    @Nullable
    public final String zzf() {
        return this.zzf;
    }

    @Nullable
    public final String zzg() {
        return this.zze;
    }

    public final List zzh() {
        return Collections.unmodifiableList(this.zzc);
    }

    public final Map zzi() {
        return Collections.unmodifiableMap(this.zzd);
    }
}
