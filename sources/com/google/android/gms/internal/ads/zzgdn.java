package com.google.android.gms.internal.ads;

import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgdn implements FilenameFilter {
    private final Pattern zza;

    public zzgdn(Pattern r1) {
        r1.getClass();
        this.zza = r1;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File r1, String r2) {
        return this.zza.matcher(r2).matches();
    }
}
