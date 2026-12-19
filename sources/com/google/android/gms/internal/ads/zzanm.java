package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzanm implements zzalv {
    private final zzfu zza;
    private final zzanc zzb;

    public zzanm() {
        this.zza = new zzfu();
        this.zzb = new zzanc();
    }

    @Override // com.google.android.gms.internal.ads.zzalv
    public final void zza(byte[] r8, int r9, int r10, zzalu r11, zzev r12) {
        zzfu r0 = this.zza;
        r0.zzI(r8, r10 + r9);
        this.zza.zzK(r9);
        ArrayList r13 = new ArrayList();
        zzfu r14 = this.zza;     // Catch: zzch -> L42
        int r15 = r14.zzd();     // Catch: zzch -> L42
        Charset r1 = zzfxs.zzc;     // Catch: zzch -> L42
        String r2 = r14.zzy(r1);     // Catch: zzch -> L42
        if (r2 != null) goto L6;
    L40:
        r14.zzK(r15);     // Catch: zzch -> L42
        throw zzch.zza("Expected WEBVTT. Got ".concat(String.valueOf(r14.zzy(r1))), null);     // Catch: zzch -> L42
    L6:
        if (r2.startsWith("WEBVTT") == false) goto L40;
    L8:
        if (TextUtils.isEmpty(this.zza.zzy(zzfxs.zzc)) == false) goto L8;
        ArrayList r16 = new ArrayList();
    L10:
        zzfu r17 = this.zza;
        byte r4 = -1;
        int r5 = 0;
    L11:
        if (r4 != (-1)) goto L22;
        r5 = r17.zzd();
        String r6 = r17.zzy(zzfxs.zzc);
        if (r6 == null) goto L14;
        if ("STYLE".equals(r6) == true) goto L17;
        if (r6.startsWith("NOTE") == true) goto L20;
        r4 = 3;
        goto L11
    L20:
        r4 = 1;
        goto L11
    L17:
        r4 = 2;
        goto L11
    L14:
        r4 = 0;
        goto L11
    L22:
        r17.zzK(r5);
        if (r4 == 0) goto L38;
        if (r4 == 1) goto L25;
        if (r4 == 2) goto L31;
        zzane r18 = zzanl.zzc(this.zza, r13);
        if (r18 == null) goto L10;
        r16.add(r18);
        goto L10
    L31:
        if (r16.isEmpty() == false) goto L34;
        this.zza.zzy(zzfxs.zzc);
        r13.addAll(this.zzb.zzb(this.zza));
        goto L10
    L34:
        throw new IllegalArgumentException("A style block was found after the first cue.");
    L25:
        zzfu r19 = this.zza;
    L27:
        if (TextUtils.isEmpty(r19.zzy(zzfxs.zzc)) == true) goto L10;
    L38:
        zzalp.zza(new zzanp(r16), r11, r12);
        return;
    L42:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }
}
