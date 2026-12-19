package com.yy.hiyo.component.publicscreen.theme.themeview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.hiyo.component.publicscreen.theme.e;
import com.yy.hiyo.component.publicscreen.theme.g;
import com.yy.hiyo.component.publicscreen.theme.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class YYThemeImageView extends RecycleImageView implements e {

    @NotNull
    public static final a o = null;

    @NotNull
    private final g m;

    @Nullable
    private e.a n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        o = new a(null);
    }

    public YYThemeImageView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
        g r0 = new g();
        this.m = r0;
        r0.b(r2, r3);
    }

    public YYThemeImageView(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
        g r5 = new g();
        this.m = r5;
        r5.b(r2, r3);
    }

    @Override // com.yy.hiyo.component.publicscreen.theme.e
    public void X1(@Nullable h r4) {
        e.a r0 = this.n;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L10;
        return;
    L10:
        if (r4 == null) goto L14;
        Drawable r5 = r4.a();
        if (r5 == null) goto L16;
        setBackground(r5);
        return;
    L16:
        return;
    L14:
        m.d("YYThemeTextView", "on update theme error!!! key:%s", new Object[]{this.m.a()});
        return;
    L5:
        if (r0.a(r4) != true) goto L7;
        r1 = true;
        goto L8
    }

    @Override // com.yy.hiyo.component.publicscreen.theme.e
    @Nullable
    public String getThemePackageKey() {
        return this.m.a();
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.component.publicscreen.theme.e
    public void setThemeInterceptor(@NotNull e.a r2) {
        Intrinsics.checkNotNullParameter(r2, "interceptor");
        this.n = r2;
    }
}
