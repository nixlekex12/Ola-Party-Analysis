package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.Clock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfoa {
    private final zzelf zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;
    private final Context zze;
    private final zzfhg zzf;
    private final zzfhh zzg;
    private final Clock zzh;
    private final zzaxd zzi;

    public zzfoa(zzelf r1, VersionInfoParcel r2, String r3, String r4, Context r5, @Nullable zzfhg r6, @Nullable zzfhh r7, Clock r8, zzaxd r9) {
        this.zza = r1;
        this.zzb = r2.afmaVersion;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
    }

    static /* synthetic */ String zza(zzfhg r0) {
        return zzi(r0.zza);
    }

    static /* synthetic */ String zzb(zzfhg r0) {
        return zzi(r0.zzb);
    }

    public static final List zzf(int r3, int r4, List r5) {
        ArrayList r6 = new ArrayList();
        Iterator r7 = r5.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        r6.add(zzj((String) r7.next(), "@gw_mpe@", "2." + r4));
        goto L4
    L6:
        return r6;
    }

    public static final List zzg(List r3, String r4) {
        ArrayList r0 = new ArrayList();
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r0.add(zzj((String) r5.next(), "@gw_adnetstatus@", r4));
        goto L4
    L6:
        return r0;
    }

    public static final List zzh(List r4, long r5) {
        ArrayList r0 = new ArrayList();
        Iterator r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r0.add(zzj((String) r6.next(), "@gw_ttr@", Long.toString(r5, 10)));
        goto L4
    L6:
        return r0;
    }

    @Nullable
    private static String zzi(@Nullable String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L7;
        return "";
    L7:
        if (com.google.android.gms.ads.internal.util.client.zzl.zzk() == false) goto L10;
        return "fakeForAdDebugLog";
    L10:
        return r1;
    }

    private static String zzj(String r2, String r3, @Nullable String r4) {
        if (true != TextUtils.isEmpty(r4)) goto L6;
        r4 = "";
    L6:
        return r2.replaceAll(r3, r4);
    }

    public final List zzc(zzfhf r8, zzfgt r9, List r10) {
        return zzd(r8, r9, false, "", "", r10);
    }

    public final List zzd(zzfhf r7, @Nullable zzfgt r8, boolean r9, @Nullable String r10, @Nullable String r11, List r12) {
        ArrayList r0 = new ArrayList();
        Iterator r13 = r12.iterator();
    L4:
        if (r13.hasNext() == false) goto L31;
        boolean r1 = true;
        if (true == r9) goto L8;
        String r2 = "0";
    L9:
        String r3 = zzj(zzj(zzj((String) r13.next(), "@gw_adlocid@", r7.zza.zza.zzf), "@gw_adnetrefresh@", r2), "@gw_sdkver@", this.zzb);
        if (r8 == null) goto L12;
        r3 = zzcaw.zzc(zzj(zzj(zzj(r3, "@gw_qdata@", r8.zzz), "@gw_adnetid@", r8.zzy), "@gw_allocid@", r8.zzx), this.zze, r8.zzX, r8.zzax);
    L12:
        String r4 = zzj(zzj(zzj(zzj(r3, "@gw_adnetstatus@", this.zza.zzg()), "@gw_ttr@", Long.toString(this.zza.zza(), 10)), "@gw_seqnum@", this.zzc), "@gw_sessid@", this.zzd);
        boolean r5 = false;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzdx)).booleanValue() == true) goto L15;
    L17:
        boolean r6 = !TextUtils.isEmpty(r11);
        if (r5 == true) goto L21;
        if (r6 == false) goto L30;
    L23:
        if (this.zzi.zzf(Uri.parse(r4)) == false) goto L30;
        Uri.Builder r14 = Uri.parse(r4).buildUpon();
        if (r5 == false) goto L27;
        r14 = r14.appendQueryParameter("ms", r10);
    L27:
        if (r1 == false) goto L29;
        r14 = r14.appendQueryParameter("attok", r11);
    L29:
        r4 = r14.build().toString();
    L30:
        r0.add(r4);
        goto L4
    L21:
        r1 = r6;
        goto L23
    L15:
        if (TextUtils.isEmpty(r10) == true) goto L17;
        r5 = true;
        goto L17
    L8:
        r2 = "1";
        goto L9
    L31:
        return r0;
    }

    public final List zze(zzfgt r11, List r12, zzbyh r13) {
        ArrayList r0 = new ArrayList();
        long r1 = this.zzh.currentTimeMillis();
        String r3 = r13.zzc();     // Catch: RemoteException -> L17
        String r14 = Integer.toString(r13.zzb());     // Catch: RemoteException -> L17
        zzbeg r4 = zzbep.zzdy;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == false) goto L10;
        zzfhh r5 = this.zzg;
        if (r5 != null) goto L9;
        zzfyb r6 = zzfyb.zzc();
    L12:
        String r7 = (String) r6.zza(new zzfny()).zzb("");
        String r8 = (String) r6.zza(new zzfnz()).zzb("");
        Iterator r15 = r12.iterator();
    L14:
        if (r15.hasNext() == false) goto L16;
        r0.add(zzcaw.zzc(zzj(zzj(zzj(zzj(zzj(zzj((String) r15.next(), "@gw_rwd_userid@", Uri.encode(r7)), "@gw_rwd_custom_data@", Uri.encode(r8)), "@gw_tmstmp@", Long.toString(r1)), "@gw_rwd_itm@", Uri.encode(r3)), "@gw_rwd_amt@", r14), "@gw_sdkver@", this.zzb), this.zze, r11.zzX, r11.zzax));
        goto L14
    L16:
        return r0;
    L9:
        zzfhg r9 = r5.zza;
    L11:
        r6 = zzfyb.zzd(r9);
        goto L12
    L10:
        r9 = this.zzf;
    L17:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to determine award type and amount.", e);
        return r0;
    }
}
