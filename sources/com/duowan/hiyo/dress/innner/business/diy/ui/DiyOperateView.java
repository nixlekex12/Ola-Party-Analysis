package com.duowan.hiyo.dress.innner.business.diy.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.duowan.hiyo.dress.base.diy.bean.DiyModuleData;
import com.duowan.hiyo.dress.base.diy.bean.h;
import com.duowan.hiyo.dress.databinding.z;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DiyOperateView extends YYLinearLayout {

    @NotNull
    private final com.yy.base.event.kvo.helper.a a;

    @Nullable
    private com.duowan.hiyo.dress.innner.business.diy.callback.c b;

    @NotNull
    private final z c;

    public DiyOperateView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        this.a = new com.yy.base.event.kvo.helper.a(this);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        z r7 = z.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…eHistoryBinding::inflate)");
        this.c = r7;
        setBackgroundResource(R.drawable.self_mall_white_round_bg);
        r7.b.setOnClickListener(new a(this));
        r7.c.setOnClickListener(new b(this));
        this.a.d(((com.duowan.hiyo.dress.base.diy.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.diy.b.class)).getData());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = z.b(r8, this);
        goto L7
    }

    public static /* synthetic */ void r(DiyOperateView r0, View r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void s(DiyOperateView r0, View r1) {
        u(r0, r1);
    }

    private static final void u(DiyOperateView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.duowan.hiyo.dress.innner.business.diy.callback.c r2 = r0.b;
        if (r2 == null) goto L6;
        r2.e();
        return;
    }

    private static final void z(DiyOperateView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.duowan.hiyo.dress.innner.business.diy.callback.c r2 = r0.b;
        if (r2 == null) goto L6;
        r2.f();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "kvo_rollback", sourceClass = DiyModuleData.class, thread = 1)
    public final void onBackState(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        h r4 = (h) r3.o();
        if (r4 == null) goto L14;
        YYImageView r0 = this.c.b;
        if (r4.b() == false) goto L7;
        int r1 = R.drawable.dress_mall_icon_operate_prev;
    L8:
        r0.setImageResource(r1);
        YYImageView r2 = this.c.c;
        if (r4.a() == false) goto L11;
        int r5 = R.drawable.dress_mall_icon_operate_next;
    L12:
        r2.setImageResource(r5);
        return;
    L11:
        r5 = R.drawable.dress_mall_icon_operate_next_gray;
        goto L12
    L7:
        r1 = R.drawable.dress_mall_icon_operate_prev_gray;
        goto L8
    }

    public final void setCallback(@NotNull com.duowan.hiyo.dress.innner.business.diy.callback.c r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.b = r2;
    }
}
