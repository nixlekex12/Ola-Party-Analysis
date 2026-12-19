package com.yy.hiyo.channel.component.setting.page;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.component.setting.adapter.GroupItemListAdapter;
import com.yy.hiyo.channel.component.setting.callback.IGroupItem;
import com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class z3 extends YYFrameLayout implements com.yy.hiyo.channel.component.setting.callback.r, ChannelMemberTopBar.b {

    @NotNull
    public static final b j = null;
    private static final int k = 0;
    private static final int l = 0;

    @NotNull
    private final com.yy.hiyo.channel.component.setting.callback.s a;

    @NotNull
    private final SmartRefreshLayout b;

    @NotNull
    private final GroupItemListAdapter<IGroupItem<?>> c;

    @NotNull
    private final RecyclerView d;

    @NotNull
    private final CommonStatusLayout f;

    @NotNull
    private final ChannelMemberTopBar g;
    private boolean h;
    private int i;

    public static final class a extends RecyclerView.q {
        final /* synthetic */ Context a;

        a(Context r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(@NotNull RecyclerView r1, int r2, int r3) {
            Intrinsics.checkNotNullParameter(r1, "recyclerView");
            int r4 = ViewConfiguration.get(this.a).getScaledTouchSlop();
            if (r3 > 0) goto L5;
            return;
        L5:
            if (Math.abs(r3) <= r4) goto L9;
            com.yy.base.utils.a0.b(this.a, r1);
            return;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            return z3.jc();
        }
    }

    static {
        j = new b(null);
        k = 1;
        l = 2;
    }

    public z3(@NotNull Context r6, @NotNull com.yy.hiyo.channel.component.setting.callback.s r7) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r7, "callback");
        super(r6);
        this.a = r7;
        this.i = k;
        LayoutInflater.from(r6).inflate(R.layout.layout_channel_view_member_list_channel, this);
        View r8 = findViewById(R.id.refresh_layout);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.refresh_layout)");
        SmartRefreshLayout r9 = (SmartRefreshLayout) r8;
        this.b = r9;
        View r0 = findViewById(R.id.member_recycler_view);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.member_recycler_view)");
        RecyclerView r1 = (RecyclerView) r0;
        this.d = r1;
        View r2 = findViewById(R.id.loading_status);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.loading_status)");
        this.f = (CommonStatusLayout) r2;
        View r3 = findViewById(R.id.channel_topbar);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.channel_topbar)");
        ChannelMemberTopBar r4 = (ChannelMemberTopBar) r3;
        this.g = r4;
        r1.setLayoutManager(new LinearLayoutManager(r6));
        r9.L(false);
        r9.K(true);
        GroupItemListAdapter<IGroupItem<?>> r5 = new GroupItemListAdapter(this);
        this.c = r5;
        r1.setAdapter(r5);
        RecyclerView.ItemAnimator r10 = r1.getItemAnimator();
        if ((r10 instanceof androidx.recyclerview.widget.y) == false) goto L5;
        androidx.recyclerview.widget.y r11 = (androidx.recyclerview.widget.y) r10;
    L6:
        if (r11 == null) goto L9;
        r11.setSupportsChangeAnimations(false);
    L9:
        r9.R(new y3(this));
        r4.setCallback(this);
        r1.addOnScrollListener(new a(r6));
        return;
    L5:
        r11 = null;
        goto L6
    }

    public static /* synthetic */ void Cc(z3 r0, List r1, int r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = 1;
    L5:
        r0.Bc(r1, r2);
    }

    private final void Fc() {
        Iterator r0 = this.c.r().iterator();
    L4:
        if (r0.hasNext() == false) goto L12;
        IGroupItem r1 = (IGroupItem) r0.next();
        if ((r1 instanceof com.yy.hiyo.channel.component.setting.data.i) == false) goto L8;
        com.yy.hiyo.channel.component.setting.data.i r2 = (com.yy.hiyo.channel.component.setting.data.i) r1;
    L9:
        if (r2 == null) goto L4;
        r2.i(false);
        goto L4
    L8:
        r2 = null;
        goto L9
    }

    public static /* synthetic */ void Jc(z3 r0, List r1, int r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = 1;
    L5:
        r0.Ic(r1, r2);
    }

    public static /* synthetic */ void Sc(z3 r0, String r1, int r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = null;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = R.drawable.default_no_data;
    L8:
        r0.Oc(r1, r2);
    }

    private final void Yc(int r10, int r11) {
        List<T> r0 = this.c.r();
        com.yy.hiyo.channel.component.setting.data.p r5 = null;
        com.yy.hiyo.channel.component.setting.data.q r6 = null;
        if (r10 != 5) goto L5;
        Iterator r1 = r0.iterator();
    L29:
        if (r1.hasNext() == false) goto L38;
        Object r7 = r1.next();
        IGroupItem r8 = (IGroupItem) r7;
        if ((r8 instanceof com.yy.hiyo.channel.component.setting.data.p) == true) goto L33;
    L35:
        boolean r9 = false;
    L36:
        if (r9 == false) goto L29;
    L39:
        IGroupItem r12 = (IGroupItem) r7;
        if ((r12 instanceof com.yy.hiyo.channel.component.setting.data.p) == false) goto L42;
        r5 = (com.yy.hiyo.channel.component.setting.data.p) r12;
    L42:
        if (r5 == null) goto L44;
        com.yy.hiyo.channel.component.setting.data.o r13 = r5.b();
        r13.e(r13.a() + r11);
    L44:
        int r14 = kotlin.collections.r.m0(r0, r12);
        if (r14 == (-1)) goto L59;
    L46:
        this.c.notifyItemChanged(r14);
        return;
    L59:
        return;
    L33:
        if (((com.yy.hiyo.channel.component.setting.data.p) r8).b().c() != r10) goto L35;
        r9 = true;
        goto L36
    L38:
        r7 = null;
        goto L39
    L5:
        if (r10 != 10) goto L60;
        Iterator r2 = r0.iterator();
    L9:
        if (r2.hasNext() == false) goto L18;
        Object r15 = r2.next();
        IGroupItem r16 = (IGroupItem) r15;
        if ((r16 instanceof com.yy.hiyo.channel.component.setting.data.q) == true) goto L13;
    L15:
        boolean r17 = false;
    L16:
        if (r17 == false) goto L9;
    L19:
        IGroupItem r18 = (IGroupItem) r15;
        if ((r18 instanceof com.yy.hiyo.channel.component.setting.data.q) == false) goto L22;
        r6 = (com.yy.hiyo.channel.component.setting.data.q) r18;
    L22:
        if (r6 == null) goto L24;
        com.yy.hiyo.channel.component.setting.data.o r19 = r6.b();
        r19.e(r19.a() + r11);
    L24:
        r14 = kotlin.collections.r.m0(r0, r18);
        if (r14 != (-1)) goto L46;
        return;
    L13:
        if (((com.yy.hiyo.channel.component.setting.data.q) r16).b().c() != r10) goto L15;
        r17 = true;
        goto L16
    L18:
        r15 = null;
        goto L19
    }

    private final List<IGroupItem<?>> ad(List<? extends IGroupItem<?>> r4, int r5) {
        ArrayList r0 = new ArrayList();
        r0.addAll(r4);
        Iterator<? extends IGroupItem<?>> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L10;
        IGroupItem<?> r1 = r6.next();
        if ((r1 instanceof com.yy.hiyo.channel.component.setting.data.i) == false) goto L4;
        ((com.yy.hiyo.channel.component.setting.data.i) r1).m(r5);
        if (this.c.r().contains(r1) == false) goto L4;
        r0.remove(r1);
        goto L4
    L10:
        return r0;
    }

    public static /* synthetic */ void gc(z3 r0, com.scwang.smartrefresh.layout.api.i r1) {
        hc(r0, r1);
    }

    private static final void hc(z3 r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.a.t1();
    }

    public static final /* synthetic */ int jc() {
        return l;
    }

    public final void Ac(@NotNull com.yy.hiyo.channel.component.setting.data.i r12) {
        Intrinsics.checkNotNullParameter(r12, "memberItem");
        List<T> r0 = this.c.r();
        Iterator r1 = r0.iterator();
    L3:
        com.yy.hiyo.channel.component.setting.data.p r3 = null;
        if (r1.hasNext() == false) goto L21;
        Object r2 = r1.next();
        Object r4 = ((IGroupItem) r2).a();
        if ((r4 instanceof com.yy.hiyo.channel.component.setting.data.g) == false) goto L8;
        com.yy.hiyo.channel.component.setting.data.g r5 = (com.yy.hiyo.channel.component.setting.data.g) r4;
    L9:
        if (r5 == null) goto L13;
        UserInfoKS r6 = r5.c();
        if (r6 == null) goto L13;
        Long r7 = Long.valueOf(r6.uid);
    L14:
        UserInfoKS r8 = r12.c().c();
        if (r8 == null) goto L17;
        Long r9 = Long.valueOf(r8.uid);
    L19:
        if (Intrinsics.c(r7, r9) == false) goto L3;
    L22:
        IGroupItem r10 = (IGroupItem) r2;
        if (r10 == null) goto L27;
        int r11 = r0.indexOf(r10);
        if (r11 == (-1)) goto L27;
        this.c.x(r11);
        Yc(5, -1);
    L27:
        Iterator r13 = r0.iterator();
    L29:
        if (r13.hasNext() == false) goto L45;
        Object r14 = r13.next();
        IGroupItem r15 = (IGroupItem) r14;
        boolean r16 = false;
        if (r15.type() != 3) goto L43;
        Object r17 = r15.a();
        if ((r17 instanceof com.yy.hiyo.channel.component.setting.data.o) == false) goto L35;
        com.yy.hiyo.channel.component.setting.data.o r18 = (com.yy.hiyo.channel.component.setting.data.o) r17;
    L36:
        if (r18 != null) goto L38;
    L40:
        boolean r19 = false;
    L41:
        if (r19 == false) goto L43;
        r16 = true;
        goto L43
    L38:
        if (r18.c() != 5) goto L40;
        r19 = true;
        goto L41
    L35:
        r18 = null;
    L43:
        if (r16 == false) goto L29;
    L46:
        IGroupItem r20 = (IGroupItem) r14;
        if (r20 != null) goto L51;
        this.c.t(r12);
    L49:
        Yc(10, 1);
        return;
    L51:
        if ((r20 instanceof com.yy.hiyo.channel.component.setting.data.p) == false) goto L53;
        r3 = (com.yy.hiyo.channel.component.setting.data.p) r20;
    L53:
        if (r3 == null) goto L67;
        int r21 = r0.indexOf(r3);
        if (r21 == (-1)) goto L68;
        this.c.s(r21, r12);
        goto L49
    L68:
        return;
    L67:
        return;
    L45:
        r14 = null;
        goto L46
    L17:
        r9 = null;
    L13:
        r7 = null;
        goto L14
    L8:
        r5 = null;
        goto L9
    L21:
        r2 = null;
        goto L22
    }

    public final void Bc(@NotNull List<? extends IGroupItem<?>> r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "datas");
        List<IGroupItem<?>> r4 = ad(r2, r3);
        qc(r2);
        this.b.r();
        this.c.u(r4);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public void C5(int r5) {
        IGroupItem r0 = (IGroupItem) this.c.r().get(r5);
        com.yy.hiyo.channel.component.setting.data.g r2 = null;
        if ((r0 instanceof com.yy.hiyo.channel.component.setting.data.i) == false) goto L5;
        com.yy.hiyo.channel.component.setting.data.i r1 = (com.yy.hiyo.channel.component.setting.data.i) r0;
    L6:
        boolean r3 = false;
        if (r1 != null) goto L9;
    L11:
        if (r3 == false) goto L13;
        return;
    L13:
        Object r4 = r0.a();
        if ((r4 instanceof com.yy.hiyo.channel.component.setting.data.g) == false) goto L16;
        r2 = (com.yy.hiyo.channel.component.setting.data.g) r4;
    L16:
        if (r2 == null) goto L21;
        UserInfoKS r6 = r2.c();
        if (r6 == null) goto L22;
        this.a.ls(r6.uid, r5);
        return;
    L22:
        return;
    L21:
        return;
    L9:
        if (r1.e() == true) goto L11;
        r3 = true;
        goto L11
    L5:
        r1 = null;
        goto L6
    }

    public final void Ec(int r2, int r3) {
        this.c.x(r3);
        Yc(r2, -1);
    }

    public final void Ic(@NotNull List<? extends IGroupItem<?>> r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "datas");
        uc();
        List<IGroupItem<?>> r4 = ad(r2, r3);
        qc(r2);
        this.b.r();
        this.c.setData(r4);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public boolean J() {
        return this.a.J();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public void K3(int r2, int r3) {
        com.yy.hiyo.channel.component.setting.callback.r.a.i(this, r2, r3);
        if (r2 < 0) goto L5;
    L7:
        this.a.h8(r2, (IGroupItem) this.c.r().get(r2));
        return;
    L5:
        if (r2 < this.c.getItemCount()) goto L7;
    }

    public final void Kc(int r3, boolean r4) {
        Object r0 = this.c.r().get(r3);
        if ((r0 instanceof com.yy.hiyo.channel.component.setting.data.i) == false) goto L5;
        com.yy.hiyo.channel.component.setting.data.i r1 = (com.yy.hiyo.channel.component.setting.data.i) r0;
    L6:
        if (r1 == null) goto L9;
        r1.i(r4);
    L9:
        this.c.notifyItemChanged(r3);
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void Mc(int r2, int r3, int r4, int r5) {
        this.g.u0(r2, r4, r3, r5);
    }

    public final void Nc(int r2, int r3) {
        this.g.t0(r2, r3);
    }

    public final void Oc(@Nullable String r3, int r4) {
        if (r3 == null) goto L5;
        this.f.showNoData(r4, r3, null);
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar.b
    public void R(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        this.a.R(r2);
    }

    public final void Tc(int r4) {
        ChannelMemberTopBar r0 = this.g;
        String r5 = com.yy.base.utils.x0.l(R.string.title_channel_multi_delete, new Object[]{Integer.valueOf(r4)});
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.title…hannel_multi_delete, num)");
        r0.setRightBtn(r5);
    }

    public final void Uc(@NotNull HashMap<Long, Boolean> r12) {
        Intrinsics.checkNotNullParameter(r12, "onlineData");
        Collection r0 = this.c.r();
        Iterator<Map.Entry<Long, Boolean>> r13 = r12.entrySet().iterator();
    L4:
        if (r13.hasNext() == false) goto L39;
        Map.Entry<Long, Boolean> r1 = r13.next();
        Iterator r2 = r0.iterator();
    L6:
        com.yy.hiyo.channel.component.setting.data.g r4 = null;
        if (r2.hasNext() == false) goto L23;
        Object r3 = r2.next();
        IGroupItem r5 = (IGroupItem) r3;
        if ((r5 instanceof com.yy.hiyo.channel.component.setting.data.i) == false) goto L11;
        com.yy.hiyo.channel.component.setting.data.i r6 = (com.yy.hiyo.channel.component.setting.data.i) r5;
    L12:
        boolean r7 = false;
        if (r6 == null) goto L21;
        com.yy.hiyo.channel.component.setting.data.g r8 = r6.c();
        if (r8 == null) goto L21;
        UserInfoKS r9 = r8.c();
        if (r9 == null) goto L21;
        if (r9.uid != r1.getKey().longValue()) goto L21;
        r7 = true;
    L21:
        if (r7 == false) goto L6;
    L24:
        IGroupItem r10 = (IGroupItem) r3;
        if (r10 == null) goto L4;
        if ((r10 instanceof com.yy.hiyo.channel.component.setting.data.i) == false) goto L29;
        com.yy.hiyo.channel.component.setting.data.i r11 = (com.yy.hiyo.channel.component.setting.data.i) r10;
    L30:
        if (r11 == null) goto L32;
        r4 = r11.c();
    L32:
        if (r4 == null) goto L4;
        if (r1.getValue().booleanValue() == false) goto L37;
        long r14 = 1;
    L38:
        r4.d(r14);
        goto L4
    L37:
        r14 = 0;
        goto L38
    L29:
        r11 = null;
        goto L30
    L11:
        r6 = null;
        goto L12
    L23:
        r3 = null;
        goto L24
    L39:
        this.c.notifyDataSetChanged();
    }

    public final void Vc(int r3, boolean r4) {
        if (r3 < this.c.r().size()) goto L5;
        return;
    L5:
        IGroupItem r0 = (IGroupItem) this.c.r().get(r3);
        if ((r0 instanceof com.yy.hiyo.channel.component.setting.data.i) == false) goto L8;
        com.yy.hiyo.channel.component.setting.data.i r1 = (com.yy.hiyo.channel.component.setting.data.i) r0;
    L9:
        if (r1 == null) goto L12;
        r1.l(r4);
    L12:
        this.c.notifyItemChanged(r3);
        return;
    L8:
        r1 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar.b
    public void X() {
        this.a.X();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public void Z2(int r2, int r3, boolean r4, @Nullable com.yy.hiyo.channel.component.setting.data.i r5) {
        this.a.Z2(r2, r3, r4, r5);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public void Za(int r4) {
        Object r0 = this.c.r().get(r4);
        if ((r0 instanceof com.yy.hiyo.channel.component.setting.data.i) == false) goto L5;
        com.yy.hiyo.channel.component.setting.data.i r1 = (com.yy.hiyo.channel.component.setting.data.i) r0;
    L6:
        if (r1 == null) goto L9;
        this.a.mo758do(r4, r1, r1.e());
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public boolean d1(@Nullable Long r2) {
        return this.a.d1(r2);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public void ea(int r3, @NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "itemView");
        com.yy.hiyo.channel.component.setting.callback.r.a.j(this, r3, r4);
        this.a.dc(r3, (IGroupItem) this.c.r().get(r3), r4);
    }

    @NotNull
    public final GroupItemListAdapter<IGroupItem<?>> getAdapter() {
        return this.c;
    }

    @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar.b
    @Nullable
    public DefaultWindow getCurWindow() {
        return this.a.getCurWindow();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    @NotNull
    public String getCurrentSearchKey() {
        return this.g.getQuery();
    }

    public final int getItemCount() {
        return this.c.getItemCount();
    }

    public final int getMode() {
        return this.g.getMode();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public int getMyRole() {
        return this.a.getMyRole();
    }

    @NotNull
    public final View getOffsetView() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hideLoading() {
        this.f.hideLoading();
    }

    public final void hideNoData() {
        this.f.hideNoData();
    }

    public final void lc(int r2, @NotNull com.yy.hiyo.channel.component.setting.data.i r3) {
        Intrinsics.checkNotNullParameter(r3, "item");
        this.c.t(r3);
        Yc(r2, 1);
    }

    @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar.b
    public void ma() {
        int r0 = this.i;
        if (r0 != k) goto L6;
        this.a.qo(this.h);
        return;
    L6:
        if (r0 != l) goto L10;
        this.a.tM();
        return;
    }

    public final void mc() {
        boolean r0 = !this.h;
        this.h = r0;
        this.g.Z(r0);
        if (this.h == true) goto L5;
        Fc();
    L5:
        Iterator r1 = this.c.r().iterator();
    L6:
        com.yy.hiyo.channel.component.setting.data.a r4 = null;
        if (r1.hasNext() == false) goto L14;
        Object r2 = r1.next();
        if (((IGroupItem) r2).type() != 2) goto L11;
        boolean r5 = true;
    L12:
        if (r5 == false) goto L6;
    L16:
        if ((r2 instanceof com.yy.hiyo.channel.component.setting.data.b) == false) goto L18;
        com.yy.hiyo.channel.component.setting.data.b r3 = (com.yy.hiyo.channel.component.setting.data.b) r2;
    L19:
        if (r3 == null) goto L22;
        r3.d(!this.h);
    L22:
        Iterator r6 = this.c.r().iterator();
    L24:
        if (r6.hasNext() == false) goto L31;
        Object r7 = r6.next();
        if (((IGroupItem) r7).type() != 11) goto L28;
        boolean r8 = true;
    L29:
        if (r8 == false) goto L24;
    L33:
        if ((r7 instanceof com.yy.hiyo.channel.component.setting.data.a) == false) goto L35;
        r4 = (com.yy.hiyo.channel.component.setting.data.a) r7;
    L35:
        if (r4 == null) goto L38;
        r4.d(!this.h);
    L38:
        this.c.notifyDataSetChanged();
        return;
    L28:
        r8 = false;
        goto L29
    L31:
        r7 = null;
        goto L33
    L18:
        r3 = null;
        goto L19
    L11:
        r5 = false;
        goto L12
    L14:
        r2 = null;
        goto L16
    }

    @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar.b
    public void onBack() {
        this.a.onBack();
    }

    public final void pc(int r2) {
        this.g.b0(r2);
    }

    public final void qc(@NotNull List<? extends IGroupItem<?>> r11) {
        Intrinsics.checkNotNullParameter(r11, "dates");
        List<com.yy.hiyo.channel.component.setting.data.i> r0 = this.a.Nw();
        if (r0 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == false) goto L11;
        return;
    L11:
        Iterator<? extends IGroupItem<?>> r12 = r11.iterator();
    L13:
        if (r12.hasNext() == false) goto L30;
        IGroupItem<?> r4 = r12.next();
        if ((r4 instanceof com.yy.hiyo.channel.component.setting.data.i) == false) goto L13;
        Iterator<T> r5 = r0.iterator();
        boolean r6 = false;
    L18:
        if (r5.hasNext() == false) goto L29;
        ChannelUser r7 = ((com.yy.hiyo.channel.component.setting.data.i) r5.next()).c().a();
        Long r8 = null;
        if (r7 == null) goto L22;
        Long r9 = Long.valueOf(r7.uid);
    L23:
        ChannelUser r10 = ((com.yy.hiyo.channel.component.setting.data.i) r4).c().a();
        if (r10 == null) goto L27;
        r8 = Long.valueOf(r10.uid);
    L27:
        if (Intrinsics.c(r9, r8) == false) goto L18;
        r6 = true;
        goto L18
    L22:
        r9 = null;
        goto L23
    L29:
        ((com.yy.hiyo.channel.component.setting.data.i) r4).i(r6);
        goto L13
    L30:
        return;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r3 = false;
        goto L9
    }

    public final void setLeftTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "title");
        this.g.setLeftTitle(r2);
    }

    public final void setPageMode(int r1) {
        this.i = r1;
    }

    public final void setRightBtn(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        this.g.setRightBtn(r2);
    }

    public final void setSearchTip(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "tip");
        this.g.setSearchTip(r2);
    }

    public final void showError() {
        this.f.showError(R.drawable.default_error_status, com.yy.base.utils.x0.k(R.string.str_network_not_capable));
    }

    public final void showLoading() {
        this.f.showLoading();
    }

    public final void uc() {
        this.c.r().clear();
        this.c.notifyDataSetChanged();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public boolean v3() {
        return this.h;
    }

    public final void wc(@Nullable List<com.yy.hiyo.channel.component.setting.data.i> r9) {
        if (r9 == null) goto L43;
        List<T> r0 = this.c.r();
        Iterator<com.yy.hiyo.channel.component.setting.data.i> r10 = r9.iterator();
        int r1 = 0;
        int r2 = 0;
    L5:
        if (r10.hasNext() == false) goto L26;
        com.yy.hiyo.channel.component.setting.data.i r3 = r10.next();
        if (r0.contains(r3) == false) goto L5;
        r0.remove(r3);
        Integer r7 = null;
        if ((r3 instanceof com.yy.hiyo.channel.component.setting.data.i) == true) goto L12;
        r3 = null;
    L12:
        if (r3 == null) goto L5;
        ChannelUser r4 = r3.c().a();
        if (r4 == null) goto L16;
        r7 = Integer.valueOf(r4.roleType);
    L16:
        if (r7 == null) goto L21;
        if (r7.intValue() != 10) goto L21;
        r1 = r1 + 1;
    L21:
        if (r7 == null) goto L5;
        if (r7.intValue() != 5) goto L5;
        r2 = r2 + 1;
        goto L5
    L26:
        Yc(10, -r1);
        Yc(5, -r2);
        this.c.notifyDataSetChanged();
        return;
    }

    public final void xc() {
        this.b.v();
    }
}
