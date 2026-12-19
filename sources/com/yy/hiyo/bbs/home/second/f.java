package com.yy.hiyo.bbs.home.second;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import com.yy.appbase.extensions.CommonExtensionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    @NotNull
    private static final GradientDrawable a = null;

    @NotNull
    private static final GradientDrawable b = null;

    @NotNull
    private static final GradientDrawable c = null;

    @NotNull
    private static final GradientDrawable d = null;

    @NotNull
    private static final GradientDrawable e = null;

    @NotNull
    private static final GradientDrawable f = null;

    static {
        GradientDrawable r0 = new GradientDrawable();
        Double r1 = Double.valueOf(8.0d);
        r0.setCornerRadius(CommonExtensionsKt.d(r1).floatValue());
        r0.setGradientType(0);
        r0.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        r0.setColors(new int[]{Color.parseColor("#5FEED9"), Color.parseColor("#55DFAF")});
        a = r0;
        GradientDrawable r2 = new GradientDrawable();
        r2.setCornerRadius(CommonExtensionsKt.d(r1).floatValue());
        r2.setGradientType(0);
        r2.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        r2.setColors(new int[]{Color.parseColor("#2ACBFF"), Color.parseColor("#3EBAFF")});
        b = r2;
        GradientDrawable r3 = new GradientDrawable();
        r3.setCornerRadius(CommonExtensionsKt.d(r1).floatValue());
        r3.setGradientType(0);
        r3.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        r3.setColors(new int[]{Color.parseColor("#FF748F"), Color.parseColor("#FF85C3")});
        c = r3;
        GradientDrawable r4 = new GradientDrawable();
        r4.setCornerRadius(CommonExtensionsKt.d(r1).floatValue());
        r4.setGradientType(0);
        r4.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        r4.setColors(new int[]{Color.parseColor("#FFC717"), Color.parseColor("#FF9E17")});
        d = r4;
        GradientDrawable r5 = new GradientDrawable();
        r5.setCornerRadius(CommonExtensionsKt.d(r1).floatValue());
        r5.setGradientType(0);
        r5.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        r5.setColors(new int[]{Color.parseColor("#FDA5FF"), Color.parseColor("#CE54FF")});
        e = r5;
        GradientDrawable r6 = new GradientDrawable();
        r6.setCornerRadius(CommonExtensionsKt.d(r1).floatValue());
        r6.setGradientType(0);
        r6.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        r6.setColors(new int[]{Color.parseColor("#C9A3FF"), Color.parseColor("#A896FF")});
        f = r6;
    }

    public static final /* synthetic */ GradientDrawable a() {
        return a;
    }

    public static final /* synthetic */ GradientDrawable b() {
        return c;
    }

    public static final /* synthetic */ GradientDrawable c() {
        return d;
    }

    public static final /* synthetic */ GradientDrawable d() {
        return b;
    }

    public static final /* synthetic */ GradientDrawable e() {
        return e;
    }

    public static final /* synthetic */ GradientDrawable f() {
        return f;
    }
}
