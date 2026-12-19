package com.hago.android.discover.modules.ranklist.v1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.hago.android.discover.data.h;
import com.hago.android.discover.databinding.x;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class c extends YYFrameLayout {

    @NotNull
    private final x a;
    private final int b;
    private final int c;

    public c(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        x r6 = x.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Vie…nkListV1Binding::inflate)");
        this.a = r6;
        this.b = -1;
        this.c = -2;
        jc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = x.b(r7, this);
        goto L7
    }

    public static /* synthetic */ com.hago.android.discover.modules.ranklist.v1.banner.c gc() {
        return hc();
    }

    private static final com.hago.android.discover.modules.ranklist.v1.banner.c hc() {
        return new a();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void jc() {
        ViewGroup.MarginLayoutParams r0 = new ViewGroup.MarginLayoutParams(this.b, this.c);
        r0.topMargin = w0.d(15.0f);
        setLayoutParams(r0);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowInvisible() {
        super.onWindowInvisible();
        this.a.b.d0();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        super.onWindowRealVisible();
        this.a.b.g0();
    }

    public void setData(@NotNull List<h> r3) {
        Intrinsics.checkNotNullParameter(r3, "rankLists");
        this.a.b.f0(r3, new b());
        this.a.b.g0();
    }
}
