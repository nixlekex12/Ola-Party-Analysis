package com.yy.hiyo.teamup.list.player;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.architecture.LifecycleWindow2;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.hiyo.teamup.list.base.TeamUpPlayerModuleData;
import com.yy.hiyo.teamup.list.bean.TeamUpFilter;
import com.yy.hiyo.teamup.list.bean.TeamUpPlayerBean;
import com.yy.hiyo.teamup.list.o;
import com.yy.hiyo.teamup.list.viewholder.TeamUpPlayerVH;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class TeamUpPlayerWindow extends LifecycleWindow2 implements com.yy.appbase.common.event.c {

    @NotNull
    public static final a k = null;

    @NotNull
    private final com.yy.hiyo.teamup.list.player.a f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;

    @NotNull
    private final com.yy.hiyo.teamup.list.base.d h;

    @NotNull
    private final me.drakeet.multitype.f i;

    @NotNull
    private final com.yy.hiyo.teamup.list.databinding.d j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;
        public static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[KvoListHelper.KvoListChangeType.values().length];
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Insert.ordinal()] = 1;     // Catch: NoSuchFieldError -> L18
        L31:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Replace.ordinal()] = 2;     // Catch: NoSuchFieldError -> L19
        L43:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Remove.ordinal()] = 3;     // Catch: NoSuchFieldError -> L20
        L33:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Reload.ordinal()] = 4;     // Catch: NoSuchFieldError -> L21
        L35:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Move.ordinal()] = 5;     // Catch: NoSuchFieldError -> L22
        L11:
            a = r0;
            int[] r1 = new int[TeamUpPlayerModuleData.Status.values().length];
            r1[TeamUpPlayerModuleData.Status.ShowData.ordinal()] = 1;     // Catch: NoSuchFieldError -> L23
        L29:
            r1[TeamUpPlayerModuleData.Status.Loading.ordinal()] = 2;     // Catch: NoSuchFieldError -> L24
        L37:
            r1[TeamUpPlayerModuleData.Status.NoData.ordinal()] = 3;     // Catch: NoSuchFieldError -> L25
        L27:
            r1[TeamUpPlayerModuleData.Status.Error.ordinal()] = 4;     // Catch: NoSuchFieldError -> L26
        L16:
            b = r1;
        }
    }

    public static final class c implements com.yy.appbase.common.event.b {
        final /* synthetic */ TeamUpPlayerWindow a;

        c(TeamUpPlayerWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.event.b
        public void ne(@NotNull com.yy.appbase.common.event.a r1, @Nullable Map<String, ? extends Object> r2) {
            Intrinsics.checkNotNullParameter(r1, "event");
            if ((r1 instanceof com.yy.hiyo.teamup.list.event.b) == false) goto L6;
            TeamUpPlayerWindow.Fc(this.a).B();
            return;
        }
    }

    public static final class d extends RecyclerView.l {
        private final int a;
        private final int b;
        final /* synthetic */ TeamUpPlayerWindow c;

        d(TeamUpPlayerWindow r1) {
            this.c = r1;
            this.a = w0.d(10.0f);
            this.b = w0.d(15.0f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            int r6 = r4.getChildAdapterPosition(r3);
            if (r6 >= 0) goto L5;
        L7:
            boolean r7 = false;
        L8:
            if (r7 == false) goto L28;
            Object r8 = TeamUpPlayerWindow.Fc(this.c).a().getDataList().get(r6);
            if ((r8 instanceof TeamUpFilter) == false) goto L12;
        L26:
            r2.set(0, 0, 0, 0);
            return;
        L12:
            if ((r8 instanceof com.yy.hiyo.teamup.list.bean.a) == true) goto L26;
            if (e0.i() == false) goto L21;
            if (r6 != 0) goto L19;
        L22:
            int r9 = this.b;
            r2.set(r9, this.a, r9, 0);
            return;
        L19:
            if (r6 != r.o(TeamUpPlayerWindow.Fc(this.c).a().getDataList())) goto L22;
        L25:
            int r10 = this.b;
            int r11 = this.a;
            r2.set(r10, r11, r10, r11);
            return;
        L21:
            if (r6 == 0) goto L22;
            if (r6 != r.o(TeamUpPlayerWindow.Fc(this.c).a().getDataList())) goto L22;
        L28:
            return;
        L5:
            if (r6 >= TeamUpPlayerWindow.Fc(this.c).a().getDataList().size()) goto L7;
            r7 = true;
            goto L8
        }
    }

    static {
        k = new a(null);
    }

    public TeamUpPlayerWindow(@NotNull Context r5, @NotNull com.yy.hiyo.teamup.list.player.a r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "uiCallBack");
        super(r5, r6, "TeamUpPlayerWindow");
        this.f = r6;
        this.g = new com.yy.base.event.kvo.helper.a(this);
        com.hgrouter.service.b r7 = ServiceManagerProxy.getService(com.yy.hiyo.teamup.list.base.d.class);
        Intrinsics.checkNotNullExpressionValue(r7, "getService(ITeamUpPlayerService::class.java)");
        com.yy.hiyo.teamup.list.base.d r8 = (com.yy.hiyo.teamup.list.base.d) r7;
        this.h = r8;
        this.i = new me.drakeet.multitype.f(r8.a().getDataList());
        ViewGroup r9 = getBaseLayer();
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        LayoutInflater r2 = LayoutInflater.from(r10);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.teamup.list.databinding.d r11 = com.yy.hiyo.teamup.list.databinding.d.c(r2, r9, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…UpPlayerBinding::inflate)");
        this.j = r11;
        initView();
        Ic();
        this.g.d(this.h.a());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r12 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r11 = com.yy.hiyo.teamup.list.databinding.d.c(r12, r9, true);
        goto L7
    }

    public static /* synthetic */ void Ac(TeamUpPlayerWindow r0, com.scwang.smartrefresh.layout.api.i r1) {
        Mc(r0, r1);
    }

    public static /* synthetic */ void Bc(TeamUpPlayerWindow r0, com.scwang.smartrefresh.layout.api.i r1) {
        Kc(r0, r1);
    }

    public static /* synthetic */ void Cc(TeamUpPlayerWindow r0, int r1) {
        Nc(r0, r1);
    }

    public static /* synthetic */ void Ec(TeamUpPlayerWindow r0, View r1) {
        Jc(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.teamup.list.base.d Fc(TeamUpPlayerWindow r0) {
        return r0.h;
    }

    private final void Ic() {
        this.i.w(TeamUpPlayerBean.class, TeamUpPlayerVH.h.a());
        this.i.w(TeamUpFilter.class, com.yy.hiyo.teamup.list.viewholder.i.h.a(this));
        this.i.w(com.yy.hiyo.teamup.list.bean.a.class, com.yy.hiyo.teamup.list.viewholder.a.d.a(this));
        this.j.c.setAdapter(this.i);
        this.j.c.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.j.c.addItemDecoration(new d(this));
    }

    private static final void Jc(TeamUpPlayerWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f.onBack();
    }

    private static final void Kc(TeamUpPlayerWindow r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.i();
    }

    private static final void Mc(TeamUpPlayerWindow r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.h();
    }

    private static final void Nc(TeamUpPlayerWindow r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.i();
    }

    private static final void Oc(TeamUpPlayerWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.i();
    }

    private final void h() {
        com.yy.base.logger.m.l("TeamUpPlayerWindow", "onLoadMore", new Object[0]);
        this.h.F1();
    }

    private final void i() {
        com.yy.base.logger.m.l("TeamUpPlayerWindow", "onRefresh", new Object[0]);
        this.h.B();
    }

    private final void initView() {
        this.j.f.setNavOnClickListener(new com.yy.hiyo.teamup.list.player.d(this));
        this.j.b.T(new e(this));
        this.j.b.R(new f(this));
        this.j.d.setRequestCallback(new g(this));
        this.j.d.setNoDataCallback(new h(this));
    }

    private final void showContent() {
        SmartRefreshLayout r0 = this.j.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.lyRefresh");
        com.yy.weight.extensions.k.Y(r0);
        this.j.d.hideAllStatus();
        this.j.b.w();
    }

    private final void showError() {
        SmartRefreshLayout r0 = this.j.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.lyRefresh");
        com.yy.weight.extensions.k.E(r0);
        this.j.d.showError();
        this.j.b.w();
    }

    private final void showLoading() {
        SmartRefreshLayout r0 = this.j.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.lyRefresh");
        com.yy.weight.extensions.k.E(r0);
        this.j.d.showLoading();
    }

    private final void showNoData() {
        SmartRefreshLayout r0 = this.j.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.lyRefresh");
        com.yy.weight.extensions.k.E(r0);
        this.j.d.showNoData();
        this.j.b.w();
    }

    public static /* synthetic */ void xc(TeamUpPlayerWindow r0) {
        Oc(r0);
    }

    @Override // com.yy.appbase.common.event.c
    @Nullable
    public com.yy.appbase.common.event.b getEventHandler() {
        return new c(this);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return this.j.f;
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
        this.h.B();
        this.h.S0();
        o.a.s();
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onDestroy() {
        super.onDestroy();
        this.g.a();
        this.h.a().reset();
    }

    @KvoMethodAnnotation(name = "kvo_has_more", sourceClass = TeamUpPlayerModuleData.class)
    public final void updateHasMore(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Boolean r3 = (Boolean) r2.o();
        if (r3 == null) goto L6;
        boolean r4 = r3.booleanValue();
        this.j.b.K(r4);
        return;
    }

    @KvoMethodAnnotation(name = "kvo_loading_more", sourceClass = TeamUpPlayerModuleData.class)
    public final void updateLoadMore(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Boolean r3 = (Boolean) r2.o();
        if (r3 == null) goto L8;
        r3.booleanValue();
        if (r3.booleanValue() == true) goto L9;
        this.j.b.r();
        return;
    L9:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_data_list", sourceClass = TeamUpPlayerModuleData.class)
    public final void updatePageData(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "kvoEvent");
        if (r3.i() == false) goto L6;
        return;
    L6:
        if (((com.yy.base.event.kvo.list.a) r3.o()) == null) goto L24;
        KvoListHelper.a r0 = KvoListHelper.a(r3);
        KvoListHelper.KvoListChangeType r4 = KvoListHelper.b(r3);
        int r5 = b.a[r4.ordinal()];
        if (r5 != 1) goto L10;
        this.i.notifyItemRangeInserted(r0.a, r0.b);
        return;
    L10:
        if (r5 != 2) goto L12;
        this.i.notifyItemRangeChanged(r0.a, r0.b);
        return;
    L12:
        if (r5 != 3) goto L14;
        this.i.notifyItemRangeRemoved(r0.a, r0.b);
        return;
    L14:
        if (r5 != 4) goto L16;
        this.i.notifyDataSetChanged();
        return;
    L16:
        if (r5 != 5) goto L29;
        me.drakeet.multitype.f r6 = this.i;
        int r1 = r0.a;
        r6.notifyItemMoved(r1, r0.b + r1);
        return;
    L29:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_page_status", sourceClass = TeamUpPlayerModuleData.class)
    public final void updateStatus(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        TeamUpPlayerModuleData.Status r3 = (TeamUpPlayerModuleData.Status) r2.o();
        if (r3 == null) goto L18;
        int r4 = b.b[r3.ordinal()];
        if (r4 != 1) goto L7;
        showContent();
        return;
    L7:
        if (r4 != 2) goto L9;
        showLoading();
        return;
    L9:
        if (r4 != 3) goto L11;
        showNoData();
        return;
    L11:
        if (r4 != 4) goto L22;
        showError();
        return;
    L22:
        return;
    }
}
