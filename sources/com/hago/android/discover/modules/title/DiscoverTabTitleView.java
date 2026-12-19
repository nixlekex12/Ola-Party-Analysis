package com.hago.android.discover.modules.title;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.hago.android.discover.databinding.c0;
import com.hago.android.discover.p;
import com.yy.appbase.abtest.newab.d;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.framework.extension.c;
import com.yy.hiyo.login.base.utils.a;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class DiscoverTabTitleView extends YYLinearLayout {

    @NotNull
    private final c0 a;

    @JvmOverloads
    public DiscoverTabTitleView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public DiscoverTabTitleView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        c0 r8 = c0.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…TabTitleBinding::inflate)");
        this.a = r8;
        u();
        return;
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = c0.b(r9, this);
        goto L7
    }

    public /* synthetic */ DiscoverTabTitleView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ void r(DiscoverTabTitleView r0) {
        r0.s();
    }

    private final void s() {
        if (a.a(21) == false) goto L5;
        return;
    L5:
        ((h0) ServiceManagerProxy.getService(h0.class)).sw(p.a.e(), "");
    }

    private final void u() {
        setOrientation(0);
        setGravity(16);
        setLayoutParams(new ViewGroup.LayoutParams(w0.d(50.0f), -2));
        k.k(this.a.b, 0, new DiscoverTabTitleView$setupView$1(this), 1, null);
        if (d.l.B().matchB() == true) goto L5;
        this.a.c.setVisibility(8);
    L6:
        k.k(this.a.c, 0, DiscoverTabTitleView$setupView$2.INSTANCE, 1, null);
        return;
    L5:
        this.a.c.setVisibility(0);
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
