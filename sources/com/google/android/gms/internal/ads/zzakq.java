package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzakq {
    public final boolean zza;

    @Nullable
    public final String zzb;
    public final zzaez zzc;
    public final int zzd;

    @Nullable
    public final byte[] zze;

    public zzakq(boolean r5, @Nullable String r6, int r7, byte[] r8, int r9, int r10, @Nullable byte[] r11) {
        byte r0 = 0;
        int r1 = 1;
        if (r7 != 0) goto L5;
        boolean r2 = true;
    L6:
        if (r11 != null) goto L8;
        boolean r3 = true;
    L9:
        zzeq.zzd(r2 ^ r3);
        this.zza = r5;
        this.zzb = r6;
        this.zzd = r7;
        this.zze = r11;
        if (r6 != null) goto L13;
    L34:
        this.zzc = new zzaez(r1, r8, r9, r10);
        return;
    L13:
        switch(r6.hashCode()) {
            case 3046605: goto L25;
            case 3046671: goto L22;
            case 3049879: goto L19;
            case 3049895: goto L16;
            default: goto L27;
        };
    L27:
        r0 = -1;
    L28:
        if (r0 == 0) goto L34;
        if (r0 == 1) goto L34;
        if (r0 == 2) goto L33;
        if (r0 == 3) goto L33;
        zzfk.zzf("TrackEncryptionBox", "Unsupported protection scheme type '" + r6 + "'. Assuming AES-CTR crypto mode.");
    L33:
        r1 = 2;
        goto L34
    L16:
        if (r6.equals("cens") == false) goto L27;
        r0 = 1;
        goto L28
    L19:
        if (r6.equals("cenc") == false) goto L27;
    L22:
        if (r6.equals("cbcs") == false) goto L27;
        r0 = 3;
        goto L28
    L25:
        if (r6.equals("cbc1") == false) goto L27;
        r0 = 2;
        goto L28
    L8:
        r3 = false;
        goto L9
    L5:
        r2 = false;
        goto L6
    }
}
