package com.duowan.hiyo.dress.innner.business.mall.mount;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.duowan.hiyo.dress.databinding.j2;
import com.duowan.hiyo.dress.innner.business.mall.IMallLayoutBehavior;
import com.duowan.hiyo.dress.innner.service.SelectState;
import com.duowan.hiyo.dress.innner.service.WardrobeItem;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.weight.extensions.k;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends BaseItemBinder.ViewHolder<WardrobeItem> {

    @NotNull
    private final j2 b;

    @NotNull
    private final IMallLayoutBehavior c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    public d(@NotNull ViewGroup r2, @NotNull j2 r3, @NotNull IMallLayoutBehavior r4) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "vb");
        Intrinsics.checkNotNullParameter(r4, "behavior");
        super(r3.b());
        this.b = r3;
        this.c = r4;
        this.d = new com.yy.base.event.kvo.helper.a(this);
    }

    public /* synthetic */ d(ViewGroup r1, j2 r2, IMallLayoutBehavior r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L5;
        r2 = j2.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r2, "inflate(\n        LayoutI…rent,\n        false\n    )");
    L5:
        this(r1, r2, r3);
    }

    @KvoMethodAnnotation(name = RemoteMessageConst.Notification.ICON, sourceClass = WardrobeItem.class, thread = 1)
    private final void onIconChanged(com.yy.base.event.kvo.b r4) {
        g.C(this.b.f, getData().getIcon(), 158, 90);
    }

    @KvoMethodAnnotation(name = "labels", sourceClass = WardrobeItem.class, thread = 1)
    private final void onLabelsChanged(com.yy.base.event.kvo.b r3) {
        this.b.h.setLabelId((Long) r.k0(getData().getLabels(), 0));
    }

    public static /* synthetic */ void s(d r0, WardrobeItem r1, SelectState r2, View r3) {
        u(r0, r1, r2, r3);
    }

    private static final void u(d r0, WardrobeItem r1, SelectState r2, View r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        Intrinsics.checkNotNullParameter(r2, "$selectState");
        r0.c.c(r1, r2);
    }

    private final void v(boolean r2) {
        if (r2 == false) goto L4;
        this.b.b().setBackgroundResource(R.drawable.self_mall_dress_selected_bg);
        RecycleImageView r3 = this.b.f;
        int r0 = R.drawable.dress_mall_selected_bg_inner;
    L5:
        r3.setBackgroundResource(r0);
        return;
    L4:
        this.b.b().setBackground(null);
        r3 = this.b.f;
        r0 = 0;
        goto L5
    }

    @KvoMethodAnnotation(name = "selected", sourceClass = SelectState.class, thread = 1)
    public final void onSelectedChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        Object r3 = r2.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r3, "event.caseNewValue(false)");
        v(((Boolean) r3).booleanValue());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(WardrobeItem r1) {
        t(r1);
    }

    public void t(@NotNull final WardrobeItem r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        if (Intrinsics.c(getData(), r6) == false) goto L11;
        String r0 = r6.getIcon();
        WardrobeItem r1 = getData();
        if (r1 == null) goto L7;
        String r2 = r1.getIcon();
    L9:
        if (Intrinsics.c(r0, r2) == false) goto L11;
        return;
    L7:
        r2 = null;
    L11:
        super.setData(r6);
        this.b.h.setLabelId((Long) r.k0(r6.getLabels(), 0));
        g.C(this.b.f, r6.getIcon(), 158, 90);
        final SelectState r3 = this.c.a().c(r6).getSelect();
        v(r3.getSelected());
        this.d.a();
        this.d.d(r6);
        this.d.d(r3);
        this.itemView.setOnClickListener(new c(this, r6, r3));
        this.b.i.setExpireTime(r6.getExpireTime());
        long r4 = r6.getExpireTime();
        RecycleImageView r5 = this.b.g;
        Intrinsics.checkNotNullExpressionValue(r5, "vb.isBuyIcon");
        if (r4 <= 0) goto L14;
        k.E(r5);
        return;
    L14:
        k.Y(r5);
    }
}
