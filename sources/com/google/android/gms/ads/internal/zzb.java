package com.google.android.gms.ads.internal;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzbwx;
import com.google.android.gms.internal.ads.zzcaf;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzb {
    private final Context zza;
    private boolean zzb;

    @Nullable
    private final zzcaf zzc;
    private final zzbwx zzd;

    public zzb(Context r1, @Nullable zzcaf r2, @Nullable zzbwx r3) {
        this.zza = r1;
        this.zzc = r2;
        this.zzd = new zzbwx(false, Collections.emptyList());
    }

    private final boolean zzd() {
        zzcaf r0 = this.zzc;
        if (r0 == null) goto L7;
        if (r0.zza().zzf == false) goto L7;
        return true;
    L7:
        if (this.zzd.zza == true) goto L12;
        return false;
    L12:
        return true;
    }

    public final void zza() {
        this.zzb = true;
    }

    public final void zzb(@Nullable String r6) {
        if (zzd() == true) goto L6;
        return;
    L6:
        if (r6 != null) goto L8;
        r6 = "";
    L8:
        zzcaf r1 = this.zzc;
        if (r1 == null) goto L12;
        r1.zzd(r6, null, 3);
        return;
    L12:
        zzbwx r2 = this.zzd;
        if (r2.zza == false) goto L22;
        List r3 = r2.zzb;
        if (r3 == null) goto L28;
        Iterator r4 = r3.iterator();
    L18:
        if (r4.hasNext() == false) goto L30;
        String r5 = (String) r4.next();
        if (TextUtils.isEmpty(r5) == true) goto L18;
        String r7 = r5.replace("{NAVIGATION_URL}", Uri.encode(r6));
        Context r8 = this.zza;
        zzu.zzp();
        com.google.android.gms.ads.internal.util.zzt.zzL(r8, "", r7);
        goto L18
    L30:
        return;
    L28:
        return;
    }

    public final boolean zzc() {
        if (zzd() == true) goto L5;
        return true;
    L5:
        if (this.zzb == true) goto L11;
        return false;
    L11:
        return true;
    }
}
