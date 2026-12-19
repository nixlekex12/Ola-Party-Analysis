package com.yy.hiyo.tools.revenue.actweb.actrecharge.ui;

import android.content.Context;
import android.view.LayoutInflater;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.o;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.framework.extension.c;
import com.yy.hiyo.tools.revenue.actweb.d;
import com.yy.hiyo.tools.revenue.actweb.f;
import com.yy.hiyo.tools.revenue.databinding.c0;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class b extends YYConstraintLayout implements d {
    private int d;

    @Nullable
    private o f;
    private boolean g;

    @NotNull
    private final c0 h;

    public b(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        c0 r7 = c0.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…eTabItemBinding::inflate)");
        this.h = r7;
        return;
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = c0.c(r8, this, true);
        goto L7
    }

    @Override // com.yy.hiyo.tools.revenue.actweb.d
    public void g() {
        setAlpha(1.0f);
        this.g = true;
        YYView r0 = this.h.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.shadowView");
        k.Y(r0);
        YYTextView r1 = this.h.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.tabTitle");
        k.D(r1, FontUtils.FontType.ROBOTO_BOLD);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.tools.revenue.actweb.d
    public void j0() {
        setAlpha(0.5f);
        this.g = false;
        YYTextView r0 = this.h.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tabTitle");
        k.D(r0, FontUtils.FontType.ROBOTO_REGULAR);
        YYView r1 = this.h.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.shadowView");
        k.E(r1);
    }

    public final void r3(@NotNull o r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        this.d = r6;
        this.f = r5;
        if ((r5 instanceof f) == false) goto L6;
        float r1 = 30;
        g.D(this.h.c, ((f) r5).d(), w0.d(r1), w0.d(r1), R.drawable.icon_default_hago);
        this.h.d.setText(r5.b());
        return;
    }
}
