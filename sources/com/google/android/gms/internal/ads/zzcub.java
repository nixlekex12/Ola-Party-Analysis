package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcub extends FrameLayout implements ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    private final Context zza;
    private View zzb;

    private zzcub(Context r1) {
        super(r1);
        this.zza = r1;
    }

    public static zzcub zza(Context r4, View r5, zzfgt r6) {
        zzcub r0 = new zzcub(r4);
        if (r6.zzv.isEmpty() == true) goto L10;
        Resources r7 = r0.zza.getResources();
        if (r7 == null) goto L10;
        DisplayMetrics r8 = r7.getDisplayMetrics();
        if (r8 == null) goto L10;
        zzfgu r1 = (zzfgu) r6.zzv.get(0);
        float r3 = r1.zza;
        float r9 = r8.density;
        r0.setLayoutParams(new FrameLayout.LayoutParams((int) (r3 * r9), (int) (r1.zzb * r9)));
    L10:
        r0.zzb = r5;
        r0.addView(r5);
        com.google.android.gms.ads.internal.zzu.zzx();
        zzccv.zzb(r0, r0);
        com.google.android.gms.ads.internal.zzu.zzx();
        zzccv.zza(r0, r0);
        JSONObject r10 = r6.zzai;
        RelativeLayout r11 = new RelativeLayout(r0.zza);
        JSONObject r12 = r10.optJSONObject("header");
        if (r12 == null) goto L13;
        r0.zzc(r12, r11, 10);
    L13:
        JSONObject r13 = r10.optJSONObject("footer");
        if (r13 == null) goto L16;
        r0.zzc(r13, r11, 12);
    L16:
        r0.addView(r11);
        return r0;
    }

    private final int zzb(double r2) {
        com.google.android.gms.ads.internal.client.zzay.zzb();
        return com.google.android.gms.ads.internal.util.client.zzf.zzy(this.zza, (int) r2);
    }

    private final void zzc(JSONObject r7, RelativeLayout r8, int r9) {
        TextView r0 = new TextView(this.zza);
        r0.setTextColor(-1);
        r0.setBackgroundColor(-16777216);
        r0.setGravity(17);
        r0.setText(r7.optString("text", ""));
        r0.setTextSize((float) r7.optDouble("text_size", 11.0d));
        int r2 = zzb(r7.optDouble("padding", 0.0d));
        r0.setPadding(0, r2, 0, r2);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, zzb(r7.optDouble("height", 15.0d)));
        r3.addRule(r9);
        r8.addView(r0, r3);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int[] r0 = new int[2];
        getLocationInWindow(r0);
        this.zzb.setY(-r0[1]);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        int[] r0 = new int[2];
        getLocationInWindow(r0);
        this.zzb.setY(-r0[1]);
    }
}
