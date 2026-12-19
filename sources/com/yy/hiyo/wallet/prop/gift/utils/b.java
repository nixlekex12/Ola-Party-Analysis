package com.yy.hiyo.wallet.prop.gift.utils;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import com.live.party.R;
import com.yy.base.utils.e0;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    @NotNull
    public static final b a = null;

    @Nullable
    private static int[] b;

    @NotNull
    private static final int[] c = null;

    @NotNull
    private static final int[] d = null;

    @NotNull
    private static final int[] e = null;

    static {
        a = new b();
        c = new int[]{R.drawable.combo_yellow_0, R.drawable.combo_yellow_1, R.drawable.combo_yellow_2, R.drawable.combo_yellow_3, R.drawable.combo_yellow_4, R.drawable.combo_yellow_5, R.drawable.combo_yellow_6, R.drawable.combo_yellow_7, R.drawable.combo_yellow_8, R.drawable.combo_yellow_9};
        d = new int[]{R.drawable.combo_white_0, R.drawable.combo_white_1, R.drawable.combo_white_2, R.drawable.combo_white_3, R.drawable.combo_white_4, R.drawable.combo_white_5, R.drawable.combo_white_6, R.drawable.combo_white_7, R.drawable.combo_white_8, R.drawable.combo_white_9};
        e = new int[]{R.drawable.number_0, R.drawable.number_1, R.drawable.number_2, R.drawable.number_3, R.drawable.number_4, R.drawable.number_5, R.drawable.number_6, R.drawable.number_7, R.drawable.number_8, R.drawable.number_9};
    }

    private b() {
    }

    private final void a(SpannableStringBuilder r2, int r3, int r4, int r5, int r6, int r7) {
        Drawable r8 = x0.e(r5);
        r8.setBounds(0, 0, e(r3, r8.getIntrinsicWidth()), e(r4, r8.getIntrinsicHeight()));
        r2.setSpan(new ImageSpan(r8), r6, r7, 34);
    }

    private final ImageSpan d(int r2, int[] r3, int r4, int r5) {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r2 >= r3.length) goto L10;
        Drawable r6 = x0.e(r3[r2]);
        r6.setBounds(0, 0, e(r4, r6.getIntrinsicWidth()), e(r5, r6.getIntrinsicHeight()));
        return new ImageSpan(r6);
    L10:
        return null;
    }

    private final int e(int r1, int r2) {
        if (r1 <= 0) goto L4;
        return r1;
    L4:
        return r2;
    }

    @Nullable
    public final SpannableStringBuilder b(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "num");
        return c(r2, r3, -1, -1);
    }

    @Nullable
    public final SpannableStringBuilder c(@NotNull String r16, int r17, int r18, int r19) {
        Intrinsics.checkNotNullParameter(r16, "num");
        SpannableStringBuilder r14 = new SpannableStringBuilder();
        if (r17 != 1) goto L7;
        r14.append("x");
        a(r14, r18, r19, R.drawable.combo, 0, 1);
        return r14;
    L7:
        if (e0.i() == false) goto L9;
        r14.append(r16).append("x");
    L10:
        String r8 = r14.toString();
        Intrinsics.checkNotNullExpressionValue(r8, "spannableString.toString()");
        int r12 = h.h0(r8, "x", 0, false, 6, null);
        String r1 = r14.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "spannableString.toString()");
        int r0 = h.h0(r1, r16, 0, false, 6, null);
        if (r17 != 2) goto L13;
        b = d;
        int r11 = R.drawable.combo_white_x;
    L20:
        a(r14, r18, r19, r11, r12, r12 + 1);
    L21:
        int r2 = 0;
        int r3 = r16.length();
    L22:
        if (r2 >= r3) goto L25;
        int r4 = r2 + r0;
        Integer r5 = Integer.valueOf(String.valueOf(r14.charAt(r4)));
        Intrinsics.checkNotNullExpressionValue(r5, "number");
        r14.setSpan(d(r5.intValue(), b, r18, r19), r4, r4 + 1, 17);
        r2 = r2 + 1;
        goto L22
    L25:
        return r14;
    L13:
        if (r17 != 3) goto L15;
        b = e;
        r11 = R.drawable.number_x;
        goto L20
    L15:
        if (r17 != 4) goto L21;
        b = c;
        r11 = R.drawable.combo_yellow_x;
        goto L20
    L9:
        r14.append("x").append(r16);
        goto L10
    }

    @NotNull
    public final SpannableStringBuilder f(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "num");
        SpannableStringBuilder r6 = new SpannableStringBuilder();
        r6.append("combo ");
        r6.setSpan(new ForegroundColorSpan(Color.parseColor("#FFEF16")), 0, 6, 17);
        return r6;
    }

    @NotNull
    public final SpannableStringBuilder g(@NotNull String r5, int r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r5, "num");
        Intrinsics.checkNotNullParameter(r7, "textColor");
        SpannableStringBuilder r0 = new SpannableStringBuilder();
        if (e0.i() == false) goto L5;
        r0.append(r5).append("x");
    L6:
        int r8 = r5.length() + 1;
        r0.setSpan(new ForegroundColorSpan(Color.parseColor(r7)), 0, r8, 17);
        r0.setSpan(new AbsoluteSizeSpan(r6, true), 0, r8, 17);
        return r0;
    L5:
        r0.append("x").append(r5);
        goto L6
    }
}
