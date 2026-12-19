package com.yy.hiyo.channel.module.roomrecordpage.watchlist;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.yy.appbase.common.helper.m;
import com.yy.appbase.data.n;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.i1;
import com.yy.hiyo.channel.module.follow.list.reminderlist.ReminderListPresenter;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.edge.NoticeChannelInfo;
import net.ihago.channel.srv.edge.NoticeChannelRoomInnerUser;
import net.ihago.user.api.recall.GetRedPointDataRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ReminderRoomListPage extends YYConstraintLayout implements com.yy.hiyo.channel.module.follow.list.reminderlist.e {

    @NotNull
    private final String d;

    @NotNull
    private final ReminderListPresenter f;

    @NotNull
    private final com.yy.hiyo.mvp.base.h g;

    @NotNull
    private final List<Object> h;

    @NotNull
    private final com.yy.appbase.ui.adapter.d i;

    @NotNull
    private final CommonStatusLayout j;

    @NotNull
    private final SmartRefreshLayout k;

    @NotNull
    private final com.yy.framework.core.ui.dialog.frame.h l;

    @NotNull
    private final com.yy.appbase.common.helper.f m;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.base.backflow.a n;

    @Nullable
    private GetRedPointDataRes o;
    private boolean p;
    private boolean q;
    private boolean r;
    private YYRecyclerView s;

    @SourceDebugExtension
    public static final class a extends RecyclerView.l {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r3, int r4, @NotNull RecyclerView r5) {
            Intrinsics.checkNotNullParameter(r3, "outRect");
            Intrinsics.checkNotNullParameter(r5, "parent");
            float r6 = 10;
            int r0 = w0.d(r6);
            if (r4 != 0) goto L5;
            int r7 = w0.d(r6);
        L6:
            r3.set(r0, r7, w0.d(r6), w0.d(r6));
            return;
        L5:
            r7 = 0;
            goto L6
        }
    }

    public static final class b implements com.yy.appbase.common.e<List<? extends Long>> {
        final /* synthetic */ ReminderRoomListPage a;

        b(ReminderRoomListPage r1) {
            this.a = r1;
        }

        public void a(@Nullable List<Long> r1) {
            ReminderRoomListPage.z3(this.a).notifyDataSetChanged();
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(List<? extends Long> r1) {
            a(r1);
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.appbase.common.helper.d {
        final /* synthetic */ ReminderRoomListPage a;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ ReminderRoomListPage a;
            final /* synthetic */ int b;
            final /* synthetic */ i1 c;

            public a(ReminderRoomListPage r1, int r2, i1 r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ReminderRoomListPage r0 = this.a;
                int r1 = this.b;
                NoticeChannelInfo r2 = this.c.a();
                Intrinsics.checkNotNullExpressionValue(r2, "this.noticeUserInfo");
                UserInfoKS r3 = this.c.c();
                if (r3 == null) goto L5;
                Long r4 = Long.valueOf(r3.uid);
            L6:
                long r5 = CommonExtensionsKt.p(r4);
                String r6 = this.c.b();
                Intrinsics.checkNotNullExpressionValue(r6, "token");
                ReminderRoomListPage.H3(r0, r1, r2, r5, r6);
                return;
            L5:
                r4 = null;
                goto L6
            }
        }

        c(ReminderRoomListPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.helper.d
        public void f(int r7, @NotNull m r8) {
            Intrinsics.checkNotNullParameter(r8, "state");
            if ((r8 instanceof com.yy.appbase.common.helper.b) == true) goto L5;
            return;
        L5:
            if ((ReminderRoomListPage.z3(this.a).s().get(r7) instanceof i1) == false) goto L16;
            Object r9 = ReminderRoomListPage.z3(this.a).s().get(r7);
            Intrinsics.f(r9, "null cannot be cast to non-null type com.yy.hiyo.channel.base.bean.ReminderDetails");
            i1 r10 = (i1) r9;
            ReminderRoomListPage r0 = this.a;
            if (u.O() == false) goto L9;
            u.S(new a(r0, r7, r10));
            return;
        L9:
            NoticeChannelInfo r2 = r10.a();
            Intrinsics.checkNotNullExpressionValue(r2, "this.noticeUserInfo");
            UserInfoKS r1 = r10.c();
            if (r1 == null) goto L12;
            Long r3 = Long.valueOf(r1.uid);
        L13:
            long r4 = CommonExtensionsKt.p(r3);
            String r5 = r10.b();
            Intrinsics.checkNotNullExpressionValue(r5, "token");
            ReminderRoomListPage.H3(r0, r7, r2, r4, r5);
            return;
        L12:
            r3 = null;
            goto L13
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ReminderRoomListPage(@NotNull Context r12, @Nullable AttributeSet r13) {
        Intrinsics.checkNotNullParameter(r12, "context");
        super(r12, r13);
        this.d = "ReminderRoomListPage";
        ArrayList r14 = new ArrayList();
        this.h = r14;
        com.yy.appbase.ui.adapter.d r0 = new com.yy.appbase.ui.adapter.d(r14);
        this.i = r0;
        this.l = new com.yy.framework.core.ui.dialog.frame.h(r12);
        YYRecyclerView r4 = null;
        this.m = new com.yy.appbase.common.helper.f(0, 1, 0 == true ? 1 : 0);
        this.n = ((com.yy.hiyo.channel.module.recommend.base.f) ServiceManagerProxy.c().U(com.yy.hiyo.channel.module.recommend.base.f.class)).la();
        View.inflate(r12, R.layout.layout_watch_list_page, this);
        View r15 = findViewById(R.id.refresh_layout);
        Intrinsics.checkNotNullExpressionValue(r15, "findViewById(R.id.refresh_layout)");
        SmartRefreshLayout r16 = (SmartRefreshLayout) r15;
        this.k = r16;
        View r1 = findViewById(R.id.status_layout);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.status_layout)");
        this.j = (CommonStatusLayout) r1;
        PageMvpContext r2 = PageMvpContext.k.b((Activity) r12, "WatchRoomListPage");
        this.g = r2;
        r2.E0(Lifecycle.Event.ON_RESUME);
        ReminderListPresenter r3 = (ReminderListPresenter) r2.getPresenter(ReminderListPresenter.class);
        this.f = r3;
        r3.Td(this);
        setBackgroundColor(com.yy.base.utils.i.e("#f7f8fb"));
        r0.w(GetRedPointDataRes.class, com.yy.hiyo.channel.module.roomrecordpage.watchlist.userbackflow.b.b.a());
        r0.w(i1.class, ReminderHolderV2.f.b(new AnonymousClass1(this), new AnonymousClass2(this), new AnonymousClass3(this), new AnonymousClass4(this)));
        View r5 = findViewById(R.id.recycler_view);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.recycler_view)");
        YYRecyclerView r6 = (YYRecyclerView) r5;
        this.s = r6;
        if (r6 != null) goto L5;
        Intrinsics.x("recycleView");
        r6 = null;
    L5:
        r6.setFromSource("ReminderRoomListPage_layout_watch_list_page");
        YYRecyclerView r7 = this.s;
        if (r7 != null) goto L8;
        Intrinsics.x("recycleView");
        r7 = null;
    L8:
        r7.setLayoutManager(new LinearLayoutManager(r12, 1, false));
        YYRecyclerView r17 = this.s;
        if (r17 != null) goto L11;
        Intrinsics.x("recycleView");
        r17 = null;
    L11:
        r17.setAdapter(r0);
        YYRecyclerView r18 = this.s;
        if (r18 != null) goto L14;
        Intrinsics.x("recycleView");
    L15:
        r4.addItemDecoration(new a());
        r3.df(new b(this));
        T3();
        r3.s().j(r2, new g(this));
        r16.T(new h(this));
        r16.R(new i(this));
        r3.Q3();
        M3();
        return;
    L14:
        r4 = r18;
        goto L15
    }

    public /* synthetic */ ReminderRoomListPage(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h B3(ReminderRoomListPage r0) {
        return r0.l;
    }

    public static final /* synthetic */ int C3(ReminderRoomListPage r0, int r1) {
        return r0.K3(r1);
    }

    public static final /* synthetic */ void D3(ReminderRoomListPage r0, long r1) {
        r0.L3(r1);
    }

    public static final /* synthetic */ void H3(ReminderRoomListPage r0, int r1, NoticeChannelInfo r2, long r3, String r5) {
        r0.P3(r1, r2, r3, r5);
    }

    private final List<i1> J3(List<? extends i1> r10) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r11 = r10.iterator();
    L4:
        if (r11.hasNext() == false) goto L24;
        Object r1 = r11.next();
        i1 r2 = (i1) r1;
        if (r2.a() != null) goto L8;
    L21:
        boolean r3 = false;
    L22:
        if (r3 == false) goto L4;
        r0.add(r1);
        goto L4
    L8:
        if (r2.c() == null) goto L21;
        UserInfoKS r4 = r2.c();
        String r5 = null;
        if (r4 == null) goto L12;
        Long r6 = Long.valueOf(r4.uid);
    L14:
        if (CommonExtensionsKt.p(r6) <= 0) goto L21;
        UserInfoKS r7 = r2.c();
        if (r7 == null) goto L19;
        r5 = r7.nick;
    L19:
        if (CommonExtensionsKt.k(r5) == false) goto L21;
        r3 = true;
        goto L22
    L12:
        r6 = null;
        goto L14
    L24:
        return r0;
    }

    private final int K3(int r2) {
        if (this.o == null) goto L6;
        return r2;
    L6:
        return r2 + 1;
    }

    private final void L3(long r3) {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r3));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.C()));
        r0.setSource(0);
        v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r0);
    }

    private final void M3() {
        final WeakReference r0 = new WeakReference(this);
        this.n.b().j(this.g, new j(r0));
        this.n.a();
    }

    private static final void N3(WeakReference r1, GetRedPointDataRes r2) {
        Intrinsics.checkNotNullParameter(r1, "$reminderRoomListPage");
        ReminderRoomListPage r3 = (ReminderRoomListPage) r1.get();
        if (r3 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r3.O3(r2);
        return;
    }

    private final void O3(GetRedPointDataRes r7) {
        com.yy.base.logger.m.l("cpt", "reminder page req data gifynum " + r7.gift_num + ' ' + r7.show, new Object[0]);
        if (r7.show.booleanValue() == false) goto L38;
        Long r0 = r7.gift_num;
        if (r0 == null) goto L16;
        if (r0.longValue() != 0) goto L16;
        Long r1 = r7.wait_recall_num;
        if (r1 == null) goto L16;
        if (r1.longValue() != 0) goto L16;
        return;
    L16:
        if (this.h.isEmpty() == false) goto L19;
        this.h.add(0, r7);
        this.i.notifyDataSetChanged();
        this.j.showContent();
        return;
    L19:
        if (this.q == false) goto L21;
        this.o = r7;
        return;
    L21:
        List<Object> r2 = this.h;
        ArrayList r3 = new ArrayList();
        Iterator<T> r4 = r2.iterator();
    L23:
        if (r4.hasNext() == false) goto L28;
        Object r5 = r4.next();
        if ((r5 instanceof GetRedPointDataRes) == false) goto L23;
        r3.add(r5);
        goto L23
    L28:
        if (r3.isEmpty() == true) goto L31;
        this.h.remove(r3.get(0));
    L31:
        this.h.add(0, r7);
        this.i.notifyDataSetChanged();
        return;
    }

    private final void P3(int r8, NoticeChannelInfo r9, long r10, String r12) {
        SpannableStringBuilder r11 = new SpannableStringBuilder();
        List<NoticeChannelRoomInnerUser> r13 = r9.room_users;
        boolean r0 = false;
        if (r13 == null) goto L11;
        Iterator<T> r14 = r13.iterator();
        int r1 = 0;
        int r2 = 0;
    L6:
        if (r14.hasNext() == false) goto L12;
        NoticeChannelRoomInnerUser r3 = (NoticeChannelRoomInnerUser) r14.next();
        StringBuilder r4 = new StringBuilder();
        r4.append(r3.uid);
        r4.append('#');
        r11.append(r4.toString());
        com.yy.hiyo.relation.base.a r5 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        Long r6 = r3.uid;
        Intrinsics.checkNotNullExpressionValue(r6, "it.uid");
        if (r5.zE(r6.longValue()).isFriend() == true) goto L9;
        r1 = r1 + 1;
        goto L6
    L9:
        r2 = r2 + 1;
    L12:
        com.yy.yylite.commonbase.hiido.a r15 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_page_item_show");
        String r7 = "2";
        if (Intrinsics.c(r9.owner, r9.uid) == false) goto L15;
        String r16 = "1";
    L16:
        com.yy.yylite.commonbase.hiido.a r17 = r15.p("role_type", r16);
        if (CommonExtensionsKt.k(r9.channel_id) == false) goto L19;
        String r18 = "1";
    L20:
        com.yy.yylite.commonbase.hiido.a r19 = r17.p("is_anchor", r18).p("other_uid", r11.toString()).p("roomid", r9.channel_id).p("token", r12);
        Boolean r110 = r9.is_video_open;
        Intrinsics.checkNotNullExpressionValue(r110, "noticeUserInfo.is_video_open");
        if (r110.booleanValue() == false) goto L23;
        String r111 = "1";
    L24:
        com.yy.yylite.commonbase.hiido.a r20 = r19.p("radio_model", r111).p("room_num", String.valueOf(r9.player_num)).p("follower_num", String.valueOf(r1));
        if (r12.length() != 0) goto L27;
        r0 = true;
    L27:
        if (r0 == true) goto L30;
        r7 = "1";
    L30:
        com.yy.yylite.commonbase.hiido.i.O(r20.p("distribute", r7).p("friend_num", String.valueOf(r2)).p("num_id", String.valueOf(K3(r8))));
        return;
    L23:
        r111 = "2";
        goto L24
    L19:
        r18 = "0";
        goto L20
    L15:
        r16 = "2";
        goto L16
    L11:
        r1 = 0;
        r2 = 0;
        goto L12
    }

    private final boolean Q3(int r2) {
        if ((r2 * CommonExtensionsKt.d(70).intValue()) < a1.f().e()) goto L5;
        return true;
    L5:
        return false;
    }

    private final void R3() {
        if (this.k.getState() != RefreshState.Refreshing) goto L6;
        this.k.w();
    L6:
        if (this.k.getState() != RefreshState.Loading) goto L9;
        this.k.r();
        return;
    }

    private final synchronized void S3(n<i1> r9) {
        monitor-enter(this);
        boolean r2 = false;
        com.yy.base.logger.m.l(this.d, "showPageData " + r9, new Object[0]);     // Catch: Throwable -> L93
        this.q = false;     // Catch: Throwable -> L93
        if (r9 != null) goto L8;
        R3();     // Catch: Throwable -> L93
        this.k.Q(false);     // Catch: Throwable -> L93
        monitor-exit(this);
        return;
    L8:
        YYRecyclerView r1 = null;
        if (r9.d() == false) goto L55;
        this.m.r();     // Catch: Throwable -> L93
        List<i1> r0 = r9.a();     // Catch: Throwable -> L93
        if (r0 != null) goto L14;
        r0 = r.m();     // Catch: Throwable -> L93
    L14:
        if (r0.isEmpty() == false) goto L33;
        List<Object> r3 = this.h;     // Catch: Throwable -> L93
        ArrayList r4 = new ArrayList();     // Catch: Throwable -> L93
        Iterator<T> r5 = r3.iterator();     // Catch: Throwable -> L93
    L17:
        if (r5.hasNext() == false) goto L22;
        Object r6 = r5.next();     // Catch: Throwable -> L93
        if ((r6 instanceof GetRedPointDataRes) == false) goto L17;
        r4.add(r6);     // Catch: Throwable -> L93
        goto L17
    L22:
        if (r4.isEmpty() == false) goto L24;
        this.r = true;     // Catch: Throwable -> L93
        this.h.clear();     // Catch: Throwable -> L93
    L31:
        com.yy.appbase.ui.adapter.d r7 = this.i;     // Catch: Throwable -> L93
    L32:
        r7.notifyDataSetChanged();     // Catch: Throwable -> L93
    L87:
        R3();     // Catch: Throwable -> L93
        SmartRefreshLayout r8 = this.k;     // Catch: Throwable -> L93
        if (r9.e() == true) goto L90;
        r2 = true;
    L90:
        r8.Q(r2);     // Catch: Throwable -> L93
        monitor-exit(this);
        return;
    L24:
        this.h.clear();     // Catch: Throwable -> L93
        GetRedPointDataRes r10 = this.o;     // Catch: Throwable -> L93
        if (r10 == null) goto L28;
        List<Object> r11 = this.h;     // Catch: Throwable -> L93
        Intrinsics.e(r10);     // Catch: Throwable -> L93
    L27:
        r11.add(0, r10);     // Catch: Throwable -> L93
        goto L31
    L28:
        r10 = (GetRedPointDataRes) r4.get(0);     // Catch: Throwable -> L93
        if (r10 == null) goto L31;
        r11 = this.h;     // Catch: Throwable -> L93
        goto L27
    L33:
        ArrayList r12 = new ArrayList();     // Catch: Throwable -> L93
        List<i1> r13 = r9.a();     // Catch: Throwable -> L93
        Intrinsics.checkNotNullExpressionValue(r13, "pageData.data");     // Catch: Throwable -> L93
        List<i1> r14 = J3(r13);     // Catch: Throwable -> L93
        if ((!r14.isEmpty()) == false) goto L37;
        r12.addAll(r14);     // Catch: Throwable -> L93
    L37:
        if (this.h.size() != 1) goto L46;
        List<Object> r15 = this.h;     // Catch: Throwable -> L93
        ArrayList r16 = new ArrayList();     // Catch: Throwable -> L93
        Iterator<T> r17 = r15.iterator();     // Catch: Throwable -> L93
    L40:
        if (r17.hasNext() == false) goto L45;
        Object r18 = r17.next();     // Catch: Throwable -> L93
        if ((r18 instanceof GetRedPointDataRes) == false) goto L40;
        r16.add(r18);     // Catch: Throwable -> L93
        goto L40
    L45:
        if (r16.isEmpty() == true) goto L46;
    L47:
        GetRedPointDataRes r19 = this.o;     // Catch: Throwable -> L93
        if (r19 == null) goto L50;
        r12.add(0, r19);     // Catch: Throwable -> L93
        this.o = null;     // Catch: Throwable -> L93
    L50:
        com.yy.base.logger.m.l(this.d, "add refresh data " + r12.size(), new Object[0]);     // Catch: Throwable -> L93
        this.h.addAll(r12);     // Catch: Throwable -> L93
        this.i.notifyDataSetChanged();     // Catch: Throwable -> L93
        this.j.showContent();     // Catch: Throwable -> L93
        com.yy.yylite.commonbase.hiido.a r20 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_page_show").p("num_id", String.valueOf(r9.c()));     // Catch: Throwable -> L93
        if (Q3(r12.size()) == false) goto L53;
        String r21 = "2";
    L54:
        com.yy.yylite.commonbase.hiido.i.O(r20.p("screen_full", r21).p("mode_key", "2").p("list_source", "2"));     // Catch: Throwable -> L93
        goto L87
    L53:
        r21 = "1";
    L46:
        this.h.clear();     // Catch: Throwable -> L93
        goto L47
    L55:
        List<i1> r22 = r9.a();     // Catch: Throwable -> L93
        if (r22 != null) goto L59;
        r22 = r.m();     // Catch: Throwable -> L93
    L59:
        if ((!r22.isEmpty()) == false) goto L76;
        ArrayList r23 = new ArrayList();     // Catch: Throwable -> L93
        List<i1> r24 = r9.a();     // Catch: Throwable -> L93
        Intrinsics.checkNotNullExpressionValue(r24, "pageData.data");     // Catch: Throwable -> L93
        List<i1> r25 = J3(r24);     // Catch: Throwable -> L93
        if ((!r25.isEmpty()) == true) goto L63;
    L66:
        com.yy.base.logger.m.l(this.d, "add load more data " + r23.size(), new Object[0]);     // Catch: Throwable -> L93
        this.h.addAll(r23);     // Catch: Throwable -> L93
        this.i.notifyDataSetChanged();     // Catch: Throwable -> L93
        YYRecyclerView r26 = this.s;     // Catch: Throwable -> L93
        if (r26 != null) goto L69;
        Intrinsics.x("recycleView");     // Catch: Throwable -> L93
        r26 = null;
    L69:
        YYRecyclerView r27 = this.s;     // Catch: Throwable -> L93
        if (r27 != null) goto L72;
        Intrinsics.x("recycleView");     // Catch: Throwable -> L93
    L73:
        r26.smoothScrollBy(0, r1.getScrollY() + 1);     // Catch: Throwable -> L93
        CommonStatusLayout r28 = this.j;     // Catch: Throwable -> L93
    L74:
        r28.showContent();     // Catch: Throwable -> L93
        goto L87
    L72:
        r1 = r27;
        goto L73
    L63:
        if (this.p == true) goto L65;
        this.p = true;     // Catch: Throwable -> L93
    L65:
        r23.addAll(r25);     // Catch: Throwable -> L93
        goto L66
    L76:
        if (this.r == false) goto L86;
        List<Object> r29 = this.h;     // Catch: Throwable -> L93
        ArrayList r30 = new ArrayList();     // Catch: Throwable -> L93
        Iterator<T> r31 = r29.iterator();     // Catch: Throwable -> L93
    L79:
        if (r31.hasNext() == false) goto L84;
        Object r32 = r31.next();     // Catch: Throwable -> L93
        if ((r32 instanceof GetRedPointDataRes) == false) goto L79;
        r30.add(r32);     // Catch: Throwable -> L93
        goto L79
    L84:
        if (r30.isEmpty() == false) goto L86;
        this.j.showNoData();     // Catch: Throwable -> L93
        this.h.clear();     // Catch: Throwable -> L93
        r7 = this.i;     // Catch: Throwable -> L93
    L86:
        r28 = this.j;     // Catch: Throwable -> L93
    L93:
        th = move-exception;
        throw th;
    }

    private final void T3() {
        com.yy.appbase.common.helper.f r0 = this.m;
        YYRecyclerView r1 = this.s;
        if (r1 != null) goto L5;
        Intrinsics.x("recycleView");
        r1 = null;
    L5:
        r0.m(r1);
        this.m.e(new c(this));
        this.m.t();
    }

    public static /* synthetic */ void r3(ReminderRoomListPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        w3(r0, r1);
    }

    public static /* synthetic */ void s3(WeakReference r0, GetRedPointDataRes r1) {
        N3(r0, r1);
    }

    public static /* synthetic */ void t3(ReminderRoomListPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        y3(r0, r1);
    }

    public static /* synthetic */ void u3(ReminderRoomListPage r0, n r1) {
        v3(r0, r1);
    }

    private static final void v3(ReminderRoomListPage r1, n r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.S3(r2);
    }

    private static final void w3(ReminderRoomListPage r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.p = false;
        r1.r = false;
        r1.q = true;
        r1.f.Q3();
        r1.n.a();
    }

    private static final void y3(ReminderRoomListPage r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.f.zb();
    }

    public static final /* synthetic */ com.yy.appbase.ui.adapter.d z3(ReminderRoomListPage r0) {
        return r0.i;
    }

    @NotNull
    public final ReminderListPresenter getPresenter() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.module.follow.list.reminderlist.e
    public void u() {
    }
}
