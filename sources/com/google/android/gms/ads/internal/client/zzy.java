package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.gms.ads.AdSize;
import com.live.party.R;

/* JADX INFO: loaded from: classes2.dex */
public final class zzy {
    private final AdSize[] zza;
    private final String zzb;

    public zzy(Context r5, AttributeSet r6) {
        TypedArray r7 = r5.getResources().obtainAttributes(r6, new int[]{R.attr.adSize, R.attr.adSizes, R.attr.adUnitId});
        String r8 = r7.getString(0);
        String r1 = r7.getString(1);
        boolean r2 = !TextUtils.isEmpty(r8);
        boolean r0 = true ^ TextUtils.isEmpty(r1);
        if (r2 == false) goto L6;
        if (r0 == true) goto L6;
        this.zza = zzc(r8);
    L9:
        String r9 = r7.getString(2);
        this.zzb = r9;
        r7.recycle();
        if (TextUtils.isEmpty(r9) == true) goto L13;
        return;
    L13:
        throw new IllegalArgumentException("Required XML attribute \"adUnitId\" was missing.");
    L6:
        if (r2 == true) goto L14;
        if (r0 == false) goto L14;
        this.zza = zzc(r1);
    L14:
        r7.recycle();
        if (r2 == false) goto L19;
        throw new IllegalArgumentException("Either XML attribute \"adSize\" or XML attribute \"supportedAdSizes\" should be specified, but not both.");
    L19:
        throw new IllegalArgumentException("Required XML attribute \"adSize\" was missing.");
    }

    private static AdSize[] zzc(String r12) {
        String[] r0 = r12.split("\\s*,\\s*");
        int r1 = r0.length;
        AdSize[] r2 = new AdSize[r1];
        int r4 = 0;
    L4:
        if (r4 >= r0.length) goto L49;
        String r5 = r0[r4].trim();
        if (r5.matches("^(\\d+|FULL_WIDTH)\\s*[xX]\\s*(\\d+|AUTO_HEIGHT)$") == false) goto L20;
        String[] r7 = r5.split("[xX]");
        r7[0] = r7[0].trim();
        r7[1] = r7[1].trim();
        if ("FULL_WIDTH".equals(r7[0]) == false) goto L11;
        int r9 = -1;
    L13:
        if ("AUTO_HEIGHT".equals(r7[1]) == false) goto L15;
        int r6 = -2;
    L16:
        r2[r4] = new AdSize(r9, r6);
    L46:
        r4 = r4 + 1;
        goto L4
    L15:
        r6 = Integer.parseInt(r7[1]);     // Catch: NumberFormatException -> L17
        goto L16
    L11:
        r9 = Integer.parseInt(r7[0]);     // Catch: NumberFormatException -> L17
    L18:
        throw new IllegalArgumentException("Could not parse XML attribute \"adSize\": ".concat(r5));
    L20:
        if ("BANNER".equals(r5) == false) goto L23;
        r2[r4] = AdSize.BANNER;
        goto L46
    L23:
        if ("LARGE_BANNER".equals(r5) == false) goto L26;
        r2[r4] = AdSize.LARGE_BANNER;
        goto L46
    L26:
        if ("FULL_BANNER".equals(r5) == false) goto L29;
        r2[r4] = AdSize.FULL_BANNER;
        goto L46
    L29:
        if ("LEADERBOARD".equals(r5) == false) goto L32;
        r2[r4] = AdSize.LEADERBOARD;
        goto L46
    L32:
        if ("MEDIUM_RECTANGLE".equals(r5) == false) goto L35;
        r2[r4] = AdSize.MEDIUM_RECTANGLE;
        goto L46
    L35:
        if ("SMART_BANNER".equals(r5) == false) goto L38;
        r2[r4] = AdSize.SMART_BANNER;
        goto L46
    L38:
        if ("WIDE_SKYSCRAPER".equals(r5) == false) goto L41;
        r2[r4] = AdSize.WIDE_SKYSCRAPER;
        goto L46
    L41:
        if ("FLUID".equals(r5) == false) goto L44;
        r2[r4] = AdSize.FLUID;
        goto L46
    L44:
        if ("ICON".equals(r5) == false) goto L48;
        r2[r4] = AdSize.zza;
        goto L46
    L48:
        throw new IllegalArgumentException("Could not parse XML attribute \"adSize\": ".concat(r5));
    L49:
        if (r1 == 0) goto L52;
        return r2;
    L52:
        throw new IllegalArgumentException("Could not parse XML attribute \"adSize\": ".concat(r12));
    }

    public final String zza() {
        return this.zzb;
    }

    public final AdSize[] zzb(boolean r2) {
        if (r2 == true) goto L9;
        if (this.zza.length == 1) goto L9;
        throw new IllegalArgumentException("The adSizes XML attribute is only allowed on PublisherAdViews.");
    L9:
        return this.zza;
    }
}
