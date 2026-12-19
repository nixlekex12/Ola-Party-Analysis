package com.yy.hiyo.bbs.bussiness.post.postdetail.like;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.i;
import com.yy.framework.core.d;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.b0;
import com.yy.hiyo.bbs.base.bean.c0;
import com.yy.hiyo.bbs.base.bean.d0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.m;
import com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.p;
import com.yy.hiyo.bbs.databinding.b1;
import com.yy.hiyo.bbs.databinding.k1;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class b extends YYConstraintLayout implements com.yy.hiyo.bbs.bussiness.post.postdetail.base.a, p.b {

    @NotNull
    public static final a m = null;

    @Nullable
    private final com.yy.hiyo.bbs.bussiness.post.postdetail.c d;

    @NotNull
    private final h f;

    @NotNull
    private final b1 g;

    @NotNull
    private final r.d h;

    @Nullable
    private BasePostInfo i;

    @NotNull
    private final List<Object> j;

    @NotNull
    private final f k;
    private int l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.post.postdetail.like.b$b, reason: collision with other inner class name */
    public static final class C1099b extends BaseItemBinder<b0, m> {
        final /* synthetic */ b b;

        C1099b(b r1) {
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
        protected m q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            return new m(LayoutInflater.from(this.b.getContext()).inflate(R.layout.layout_detail_error, r4, false));
        }
    }

    @SourceDebugExtension
    public static final class c extends BaseItemBinder<c0, p> {
        final /* synthetic */ b b;

        c(b r1) {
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
        protected p q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
            Intrinsics.checkNotNullParameter(r5, "inflater");
            Intrinsics.checkNotNullParameter(r6, "parent");
            Context r7 = r6.getContext();
            Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
            LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
            Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
            k1 r8 = k1.c(r2, r6, false);     // Catch: Exception -> L5
        L7:
            Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …inflate\n                )");
            return new p(r8, this.b);
        L5:
            e = move-exception;
            com.yy.framework.extension.c.b.a(r7, e);
            LayoutInflater r9 = LayoutInflater.from(r7);
            Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
            r8 = k1.c(r9, r6, false);
            goto L7
        }
    }

    static {
        m = new a(null);
    }

    public b(@NotNull Context r4, @Nullable com.yy.hiyo.bbs.bussiness.post.postdetail.c r5, @NotNull h r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r6, "dialogLinkManager");
        super(r4);
        this.d = r5;
        this.f = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        b1 r9 = b1.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…ListPageBinding::inflate)");
        this.g = r9;
        this.h = new r.d();
        ArrayList r10 = new ArrayList();
        this.j = r10;
        f r0 = new f(r10);
        this.k = r0;
        r9.c.setLayoutManager(new LinearLayoutManager(r4));
        r9.c.setAdapter(r0);
        z3();
        r9.b.J(true);
        r9.b.L(false);
        r9.b.K(false);
        r9.b.R(new com.yy.hiyo.bbs.bussiness.post.postdetail.like.a(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r11 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r9 = b1.b(r11, this);
        goto L7
    }

    private final void D3() {
        r.d r0 = this.h;
        r0.a = 0;
        r0.b = 0;
        r0.d = 0;
        this.l = 0;
    }

    private final void H3(int r3) {
        if (this.j.isEmpty() == false) goto L6;
        setBackgroundColor(i.e("#ffffff"));
        this.j.add(new b0(r3));
        this.k.notifyDataSetChanged();
        return;
    }

    private final void J3(RelationInfo r17, String r18) {
        com.yy.appbase.service.c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L7;
        com.yy.hiyo.relation.base.a r2 = (com.yy.hiyo.relation.base.a) r1.U(com.yy.hiyo.relation.base.a.class);
        if (r2 == null) goto L7;
        com.yy.hiyo.relation.base.a.C2277a.f(r2, r17.getUid(), null, null, 6, null);
    L7:
        com.yy.hiyo.bbs.base.a r9 = com.yy.hiyo.bbs.base.a.a;
        long r10 = r17.getUid();
        BasePostInfo r3 = this.i;
        if (r3 == null) goto L10;
        String r13 = r3.getPostId();
    L11:
        BasePostInfo r4 = this.i;
        if (r4 == null) goto L14;
        String r14 = r4.getToken();
    L15:
        r9.y(r10, "28", r13, r14, 1);
        return;
    L14:
        r14 = null;
        goto L15
    L10:
        r13 = null;
        goto L11
    }

    public static /* synthetic */ void r3(b r0, com.scwang.smartrefresh.layout.api.i r1) {
        s3(r0, r1);
    }

    private static final void s3(b r2, com.scwang.smartrefresh.layout.api.i r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        BasePostInfo r4 = r2.i;
        if (r4 == null) goto L10;
        String r5 = r4.getPostId();
        if (r5 == null) goto L11;
        com.yy.hiyo.bbs.bussiness.post.postdetail.c r0 = r2.d;
        if (r0 == null) goto L12;
        r0.pullLiked(r5, r2.h, true);
        return;
    L12:
        return;
    L11:
        return;
    }

    private final void t3(RelationInfo r15) {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        com.yy.hiyo.relation.base.a r6 = (com.yy.hiyo.relation.base.a) r0.U(com.yy.hiyo.relation.base.a.class);
        if (r6 == null) goto L7;
        com.yy.hiyo.relation.base.a.C2277a.b(r6, r15.getUid(), com.yy.hiyo.relation.base.follow.c.a.b("28"), null, null, 12, null);
    L7:
        com.yy.hiyo.bbs.base.a.o(com.yy.hiyo.bbs.base.a.a, this.i, r15.getUid(), "28", 1, 0, null, 48, null);
    }

    private final void v3(long r4) {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r4));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.d()));
        r0.setSource(17);
        r0.setPostTab(true);
        v.r().d(d.MSG_OPEN_PROFILE_NEW_WINDOW, 1, -1, r0);
    }

    private final void z3() {
        this.k.w(b0.class, new C1099b(this));
        this.k.w(c0.class, new c(this));
    }

    public final void B3(long r7) {
        Iterator<Object> r0 = this.j.iterator();
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L14;
        Object r3 = r0.next();
        if ((r3 instanceof c0) == true) goto L8;
    L10:
        boolean r4 = false;
    L11:
        if (r4 == true) goto L15;
        r2 = r2 + 1;
    L15:
        if (r2 < 0) goto L23;
        this.j.remove(r2);
        if (this.j.isEmpty() == false) goto L19;
        H3(0);
        return;
    L19:
        this.k.notifyItemRemoved(r2);
        return;
    L23:
        return;
    L8:
        if (((c0) r3).b().uid != r7) goto L10;
        r4 = true;
        goto L11
    L14:
        r2 = -1;
        goto L15
    }

    public void C3() {
        BasePostInfo r0 = this.i;
        if (r0 == null) goto L10;
        String r1 = r0.getPostId();
        if (r1 == null) goto L11;
        D3();
        com.yy.hiyo.bbs.bussiness.post.postdetail.c r2 = this.d;
        if (r2 == null) goto L12;
        r2.pullLiked(r1, this.h, true);
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.p.b
    public void Q0(@NotNull c0 r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        v3(r9.b().uid);
        com.yy.hiyo.bbs.b1 r2 = com.yy.hiyo.bbs.b1.a;
        BasePostInfo r0 = this.i;
        if (r0 == null) goto L8;
        String r1 = r0.getPostId();
        if (r1 == null) goto L8;
        String r3 = r1;
    L9:
        BasePostInfo r4 = this.i;
        if (r4 == null) goto L19;
        ArrayList<TagBean> r5 = r4.getMTags();
        if (r5 == null) goto L19;
        TagBean r6 = (TagBean) kotlin.collections.r.j0(r5);
        if (r6 == null) goto L19;
        String r7 = r6.getMId();
        if (r7 == null) goto L19;
        String r8 = r7;
    L20:
        long r10 = r9.b().uid;
        BasePostInfo r11 = this.i;
        if (r11 == null) goto L26;
        String r12 = r11.getToken();
        if (r12 == null) goto L26;
        String r13 = r12;
    L27:
        r2.T(r3, r8, r10, r13);
        return;
    L26:
        r13 = "";
    L19:
        r8 = "";
    L8:
        r3 = "";
        goto L9
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.p.b
    public void g3(@NotNull RelationInfo r2, @NotNull c0 r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "userInfo");
        if (r2.isFollow() == false) goto L5;
        String r4 = r3.b().nick;
        Intrinsics.checkNotNullExpressionValue(r4, "userInfo.userInfo.nick");
        J3(r2, r4);
    L6:
        com.yy.hiyo.bbs.b1.a.S();
        return;
    L5:
        t3(r2);
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.base.a
    @Nullable
    public RecyclerView getRecyclerView() {
        return this.g.c;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.base.a
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.base.a
    public void onPageHide() {
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.base.a
    public void onPageShow() {
    }

    public final void setMainPost(@NotNull BasePostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "postInfo");
        this.i = r2;
    }

    public final void u3(@NotNull c0 r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        Iterator<Object> r0 = this.j.iterator();
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L14;
        Object r3 = r0.next();
        if ((r3 instanceof c0) == true) goto L8;
    L10:
        boolean r4 = false;
    L11:
        if (r4 == true) goto L15;
        r2 = r2 + 1;
    L15:
        if (r2 < 0) goto L18;
        return;
    L18:
        if (this.j.size() == 1) goto L20;
    L22:
        this.j.add(0, r10);
        this.k.notifyItemInserted(0);
    L23:
        this.g.c.scrollToPosition(0);
        return;
    L20:
        if ((this.j.get(0) instanceof b0) == false) goto L22;
        this.j.clear();
        this.j.add(0, r10);
        this.k.notifyDataSetChanged();
        setBackgroundColor(i.e("#eeeeee"));
        goto L23
    L8:
        if (((c0) r3).b().uid != r10.b().uid) goto L10;
        r4 = true;
        goto L11
    L14:
        r2 = -1;
        goto L15
    }

    public final void w3(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "postId");
        BasePostInfo r0 = this.i;
        if (r0 == null) goto L5;
        String r1 = r0.getPostId();
    L7:
        if (Intrinsics.c(r5, r1) == true) goto L10;
        return;
    L10:
        if (this.h.b != 0) goto L12;
        this.j.clear();
    L12:
        H3(1);
        return;
    L5:
        r1 = null;
        goto L7
    }

    public final void y3(@NotNull d0 r11) {
        Intrinsics.checkNotNullParameter(r11, "pageData");
        String r0 = r11.c();
        BasePostInfo r1 = this.i;
        if (r1 == null) goto L5;
        String r2 = r1.getPostId();
    L7:
        if (Intrinsics.c(r0, r2) == true) goto L9;
        return;
    L9:
        this.g.b.r();
        if (this.h.b != 0) goto L12;
        this.j.clear();
    L12:
        com.yy.base.logger.m.l("PostLikeListPage", "curPage:%s, responsePage:%s", new Object[]{this.h, r11.b()});
        this.h.a = r11.b().a;
        this.h.b = r11.b().b;
        this.h.d = r11.b().d;
        if (r11.b().b < 0) goto L36;
        setBackgroundColor(i.e("#eeeeee"));
        long r3 = r11.b().b;
        List<Object> r4 = this.j;
        if (r3 != 0) goto L17;
        r4.clear();
    L18:
        this.k.notifyDataSetChanged();
        SmartRefreshLayout r5 = this.g.b;
        if (r11.b().b >= r11.b().d) goto L21;
        boolean r6 = true;
    L22:
        r5.K(r6);
        if (this.g.b.f() == true) goto L25;
    L35:
        this.l = 0;
        return;
    L25:
        if (r11.b().b != 0) goto L35;
        int r12 = this.l + 1;
        this.l = r12;
        if (r12 >= 50) goto L38;
        BasePostInfo r13 = this.i;
        if (r13 == null) goto L39;
        String r14 = r13.getPostId();
        if (r14 == null) goto L40;
        com.yy.hiyo.bbs.bussiness.post.postdetail.c r7 = this.d;
        if (r7 == null) goto L41;
        r7.pullLiked(r14, this.h, false);
        return;
    L41:
        return;
    L40:
        return;
    L39:
        return;
    L38:
        return;
    L21:
        r6 = false;
        goto L22
    L17:
        r4.addAll(r11.a());
        goto L18
    L36:
        H3(0);
        return;
    L5:
        r2 = null;
        goto L7
    }
}
