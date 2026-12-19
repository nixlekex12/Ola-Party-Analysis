package com.yy.hiyo.newchannellist.v5.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.framework.core.v;
import com.yy.hiyo.newchannellist.databinding.a0;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class RecommendClosedTipView extends YYLinearLayout {

    @NotNull
    private final a0 a;

    @JvmOverloads
    public RecommendClosedTipView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public RecommendClosedTipView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        a0 r8 = a0.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…losedTipBinding::inflate)");
        this.a = r8;
        A();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = a0.b(r9, this);
        goto L7
    }

    public /* synthetic */ RecommendClosedTipView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final void A() {
        setOrientation(0);
        setGravity(16);
        setBackgroundResource(R.drawable.shape_bg_4affef16);
        k.k(this.a.c, 0, new RecommendClosedTipView$setupView$1(this), 1, null);
        k.k(this.a.b, 0, new RecommendClosedTipView$setupView$2(this), 1, null);
    }

    public static final /* synthetic */ void r(RecommendClosedTipView r0) {
        r0.u();
    }

    public static final /* synthetic */ void s(RecommendClosedTipView r0) {
        r0.z();
    }

    private final void u() {
        k.E(this);
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L5;
        com.yy.appbase.service.privacy.a r1 = (com.yy.appbase.service.privacy.a) r0.U(com.yy.appbase.service.privacy.a.class);
    L6:
        if (r1 == null) goto L10;
        r1.zF(false);
        return;
    L10:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void z() {
        v.r().a(com.yy.appbase.a.E);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
