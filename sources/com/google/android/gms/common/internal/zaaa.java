package com.google.android.gms.common.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.Button;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.DeviceProperties;

/* JADX INFO: loaded from: classes2.dex */
public final class zaaa extends Button {
    public zaaa(Context r2, @Nullable AttributeSet r3) {
        super(r2, null, R.attr.buttonStyle);
    }

    private static final int zab(int r0, int r1, int r2, int r3) {
        if (r0 != 0) goto L4;
        return r1;
    L4:
        if (r0 != 1) goto L6;
        return r2;
    L6:
        if (r0 != 2) goto L9;
        return r3;
    L9:
        throw new IllegalStateException("Unknown color scheme: " + r0);
    }

    public final void zaa(Resources r6, int r7, int r8) {
        setTypeface(Typeface.DEFAULT_BOLD);
        setTextSize(14.0f);
        int r0 = (int) ((r6.getDisplayMetrics().density * 48.0f) + 0.5f);
        setMinHeight(r0);
        setMinWidth(r0);
        int r1 = zab(r8, com.live.party.R.drawable.common_google_signin_btn_icon_dark, com.live.party.R.drawable.common_google_signin_btn_icon_light, com.live.party.R.drawable.common_google_signin_btn_icon_light);
        int r2 = zab(r8, com.live.party.R.drawable.common_google_signin_btn_text_dark, com.live.party.R.drawable.common_google_signin_btn_text_light, com.live.party.R.drawable.common_google_signin_btn_text_light);
        if (r7 == 0) goto L9;
        if (r7 == 1) goto L9;
        if (r7 != 2) goto L8;
    L10:
        Drawable r3 = androidx.core.graphics.drawable.a.r(r6.getDrawable(r1));
        androidx.core.graphics.drawable.a.o(r3, r6.getColorStateList(com.live.party.R.color.common_google_signin_btn_tint));
        androidx.core.graphics.drawable.a.p(r3, PorterDuff.Mode.SRC_ATOP);
        setBackgroundDrawable(r3);
        setTextColor((ColorStateList) Preconditions.checkNotNull(r6.getColorStateList(zab(r8, com.live.party.R.color.common_google_signin_btn_text_dark, com.live.party.R.color.common_google_signin_btn_text_light, com.live.party.R.color.common_google_signin_btn_text_light))));
        if (r7 == 0) goto L18;
        if (r7 == 1) goto L17;
        if (r7 != 2) goto L16;
        setText(null);
    L20:
        setTransformationMethod(null);
        if (DeviceProperties.isWearable(getContext()) == false) goto L24;
        setGravity(19);
        return;
    L24:
        return;
    L16:
        throw new IllegalStateException("Unknown button size: " + r7);
    L17:
        int r9 = com.live.party.R.string.common_signin_button_text_long;
    L19:
        setText(r6.getString(r9));
        goto L20
    L18:
        r9 = com.live.party.R.string.common_signin_button_text;
        goto L19
    L8:
        throw new IllegalStateException("Unknown button size: " + r7);
    L9:
        r1 = r2;
        goto L10
    }
}
