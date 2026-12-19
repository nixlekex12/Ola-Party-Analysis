package com.google.android.gms.internal.ads;

import android.app.AlertDialog;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.live.party.R;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbug extends zzbuj {
    private final Map zza;
    private final Context zzb;

    public zzbug(zzchd r2, Map r3) {
        super(r2, "storePicture");
        this.zza = r3;
        this.zzb = r2.zzi();
    }

    static /* bridge */ /* synthetic */ Context zza(zzbug r0) {
        return r0.zzb;
    }

    public final void zzb() {
        if (this.zzb != null) goto L6;
        zzh("Activity context is not available");
        return;
    L6:
        com.google.android.gms.ads.internal.zzu.zzp();
        if (new zzbdx(this.zzb).zzc() == true) goto L10;
        zzh("Feature is not supported by the device.");
        return;
    L10:
        String r0 = (String) this.zza.get("iurl");
        if (TextUtils.isEmpty(r0) == false) goto L15;
        zzh("Image url cannot be empty.");
        return;
    L15:
        if (URLUtil.isValidUrl(r0) == false) goto L41;
        String r1 = Uri.parse(r0).getLastPathSegment();
        com.google.android.gms.ads.internal.zzu.zzp();
        if (TextUtils.isEmpty(r1) == false) goto L20;
    L39:
        zzh("Image type not recognized: ".concat(String.valueOf(r1)));
        return;
    L20:
        if (r1.matches("([^\\s]+(\\.(?i)(jpg|png|gif|bmp|webp))$)") == false) goto L39;
        Resources r2 = com.google.android.gms.ads.internal.zzu.zzo().zze();
        com.google.android.gms.ads.internal.zzu.zzp();
        AlertDialog.Builder r3 = com.google.android.gms.ads.internal.util.zzt.zzK(this.zzb);
        if (r2 == null) goto L24;
        String r4 = r2.getString(R.string.s1);
    L25:
        r3.setTitle(r4);
        if (r2 == null) goto L28;
        String r5 = r2.getString(R.string.s2);
    L29:
        r3.setMessage(r5);
        if (r2 == null) goto L32;
        String r6 = r2.getString(R.string.s3);
    L33:
        r3.setPositiveButton(r6, new zzbue(this, r0, r1));
        if (r2 == null) goto L36;
        String r7 = r2.getString(R.string.s4);
    L37:
        r3.setNegativeButton(r7, new zzbuf(this));
        r3.create().show();
        return;
    L36:
        r7 = "Decline";
        goto L37
    L32:
        r6 = "Accept";
        goto L33
    L28:
        r5 = "Allow Ad to store image in Picture gallery?";
        goto L29
    L24:
        r4 = "Save image";
        goto L25
    L41:
        zzh("Invalid image url: ".concat(String.valueOf(r0)));
    }
}
