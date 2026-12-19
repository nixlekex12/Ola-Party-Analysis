package com.yy.hiyo.bbs.bussiness.post.postdetail.v2.presenters;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.bbs.a1;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.e0;
import com.yy.hiyo.bbs.base.bean.postinfo.BackFlowInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.TextSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.base.callback.g;
import com.yy.hiyo.bbs.bussiness.common.c0;
import com.yy.hiyo.bbs.bussiness.common.u;
import com.yy.hiyo.bbs.bussiness.common.v;
import com.yy.hiyo.bbs.bussiness.post.postdetail.o;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.videorecord.s;
import com.yy.hiyo.videorecord.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class PostListPresenter extends BasePresenter<h> implements com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.e, t {

    @NotNull
    public static final a o = null;

    @NotNull
    private final ArrayList<BasePostInfo> a;

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.post.postitem.e b;

    @NotNull
    private final o c;

    @NotNull
    private final androidx.lifecycle.t<c0> d;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.d f;
    private int g;

    @NotNull
    private LinkedList<w> h;
    private final int i;
    private final int j;
    private final int k;

    @NotNull
    private final androidx.collection.b<String> l;
    private boolean m;
    private boolean n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.a {
        final /* synthetic */ TextSectionInfo a;
        final /* synthetic */ PostListPresenter b;
        final /* synthetic */ BasePostInfo c;

        b(TextSectionInfo r1, PostListPresenter r2, BasePostInfo r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.a
        public void a(@Nullable String r4) {
            TextSectionInfo r0 = this.a;
            Intrinsics.e(r4);
            r0.setMFullText(r4);
            this.b.cf().q(new u(this.c, 1));
        }
    }

    public static final class c implements g {
        final /* synthetic */ TagBean a;
        final /* synthetic */ PostListPresenter b;
        final /* synthetic */ BasePostInfo c;

        c(TagBean r1, PostListPresenter r2, BasePostInfo r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.bbs.base.callback.g
        public void a(@NotNull TagBean r4) {
            Intrinsics.checkNotNullParameter(r4, "tagBean");
            this.a.setMText(r4.getMText());
            PostListPresenter.Xe(this.b).remove(this.a.getMId());
            this.b.cf().q(new u(this.c, 2));
        }

        @Override // com.yy.hiyo.bbs.base.callback.g
        public void onError() {
            g.a.a(this);
        }
    }

    static {
        o = new a(null);
    }

    public PostListPresenter() {
        this.a = new ArrayList();
        this.b = new com.yy.hiyo.bbs.bussiness.post.postitem.e();
        this.c = new o();
        androidx.lifecycle.t<c0> r0 = new androidx.lifecycle.t();
        this.d = r0;
        this.h = new LinkedList();
        this.i = 5;
        this.j = 3;
        this.k = 5;
        this.l = new androidx.collection.b(5);
        r0.q(null);
        z.i().p(a1.a.i(), this);
    }

    public static final /* synthetic */ androidx.collection.b Xe(PostListPresenter r0) {
        return r0.l;
    }

    private final void Ye(int r6) {
        int r0 = this.a.size();
        int r1 = 0;
    L3:
        if (r6 >= r0) goto L18;
        BasePostInfo r2 = (BasePostInfo) r.k0(this.a, r6);
        if (r2 == null) goto L9;
        ArrayList<TagBean> r3 = r2.getMTags();
        if (r3 == null) goto L9;
        TagBean r4 = (TagBean) r.j0(r3);
    L10:
        if (r4 == null) goto L15;
        if (com.yy.base.utils.r.e(r4.getMText()) == false) goto L15;
        ff(r2, r4);
        r1 = r1 + 1;
    L15:
        if (r1 == this.k) goto L21;
        r6 = r6 + 1;
        goto L3
    L21:
        return;
    L9:
        r4 = null;
        goto L10
    }

    private final List<BasePostInfo> Ze(List<? extends e0> r5, boolean r6) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r7 = r5.iterator();
    L4:
        if (r7.hasNext() == false) goto L19;
        e0 r1 = (e0) r7.next();
        if ((r1 instanceof BasePostInfo) == false) goto L18;
        if ((r1 instanceof BackFlowInfo) == true) goto L18;
        if (r6 == false) goto L14;
        BasePostInfo r2 = (BasePostInfo) r1;
        int r3 = 1;
    L12:
        r2.setRequestSource(r3);
        r0.add(r1);
        goto L4
    L14:
        if ((this.f instanceof com.yy.hiyo.bbs.bussiness.post.g) == false) goto L16;
        r2 = (BasePostInfo) r1;
        r3 = 2;
        goto L12
    L16:
        r2 = (BasePostInfo) r1;
        r3 = 3;
    L18:
        m.l("PostDetail-PostListPresenter", "filterPostInfos ignore " + r1, new Object[0]);
        goto L4
    L19:
        return r0;
    }

    private final void ff(BasePostInfo r4, TagBean r5) {
        if (this.l.contains(r5.getMId()) == false) goto L5;
        return;
    L5:
        this.l.add(r5.getMId());
        this.b.f(r5.getMId(), new c(r5, this, r4));
    }

    private final void gf() {
        if (this.n == false) goto L6;
        return;
    L6:
        if (this.m == true) goto L8;
        return;
    L8:
        this.n = true;
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.d r0 = this.f;
        if (r0 == null) goto L11;
        r0.b();
    L11:
        m.l("PostDetail-PostListPresenter", "start Load More", new Object[0]);
    }

    private final void hf(int r8) {
        LinkedList<w> r1 = new LinkedList();
        int r2 = this.a.size();
    L3:
        if (r8 >= r2) goto L16;
        BasePostInfo r3 = (BasePostInfo) r.k0(this.a, r8);
        String r4 = null;
        if (r3 == null) goto L7;
        VideoSectionInfo r5 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.i(r3);
    L8:
        if (r5 == null) goto L10;
        r4 = r5.getMUrl();
    L10:
        if (r4 == null) goto L14;
        String r6 = r5.getMUrl();
        Intrinsics.e(r6);
        r1.add(new w(r6, r5.getMMpdUrl(), r5.getMRates()));
        if (r1.size() >= this.i) goto L16;
    L14:
        r8 = r8 + 1;
        goto L3
    L7:
        r5 = null;
    L16:
        if (Intrinsics.c(this.h, r1) == false) goto L19;
        m.l("PostDetail-PostListPresenter", "Video Preload Had not changed, Skip", new Object[0]);
        return;
    L19:
        m.l("PostDetail-PostListPresenter", "Video Preloads " + r1, new Object[0]);
        this.h.clear();
        ((s) ServiceManagerProxy.getService(s.class)).stopPreload();
        ((s) ServiceManagerProxy.getService(s.class)).dm(r1);
        this.h.addAll(r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.e
    public void Qb(@NotNull c0 r5) {
        Intrinsics.checkNotNullParameter(r5, "update");
        if ((r5 instanceof com.yy.hiyo.bbs.bussiness.common.a) == false) goto L6;
        com.yy.hiyo.bbs.bussiness.common.a r6 = (com.yy.hiyo.bbs.bussiness.common.a) r5;
        List<BasePostInfo> r0 = Ze(r6.a(), false);
        this.a.addAll(r0);
        boolean r7 = r6.b();
        this.m = r7;
        this.d.q(new com.yy.hiyo.bbs.bussiness.common.a(r0, r7));
        this.n = false;
        Ye(this.g);
        return;
    L6:
        if ((r5 instanceof com.yy.hiyo.bbs.bussiness.common.w) == false) goto L11;
        com.yy.hiyo.bbs.bussiness.common.w r8 = (com.yy.hiyo.bbs.bussiness.common.w) r5;
        if ((r8.a() instanceof BasePostInfo) == false) goto L15;
        this.d.q(new u(r8.a(), 99));
        return;
    L15:
        return;
    L11:
        if ((r5 instanceof v) == false) goto L17;
        m.l("PostDetail-PostListPresenter", "Ignore Remove Message, Use Notification", new Object[0]);
        return;
    }

    public final int af(@NotNull BasePostInfo r5) {
        Intrinsics.checkNotNullParameter(r5, "postInfo");
        Iterator<T> r0 = this.a.iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L12;
        Object r2 = r0.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L9;
        r.v();
    L9:
        if (Intrinsics.c((BasePostInfo) r2, r5) == true) goto L10;
        r1 = r3;
        goto L4
    L10:
        return r1;
    L12:
        return -1;
    }

    @NotNull
    public final ArrayList<BasePostInfo> bf() {
        return this.a;
    }

    @NotNull
    public final androidx.lifecycle.t<c0> cf() {
        return this.d;
    }

    public final boolean df() {
        return this.m;
    }

    public final void ef(@NotNull List<? extends BasePostInfo> r4, @Nullable com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.d r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r4, "dataList");
        this.f = r5;
        if (r5 == null) goto L5;
        r5.a(this);
    L5:
        boolean r0 = true;
        List<BasePostInfo> r1 = Ze(r4, true);
        this.a.addAll(r1);
        if (r5 == null) goto L9;
        if (r6 == false) goto L9;
    L10:
        this.m = r0;
        this.d.q(new com.yy.hiyo.bbs.bussiness.common.a(r4, r0));
        return;
    L9:
        r0 = false;
        goto L10
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public final void m713if(@NotNull BasePostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "postInfo");
        this.a.remove(r2);
    }

    public final void jf(int r2) {
        hf(r2);
        Ye(r2);
        this.g = r2;
        if ((this.a.size() - this.g) > this.j) goto L6;
        gf();
        return;
    }

    public final void loadMore() {
        gf();
    }

    public void mb(@NotNull BasePostInfo r5) {
        Intrinsics.checkNotNullParameter(r5, "postInfo");
        TextSectionInfo r0 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.h(r5);
        if (r0 == null) goto L5;
        String r1 = r0.getMUrl();
    L6:
        if (r1 != null) goto L8;
    L11:
        boolean r2 = true;
    L12:
        if (r2 == false) goto L14;
        return;
    L14:
        o r3 = this.c;
        Intrinsics.e(r0);
        String r4 = r0.getMUrl();
        Intrinsics.e(r4);
        r3.b(r4, new b(r0, this, r5));
        return;
    L8:
        if (r1.length() == 0) goto L11;
        r2 = false;
        goto L12
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r6) {
        boolean r1 = false;
        if (r6 != null) goto L5;
    L7:
        if (r1 == false) goto L28;
        Object r7 = r6.b;
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.String");
        String r8 = (String) r7;
        ArrayList<BasePostInfo> r2 = this.a;
        ArrayList r3 = new ArrayList();
        Iterator<T> r4 = r2.iterator();
    L10:
        if (r4.hasNext() == false) goto L15;
        Object r5 = r4.next();
        if (Intrinsics.c(((BasePostInfo) r5).getPostId(), r8) == false) goto L10;
        r3.add(r5);
        goto L10
    L15:
        if ((!r3.isEmpty()) == false) goto L29;
        Iterator r9 = r3.iterator();
    L18:
        if (r9.hasNext() == false) goto L20;
        this.d.q(new v((BasePostInfo) r9.next()));
        goto L18
    L20:
        this.a.removeAll(r3);
        return;
    L29:
        return;
    L28:
        return;
    L5:
        if (r6.a != a1.a.i()) goto L7;
        r1 = true;
        goto L7
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.d r0 = this.f;
        if (r0 == null) goto L5;
        r0.a(null);
    L5:
        this.f = null;
        this.m = false;
        this.n = false;
        z.i().t(a1.a.i(), this);
    }
}
