package com.duowan.hiyo.dress.innner.business.coupons.mycoupon;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.duowan.hiyo.dress.databinding.q0;
import com.duowan.hiyo.dress.innner.business.coupons.data.DressCouponItem;
import com.duowan.hiyo.dress.innner.business.coupons.data.DressCouponsData;
import com.duowan.hiyo.dress.innner.business.coupons.data.d;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.room.b;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.extension.c;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressCouponWindow extends DefaultWindow implements b {

    @NotNull
    private final a a;

    @NotNull
    private final q0 b;

    @NotNull
    private final f c;

    @NotNull
    private final DressCouponsData d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;
    private boolean g;

    public DressCouponWindow(@Nullable Context r20, @NotNull a r21) {
        Intrinsics.checkNotNullParameter(r21, "callBacks");
        super(r20, r21, "DressCouponWindow");
        this.a = r21;
        ViewGroup r3 = getBaseLayer();
        Context r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        boolean r5 = false;
        LayoutInflater r0 = LayoutInflater.from(r4);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r0, "from(context)");     // Catch: Exception -> L9
        if (r3 == null) goto L6;
        boolean r7 = true;
    L7:
        q0 r1 = q0.c(r0, r3, r7);     // Catch: Exception -> L9
    L14:
        Intrinsics.checkNotNullExpressionValue(r1, "bindingInflate(baseLayer…onWindowBinding::inflate)");
        this.b = r1;
        f r2 = new f();
        this.c = r2;
        DressCouponsData r6 = d.a.c((d) ServiceManagerProxy.getService(d.class), false, 0, null, null, null, 31, null);
        this.d = r6;
        com.yy.base.event.kvo.helper.a r8 = new com.yy.base.event.kvo.helper.a(this);
        this.f = r8;
        k.k(r1.b, 0, new AnonymousClass1(this), 1, null);
        k.k(r1.c, 0, AnonymousClass2.INSTANCE, 1, null);
        float r9 = 15;
        r1.d.addItemDecoration(new com.yy.appbase.ui.widget.recycler.b(w0.d(10), w0.d(r9), w0.d(r9)));
        r1.d.setAdapter(r2);
        CommonExtensionsKt.s(r2, DressCouponItem.class, AnonymousClass3.INSTANCE);
        if ((!r6.getCoupons().isEmpty()) == false) goto L17;
        r2.y(r6.getCoupons());
        r2.notifyDataSetChanged();
        wc();
    L18:
        r8.d(r6);
        return;
    L17:
        r1.f.showLoading();
        goto L18
    L6:
        r7 = false;
    L9:
        e = move-exception;
        c.b.a(r4, e);
        LayoutInflater r10 = LayoutInflater.from(r4);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        if (r3 == null) goto L13;
        r5 = true;
    L13:
        r1 = q0.c(r10, r3, r5);
        goto L14
    }

    public static final /* synthetic */ a uc(DressCouponWindow r0) {
        return r0.a;
    }

    private final void wc() {
        if (this.g == false) goto L5;
        return;
    L5:
        this.g = true;
        com.duowan.hiyo.dress.innner.business.hiido.c.a.m(this.d.getCoupons());
    }

    private final void xc() {
        if (this.d.getStage() == DressCouponsData.Stage.COMPLETE) goto L7;
        if (this.d.getStage() == DressCouponsData.Stage.DRESS_COMPLETE) goto L7;
        return;
    L7:
        if (this.d.getCoupons().isEmpty() == false) goto L9;
        this.b.f.showNoData();
    L10:
        wc();
        return;
    L9:
        this.b.f.hideAllStatus();
        this.c.y(this.d.getCoupons());
        this.c.notifyDataSetChanged();
        goto L10
    }

    @KvoMethodAnnotation(name = "kvo_coupons", sourceClass = DressCouponsData.class, thread = 1)
    public final void onCouponsReady(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        xc();
    }

    @KvoMethodAnnotation(name = "kvo_stage", sourceClass = DressCouponsData.class, thread = 1)
    public final void onStageChanged(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        m.l("FTDressCouponWindow", "onStageChanged " + r4.o() + ", " + this.d.getCoupons().size(), new Object[0]);
        if (r4.i() == true) goto L6;
        xc();
        return;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
