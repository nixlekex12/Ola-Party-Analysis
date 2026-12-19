package com.duowan.hiyo.dress.innner.business.mall.clothes;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.duowan.hiyo.dress.databinding.a2;
import com.duowan.hiyo.dress.innner.business.mall.IMallLayoutBehavior;
import com.duowan.hiyo.dress.innner.business.paint.ui.PaletteEnterView;
import com.duowan.hiyo.dress.innner.business.paint.ui.TabPaletteEnterView;
import com.duowan.hiyo.dress.innner.service.MallBaseItem;
import com.duowan.hiyo.dress.innner.service.SelectState;
import com.duowan.hiyo.dress.innner.service.SubMallTab;
import com.duowan.hiyo.dress.innner.service.TopMallTab;
import com.duowan.hiyo.dress.innner.service.WardrobeItem;
import com.duowan.hiyo.dress.innner.service.WardrobeTab;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.weight.extensions.k;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class f extends BaseItemBinder.ViewHolder<WardrobeItem> {

    @NotNull
    private final a2 b;

    @NotNull
    private final IMallLayoutBehavior c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    public static final class a implements PaletteEnterView.b {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.dress.innner.business.paint.ui.PaletteEnterView.b
        public void a(@Nullable MallBaseItem r2) {
            f.u(this.a).b(r2);
        }
    }

    public f(@NotNull ViewGroup r2, @NotNull a2 r3, @NotNull IMallLayoutBehavior r4) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "vb");
        Intrinsics.checkNotNullParameter(r4, "behavior");
        super(r3.b());
        this.b = r3;
        this.c = r4;
        this.d = new com.yy.base.event.kvo.helper.a(this);
    }

    public /* synthetic */ f(ViewGroup r1, a2 r2, IMallLayoutBehavior r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L5;
        r2 = a2.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r2, "inflate(\n        LayoutI…rent,\n        false\n    )");
    L5:
        this(r1, r2, r3);
    }

    @KvoMethodAnnotation(name = RemoteMessageConst.Notification.ICON, sourceClass = WardrobeItem.class, thread = 1)
    private final void onIconChanged(com.yy.base.event.kvo.b r2) {
        RecycleImageView r3 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r3, "vb.dressIcon");
        k.s(r3, getData().getIcon());
    }

    @KvoMethodAnnotation(name = "labels", sourceClass = WardrobeItem.class, thread = 1)
    private final void onLabelsChanged(com.yy.base.event.kvo.b r3) {
        this.b.h.setLabelId((Long) r.k0(getData().getLabels(), 0));
    }

    public static /* synthetic */ boolean s(f r0, WardrobeItem r1, View r2) {
        return x(r0, r1, r2);
    }

    public static /* synthetic */ void t(f r0, WardrobeItem r1, SelectState r2, View r3) {
        w(r0, r1, r2, r3);
    }

    public static final /* synthetic */ IMallLayoutBehavior u(f r0) {
        return r0.c;
    }

    private static final void w(f r0, WardrobeItem r1, SelectState r2, View r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        Intrinsics.checkNotNullParameter(r2, "$selectState");
        r0.c.c(r1, r2);
    }

    private static final boolean x(f r0, WardrobeItem r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        boolean r3 = r0.c.a().c(r1).getCollected();
        r0.c.d(r1, r3);
        return true;
    }

    private final void y(boolean r4) {
        TopMallTab r0 = null;
        if (r4 == false) goto L15;
        this.b.b().setBackgroundResource(R.drawable.self_mall_dress_selected_bg);
        this.b.d.setBackgroundResource(R.drawable.dress_mall_selected_bg_inner);
        TabPaletteEnterView r5 = this.b.i;
        com.duowan.hiyo.dress.base.bean.e r1 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).ud().a();
        String r2 = r1.a();
        if (r2 != null) goto L7;
        r2 = "";
    L7:
        r5.setFromRoomId(r2);
        r5.setFromGid(r1.b());
        SubMallTab r3 = getData().getParentTab();
        if (r3 == null) goto L11;
        r0 = r3.getTopTab();
    L11:
        if ((r0 instanceof WardrobeTab) == false) goto L13;
        String r6 = "2";
    L14:
        r5.setSource(r6);
        this.b.i.u3(getData());
        return;
    L13:
        r6 = "1";
        goto L14
    L15:
        this.b.i.hide();
        this.b.b().setBackground(null);
        this.b.d.setBackgroundResource(0);
    }

    @KvoMethodAnnotation(name = "selected", sourceClass = SelectState.class, thread = 1)
    public final void onSelectedChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        Object r3 = r2.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r3, "event.caseNewValue(false)");
        y(((Boolean) r3).booleanValue());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(WardrobeItem r1) {
        v(r1);
    }

    public void v(@NotNull final WardrobeItem r6) {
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
        this.b.h.q((Long) r.k0(r6.getLabels(), 0), this.c.a().c(r6));
        g.C(this.b.d, r6.getIcon(), 158, 90);
        this.b.i.setMCallback(new a(this));
        g.C(this.b.d, r6.getIcon(), 62, 62);
        final SelectState r3 = this.c.a().c(r6).getSelect();
        y(r3.getSelected());
        this.d.a();
        this.d.d(r6);
        this.d.d(r3);
        this.itemView.setOnClickListener(new d(this, r6, r3));
        this.itemView.setOnLongClickListener(new e(this, r6));
        this.b.k.setExpireTime(r6.getExpireTime());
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
