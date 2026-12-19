package com.yy.hiyo.wallet.prop.gift.ui.diy.view;

import android.content.Context;
import android.view.ViewGroup;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.wallet.prop.gift.ui.diy.view.old.DiyGiftEditPanelOld;
import com.yy.mobile.framework.revenuesdk.gift.callbackresult.GetPropsPartsResult;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class DiyGiftView implements com.yy.hiyo.wallet.prop.gift.ui.diy.b {

    @Nullable
    private DiyGiftEditPanel a;

    @Nullable
    private DiyGiftEditPanelOld b;

    public DiyGiftView() {
    }

    public static final /* synthetic */ void a(DiyGiftView r0, DiyGiftEditPanel r1) {
        r0.a = r1;
    }

    public static final /* synthetic */ void b(DiyGiftView r0, DiyGiftEditPanelOld r1) {
        r0.b = r1;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.diy.b
    public void Ea(boolean r1, int r2, int r3, @NotNull List<GetPropsPartsResult.PropsPart> r4) {
        Intrinsics.checkNotNullParameter(r4, "list");
        if (r1 == false) goto L7;
        DiyGiftEditPanelOld r5 = this.b;
        if (r5 == null) goto L11;
        r5.g0(r2, r4);
        return;
    L11:
        return;
    L7:
        DiyGiftEditPanel r6 = this.a;
        if (r6 == null) goto L13;
        r6.g0(r2, r4);
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.diy.b
    public void Ob(@NotNull ViewGroup r9, @NotNull ViewGroup r10, @NotNull com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b r11, int r12, boolean r13, @NotNull n<? super GetPropsPartsResult.PropsPart, ? super String, ? super com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d>, Unit> r14) {
        Intrinsics.checkNotNullParameter(r9, "layer");
        Intrinsics.checkNotNullParameter(r10, "buttonContainer");
        Intrinsics.checkNotNullParameter(r11, "buttonView");
        Intrinsics.checkNotNullParameter(r14, "onSendClick");
        if (r13 == false) goto L11;
        if (this.b != null) goto L7;
        Context r1 = r9.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "layer.context");
        DiyGiftEditPanelOld r15 = new DiyGiftEditPanelOld(r1, r10, r11, r14, null, 16, null);
        this.b = r15;
        Intrinsics.e(r15);
        r15.setOnDismissListener(new DiyGiftView$showDiyGiftEditPanel$1(this));
    L7:
        DiyGiftEditPanelOld r16 = this.b;
        if (r16 == null) goto L17;
        r16.h0(r9);
        return;
    L17:
        return;
    L11:
        if (this.a != null) goto L13;
        Context r2 = r9.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "layer.context");
        DiyGiftEditPanel r17 = new DiyGiftEditPanel(r2, r10, r11, r14, null, 16, null);
        this.a = r17;
        Intrinsics.e(r17);
        r17.setOnDismissListener(new DiyGiftView$showDiyGiftEditPanel$2(this));
    L13:
        DiyGiftEditPanel r18 = this.a;
        if (r18 == null) goto L19;
        r18.h0(r9);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v0, types: [android.view.View, android.view.ViewGroup, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v15, types: [android.view.View, com.yy.hiyo.wallet.prop.gift.ui.diy.view.g] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.yy.hiyo.wallet.prop.gift.ui.diy.view.g] */
    @Override // com.yy.hiyo.wallet.prop.gift.ui.diy.b
    public void k4(@NotNull ViewGroup r25, @NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r26, @NotNull String r27, @NotNull String r28, @NotNull String r29, @NotNull String r30, @NotNull String r31, @NotNull com.yy.hiyo.wallet.prop.gift.ui.diy.bean.b r32, @NotNull final Function0<Unit> r33) {
        Intrinsics.checkNotNullParameter(r25, "diyGiftLayer");
        Intrinsics.checkNotNullParameter(r26, "result");
        Intrinsics.checkNotNullParameter(r27, "text");
        Intrinsics.checkNotNullParameter(r28, "senderNick");
        Intrinsics.checkNotNullParameter(r29, "senderHeader");
        Intrinsics.checkNotNullParameter(r30, "receiverNick");
        Intrinsics.checkNotNullParameter(r31, "receiverHeader");
        Intrinsics.checkNotNullParameter(r32, "resConfig");
        Intrinsics.checkNotNullParameter(r33, "onFinish");
        ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).d5("diy_gift_effect");
        if (com.yy.hiyo.wallet.prop.gift.ui.diy.bean.b.g.c(r32.e()) == false) goto L5;
        Context r13 = r25.getContext();
        Intrinsics.checkNotNullExpressionValue(r13, "diyGiftLayer.context");
        ?? r3 = new com.yy.hiyo.wallet.prop.gift.ui.diy.view.old.c(r13, new DiyGiftView$playEffectView$view$1(r33), null, 4, null);
    L6:
        r25.addView(r3);
        r3.P0(r32, r27, r28, r29, r30, r31);
        r3.k2(r26, r32.b());
        return;
    L5:
        Context r5 = r25.getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "diyGiftLayer.context");
        r3 = new d(r5, new DiyGiftView$playEffectView$view$2(r33), null, 4, null);
        goto L6
    }
}
