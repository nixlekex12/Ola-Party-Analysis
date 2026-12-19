package com.yy.hiyo.bbs.bussiness.post.postdetail.comment;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.dialog.n0;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.m0;
import com.yy.hiyo.bbs.base.bean.p0;
import com.yy.hiyo.bbs.base.bean.postinfo.AllCommentsTitleInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentErrorPostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentExpandPostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentLikePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentLoadingPostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentNoMorePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentReplyPostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentReplyReplyPostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentTextPostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommonPostItemInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.DetailEnterPostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.QualityAndNormalCommentDividerInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.QualityCommentTitleInfo;
import com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.QualityCommentTitleHolder;
import com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.s;
import com.yy.hiyo.bbs.bussiness.post.postdetail.widget.ChildRecyclerView;
import com.yy.hiyo.bbs.bussiness.post.postdetail.widget.ParentRecyclerView;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class d extends YYConstraintLayout implements com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.b, com.yy.hiyo.bbs.bussiness.post.postdetail.base.a, com.yy.appbase.common.helper.c, t {
    private com.yy.hiyo.bbs.bussiness.post.postdetail.c d;
    private com.yy.hiyo.bbs.bussiness.post.postdetail.a f;
    private me.drakeet.multitype.f g;
    private List<BasePostInfo> h;
    private BasePostInfo i;
    private RecyclerView j;
    private SmartRefreshLayout k;
    private r.d l;
    private Map<String, r.d> m;
    private com.yy.framework.core.ui.dialog.frame.h n;
    private boolean o;
    private com.yy.appbase.common.helper.f p;
    private boolean q;
    private long r;
    private boolean s;

    @NotNull
    private final RecyclerView.q t;

    class a extends BaseItemBinder<CommentLikePostInfo, com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.j<CommentLikePostInfo>> {
        final /* synthetic */ d b;

        a(d r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @NonNull
        protected com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.j<CommentLikePostInfo> q(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            return new com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.j(LayoutInflater.from(this.b.getContext()).inflate(R.layout.item_detail_like, r4, false));
        }
    }

    class b extends BaseItemBinder<QualityCommentTitleInfo, QualityCommentTitleHolder> {
        final /* synthetic */ d b;

        b(d r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @NonNull
        protected QualityCommentTitleHolder q(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            return new QualityCommentTitleHolder(LayoutInflater.from(this.b.getContext()).inflate(R.layout.item_quality_comment_title_holder, r4, false));
        }
    }

    class c extends BaseItemBinder<AllCommentsTitleInfo, com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.a> {
        final /* synthetic */ d b;

        c(d r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @NonNull
        protected com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.a q(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            return new com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.a(LayoutInflater.from(this.b.getContext()).inflate(R.layout.item_all_comments_title_holder, r4, false));
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.post.postdetail.comment.d$d, reason: collision with other inner class name */
    class C1096d extends BaseItemBinder<QualityAndNormalCommentDividerInfo, s> {
        final /* synthetic */ d b;

        C1096d(d r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @NonNull
        protected s q(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            return new s(LayoutInflater.from(this.b.getContext()).inflate(R.layout.item_quality_and_normal_comment_divider_holder, r4, false));
        }
    }

    class e implements com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a {
        final /* synthetic */ BasePostInfo a;
        final /* synthetic */ d b;

        e(d r1, BasePostInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a
        public void onClick() {
            d.z3(this.b, this.a);
        }
    }

    class f implements com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a {
        final /* synthetic */ BasePostInfo a;
        final /* synthetic */ BasePostInfo b;
        final /* synthetic */ d c;

        class a implements h0 {
            final /* synthetic */ f a;

            a(f r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.ui.dialog.h0
            public void onCancel() {
            }

            @Override // com.yy.appbase.ui.dialog.h0
            public /* synthetic */ void onClose() {
                g0.a(this);
            }

            @Override // com.yy.appbase.ui.dialog.h0
            public /* synthetic */ void onDismiss() {
                g0.b(this);
            }

            @Override // com.yy.appbase.ui.dialog.h0
            public void onOk() {
                if (d.C3(this.a.c) == null) goto L9;
                m0 r0 = new m0();
                BasePostInfo r1 = this.a.a;
                if (r1 == null) goto L7;
                r0.j(r1.getToken());
            L7:
                r0.f(1);
                d.C3(this.a.c).delete(this.a.b.getPostId(), r0);
                b1 r2 = b1.a;
                f r3 = this.a;
                r2.h0(1, r3.a, r3.b, d.C3(r3.c).getPostDetaiFrom());
                return;
            }
        }

        f(d r1, BasePostInfo r2, BasePostInfo r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a
        public void onClick() {
            f0 r0 = f0.b().e(x0.k(R.string.tips_reply_delete_confirm)).c(true).g(true).h(x0.k(R.string.dialog_btn_no)).f(x0.k(R.string.dialog_btn_yes)).d(new a(this)).a();
            d.w3(this.c).x(r0);
        }
    }

    class g implements com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a {
        final /* synthetic */ BasePostInfo a;
        final /* synthetic */ d b;

        class a implements com.yy.hiyo.bbs.base.callback.s {
            final /* synthetic */ g a;

            a(g r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.bbs.base.callback.s
            public void onFail(int r2, @Nullable String r3) {
                ToastUtils.m(this.a.b.getContext(), R.string.tips_post_report_fail, 0);
            }

            @Override // com.yy.hiyo.bbs.base.callback.s
            public void onSuccess() {
                n0 r0 = new n0(R.drawable.img_im_report_success);
                d.w3(this.a.b).y(r0);
            }
        }

        g(d r1, BasePostInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a
        public void onClick() {
            if (d.C3(this.b) == null) goto L6;
            d.C3(this.b).report(28, this.a.getPostId(), this.a.getCreatorUid().longValue(), this.a.getCreatorNick(), this.a.getCreatorAvatar(), new a(this));
            return;
        }
    }

    class h extends RecyclerView.q {
        final /* synthetic */ d a;

        h(d r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NonNull RecyclerView r1, int r2) {
            super.onScrollStateChanged(r1, r2);
            if (r2 != 0) goto L6;
            d.y3(this.a).t();
            return;
        }
    }

    class i implements com.scwang.smartrefresh.layout.listener.b {
        final /* synthetic */ d a;

        i(d r1) {
            this.a = r1;
        }

        @Override // com.scwang.smartrefresh.layout.listener.b
        public void d(@NonNull com.scwang.smartrefresh.layout.api.i r2) {
            d.s3(this.a, 1);
        }
    }

    class j extends BaseItemBinder<CommentTextPostInfo, com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.i> {
        final /* synthetic */ d b;

        class a implements com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.i.k {
            final /* synthetic */ j a;

            a(j r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.i.k
            public void a(long r2) {
                if (d.C3(this.a.b) == null) goto L6;
                d.C3(this.a.b).clickHeader(r2);
                return;
            }

            @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.i.k
            public void b(BasePostInfo r2) {
                d.z3(this.a.b, r2);
            }

            @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.i.k
            public void c(String r7, boolean r8, m0 r9) {
                if (d.C3(this.a.b) == null) goto L6;
                d.C3(this.a.b).like(r7, r8, r9);
                int r1 = this.a.b.getPostDetailFrom();
                b1.a.Q(r1, r9.e(), r9.b(), r9.c(), r8);
                return;
            }

            @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.i.k
            public void d(long r2) {
                if (d.C3(this.a.b) == null) goto L6;
                d.C3(this.a.b).clickHeader(r2);
                return;
            }

            @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.i.k
            public void e(BasePostInfo r2) {
                d.z3(this.a.b, r2);
            }

            @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.i.k
            public void f(String r2) {
                if (d.C3(this.a.b) == null) goto L6;
                d.C3(this.a.b).jumpDetail(r2);
                return;
            }

            @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.i.k
            public void g(BasePostInfo r3) {
                d r0 = this.a.b;
                List<com.yy.framework.core.ui.dialog.popmenu.a> r4 = d.B3(r0, r3, d.t3(r0));
                new com.yy.framework.core.ui.dialog.frame.h(this.a.b.getContext()).v(r4, true, true);
            }
        }

        j(d r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @NonNull
        protected com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.i q(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.i r5 = new com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.i(LayoutInflater.from(this.b.getContext()).inflate(R.layout.item_reply_content, r4, false), d.t3(this.b));
            r5.z(new a(this));
            return r5;
        }
    }

    class k extends BaseItemBinder<CommentReplyPostInfo, com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.g> {
        final /* synthetic */ d b;

        class a implements com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.g.f {
            final /* synthetic */ k a;

            a(k r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.g.f
            public void a(long r2) {
                if (d.C3(this.a.b) == null) goto L6;
                d.C3(this.a.b).clickHeader(r2);
                return;
            }

            @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.g.f
            public void b(BasePostInfo r2) {
                d.z3(this.a.b, r2);
            }

            @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.g.f
            public void c(String r8, boolean r9, m0 r10) {
                if (d.C3(this.a.b) == null) goto L6;
                d.C3(this.a.b).like(r8, r9, r10);
                int r1 = this.a.b.getPostDetailFrom();
                b1.a.R(r1, r10.e(), r10.b(), r10.d(), r10.c(), r9);
                return;
            }

            @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.g.f
            public void d(BasePostInfo r4) {
                com.yy.framework.core.ui.dialog.frame.h r0 = new com.yy.framework.core.ui.dialog.frame.h(this.a.b.getContext());
                d r1 = this.a.b;
                r0.v(d.B3(r1, r4, d.t3(r1)), true, true);
            }

            @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.g.f
            public void e(BasePostInfo r2) {
                d.z3(this.a.b, r2);
            }
        }

        k(d r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @NonNull
        protected com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.g q(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.g r5 = new com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.g(LayoutInflater.from(this.b.getContext()).inflate(R.layout.item_comment_content, r4, false), d.t3(this.b), d.D3(this.b));
            r5.x(new a(this));
            return r5;
        }
    }

    class l extends BaseItemBinder<CommentReplyReplyPostInfo, com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.e> {
        final /* synthetic */ d b;

        class a implements com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.e.g {
            final /* synthetic */ l a;

            a(l r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.e.g
            public void a(long r2) {
                if (d.C3(this.a.b) == null) goto L6;
                d.C3(this.a.b).clickHeader(r2);
                return;
            }

            @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.e.g
            public void b(BasePostInfo r2) {
                d.z3(this.a.b, r2);
            }

            @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.e.g
            public void c(String r8, boolean r9, m0 r10) {
                if (d.C3(this.a.b) == null) goto L6;
                d.C3(this.a.b).like(r8, r9, r10);
                int r1 = this.a.b.getPostDetailFrom();
                b1.a.R(r1, r10.e(), r10.b(), r10.d(), r10.c(), r9);
                return;
            }

            @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.e.g
            public void d(BasePostInfo r4) {
                com.yy.framework.core.ui.dialog.frame.h r0 = new com.yy.framework.core.ui.dialog.frame.h(this.a.b.getContext());
                d r1 = this.a.b;
                r0.v(d.B3(r1, r4, d.t3(r1)), true, true);
            }

            @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.e.g
            public void e(BasePostInfo r2) {
                d.z3(this.a.b, r2);
            }
        }

        l(d r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @NonNull
        protected com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.e q(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.e r5 = new com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.e(LayoutInflater.from(this.b.getContext()).inflate(R.layout.item_reply_content_reply, r4, false), d.t3(this.b), d.D3(this.b));
            r5.y(new a(this));
            return r5;
        }
    }

    class m extends BaseItemBinder<CommentExpandPostInfo, com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.q> {
        final /* synthetic */ d b;

        class a implements com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.q.b {
            final /* synthetic */ m a;

            /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.post.postdetail.comment.d$m$a$a, reason: collision with other inner class name */
            class C1097a implements com.yy.hiyo.bbs.base.callback.t {
                final /* synthetic */ List a;
                final /* synthetic */ int b;
                final /* synthetic */ CommentExpandPostInfo c;
                final /* synthetic */ a d;

                C1097a(a r1, List r2, int r3, CommentExpandPostInfo r4) {
                    this.d = r1;
                    this.a = r2;
                    this.b = r3;
                    this.c = r4;
                }

                @Override // com.yy.hiyo.bbs.base.callback.t
                public void a(@NotNull String r2, @Nullable String r3, int r4) {
                    com.yy.base.logger.m.l("PostCommentListPage", "viewReply load more fail, code:%s, reason:%s", new Object[]{Integer.valueOf(r4), r3});
                    int r5 = this.a.size();
                    int r6 = this.b;
                    if (r5 < r6) goto L6;
                    this.a.set(r6, this.c);
                    m.r(this.d.a).notifyItemChanged(this.b);
                    return;
                }

                @Override // com.yy.hiyo.bbs.base.callback.t
                public void b(@NotNull String r10, @NotNull r.d r11, @NotNull List<? extends BasePostInfo> r12) {
                    d.u3(this.d.a.b).put(r10, r11);
                    this.a.remove(this.b);
                    boolean r13 = false;
                    if (r11.b < r11.d) goto L5;
                L8:
                    d r0 = this.d.a.b;
                    CommentExpandPostInfo r1 = this.c;
                    int r2 = this.b - 1;
                    if (r11.b != r11.d) goto L11;
                    r13 = true;
                L11:
                    d.v3(r0, r12, r1, r2, r13);
                    return;
                L5:
                    if (r12.size() != 0) goto L8;
                    com.yy.base.logger.m.l("PostCommentListPage", "page 异常，page:%s", new Object[]{r11});
                    d.v3(this.d.a.b, r12, this.c, this.b - 1, true);
                }
            }

            a(m r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.q.b
            public void a(CommentExpandPostInfo r8) {
                if (r8.hasShowAll == false) goto L6;
                d.H3(this.a.b, r8);
                return;
            L6:
                r.d r0 = d.J3(this.a.b, r8.getPostId());
                long r1 = r0.d;
                if (r1 > 0) goto L9;
            L11:
                CommentLoadingPostInfo r2 = new CommentLoadingPostInfo();
                r2.setPostId(r8.getPostId());
                List<?> r3 = m.s(this.a).s();
                int r4 = r3.indexOf(r8);
                if (r4 != (-1)) goto L14;
                return;
            L14:
                r0.b = d.K3(this.a.b, r4);
                if (r3.size() < r4) goto L17;
                r3.set(r4, r2);
            L17:
                m.q(this.a).notifyItemChanged(r4);
                if (d.C3(this.a.b) == null) goto L21;
                d.C3(this.a.b).viewReply(r0, r8.getPostId(), 2, new C1097a(this, r3, r4, r8));
                return;
            L21:
                return;
            L9:
                if (r0.b != r1) goto L11;
            }
        }

        m(d r1) {
            this.b = r1;
        }

        static /* synthetic */ me.drakeet.multitype.f q(m r0) {
            return r0.a();
        }

        static /* synthetic */ me.drakeet.multitype.f r(m r0) {
            return r0.a();
        }

        static /* synthetic */ me.drakeet.multitype.f s(m r0) {
            return r0.a();
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return t(r1, r2);
        }

        @NonNull
        protected com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.q t(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.q r5 = new com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.q(LayoutInflater.from(this.b.getContext()).inflate(R.layout.item_reply_down, r4, false));
            r5.u(new a(this));
            return r5;
        }
    }

    class n extends BaseItemBinder<CommentLoadingPostInfo, com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.r<CommentLoadingPostInfo>> {
        final /* synthetic */ d b;

        n(d r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @NonNull
        protected com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.r<CommentLoadingPostInfo> q(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            return new com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.r(LayoutInflater.from(this.b.getContext()).inflate(R.layout.item_reply_load, r4, false));
        }
    }

    class o extends BaseItemBinder<CommentNoMorePostInfo, com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.c<CommentNoMorePostInfo>> {
        final /* synthetic */ d b;

        o(d r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @NonNull
        protected com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.c<CommentNoMorePostInfo> q(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            return new com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.c(LayoutInflater.from(this.b.getContext()).inflate(R.layout.layout_reply_no_more, r4, false));
        }
    }

    class p extends BaseItemBinder<CommentErrorPostInfo, com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.b> {
        final /* synthetic */ d b;

        p(d r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @NonNull
        protected com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.b q(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            return new com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.b(LayoutInflater.from(this.b.getContext()).inflate(R.layout.layout_detail_error, r4, false));
        }
    }

    class q extends BaseItemBinder<DetailEnterPostInfo, com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.k> {
        final /* synthetic */ d b;

        class a implements com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.k.b {
            final /* synthetic */ q a;

            a(q r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.k.b
            public void a(String r2) {
                if (d.C3(this.a.b) == null) goto L6;
                d.C3(this.a.b).jumpDetail(r2);
                return;
            }
        }

        q(d r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @NonNull
        protected com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.k q(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.k r5 = new com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.k(LayoutInflater.from(this.b.getContext()).inflate(R.layout.item_detail_enter, r4, false));
            r5.u(new a(this));
            return r5;
        }
    }

    public d(Context r3, com.yy.hiyo.bbs.bussiness.post.postdetail.c r4, com.yy.hiyo.bbs.bussiness.post.postdetail.a r5, com.yy.framework.core.ui.dialog.frame.h r6) {
        super(r3);
        this.h = new ArrayList();
        this.m = new HashMap();
        this.o = false;
        this.p = new com.yy.appbase.common.helper.f();
        this.r = -1;
        this.s = false;
        this.t = new h(this);
        this.d = r4;
        this.f = r5;
        this.n = r6;
        V3();
        this.p.m(this.j);
        this.p.s(true);
        this.p.d(this);
    }

    static /* synthetic */ List B3(d r0, BasePostInfo r1, BasePostInfo r2) {
        return r0.O3(r1, r2);
    }

    static /* synthetic */ com.yy.hiyo.bbs.bussiness.post.postdetail.c C3(d r0) {
        return r0.d;
    }

    static /* synthetic */ boolean D3(d r0) {
        return r0.o;
    }

    static /* synthetic */ void H3(d r0, CommentExpandPostInfo r1) {
        r0.M3(r1);
    }

    static /* synthetic */ r.d J3(d r0, String r1) {
        return r0.Q3(r1);
    }

    static /* synthetic */ int K3(d r0, int r1) {
        return r0.R3(r1);
    }

    private void L3() {
        ParentRecyclerView r0 = ((ChildRecyclerView) this.j).d();
        if (r0 == null) goto L6;
        r0.addOnScrollListener(this.t);
        return;
    }

    private void M3(CommentExpandPostInfo r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        ArrayList r0 = new ArrayList();
        Iterator<BasePostInfo> r1 = this.h.iterator();
        int r3 = -1;
    L6:
        if (r1.hasNext() == false) goto L28;
        BasePostInfo r4 = r1.next();
        if (r4.getPostType() == null) goto L6;
        if (r4.getPostType().intValue() == 3) goto L22;
        if (r4.getPostType().intValue() == 4) goto L22;
        if (r4.getPostType().intValue() != 2) goto L6;
        CommentTextPostInfo r5 = (CommentTextPostInfo) r4;
        if (com.yy.base.utils.r.e(r5.getPostId()) == true) goto L6;
        if (r5.getPostId().equals(r8.getPostId()) == false) goto L6;
        r3 = this.h.indexOf(r5);
    L22:
        CommentReplyPostInfo r6 = (CommentReplyPostInfo) r4;
        if (com.yy.base.utils.r.e(r6.getCommentId()) == true) goto L6;
        if (r6.getCommentId().equals(r8.getPostId()) == false) goto L6;
        r0.add(r4);
        goto L6
    L28:
        if (r0.size() <= 0) goto L32;
        this.h.removeAll(r0);
        r8.hasShowAll = false;
        me.drakeet.multitype.f r9 = this.g;
        if (r9 == null) goto L32;
        r9.notifyDataSetChanged();
    L32:
        if (r3 != (-1)) goto L34;
        return;
    L34:
        if (this.h.size() <= r3) goto L59;
        RecyclerView r10 = this.j;
        if (r10 == null) goto L60;
        r10.getLayoutManager().scrollToPosition(r3 + 1);
        return;
    L60:
        return;
    }

    private void N3(BasePostInfo r3) {
        if ((r3 instanceof CommonPostItemInfo) == false) goto L7;
        CommonPostItemInfo r4 = (CommonPostItemInfo) r3;
        if (r4.getTextSectionInfo() == null) goto L7;
        String r5 = r4.getTextSection().getMTxt();
    L9:
        if (com.yy.base.utils.r.e(r5) == false) goto L11;
        Context r6 = getContext();
        int r0 = R.string.copy_move_failed;
    L12:
        ToastUtils.m(r6, r0, 0);
        return;
    L11:
        com.yy.base.utils.h.a(r5);
        r6 = getContext();
        r0 = R.string.copying_success;
    L7:
        r5 = "";
        goto L9
    }

    private List<com.yy.framework.core.ui.dialog.popmenu.a> O3(final BasePostInfo r11, BasePostInfo r12) {
        ArrayList r0 = new ArrayList();
        com.yy.framework.core.ui.dialog.popmenu.a r1 = new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.copy), new com.yy.hiyo.bbs.bussiness.post.postdetail.comment.c(this, r11));
        com.yy.framework.core.ui.dialog.popmenu.a r2 = new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.btn_post_reply), new e(this, r11));
        com.yy.framework.core.ui.dialog.popmenu.a r3 = new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.btn_post_more_delete), 2, new f(this, r12, r11));
        com.yy.framework.core.ui.dialog.popmenu.a r4 = new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.btn_post_more_report), new g(this, r11));
        long r5 = 0;
        if (r11 != null) goto L5;
    L7:
        long r7 = 0;
    L8:
        if (r12 == null) goto L13;
        if (r12.getCreatorUid() == null) goto L13;
        r5 = r12.getCreatorUid().longValue();
    L13:
        if (r7 != com.yy.appbase.account.b.n()) goto L16;
        r0.add(r2);
        r0.add(r1);
    L15:
        r0.add(r3);
    L19:
        return r0;
    L16:
        long r13 = com.yy.appbase.account.b.n();
        r0.add(r2);
        r0.add(r1);
        r0.add(r4);
        if (r5 != r13) goto L19;
    L5:
        if (r11.getCreatorUid() == null) goto L7;
        r7 = r11.getCreatorUid().longValue();
        goto L8
    }

    private void P3(String r2) {
        List<BasePostInfo> r3 = com.yy.hiyo.bbs.bussiness.post.postdetail.data.a.e(r2, this.h);
        if (this.g == null) goto L6;
        this.h.removeAll(r3);
        this.g.notifyDataSetChanged();
        return;
    }

    private r.d Q3(String r3) {
        if (this.m.containsKey(r3) == false) goto L5;
        r.d r4 = this.m.get(r3);
    L6:
        r4.c = 4;
        return r4;
    L5:
        r4 = new r.d();
        goto L6
    }

    private int R3(int r3) {
        int r0 = r3;
    L3:
        if (r0 < 0) goto L10;
        if (this.h.size() <= r0) goto L9;
        if ((this.h.get(r0) instanceof CommentTextPostInfo) == false) goto L9;
        return (r3 - r0) - 1;
    L9:
        r0 = r0 - 1;
        goto L3
    L10:
        return 0;
    }

    private boolean S3() {
        if (this.h.size() <= 1) goto L6;
        return true;
    L6:
        if (this.h.size() != 1) goto L16;
        BasePostInfo r0 = this.h.get(0);
        if ((r0 instanceof CommentLoadingPostInfo) == false) goto L10;
    L14:
        return false;
    L10:
        if ((r0 instanceof CommentNoMorePostInfo) == true) goto L14;
        if ((r0 instanceof CommentErrorPostInfo) == true) goto L14;
        return true;
    L16:
        return false;
    }

    private void T3(int r2) {
        setBackgroundColor(com.yy.base.utils.i.e("#ffffff"));
        if (this.h.size() != 0) goto L8;
        CommentErrorPostInfo r0 = new CommentErrorPostInfo();
        r0.setStatus(r2);
        this.h.add(r0);
        me.drakeet.multitype.f r3 = this.g;
        if (r3 == null) goto L9;
        r3.notifyDataSetChanged();
        return;
    L9:
        return;
    }

    private void V3() {
        View r0 = LayoutInflater.from(getContext()).inflate(R.layout.layout_comment_list_page, this);
        this.j = (RecyclerView) r0.findViewById(R.id.rvList);
        LinearLayoutManager r1 = new LinearLayoutManager(getContext());
        this.j.setLayoutManager(r1);
        this.g = new me.drakeet.multitype.f(this.h);
        d4();
        this.j.setAdapter(this.g);
        SmartRefreshLayout r2 = (SmartRefreshLayout) r0.findViewById(R.id.layoutRefresh);
        this.k = r2;
        r2.L(false);
        this.k.J(true);
        this.k.K(false);
        this.k.R(new i(this));
    }

    private boolean W3() {
        ViewParent r1 = getParent();
    L3:
        if (r1 == null) goto L7;
        if ((r1 instanceof AbstractWindow) == true) goto L7;
        r1 = r1.getParent();
    L7:
        AbstractWindow r2 = null;
        r2 = ((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().k2().g(0);     // Catch: Throwable -> L10
    L12:
        com.yy.base.logger.m.l("PostCommentListPage", "isTopWindowView ${parentView == curTopWindow}", new Object[0]);
        if (r1 != r2) goto L20;
        return true;
    L20:
        return false;
    L10:
        th = move-exception;
        com.yy.base.logger.m.c("PostCommentListPage", "isTopWindowView ERROR", th, new Object[0]);
        goto L12
    }

    private /* synthetic */ void X3(BasePostInfo r2) {
        this.n.a();
        N3(r2);
    }

    private void a4(boolean r1) {
        if (r1 == false) goto L4;
        this.p.t();
        return;
    L4:
        this.p.u();
    }

    private void c4(int r4) {
        if (this.l != null) goto L5;
        this.l = new r.d();
    L5:
        r.d r0 = this.l;
        r0.c = 20;
        com.yy.hiyo.bbs.bussiness.post.postdetail.c r1 = this.d;
        if (r1 == null) goto L11;
        BasePostInfo r2 = this.i;
        if (r2 == null) goto L12;
        r1.pullReply(r0, r2.getPostId(), r4);
        return;
    L12:
        return;
    }

    private void d4() {
        me.drakeet.multitype.f r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.w(CommentTextPostInfo.class, new j(this));
        this.g.w(CommentReplyPostInfo.class, new k(this));
        this.g.w(CommentReplyReplyPostInfo.class, new l(this));
        this.g.w(CommentExpandPostInfo.class, new m(this));
        this.g.w(CommentLoadingPostInfo.class, new n(this));
        this.g.w(CommentNoMorePostInfo.class, new o(this));
        this.g.w(CommentErrorPostInfo.class, new p(this));
        this.g.w(DetailEnterPostInfo.class, new q(this));
        this.g.w(CommentLikePostInfo.class, new a(this));
        this.g.w(QualityCommentTitleInfo.class, new b(this));
        this.g.w(AllCommentsTitleInfo.class, new c(this));
        this.g.w(QualityAndNormalCommentDividerInfo.class, new C1096d(this));
    }

    private void e4(String r3) {
        if (com.yy.base.utils.r.e(r3) == false) goto L16;
        return;
    L16:
        int r4 = com.yy.hiyo.bbs.bussiness.post.postdetail.data.a.a(r3, this.h);     // Catch: Exception -> L13
        if (r4 != (-1)) goto L8;
        return;
    L8:
        if (this.h.size() <= r4) goto L19;
        this.h.remove(r4);     // Catch: Exception -> L13
        me.drakeet.multitype.f r0 = this.g;     // Catch: Exception -> L13
        if (r0 == null) goto L20;
        r0.notifyItemRemoved(r4);     // Catch: Exception -> L13
        return;
    L20:
        return;
    L19:
        return;
    L13:
        e = move-exception;
        com.yy.base.logger.m.d("PostCommentListPage", "removeExpand error: " + Log.getStackTraceString(e), new Object[0]);
    }

    private void f4() {
        ParentRecyclerView r0 = ((ChildRecyclerView) this.j).d();
        if (r0 == null) goto L6;
        r0.removeOnScrollListener(this.t);
        return;
    }

    private void i4() {
        if (this.r != (-1)) goto L5;
        return;
    L5:
        if (this.i != null) goto L7;
        return;
    L7:
        if (S3() == false) goto L12;
        long r0 = SystemClock.elapsedRealtime() - this.r;
        b1.a.w(this.i.getPostId(), this.i.getTagId(), this.i.getActivityId(), this.i, String.valueOf(r0), getPostDetailFrom(), this.i.getToken());
        com.yy.base.logger.m.l("PostCommentListPage", "reportRemainTime remainTime = %s", new Object[]{Long.valueOf(r0)});
        this.r = -1;
        return;
    }

    private void l4() {
        if (this.l != null) goto L5;
        this.l = new r.d();
    L5:
        r.d r0 = this.l;
        r0.c = 20;
        r0.a = 0;
        r0.b = 0;
        r0.d = 0;
    }

    private void n4(int r2) {
        if (this.j == null) goto L9;
        me.drakeet.multitype.f r0 = this.g;
        if (r0 == null) goto L7;
        r0.notifyDataSetChanged();
    L7:
        this.j.getLayoutManager().scrollToPosition(r2);
        return;
    }

    private void o4(BasePostInfo r5) {
        com.yy.hiyo.bbs.bussiness.post.postdetail.a r0 = this.f;
        if (r0 == null) goto L5;
        r0.k7(r5, this.i);
    L5:
        b1.a.i0(1, this.i, r5, this.d.getPostDetaiFrom());
    }

    private void p4(List<? extends BasePostInfo> r6, BasePostInfo r7, int r8, boolean r9) {
        int r0 = r6.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L15;
        BasePostInfo r2 = r6.get(r1);
        if ((r2 instanceof CommentReplyReplyPostInfo) == false) goto L10;
        CommentReplyPostInfo r3 = (CommentReplyReplyPostInfo) r2;
        r3.setCommentId(r7.getPostId());
        int r4 = (r8 + r1) + 1;
        if (this.h.size() < r4) goto L14;
    L13:
        this.h.add(r4, r3);
    L14:
        r1 = r1 + 1;
        goto L3
    L10:
        if ((r2 instanceof CommentReplyPostInfo) == false) goto L14;
        r3 = (CommentReplyPostInfo) r2;
        r3.setCommentId(r7.getPostId());
        r4 = (r8 + r1) + 1;
        if (this.h.size() < r4) goto L14;
    L15:
        CommentExpandPostInfo r5 = new CommentExpandPostInfo();
        r5.setPostId(r7.getPostId());
        r5.setReplyCnt(Long.valueOf(r7.getReplyCnt().longValue() - ((long) r6.size())));
        r5.hasShowAll = r9;
        if (r9 == false) goto L19;
        this.m.remove(r7.getPostId());
    L19:
        if (this.h.size() < ((r6.size() + r8) + 1)) goto L21;
        this.h.add((r6.size() + r8) + 1, r5);
    L21:
        me.drakeet.multitype.f r10 = this.g;
        if (r10 == null) goto L25;
        r10.notifyDataSetChanged();
    L25:
        if (this.j != null) goto L27;
        return;
    L27:
        if (this.h.size() < ((r6.size() + r8) + 1)) goto L36;
        this.j.getLayoutManager().scrollToPosition((r8 + r6.size()) + 1);
        return;
    }

    public static /* synthetic */ void r3(d r0, BasePostInfo r1) {
        r0.X3(r1);
    }

    static /* synthetic */ void s3(d r0, int r1) {
        r0.c4(r1);
    }

    static /* synthetic */ BasePostInfo t3(d r0) {
        return r0.i;
    }

    static /* synthetic */ Map u3(d r0) {
        return r0.m;
    }

    static /* synthetic */ void v3(d r0, List r1, BasePostInfo r2, int r3, boolean r4) {
        r0.p4(r1, r2, r3, r4);
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h w3(d r0) {
        return r0.n;
    }

    static /* synthetic */ com.yy.appbase.common.helper.f y3(d r0) {
        return r0.p;
    }

    static /* synthetic */ void z3(d r0, BasePostInfo r1) {
        r0.o4(r1);
    }

    @Override // com.yy.appbase.common.helper.c
    public void E3(int r11, @NotNull com.yy.appbase.common.helper.i r12) {
        if (r11 >= this.h.size()) goto L12;
        BasePostInfo r13 = this.h.get(r11);
        if ((r13 instanceof CommonPostItemInfo) == true) goto L7;
        return;
    L7:
        BasePostInfo r0 = this.i;
        if (r0 == null) goto L10;
        String r4 = r0.getPostId();
        b1.a.v(getPostDetailFrom(), r13.getPostId(), r4, this.i.getTagId(), this.i.getActivityId(), this.i, r13.isQualityComment(), this.i.getToken());
    L10:
        com.yy.base.logger.m.l("PostCommentListPage", "onItemShow pos = " + r11, new Object[0]);
        return;
    }

    public void K0(UserInfoKS r5, p0 r6, BasePostInfo r7) {
    L11:
        e = move-exception;
        com.yy.base.logger.m.d("PostCommentListPage", "reply error: " + Log.getStackTraceString(e), new Object[0]);
    L13:
        r7.setCreatorAvatar(r5.avatar);
        r7.setCreatorNick(r5.nick);
        r7.setCreatorUid(Long.valueOf(r5.uid));
        r7.setCreatorBirthday(r5.birthday);
        r7.setCreatorSex(Integer.valueOf(r5.sex));
        ToastUtils.l(getContext(), R.string.tips_reply_success);
        if (r7.getPostType().intValue() != 2) goto L31;
        if (this.o == true) goto L18;
        this.h.add(0, r7);
        n4(0);
    L21:
        BasePostInfo r8 = this.i;
        if (r8 != null) goto L24;
        return;
    L24:
        if (r8.getReplyCnt() != null) goto L26;
        return;
    L26:
        if (this.i.getPostId() == null) goto L55;
        BasePostInfo r9 = this.i;
        r9.setReplyCnt(Long.valueOf(r9.getReplyCnt().longValue() + 1));
        com.yy.hiyo.bbs.bussiness.post.postdetail.c r10 = this.d;
        if (r10 == null) goto L56;
        r10.commentChanged(this.i.getPostId(), this.i.getReplyCnt().longValue());
        return;
    L56:
        return;
    L55:
        return;
    L18:
        if (this.h.size() < 1) goto L21;
        this.h.add(1, r7);
        n4(1);
        goto L21
    L31:
        if (r7.getPostType().intValue() != 4) goto L44;
        CommentReplyReplyPostInfo r11 = (CommentReplyReplyPostInfo) r7;
        r11.setCommentId(r6.a());
        int r12 = com.yy.hiyo.bbs.bussiness.post.postdetail.data.a.c(r11, this.h);
        if (r12 == (-1)) goto L58;
        if (r12 != 0) goto L41;
        if (this.o == false) goto L41;
        if (this.h.size() <= 1) goto L59;
        this.h.add(2, r11);
        n4(2);
        return;
    L59:
        return;
    L41:
        if (this.h.size() < r12) goto L61;
        int r13 = r12 + 1;
        this.h.add(r13, r11);
        n4(r13);
        return;
    L61:
        return;
    L58:
        return;
    L44:
        if (r7.getPostType().intValue() != 3) goto L63;
        CommentReplyPostInfo r14 = (CommentReplyPostInfo) r7;
        r14.setCommentId(r6.a());
        int r15 = com.yy.hiyo.bbs.bussiness.post.postdetail.data.a.b(r7, this.h);
        if (r15 != (-1)) goto L48;
        return;
    L48:
        if (this.h.size() < r15) goto L65;
        int r16 = r15 + 1;
        this.h.add(r16, r14);
        n4(r16);
        return;
    L65:
        return;
    L63:
        return;
    L4:
        if (this.h.size() <= 0) goto L13;
        if ((this.h.get(0) instanceof CommentErrorPostInfo) == false) goto L13;
        setBackgroundColor(com.yy.base.utils.i.e("#eeeeee"));     // Catch: Exception -> L11
        this.h.remove(0);     // Catch: Exception -> L11
        me.drakeet.multitype.f r1 = this.g;     // Catch: Exception -> L11
        if (r1 == null) goto L13;
        r1.notifyItemRemoved(0);     // Catch: Exception -> L11
        goto L13
    }

    public void Y3(String r3, long r4) {
        int r5 = com.yy.hiyo.bbs.bussiness.post.postdetail.data.a.d(r3, this.h);
        if (r5 >= 0) goto L5;
        return;
    L5:
        if (this.h.size() <= r5) goto L11;
        BasePostInfo r0 = this.h.get(r5);
        r0.setLiked(!r0.getLiked());
        r0.setLikeCnt(Long.valueOf(r4));
        this.h.set(r5, r0);
        me.drakeet.multitype.f r6 = this.g;
        if (r6 == null) goto L12;
        r6.notifyItemChanged(r5);
        return;
    L12:
        return;
    }

    public void d(String r7) {
        int r1 = com.yy.hiyo.bbs.bussiness.post.postdetail.data.a.d(r7, this.h);
        if (r1 >= 0) goto L5;
        return;
    L5:
        if (r1 >= this.h.size()) goto L58;
        BasePostInfo r2 = null;
        BasePostInfo r4 = this.h.remove(r1);     // Catch: Exception -> L15
        me.drakeet.multitype.f r3 = this.g;     // Catch: Exception -> L13
        if (r3 == null) goto L17;
        r3.notifyItemRemoved(r1);     // Catch: Exception -> L13
    L17:
        if (r4 != null) goto L19;
        return;
    L19:
        if (r4.getPostType() != null) goto L22;
        return;
    L22:
        if (r4.getPostType().intValue() != 3) goto L24;
    L44:
        e4(((CommentReplyPostInfo) r4).getCommentId());
        return;
    L24:
        if (r4.getPostType().intValue() == 4) goto L44;
        if (r4.getPostType().intValue() != 2) goto L54;
        P3(r7);
        e4(r7);
        BasePostInfo r8 = this.i;
        if (r8 == null) goto L46;
        r8.setReplyCnt(Long.valueOf(r8.getReplyCnt().longValue() - 1));
        com.yy.hiyo.bbs.bussiness.post.postdetail.c r9 = this.d;
        if (r9 == null) goto L46;
        r9.commentChanged(this.i.getPostId(), this.i.getReplyCnt().longValue());
    L46:
    L42:
        e = move-exception;
        com.yy.base.logger.m.d("PostCommentListPage", "delete 2 error: " + Log.getStackTraceString(e), new Object[0]);
        return;
    L34:
        if (this.h.size() != 1) goto L40;
        if ((this.h.get(0) instanceof CommentNoMorePostInfo) == false) goto L40;
        this.h.remove(0);     // Catch: Exception -> L42
    L38:
        T3(0);     // Catch: Exception -> L42
        return;
    L40:
        if (this.h.size() == 0) goto L38;
        return;
    L54:
        return;
    L13:
        e = e;
        r2 = r4;
    L16:
        com.yy.base.logger.m.d("PostCommentListPage", "delete error: " + Log.getStackTraceString(e), new Object[0]);
        r4 = r2;
    L15:
        e = e;
        goto L16
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.b
    public int getDefaultImageIndex() {
        return 0;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.b
    public void getFullText(@NonNull String r2, com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.a r3) {
        com.yy.hiyo.bbs.bussiness.post.postdetail.c r0 = this.d;
        if (r0 == null) goto L6;
        r0.getFullText(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.b
    public int getPostDetailFrom() {
        com.yy.hiyo.bbs.bussiness.post.postdetail.c r0 = this.d;
        if (r0 != null) goto L5;
        return -1;
    L5:
        return r0.getPostDetaiFrom();
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.base.a
    @Nullable
    public RecyclerView getRecyclerView() {
        return this.j;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.base.a
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void j4() {
        l4();
        c4(1);
    }

    @Override // com.yy.framework.core.t
    public void notify(y r3) {
        if (r3.a == com.yy.framework.core.e.e) goto L5;
        return;
    L5:
        if (this.q == true) goto L7;
        return;
    L7:
        if ((r3.b instanceof Boolean) == true) goto L9;
        return;
    L9:
        if (W3() == false) goto L15;
        a4(((Boolean) r3.b).booleanValue());
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r = SystemClock.elapsedRealtime();
        this.p.t();
        z.i().p(com.yy.framework.core.e.e, this);
        L3();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.p.u();
        z.i().t(com.yy.framework.core.e.e, this);
        f4();
        i4();
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.base.a
    public void onPageHide() {
        this.q = false;
        this.p.u();
        com.yy.base.logger.m.l("PostCommentListPage", "onPageHide", new Object[0]);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.base.a
    public void onPageShow() {
        if (isAttachToWindow() == false) goto L6;
        this.q = true;
        this.p.t();
        com.yy.base.logger.m.l("PostCommentListPage", "onPageShow", new Object[0]);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.b
    public void postDeleted(@NotNull String r2) {
        com.yy.hiyo.bbs.bussiness.post.postdetail.c r0 = this.d;
        if (r0 == null) goto L6;
        r0.postDeleted(r2);
        return;
    }

    public void setFromNotice(boolean r1) {
        this.o = r1;
    }

    public void setLocalData(List<BasePostInfo> r2) {
        l4();
        this.h.clear();
        if (r2 != null) goto L5;
    L7:
        T3(0);
        return;
    L5:
        if (r2.size() <= 0) goto L7;
        this.s = true;
        this.h.addAll(r2);
        this.g.notifyDataSetChanged();
    }

    public void setMainPostInfo(BasePostInfo r1) {
        this.i = r1;
    }

    public void t4(List<? extends BasePostInfo> r6, BasePostInfo r7, String r8) {
        Iterator<? extends BasePostInfo> r0 = r6.iterator();
    L4:
        if (r0.hasNext() == false) goto L13;
        BasePostInfo r1 = r0.next();
        if ((r1 instanceof CommentReplyReplyPostInfo) == true) goto L7;
        if ((r1 instanceof CommentReplyPostInfo) == false) goto L4;
        CommentReplyPostInfo r2 = (CommentReplyPostInfo) r1;
    L8:
        r2.setCommentId(r8);
        this.h.add(r2);
        goto L4
    L7:
        r2 = (CommentReplyReplyPostInfo) r1;
        goto L8
    L13:
        if (r6.size() >= r7.getReplyCnt().longValue()) goto L22;
        CommentExpandPostInfo r3 = new CommentExpandPostInfo();
        r3.setPostId(r8);
        r3.setReplyCnt(Long.valueOf(r7.getReplyCnt().longValue() - ((long) r6.size())));
        this.h.add(r3);
        return;
    }

    public void u4() {
        SmartRefreshLayout r0 = this.k;
        if (r0 == null) goto L5;
        r0.r();
    L5:
        r.d r1 = this.l;
        if (r1 != null) goto L8;
    L10:
        T3(1);
        return;
    L8:
        if (r1.b != 0) goto L10;
        this.h.clear();
        goto L10
    }

    public void v4(String r10, r.d r11, List<? extends BasePostInfo> r12) {
        r.d r0 = this.l;
        if (r0 == null) goto L73;
        if (r11 == null) goto L78;
        boolean r1 = this.s;
        if (r1 == false) goto L10;
        com.yy.base.logger.m.d("PostCommentListPage", "viewReplySuccess isLocal: %b, postId: %s", new Object[]{Boolean.valueOf(r1), r10});
        return;
    L10:
        long r5 = r11.b;
        if (r5 == r0.b) goto L13;
    L15:
        SmartRefreshLayout r13 = this.k;
        if (r13 == null) goto L19;
        r13.r();
    L19:
        if (this.l.b != 0) goto L21;
        this.h.clear();
    L21:
        r.d r14 = this.l;
        r14.a = r11.a;
        r14.b = r11.b;
        r14.d = r11.d;
        if (r12 != null) goto L24;
    L62:
        T3(0);
        return;
    L24:
        if (r12.size() <= 0) goto L62;
        setBackgroundColor(com.yy.base.utils.i.e("#eeeeee"));
        int r15 = -1;
        Iterator<? extends BasePostInfo> r16 = r12.iterator();
    L27:
        if (r16.hasNext() == false) goto L41;
        BasePostInfo r2 = r16.next();
        if (r2 == null) goto L27;
        if ((r2 instanceof CommentTextPostInfo) == false) goto L27;
        CommentTextPostInfo r3 = (CommentTextPostInfo) r2;
        this.h.add(r3);
        ArrayList<BasePostInfo> r6 = r2.getReplys();
        if (r6 == null) goto L39;
        if (r6.size() <= 0) goto L39;
        t4(r6, r2, r3.getPostId());
    L39:
        if (r3.isQualityComment() == false) goto L27;
        r15 = this.h.size() - 1;
        goto L27
    L41:
        if (r15 < 0) goto L45;
        this.h.add(0, new QualityCommentTitleInfo());
        int r17 = r15 + 1;
        if (r17 >= (this.h.size() - 1)) goto L45;
        this.h.add(r17 + 1, new QualityAndNormalCommentDividerInfo());
        this.h.add(r17 + 2, new AllCommentsTitleInfo());
    L45:
        me.drakeet.multitype.f r18 = this.g;
        if (r18 == null) goto L48;
        r18.notifyDataSetChanged();
    L48:
        long r4 = r11.b;
        long r19 = r11.d;
        SmartRefreshLayout r110 = this.k;
        if (r4 != r19) goto L60;
        if (r110 == null) goto L53;
        r110.K(false);
    L53:
        if (this.h.size() <= 0) goto L57;
        List<BasePostInfo> r111 = this.h;
        if ((r111.get(r111.size() - 1) instanceof CommentNoMorePostInfo) == false) goto L57;
        return;
    L57:
        this.h.add(new CommentNoMorePostInfo());
        me.drakeet.multitype.f r112 = this.g;
        if (r112 == null) goto L74;
        r112.notifyDataSetChanged();
        return;
    L74:
        return;
    L60:
        if (r110 == null) goto L76;
        r110.K(true);
        return;
    L76:
        return;
    L13:
        if (r5 == 0) goto L15;
        return;
    L78:
        return;
    }
}
