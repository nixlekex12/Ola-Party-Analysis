package com.yy.hiyo.wallet.prop.common.pannel.ui.decs;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.databinding.d0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class v extends YYConstraintLayout {

    @NotNull
    public static final a g = null;

    @Nullable
    private final com.yy.hiyo.wallet.prop.common.pannel.x d;

    @NotNull
    private final d0 f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public v(@NotNull Context r3, @Nullable com.yy.hiyo.wallet.prop.common.pannel.x r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        this.d = r4;
        LayoutInflater r5 = LayoutInflater.from(r3);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r5, "from(context)");     // Catch: Exception -> L5
        d0 r6 = d0.b(r5, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(context, …elDescV2Binding::inflate)");
        this.f = r6;
        float r7 = 10;
        setPaddingRelative(w0.d(r7), 0, w0.d(r7), w0.d(5));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r8 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r6 = d0.b(r8, this);
        goto L7
    }

    private final void r3(int r4) {
        com.yy.hiyo.wallet.prop.common.pannel.x r5 = this.d;
        if (r5 == null) goto L5;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.a(r5, 0, 0, 2, null);
    L5:
        setVisibility(0);
    }

    @Nullable
    public final com.yy.hiyo.wallet.prop.common.pannel.x getCallback() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NotNull View r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "changedView");
        super.onVisibilityChanged(r2, r3);
    }

    public final void s3(@NotNull GiftItemInfo r8) {
        Intrinsics.checkNotNullParameter(r8, "giftItemInfo");
        this.f.c.setText(r8.getSelectHint());
        this.f.c.setSelected(true);
        this.f.c.requestFocus();
        if (r8.showGiftIcon() == true) goto L5;
    L7:
        YYImageView r0 = this.f.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.giftImg");
        com.yy.weight.extensions.k.E(r0);
    L8:
        r3(r8.getPropsId());
        com.yy.hiyo.wallet.prop.common.pannel.x r1 = this.d;
        if (r1 == null) goto L12;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.c(r1, r8, "", 0, 4, null);
        return;
    L12:
        return;
    L5:
        if (CommonExtensionsKt.k(r8.getStaticIcon()) == false) goto L7;
        YYImageView r2 = this.f.d;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.giftImg");
        com.yy.weight.extensions.k.Y(r2);
        com.yy.base.imageloader.g.C(this.f.d, r8.getStaticIcon(), 55, 55);
        goto L8
    }
}
