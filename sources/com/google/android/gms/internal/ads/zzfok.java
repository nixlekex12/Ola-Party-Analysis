package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfok {
    private final zzfov zza;
    private final zzfov zzb;
    private final boolean zzc;
    private final zzfoo zzd;
    private final zzfor zze;

    private zzfok(zzfoo r1, zzfor r2, zzfov r3, zzfov r4, boolean r5) {
        this.zzd = r1;
        this.zze = r2;
        this.zza = r3;
        if (r4 != null) goto L5;
        this.zzb = zzfov.zzc;
    L6:
        this.zzc = r5;
        return;
    L5:
        this.zzb = r4;
        goto L6
    }

    public static zzfok zza(zzfoo r8, zzfor r9, zzfov r10, zzfov r11, boolean r12) {
        zzfqd.zzc(r8, "CreativeType is null");
        zzfqd.zzc(r9, "ImpressionType is null");
        zzfqd.zzc(r10, "Impression owner is null");
        if (r10 == zzfov.zzc) goto L21;
        if (r8 != zzfoo.zza) goto L12;
        if (r10 != zzfov.zza) goto L12;
        throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
    L12:
        if (r9 != zzfor.zza) goto L19;
        if (r10 != zzfov.zza) goto L19;
        throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
    L19:
        return new zzfok(r8, r9, r10, r11, r12);
    L21:
        throw new IllegalArgumentException("Impression owner is none");
    }

    public final JSONObject zzb() {
        JSONObject r0 = new JSONObject();
        zzfpy.zze(r0, "impressionOwner", this.zza);
        zzfpy.zze(r0, "mediaEventsOwner", this.zzb);
        zzfpy.zze(r0, "creativeType", this.zzd);
        zzfpy.zze(r0, "impressionType", this.zze);
        zzfpy.zze(r0, "isolateVerificationScripts", Boolean.valueOf(this.zzc));
        return r0;
    }
}
