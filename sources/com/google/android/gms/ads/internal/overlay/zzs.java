package com.google.android.gms.ads.internal.overlay;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;

/* JADX INFO: loaded from: classes2.dex */
public final class zzs extends FrameLayout implements View.OnClickListener {
    private final ImageButton zza;
    private final zzae zzb;

    public zzs(Context r5, zzr r6, @Nullable zzae r7) {
        super(r5);
        this.zzb = r7;
        setOnClickListener(this);
        ImageButton r8 = new ImageButton(r5);
        this.zza = r8;
        zzc();
        r8.setBackgroundColor(0);
        r8.setOnClickListener(this);
        zzay.zzb();
        int r1 = com.google.android.gms.ads.internal.util.client.zzf.zzy(r5, r6.zza);
        zzay.zzb();
        int r0 = com.google.android.gms.ads.internal.util.client.zzf.zzy(r5, 0);
        zzay.zzb();
        int r2 = com.google.android.gms.ads.internal.util.client.zzf.zzy(r5, r6.zzb);
        zzay.zzb();
        r8.setPadding(r1, r0, r2, com.google.android.gms.ads.internal.util.client.zzf.zzy(r5, r6.zzc));
        r8.setContentDescription("Interstitial close button");
        zzay.zzb();
        int r3 = com.google.android.gms.ads.internal.util.client.zzf.zzy(r5, (r6.zzd + r6.zza) + r6.zzb);
        zzay.zzb();
        addView(r8, new FrameLayout.LayoutParams(r3, com.google.android.gms.ads.internal.util.client.zzf.zzy(r5, r6.zzd + r6.zzc), 17));
        zzbeg r9 = zzbep.zzbd;
        long r10 = ((Long) zzba.zzc().zza(r9)).longValue();
        if (r10 > 0) goto L5;
        return;
    L5:
        zzbeg r4 = zzbep.zzbe;
        if (((Boolean) zzba.zzc().zza(r4)).booleanValue() == false) goto L8;
        zzq r11 = new zzq(this);
    L9:
        r8.setAlpha(0.0f);
        r8.animate().alpha(1.0f).setDuration(r10).setListener(r11);
        return;
    L8:
        r11 = null;
        goto L9
    }

    static /* bridge */ /* synthetic */ ImageButton zza(zzs r0) {
        return r0.zza;
    }

    private final void zzc() {
        zzbeg r0 = zzbep.zzbc;
        String r1 = (String) zzba.zzc().zza(r0);
        if (PlatformVersion.isAtLeastLollipop() == true) goto L5;
    L28:
        this.zza.setImageResource(R.drawable.btn_dialog);
        return;
    L5:
        if (TextUtils.isEmpty(r1) == true) goto L28;
        if ("default".equals(r1) == true) goto L28;
        Resources r2 = com.google.android.gms.ads.internal.zzu.zzo().zze();
        if (r2 == null) goto L26;
        Drawable r3 = null;
    L19:
        com.google.android.gms.ads.internal.util.client.zzm.zze("Close button resource not found, falling back to default.");
    L20:
        ImageButton r4 = this.zza;
        if (r3 != null) goto L24;
        r4.setImageResource(R.drawable.btn_dialog);
        return;
    L24:
        r4.setImageDrawable(r3);
        this.zza.setScaleType(ImageView.ScaleType.CENTER);
        return;
    L13:
        if ("white".equals(r1) == false) goto L16;
        r3 = r2.getDrawable(com.live.party.R.drawable.admob_close_button_white_circle_black_cross);     // Catch: Resources.NotFoundException -> L19
    L30:
        goto L20
    L16:
        if ("black".equals(r1) == false) goto L30;
        r3 = r2.getDrawable(com.live.party.R.drawable.admob_close_button_black_circle_white_cross);     // Catch: Resources.NotFoundException -> L19
        goto L30
    L26:
        this.zza.setImageResource(R.drawable.btn_dialog);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r1) {
        zzae r2 = this.zzb;
        if (r2 == null) goto L6;
        r2.zzj();
        return;
    }

    public final void zzb(boolean r5) {
        if (r5 == false) goto L7;
        this.zza.setVisibility(8);
        zzbeg r6 = zzbep.zzbd;
        if (((Long) zzba.zzc().zza(r6)).longValue() <= 0) goto L9;
        this.zza.animate().cancel();
        this.zza.clearAnimation();
        return;
    L9:
        return;
    L7:
        this.zza.setVisibility(0);
    }
}
