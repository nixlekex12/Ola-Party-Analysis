package com.yy.hiyo.component.publicscreen.theme.themeview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.component.publicscreen.theme.e;
import com.yy.hiyo.component.publicscreen.theme.g;
import com.yy.hiyo.component.publicscreen.theme.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class YYThemeTextView extends YYTextView implements e {

    @NotNull
    public static final a c = null;

    @NotNull
    private final g a;

    @Nullable
    private e.a b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public YYThemeTextView(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        g r0 = new g();
        this.a = r0;
        r0.b(r3, null);
    }

    public YYThemeTextView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        g r0 = new g();
        this.a = r0;
        r0.b(r2, r3);
    }

    public YYThemeTextView(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
        g r5 = new g();
        this.a = r5;
        r5.b(r2, r3);
    }

    @Override // com.yy.hiyo.component.publicscreen.theme.e
    public void X1(@Nullable h r4) {
        e.a r0 = this.b;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L10;
        return;
    L10:
        if (r4 == null) goto L25;
        Drawable r2 = r4.a();
        if (r2 == null) goto L14;
        setBackground(r2);
    L14:
        Integer r3 = r4.b();
        if (r3 != null) goto L17;
    L19:
        int r5 = r4.g();
        if (r5 == 0) goto L22;
        setTextSize(r5);
    L22:
        int r6 = r4.c();
        if (r6 == 0) goto L27;
        setLineSpacing(r6, getLineSpacingMultiplier());
        return;
    L27:
        return;
    L17:
        if (r3.intValue() == 0) goto L19;
        setTextColor(x0.b(r3.intValue()));
        goto L19
    L25:
        m.d("YYThemeTextView", "on update theme error!!! key:%s", new Object[]{this.a.a()});
        return;
    L5:
        if (r0.a(r4) != true) goto L7;
        r1 = true;
        goto L8
    }

    @Override // com.yy.hiyo.component.publicscreen.theme.e
    @Nullable
    public String getThemePackageKey() {
        return this.a.a();
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.component.publicscreen.theme.e
    public void setThemeInterceptor(@NotNull e.a r2) {
        Intrinsics.checkNotNullParameter(r2, "interceptor");
        this.b = r2;
    }
}
