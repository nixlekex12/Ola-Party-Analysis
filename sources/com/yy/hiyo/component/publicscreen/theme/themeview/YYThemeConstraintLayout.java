package com.yy.hiyo.component.publicscreen.theme.themeview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.component.publicscreen.theme.e;
import com.yy.hiyo.component.publicscreen.theme.g;
import com.yy.hiyo.component.publicscreen.theme.h;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class YYThemeConstraintLayout extends YYConstraintLayout implements e {

    @NotNull
    private final g d;

    @Nullable
    private e.a f;

    public YYThemeConstraintLayout(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "ctx");
        Intrinsics.checkNotNullParameter(r3, "att");
        super(r2, r3);
        g r0 = new g();
        this.d = r0;
        r0.b(r2, r3);
    }

    public YYThemeConstraintLayout(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "ctx");
        Intrinsics.checkNotNullParameter(r3, "att");
        super(r2, r3, r4);
        g r5 = new g();
        this.d = r5;
        r5.b(r2, r3);
    }

    @Override // com.yy.hiyo.component.publicscreen.theme.e
    public void X1(@Nullable h r4) {
        e.a r0 = this.f;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L10;
        return;
    L10:
        if (r4 == null) goto L12;
        Drawable r5 = r4.a();
    L13:
        if (r5 == null) goto L16;
        setBackground(r5);
        return;
    L16:
        return;
    L12:
        r5 = null;
        goto L13
    L5:
        if (r0.a(r4) != true) goto L7;
        goto L7
    }

    @Override // com.yy.hiyo.component.publicscreen.theme.e
    @Nullable
    public String getThemePackageKey() {
        return this.d.a();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.component.publicscreen.theme.e
    public void setThemeInterceptor(@NotNull e.a r2) {
        Intrinsics.checkNotNullParameter(r2, "interceptor");
        this.f = r2;
    }
}
