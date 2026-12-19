package com.google.android.gms.internal.ads;

import java.util.Iterator;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzelh {
    private final zzfig zza;
    private final zzdsq zzb;
    private final zzdvc zzc;

    public zzelh(zzfig r1, zzdsq r2, zzdvc r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    public final void zza(zzfgw r3, zzfgt r4, int r5, @Nullable zzehp r6, long r7) {
        zzdvb r0 = this.zzc.zza();
        r0.zzd(r3);
        r0.zzc(r4);
        r0.zzb("action", "adapter_status");
        r0.zzb("adapter_l", String.valueOf(r7));
        r0.zzb("sc", Integer.toString(r5));
        if (r6 == null) goto L7;
        r0.zzb("arec", Integer.toString(r6.zzb().zza));
        String r8 = this.zza.zza(r6.getMessage());
        if (r8 == null) goto L7;
        r0.zzb("areec", r8);
    L7:
        zzdsq r9 = this.zzb;
        Iterator r10 = r4.zzu.iterator();
    L9:
        if (r10.hasNext() == false) goto L13;
        zzdsp r11 = r9.zza((String) r10.next());
        if (r11 == null) goto L9;
    L14:
        if (r11 == null) goto L21;
        r0.zzb("ancn", r11.zza);
        zzbtt r12 = r11.zzb;
        if (r12 == null) goto L18;
        r0.zzb("adapter_v", r12.toString());
    L18:
        zzbtt r13 = r11.zzc;
        if (r13 == null) goto L21;
        r0.zzb("adapter_sv", r13.toString());
    L21:
        r0.zzf();
        return;
    L13:
        r11 = null;
        goto L14
    }
}
