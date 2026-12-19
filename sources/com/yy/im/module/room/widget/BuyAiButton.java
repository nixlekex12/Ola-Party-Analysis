package com.yy.im.module.room.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.base.ai.data.AiDetail;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.aipack.AIStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class BuyAiButton extends YYConstraintLayout {

    @NotNull
    private final com.yy.im.databinding.a d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;
    private boolean g;
    private long h;
    private boolean i;

    @JvmOverloads
    public BuyAiButton(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        LayoutInflater r5 = LayoutInflater.from(r3);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r5, "from(context)");     // Catch: Exception -> L5
        com.yy.im.databinding.a r6 = com.yy.im.databinding.a.b(r5, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(context, …uyAiViewBinding::inflate)");
        this.d = r6;
        this.f = new com.yy.base.event.kvo.helper.a(this);
        setPurchased(false);
        setOnClickListener(new a(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r7 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = com.yy.im.databinding.a.b(r7, this);
        goto L7
    }

    @KvoMethodAnnotation(name = "kvo_ai_cim_ai_status", sourceClass = AiDetail.class)
    private final void onStatusChange(com.yy.base.event.kvo.b r3) {
        boolean r0 = false;
        Object r4 = r3.n(0);
        Intrinsics.checkNotNullExpressionValue(r4, "kvoEvent.caseNewValue(0)");
        if (((Number) r4).intValue() != AIStatus.AI_STATUS_EFFECTING.getValue()) goto L5;
        r0 = true;
    L5:
        setPurchased(r0);
    }

    public static /* synthetic */ void r3(BuyAiButton r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(BuyAiButton r5, View r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r5.i == false) goto L5;
        ((com.yy.hiyo.wallet.base.ai.a) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.ai.a.class)).i4(r5.h);
    L6:
        AiDetail r0 = ((com.yy.hiyo.wallet.base.ai.a) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.ai.a.class)).getData().getAiDetail();
        long r1 = ((com.yy.hiyo.wallet.base.ai.a) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.ai.a.class)).getData().getChatStat().getRemain();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "upgrade_entrance_click").p("upgrade_state", String.valueOf(r0.getAiStatus())).p("message_remain", String.valueOf(r1)).p("ai_character", String.valueOf(r5.h)));
        return;
    L5:
        ((com.yy.hiyo.wallet.base.ai.a) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.ai.a.class)).We("0", r5.h);
        goto L6
    }

    private final void u3() {
        this.d.b.setBackgroundResource(R.drawable.im_bg_ai_purchased);
        this.d.d.setTextColor(-16777216);
        this.d.d.setText(x0.k(R.string.btn_ai_purchased));
    }

    private final void v3() {
        this.d.b.setBackgroundResource(R.drawable.im_bg_ai_unpurchase);
        this.d.d.setTextColor(-1);
        this.d.d.setText(x0.k(R.string.btn_ai_un_purchase));
    }

    public final boolean getPurchased() {
        return this.i;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setPurchased(boolean r4) {
        this.i = r4;
        if (r4 == false) goto L5;
        u3();
    L7:
        if (isInEditMode() == false) goto L9;
        return;
    L9:
        AiDetail r5 = ((com.yy.hiyo.wallet.base.ai.a) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.ai.a.class)).getData().getAiDetail();
        if (getVisibility() != 0) goto L12;
        boolean r0 = true;
    L13:
        if (r0 == true) goto L15;
        return;
    L15:
        if (this.g == false) goto L17;
        return;
    L17:
        if (r5.getAiStatus() <= 0) goto L22;
        this.g = true;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "upgrade_entrance_show").p("upgrade_state", String.valueOf(r5.getAiStatus())).p("ai_character", String.valueOf(this.h)));
        return;
    L22:
        return;
    L12:
        r0 = false;
        goto L13
    L5:
        v3();
        goto L7
    }

    public final void t3(@NotNull AiDetail r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "aiDetail");
        this.h = r3;
        this.f.d(r2);
    }
}
