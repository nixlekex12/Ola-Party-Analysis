package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzqr extends Exception {
    public final int zza;
    public final boolean zzb;
    public final zzan zzc;

    public zzqr(int r4, int r5, int r6, int r7, zzan r8, boolean r9, @Nullable Exception r10) {
        String r0 = String.valueOf(r8);
        StringBuilder r1 = new StringBuilder();
        r1.append("AudioTrack init failed ");
        r1.append(r4);
        r1.append(" Config(");
        r1.append(r5);
        r1.append(", ");
        r1.append(r6);
        r1.append(", ");
        r1.append(r7);
        r1.append(") ");
        r1.append(r0);
        if (true == r9) goto L5;
        String r11 = "";
    L6:
        r1.append(r11);
        super(r1.toString(), r10);
        this.zza = r4;
        this.zzb = r9;
        this.zzc = r8;
        return;
    L5:
        r11 = " (recoverable)";
        goto L6
    }
}
