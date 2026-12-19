package com.yy.hiyo.teamup.list;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.architecture.LifecycleWindow2;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.x0;
import com.yy.hiyo.teamup.list.base.TeamUpListModuleData;
import com.yy.hiyo.teamup.list.bean.TeamUpFollowBean;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class TeamUpRoomListWindow extends LifecycleWindow2 {

    @NotNull
    public static final a k = null;

    @NotNull
    private final f f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;

    @NotNull
    private final com.yy.hiyo.teamup.list.base.b h;

    @NotNull
    private final me.drakeet.multitype.f i;

    @NotNull
    private final com.yy.hiyo.teamup.list.databinding.e j;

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
            int[] r0 = new int[TeamUpListModuleData.Status.values().length];
            r0[TeamUpListModuleData.Status.ShowData.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[TeamUpListModuleData.Status.Loading.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[TeamUpListModuleData.Status.NoData.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[TeamUpListModuleData.Status.Error.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            a = r0;
        }
    }

    static {
        k = new a(null);
    }

    public TeamUpRoomListWindow(@NotNull Context r5, @NotNull f r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "uiCallBack");
        super(r5, r6, "TeamUpListWindow");
        this.f = r6;
        this.g = new com.yy.base.event.kvo.helper.a(this);
        com.hgrouter.service.b r7 = ServiceManagerProxy.getService(com.yy.hiyo.teamup.list.base.b.class);
        Intrinsics.checkNotNullExpressionValue(r7, "getService(ITeamUpListService::class.java)");
        com.yy.hiyo.teamup.list.base.b r8 = (com.yy.hiyo.teamup.list.base.b) r7;
        this.h = r8;
        this.i = new me.drakeet.multitype.f(r8.a().getFollowOnlineList());
        ViewGroup r9 = getBaseLayer();
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        LayoutInflater r2 = LayoutInflater.from(r10);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.teamup.list.databinding.e r11 = com.yy.hiyo.teamup.list.databinding.e.c(r2, r9, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…RoomListBinding::inflate)");
        this.j = r11;
        initView();
        Fc();
        this.g.d(this.h.a());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r12 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r11 = com.yy.hiyo.teamup.list.databinding.e.c(r12, r9, true);
        goto L7
    }

    public static /* synthetic */ void Ac(TeamUpRoomListWindow r0, com.scwang.smartrefresh.layout.api.i r1) {
        Kc(r0, r1);
    }

    public static /* synthetic */ void Bc(TeamUpRoomListWindow r0) {
        Nc(r0);
    }

    public static /* synthetic */ void Cc(TeamUpRoomListWindow r0, View r1) {
        Ic(r0, r1);
    }

    public static /* synthetic */ void Ec(TeamUpRoomListWindow r0, int r1) {
        Mc(r0, r1);
    }

    private final void Fc() {
        this.i.w(com.yy.hiyo.teamup.list.bean.e.class, com.yy.hiyo.teamup.list.viewholder.m.k.a());
        this.j.d.setAdapter(this.i);
        this.j.d.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
    }

    private static final void Ic(TeamUpRoomListWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f.onBack();
    }

    private static final void Jc(TeamUpRoomListWindow r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.i();
    }

    private static final void Kc(TeamUpRoomListWindow r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.h();
    }

    private static final void Mc(TeamUpRoomListWindow r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.i();
    }

    private static final void Nc(TeamUpRoomListWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.i();
    }

    private final void h() {
        com.yy.base.logger.m.l("TeamUpListWindow", "onLoadMore", new Object[0]);
        this.h.Ka(true);
    }

    private final void i() {
        com.yy.base.logger.m.l("TeamUpListWindow", "onRefresh", new Object[0]);
        this.h.Ka(false);
    }

    private final void initView() {
        TextView r0 = this.j.g.getLeftTextView();
        d0 r1 = d0.a;
        String r2 = x0.k(R.string.teamup_room_list_match_label);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.teamup_room_list_match_label)");
        String r3 = String.format(r2, Arrays.copyOf(new Object[]{"0"}, 1));
        Intrinsics.checkNotNullExpressionValue(r3, "format(format, *args)");
        r0.setText(r3);
        this.j.g.setNavOnClickListener(new q(this));
        this.j.c.T(new s(this));
        this.j.c.R(new t(this));
        this.j.f.setRequestCallback(new u(this));
        this.j.f.setNoDataCallback(new v(this));
    }

    private final void showContent() {
        SmartRefreshLayout r0 = this.j.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.lyRefresh");
        com.yy.weight.extensions.k.Y(r0);
        this.j.f.hideAllStatus();
        this.j.c.w();
    }

    private final void showError() {
        SmartRefreshLayout r0 = this.j.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.lyRefresh");
        com.yy.weight.extensions.k.E(r0);
        this.j.f.showError();
        this.j.c.w();
    }

    private final void showLoading() {
        SmartRefreshLayout r0 = this.j.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.lyRefresh");
        com.yy.weight.extensions.k.E(r0);
        this.j.f.showLoading();
    }

    private final void showNoData() {
        SmartRefreshLayout r0 = this.j.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.lyRefresh");
        com.yy.weight.extensions.k.E(r0);
        this.j.f.showNoData();
        this.j.c.w();
    }

    public static /* synthetic */ void xc(TeamUpRoomListWindow r0, com.scwang.smartrefresh.layout.api.i r1) {
        Jc(r0, r1);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return this.j.g;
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
        this.h.Ka(false);
        o.a.y();
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onDestroy() {
        super.onDestroy();
        this.g.a();
        this.h.a().resetFollowData();
    }

    @KvoMethodAnnotation(name = "kvo_follow_has_more", sourceClass = TeamUpListModuleData.class)
    public final void updateHasMore(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Boolean r3 = (Boolean) r2.o();
        if (r3 == null) goto L6;
        boolean r4 = r3.booleanValue();
        this.j.c.K(r4);
        return;
    }

    @KvoMethodAnnotation(name = "kvo_follow_loading_more", sourceClass = TeamUpListModuleData.class)
    public final void updateLoadMore(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Boolean r3 = (Boolean) r2.o();
        if (r3 == null) goto L8;
        r3.booleanValue();
        if (r3.booleanValue() == true) goto L9;
        this.j.c.r();
        return;
    L9:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_follow_online_list", sourceClass = TeamUpListModuleData.class)
    public final void updatePageData(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (r2.i() == false) goto L6;
        return;
    L6:
        if (((com.yy.base.event.kvo.list.a) r2.o()) == null) goto L9;
        this.i.notifyDataSetChanged();
        return;
    }

    @KvoMethodAnnotation(name = "kvo_follow_page_status", sourceClass = TeamUpListModuleData.class)
    public final void updateStatus(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        TeamUpListModuleData.Status r3 = (TeamUpListModuleData.Status) r2.o();
        if (r3 == null) goto L18;
        int r4 = b.a[r3.ordinal()];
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

    @KvoMethodAnnotation(name = "kvo_follow_total", sourceClass = TeamUpListModuleData.class)
    public final void updateTotal(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, "eventIntent");
        TeamUpFollowBean r9 = (TeamUpFollowBean) r8.o();
        if (r9 == null) goto L6;
        TextView r0 = this.j.g.getLeftTextView();
        d0 r1 = d0.a;
        String r2 = x0.k(R.string.teamup_room_list_match_label);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.teamup_room_list_match_label)");
        String r10 = String.format(r2, Arrays.copyOf(new Object[]{Long.valueOf(r9.getTotal())}, 1));
        Intrinsics.checkNotNullExpressionValue(r10, "format(format, *args)");
        r0.setText(r10);
        return;
    }
}
