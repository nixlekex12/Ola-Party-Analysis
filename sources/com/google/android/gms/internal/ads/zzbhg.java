package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Iterator;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzbhg extends RelativeLayout {
    private static final float[] zza = null;

    @Nullable
    private AnimationDrawable zzb;

    static {
        zza = new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f};
    }

    public zzbhg(Context r6, zzbhf r7, RelativeLayout.LayoutParams r8) {
        super(r6);
        Preconditions.checkNotNull(r7);
        ShapeDrawable r0 = new ShapeDrawable(new RoundRectShape(zza, null, null));
        r0.getPaint().setColor(r7.zzd());
        setLayoutParams(r8);
        setBackground(r0);
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(-2, -2);
        if (TextUtils.isEmpty(r7.zzg()) == true) goto L5;
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-2, -2);
        TextView r2 = new TextView(r6);
        r2.setLayoutParams(r1);
        r2.setId(1195835393);
        r2.setTypeface(Typeface.DEFAULT);
        r2.setText(r7.zzg());
        r2.setTextColor(r7.zze());
        r2.setTextSize(r7.zzf());
        com.google.android.gms.ads.internal.client.zzay.zzb();
        int r4 = com.google.android.gms.ads.internal.util.client.zzf.zzy(r6, 4);
        com.google.android.gms.ads.internal.client.zzay.zzb();
        r2.setPadding(r4, 0, com.google.android.gms.ads.internal.util.client.zzf.zzy(r6, 4), 0);
        addView(r2);
        r9.addRule(1, r2.getId());
    L5:
        ImageView r3 = new ImageView(r6);
        r3.setLayoutParams(r9);
        r3.setId(1195835394);
        List r10 = r7.zzi();
        if (r10 == null) goto L19;
        if (r10.size() <= 1) goto L19;
        this.zzb = new AnimationDrawable();
        Iterator r11 = r10.iterator();
    L11:
        if (r11.hasNext() == false) goto L17;
        this.zzb.addFrame((Drawable) ObjectWrapper.unwrap(((zzbhi) r11.next()).zzf()), r7.zzb());     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error while getting drawable.", e);
        goto L11
    L17:
        r3.setBackground(this.zzb);
    L24:
        addView(r3);
        return;
    L19:
        if (r10.size() != 1) goto L24;
        r3.setImageDrawable((Drawable) ObjectWrapper.unwrap(((zzbhi) r10.get(0)).zzf()));     // Catch: Exception -> L22
    L22:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error while getting drawable.", e);
        goto L24
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        AnimationDrawable r0 = this.zzb;
        if (r0 == null) goto L5;
        r0.start();
    L5:
        super.onAttachedToWindow();
    }
}
