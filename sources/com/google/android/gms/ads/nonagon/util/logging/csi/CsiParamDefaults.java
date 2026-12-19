package com.google.android.gms.ads.nonagon.util.logging.csi;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.util.zzt;
import com.google.android.gms.ads.internal.zzu;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzfyv;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class CsiParamDefaults {
    private final Context zza;
    private final String zzb;
    private final String zzc;

    public CsiParamDefaults(@NonNull Context r1, @NonNull VersionInfoParcel r2) {
        this.zza = r1;
        this.zzb = r1.getPackageName();
        this.zzc = r2.afmaVersion;
    }

    public void set(@NonNull Map<String, String> r7) {
        r7.put("s", "gmob_sdk");
        r7.put("v", "3");
        r7.put("os", Build.VERSION.RELEASE);
        r7.put("api_v", Build.VERSION.SDK);
        zzu.zzp();
        r7.put("device", zzt.zzr());
        r7.put("app", this.zzb);
        zzu.zzp();
        String r1 = "0";
        if (true == zzt.zzE(this.zza)) goto L5;
        String r0 = "0";
    L6:
        r7.put("is_lite_sdk", r0);
        zzbeg r2 = zzbep.zza;
        List r3 = zzba.zza().zzb();
        zzbeg r4 = zzbep.zzhd;
        if (((Boolean) zzba.zzc().zza(r4)).booleanValue() == false) goto L9;
        r3.addAll(zzu.zzo().zzi().zzh().zzd());
    L9:
        r7.put("e", TextUtils.join(",", r3));
        r7.put("sdkVersion", this.zzc);
        zzbeg r5 = zzbep.zzlp;
        if (((Boolean) zzba.zzc().zza(r5)).booleanValue() == false) goto L16;
        zzu.zzp();
        if (true != zzt.zzB(this.zza)) goto L15;
        r1 = "1";
    L15:
        r7.put("is_bstar", r1);
    L16:
        zzbeg r6 = zzbep.zzju;
        if (((Boolean) zzba.zzc().zza(r6)).booleanValue() == false) goto L22;
        zzbeg r8 = zzbep.zzck;
        if (((Boolean) zzba.zzc().zza(r8)).booleanValue() == false) goto L23;
        r7.put("plugin", zzfyv.zzc(zzu.zzo().zzn()));
        return;
    L23:
        return;
    L22:
        return;
    L5:
        r0 = "1";
        goto L6
    }
}
