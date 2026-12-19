package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "SafeBrowsingConfigParcelCreator")
@SafeParcelable.Reserved({1})
public final class zzcac extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzcac> CREATOR = null;

    @SafeParcelable.Field(id = 2)
    public final String zza;

    @SafeParcelable.Field(id = 3)
    public final String zzb;

    @SafeParcelable.Field(id = 4)
    public final boolean zzc;

    @SafeParcelable.Field(id = 5)
    public final boolean zzd;

    @SafeParcelable.Field(id = 6)
    public final List zze;

    @SafeParcelable.Field(id = 7)
    public final boolean zzf;

    @SafeParcelable.Field(id = 8)
    public final boolean zzg;

    @SafeParcelable.Field(id = 9)
    public final List zzh;

    static {
        CREATOR = new zzcad();
    }

    @SafeParcelable.Constructor
    public zzcac(@SafeParcelable.Param(id = 2) String r1, @SafeParcelable.Param(id = 3) String r2, @SafeParcelable.Param(id = 4) boolean r3, @SafeParcelable.Param(id = 5) boolean r4, @SafeParcelable.Param(id = 6) List r5, @SafeParcelable.Param(id = 7) boolean r6, @SafeParcelable.Param(id = 8) boolean r7, @SafeParcelable.Param(id = 9) List r8) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        if (r8 != null) goto L5;
        r8 = new ArrayList();
    L5:
        this.zzh = r8;
    }

    @Nullable
    public static zzcac zza(JSONObject r11) throws JSONException {
        String r3 = r11.optString("click_string", "");
        String r4 = r11.optString("report_url", "");
        boolean r5 = r11.optBoolean("rendered_ad_enabled", false);
        boolean r6 = r11.optBoolean("non_malicious_reporting_enabled", false);
        List r7 = com.google.android.gms.ads.internal.util.zzbw.zzc(r11.optJSONArray("allowed_headers"), null);
        List r10 = com.google.android.gms.ads.internal.util.zzbw.zzc(r11.optJSONArray("webview_permissions"), null);
        return new zzcac(r3, r4, r5, r6, r7, r11.optBoolean("protection_enabled", false), r11.optBoolean("malicious_reporting_enabled", false), r10);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        String r6 = this.zza;
        int r0 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 2, r6, false);
        SafeParcelWriter.writeString(r4, 3, this.zzb, false);
        SafeParcelWriter.writeBoolean(r4, 4, this.zzc);
        SafeParcelWriter.writeBoolean(r4, 5, this.zzd);
        SafeParcelWriter.writeStringList(r4, 6, this.zze, false);
        SafeParcelWriter.writeBoolean(r4, 7, this.zzf);
        SafeParcelWriter.writeBoolean(r4, 8, this.zzg);
        SafeParcelWriter.writeStringList(r4, 9, this.zzh, false);
        SafeParcelWriter.finishObjectHeader(r4, r0);
    }
}
