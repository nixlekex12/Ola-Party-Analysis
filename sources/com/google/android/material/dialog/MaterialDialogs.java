package com.google.android.material.dialog;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.android.material.internal.ThemeEnforcement;
import com.live.party.R;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
public class MaterialDialogs {
    private MaterialDialogs() {
    }

    @NonNull
    public static Rect getDialogBackgroundInsets(@NonNull Context r8, @AttrRes int r9, int r10) {
        TypedArray r11 = ThemeEnforcement.obtainStyledAttributes(r8, null, new int[]{R.attr.backgroundInsetBottom, R.attr.backgroundInsetEnd, R.attr.backgroundInsetStart, R.attr.backgroundInsetTop}, r9, r10, new int[0]);
        int r12 = r11.getDimensionPixelSize(2, r8.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_start));
        int r1 = r11.getDimensionPixelSize(3, r8.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_top));
        int r2 = r11.getDimensionPixelSize(1, r8.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_end));
        int r0 = r11.getDimensionPixelSize(0, r8.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_bottom));
        r11.recycle();
        if (r8.getResources().getConfiguration().getLayoutDirection() != 1) goto L6;
        r2 = r12;
        r12 = r2;
    L6:
        return new Rect(r12, r1, r2, r0);
    }

    @NonNull
    public static InsetDrawable insetDrawable(@Nullable Drawable r7, @NonNull Rect r8) {
        return new InsetDrawable(r7, r8.left, r8.top, r8.right, r8.bottom);
    }
}
