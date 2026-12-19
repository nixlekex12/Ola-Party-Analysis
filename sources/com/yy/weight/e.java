package com.yy.weight;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class e {
    public static void a(TextView r0, @DrawableRes int r1, @DrawableRes int r2, @DrawableRes int r3, @DrawableRes int r4) {
        r0.setCompoundDrawablesRelativeWithIntrinsicBounds(r1, r2, r3, r4);
    }

    public static void b(TextView r0, @Nullable Drawable r1, @Nullable Drawable r2, @Nullable Drawable r3, @Nullable Drawable r4) {
        r0.setCompoundDrawablesRelativeWithIntrinsicBounds(r1, r2, r3, r4);
    }

    public static void c(ViewGroup.MarginLayoutParams r0, int r1, int r2, int r3, int r4) {
        r0.setMarginStart(r1);
        r0.setMarginEnd(r3);
        r0.topMargin = r2;
        r0.bottomMargin = r4;
    }

    public static void d(View r0, int r1, int r2, int r3, int r4) {
        r0.setPaddingRelative(r1, r2, r3, r4);
    }

    public static void e(ViewGroup.MarginLayoutParams r1) {
        r1.setMarginStart(r1.leftMargin);
        r1.setMarginEnd(r1.rightMargin);
    }
}
