package com.yy.hiyo.wallet.prop.common.pannel.ui;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftHandlerParam;
import com.yy.hiyo.wallet.prop.common.pannel.GiftPanelData;
import com.yy.hiyo.wallet.prop.common.pannel.adapter.GiftItemViewType;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class GiftItemPage extends YYRecyclerView implements com.yy.weight.utils.a.InterfaceC2729a {

    @Nullable
    private final com.yy.hiyo.wallet.prop.common.pannel.b f;

    @Nullable
    private com.yy.hiyo.wallet.prop.common.pannel.adapter.b g;
    private boolean h;
    private int i;

    @NotNull
    private String j;

    @NotNull
    private final kotlin.j k;

    @NotNull
    private final com.yy.weight.utils.a l;

    public static final class a extends RecyclerView.q {
        final /* synthetic */ GiftItemPage a;

        a(GiftItemPage r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "recyclerView");
            com.yy.hiyo.wallet.prop.common.pannel.b r0 = this.a.getPresenter();
            if (r0 == null) goto L5;
            GiftPanelData r1 = r0.getData();
        L6:
            boolean r2 = false;
            if (r1 == null) goto L10;
            r1.setExpendGiftNumStatus(0);
        L10:
            com.yy.hiyo.wallet.prop.common.pannel.b r3 = this.a.getPresenter();
            if (r3 == null) goto L17;
            GiftPanelData r6 = r3.getData();
            if (r6 == null) goto L17;
            if (r6.getUserNewUI() != true) goto L17;
            r2 = true;
        L17:
            if (r2 == false) goto L20;
            GiftItemPage.b(this.a).onScrollStateChanged(r4, r5);
            return;
        L20:
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    public static final class b extends GridLayoutManager.b {
        final /* synthetic */ com.yy.hiyo.wallet.prop.common.pannel.adapter.b a;

        b(com.yy.hiyo.wallet.prop.common.pannel.adapter.b r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r4) {
            if (r4 >= 0) goto L4;
        L11:
            com.yy.base.logger.m.d("GiftItemPage", "addSpanSizeLoopup error " + r4, new Object[0]);
            return 0;
        L4:
            if (r4 > this.a.getItemCount()) goto L11;
            if (this.a.getItemViewType(r4) != GiftItemViewType.BANNER_ITEM.getType()) goto L9;
            return 3;
        L9:
            return 1;
        }
    }

    @JvmOverloads
    public GiftItemPage(@NotNull Context r5, @Nullable com.yy.hiyo.wallet.prop.common.pannel.b r6, @Nullable AttributeSet r7) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5, r7);
        this.f = r6;
        this.j = "";
        this.k = kotlin.k.b(new GiftItemPage$binder$2(this));
        com.yy.base.event.kvo.e r3 = null;
        com.yy.weight.utils.a r8 = new com.yy.weight.utils.a(0, 1, null);
        this.l = r8;
        setFromSource("gift_single_page");
        GridLayoutManager r0 = new GridLayoutManager(r5, 4);
        r0.setRecycleChildrenOnDetach(true);
        setLayoutManager(r0);
        setItemAnimator(null);
        r8.v(true);
        r8.q(this, this);
        addOnScrollListener(new a(this));
        com.yy.base.event.kvo.helper.a r9 = getBinder();
        if (r6 == null) goto L5;
        r3 = r6.getData();
    L5:
        r9.d(r3);
        setPadding(w0.d(10.0f), 0, w0.d(10.0f), 0);
    }

    public /* synthetic */ GiftItemPage(Context r1, com.yy.hiyo.wallet.prop.common.pannel.b r2, AttributeSet r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ com.yy.weight.utils.a b(GiftItemPage r0) {
        return r0.l;
    }

    private final void c(GridLayoutManager r2, com.yy.hiyo.wallet.prop.common.pannel.adapter.b r3) {
        r2.t(new b(r3));
    }

    private final void d() {
        if (this.h == false) goto L5;
        return;
    L5:
        if (this.g == null) goto L9;
        com.yy.base.logger.m.l("GiftItemPage", "real init", new Object[0]);
        this.h = true;
        setAdapter(this.g);
        return;
    }

    private final void g() {
        com.yy.hiyo.wallet.prop.common.pannel.b r0 = this.f;
        boolean r1 = true;
        if (r0 == null) goto L9;
        GiftPanelData r2 = r0.getData();
        if (r2 == null) goto L9;
        if (r2.getUserNewUI() != true) goto L9;
    L10:
        if (r1 == false) goto L32;
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r3 = this.f.getData().getMSelectedGift();
        if (r3 == null) goto L14;
        String r4 = r3.p();
    L16:
        if (Intrinsics.c(r4, this.j) == false) goto L33;
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r5 = this.f.getData().getMSelectedGift();
        if (r5 == null) goto L20;
        int r6 = r5.m();
    L21:
        if (r6 <= 0) goto L34;
        RecyclerView.Adapter r7 = getAdapter();
        if (r7 == null) goto L25;
        int r8 = r7.getItemCount();
    L26:
        if (r6 >= r8) goto L35;
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r9 = this.f.getData().getMSelectedGift();
        Intrinsics.e(r9);
        if (r9.b() == false) goto L30;
        RecyclerView.m r10 = getLayoutManager();
        Intrinsics.f(r10, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        ((GridLayoutManager) r10).scrollToPositionWithOffset(r6, 0);
        return;
    L30:
        scrollToPosition(r6);
        return;
    L35:
        return;
    L25:
        r8 = 0;
        goto L26
    L34:
        return;
    L20:
        r6 = 0;
        goto L21
    L33:
        return;
    L14:
        r4 = null;
        goto L16
    L32:
        return;
    L9:
        r1 = false;
        goto L10
    }

    private final com.yy.base.event.kvo.helper.a getBinder() {
        return (com.yy.base.event.kvo.helper.a) this.k.getValue();
    }

    @Override // com.yy.weight.utils.a.InterfaceC2729a
    public void T0(int r8, boolean r9, long r10) {
        com.yy.hiyo.wallet.prop.common.pannel.b r11 = this.f;
        boolean r12 = false;
        if (r11 == null) goto L9;
        GiftPanelData r13 = r11.getData();
        if (r13 == null) goto L9;
        if (r13.getUserNewUI() != true) goto L9;
        r12 = true;
    L9:
        if (r12 == false) goto L33;
        if (r9 == true) goto L12;
        return;
    L12:
        if ((r8 % 4) != 0) goto L35;
        com.yy.hiyo.wallet.prop.common.pannel.adapter.b r14 = this.g;
        if (r14 == null) goto L36;
        Integer.valueOf(r14.getItemCount()).intValue();
        com.yy.hiyo.wallet.prop.common.pannel.adapter.b r15 = this.g;
        String r16 = null;
        if (r15 == null) goto L18;
        List<com.yy.hiyo.wallet.prop.common.pannel.bean.c> r17 = r15.getData();
    L19:
        if (r17 != null) goto L21;
        return;
    L21:
        if (r17.size() <= r8) goto L38;
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r18 = r17.get(r8);
        int r1 = (r8 / 4) + 1;
        GiftPanelData r19 = this.f.getData();
        if (r19 == null) goto L25;
        String r2 = r19.getRoomId();
    L26:
        GiftPanelData r110 = this.f.getData();
        if (r110 == null) goto L31;
        GiftHandlerParam r111 = r110.getMHandlerParam();
        if (r111 == null) goto L31;
        r16 = r111.getGameId();
    L31:
        com.yy.hiyo.wallet.prop.gift.statis.a.K(r1, r2, r16, r18.f().getPropsId(), r18.p(), r8 + 1);
        return;
    L25:
        r2 = null;
        goto L26
    L38:
        return;
    L18:
        r17 = null;
        goto L19
    L36:
        return;
    L35:
        return;
    }

    public final void e() {
        com.yy.hiyo.wallet.prop.common.pannel.adapter.b r0 = this.g;
        if (r0 == null) goto L6;
        r0.T(null);
        return;
    }

    public final void f() {
        com.yy.hiyo.wallet.prop.common.pannel.b r0 = this.f;
        Integer r1 = null;
        if (r0 == null) goto L7;
        GiftPanelData r2 = r0.getData();
        if (r2 == null) goto L7;
        String r3 = r2.getCurrentTabType();
    L8:
        com.yy.hiyo.wallet.prop.common.pannel.b r4 = this.f;
        if (r4 == null) goto L14;
        GiftPanelData r5 = r4.getData();
        if (r5 == null) goto L14;
        r1 = Integer.valueOf(r5.getSecondSelectTabPosition());
    L14:
        if (this.h == true) goto L24;
        int r6 = this.i;
        if (r1 != null) goto L19;
        return;
    L19:
        if (r6 == r1.intValue()) goto L21;
        return;
    L21:
        if (p1.k(this.j, r3) == false) goto L26;
        d();
        return;
    L26:
        return;
    L24:
        return;
    L7:
        r3 = null;
        goto L8
    }

    @Nullable
    public final com.yy.hiyo.wallet.prop.common.pannel.b getPresenter() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRecyclerView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void h(int r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "type");
        this.i = r2;
        this.j = r3;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRecyclerView, com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        super.onWindowRealVisible();
        d();
    }

    public final void setGiftAdapter(@NotNull com.yy.hiyo.wallet.prop.common.pannel.adapter.b r2) {
        Intrinsics.checkNotNullParameter(r2, "adapter");
        this.h = false;
        this.g = r2;
        if ((getLayoutManager() instanceof GridLayoutManager) == false) goto L6;
        RecyclerView.m r3 = getLayoutManager();
        Intrinsics.f(r3, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        com.yy.hiyo.wallet.prop.common.pannel.adapter.b r0 = this.g;
        Intrinsics.e(r0);
        c((GridLayoutManager) r3, r0);
        return;
    }

    @KvoMethodAnnotation(name = "kvo_gift_refresh_selected", sourceClass = GiftPanelData.class)
    public final void updateRefreshDate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        g();
    }

    @KvoMethodAnnotation(name = "kvo_second_pos_update", sourceClass = GiftPanelData.class)
    public final void updateSecondPos(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        f();
    }

    @KvoMethodAnnotation(name = "selectItem", sourceClass = GiftPanelData.class)
    public final void updateSelectGift(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        g();
    }
}
