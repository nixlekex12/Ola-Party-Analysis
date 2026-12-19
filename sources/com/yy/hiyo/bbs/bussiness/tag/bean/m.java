package com.yy.hiyo.bbs.bussiness.tag.bean;

import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.live.party.R;
import com.yy.hiyo.bbs.base.bean.e0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
public final class m implements e0 {
    private final int a;
    private final int b;
    private final int c;

    public m() {
        this(0, 0, 0, 7, null);
    }

    public m(@StringRes int r1, @DrawableRes int r2, @ColorRes int r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public /* synthetic */ m(int r1, int r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = R.string.title_discover_more_fun_people;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = R.drawable.shape_ffffff_20_corner;
    L9:
        if ((r4 & 4) == 0) goto L11;
        r3 = R.color.color_333333;
    L11:
        this(r1, r2, r3);
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.c;
    }

    public final int c() {
        return this.a;
    }
}
