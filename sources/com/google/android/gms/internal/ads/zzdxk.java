package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.util.Base64;
import com.google.android.gms.common.wrappers.Wrappers;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.ByteArrayOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdxk {
    private final Context zza;
    private final ApplicationInfo zzb;
    private final int zzc;
    private final int zzd;
    private String zze;

    public zzdxk(Context r2) {
        this.zze = "";
        this.zza = r2;
        this.zzb = r2.getApplicationInfo();
        zzbeg r3 = zzbep.zzjh;
        this.zzc = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).intValue();
        zzbeg r4 = zzbep.zzji;
        this.zzd = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).intValue();
    }

    public final JSONObject zza() throws JSONException {
        JSONObject r0 = new JSONObject();
        Context r2 = this.zza;     // Catch: PackageManager.NameNotFoundException -> L21
        String r3 = this.zzb.packageName;     // Catch: PackageManager.NameNotFoundException -> L21
        zzfuv r4 = com.google.android.gms.ads.internal.util.zzt.zza;     // Catch: PackageManager.NameNotFoundException -> L21
        r0.put("name", Wrappers.packageManager(r2).getApplicationLabel(r3));     // Catch: PackageManager.NameNotFoundException -> L21
    L4:
        r0.put("packageName", this.zzb.packageName);
        com.google.android.gms.ads.internal.zzu.zzp();
        Drawable r5 = null;
        String r1 = com.google.android.gms.ads.internal.util.zzt.zzp(this.zza);     // Catch: RemoteException -> L7
    L8:
        r0.put("adMobAppId", r1);
        if (this.zze.isEmpty() == false) goto L18;
        r5 = Wrappers.packageManager(this.zza).getApplicationLabelAndIcon(this.zzb.packageName).b;     // Catch: PackageManager.NameNotFoundException -> L12
    L13:
        if (r5 != null) goto L15;
        String r6 = "";
    L16:
        this.zze = r6;
        goto L18
    L15:
        r5.setBounds(0, 0, this.zzc, this.zzd);
        Bitmap r7 = Bitmap.createBitmap(this.zzc, this.zzd, Bitmap.Config.ARGB_8888);
        r5.draw(new Canvas(r7));
        ByteArrayOutputStream r8 = new ByteArrayOutputStream();
        r7.compress(Bitmap.CompressFormat.PNG, 100, r8);
        r6 = Base64.encodeToString(r8.toByteArray(), 2);
    L18:
        if (this.zze.isEmpty() == true) goto L20;
        r0.put(RemoteMessageConst.Notification.ICON, this.zze);
        r0.put("iconWidthPx", this.zzc);
        r0.put("iconHeightPx", this.zzd);
    L20:
        return r0;
    L7:
        r1 = null;
        goto L8
    }
}
