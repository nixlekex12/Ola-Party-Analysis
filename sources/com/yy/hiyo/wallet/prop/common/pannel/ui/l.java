package com.yy.hiyo.wallet.prop.common.pannel.ui;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.ui.widget.MoveSpotLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.wallet.databinding.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class l extends GiftItemPanel {
    private p0 u;

    public l(@NotNull Context r2, @Nullable com.yy.hiyo.wallet.prop.common.pannel.b r3, @NotNull com.yy.hiyo.wallet.prop.common.pannel.c r4, @NotNull String r5, @NotNull RecyclerView.r r6) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r4, "view");
        Intrinsics.checkNotNullParameter(r5, "type");
        Intrinsics.checkNotNullParameter(r6, "recyclerViewPool");
        super(r2, r3, r4, r5, r6);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.GiftItemPanel
    @NotNull
    public GiftViewPage getGiftViewPage() {
        p0 r0 = this.u;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        GiftViewPage r1 = r0.c;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.vpfGiftPagers");
        return r1;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.GiftItemPanel
    @NotNull
    public MoveSpotLayout getMoveSpotLayout() {
        p0 r0 = this.u;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        MoveSpotLayout r1 = r0.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.vpmslMoveSpot");
        return r1;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.GiftItemPanel
    @NotNull
    public YYTextView getPackageEmptyView() {
        p0 r0 = this.u;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        YYTextView r1 = r0.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.tvPackageEmpty");
        return r1;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.GiftItemPanel, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.GiftItemPanel
    public void y3() {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        LayoutInflater r2 = LayoutInflater.from(r1);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        p0 r0 = p0.b(r2, this);     // Catch: Exception -> L5
    L7:
        this.u = r0;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r3 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");
        r0 = p0.b(r3, this);
        goto L7
    }
}
