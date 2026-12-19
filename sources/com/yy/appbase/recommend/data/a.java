package com.yy.appbase.recommend.data;

import android.graphics.drawable.Drawable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.recommend.bean.h;
import com.yy.base.utils.i;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final h[] b = null;

    @NotNull
    private static final String[] c = null;

    static {
        a = new a();
        b = new h[]{new h(i.e("#9984FF"), i.e("#bdb4f8"), i.e("#d5d0f6")), new h(i.e("#FFAF5F"), i.e("#FFCE73"), i.e("#FFDEA2")), new h(i.e("#63DB9B"), i.e("#9debc3"), i.e("#c9f4de")), new h(i.e("#FF8585"), i.e("#FFB9CB"), i.e("#FFD1DD")), new h(i.e("#62BBFF"), i.e("#a9cffd"), i.e("#cce3ff"))};
        c = new String[]{"#9984FF", "#FFAF5F", "#63DB9B", "#FF8585", "#62BBFF"};
    }

    private a() {
    }

    @NotNull
    public final Drawable a(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.COLOR);
        String[] r0 = c;
        if (Intrinsics.c(r5, r0[0]) == false) goto L7;
        Drawable r6 = x0.e(R.drawable.bg_7052ff_corner_20);
        Intrinsics.checkNotNullExpressionValue(r6, "getDrawable(\n           …able.bg_7052ff_corner_20)");
        return r6;
    L7:
        if (Intrinsics.c(r5, r0[1]) == false) goto L11;
        Drawable r7 = x0.e(R.drawable.bg_ffb000_corner_20);
        Intrinsics.checkNotNullExpressionValue(r7, "getDrawable(\n           …able.bg_ffb000_corner_20)");
        return r7;
    L11:
        if (Intrinsics.c(r5, r0[2]) == false) goto L15;
        Drawable r8 = x0.e(R.drawable.bg_00c96a_corner_20);
        Intrinsics.checkNotNullExpressionValue(r8, "getDrawable(\n           …able.bg_00c96a_corner_20)");
        return r8;
    L15:
        if (Intrinsics.c(r5, r0[3]) == false) goto L19;
        Drawable r9 = x0.e(R.drawable.bg_ff5c5c_corner_20);
        Intrinsics.checkNotNullExpressionValue(r9, "getDrawable(\n           …able.bg_ff5c5c_corner_20)");
        return r9;
    L19:
        if (Intrinsics.c(r5, r0[4]) == false) goto L22;
        Drawable r10 = x0.e(R.drawable.bg_007cfe_corner_20);
        Intrinsics.checkNotNullExpressionValue(r10, "getDrawable(\n           …able.bg_007cfe_corner_20)");
        return r10;
    L22:
        Drawable r11 = x0.e(R.drawable.bg_7052ff_corner_20);
        Intrinsics.checkNotNullExpressionValue(r11, "getDrawable(\n           …able.bg_7052ff_corner_20)");
        return r11;
    }

    @NotNull
    public final String b(int r3) {
        String[] r0 = c;
        return r0[r3 % r0.length];
    }

    public final int c() {
        return i.e(b(2));
    }

    @NotNull
    public final h d(int r3) {
        h[] r0 = b;
        return r0[r3 % r0.length];
    }

    public final int e() {
        return i.e(b(3));
    }

    public final int f() {
        return i.e(b(1));
    }

    public final int g() {
        return i.e(b(4));
    }

    public final int h() {
        return i.e(b(0));
    }
}
