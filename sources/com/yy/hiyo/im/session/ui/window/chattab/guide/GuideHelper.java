package com.yy.hiyo.im.session.ui.window.chattab.guide;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.b6;
import com.yy.appbase.unifyconfig.config.z5;
import com.yy.base.env.l;
import com.yy.base.utils.d1;
import com.yy.base.utils.u1;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.dyres.inner.d;
import com.yy.hiyo.highlight.shape.c;
import com.yy.hiyo.im.session.base.data.BaseTab;
import com.yy.hiyo.im.session.base.data.ChatPageModuleData;
import com.yy.hiyo.im.session.f;
import com.yy.hiyo.im.session.ui.window.chattab.ChatTabPage;
import com.yy.hiyo.im.session.ui.window.chattab.view.TabView;
import com.yy.hiyo.im.session.ui.window.o;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GuideHelper {

    @NotNull
    public static final a g = null;

    @NotNull
    private final ChatTabPage a;

    @NotNull
    private final j b;

    @Nullable
    private com.yy.hiyo.highlight.a c;
    private boolean d;
    private boolean e;

    @NotNull
    private Handler f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends GestureDetector.SimpleOnGestureListener {
        final /* synthetic */ GuideHelper a;
        final /* synthetic */ TabView b;

        b(GuideHelper r1, TabView r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(@NotNull MotionEvent r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            if (r3.getAction() != 1) goto L5;
            boolean r4 = true;
        L6:
            if (r4 == false) goto L12;
            com.yy.hiyo.highlight.a r5 = GuideHelper.c(this.a);
            if (r5 == null) goto L10;
            r5.a();
        L10:
            this.b.y3();
            return true;
        L12:
            return false;
        L5:
            r4 = false;
            goto L6
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(@NotNull MotionEvent r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            com.yy.hiyo.highlight.a r3 = GuideHelper.c(this.a);
            if (r3 == null) goto L5;
            r3.a();
        L5:
            this.b.w3();
            return true;
        }
    }

    static {
        g = new a(null);
    }

    public GuideHelper(@NotNull ChatTabPage r3) {
        Intrinsics.checkNotNullParameter(r3, "page");
        this.a = r3;
        this.b = k.b(GuideHelper$service$2.INSTANCE);
        this.f = new Handler(Looper.getMainLooper(), new com.yy.hiyo.im.session.ui.window.chattab.guide.a(this));
    }

    public static /* synthetic */ boolean a(GestureDetector r0, View r1, MotionEvent r2) {
        return q(r0, r1, r2);
    }

    public static /* synthetic */ boolean b(GuideHelper r0, Message r1) {
        return n(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.highlight.a c(GuideHelper r0) {
        return r0.c;
    }

    public static final /* synthetic */ ChatTabPage d(GuideHelper r0) {
        return r0.a;
    }

    public static final /* synthetic */ void e(GuideHelper r0, boolean r1) {
        r0.e = r1;
    }

    public static final /* synthetic */ void f(GuideHelper r0, boolean r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void g(GuideHelper r0) {
        r0.w();
    }

    private final boolean i() {
        return true;
    }

    private final com.yy.hiyo.highlight.parameter.a.e j() {
        return com.yy.hiyo.highlight.parameter.a.e.a;
    }

    private final List<com.yy.hiyo.highlight.parameter.a> k() {
        return r.B0(m(), j());
    }

    private final com.yy.hiyo.im.session.base.service.a l() {
        return (com.yy.hiyo.im.session.base.service.a) this.b.getValue();
    }

    private final List<com.yy.hiyo.highlight.parameter.a> m() {
        return com.yy.hiyo.highlight.parameter.a.h.a.a(com.yy.hiyo.highlight.parameter.a.C1942a.a);
    }

    private static final boolean n(GuideHelper r2, Message r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        int r4 = r3.what;
        if (r4 != 1) goto L5;
        r2.s();
    L12:
        return true;
    L5:
        if (r4 != 2) goto L7;
        r2.r();
        goto L12
    L7:
        if (r4 != 3) goto L12;
        r2.p();
        goto L12
    }

    private final void p() {
        if (this.a.M3() == true) goto L5;
        return;
    L5:
        if (this.a.getDestroyed$im_session_release() == false) goto L7;
        return;
    L7:
        if (l().a().getTabList().isEmpty() == true) goto L19;
        RecyclerView.m r1 = this.a.getRvList().getLayoutManager();
        Intrinsics.f(r1, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        View r2 = ((LinearLayoutManager) r1).findViewByPosition(0);
        if ((r2 instanceof TabView) == false) goto L12;
        TabView r3 = (TabView) r2;
    L13:
        if (r3 != null) goto L15;
        return;
    L15:
        com.yy.hiyo.highlight.a.C1941a r4 = com.yy.hiyo.highlight.a.b;
        Context r5 = this.a.getContext();
        Intrinsics.f(r5, "null cannot be cast to non-null type android.app.Activity");
        com.yy.hiyo.highlight.a r6 = r4.a((Activity) r5, true);
        com.yy.hiyo.highlight.parameter.b.a r7 = new com.yy.hiyo.highlight.parameter.b.a().e(r3.getIconView());
        View r8 = LayoutInflater.from(this.a.getContext()).inflate(R.layout.layout_im_guide_channel_double_click_svga, null);
        SVGAImageView r9 = (SVGAImageView) r8.findViewById(R.id.svga_view);
        DyResLoader r10 = DyResLoader.a;
        d r11 = f.d;
        Intrinsics.checkNotNullExpressionValue(r11, "layout_im_guide_channel_double_click");
        r10.m(r9, r11, true);
        Unit r12 = Unit.a;
        Intrinsics.checkNotNullExpressionValue(r8, "from(page.context).infla…                        }");
        com.yy.hiyo.highlight.parameter.b.a r13 = r7.h(r8);
        com.yy.hiyo.highlight.parameter.a.f r14 = com.yy.hiyo.highlight.parameter.a.f.a;
        com.yy.hiyo.highlight.parameter.b.a r15 = new com.yy.hiyo.highlight.parameter.b.a().e(r3.getIconView());
        View r16 = LayoutInflater.from(this.a.getContext()).inflate(R.layout.layout_im_guide_double_click_channel_tab, null);
        View r17 = r16.findViewById(R.id.high_light_area);
        final GestureDetector r18 = new GestureDetector(r17.getContext(), new b(this, r3));
        r17.setOnTouchListener(new com.yy.hiyo.im.session.ui.window.chattab.guide.b(r18));
        Intrinsics.checkNotNullExpressionValue(r16, "from(page.context)\n     …                        }");
        com.yy.hiyo.highlight.a r19 = r6.e(r.p(new com.yy.hiyo.highlight.parameter.b[]{r13.b(r14.a(com.yy.hiyo.highlight.parameter.a.h.a)).c(new c(com.yy.hiyo.highlight.util.a.b(6.0f), com.yy.hiyo.highlight.util.a.b(6.0f), 0.0f, 4, null)).a(), r15.h(r16).c(new c(com.yy.hiyo.highlight.util.a.b(6.0f), com.yy.hiyo.highlight.util.a.b(6.0f), 0.0f, 4, null)).b(com.yy.hiyo.highlight.parameter.a.C1942a.a.a(r14)).a()})).b(true).f(new GuideHelper$realShowDoubleTabGuide$3(this)).g(new GuideHelper$realShowDoubleTabGuide$4(this));
        r19.h();
        this.c = r19;
        return;
    L12:
        r3 = null;
        goto L13
    }

    private static final boolean q(GestureDetector r0, View r1, MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r0, "$gestureDetector");
        r0.onTouchEvent(r2);
        return true;
    }

    private final void r() {
        if (this.a.getDestroyed$im_session_release() == false) goto L6;
        return;
    L6:
        if (l().a().getTabList().size() >= b6.b.a()) goto L9;
        return;
    L9:
        if (this.a.M3() == true) goto L11;
        return;
    L11:
        if (this.a.getDestroyed$im_session_release() == true) goto L25;
        com.yy.hiyo.highlight.a.C1941a r0 = com.yy.hiyo.highlight.a.b;
        Context r1 = this.a.getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
        this.c = com.yy.hiyo.highlight.a.C1941a.c(r0, (Activity) r1, false, 2, null);
        ArrayList r2 = new ArrayList();
        RecyclerView.m r3 = this.a.getRvList().getLayoutManager();
        Intrinsics.f(r3, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        View r4 = ((LinearLayoutManager) r3).findViewByPosition(0);
        RecyclerView.m r6 = this.a.getRvList().getLayoutManager();
        Intrinsics.f(r6, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        View r5 = ((LinearLayoutManager) r6).findViewByPosition(2);
        if (r4 != null) goto L15;
    L17:
        View r7 = LayoutInflater.from(this.a.getContext()).inflate(R.layout.layout_im_guide_channel_drag_svga, null);
        SVGAImageView r8 = (SVGAImageView) r7.findViewById(R.id.svga_view);
        DyResLoader r9 = DyResLoader.a;
        d r10 = f.c;
        Intrinsics.checkNotNullExpressionValue(r10, "im_drag_channel_guide");
        r9.m(r8, r10, true);
        if (r5 != null) goto L20;
    L22:
        com.yy.hiyo.highlight.a r11 = this.c;
        Intrinsics.e(r11);
        r11.e(r2).b(true).f(new GuideHelper$realShowDragGuide$1(this)).g(new GuideHelper$realShowDragGuide$2(this)).h();
        o.a.w();
        return;
    L20:
        if ((r5 instanceof TabView) == false) goto L22;
        com.yy.hiyo.highlight.parameter.b.a r12 = new com.yy.hiyo.highlight.parameter.b.a().e(((TabView) r5).getIconView());
        Intrinsics.checkNotNullExpressionValue(r7, "tipView");
        r2.add(r12.h(r7).c(new c(com.yy.hiyo.highlight.util.a.b(6.0f), com.yy.hiyo.highlight.util.a.b(6.0f), 0.0f, 4, null)).b(r.p(new com.yy.hiyo.highlight.parameter.a[]{com.yy.hiyo.highlight.parameter.a.C1942a.a, com.yy.hiyo.highlight.parameter.a.e.a})).a());
        goto L22
    L15:
        if ((r4 instanceof TabView) == false) goto L17;
        r2.add(new com.yy.hiyo.highlight.parameter.b.a().e(((TabView) r4).getIconView()).i(R.layout.layout_im_guide_channel_drag).c(new c(com.yy.hiyo.highlight.util.a.b(6.0f), com.yy.hiyo.highlight.util.a.b(6.0f), 0.0f, 4, null)).b(r.p(new com.yy.hiyo.highlight.parameter.a[]{com.yy.hiyo.highlight.parameter.a.b.a, com.yy.hiyo.highlight.parameter.a.f.a})).a());
        goto L17
    }

    private final void s() {
        if (this.a.M3() == true) goto L5;
        return;
    L5:
        if (this.a.getDestroyed$im_session_release() == true) goto L26;
        com.yy.hiyo.highlight.a.C1941a r0 = com.yy.hiyo.highlight.a.b;
        Context r1 = this.a.getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
        this.c = r0.a((Activity) r1, true);
        ArrayList r2 = new ArrayList();
        com.yy.hiyo.highlight.parameter.b r3 = new com.yy.hiyo.highlight.parameter.b.a().e(this.a.getChatTab().getIconView()).i(R.layout.layout_im_guide_chat_tab).c(new com.yy.hiyo.highlight.shape.b(0.0f, 1, null)).b(k()).g(new GuideHelper$realShowTabGuide$1(this)).a();
        o r4 = o.a;
        r4.A(BaseTab.Type.CHAT);
        r2.add(r3);
        if (this.a.getRoomTab().getVisibility() != 0) goto L9;
        boolean r5 = true;
    L10:
        if (r5 == false) goto L12;
        com.yy.hiyo.highlight.parameter.b r6 = new com.yy.hiyo.highlight.parameter.b.a().e(this.a.getRoomTab().getIconView()).i(R.layout.layout_im_guide_channel_room).c(new com.yy.hiyo.highlight.shape.b(0.0f, 1, null)).b(k()).g(new GuideHelper$realShowTabGuide$3(this)).a();
        r4.A(BaseTab.Type.ROOM);
        r2.add(r6);
    L12:
        boolean r7 = !l().a().getTabList().isEmpty();
        if (r7 == false) goto L20;
        RecyclerView.m r8 = this.a.getRvList().getLayoutManager();
        Intrinsics.f(r8, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        final View r9 = ((LinearLayoutManager) r8).findViewByPosition(0);
        if (r9 == null) goto L20;
        if ((r9 instanceof TabView) == false) goto L20;
        com.yy.hiyo.highlight.parameter.b r10 = new com.yy.hiyo.highlight.parameter.b.a().e(((TabView) r9).getIconView()).i(R.layout.layout_im_guide_channel_tab).c(new c(com.yy.hiyo.highlight.util.a.b(6.0f), com.yy.hiyo.highlight.util.a.b(6.0f), 0.0f, 4, null)).b(k()).g(new GuideHelper$realShowTabGuide$5(r9)).a();
        r4.A(BaseTab.Type.CHANNEL);
        r2.add(r10);
    L20:
        if (l.G() == true) goto L22;
        if (r7 == false) goto L22;
    L23:
        com.yy.hiyo.highlight.a r11 = this.c;
        Intrinsics.e(r11);
        r11.e(r2).b(true).f(new GuideHelper$realShowTabGuide$9(this)).g(new GuideHelper$realShowTabGuide$10(this)).h();
        return;
    L22:
        com.yy.hiyo.highlight.parameter.b r12 = new com.yy.hiyo.highlight.parameter.b.a().e(this.a.getDiscoverTab().getIconView()).i(R.layout.layout_im_guide_channel_discover).c(new c(com.yy.hiyo.highlight.util.a.b(6.0f), com.yy.hiyo.highlight.util.a.b(6.0f), 0.0f, 4, null)).b(k()).g(new GuideHelper$realShowTabGuide$7(this)).a();
        r4.A(BaseTab.Type.DISCOVER);
        r2.add(r12);
        goto L23
    L9:
        r5 = false;
        goto L10
    }

    private final void t(long r3) {
        this.f.removeMessages(3);
        this.f.sendEmptyMessageDelayed(3, r3);
    }

    private final void u(long r3) {
        this.f.removeMessages(2);
        this.f.sendEmptyMessageDelayed(2, r3);
    }

    private final void v(long r3) {
        this.f.removeMessages(1);
        this.f.sendEmptyMessageDelayed(1, r3);
    }

    private final void w() {
        ChatPageModuleData r0 = l().a();
        boolean r2 = true;
        if (this.f.hasMessages(1) == false) goto L5;
    L12:
        r0.setShowingTabGuide(r2);
        return;
    L5:
        if (this.f.hasMessages(2) == true) goto L12;
        if (this.d == true) goto L12;
        if (this.e == true) goto L12;
        r2 = false;
        goto L12
    }

    public final void h(long r6) {
        w();
        if (l().a().getDataFetched() == true) goto L5;
        return;
    L5:
        if (this.a.L3() == true) goto L8;
        return;
    L8:
        if (u1.a.a("40500") == false) goto L10;
    L11:
        boolean r0 = d1.g("key_boolean_has_show_im_tab_guide", false);
        boolean r3 = d1.g("key_boolean_has_show_im_tab_drag_guide", false);
        if (r0 == true) goto L16;
        v(r6);
    L14:
        l().a().setShowingTabGuide(true);
        return;
    L16:
        if (r3 == false) goto L18;
    L23:
        if (i() == false) goto L36;
        int r1 = d1.l("key_enterance_times_from_im_preview_page", 0);
        com.yy.appbase.unifyconfig.config.a r4 = UnifyConfig.INSTANCE.getConfigData(BssCode.SHOW_IM_CHANNEL_DOUBLE_CLICK_GUIDE_AFTER_ENTER_TIMES);
        if ((r4 instanceof z5) == false) goto L27;
        z5 r5 = (z5) r4;
    L28:
        if (r5 == null) goto L30;
        int r7 = r5.a();
    L31:
        if (r1 >= r7) goto L33;
        return;
    L33:
        if (d1.g("key_is_show_double_clicking_guide_on_im_page", false) == true) goto L38;
        t(r6);
        goto L14
    L38:
        return;
    L30:
        r7 = 3;
        goto L31
    L27:
        r5 = null;
        goto L28
    L36:
        return;
    L18:
        if (this.d == true) goto L23;
        if (l().a().getTabList().size() < b6.b.a()) goto L23;
        u(r6);
        goto L14
    L10:
        if (l.G() == false) goto L23;
        goto L11
    }

    public final void o() {
        this.f.removeCallbacksAndMessages(null);
        com.yy.hiyo.highlight.a r0 = this.c;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }
}
