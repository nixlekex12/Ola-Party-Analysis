package com.yy.hiyo.share.panel;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewStub;
import androidx.annotation.MainThread;
import androidx.viewpager.widget.ViewPager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.share.base.q;
import com.yy.hiyo.share.panel.friend.SharePanelFriendPage;
import com.yy.hiyo.share.panel.group.SharePanelGroupPage;
import com.yy.hiyo.share.panel.recent.SharePanelRecentPage;
import com.yy.hiyo.share.panel.service.SharePanelData;
import com.yy.hiyo.share.panel.service.n;
import com.yy.hiyo.share.panel.service.o;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class SharePanel extends YYConstraintLayout {

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    @Nullable
    private Function0<Unit> f;
    private q g;
    private n h;
    private ViewPager i;
    private g j;
    private SlidingTabLayout k;
    private ViewStub l;

    @Nullable
    private PlatformHolderView m;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[SharePanelPageId.values().length];
            r0[SharePanelPageId.RECENT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[SharePanelPageId.FRIEND.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[SharePanelPageId.GROUP.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public static final class b extends ViewPager.SimpleOnPageChangeListener {
        final /* synthetic */ SharePanel a;

        b(SharePanel r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r4) {
            super.onPageSelected(r4);
            n r0 = SharePanel.t3(this.a);
            g r1 = null;
            if (r0 != null) goto L5;
            Intrinsics.x("panelInnerService");
            r0 = null;
        L5:
            g r2 = SharePanel.s3(this.a);
            if (r2 != null) goto L8;
            Intrinsics.x("pagerAdapter");
        L9:
            r0.l(r1.b().get(r4).id());
            return;
        L8:
            r1 = r2;
            goto L9
        }
    }

    @JvmOverloads
    public SharePanel(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public SharePanel(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.d = new com.yy.base.event.kvo.helper.a(this);
    }

    public /* synthetic */ SharePanel(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void r3(Function0 r0, View r1) {
        v3(r0, r1);
    }

    public static final /* synthetic */ g s3(SharePanel r0) {
        return r0.j;
    }

    public static final /* synthetic */ n t3(SharePanel r0) {
        return r0.h;
    }

    private static final void v3(Function0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$onCloseListener");
        r0.invoke();
    }

    @KvoMethodAnnotation(name = "panelCloseSignal", sourceClass = SharePanelData.class)
    public final void closePanel(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (r2.i() == false) goto L5;
        return;
    L5:
        Function0<Unit> r3 = this.f;
        if (r3 == null) goto L9;
        r3.invoke();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "panelPageList", sourceClass = SharePanelData.class)
    public final void itemHolderUpdated(@NotNull com.yy.base.event.kvo.b r10) {
        Intrinsics.checkNotNullParameter(r10, "eventIntent");
        com.yy.base.event.kvo.list.a r11 = (com.yy.base.event.kvo.list.a) r10.o();
        if (r11 == null) goto L58;
        g r0 = this.j;
        ViewPager r1 = null;
        if (r0 != null) goto L7;
        Intrinsics.x("pagerAdapter");
        r0 = null;
    L7:
        ArrayList r2 = new ArrayList(r.w(r11, 10));
        Iterator<T> r12 = r11.iterator();
    L9:
        if (r12.hasNext() == false) goto L44;
        SharePanelPageId r3 = (SharePanelPageId) r12.next();
        if (r3 != null) goto L13;
        int r4 = -1;
    L15:
        if (r4 != 1) goto L17;
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        q r6 = this.g;
        if (r6 != null) goto L39;
        Intrinsics.x("sharePanelFrom");
        r6 = null;
    L39:
        n r7 = this.h;
        if (r7 != null) goto L42;
        Intrinsics.x("panelInnerService");
        r7 = null;
    L42:
        f r8 = new SharePanelRecentPage(r5, r6, r7);
    L43:
        r2.add(r8);
        goto L9
    L17:
        if (r4 != 2) goto L19;
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        q r13 = this.g;
        if (r13 != null) goto L32;
        Intrinsics.x("sharePanelFrom");
        r13 = null;
    L32:
        n r14 = this.h;
        if (r14 != null) goto L35;
        Intrinsics.x("panelInnerService");
        r14 = null;
    L35:
        r8 = new SharePanelFriendPage(r9, r13, r14);
        goto L43
    L19:
        if (r4 != 3) goto L28;
        Context r15 = getContext();
        Intrinsics.checkNotNullExpressionValue(r15, "context");
        q r16 = this.g;
        if (r16 != null) goto L23;
        Intrinsics.x("sharePanelFrom");
        r16 = null;
    L23:
        n r17 = this.h;
        if (r17 != null) goto L26;
        Intrinsics.x("panelInnerService");
        r17 = null;
    L26:
        r8 = new SharePanelGroupPage(r15, r16, r17);
        goto L43
    L28:
        throw new UnsupportedOperationException("Not support for " + r3 + " of panel");
    L13:
        r4 = a.a[r3.ordinal()];
        goto L15
    L44:
        r0.d(r2);
        r0.notifyDataSetChanged();
        SlidingTabLayout r18 = this.k;
        if (r18 != null) goto L47;
        Intrinsics.x("tab");
        r18 = null;
    L47:
        ViewPager r19 = this.i;
        if (r19 != null) goto L50;
        Intrinsics.x("pager");
    L51:
        r18.setViewPager(r1);
        return;
    L50:
        r1 = r19;
        goto L51
    }

    @MainThread
    public final void onHide() {
        this.d.a();
        g r0 = this.j;
        n r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("pagerAdapter");
        r0 = null;
    L5:
        Iterator<f> r1 = r0.b().iterator();
    L7:
        if (r1.hasNext() == false) goto L14;
        f r3 = r1.next();
        g r4 = this.j;
        if (r4 != null) goto L12;
        Intrinsics.x("pagerAdapter");
        r4 = null;
    L12:
        if (Intrinsics.c(r4.c().get(r3), Boolean.TRUE) == false) goto L7;
        r3.onDetached();
        goto L7
    L14:
        n r5 = this.h;
        if (r5 != null) goto L17;
        Intrinsics.x("panelInnerService");
    L18:
        r2.d();
        return;
    L17:
        r2 = r5;
        goto L18
    }

    @MainThread
    public final void onShow() {
        n r0 = this.h;
        n r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("panelInnerService");
        r0 = null;
    L5:
        r0.m();
        n r2 = this.h;
        if (r2 != null) goto L8;
        Intrinsics.x("panelInnerService");
        r2 = null;
    L8:
        r2.b();
        com.yy.base.event.kvo.helper.a r3 = this.d;
        n r4 = this.h;
        if (r4 != null) goto L11;
        Intrinsics.x("panelInnerService");
    L12:
        r3.d(r1.c());
        return;
    L11:
        r1 = r4;
        goto L12
    }

    @KvoMethodAnnotation(name = "panelPlatform", sourceClass = SharePanelData.class)
    public final void platformListUpdated(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        List<Integer> r4 = (com.yy.base.event.kvo.list.a) r3.o();
        if (r4 != null) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == true) goto L11;
    L13:
        PlatformHolderView r1 = this.m;
        if (r1 != null) goto L19;
        ViewStub r2 = this.l;
        if (r2 != null) goto L18;
        Intrinsics.x("platformHolderViewStub");
        r2 = null;
    L18:
        r2.setLayoutResource(R.layout.share_panel_platform_holder);
        View r5 = r2.inflate();
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.share.panel.PlatformHolderView");
        r1 = (PlatformHolderView) r5;
        r1.setPlatformClickListener(new SharePanel$platformListUpdated$holderView$1$1$1(this));
    L19:
        if (r4 != null) goto L22;
        r4 = r.m();
    L22:
        r1.setPlatformList(r4);
        this.m = r1;
        return;
    L11:
        if (this.m != null) goto L13;
        return;
    L5:
        if (r4.isEmpty() == true) goto L8;
        r0 = false;
        goto L9
    }

    @KvoMethodAnnotation(name = "panelCurrentPageId", sourceClass = SharePanelData.class)
    public final void selectPanelPage(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, "eventIntent");
        SharePanelPageId r0 = (SharePanelPageId) r8.o();
        if (r0 != null) goto L5;
        return;
    L5:
        g r1 = this.j;
        ViewPager r3 = null;
        if (r1 != null) goto L8;
        Intrinsics.x("pagerAdapter");
        r1 = null;
    L8:
        List<f> r2 = r1.b();
        ViewPager r4 = this.i;
        if (r4 != null) goto L11;
        Intrinsics.x("pager");
        r4 = null;
    L11:
        f r5 = (f) r.k0(r2, r4.getCurrentItem());
        if (r5 == null) goto L14;
        SharePanelPageId r6 = r5.id();
    L15:
        if (r6 != r0) goto L17;
        return;
    L17:
        g r7 = this.j;
        if (r7 != null) goto L20;
        Intrinsics.x("pagerAdapter");
        r7 = null;
    L20:
        Iterator<f> r9 = r7.b().iterator();
        int r10 = 0;
    L22:
        if (r9.hasNext() == false) goto L32;
        int r11 = r10 + 1;
        if (r9.next().id() == r0) goto L25;
        r10 = r11;
        goto L22
    L25:
        ViewPager r12 = this.i;
        if (r12 != null) goto L28;
        Intrinsics.x("pager");
    L29:
        r3.setCurrentItem(r10, !r8.i());
        return;
    L28:
        r3 = r12;
        goto L29
    L32:
        return;
    L14:
        r6 = null;
        goto L15
    }

    @MainThread
    public final void u3(@NotNull q r3, @NotNull final Function0<Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.FROM);
        Intrinsics.checkNotNullParameter(r4, "onCloseListener");
        this.g = r3;
        this.f = r4;
        this.h = ((o) ServiceManagerProxy.getService(o.class)).sL(r3);
        setBackgroundResource(R.drawable.bg_share_panel_page_content);
        View r5 = View.inflate(getContext(), R.layout.share_panel_content, this);
        r5.findViewById(R.id.share_panel_close).setOnClickListener(new com.yy.hiyo.share.panel.b(r4));
        View r6 = r5.findViewById(R.id.share_panel_tab);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.share_panel_tab)");
        this.k = (SlidingTabLayout) r6;
        this.j = new g();
        View r7 = r5.findViewById(R.id.share_panel_pager);
        YYViewPager r0 = (YYViewPager) r7;
        r0.addOnPageChangeListener(new b(this));
        g r1 = this.j;
        if (r1 != null) goto L5;
        Intrinsics.x("pagerAdapter");
        r1 = null;
    L5:
        r0.setAdapter(r1);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById<YYViewPager…agerAdapter\n            }");
        this.i = (ViewPager) r7;
        View r8 = r5.findViewById(R.id.share_panel_platform_holder);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.share_panel_platform_holder)");
        this.l = (ViewStub) r8;
    }
}
