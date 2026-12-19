package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfiq {
    public static com.google.android.gms.ads.internal.client.zze zza(Throwable r7) {
        if ((r7 instanceof zzehp) == false) goto L7;
        zzehp r8 = (zzehp) r7;
        return zzc(r8.zza(), r8.zzb());
    L7:
        if ((r7 instanceof zzdzd) == false) goto L14;
        if (r7.getMessage() != null) goto L12;
        return zzd(((zzdzd) r7).zza(), null, null);
    L12:
        return zzd(((zzdzd) r7).zza(), r7.getMessage(), null);
    L14:
        if ((r7 instanceof com.google.android.gms.ads.internal.util.zzba) == false) goto L18;
        com.google.android.gms.ads.internal.util.zzba r9 = (com.google.android.gms.ads.internal.util.zzba) r7;
        return new com.google.android.gms.ads.internal.client.zze(r9.zza(), zzfyv.zzc(r9.getMessage()), "com.google.android.gms.ads", null, null);
    L18:
        return zzd(1, null, null);
    }

    public static com.google.android.gms.ads.internal.client.zze zzb(Throwable r2, @Nullable zzehq r3) {
        com.google.android.gms.ads.internal.client.zze r4 = zza(r2);
        int r0 = r4.zza;
        if (r0 == 3) goto L5;
        if (r0 == 0) goto L5;
    L10:
        if (r3 == null) goto L12;
        r4.zze = r3.zzb();
    L12:
        return r4;
    L5:
        com.google.android.gms.ads.internal.client.zze r1 = r4.zzd;
        if (r1 == null) goto L10;
        if (r1.zzc.equals("com.google.android.gms.ads") == true) goto L10;
        r4.zzd = null;
        goto L10
    }

    public static com.google.android.gms.ads.internal.client.zze zzc(int r3, com.google.android.gms.ads.internal.client.zze r4) {
        if (r3 != 0) goto L5;
        throw null;
    L5:
        if (r3 != 8) goto L11;
        zzbeg r5 = zzbep.zziq;
        if (((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).intValue() > 0) goto L9;
        r3 = 8;
        goto L11
    L9:
        return r4;
    L11:
        return zzd(r3, null, r4);
    }

    public static com.google.android.gms.ads.internal.client.zze zzd(int r9, @Nullable String r10, @Nullable com.google.android.gms.ads.internal.client.zze r11) {
        int r0 = r9 - 1;
        if (r10 != null) goto L27;
        if (r9 == 0) goto L26;
        switch(r0) {
            case 1: goto L25;
            case 2: goto L24;
            case 3: goto L23;
            case 4: goto L22;
            case 5: goto L21;
            case 6: goto L20;
            case 7: goto L19;
            case 8: goto L18;
            case 9: goto L17;
            case 10: goto L16;
            case 11: goto L6;
            case 12: goto L14;
            case 13: goto L12;
            case 14: goto L11;
            case 15: goto L10;
            case 16: goto L9;
            case 17: goto L8;
            case 18: goto L7;
            default: goto L6;
        };
    L6:
        r10 = "Internal error.";
        goto L27
    L7:
        r10 = "Ad inspector cannot be opened because it is already open.";
        goto L27
    L8:
        r10 = "Ad inspector cannot be opened because the device is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information.";
        goto L27
    L9:
        r10 = "Ad inspector failed to load.";
        goto L27
    L10:
        r10 = "Ad inspector had an internal error.";
        goto L27
    L11:
        r10 = "Invalid ad string.";
        goto L27
    L12:
        r10 = "Mismatch request IDs.";
        goto L27
    L16:
        r10 = "The ad can not be shown when app is not in foreground.";
        goto L27
    L17:
        r10 = "The ad has already been shown.";
        goto L27
    L18:
        r10 = "The ad is not ready.";
        goto L27
    L19:
        r10 = "A mediation adapter failed to show the ad.";
        goto L27
    L20:
        r10 = "Invalid request: Invalid ad size.";
        goto L27
    L21:
        r10 = "Invalid request: Invalid ad unit ID.";
        goto L27
    L22:
        r10 = "Network error.";
        goto L27
    L23:
        r10 = "App ID missing.";
    L24:
        String r5 = "No fill.";
    L29:
        if (r9 == 0) goto L67;
        int r4 = 3;
        switch(r0) {
            case 0: goto L44;
            case 1: goto L43;
            case 2: goto L46;
            case 3: goto L42;
            case 4: goto L41;
            case 5: goto L43;
            case 6: goto L43;
            case 7: goto L40;
            case 8: goto L41;
            case 9: goto L43;
            case 10: goto L46;
            case 11: goto L44;
            case 12: goto L38;
            case 13: goto L36;
            case 14: goto L35;
            case 15: goto L44;
            case 16: goto L43;
            case 17: goto L41;
            case 18: goto L46;
            default: goto L33;
        };
    L35:
        r4 = 11;
        goto L46
    L36:
        r4 = 10;
        goto L46
    L40:
        r4 = 4;
        goto L46
    L41:
        r4 = 2;
        goto L46
    L42:
        r4 = 8;
        goto L46
    L43:
        r4 = 1;
        goto L46
    L44:
        r4 = 0;
        goto L46
    L33:
        switch(r9) {
            case 1: goto L64;
            case 2: goto L63;
            case 3: goto L62;
            case 4: goto L61;
            case 5: goto L60;
            case 6: goto L59;
            case 7: goto L58;
            case 8: goto L57;
            case 9: goto L56;
            case 10: goto L55;
            case 11: goto L54;
            case 12: goto L53;
            case 13: goto L52;
            case 14: goto L51;
            case 15: goto L50;
            case 16: goto L49;
            case 17: goto L48;
            case 18: goto L47;
            default: goto L34;
        };
    L34:
        String r12 = "AD_INSPECTOR_ALREADY_OPEN";
    L66:
        throw new AssertionError("Unknown SdkError: ".concat(r12));
    L47:
        r12 = "AD_INSPECTOR_NOT_IN_TEST_MODE";
        goto L66
    L48:
        r12 = "AD_INSPECTOR_FAILED_TO_LOAD";
        goto L66
    L49:
        r12 = "AD_INSPECTOR_INTERNAL_ERROR";
        goto L66
    L50:
        r12 = "INVALID_AD_STRING";
        goto L66
    L51:
        r12 = "REQUEST_ID_MISMATCH";
        goto L66
    L52:
        r12 = "MEDIATION_NO_FILL";
        goto L66
    L53:
        r12 = "INTERNAL_SHOW_ERROR";
        goto L66
    L54:
        r12 = "APP_NOT_FOREGROUND";
        goto L66
    L55:
        r12 = "AD_REUSED";
        goto L66
    L56:
        r12 = "NOT_READY";
        goto L66
    L57:
        r12 = "MEDIATION_SHOW_ERROR";
        goto L66
    L58:
        r12 = "INVALID_AD_SIZE";
        goto L66
    L59:
        r12 = "INVALID_AD_UNIT_ID";
        goto L66
    L60:
        r12 = "NETWORK_ERROR";
        goto L66
    L61:
        r12 = "APP_ID_MISSING";
        goto L66
    L62:
        r12 = "NO_FILL";
        goto L66
    L63:
        r12 = "INVALID_REQUEST";
        goto L66
    L64:
        r12 = "INTERNAL_ERROR";
        goto L66
    L38:
        if (((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzit)).intValue() > 0) goto L46;
        r4 = 9;
    L46:
        return new com.google.android.gms.ads.internal.client.zze(r4, r5, "com.google.android.gms.ads", r11, null);
    L67:
        throw null;
    L25:
        r10 = "Invalid request.";
        goto L27
    L14:
        if (((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzit)).intValue() > 0) goto L24;
        r10 = "The mediation adapter did not return an ad.";
        goto L27
    L26:
        throw null;
    L27:
        r5 = r10;
        goto L29
    }
}
