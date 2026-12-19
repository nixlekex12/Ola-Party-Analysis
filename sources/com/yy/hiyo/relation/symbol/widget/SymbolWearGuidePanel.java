package com.yy.hiyo.relation.symbol.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.inmobi.commons.core.configs.AdConfig;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class SymbolWearGuidePanel extends com.yy.appbase.ui.panel.a {

    @Nullable
    private DefaultWindow a;

    @SourceDebugExtension
    private static final class a extends YYConstraintLayout {

        @NotNull
        private final com.yy.hiyo.relation.databinding.d d;

        @JvmOverloads
        public a(@NotNull Context r5, @NotNull final Function0<Unit> r6) {
            Intrinsics.checkNotNullParameter(r5, "context");
            Intrinsics.checkNotNullParameter(r6, "dismissListener");
            super(r5);
            Context r7 = getContext();
            Intrinsics.checkNotNullExpressionValue(r7, "context");
            LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
            Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
            com.yy.hiyo.relation.databinding.d r8 = com.yy.hiyo.relation.databinding.d.c(r2, this, true);     // Catch: Exception -> L5
        L7:
            Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Fri…idePanelBinding::inflate)");
            this.d = r8;
            t3();
            r8.c.setOnClickListener(new h(r6));
            return;
        L5:
            e = move-exception;
            com.yy.framework.extension.c.b.a(r7, e);
            LayoutInflater r9 = LayoutInflater.from(r7);
            Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
            r8 = com.yy.hiyo.relation.databinding.d.c(r9, this, true);
            goto L7
        }

        public static /* synthetic */ void r3(Function0 r0, View r1) {
            s3(r0, r1);
        }

        private static final void s3(Function0 r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "$dismissListener");
            r0.invoke();
            com.yy.hiyo.relation.base.symbol.a.a.h();
        }

        private final void t3() {
            this.d.b.cd(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
            this.d.b.dd(6);
            this.d.b.Nc(true);
            b r0 = new b();
            this.d.b.Vc(r0);
        }
    }

    @SourceDebugExtension
    private static final class b extends com.yy.appbase.ui.widget.banner.b<View> {

        @NotNull
        private final List<Integer> b;

        public b() {
            this.b = r.p(new Integer[]{Integer.valueOf(R.drawable.banner_wear_symbol_guide1), Integer.valueOf(R.drawable.banner_wear_symbol_guide2), Integer.valueOf(R.drawable.banner_wear_symbol_guide3)});
        }

        @Override // com.yy.appbase.ui.widget.banner.b
        @NotNull
        public View b(@NotNull Context r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "context");
            LayoutInflater r1 = LayoutInflater.from(r4);     // Catch: Exception -> L5
            Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
            com.yy.hiyo.relation.databinding.c r6 = com.yy.hiyo.relation.databinding.c.c(r1);     // Catch: Exception -> L5
        L7:
            Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(context, …uideItemBinding::inflate)");
            r6.b.setImageResource(this.b.get(r5).intValue());
            YYFrameLayout r7 = r6.b();
            Intrinsics.checkNotNullExpressionValue(r7, "binding.root");
            return r7;
        L5:
            e = move-exception;
            com.yy.framework.extension.c.b.a(r4, e);
            LayoutInflater r8 = LayoutInflater.from(r4);
            Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
            r6 = com.yy.hiyo.relation.databinding.c.c(r8);
            goto L7
        }

        @Override // com.yy.appbase.ui.widget.banner.b
        public int d() {
            return this.b.size();
        }

        @Override // com.yy.appbase.ui.widget.banner.b
        public void g(int r1, @NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "itemContainer");
        }
    }

    public SymbolWearGuidePanel(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        setCanHideOutside(true);
        setCanKeyback(true);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
    }

    public static /* synthetic */ void U(View r0) {
        Y(r0);
    }

    public static final /* synthetic */ void V(SymbolWearGuidePanel r0) {
        r0.W();
    }

    private final void W() {
        DefaultWindow r0 = this.a;
        if (r0 == null) goto L8;
        e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L9;
        r1.jc(this, true);
        return;
    L9:
        return;
    }

    private static final void Y(View r0) {
    }

    public final void X() {
        AbstractWindow r0 = ((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().k2().f();
        if ((r0 instanceof DefaultWindow) == false) goto L5;
        DefaultWindow r1 = (DefaultWindow) r0;
    L6:
        if (r1 == null) goto L11;
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, -2);
        r2.addRule(12);
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        a r4 = new a(r3, new SymbolWearGuidePanel$showPanel$1$view$1(this));
        r4.setOnClickListener(new g());
        setContent(r4, r2);
        this.a = r1;
        e0 r5 = r1.getPanelLayer();
        if (r5 == null) goto L12;
        r5.xc(this, true);
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.appbase.ui.panel.a, com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
