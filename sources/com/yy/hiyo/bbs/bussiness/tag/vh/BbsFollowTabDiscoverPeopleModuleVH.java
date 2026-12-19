package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class BbsFollowTabDiscoverPeopleModuleVH extends BaseVH<com.yy.hiyo.bbs.base.bean.f> {

    @NotNull
    public static final a m = null;
    private final YYTextView d;
    private final RecycleImageView f;
    private final YYRecyclerView g;

    @NotNull
    private final me.drakeet.multitype.f h;

    @NotNull
    private final List<com.yy.hiyo.bbs.base.bean.o> i;

    @NotNull
    private final b j;

    @NotNull
    private final c k;

    @NotNull
    private final kotlin.j l;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.BbsFollowTabDiscoverPeopleModuleVH$a$a, reason: collision with other inner class name */
        public static final class C1142a extends BaseItemBinder<com.yy.hiyo.bbs.base.bean.f, BbsFollowTabDiscoverPeopleModuleVH> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1142a(com.yy.appbase.common.event.c r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected BbsFollowTabDiscoverPeopleModuleVH q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_bbs_follow_tab_discover_people_module, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                BbsFollowTabDiscoverPeopleModuleVH r6 = new BbsFollowTabDiscoverPeopleModuleVH(r5);
                r6.v(this.b);
                return r6;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.base.bean.f, BbsFollowTabDiscoverPeopleModuleVH> a(@NotNull com.yy.appbase.common.event.c r2) {
            Intrinsics.checkNotNullParameter(r2, "eventHandlerProvider");
            return new C1142a(r2);
        }
    }

    @SourceDebugExtension
    public static final class b extends RecyclerView.l {
        final /* synthetic */ BbsFollowTabDiscoverPeopleModuleVH a;

        b(BbsFollowTabDiscoverPeopleModuleVH r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r3, @NotNull View r4, @NotNull RecyclerView r5, @NotNull RecyclerView.x r6) {
            Intrinsics.checkNotNullParameter(r3, "outRect");
            Intrinsics.checkNotNullParameter(r4, "view");
            Intrinsics.checkNotNullParameter(r5, "parent");
            Intrinsics.checkNotNullParameter(r6, "state");
            super.getItemOffsets(r3, r4, r5, r6);
            int r7 = BbsFollowTabDiscoverPeopleModuleVH.z(this.a).getChildAdapterPosition(r4);
            if (r7 != 0) goto L7;
            int r8 = com.yy.base.utils.w0.d(15);
            float r9 = 4;
        L5:
            r3.set(r8, 0, com.yy.base.utils.w0.d(r9), 0);
            return;
        L7:
            if (r7 != kotlin.collections.r.o(BbsFollowTabDiscoverPeopleModuleVH.y(this.a))) goto L9;
            r8 = com.yy.base.utils.w0.d(4);
            r9 = 15;
            goto L5
        L9:
            float r10 = 4;
            r3.set(com.yy.base.utils.w0.d(r10), 0, com.yy.base.utils.w0.d(r10), 0);
        }
    }

    public static final class c implements l3 {
        final /* synthetic */ BbsFollowTabDiscoverPeopleModuleVH a;

        c(BbsFollowTabDiscoverPeopleModuleVH r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.vh.l3
        public void a(@NotNull com.yy.hiyo.bbs.base.bean.o r5) {
            Intrinsics.checkNotNullParameter(r5, "userItem");
            com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_click");
            String r3 = "42";
            if (r5.c() == true) goto L6;
            r3 = "41";
        L6:
            r0.p("follow_enter_type", r3);
            BbsFollowTabDiscoverPeopleModuleVH.B(this.a, r5, r3);
            com.yy.yylite.commonbase.hiido.i.O(r0);
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.vh.l3
        public void b(@NotNull com.yy.hiyo.bbs.base.bean.o r4) {
            Intrinsics.checkNotNullParameter(r4, "userItem");
            BbsFollowTabDiscoverPeopleModuleVH.x(this.a, r4);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "followtab_recommenduser_closebtn_click").p("token", r4.getToken()).p("source", "4").p("other_uid", String.valueOf(r4.a().uid)));
        }
    }

    static {
        m = new a(null);
    }

    public BbsFollowTabDiscoverPeopleModuleVH(@NotNull View r8) {
        Intrinsics.checkNotNullParameter(r8, "itemView");
        super(r8, null, 2, null);
        this.d = (YYTextView) r8.findViewById(R.id.module_title_tv);
        RecycleImageView r1 = (RecycleImageView) r8.findViewById(R.id.module_more_view);
        this.f = r1;
        this.g = (YYRecyclerView) r8.findViewById(R.id.discover_user_list_view);
        this.h = new me.drakeet.multitype.f();
        this.i = new ArrayList();
        this.j = new b(this);
        this.k = new c(this);
        this.l = kotlin.k.a(LazyThreadSafetyMode.NONE, BbsFollowTabDiscoverPeopleModuleVH$relationService$2.INSTANCE);
        com.yy.weight.extensions.k.k(r1, 0, new AnonymousClass1(this), 1, null);
        I();
    }

    public static final /* synthetic */ void A(BbsFollowTabDiscoverPeopleModuleVH r0) {
        r0.G();
    }

    public static final /* synthetic */ void B(BbsFollowTabDiscoverPeopleModuleVH r0, com.yy.hiyo.bbs.base.bean.o r1, String r2) {
        r0.H(r1, r2);
    }

    public static final /* synthetic */ void C(BbsFollowTabDiscoverPeopleModuleVH r0, com.yy.hiyo.bbs.base.bean.o r1) {
        r0.J(r1);
    }

    private final void D(com.yy.hiyo.bbs.base.bean.o r4) {
        int r0 = this.i.indexOf(r4);
        if (r0 == (-1)) goto L6;
        this.i.remove(r0);
        this.h.notifyItemRemoved(r0);
        this.g.post(new k(this));
        ((com.yy.hiyo.bbs.base.service.f) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.f.class)).x8(r4.a().uid);
        return;
    }

    private static final void E(BbsFollowTabDiscoverPeopleModuleVH r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.i.isEmpty() == false) goto L8;
        com.yy.appbase.common.event.b r0 = r3.t();
        if (r0 == null) goto L9;
        com.yy.hiyo.bbs.base.bean.f r4 = r3.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r0, new com.yy.hiyo.bbs.bussiness.tag.event.m(r4), null, 2, null);
        return;
    L9:
        return;
    }

    private final com.yy.hiyo.relation.base.a F() {
        return (com.yy.hiyo.relation.base.a) this.l.getValue();
    }

    private final void G() {
        com.yy.hiyo.newhome.v5.d.a.d((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class), null, 1, null);
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "followtab_recommenduser_morebtn_click");
        String r1 = getData().a();
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("token", r1).p("source", "4"));
    }

    private final void H(final com.yy.hiyo.bbs.base.bean.o r18, String r19) {
        long r0 = r18.a().uid;
        com.yy.hiyo.relation.base.a r2 = F();
        if (r2 == null) goto L18;
        RelationInfo r1 = r2.zE(r0);
        if (r1 == null) goto L18;
        if (r1.isFollow() == false) goto L12;
        com.yy.hiyo.relation.base.a r3 = F();
        if (r3 == null) goto L16;
        com.yy.hiyo.relation.base.a.C2277a.f(r3, r1.getUid(), null, null, 6, null);
    L16:
        return;
    L12:
        com.yy.hiyo.relation.base.a r9 = F();
        if (r9 == null) goto L16;
        com.yy.hiyo.relation.base.a.C2277a.b(r9, r1.getUid(), com.yy.hiyo.relation.base.follow.c.a.b(r19), new BbsFollowTabDiscoverPeopleModuleVH$handleFollowEvent$1(this, r18), null, 8, null);
        return;
    }

    private final void I() {
        this.h.w(com.yy.hiyo.bbs.base.bean.o.class, BbsFollowTabDiscoverPeopleModuleItemVH.r.a(this.k));
        LinearLayoutManager r0 = new LinearLayoutManager(this.itemView.getContext(), 0, false);
        this.g.setLayoutManager(r0);
        this.g.addItemDecoration(this.j);
        this.g.setAdapter(this.h);
        this.h.y(this.i);
    }

    private final void J(com.yy.hiyo.bbs.base.bean.o r4) {
        int r5 = this.i.indexOf(r4);
        if (r5 == (-1)) goto L10;
        int r6 = r5 + 1;
        if (r6 >= (this.i.size() - 1)) goto L11;
        Context r1 = this.g.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "userListView.context");
        com.yy.appbase.util.j r0 = new com.yy.appbase.util.j(r1);
        r0.setTargetPosition(r6);
        RecyclerView.m r7 = this.g.getLayoutManager();
        if (r7 == null) goto L12;
        r7.startSmoothScroll(r0);
        return;
    L12:
        return;
    L11:
        return;
    }

    public static /* synthetic */ void w(BbsFollowTabDiscoverPeopleModuleVH r0) {
        E(r0);
    }

    public static final /* synthetic */ void x(BbsFollowTabDiscoverPeopleModuleVH r0, com.yy.hiyo.bbs.base.bean.o r1) {
        r0.D(r1);
    }

    public static final /* synthetic */ List y(BbsFollowTabDiscoverPeopleModuleVH r0) {
        return r0.i;
    }

    public static final /* synthetic */ YYRecyclerView z(BbsFollowTabDiscoverPeopleModuleVH r0) {
        return r0.g;
    }

    public void K(@NotNull com.yy.hiyo.bbs.base.bean.f r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        if (kotlin.text.h.C(r3.f()) == false) goto L5;
        String r0 = com.yy.base.utils.x0.k(R.string.title_discover_people_module);
    L6:
        this.d.setText(r0);
        this.i.clear();
        this.i.addAll(r3.b());
        this.h.notifyDataSetChanged();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "discoverpeople_show").p("page_show_source", "8").p("source", "4"));
        return;
    L5:
        r0 = r3.f();
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        com.yy.hiyo.bbs.d1.a.b(1);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        K((com.yy.hiyo.bbs.base.bean.f) r1);
    }
}
