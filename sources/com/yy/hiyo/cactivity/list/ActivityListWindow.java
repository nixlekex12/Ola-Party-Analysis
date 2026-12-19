package com.yy.hiyo.cactivity.list;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.architecture.LifecycleWindow2;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.cactivity.base.bean.RoomListData;
import com.yy.hiyo.cactivity.base.param.ActItemSource;
import com.yy.hiyo.cactivity.create.d0;
import com.yy.hiyo.cactivity.databinding.n;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.y;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ActivityListWindow extends LifecycleWindow2 implements com.yy.appbase.room.b {

    @NotNull
    public static final a o = null;

    @NotNull
    private final com.yy.hiyo.cactivity.base.param.d f;

    @NotNull
    private final com.yy.hiyo.cactivity.base.bean.d g;

    @NotNull
    private final d0 h;

    @NotNull
    private final n i;

    @NotNull
    private final com.yy.hiyo.cactivity.base.service.d j;

    @NotNull
    private final com.yy.hiyo.cactivity.base.service.g k;

    @NotNull
    private final me.drakeet.multitype.f l;

    @NotNull
    private final com.yy.base.event.kvo.helper.a m;

    @NotNull
    private final com.yy.framework.core.ui.dialog.frame.h n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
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

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ ActivityListWindow a;

        public c(ActivityListWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActivityListWindow.Jc(this.a).qh();
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ ActivityListWindow a;

        public d(ActivityListWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActivityListWindow.Jc(this.a).qh();
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ ActivityListWindow a;

        public e(ActivityListWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActivityListWindow.Jc(this.a).qh();
        }
    }

    public static final class f extends RecyclerView.l {
        f() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            RecyclerView.a0 r6 = r4.findContainingViewHolder(r3);
            if (r6 == null) goto L5;
            int r7 = r6.getAdapterPosition();
        L7:
            if (r7 != 0) goto L9;
            int r0 = 15;
        L10:
            r2.top = CommonExtensionsKt.d(r0).intValue();
            r2.left = CommonExtensionsKt.d(15).intValue();
            r2.right = CommonExtensionsKt.d(15).intValue();
            RecyclerView.Adapter r8 = r4.getAdapter();
            if (r8 == null) goto L13;
            int r9 = r8.getItemCount();
        L15:
            if (r7 != (r9 - 1)) goto L18;
            r2.bottom = CommonExtensionsKt.d(20).intValue();
            return;
        L18:
            return;
        L13:
            r9 = 0;
            goto L15
        L9:
            r0 = 10;
            goto L10
        L5:
            r7 = -1;
            goto L7
        }
    }

    @SourceDebugExtension
    public static final class g implements Runnable {
        final /* synthetic */ ActivityListWindow a;

        public g(ActivityListWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActivityListWindow.Kc(this.a).refresh(ActivityListWindow.Mc(this.a).a());
        }
    }

    @SourceDebugExtension
    public static final class h implements Runnable {
        final /* synthetic */ ActivityListWindow a;

        public h(ActivityListWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActivityListWindow.Ic(this.a).i.r();
        }
    }

    @SourceDebugExtension
    public static final class i implements Runnable {
        final /* synthetic */ ActivityListWindow a;

        public i(ActivityListWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActivityListWindow.Ic(this.a).i.w();
        }
    }

    static {
        o = new a(null);
    }

    public ActivityListWindow(@NotNull com.yy.hiyo.cactivity.base.param.d r4, @NotNull com.yy.hiyo.cactivity.base.bean.d r5, @Nullable Context r6, @NotNull d0 r7) {
        Intrinsics.checkNotNullParameter(r4, "openListParam");
        Intrinsics.checkNotNullParameter(r5, "configData");
        Intrinsics.checkNotNullParameter(r7, "callBacks");
        super(r6, r7, "ActivityListWindow");
        this.f = r4;
        this.g = r5;
        this.h = r7;
        ViewGroup r8 = getBaseLayer();
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        boolean r10 = true;
        LayoutInflater r1 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        n r11 = n.c(r1, r8, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…stWindowBinding::inflate)");
        this.i = r11;
        com.yy.hiyo.cactivity.base.service.d r12 = (com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class);
        this.j = r12;
        if (dd() == true) goto L10;
        com.yy.hiyo.cactivity.base.service.g r13 = r12.F3();
    L11:
        this.k = r13;
        this.l = new me.drakeet.multitype.f();
        this.m = new com.yy.base.event.kvo.helper.a(this);
        this.n = new com.yy.framework.core.ui.dialog.frame.h(r6);
        if (dd() == false) goto L14;
        YYImageView r14 = r11.g;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.ivHelp");
        com.yy.weight.extensions.k.E(r14);
    L24:
        bd(r6);
        Oc();
        return;
    L14:
        YYConstraintLayout r15 = r11.c;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.createLayout");
        int r2 = 0;
        if (this.g.b().a() == true) goto L17;
    L19:
        r10 = false;
    L20:
        if (r10 == true) goto L23;
        r2 = 8;
    L23:
        r15.setVisibility(r2);
        goto L24
    L17:
        if ((!r13.a(this.f.a()).getList().isEmpty()) == false) goto L19;
    L10:
        r13 = r12.N7();
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r16 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r16, "from(context)");
        r11 = n.c(r16, r8, true);
        goto L7
    }

    public static /* synthetic */ void Ac(ActivityListWindow r0, View r1) {
        ad(r0, r1);
    }

    public static /* synthetic */ void Bc(ActivityListWindow r0, View r1) {
        Vc(r0, r1);
    }

    public static /* synthetic */ void Cc(ActivityListWindow r0, com.scwang.smartrefresh.layout.api.i r1) {
        Sc(r0, r1);
    }

    public static /* synthetic */ void Ec(ActivityListWindow r0, View r1) {
        Yc(r0, r1);
    }

    public static /* synthetic */ void Fc(ActivityListWindow r0, com.scwang.smartrefresh.layout.api.i r1) {
        Tc(r0, r1);
    }

    public static final /* synthetic */ n Ic(ActivityListWindow r0) {
        return r0.i;
    }

    public static final /* synthetic */ d0 Jc(ActivityListWindow r0) {
        return r0.h;
    }

    public static final /* synthetic */ com.yy.hiyo.cactivity.base.service.g Kc(ActivityListWindow r0) {
        return r0.k;
    }

    public static final /* synthetic */ com.yy.hiyo.cactivity.base.param.d Mc(ActivityListWindow r0) {
        return r0.f;
    }

    public static final /* synthetic */ void Nc(ActivityListWindow r0) {
        r0.i();
    }

    private final void Oc() {
        this.i.i.T(new com.yy.hiyo.cactivity.list.f(this));
        this.i.i.R(new com.yy.hiyo.cactivity.list.g(this));
        this.m.d(this.k.a(this.f.a()));
        this.i.d.b.setOnClickListener(new com.yy.hiyo.cactivity.list.h(this));
        this.i.d.d.setOnClickListener(new com.yy.hiyo.cactivity.list.i(this));
        this.i.b.setOnClickListener(new j(this));
        this.i.g.setOnClickListener(new k(this));
    }

    private static final void Sc(ActivityListWindow r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.i();
    }

    private static final void Tc(ActivityListWindow r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.h();
    }

    private static final void Uc(ActivityListWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.j.Ht().a(new com.yy.hiyo.cactivity.base.param.a(r2.f.a()));
        u.X(new c(r2), 1000);
    }

    private static final void Vc(ActivityListWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.cactivity.base.service.g.a.b(r2.j.kk(), null, 1, null);
        u.X(new d(r2), 1000);
    }

    private static final void Yc(ActivityListWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.j.Ht().a(new com.yy.hiyo.cactivity.base.param.a(r2.f.a()));
        u.X(new e(r2), 1000);
    }

    private static final void ad(ActivityListWindow r6, View r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        com.yy.framework.core.ui.dialog.frame.h r8 = r6.n;
        String r1 = UriProvider.A();
        Intrinsics.checkNotNullExpressionValue(r1, "getChannelActivityRuleUrl()");
        r8.x(new com.yy.appbase.ui.dialog.k(r1, false, false, 6, null));
    }

    private final void bd(Context r9) {
        this.i.h.setAdapter(this.l);
        this.i.h.setLayoutManager(new LinearLayoutManager(r9, 1, false));
        me.drakeet.multitype.f r10 = this.l;
        ActItemVH.Companion r1 = ActItemVH.l;
        if (cd() == false) goto L6;
        ActItemSource r2 = ActItemSource.Family;
    L9:
        r10.w(com.yy.hiyo.cactivity.base.bean.a.class, ActItemVH.Companion.b(r1, r2, this.f.a(), new ActivityListWindow$initRecyclerView$1(this), null, 8, null));
        this.l.y(this.k.a(this.f.a()).getList());
        this.i.h.addItemDecoration(new f());
        return;
    L6:
        if (dd() == false) goto L8;
        r2 = ActItemSource.Drawer;
        goto L9
    L8:
        r2 = ActItemSource.RoomList;
        goto L9
    }

    private final boolean cd() {
        ChannelDetailInfo r0 = ((l) ServiceManagerProxy.getService(l.class)).tm(this.f.a()).x().a1();
        if (r0 == null) goto L7;
        ChannelInfo r1 = r0.baseInfo;
        if (r1 == null) goto L7;
        Boolean r2 = Boolean.valueOf(r1.isFamily());
    L9:
        return com.yy.appbase.extension.a.a(r2);
    L7:
        r2 = null;
        goto L9
    }

    private final boolean dd() {
        return this.f.b();
    }

    private final void e9() {
        SmartRefreshLayout r0 = this.i.i;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.refreshLayout");
        com.yy.weight.extensions.k.E(r0);
        YYConstraintLayout r1 = this.i.d.b();
        Intrinsics.checkNotNullExpressionValue(r1, "binding.emptyLayout.root");
        com.yy.weight.extensions.k.Y(r1);
        YYConstraintLayout r2 = this.i.c;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.createLayout");
        com.yy.weight.extensions.k.E(r2);
        YYLinearLayout r3 = this.i.d.b;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.emptyLayout.createBtn");
        boolean r4 = true;
        int r5 = 0;
        if (dd() == false) goto L5;
    L7:
        boolean r6 = false;
    L9:
        if (r6 == false) goto L11;
        int r7 = 0;
    L12:
        r3.setVisibility(r7);
        YYLinearLayout r8 = this.i.d.d;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.emptyLayout.toHallLayout");
        if (dd() == false) goto L15;
    L17:
        r4 = false;
    L18:
        if (r4 == true) goto L21;
        r5 = 8;
    L21:
        r8.setVisibility(r5);
        return;
    L15:
        if (this.g.b().a() == true) goto L17;
    L11:
        r7 = 8;
        goto L12
    L5:
        if (this.g.b().a() == false) goto L7;
        r6 = true;
        goto L9
    }

    private final void ed() {
        if (dd() == false) goto L19;
        com.yy.hiyo.channel.base.service.j r0 = ((l) ServiceManagerProxy.getService(l.class)).tm(this.f.a());
        if (r0 == null) goto L13;
        y r1 = r0.x();
        if (r1 == null) goto L13;
        ChannelDetailInfo r2 = r1.a1();
        if (r2 == null) goto L13;
        ChannelInfo r3 = r2.baseInfo;
        if (r3 == null) goto L13;
        Boolean r4 = Boolean.valueOf(r3.isFamily());
    L15:
        if (com.yy.appbase.extension.a.a(r4) == false) goto L17;
        com.yy.hiyo.cactivity.base.report.a r5 = com.yy.hiyo.cactivity.base.report.a.a;
        String r6 = this.f.a();
        Map<String, String> r7 = j0.k(new Pair[]{new Pair("isFamily", "true"), new Pair("Family_id", this.f.a())});
    L18:
        r5.e("Party_sidebar_group_activity_page_show", r6, r7);
        return;
    L17:
        r5 = com.yy.hiyo.cactivity.base.report.a.a;
        r6 = this.f.a();
        r7 = j0.e(new Pair("isFamily", "false"));
    L13:
        r4 = null;
        goto L15
    L19:
        com.yy.hiyo.cactivity.base.report.a.f(com.yy.hiyo.cactivity.base.report.a.a, "activity_list_show", this.f.a(), null, 4, null);
    }

    private final void gd() {
        SmartRefreshLayout r0 = this.i.i;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.refreshLayout");
        com.yy.weight.extensions.k.Y(r0);
        YYConstraintLayout r1 = this.i.d.b();
        Intrinsics.checkNotNullExpressionValue(r1, "binding.emptyLayout.root");
        com.yy.weight.extensions.k.E(r1);
        YYConstraintLayout r2 = this.i.c;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.createLayout");
        int r3 = 0;
        if (dd() == false) goto L5;
    L7:
        boolean r4 = false;
    L8:
        if (r4 == true) goto L11;
        r3 = 8;
    L11:
        r2.setVisibility(r3);
        return;
    L5:
        if (this.g.b().a() == false) goto L7;
        r4 = true;
        goto L8
    }

    private final void h() {
        this.k.f(this.f.a());
        u.X(new h(this), 300);
    }

    private final void i() {
        this.k.refresh(this.f.a());
        u.X(new i(this), 300);
    }

    public static /* synthetic */ void xc(ActivityListWindow r0, View r1) {
        Uc(r0, r1);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @NotNull
    public View getNeedOffsetView() {
        SimpleTitleBar r0 = this.i.j;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.titleBar");
        return r0;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onCreate() {
        super.onCreate();
        u.X(new g(this), 800);
        ed();
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onDestroy() {
        super.onDestroy();
        this.m.a();
        this.n.g();
    }

    @Override // com.yy.appbase.room.b
    public boolean s7() {
        return true;
    }

    @KvoMethodAnnotation(name = "kvo_has_more", sourceClass = RoomListData.class)
    public final void updateHasMore(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "kvoEvent");
        SmartRefreshLayout r0 = this.i.i;
        Object r4 = r3.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r4, "kvoEvent.caseNewValue(false)");
        r0.K(((Boolean) r4).booleanValue());
    }

    @KvoMethodAnnotation(name = "kvo_act_list", sourceClass = RoomListData.class)
    public final void updateListData(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "kvoEvent");
        com.yy.base.event.kvo.list.a r0 = (com.yy.base.event.kvo.list.a) r3.o();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r3.i() == false) goto L7;
    L10:
        KvoListHelper.a r1 = KvoListHelper.a(r3);
        KvoListHelper.KvoListChangeType r4 = KvoListHelper.b(r3);
        int r5 = b.a[r4.ordinal()];
        if (r5 != 1) goto L13;
        this.l.notifyItemRangeInserted(r1.a, r1.b);
        return;
    L13:
        if (r5 != 2) goto L15;
        this.l.notifyItemRangeChanged(r1.a, r1.b);
        return;
    L15:
        if (r5 != 3) goto L17;
        this.l.notifyItemRangeRemoved(r1.a, r1.b);
        return;
    L17:
        if (r5 != 4) goto L19;
        this.l.notifyDataSetChanged();
        return;
    L19:
        if (r5 != 5) goto L32;
        me.drakeet.multitype.f r6 = this.l;
        int r2 = r1.a;
        r6.notifyItemMoved(r2, r1.b + r2);
        return;
    L32:
        return;
    L7:
        if (r0.isEmpty() == false) goto L9;
        e9();
        goto L10
    L9:
        gd();
        goto L10
    }
}
