package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.live.party.R;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdyy {
    zzdyy() {
    }

    public static final void zza(Context r1, ViewGroup r2, AdView r3) {
        LinearLayout r0 = new LinearLayout(r1);
        r0.setTag("layout");
        zzf(r0, -1, -1);
        r0.setGravity(17);
        r0.addView(r3);
        r3.setTag("ad_view");
        r2.addView(r0);
    }

    public static final void zzb(Context r4, ViewGroup r5, NativeAd r6) {
        NativeAdView r0 = new NativeAdView(r4);
        r0.setTag("ad_view_tag");
        zzf(r0, -1, -1);
        r5.addView(r0);
        LinearLayout r7 = new LinearLayout(r4);
        r7.setTag("layout_tag");
        r7.setOrientation(1);
        zzf(r7, -1, -1);
        r7.setBackgroundColor(-1);
        r0.addView(r7);
        Resources r1 = com.google.android.gms.ads.internal.zzu.zzo().zze();
        if (r1 != null) goto L5;
        String r2 = "Headline";
    L6:
        r7.addView(zzc(r4, r2, "headline_header_tag"));
        View r3 = zzd(r4, zzfyv.zzc(r6.getHeadline()), "headline_tag");
        r0.setHeadlineView(r3);
        r7.addView(r3);
        if (r1 != null) goto L9;
        String r8 = "Body";
    L10:
        r7.addView(zzc(r4, r8, "body_header_tag"));
        View r9 = zzd(r4, zzfyv.zzc(r6.getBody()), "body_tag");
        r0.setBodyView(r9);
        r7.addView(r9);
        if (r1 != null) goto L13;
        String r10 = "Media View";
    L14:
        r7.addView(zzc(r4, r10, "media_view_header_tag"));
        MediaView r11 = new MediaView(r4);
        r11.setTag("media_view_tag");
        r0.setMediaView(r11);
        r7.addView(r11);
        r0.setNativeAd(r6);
        return;
    L13:
        r10 = r1.getString(R.string.native_media_view);
        goto L14
    L9:
        r8 = r1.getString(R.string.native_body);
        goto L10
    L5:
        r2 = r1.getString(R.string.native_headline);
        goto L6
    }

    private static TextView zzc(Context r6, String r7, String r8) {
        return zze(r6, r7, android.R.style.TextAppearance.Small, -9210245, 0.0f, r8);
    }

    private static TextView zzd(Context r6, String r7, String r8) {
        return zze(r6, r7, android.R.style.TextAppearance.Medium, -16777216, 12.0f, r8);
    }

    private static TextView zze(Context r3, String r4, int r5, int r6, float r7, String r8) {
        TextView r0 = new TextView(r3);
        r0.setTag(r8);
        zzf(r0, -2, -2);
        ViewGroup.LayoutParams r9 = r0.getLayoutParams();
        if (r9 != null) goto L5;
        r9 = new TableRow.LayoutParams();
    L5:
        ViewGroup.MarginLayoutParams r1 = new ViewGroup.MarginLayoutParams(r9);
        r1.bottomMargin = (int) TypedValue.applyDimension(1, r7, r0.getResources().getDisplayMetrics());
        r0.setLayoutParams(r1);
        r0.setTextAppearance(r3, r5);
        r0.setTextColor(r6);
        r0.setText(r4);
        return r0;
    }

    private static void zzf(View r2, int r3, int r4) {
        ViewGroup.LayoutParams r0 = r2.getLayoutParams();
        if (r0 != null) goto L5;
        r0 = new TableRow.LayoutParams();
    L5:
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(r0);
        r1.height = r3;
        r1.width = r4;
        r2.setLayoutParams(r1);
    }
}
