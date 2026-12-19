package com.duowan.hiyo.dress.innner.business.face;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.duowan.hiyo.dress.databinding.j1;
import com.duowan.hiyo.dress.innner.business.page.bean.DressPageData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressFaceOperateLayout extends YYLinearLayout {

    @NotNull
    private final com.yy.base.event.kvo.helper.a a;

    @NotNull
    private final j1 b;

    @JvmOverloads
    public DressFaceOperateLayout(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        this.a = new com.yy.base.event.kvo.helper.a(this);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        j1 r7 = j1.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…eHistoryBinding::inflate)");
        this.b = r7;
        r7.d.setOnClickListener(new b());
        r7.b.setOnClickListener(new c());
        r7.c.setOnClickListener(new d());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = j1.b(r8, this);
        goto L7
    }

    private static final void A(View r0) {
        ((com.duowan.hiyo.dress.innner.business.page.service.c) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.page.service.c.class)).f();
        com.duowan.hiyo.dress.innner.business.hiido.d.a.o();
    }

    private static final void B(View r0) {
        ((com.duowan.hiyo.dress.innner.business.page.service.c) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.page.service.c.class)).d();
        com.duowan.hiyo.dress.innner.business.hiido.d.a.g();
    }

    public static /* synthetic */ void r(View r0) {
        z(r0);
    }

    public static /* synthetic */ void s(View r0) {
        A(r0);
    }

    public static /* synthetic */ void u(View r0) {
        B(r0);
    }

    private static final void z(View r0) {
        ((com.duowan.hiyo.dress.innner.business.page.service.c) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.page.service.c.class)).e();
        com.duowan.hiyo.dress.innner.business.hiido.d.a.a();
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "kvo_can_face_back", sourceClass = DressPageData.class, thread = 1)
    public final void onBackState(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        Boolean r3 = (Boolean) r2.o();
        if (r3 == null) goto L10;
        YYImageView r0 = this.b.b;
        if (r3.booleanValue() == false) goto L7;
        int r4 = R.drawable.dress_mall_icon_operate_prev;
    L8:
        r0.setImageResource(r4);
        return;
    L7:
        r4 = R.drawable.dress_mall_icon_operate_prev_gray;
        goto L8
    }

    @KvoMethodAnnotation(name = "kvo_can_face_recover", sourceClass = DressPageData.class, thread = 1)
    public final void onRecoverState(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        Boolean r3 = (Boolean) r2.o();
        if (r3 == null) goto L10;
        YYImageView r0 = this.b.c;
        if (r3.booleanValue() == false) goto L7;
        int r4 = R.drawable.dress_mall_icon_operate_next;
    L8:
        r0.setImageResource(r4);
        return;
    L7:
        r4 = R.drawable.dress_mall_icon_operate_next_gray;
        goto L8
    }

    public final void setDataKvo(@NotNull DressPageData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.a.d(r2);
    }
}
