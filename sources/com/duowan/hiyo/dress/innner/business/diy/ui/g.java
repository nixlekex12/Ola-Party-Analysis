package com.duowan.hiyo.dress.innner.business.diy.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.duowan.hiyo.dress.base.diy.bean.DiyModuleData;
import com.duowan.hiyo.dress.databinding.w;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.framework.core.ui.e0;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class g extends YYConstraintLayout {

    @NotNull
    private final e0 d;

    @NotNull
    private final com.duowan.hiyo.dress.base.diy.bean.e f;

    @NotNull
    private final com.duowan.hiyo.dress.innner.business.diy.callback.c g;

    @NotNull
    private final w h;

    @NotNull
    private final com.yy.base.event.kvo.helper.a i;

    public g(@NotNull e0 r3, @NotNull com.duowan.hiyo.dress.base.diy.bean.e r4, @NotNull com.duowan.hiyo.dress.innner.business.diy.callback.c r5) {
        Intrinsics.checkNotNullParameter(r3, "panelLayer");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r3.getContext());
        this.d = r3;
        this.f = r4;
        this.g = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        w r8 = w.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…MainPageBinding::inflate)");
        this.h = r8;
        com.yy.base.event.kvo.helper.a r9 = new com.yy.base.event.kvo.helper.a(this);
        this.i = r9;
        r8.d.setOnClickListener(new c(this));
        r8.k.setOnClickListener(new d(this));
        r8.n.setOnClickListener(new e(this));
        r8.i.setOnClickListener(new f(this));
        r8.m.setCallback(this.g);
        r9.d(((com.duowan.hiyo.dress.base.diy.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.diy.b.class)).getData());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = w.c(r10, this, true);
        goto L7
    }

    public static /* synthetic */ void r3(g r0, View r1) {
        z3(r0, r1);
    }

    public static /* synthetic */ void s3(g r0, View r1) {
        w3(r0, r1);
    }

    public static /* synthetic */ void t3(g r0, View r1) {
        y3(r0, r1);
    }

    public static /* synthetic */ void u3(g r0, View r1) {
        v3(r0, r1);
    }

    private static final void v3(g r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.g.g();
    }

    private static final void w3(g r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.g.i();
    }

    private static final void y3(g r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.g.h();
    }

    private static final void z3(g r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.g.d();
    }

    @NotNull
    public final com.duowan.hiyo.dress.innner.business.diy.callback.c getCallback() {
        return this.g;
    }

    @NotNull
    public final e0 getPanelLayer() {
        return this.d;
    }

    @NotNull
    public final com.duowan.hiyo.dress.base.diy.bean.e getParam() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.i.a();
    }

    @KvoMethodAnnotation(name = "kvo_upload_crystal", sourceClass = DiyModuleData.class, thread = 1)
    public final void onUploadCrystal(@NotNull com.yy.base.event.kvo.b r7) {
        Intrinsics.checkNotNullParameter(r7, "event");
        Long r8 = (Long) r7.o();
        if (r8 != null) goto L5;
        return;
    L5:
        if (r8.longValue() <= 0) goto L7;
        YYImageView r0 = this.h.o;
        Intrinsics.checkNotNullExpressionValue(r0, "viewBinding.uploadCrystalImg");
        k.Y(r0);
        this.h.p.setText(String.valueOf(r8.longValue()));
        return;
    L7:
        YYImageView r9 = this.h.o;
        Intrinsics.checkNotNullExpressionValue(r9, "viewBinding.uploadCrystalImg");
        k.E(r9);
        this.h.p.setText("");
    }
}
