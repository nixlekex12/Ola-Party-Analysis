package com.yy.hiyo.share.panel.recent;

import android.content.Context;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.base.utils.x0;
import com.yy.hiyo.share.base.q;
import com.yy.hiyo.share.panel.SharePanelPageId;
import com.yy.hiyo.share.panel.service.RequestStatus;
import com.yy.hiyo.share.panel.service.SharePanelRecentPageData;
import com.yy.hiyo.share.panel.service.n;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class SharePanelRecentPage implements com.yy.hiyo.share.panel.f {

    @NotNull
    private final Context a;

    @NotNull
    private final q b;

    @NotNull
    private final n c;
    private CommonStatusLayout d;
    private SmartRefreshLayout e;
    private me.drakeet.multitype.f f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;

    @NotNull
    private final j h;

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
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Move.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Reload.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    public SharePanelRecentPage(@NotNull Context r2, @NotNull q r3, @NotNull n r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.FROM);
        Intrinsics.checkNotNullParameter(r4, "sharePanelInnerService");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.g = new com.yy.base.event.kvo.helper.a(this);
        this.h = k.b(new SharePanelRecentPage$view$2(this));
    }

    public static final /* synthetic */ Context a(SharePanelRecentPage r0) {
        return r0.a;
    }

    public static final /* synthetic */ me.drakeet.multitype.f b(SharePanelRecentPage r0) {
        return r0.f;
    }

    public static final /* synthetic */ n c(SharePanelRecentPage r0) {
        return r0.c;
    }

    public static final /* synthetic */ void d(SharePanelRecentPage r0, me.drakeet.multitype.f r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void e(SharePanelRecentPage r0, SmartRefreshLayout r1) {
        r0.e = r1;
    }

    public static final /* synthetic */ void f(SharePanelRecentPage r0, CommonStatusLayout r1) {
        r0.d = r1;
    }

    private final View g() {
        Object r0 = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-view>(...)");
        return (View) r0;
    }

    @Override // com.yy.hiyo.share.panel.f
    public void N() {
        com.yy.hiyo.share.panel.f.a.a(this);
        g();
        this.c.k();
        this.g.d(this.c.i());
    }

    @KvoMethodAnnotation(name = "recentList", sourceClass = SharePanelRecentPageData.class)
    public final void dataRefreshed(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "eventIntent");
        com.yy.base.event.kvo.list.a r0 = (com.yy.base.event.kvo.list.a) r6.o();
        if (r0 == null) goto L45;
        KvoListHelper.a r1 = KvoListHelper.a(r6);
        int r7 = a.a[KvoListHelper.b(r6).ordinal()];
        me.drakeet.multitype.f r3 = null;
        if (r7 != 1) goto L7;
        me.drakeet.multitype.f r8 = this.f;
        if (r8 != null) goto L42;
        Intrinsics.x("listAdapter");
    L43:
        r3.notifyItemRangeInserted(r1.a, r1.b);
        return;
    L42:
        r3 = r8;
        goto L43
    L7:
        if (r7 != 2) goto L9;
        me.drakeet.multitype.f r9 = this.f;
        if (r9 != null) goto L36;
        Intrinsics.x("listAdapter");
    L37:
        int r10 = r1.a;
        int r2 = r1.b;
    L38:
        r3.notifyItemRangeChanged(r10, r2);
        return;
    L36:
        r3 = r9;
        goto L37
    L9:
        if (r7 != 3) goto L11;
        me.drakeet.multitype.f r11 = this.f;
        if (r11 != null) goto L31;
        Intrinsics.x("listAdapter");
    L32:
        r3.notifyItemRangeRemoved(r1.a, r1.b);
        return;
    L31:
        r3 = r11;
        goto L32
    L11:
        if (r7 != 4) goto L13;
        me.drakeet.multitype.f r12 = this.f;
        if (r12 != null) goto L26;
        Intrinsics.x("listAdapter");
    L27:
        int r13 = r1.a;
        r3.notifyItemMoved(r13, r1.b + r13);
        return;
    L26:
        r3 = r12;
        goto L27
    L13:
        if (r7 != 5) goto L49;
        me.drakeet.multitype.f r14 = this.f;
        if (r14 != null) goto L18;
        Intrinsics.x("listAdapter");
        r14 = null;
    L18:
        r14.y(r0);
        me.drakeet.multitype.f r15 = this.f;
        if (r15 != null) goto L21;
        Intrinsics.x("listAdapter");
    L22:
        r10 = 0;
        r2 = r0.size();
        goto L38
    L21:
        r3 = r15;
        goto L22
    L49:
        return;
    }

    @KvoMethodAnnotation(name = "recentListHasMore", sourceClass = SharePanelRecentPageData.class)
    public final void hasMoreData(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        Boolean r5 = (Boolean) r4.o();
        if (r5 != null) goto L5;
        r5 = Boolean.FALSE;
    L5:
        boolean r6 = r5.booleanValue();
        SmartRefreshLayout r0 = this.e;
        SmartRefreshLayout r1 = null;
        if (r0 != null) goto L8;
        Intrinsics.x("refreshLayout");
        r0 = null;
    L8:
        r0.r();
        SmartRefreshLayout r2 = this.e;
        if (r2 != null) goto L11;
        Intrinsics.x("refreshLayout");
    L12:
        r1.K(r6);
        return;
    L11:
        r1 = r2;
        goto L12
    }

    @Override // com.yy.hiyo.share.panel.f
    @NotNull
    public SharePanelPageId id() {
        return SharePanelPageId.RECENT;
    }

    @Override // com.yy.hiyo.share.panel.f
    @NotNull
    public CharSequence name() {
        String r0 = x0.k(R.string.title_share_panel_recent);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.title_share_panel_recent)");
        return r0;
    }

    @Override // com.yy.hiyo.share.panel.f
    public void onDetached() {
        com.yy.hiyo.share.panel.f.a.b(this);
        this.g.a();
    }

    @KvoMethodAnnotation(name = "recentRequestStatus", sourceClass = SharePanelRecentPageData.class)
    @Nullable
    public final RequestStatus pageStatus(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "eventIntent");
        RequestStatus r6 = (RequestStatus) r5.o();
        CommonStatusLayout r0 = null;
        if (r6 == null) goto L45;
        if (r6 != RequestStatus.IDLE) goto L25;
        SmartRefreshLayout r1 = this.e;
        if (r1 != null) goto L9;
        Intrinsics.x("refreshLayout");
        r1 = null;
    L9:
        r1.r();
        me.drakeet.multitype.f r2 = this.f;
        if (r2 != null) goto L13;
        Intrinsics.x("listAdapter");
        r2 = null;
    L13:
        if (r2.s().size() != 0) goto L19;
        CommonStatusLayout r3 = this.d;
        if (r3 != null) goto L17;
        Intrinsics.x("statusLayout");
    L18:
        r0.showNoData(R.string.tips_share_panel_recent_play_empty_tips);
        return r6;
    L17:
        r0 = r3;
        goto L18
    L19:
        CommonStatusLayout r4 = this.d;
        if (r4 != null) goto L22;
        Intrinsics.x("statusLayout");
    L23:
        r0.showContent();
        return r6;
    L22:
        r0 = r4;
        goto L23
    L25:
        if (r6 != RequestStatus.LOADING) goto L35;
        SmartRefreshLayout r7 = this.e;
        if (r7 != null) goto L29;
        Intrinsics.x("refreshLayout");
        r7 = null;
    L29:
        r7.r();
        CommonStatusLayout r8 = this.d;
        if (r8 != null) goto L32;
        Intrinsics.x("statusLayout");
    L33:
        r0.showLoading();
        return r6;
    L32:
        r0 = r8;
        goto L33
    L35:
        if (r6 != RequestStatus.ERROR) goto L49;
        SmartRefreshLayout r9 = this.e;
        if (r9 != null) goto L39;
        Intrinsics.x("refreshLayout");
        r9 = null;
    L39:
        r9.r();
        CommonStatusLayout r10 = this.d;
        if (r10 != null) goto L42;
        Intrinsics.x("statusLayout");
    L43:
        r0.showError();
        return r6;
    L42:
        r0 = r10;
        goto L43
    L49:
        return r6;
    L45:
        return null;
    }

    @Override // com.yy.hiyo.share.panel.f
    @NotNull
    public View t0() {
        return g();
    }
}
