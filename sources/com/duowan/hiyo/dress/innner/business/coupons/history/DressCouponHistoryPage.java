package com.duowan.hiyo.dress.innner.business.coupons.history;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.duowan.hiyo.dress.databinding.l0;
import com.duowan.hiyo.dress.innner.business.coupons.data.DressCouponItem;
import com.duowan.hiyo.dress.innner.business.coupons.data.DressCouponState;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.i;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.base.event.kvo.list.KvoPageList;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressCouponHistoryPage extends YYFrameLayout {

    @NotNull
    private final DressCouponState a;

    @NotNull
    private final l0 b;

    @NotNull
    private final me.drakeet.multitype.f c;

    @Nullable
    private KvoPageList<DressCouponItem> d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;
    private boolean g;
    private boolean h;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[KvoListHelper.KvoListChangeType.values().length];
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Insert.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Replace.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Remove.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Reload.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Move.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    @JvmOverloads
    public DressCouponHistoryPage(@NotNull Context r5, @NotNull DressCouponState r6, @Nullable AttributeSet r7) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "state");
        super(r5, r7);
        this.a = r6;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        l0 r10 = l0.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Lay…yTabPageBinding::inflate)");
        this.b = r10;
        me.drakeet.multitype.f r11 = new me.drakeet.multitype.f();
        this.c = r11;
        this.f = new com.yy.base.event.kvo.helper.a(this);
        r10.b.setLayoutManager(new LinearLayoutManager(r5));
        float r1 = 10;
        r10.b.addItemDecoration(new com.yy.appbase.ui.widget.recycler.b(w0.d(r1), w0.d(15), w0.d(r1)));
        r10.b.setAdapter(r11);
        CommonExtensionsKt.s(r11, DressCouponItem.class, AnonymousClass1.INSTANCE);
        CommonExtensionsKt.s(r11, DressCouponNoMoreItem.class, AnonymousClass2.INSTANCE);
        r10.c.R(new b(this));
        r10.d.showLoading();
        uc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r12 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r10 = l0.b(r12, this);
        goto L7
    }

    public /* synthetic */ DressCouponHistoryPage(Context r1, DressCouponState r2, AttributeSet r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void gc(DressCouponHistoryPage r0, i r1) {
        hc(r0, r1);
    }

    private static final void hc(DressCouponHistoryPage r1, i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.loadMore();
    }

    public static final /* synthetic */ void jc(DressCouponHistoryPage r0) {
        r0.pc();
    }

    public static final /* synthetic */ l0 lc(DressCouponHistoryPage r0) {
        return r0.b;
    }

    private final void loadMore() {
        ((com.duowan.hiyo.dress.innner.business.coupons.data.d) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.coupons.data.d.class)).BB(this.a, this.d, new C29231(this), new C29242(this));
    }

    public static final /* synthetic */ void mc(DressCouponHistoryPage r0) {
        r0.showNoData();
    }

    private final void pc() {
        KvoPageList<DressCouponItem> r0 = this.d;
        if (r0 == null) goto L7;
        com.yy.base.event.kvo.list.a<DressCouponItem> r1 = r0.datas;
        if (r1 == null) goto L7;
        r.H(r1, DressCouponHistoryPage$checkMore$1.INSTANCE);
    L7:
        KvoPageList<DressCouponItem> r2 = this.d;
        boolean r3 = false;
        if (r2 != null) goto L10;
    L12:
        if (r3 == false) goto L18;
        if (r2 == null) goto L19;
        com.yy.base.event.kvo.list.a<DressCouponItem> r4 = r2.datas;
        if (r4 == null) goto L20;
        r4.add(new DressCouponNoMoreItem());
        return;
    L20:
        return;
    L19:
        return;
    L18:
        return;
    L10:
        if (r2.hasMore == true) goto L12;
        r3 = true;
        goto L12
    }

    private final void qc() {
        if (this.h == false) goto L5;
        return;
    L5:
        if (this.g == false) goto L27;
        this.h = true;
        DressCouponState r0 = this.a;
        List<? extends DressCouponItem> r2 = null;
        if (r0 != DressCouponState.USED) goto L16;
        com.duowan.hiyo.dress.innner.business.hiido.c r1 = com.duowan.hiyo.dress.innner.business.hiido.c.a;
        KvoPageList<DressCouponItem> r3 = this.d;
        if (r3 == null) goto L12;
        r2 = r3.datas;
    L12:
        if (r2 != null) goto L14;
        r2 = r.m();
    L14:
        r1.h(r2);
        return;
    L16:
        if (r0 != DressCouponState.EXPIRED) goto L26;
        com.duowan.hiyo.dress.innner.business.hiido.c r4 = com.duowan.hiyo.dress.innner.business.hiido.c.a;
        KvoPageList<DressCouponItem> r5 = this.d;
        if (r5 == null) goto L20;
        r2 = r5.datas;
    L20:
        if (r2 != null) goto L22;
        r2 = r.m();
    L22:
        r4.d(r2);
        return;
    L26:
        return;
    }

    private final void showNoData() {
        this.b.d.showNoData();
        this.b.c.K(false);
        qc();
    }

    private final void uc() {
        KvoPageList<DressCouponItem> r0 = com.duowan.hiyo.dress.innner.business.coupons.data.d.a.b((com.duowan.hiyo.dress.innner.business.coupons.data.d) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.coupons.data.d.class), this.a, null, new DressCouponHistoryPage$reqData$1(this), new DressCouponHistoryPage$reqData$2(this), 2, null);
        this.d = r0;
        this.f.d(r0);
    }

    @NotNull
    public final DressCouponState getState() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void onPageHide() {
        this.g = false;
        this.h = false;
    }

    public final void onPageShow() {
        this.g = true;
        if (this.b.d.isShowLoading() == true) goto L6;
        qc();
        return;
    }

    @KvoMethodAnnotation(name = "datas", sourceClass = KvoPageList.class)
    public final void updateDatas(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        if (r4.i() == false) goto L5;
        return;
    L5:
        List<?> r0 = (List) r4.o();
        if (r0 == null) goto L28;
        this.c.y(r0);
        KvoListHelper.a r1 = KvoListHelper.a(r4);
        KvoListHelper.KvoListChangeType r5 = KvoListHelper.b(r4);
        int r6 = a.a[r5.ordinal()];
        if (r6 != 1) goto L10;
        this.c.notifyItemRangeInserted(r1.a, r1.b);
    L24:
        if (r0.isEmpty() == false) goto L26;
        showNoData();
        return;
    L26:
        this.b.d.hideNoData();
        return;
    L10:
        if (r6 != 2) goto L12;
        this.c.notifyItemRangeChanged(r1.a, r1.b);
        goto L24
    L12:
        if (r6 != 3) goto L14;
        this.c.notifyItemRangeRemoved(r1.a, r1.b);
        goto L24
    L14:
        if (r6 != 4) goto L16;
        this.c.notifyDataSetChanged();
        qc();
        goto L24
    L16:
        if (r6 != 5) goto L24;
        me.drakeet.multitype.f r7 = this.c;
        int r2 = r1.a;
        r7.notifyItemMoved(r2, r1.b + r2);
        goto L24
    }

    @KvoMethodAnnotation(name = "hasMore", sourceClass = KvoPageList.class)
    public final void updateHasMore(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        SmartRefreshLayout r0 = this.b.c;
        Object r4 = r3.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r4, "eventIntent.caseNewValue(false)");
        r0.K(((Boolean) r4).booleanValue());
    }
}
