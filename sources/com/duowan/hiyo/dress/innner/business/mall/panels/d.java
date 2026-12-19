package com.duowan.hiyo.dress.innner.business.mall.panels;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.duowan.hiyo.dress.databinding.w0;
import com.duowan.hiyo.dress.innner.business.mall.IMallLayoutBehavior;
import com.duowan.hiyo.dress.innner.service.CollectTab;
import com.duowan.hiyo.dress.innner.service.SelectState;
import com.duowan.hiyo.dress.innner.service.TabUiState;
import com.duowan.hiyo.dress.innner.service.TopMallTab;
import com.duowan.hiyo.dress.innner.service.WardrobeTab;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYView;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class d extends YYFrameLayout {

    @NotNull
    private final IMallLayoutBehavior a;

    @NotNull
    private final w0 b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;

    @Nullable
    private TopMallTab d;

    @JvmOverloads
    public d(@NotNull Context r4, @Nullable AttributeSet r5, @NotNull IMallLayoutBehavior r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r6, "behavior");
        super(r4, r5);
        this.a = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        w0 r9 = w0.c(r8, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…ItemViewBinding::inflate)");
        this.b = r9;
        this.c = new com.yy.base.event.kvo.helper.a(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = w0.c(r10, this, true);
        goto L7
    }

    public /* synthetic */ d(Context r1, AttributeSet r2, IMallLayoutBehavior r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2, r3);
    }

    private final Object gc() {
        TopMallTab r0 = this.d;
        if (r0 == null) goto L22;
        boolean r1 = this.a.a().a(r0).getSelect().getSelected();
        TopMallTab r2 = this.d;
        if ((r2 instanceof WardrobeTab) == false) goto L12;
        RecycleImageView r3 = this.b.b;
        if (r1 == false) goto L9;
        int r4 = R.drawable.dress_mall_icon_me_selected;
    L10:
        com.yy.base.imageloader.g.P(r3, r4);
        return Unit.a;
    L9:
        r4 = R.drawable.dress_mall_icon_tab_me_n;
        goto L10
    L12:
        if ((r2 instanceof CollectTab) == false) goto L17;
        r3 = this.b.b;
        if (r1 == false) goto L16;
        r4 = R.drawable.dress_mall_icon_collect_selected;
        goto L10
    L16:
        r4 = R.drawable.dress_mall_icon_collect_tab;
        goto L10
    L17:
        RecycleImageView r5 = this.b.b;
        if (r1 == false) goto L20;
        String r6 = r0.getIcon_selected();
    L21:
        com.yy.base.imageloader.g.s0(r5, r6).J(true).m();
        return Integer.valueOf(com.yy.base.logger.m.b("DressMallFirstTabItemView", "updateIcon " + r0.getKey() + ", " + r0.getIcon() + ", " + r0.getIcon_selected(), new Object[0]));
    L20:
        r6 = r0.getIcon();
        goto L21
    L22:
        return null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = RemoteMessageConst.Notification.ICON, sourceClass = TopMallTab.class, thread = 1)
    public final void onIconChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        gc();
    }

    @KvoMethodAnnotation(name = "redPoint", sourceClass = TabUiState.class, thread = 1)
    public final void onRedPointChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        YYView r0 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r0, "viewBinding.vRedPoint");
        Object r4 = r3.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r4, "event.caseNewValue(false)");
        if (((Boolean) r4).booleanValue() == false) goto L8;
        if (r0.getVisibility() == 0) goto L11;
        r0.setVisibility(0);
        return;
    L11:
        return;
    L8:
        if (r0.getVisibility() == 8) goto L13;
        r0.setVisibility(8);
        return;
    }

    @KvoMethodAnnotation(name = "selected", sourceClass = SelectState.class, thread = 1)
    public final void onSelectChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        gc();
    }

    public final void setData(@NotNull TopMallTab r2) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        if (Intrinsics.c(this.d, r2) == false) goto L5;
        return;
    L5:
        TopMallTab r0 = this.d;
        if (r0 != null) goto L8;
    L10:
        this.d = r2;
        gc();
        TabUiState r3 = this.a.a().a(r2);
        this.c.d(r3);
        this.c.d(r3.getSelect());
        return;
    L8:
        if (Intrinsics.c(r2, r0) == true) goto L10;
        this.c.a();
        goto L10
    }
}
