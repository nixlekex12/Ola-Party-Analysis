package com.google.android.gms.ads.internal.util;

import android.content.Context;
import com.google.android.gms.internal.ads.zzara;
import com.google.android.gms.internal.ads.zzare;
import com.google.android.gms.internal.ads.zzarh;
import com.google.android.gms.internal.ads.zzarn;
import com.google.android.gms.internal.ads.zzars;
import com.google.android.gms.internal.ads.zzart;
import com.google.android.gms.internal.ads.zzasa;
import com.google.android.gms.internal.ads.zzasf;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbnm;
import com.google.android.gms.internal.ads.zzftu;
import com.google.android.gms.internal.ads.zzftv;
import java.io.File;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaz extends zzart {
    private final Context zzc;

    private zzaz(Context r1, zzars r2) {
        super(r2);
        this.zzc = r1;
    }

    public static zzarh zzb(Context r4) {
        zzaz r0 = new zzaz(r4, new zzasf(null, null));
        zzarh r5 = new zzarh(new zzasa(new File(zzftv.zza(zzftu.zza(), r4.getCacheDir(), "admob_volley")), 20971520), r0, 4);
        r5.zzd();
        return r5;
    }

    @Override // com.google.android.gms.internal.ads.zzart, com.google.android.gms.internal.ads.zzaqx
    public final zzara zza(zzare r4) throws zzarn {
        if (r4.zza() != 0) goto L14;
        String r0 = r4.zzk();
        zzbeg r1 = zzbep.zzex;
        if (Pattern.matches((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1), r0) == false) goto L14;
        Context r2 = this.zzc;
        com.google.android.gms.ads.internal.client.zzay.zzb();
        if (com.google.android.gms.ads.internal.util.client.zzf.zzt(r2, 13400000) == false) goto L14;
        zzara r3 = new zzbnm(this.zzc).zza(r4);
        if (r3 == null) goto L12;
        zze.zza("Got gmscore asset response: ".concat(String.valueOf(r4.zzk())));
        return r3;
    L12:
        zze.zza("Failed to get gmscore asset response: ".concat(String.valueOf(r4.zzk())));
    L14:
        return super.zza(r4);
    }
}
