package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeha implements zzehb {
    public zzeha() {
    }

    static /* synthetic */ zzehg zzc(String r2, String r3, String r4, zzehc r5, String r6, WebView r7, String r8, String r9, zzehd r10) {
        zzfow r11 = zzfow.zza("Google", r3);
        zzfov r12 = zzp("javascript");
        zzfoo r13 = zzn(r5.toString());
        zzfov r14 = zzfov.zzc;
        if (r12 != r14) goto L7;
        String r15 = "Omid html session error; Unable to parse impression owner: javascript";
    L5:
        com.google.android.gms.ads.internal.util.client.zzm.zzj(r15);
        return null;
    L7:
        if (r13 != null) goto L10;
        String r16 = String.valueOf(r5);
        String r17 = "Omid html session error; Unable to parse creative type: ";
    L9:
        r15 = r17.concat(r16);
        goto L5
    L10:
        zzfov r18 = zzp(r6);
        if (r13 != zzfoo.zzd) goto L14;
        if (r18 != r14) goto L14;
        r16 = String.valueOf(r6);
        r17 = "Omid html session error; Video events owner unknown for video creative: ";
    L14:
        zzfol r19 = zzfol.zzb(r11, r7, r8, "");
        return new zzehg(zzfoj.zza(zzfok.zza(r13, zzo(r10.toString()), r12, r18, true), r19), r19);
    }

    static /* synthetic */ zzehg zzd(String r2, String r3, String r4, String r5, zzehc r6, WebView r7, String r8, String r9, zzehd r10) {
        zzfow r11 = zzfow.zza(r2, r3);
        zzfov r12 = zzp("javascript");
        zzfov r13 = zzp(r5);
        zzfoo r14 = zzn(r6.toString());
        zzfov r0 = zzfov.zzc;
        if (r12 != r0) goto L7;
        String r15 = "Omid js session error; Unable to parse impression owner: javascript";
    L5:
        com.google.android.gms.ads.internal.util.client.zzm.zzj(r15);
        return null;
    L7:
        if (r14 != null) goto L11;
        String r16 = String.valueOf(r6);
        String r17 = "Omid js session error; Unable to parse creative type: ";
    L9:
        r15 = r17.concat(r16);
        goto L5
    L11:
        if (r14 != zzfoo.zzd) goto L14;
        if (r13 != r0) goto L14;
        r16 = String.valueOf(r5);
        r17 = "Omid js session error; Video events owner unknown for video creative: ";
    L14:
        zzfol r18 = zzfol.zzc(r11, r7, r8, "");
        return new zzehg(zzfoj.zza(zzfok.zza(r14, zzo(r10.toString()), r12, r13, true), r18), r18);
    }

    @Nullable
    private static zzfoo zzn(String r4) {
        int r0 = r4.hashCode();
        if (r0 == (-382745961)) goto L16;
        if (r0 == 112202875) goto L13;
        if (r0 == 714893483) goto L10;
    L18:
        byte r5 = -1;
    L19:
        if (r5 == 0) goto L29;
        if (r5 == 1) goto L27;
        if (r5 == 2) goto L25;
        return null;
    L25:
        return zzfoo.zzd;
    L27:
        return zzfoo.zzc;
    L29:
        return zzfoo.zzb;
    L10:
        if (r4.equals("nativeDisplay") == false) goto L18;
        r5 = 1;
        goto L19
    L13:
        if (r4.equals("video") == false) goto L18;
        r5 = 2;
        goto L19
    L16:
        if (r4.equals("htmlDisplay") == false) goto L18;
        r5 = 0;
        goto L19
    }

    private static zzfor zzo(String r4) {
        int r0 = r4.hashCode();
        if (r0 == (-1104128070)) goto L16;
        if (r0 == 1318088141) goto L13;
        if (r0 == 1988248512) goto L10;
    L18:
        byte r5 = -1;
    L19:
        if (r5 == 0) goto L29;
        if (r5 == 1) goto L27;
        if (r5 == 2) goto L25;
        return zzfor.zzb;
    L25:
        return zzfor.zze;
    L27:
        return zzfor.zza;
    L29:
        return zzfor.zzd;
    L10:
        if (r4.equals("onePixel") == false) goto L18;
        r5 = 2;
        goto L19
    L13:
        if (r4.equals("definedByJavascript") == false) goto L18;
        r5 = 1;
        goto L19
    L16:
        if (r4.equals("beginToRender") == false) goto L18;
        r5 = 0;
        goto L19
    }

    private static zzfov zzp(@Nullable String r1) {
        if ("native".equals(r1) == false) goto L7;
        return zzfov.zza;
    L7:
        if ("javascript".equals(r1) == false) goto L11;
        return zzfov.zzb;
    L11:
        return zzfov.zzc;
    }

    @Nullable
    private static final Object zzq(zzegz r2) {
        return r2.zza();
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzv(e, "omid exception");
        return null;
    }

    private static final void zzr(Runnable r2) {
        r2.run();     // Catch: RuntimeException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzv(e, "omid exception");
    }

    @Override // com.google.android.gms.internal.ads.zzehb
    @Nullable
    public final zzehg zza(final String r12, final WebView r13, String r14, String r15, @Nullable final String r16, final zzehd r17, final zzehc r18, @Nullable final String r19) {
        zzbeg r0 = zzbep.zzeZ;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
        return null;
    L5:
        if (zzfoh.zzb() == false) goto L11;
        final String r2 = "Google";
        final String r4 = "javascript";
        final String r9 = "";
        return (zzehg) zzq(new zzegp(r2, r12, r4, r18, r16, r13, r19, r9, r17));
    L11:
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzehb
    @Nullable
    public final zzehg zzb(final String r12, final WebView r13, String r14, String r15, @Nullable final String r16, final String r17, final zzehd r18, final zzehc r19, @Nullable final String r20) {
        zzbeg r0 = zzbep.zzeZ;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
        return null;
    L5:
        if (zzfoh.zzb() == false) goto L11;
        final String r4 = "javascript";
        final String r9 = "";
        return (zzehg) zzq(new zzegs(r17, r12, r4, r16, r19, r13, r20, r9, r18));
    L11:
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzehb
    @Nullable
    public final zzfou zze(final VersionInfoParcel r2, final WebView r3, boolean r4) {
        final boolean r0 = true;
        return (zzfou) zzq(new zzegx(r2, r3, r0));
    }

    @Override // com.google.android.gms.internal.ads.zzehb
    @Nullable
    public final String zzf(Context r2) {
        zzbeg r3 = zzbep.zzeZ;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue() == true) goto L7;
        return null;
    L7:
        return (String) zzq(new zzegv());
    }

    @Override // com.google.android.gms.internal.ads.zzehb
    public final void zzg(final zzfoj r2, final View r3) {
        zzr(new zzego(r2, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzehb
    public final void zzh(final zzfou r2, final View r3) {
        zzr(new zzegu(r2, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzehb
    public final void zzi(final zzfoj r2) {
        zzr(new zzegy(r2));
    }

    @Override // com.google.android.gms.internal.ads.zzehb
    public final void zzj(final zzfoj r2, final View r3) {
        zzr(new zzegq(r2, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzehb
    public final void zzk(final zzfoj r3) {
        zzbeg r0 = zzbep.zzeZ;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
        return;
    L5:
        if (zzfoh.zzb() == false) goto L10;
        Objects.requireNonNull(r3);
        zzr(new zzegr(r3));
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzehb
    public final boolean zzl(final Context r3) {
        zzbeg r0 = zzbep.zzeZ;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L6;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Omid flag is disabled");
        return false;
    L6:
        Boolean r4 = (Boolean) zzq(new zzegt(r3));
        if (r4 != null) goto L9;
    L12:
        return false;
    L9:
        if (r4.booleanValue() == false) goto L12;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzehb
    public final void zzm(final zzfou r2, final zzchs r3) {
        zzr(new zzegw(r2, r3));
    }
}
