package com.yy.weight.span;

import android.content.res.ColorStateList;
import android.text.style.TextAppearanceSpan;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes10.dex */
public class f {

    @Dimension
    private int a;

    @ColorInt
    private int b;
    private boolean c;

    private f() {
    }

    public static f d() {
        return new f();
    }

    public f a(boolean r1) {
        this.c = r1;
        return this;
    }

    public TextAppearanceSpan b() {
        boolean r2 = this.c;
        int r3 = this.a;
        ColorStateList r4 = ColorStateList.valueOf(this.b);
        ColorStateList r5 = ColorStateList.valueOf(this.b);
        return new TextAppearanceSpan(null, r2 ? 1 : 0, r3, r4, r5);
    }

    public f c(@ColorInt int r1) {
        this.b = r1;
        return this;
    }

    public f e(@Dimension int r1) {
        this.a = w0.n(r1);
        return this;
    }
}
