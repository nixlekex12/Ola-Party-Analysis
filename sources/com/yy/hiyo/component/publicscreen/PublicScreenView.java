package com.yy.hiyo.component.publicscreen;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.unifyconfig.config.k9;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.channel.cbase.publicscreen.msg.EnterRoomMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.adapter.WrapContentLinearLayoutManager;
import com.yy.hiyo.component.publicscreen.holder.x6;
import com.yy.hiyo.component.publicscreen.widge.BottomNewMsgView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class PublicScreenView extends YYRelativeLayout implements com.yy.hiyo.channel.cbase.context.pagelifecycle.d {

    @NotNull
    public static final a G = null;

    @NotNull
    private final Runnable A;
    private boolean B;
    private int C;
    private float D;
    private float E;

    @NotNull
    private final ViewTreeObserver.OnGlobalLayoutListener F;

    @Nullable
    private SmartRefreshLayout a;

    @Nullable
    private RecyclerView b;

    @Nullable
    private LinearLayoutManager c;

    @Nullable
    private com.yy.hiyo.component.publicscreen.adapter.a d;

    @Nullable
    private com.yy.hiyo.component.publicscreen.bean.b f;

    @Nullable
    private com.yy.hiyo.component.publicscreen.callback.f g;
    private boolean h;

    @Nullable
    private BottomNewMsgView i;

    @Nullable
    private YYTextView j;

    @Nullable
    private BaseImMsg k;
    private boolean l;
    private long m;

    @Nullable
    private com.yy.base.viewtree.a n;

    @Nullable
    private List<BaseImMsg> o;
    private final boolean p;
    private boolean q;

    @Nullable
    private RecyclerView r;

    @Nullable
    private com.yy.hiyo.channel.component.bottombar.quickanswer.ui.g s;

    @Nullable
    private com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c t;

    @Nullable
    private androidx.lifecycle.u<List<String>> u;

    @Nullable
    private LiveData<List<String>> v;
    private boolean w;
    private boolean x;

    @NotNull
    private final c y;

    @NotNull
    private final b z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.base.memoryrecycle.views.c {
        final /* synthetic */ PublicScreenView a;

        b(PublicScreenView r1) {
            this.a = r1;
        }

        public static /* synthetic */ void b(PublicScreenView r0) {
            c(r0);
        }

        private static final void c(PublicScreenView r3) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            com.yy.base.logger.m.d("PublicScreenView", "clear and reset 2", new Object[0]);
            List r0 = PublicScreenView.n0(r3);
            if (r0 == null) goto L5;
            r0.clear();
        L5:
            List r1 = PublicScreenView.n0(r3);
            Intrinsics.e(r1);
            PublicScreenView.r0(r3, r1, PublicScreenView.g0(r3));
        }

        @Override // com.yy.base.memoryrecycle.views.c
        public boolean a() {
            StatisContent r0 = new StatisContent();
            r0.h("act", "hagoperf");
            r0.h("perftype", "public_screen_crash2");
            if (PublicScreenView.i0(this.a) == true) goto L5;
            String r1 = "3";
        L9:
            PublicScreenView.u0(this.a, false);
            r0.h("sfield", r1);
            com.yy.yylite.commonbase.hiido.i.M(r0);
            final PublicScreenView r2 = this.a;
            com.yy.base.taskexecutor.u.W(new p0(r2));
            return true;
        L5:
            if (PublicScreenView.h0(this.a) == false) goto L7;
            r1 = "1";
            goto L9
        L7:
            r1 = "2";
            goto L9
        }
    }

    public static final class c implements WrapContentLinearLayoutManager.b {
        final /* synthetic */ PublicScreenView a;

        c(PublicScreenView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.component.publicscreen.adapter.WrapContentLinearLayoutManager.b
        public void a() {
            if (PublicScreenView.q0(this.a) == false) goto L12;
            LinearLayoutManager r0 = PublicScreenView.m0(this.a);
            Intrinsics.e(r0);
            int r1 = r0.findLastCompletelyVisibleItemPosition();
            List r2 = PublicScreenView.n0(this.a);
            if (r2 == null) goto L7;
            int r3 = r2.size();
        L9:
            if (r1 == (r3 - 1)) goto L13;
            PublicScreenView.x0(this.a);
            return;
        L13:
            return;
        L7:
            r3 = 0;
            goto L9
        }

        @Override // com.yy.hiyo.component.publicscreen.adapter.WrapContentLinearLayoutManager.b
        public void b() {
            PublicScreenView.u0(this.a, true);
            PublicScreenView.t0(this.a, Random.Default.nextBoolean());
            if (PublicScreenView.h0(this.a) == false) goto L8;
            List r0 = PublicScreenView.n0(this.a);
            if (r0 == null) goto L7;
            r0.clear();
        L7:
            StatisContent r1 = new StatisContent();
            r1.h("act", "hagoperf");
            r1.h("perftype", "public_screen_crash1");
            com.yy.yylite.commonbase.hiido.i.M(r1);
        L8:
            com.yy.base.logger.m.d("PublicScreenView", "clear and reset 1 " + PublicScreenView.h0(this.a), new Object[0]);
            PublicScreenView r2 = this.a;
            List r3 = PublicScreenView.n0(r2);
            Intrinsics.e(r3);
            PublicScreenView.r0(r2, r3, PublicScreenView.g0(this.a));
        }
    }

    public static final class d extends RecyclerView.q {
        final /* synthetic */ PublicScreenView a;

        d(PublicScreenView r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r6, int r7) {
            Intrinsics.checkNotNullParameter(r6, "recyclerView");
            super.onScrollStateChanged(r6, r7);
            if (r7 == 0) goto L5;
            return;
        L5:
            if (PublicScreenView.f0(this.a) != null) goto L7;
            return;
        L7:
            if (PublicScreenView.k0(this.a) <= 0) goto L12;
            LinearLayoutManager r8 = PublicScreenView.m0(this.a);
            Intrinsics.e(r8);
            int r9 = r8.findFirstVisibleItemPosition();
            com.yy.hiyo.component.publicscreen.adapter.a r10 = PublicScreenView.f0(this.a);
            Intrinsics.e(r10);
            List<BaseImMsg> r11 = r10.v();
            Intrinsics.e(r11);
            if (PublicScreenView.k0(this.a) < r11.get(r9).getTs()) goto L12;
            PublicScreenView.w0(this.a, 0);
        L12:
            if (PublicScreenView.j0(this.a) == false) goto L22;
            LinearLayoutManager r12 = PublicScreenView.m0(this.a);
            Intrinsics.e(r12);
            int r13 = r12.findLastVisibleItemPosition();
            com.yy.hiyo.component.publicscreen.adapter.a r14 = PublicScreenView.f0(this.a);
            Intrinsics.e(r14);
            if (r13 != (r14.getItemCount() - 1)) goto L23;
            PublicScreenView.v0(this.a, false);
            BottomNewMsgView r15 = PublicScreenView.p0(this.a);
            if (r15 == null) goto L24;
            r15.setVisibility(8);
            return;
        L24:
            return;
        L23:
            return;
        }
    }

    public static final class e implements com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c {
        final /* synthetic */ PublicScreenView a;

        e(PublicScreenView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c
        public void c() {
            if (PublicScreenView.o0(this.a) == null) goto L5;
            com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c r0 = PublicScreenView.o0(this.a);
            Intrinsics.e(r0);
            r0.c();
        L5:
            PublicScreenView.d0(this.a);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c
        public void n(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            if (PublicScreenView.o0(this.a) == null) goto L5;
            com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c r0 = PublicScreenView.o0(this.a);
            Intrinsics.e(r0);
            r0.n(r2);
        L5:
            PublicScreenView.d0(this.a);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c
        public void p() {
            if (PublicScreenView.o0(this.a) == null) goto L6;
            com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c r0 = PublicScreenView.o0(this.a);
            Intrinsics.e(r0);
            r0.p();
            return;
        }
    }

    static {
        G = new a(null);
    }

    public PublicScreenView(@Nullable Context r1, @Nullable AttributeSet r2, boolean r3) {
        super(r1, r2);
        this.p = r3;
        this.y = new c(this);
        this.z = new b(this);
        this.A = new g0(this);
        this.F = new h0(this);
    }

    private final void B0() {
        if (this.p == false) goto L5;
        O1();
        return;
    L5:
        f2();
    }

    private static final void G0(PublicScreenView r3, List r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.e2();
        com.yy.hiyo.channel.component.bottombar.quickanswer.ui.g r0 = r3.s;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r.f(r4) == false) goto L7;
        r0.setData(null);
        r3.setQuickMsgVisibility(false);
        return;
    L7:
        ArrayList r5 = new ArrayList(r4);
        r5.add(0, com.yy.hiyo.channel.component.bottombar.quickanswer.ui.g.l.a());
        r0.setData(r5);
    }

    private final void H0() {
        LiveData<List<String>> r0 = this.v;
        if (r0 != null) goto L5;
    L10:
        setQuickMsgVisibility(false);
        return;
    L5:
        if (this.u == null) goto L10;
        Intrinsics.e(r0);
        androidx.lifecycle.u<List<String>> r1 = this.u;
        Intrinsics.e(r1);
        r0.o(r1);
        com.yy.hiyo.channel.component.bottombar.quickanswer.ui.g r2 = this.s;
        if (r2 == null) goto L9;
        r2.setData(null);
    L9:
        this.v = null;
        this.u = null;
        goto L10
    }

    private static final void H1(PublicScreenView r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.component.publicscreen.adapter.a r0 = r2.d;
        if (r0 == null) goto L5;
        int r1 = r0.getItemCount();
    L6:
        if (r1 <= 0) goto L11;
        LinearLayoutManager r3 = r2.c;
        if (r3 == null) goto L12;
        com.yy.hiyo.component.publicscreen.adapter.a r4 = r2.d;
        Intrinsics.e(r4);
        r3.scrollToPositionWithOffset(r4.getItemCount() - 1, 0);
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r1 = 0;
        goto L6
    }

    private final void K0(com.yy.hiyo.component.publicscreen.bean.b r3) {
        this.a = (SmartRefreshLayout) findViewById(R.id.srl);
        this.i = (BottomNewMsgView) findViewById(R.id.bnmv);
        this.j = (YYTextView) findViewById(R.id.tv_chat_mentiopn);
        this.b = (RecyclerView) findViewById(R.id.rv_chat);
        if (r3.b() == false) goto L6;
        float r4 = 15.0f;
    L5:
        int r5 = w0.d(r4);
        RecyclerView r0 = this.b;
        if (r0 == null) goto L18;
        r0.addItemDecoration(new x6(r5));
        return;
    L18:
        return;
    L6:
        com.yy.hiyo.component.publicscreen.callback.f r6 = this.g;
        boolean r1 = false;
        if (r6 != null) goto L9;
    L11:
        if (r1 == false) goto L13;
        r4 = 4.0f;
        goto L5
    L13:
        r4 = 5.0f;
        goto L5
    L9:
        if (r6.L9() != 19) goto L11;
        r1 = true;
        goto L11
    }

    private final boolean L0(BaseImMsg r1) {
        return r1.isAtMeMsg();
    }

    private static final void M0(PublicScreenView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.V0();
    }

    private static final void Q1(PublicScreenView r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.component.publicscreen.adapter.a r0 = r2.d;
        if (r0 == null) goto L14;
        Intrinsics.e(r0);
        boolean r1 = true;
        if (r3 == (r0.getItemCount() - 1)) goto L8;
        r1 = false;
    L8:
        r2.setScrollerToLastOne(r1);
        com.yy.hiyo.component.publicscreen.adapter.a r4 = r2.d;
        Intrinsics.e(r4);
        if (r4.getItemCount() <= r3) goto L15;
        LinearLayoutManager r5 = r2.c;
        if (r5 == null) goto L16;
        r5.scrollToPosition(r3);
        return;
    L16:
        return;
    L15:
        return;
    }

    public static /* synthetic */ void S(PublicScreenView r0) {
        setUp$lambda$5(r0);
    }

    private final void S1(List<BaseImMsg> r5, com.yy.hiyo.component.publicscreen.callback.f r6) {
        WrapContentLinearLayoutManager r0 = new WrapContentLinearLayoutManager(getContext(), 1, false);
        this.c = r0;
        com.yy.base.memoryrecycle.views.m r2 = null;
        if ((r0 instanceof WrapContentLinearLayoutManager) == true) goto L6;
        r0 = null;
    L6:
        if (r0 == null) goto L8;
        r0.a(this.y);
    L8:
        com.yy.hiyo.component.publicscreen.adapter.a r1 = new com.yy.hiyo.component.publicscreen.adapter.a(r5, r6);
        this.d = r1;
        com.yy.hiyo.component.publicscreen.callback.f r7 = this.g;
        if (r7 == null) goto L11;
        com.yy.hiyo.component.publicscreen.theme.c r8 = r7.V5(false);
    L12:
        r1.L(r8);
        com.yy.hiyo.component.publicscreen.adapter.a r9 = this.d;
        if (r9 == null) goto L19;
        com.yy.hiyo.component.publicscreen.callback.f r10 = this.g;
        if (r10 == null) goto L17;
        Map<String, Object> r11 = r10.getExtendInfo();
    L18:
        r9.K(r11);
        goto L19
    L17:
        r11 = null;
    L19:
        RecyclerView r12 = this.b;
        if (r12 == null) goto L22;
        RecyclerView.ItemAnimator r13 = r12.getItemAnimator();
    L24:
        if ((r13 instanceof com.yy.base.memoryrecycle.views.m) == false) goto L26;
        r2 = (com.yy.base.memoryrecycle.views.m) r13;
    L26:
        if (r2 == null) goto L29;
        r2.b(this.z);
    L29:
        RecyclerView r14 = this.b;
        if (r14 == null) goto L33;
        r14.setLayoutManager(this.c);
    L33:
        RecyclerView r15 = this.b;
        if (r15 == null) goto L38;
        r15.setAdapter(this.d);
        return;
    L38:
        return;
    L22:
        r13 = null;
        goto L24
    L11:
        r8 = null;
        goto L12
    }

    public static /* synthetic */ void T(PublicScreenView r0) {
        H1(r0);
    }

    public static /* synthetic */ void U(PublicScreenView r0) {
        M0(r0);
    }

    public static /* synthetic */ boolean V(PublicScreenView r0, BaseImMsg r1, int r2) {
        return c2(r0, r1, r2);
    }

    private final void V0() {
        int[] r0 = getChatViewLocation();
        com.yy.hiyo.component.publicscreen.callback.f r1 = this.g;
        if (r1 == null) goto L5;
        r1.Wd(r0);
    L5:
        B0();
    }

    public static /* synthetic */ void W(PublicScreenView r0, View r1) {
        Z1(r0, r1);
    }

    public static /* synthetic */ void X(PublicScreenView r0, int r1) {
        Q1(r0, r1);
    }

    public static /* synthetic */ void Y(PublicScreenView r0, View r1) {
        a2(r0, r1);
    }

    public static /* synthetic */ void Z(PublicScreenView r0, com.scwang.smartrefresh.layout.api.i r1) {
        d2(r0, r1);
    }

    private static final void Z1(PublicScreenView r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        BottomNewMsgView r3 = r1.i;
        if (r3 == null) goto L7;
        r3.setVisibility(8);
    L7:
        if (k9.b.a() == true) goto L9;
    L12:
        r1.O1();
        return;
    L9:
        if (r1.p == true) goto L12;
        r1.f2();
    }

    private static final void a2(final PublicScreenView r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.k == null) goto L10;
        YYTextView r3 = r1.j;
        if (r3 == null) goto L8;
        r3.setVisibility(8);
    L8:
        r1.J0(new n0(r1));
        return;
    }

    public static /* synthetic */ void b0(PublicScreenView r0) {
        g2(r0);
    }

    public static /* synthetic */ void c0(PublicScreenView r0, List r1) {
        G0(r0, r1);
    }

    private static final boolean c2(PublicScreenView r1, BaseImMsg r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != r1.k) goto L6;
        r1.P1(r3);
        return true;
    L6:
        return false;
    }

    public static final /* synthetic */ void d0(PublicScreenView r0) {
        r0.H0();
    }

    private static final void d2(PublicScreenView r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        com.yy.hiyo.component.publicscreen.callback.f r3 = r1.g;
        if (r3 == null) goto L6;
        r3.v0(r2);
        return;
    }

    private final void e2() {
        if (this.r != null) goto L6;
        this.r = (RecyclerView) findViewById(R.id.bottom_rv_quick_msg);
    L6:
        if (this.s != null) goto L16;
        this.s = new com.yy.hiyo.channel.component.bottombar.quickanswer.ui.g();
        RecyclerView r0 = this.r;
        if (r0 == null) goto L11;
        r0.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
    L11:
        RecyclerView r1 = this.r;
        if (r1 == null) goto L15;
        r1.setAdapter(this.s);
    L15:
        com.yy.hiyo.channel.component.bottombar.quickanswer.ui.g r2 = this.s;
        Intrinsics.e(r2);
        r2.w(new e(this));
    L16:
        setQuickMsgVisibility(true);
    }

    public static final /* synthetic */ com.yy.hiyo.component.publicscreen.adapter.a f0(PublicScreenView r0) {
        return r0.d;
    }

    private final void f2() {
        RecyclerView r0 = this.b;
        if (r0 == null) goto L6;
        r0.post(new f0(this));
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.component.publicscreen.callback.f g0(PublicScreenView r0) {
        return r0.g;
    }

    private static final void g2(PublicScreenView r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.component.publicscreen.adapter.a r0 = r2.d;
        if (r0 == null) goto L5;
        int r1 = r0.getItemCount();
    L6:
        if (r1 <= 0) goto L11;
        r2.setScrollerToLastOne(true);
        RecyclerView r3 = r2.b;
        if (r3 == null) goto L12;
        com.yy.hiyo.component.publicscreen.adapter.a r4 = r2.d;
        Intrinsics.e(r4);
        r3.smoothScrollToPosition(r4.getItemCount() - 1);
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r1 = 0;
        goto L6
    }

    public static final /* synthetic */ boolean h0(PublicScreenView r0) {
        return r0.x;
    }

    public static final /* synthetic */ boolean i0(PublicScreenView r0) {
        return r0.w;
    }

    public static final /* synthetic */ boolean j0(PublicScreenView r0) {
        return r0.l;
    }

    public static final /* synthetic */ long k0(PublicScreenView r2) {
        return r2.m;
    }

    public static final /* synthetic */ LinearLayoutManager m0(PublicScreenView r0) {
        return r0.c;
    }

    public static final /* synthetic */ List n0(PublicScreenView r0) {
        return r0.o;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c o0(PublicScreenView r0) {
        return r0.t;
    }

    public static final /* synthetic */ BottomNewMsgView p0(PublicScreenView r0) {
        return r0.i;
    }

    public static final /* synthetic */ boolean q0(PublicScreenView r0) {
        return r0.B;
    }

    private final void q2() {
        int r0 = this.C;
        if (r0 < 7) goto L6;
        com.yy.base.logger.m.d("PublicScreenView", "tryToScrollerToLastOne not invoke!!! retriedTimes:" + this.C, new Object[0]);
        return;
    L6:
        this.C = r0 + 1;
        RecyclerView r1 = this.b;
        if (r1 == null) goto L9;
        r1.removeCallbacks(this.A);
    L9:
        RecyclerView r2 = this.b;
        if (r2 == null) goto L13;
        r2.postDelayed(this.A, 10);
        return;
    }

    public static final /* synthetic */ void r0(PublicScreenView r0, List r1, com.yy.hiyo.component.publicscreen.callback.f r2) {
        r0.S1(r1, r2);
    }

    private final void setQuickMsgVisibility(boolean r2) {
        RecyclerView r0 = this.r;
        if (r0 == null) goto L5;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
    L6:
        if (r2 == false) goto L10;
        if (r1 == null) goto L15;
        int r3 = -2;
    L13:
        r1.height = r3;
        return;
    L15:
        return;
    L10:
        if (r1 == null) goto L16;
        r3 = 0;
        goto L13
    L16:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void setScrollerToLastOne(boolean r1) {
        this.B = r1;
        if (r1 == false) goto L5;
        int r2 = 0;
    L6:
        this.C = r2;
        return;
    L5:
        r2 = 7;
        goto L6
    }

    private static final void setUp$lambda$5(PublicScreenView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ViewTreeObserver.OnGlobalLayoutListener r2 = r1.F;
    }

    public static final /* synthetic */ void t0(PublicScreenView r0, boolean r1) {
        r0.x = r1;
    }

    public static final /* synthetic */ void u0(PublicScreenView r0, boolean r1) {
        r0.w = r1;
    }

    public static final /* synthetic */ void v0(PublicScreenView r0, boolean r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void w0(PublicScreenView r0, long r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void x0(PublicScreenView r0) {
        r0.q2();
    }

    public final void A0(@NotNull List<BaseImMsg> r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "datas");
        kotlin.collections.r.H(r2, PublicScreenView$appendDatasToHead$1.INSTANCE);
        com.yy.hiyo.component.publicscreen.adapter.a r0 = this.d;
        if (r0 == null) goto L6;
        r0.s(r2, r3);
        return;
    }

    public final void C1(boolean r3) {
        com.yy.hiyo.component.publicscreen.adapter.a r0 = this.d;
        if (r0 == null) goto L9;
        com.yy.hiyo.component.publicscreen.callback.f r1 = this.g;
        if (r1 == null) goto L7;
        com.yy.hiyo.component.publicscreen.theme.c r4 = r1.V5(r3);
    L8:
        r0.L(r4);
        goto L9
    L7:
        r4 = null;
    L9:
        com.yy.hiyo.component.publicscreen.adapter.a r5 = this.d;
        if (r5 == null) goto L13;
        com.yy.base.memoryrecycle.views.s.d(r5, this.b);
        return;
    }

    public final void E0(@NotNull List<BaseImMsg> r12) {
        Intrinsics.checkNotNullParameter(r12, "datas");
        Iterator<T> r0 = r12.iterator();
        BaseImMsg r2 = null;
        boolean r3 = false;
    L4:
        if (r0.hasNext() == false) goto L12;
        BaseImMsg r4 = (BaseImMsg) r0.next();
        if (r4.getFrom() != com.yy.appbase.account.b.n()) goto L9;
        r3 = true;
    L9:
        if (L0(r4) == false) goto L4;
        r2 = r4;
        goto L4
    L12:
        if (r3 == false) goto L20;
        com.yy.hiyo.component.publicscreen.adapter.a r5 = this.d;
        if (r5 == null) goto L16;
        r5.t(r12);
    L16:
        this.l = false;
        BottomNewMsgView r13 = this.i;
        if (r13 == null) goto L29;
        r13.setVisibility(8);
    L29:
        B0();
        return;
    L20:
        LinearLayoutManager r6 = this.c;
        Intrinsics.e(r6);
        int r7 = r6.findLastVisibleItemPosition();
        com.yy.hiyo.component.publicscreen.adapter.a r8 = this.d;
        if (r8 != null) goto L23;
    L30:
        if (r2 == null) goto L40;
        YYTextView r9 = this.j;
        if (r9 == null) goto L35;
        r9.setVisibility(0);
    L35:
        BottomNewMsgView r10 = this.i;
        if (r10 == null) goto L39;
        r10.setVisibility(8);
    L39:
        this.k = r2;
        this.l = false;
    L52:
        com.yy.hiyo.component.publicscreen.adapter.a r1 = this.d;
        if (r1 == null) goto L62;
        r1.t(r12);
        return;
    L62:
        return;
    L40:
        YYTextView r11 = this.j;
        if (r11 != null) goto L43;
    L45:
        boolean r14 = false;
    L46:
        if (r14 == true) goto L52;
        BottomNewMsgView r15 = this.i;
        if (r15 == null) goto L51;
        r15.setVisibility(0);
    L51:
        this.l = true;
        goto L52
    L43:
        if (r11.getVisibility() != 0) goto L45;
        r14 = true;
        goto L46
    L23:
        if (r7 == (-1)) goto L26;
        Intrinsics.e(r8);
        if (r7 != (r8.getItemCount() - 1)) goto L30;
    L26:
        com.yy.hiyo.component.publicscreen.adapter.a r16 = this.d;
        if (r16 == null) goto L29;
        r16.t(r12);
        goto L29
    }

    public final void F0(@Nullable LiveData<List<String>> r2) {
        this.v = r2;
        if (r2 != null) goto L5;
        return;
    L5:
        if (this.u != null) goto L7;
        this.u = new i0(this);
    L7:
        androidx.lifecycle.u<List<String>> r0 = this.u;
        Intrinsics.e(r0);
        r2.k(r0);
    }

    public final void I0() {
        SmartRefreshLayout r0 = this.a;
        if (r0 == null) goto L6;
        r0.w();
        return;
    }

    public final void J0(@NotNull com.yy.hiyo.channel.cbase.publicscreen.callback.e r2) {
        Intrinsics.checkNotNullParameter(r2, "match");
        com.yy.hiyo.component.publicscreen.adapter.a r0 = this.d;
        if (r0 == null) goto L6;
        r0.w(r2);
        return;
    }

    public final void N0(boolean r2) {
        com.yy.hiyo.component.publicscreen.adapter.a r3 = this.d;
        if (r3 == null) goto L10;
        com.yy.hiyo.component.publicscreen.callback.f r0 = this.g;
        if (r0 == null) goto L7;
        Map<String, Object> r1 = r0.getExtendInfo();
    L8:
        r3.K(r1);
        return;
    L7:
        r1 = null;
        goto L8
    }

    public final void O0(int r2) {
        com.yy.hiyo.component.publicscreen.adapter.a r3 = this.d;
        if (r3 == null) goto L6;
        com.yy.base.memoryrecycle.views.s.d(r3, this.b);
        return;
    }

    public final void O1() {
        setScrollerToLastOne(true);
        RecyclerView r0 = this.b;
        if (r0 == null) goto L5;
        r0.removeCallbacks(this.A);
    L5:
        RecyclerView r1 = this.b;
        if (r1 == null) goto L9;
        r1.postDelayed(this.A, 10);
        return;
    }

    public final void P0(int r3) {
        com.yy.hiyo.component.publicscreen.adapter.a r0 = this.d;
        if (r0 == null) goto L6;
        com.yy.base.memoryrecycle.views.s.e(r0, this.b, r3);
        return;
    }

    public final void P1(final int r3) {
        RecyclerView r0 = this.b;
        if (r0 == null) goto L6;
        r0.post(new o0(this, r3));
        return;
    }

    public final void Q0(int r3) {
        com.yy.hiyo.component.publicscreen.adapter.a r0 = this.d;
        if (r0 == null) goto L6;
        com.yy.base.memoryrecycle.views.s.h(r0, this.b, r3);
        return;
    }

    public final void U0() {
        com.yy.hiyo.component.publicscreen.adapter.a r0 = this.d;
        if (r0 == null) goto L6;
        r0.B();
        return;
    }

    public final void U1(@NotNull com.yy.hiyo.component.publicscreen.bean.b r6, @NotNull List<BaseImMsg> r7, @Nullable com.yy.hiyo.component.publicscreen.callback.f r8) {
        Intrinsics.checkNotNullParameter(r6, "config");
        Intrinsics.checkNotNullParameter(r7, "datas");
        this.o = r7;
        this.g = r8;
        this.f = r6;
        if (this.h == false) goto L5;
        com.yy.base.logger.m.l("PublicScreenView", "has setup!!!", new Object[0]);
    L16:
        if (r6.b() == false) goto L35;
        SmartRefreshLayout r0 = this.a;
        if (r0 == null) goto L31;
        if (r0 == null) goto L21;
        int r2 = r0.getPaddingLeft();
    L22:
        SmartRefreshLayout r3 = this.a;
        if (r3 == null) goto L25;
        int r4 = r3.getPaddingRight();
    L26:
        SmartRefreshLayout r5 = this.a;
        if (r5 == null) goto L29;
        int r9 = r5.getPaddingBottom();
    L30:
        r0.setPadding(r2, 0, r4, r9);
        goto L31
    L29:
        r9 = 0;
        goto L30
    L25:
        r4 = 0;
        goto L26
    L21:
        r2 = 0;
    L31:
        RecyclerView r1 = this.b;
        if (r1 == null) goto L35;
        r1.setVerticalFadingEdgeEnabled(false);
    L35:
        SmartRefreshLayout r10 = this.a;
        if (r10 == null) goto L38;
        r10.J(false);
    L38:
        SmartRefreshLayout r11 = this.a;
        if (r11 == null) goto L42;
        r11.K(false);
    L42:
        BottomNewMsgView r12 = this.i;
        if (r12 == null) goto L46;
        r12.setVisibility(8);
    L46:
        BottomNewMsgView r13 = this.i;
        if (r13 == null) goto L49;
        r13.setOnClickListener(new j0(this));
    L49:
        YYTextView r14 = this.j;
        if (r14 == null) goto L52;
        r14.setOnClickListener(new k0(this));
    L52:
        SmartRefreshLayout r15 = this.a;
        if (r15 == null) goto L56;
        r15.L(r6.a());
    L56:
        SmartRefreshLayout r16 = this.a;
        if (r16 == null) goto L59;
        r16.T(new l0(this));
    L59:
        S1(r7, r8);
        RecyclerView r17 = this.b;
        if (r17 == null) goto L62;
        r17.addOnScrollListener(new d(this));
    L62:
        com.yy.base.viewtree.a r18 = new com.yy.base.viewtree.a(this.b);
        this.n = r18;
        r18.c(new m0(this));
        return;
    L5:
        if (r8 != null) goto L7;
    L9:
        boolean r19 = false;
    L10:
        if (r19 == false) goto L12;
        Context r20 = getContext();
        int r21 = R.layout.layout_public_screen_party_3d;
    L13:
        View.inflate(r20, r21, this);
        K0(r6);
        this.h = true;
        goto L16
    L12:
        r20 = getContext();
        r21 = R.layout.layout_public_screen;
        goto L13
    L7:
        if (r8.L9() != 19) goto L9;
        r19 = true;
        goto L10
    }

    public final void destroy() {
        if (this.a == null) goto L7;
        I0();
        SmartRefreshLayout r0 = this.a;
        if (r0 == null) goto L7;
        r0.T(null);
    L7:
        com.yy.hiyo.component.publicscreen.adapter.a r1 = this.d;
        if (r1 == null) goto L11;
        r1.destroy();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@Nullable MotionEvent r3) {
        float r0 = 0.0f;
        if (r3 == null) goto L5;
        float r1 = r3.getRawX();
    L6:
        this.D = r1;
        if (r3 == null) goto L9;
        r0 = r3.getRawY();
    L9:
        this.E = r0;
        return super.dispatchTouchEvent(r3);
    L5:
        r1 = 0.0f;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.d
    public void ec() {
        this.g = null;
        this.k = null;
        this.l = false;
        this.m = 0;
        this.n = null;
        this.q = false;
        this.t = null;
        this.u = null;
        this.v = null;
        this.w = false;
        this.x = false;
        RecyclerView r1 = this.b;
        if (r1 == null) goto L6;
        r1.setAdapter(null);
    L6:
        this.d = null;
    }

    @Nullable
    public final RecyclerView getChatList() {
        return this.b;
    }

    @NotNull
    public final int[] getChatViewLocation() {
        int[] r0 = new int[2];
        RecyclerView r1 = this.b;
        if (r1 == null) goto L5;
        r1.getLocationInWindow(r0);
    L5:
        com.yy.weight.f.a.b(r0);
        return r0;
    }

    @Nullable
    public final LinearLayoutManager getLayoutManager() {
        return this.c;
    }

    @NotNull
    public final List<BaseImMsg> getShowingMsgs() {
        ArrayList r0 = new ArrayList();
        com.yy.hiyo.component.publicscreen.adapter.a r1 = this.d;
        if (r1 == null) goto L5;
        List<BaseImMsg> r2 = r1.v();
    L6:
        if (r2 == null) goto L8;
        r0.addAll(r2);
    L8:
        return r0;
    L5:
        r2 = null;
        goto L6
    }

    public final int getTouchX() {
        return (int) this.D;
    }

    public final int getTouchY() {
        return (int) this.E;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final float getXTouch() {
        return this.D;
    }

    public final float getYTouch() {
        return this.E;
    }

    public final void n1(@Nullable BaseImMsg r1, int r2) {
        if (r1 != this.k) goto L9;
        this.k = null;
        YYTextView r3 = this.j;
        if (r3 == null) goto L10;
        r3.setVisibility(8);
        return;
    L10:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.yy.base.viewtree.a r0 = this.n;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.base.viewtree.a r0 = this.n;
        if (r0 == null) goto L6;
        r0.b();
        return;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@Nullable MotionEvent r3) {
        if (r3 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L11;
        setScrollerToLastOne(false);
    L11:
        return super.onInterceptTouchEvent(r3);
    L5:
        if (r3.getAction() != 0) goto L7;
        r1 = true;
        goto L8
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        V0();
    }

    public final void p2() {
        this.q = true;
    }

    public final void setQuickMsgItemListener(@Nullable com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c r1) {
        this.t = r1;
    }

    public final void setRefreshEnable(boolean r2) {
        SmartRefreshLayout r0 = this.a;
        if (r0 == null) goto L7;
        r0.L(r2);
        return;
    }

    public final void setXTouch(float r1) {
        this.D = r1;
    }

    public final void setYTouch(float r1) {
        this.E = r1;
    }

    public final void t1() {
        com.yy.hiyo.component.publicscreen.adapter.a r0 = this.d;
        if (r0 == null) goto L5;
        r0.J();
    L5:
        YYTextView r1 = this.j;
        if (r1 == null) goto L9;
        r1.setVisibility(8);
    L9:
        BottomNewMsgView r2 = this.i;
        if (r2 == null) goto L13;
        r2.setVisibility(8);
    L13:
        this.m = 0;
    }

    public final void z0(@NotNull BaseImMsg r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.MessageBody.MSG);
        if (r9.isValid() == true) goto L7;
        com.yy.base.logger.m.d("PublicScreenPresenter", "invalid msg!!!" + r9, new Object[0]);
        return;
    L7:
        if ((r9 instanceof EnterRoomMsg) == false) goto L10;
        com.yy.base.logger.m.l("PublicScreenPresenter", "append enterRoomMsg uid=" + ((EnterRoomMsg) r9).getUid(), new Object[0]);
    L10:
        if (r9.getFrom() != com.yy.appbase.account.b.n()) goto L19;
        com.yy.hiyo.component.publicscreen.adapter.a r0 = this.d;
        if (r0 == null) goto L14;
        r0.r(r9, true);
    L14:
        this.l = false;
        BottomNewMsgView r10 = this.i;
        if (r10 == null) goto L55;
        r10.setVisibility(8);
    L55:
        B0();
        return;
    L19:
        if (getVisibility() != 0) goto L21;
        boolean r1 = true;
    L22:
        LinearLayoutManager r2 = this.c;
        Intrinsics.e(r2);
        int r3 = r2.findLastVisibleItemPosition();
        if (r3 == (-1)) goto L54;
        com.yy.hiyo.component.publicscreen.adapter.a r4 = this.d;
        Intrinsics.e(r4);
        if (r3 == (r4.getItemCount() - 1)) goto L54;
        if (L0(r9) == false) goto L38;
        YYTextView r5 = this.j;
        if (r5 == null) goto L33;
        r5.setVisibility(0);
    L33:
        BottomNewMsgView r6 = this.i;
        if (r6 == null) goto L37;
        r6.setVisibility(8);
    L37:
        this.k = r9;
        this.l = false;
    L51:
        com.yy.hiyo.component.publicscreen.adapter.a r7 = this.d;
        if (r7 == null) goto L57;
        r7.r(r9, true);
        return;
    L57:
        return;
    L38:
        if (r1 == false) goto L51;
        YYTextView r8 = this.j;
        if (r8 != null) goto L42;
    L44:
        boolean r11 = false;
    L45:
        if (r11 == true) goto L51;
        BottomNewMsgView r12 = this.i;
        if (r12 == null) goto L50;
        r12.setVisibility(0);
    L50:
        this.l = true;
        goto L51
    L42:
        if (r8.getVisibility() != 0) goto L44;
        r11 = true;
    L54:
        com.yy.hiyo.component.publicscreen.adapter.a r13 = this.d;
        Intrinsics.e(r13);
        r13.r(r9, true);
        goto L55
    L21:
        r1 = false;
        goto L22
    }
}
