package com.duowan.hiyo.dress.innner.business.shopcart;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.bumptech.glide.load.DataSource;
import com.duowan.hiyo.dress.innner.service.ItemUiState;
import com.duowan.hiyo.virtualmall.resource.CommodityLabel;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.x0;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressLabelView extends RecycleImageView {

    @NotNull
    private final com.yy.base.event.kvo.helper.a m;

    @Nullable
    private Long n;

    @Nullable
    private CommodityLabel o;

    @Nullable
    private ItemUiState p;

    @Nullable
    private Object q;

    public static final class a implements com.yy.base.imageloader.g.f {
        final /* synthetic */ DressLabelView a;

        a(DressLabelView r1) {
            this.a = r1;
        }

        public void a(@Nullable Drawable r1, boolean r2, @Nullable DataSource r3) {
            if (DressLabelView.n(this.a) == null) goto L13;
            ItemUiState r4 = DressLabelView.n(this.a);
            boolean r5 = true;
            if (r4 != null) goto L7;
        L9:
            r5 = false;
        L10:
            if (r5 == false) goto L14;
            this.a.setImageDrawable(x0.e(R.drawable.dress_mall_item_collect_success));
            return;
        L14:
            return;
        L7:
            if (r4.getCollected() != true) goto L9;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    @JvmOverloads
    public DressLabelView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.m = new com.yy.base.event.kvo.helper.a(this);
        this.n = 0L;
        com.yy.weight.extensions.k.E(this);
    }

    public static final /* synthetic */ ItemUiState n(DressLabelView r0) {
        return r0.p;
    }

    private final void o() {
        this.m.a();
        ItemUiState r0 = this.p;
        if (r0 == null) goto L5;
        this.m.d(r0);
    L5:
        CommodityLabel r1 = this.o;
        if (r1 == null) goto L9;
        this.m.d(r1);
        return;
    }

    @KvoMethodAnnotation(name = "collected", sourceClass = ItemUiState.class, thread = 1)
    private final void onCollectChanged(com.yy.base.event.kvo.b r1) {
        p();
    }

    @KvoMethodAnnotation(name = RemoteMessageConst.Notification.ICON, sourceClass = CommodityLabel.class, thread = 1)
    private final void onIconChanged(com.yy.base.event.kvo.b r1) {
        p();
    }

    private final void p() {
        ItemUiState r0 = this.p;
        String r1 = null;
        if (r0 == null) goto L5;
        Boolean r2 = Boolean.valueOf(r0.getCollected());
    L7:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L13;
        com.yy.weight.extensions.k.Y(this);
        if (Intrinsics.c(this.q, Integer.valueOf(R.drawable.dress_mall_item_collect_success)) == false) goto L11;
        return;
    L11:
        this.q = Integer.valueOf(R.drawable.dress_mall_item_collect_success);
        setImageDrawable(x0.e(R.drawable.dress_mall_item_collect_success));
        return;
    L13:
        CommodityLabel r3 = this.o;
        if (r3 == null) goto L18;
        String r4 = r3.getIcon();
        if (r4 == null) goto L18;
        Boolean r5 = Boolean.valueOf(CommonExtensionsKt.k(r4));
    L20:
        if (com.yy.appbase.extension.a.a(r5) == false) goto L37;
        com.yy.weight.extensions.k.Y(this);
        Object r6 = this.q;
        CommodityLabel r7 = this.o;
        if (r7 == null) goto L24;
        String r8 = r7.getIcon();
    L26:
        if (Intrinsics.c(r6, r8) == false) goto L28;
        return;
    L28:
        CommodityLabel r9 = this.o;
        if (r9 == null) goto L31;
        String r10 = r9.getIcon();
    L32:
        this.q = r10;
        CommodityLabel r11 = this.o;
        if (r11 == null) goto L35;
        r1 = r11.getIcon();
    L35:
        com.yy.base.imageloader.g.T(this, r1, 0, 0, new a(this));
        return;
    L31:
        r10 = null;
        goto L32
    L24:
        r8 = null;
        goto L26
    L37:
        com.yy.weight.extensions.k.E(this);
        return;
    L18:
        r5 = null;
        goto L20
    L5:
        r2 = null;
        goto L7
    }

    @Nullable
    public final CommodityLabel getData() {
        return this.o;
    }

    @Nullable
    public final Long getLabelId() {
        return this.n;
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void q(@Nullable Long r1, @Nullable ItemUiState r2) {
        this.p = r2;
        setLabelId(r1);
    }

    public final void setData(@Nullable CommodityLabel r2) {
        CommodityLabel r0 = this.o;
        if (r0 != null) goto L5;
    L7:
        this.o = r2;
        o();
        p();
        return;
    L5:
        if (Intrinsics.c(r0, r2) == false) goto L7;
    }

    public final void setLabelId(@Nullable Long r6) {
        this.n = r6;
        if (r6 != null) goto L5;
    L7:
        CommodityLabel r7 = null;
    L8:
        setData(r7);
        return;
    L5:
        if (r6.longValue() <= 0) goto L7;
        r7 = ((com.duowan.hiyo.virtualmall.resource.b) ServiceManagerProxy.getService(com.duowan.hiyo.virtualmall.resource.b.class)).MA(r6.longValue());
        goto L8
    }
}
