package com.yy.hiyo.bbs.bussiness.common;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.ColorRes;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.common.event.CommonEventHandlerProvider;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.bbs.a1;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.ChannelPostInfo;
import com.yy.hiyo.bbs.base.bean.DiscoverUserSource;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.m0;
import com.yy.hiyo.bbs.base.bean.p0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommonPostItemInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.UnknowPostInfo;
import com.yy.hiyo.bbs.base.bean.t0;
import com.yy.hiyo.bbs.bussiness.tag.bean.ChannelsModuleBean;
import com.yy.hiyo.bbs.bussiness.tag.vh.ARGameModuleVH;
import com.yy.hiyo.bbs.bussiness.tag.vh.BbsFollowTabDiscoverPeopleModuleVH;
import com.yy.hiyo.bbs.bussiness.tag.vh.BbsRecommendLiveModuleVH;
import com.yy.hiyo.bbs.bussiness.tag.vh.TagModuleVH;
import com.yy.hiyo.bbs.bussiness.tag.vh.a3;
import com.yy.hiyo.bbs.bussiness.tag.vh.c3;
import com.yy.hiyo.bbs.bussiness.tag.vh.e2;
import com.yy.hiyo.bbs.bussiness.tag.vh.f1;
import com.yy.hiyo.bbs.bussiness.tag.vh.h1;
import com.yy.hiyo.bbs.bussiness.tag.vh.m2;
import com.yy.hiyo.bbs.bussiness.tag.vh.n3;
import com.yy.hiyo.bbs.bussiness.tag.vh.q3;
import com.yy.hiyo.bbs.bussiness.tag.vh.y1;
import com.yy.hiyo.bbs.bussiness.tag.vh.z3;
import com.yy.hiyo.bbs.databinding.n0;
import com.yy.hiyo.bbs.widget.NoDataViewWithPostBtn;
import com.yy.hiyo.bbs.widget.ticker.DoubleClickGuideAnimView;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.j1;
import com.yy.webservice.WebEnvSettings;
import com.yy.weight.YYPlaceHolderView;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import net.ihago.bbs.srv.mgr.ECode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class CommonPostListView extends YYLinearLayout implements com.yy.appbase.common.event.d, com.yy.framework.core.t, com.yy.appbase.common.helper.c, com.yy.appbase.common.helper.d, com.yy.appbase.common.helper.e {

    @NotNull
    public static final a P = null;

    @NotNull
    private static String Q;

    @NotNull
    private static final kotlin.j<Field> R = null;

    @NotNull
    private final PostListPreloadHelper A;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.e B;
    private boolean C;

    @NotNull
    private String D;

    @NotNull
    private final Runnable E;

    @NotNull
    private final kotlin.j F;

    @NotNull
    private final kotlin.j G;
    private int H;

    @Nullable
    private d I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @Nullable
    private c f908J;

    @Nullable
    private ChannelPostInfo K;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.operatordata.a.InterfaceC1089a L;

    @Nullable
    private b0 M;
    private boolean N;

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.post.postitem.g O;

    @NotNull
    private final n0 a;

    @NotNull
    private final kotlin.j b;
    private com.yy.hiyo.bbs.bussiness.post.postdetail.t c;
    private LinearLayoutManager d;

    @NotNull
    private final List<com.yy.hiyo.bbs.base.bean.e0> f;

    @NotNull
    private final me.drakeet.multitype.f g;

    @NotNull
    private final com.yy.appbase.common.helper.f h;

    @NotNull
    private final e0 i;

    @Nullable
    private com.yy.hiyo.bbs.base.callback.q j;

    @Nullable
    private com.yy.appbase.common.event.c k;
    private int l;
    private int m;

    @Nullable
    private String n;

    @Nullable
    private Boolean o;

    @NotNull
    private String p;
    private boolean q;

    @Nullable
    private View r;
    private boolean s;
    private long t;
    private boolean u;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.post.postitem.a v;
    private boolean w;

    @Nullable
    private BasePostInfo x;
    private final int y;

    @NotNull
    private final kotlin.j z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements c {
        private final int a;
        private final int b;

        public b(int r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.bbs.bussiness.common.CommonPostListView.c
        public void a(int r19, @NotNull com.yy.hiyo.bbs.base.bean.e0 r20, @NotNull com.yy.appbase.common.helper.i r21) {
            Intrinsics.checkNotNullParameter(r20, "itemData");
            Intrinsics.checkNotNullParameter(r21, "visibleInfo");
            if ((r20 instanceof BasePostInfo) == false) goto L47;
            BasePostInfo r2 = (BasePostInfo) r20;
            if (r2.getPostId() == null) goto L47;
            Long r5 = r2.getCreatorUid();
            long r6 = com.yy.appbase.account.b.n();
            if (r5 != null) goto L10;
        L11:
            String r7 = r2.getPostId();
            if (r7 == null) goto L18;
            com.yy.appbase.service.c0 r8 = ServiceManagerProxy.d();
            if (r8 == null) goto L18;
            com.yy.hiyo.bbs.base.service.h r9 = (com.yy.hiyo.bbs.base.service.h) r8.U(com.yy.hiyo.bbs.base.service.h.class);
            if (r9 == null) goto L18;
            r9.DM(kotlin.collections.r.e(r7));
        L18:
            b1 r15 = b1.a;
            int r10 = this.a;
            String r11 = String.valueOf(r19 + 1);
            String r12 = String.valueOf(r21.a());
            String r13 = String.valueOf(r21.b());
            List<BasePostInfo> r3 = r2.getQualityComments();
            if (r3 == null) goto L23;
            BasePostInfo r4 = (BasePostInfo) kotlin.collections.r.k0(r3, 0);
            if (r4 == null) goto L23;
            String r14 = r4.getPostId();
        L24:
            if (r14 != null) goto L26;
            r14 = "";
        L26:
            b1.n0(r15, r2, r10, r11, r12, r13, null, null, this.b, r14, 96, null);
            ArrayList<TagBean> r16 = r2.getMTags();
            if (r16 == null) goto L34;
            TagBean r17 = (TagBean) kotlin.collections.r.k0(r16, 0);
            if (r17 == null) goto L34;
            String r18 = r17.getMId();
            if (r18 == null) goto L34;
            String r22 = r18;
        L35:
            String r23 = r2.getPostId();
            if (r23 != null) goto L38;
            String r24 = "";
        L39:
            String r25 = r2.getToken();
            if (r25 != null) goto L42;
            String r110 = "";
        L43:
            r15.h1(r22, r24, "1", r110, this.a, this.b);
            if (com.yy.hiyo.bbs.base.bean.sectioninfo.o.a(r2) == null) goto L47;
            r15.e0(r2);
            goto L47
        L42:
            r110 = r25;
            goto L43
        L38:
            r24 = r23;
        L34:
            r22 = "";
        L23:
            r14 = null;
            goto L24
        L10:
            if (r5.longValue() == r6) goto L18;
        L47:
            if ((r20 instanceof com.yy.hiyo.bbs.base.bean.i) == false) goto L50;
            b1.a.L(((com.yy.hiyo.bbs.base.bean.i) r20).a());
        L50:
            if ((r20 instanceof com.yy.hiyo.bbs.base.bean.q) == false) goto L53;
            b1.a.K(((com.yy.hiyo.bbs.base.bean.q) r20).a());
        L53:
            if ((r20 instanceof com.yy.hiyo.bbs.base.bean.r) == false) goto L56;
            b1.a.M(((com.yy.hiyo.bbs.base.bean.r) r20).a());
        L56:
            if ((r20 instanceof com.yy.hiyo.bbs.base.bean.s) == false) goto L59;
            b1.a.N(((com.yy.hiyo.bbs.base.bean.s) r20).a());
        L59:
            if ((r20 instanceof com.yy.hiyo.bbs.bussiness.tag.bean.b) == false) goto L62;
            b1.a.O("");
        L62:
            if ((r20 instanceof com.yy.hiyo.bbs.base.bean.h) == false) goto L65;
            b1.a.N0();
        L65:
            if ((r20 instanceof com.yy.hiyo.bbs.bussiness.tag.bean.g) == false) goto L68;
            b1.a.b0();
        L68:
            if ((r20 instanceof com.yy.hiyo.bbs.base.bean.f) == false) goto L71;
            b1.a.F();
            return;
        }
    }

    public interface c {
        void a(int r1, @NotNull com.yy.hiyo.bbs.base.bean.e0 r2, @NotNull com.yy.appbase.common.helper.i r3);
    }

    public interface d {
        boolean a();
    }

    public static final class e extends RecyclerView.q {
        final /* synthetic */ Ref$IntRef a;
        final /* synthetic */ CommonPostListView b;

        e(Ref$IntRef r1, CommonPostListView r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void d(CommonPostListView r0) {
            e(r0);
        }

        private static final void e(CommonPostListView r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            com.yy.hiyo.bbs.base.callback.q r2 = CommonPostListView.U(r1);
            if (r2 == null) goto L6;
            r2.h();
            return;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r7, int r8) {
            Intrinsics.checkNotNullParameter(r7, "recyclerView");
            super.onScrollStateChanged(r7, r8);
            int r9 = this.a.element;
            final CommonPostListView r0 = this.b;
            if (r8 == 0) goto L5;
            return;
        L5:
            if (CommonPostListView.c0(r0) != 2) goto L7;
        L14:
            LinearLayoutManager r10 = CommonPostListView.Y(r0);
            LinearLayoutManager r1 = null;
            if (r10 != null) goto L17;
            Intrinsics.x("layoutManager");
            r10 = null;
        L17:
            int r11 = r10.findLastVisibleItemPosition();
            LinearLayoutManager r4 = CommonPostListView.Y(r0);
            if (r4 != null) goto L20;
            Intrinsics.x("layoutManager");
        L21:
            int r2 = r1.getItemCount();
            if ((r2 - r11) > r9) goto L36;
            SmartRefreshLayout r12 = CommonPostListView.T(r0).c;
            boolean r3 = true;
            if (r12 != null) goto L26;
        L28:
            r3 = false;
        L29:
            String r13 = r0.getTAG();
            if (r3 == false) goto L32;
            com.yy.base.logger.m.l(r13, "data preload begin " + r11 + ' ' + r2, new Object[0]);
            com.yy.base.taskexecutor.u.q(new o(r0));
            return;
        L32:
            com.yy.base.logger.m.l(r13, "data preload no need has finished", new Object[0]);
            return;
        L26:
            if (r12.f() != true) goto L28;
        L36:
            return;
        L20:
            r1 = r4;
            goto L21
        L7:
            if (CommonPostListView.c0(r0) == 32) goto L14;
            if (CommonPostListView.c0(r0) == 8) goto L14;
            if (CommonPostListView.c0(r0) == 3) goto L14;
            if (CommonPostListView.c0(r0) == 19) goto L14;
        }
    }

    public static final class f extends RecyclerView.q {
        final /* synthetic */ CommonPostListView a;

        f(CommonPostListView r1) {
            this.a = r1;
        }

        public static /* synthetic */ void d(CommonPostListView r0, int r1) {
            e(r0, r1);
        }

        private static final void e(CommonPostListView r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            CommonPostListView.b0(r1).e(r2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            super.onScrollStateChanged(r2, r3);
            if (r3 != 0) goto L9;
            LinearLayoutManager r4 = CommonPostListView.Y(this.a);
            if (r4 != null) goto L7;
            Intrinsics.x("layoutManager");
            r4 = null;
        L7:
            final int r5 = r4.findLastVisibleItemPosition();
            final CommonPostListView r6 = this.a;
            com.yy.base.taskexecutor.u.q(new p(r6, r5));
            return;
        }
    }

    public static final class g implements com.yy.hiyo.bbs.bussiness.operatordata.a.InterfaceC1089a {
        final /* synthetic */ CommonPostListView a;

        g(CommonPostListView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.operatordata.a.InterfaceC1089a
        public void a() {
            ToastUtils.l(this.a.getContext(), R.string.toast_delete_failed);
        }

        @Override // com.yy.hiyo.bbs.bussiness.operatordata.a.InterfaceC1089a
        public void b(@Nullable Integer r2) {
            CommonPostListView.T(this.a).c.p();
            ToastUtils.l(this.a.getContext(), R.string.toast_delete_success);
        }
    }

    public static final class h implements com.yy.hiyo.bbs.base.callback.r {
        final /* synthetic */ CommonPostListView a;

        h(CommonPostListView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.r
        public void a(@NotNull p0 r14, @Nullable BasePostInfo r15) {
            Intrinsics.checkNotNullParameter(r14, "replyData");
            if (r15 != null) goto L5;
            return;
        L5:
            Iterator r16 = CommonPostListView.V(this.a).iterator();
        L7:
            if (r16.hasNext() == false) goto L64;
            com.yy.hiyo.bbs.base.bean.e0 r0 = (com.yy.hiyo.bbs.base.bean.e0) r16.next();
            if ((r0 instanceof BasePostInfo) == false) goto L7;
            BasePostInfo r1 = (BasePostInfo) r0;
            if (Intrinsics.c(r1.getPostId(), r15.getParentId()) == false) goto L7;
            if (r1.getReplys() == null) goto L37;
            ArrayList<BasePostInfo> r2 = r1.getReplys();
            Intrinsics.e(r2);
            if (r2.size() < 2) goto L37;
            int r3 = 0;
            ArrayList<BasePostInfo> r4 = r1.getReplys();
            if (r4 == null) goto L7;
            Iterator<BasePostInfo> r17 = r4.iterator();
            long r7 = 0;
        L22:
            if (r17.hasNext() == false) goto L33;
            BasePostInfo r9 = r17.next();
            if (r7 != 0) goto L29;
            if (r9.getCreateTime() == null) goto L29;
        L27:
            Long r5 = r9.getCreateTime();
            Intrinsics.e(r5);
            r7 = r5.longValue();
            r3 = r4.indexOf(r9);
        L29:
            if (r9.getCreateTime() == null) goto L22;
            Long r10 = r9.getCreateTime();
            Intrinsics.e(r10);
            if (r7 <= r10.longValue()) goto L22;
        L33:
            r4.set(r3, r15);
            r1.setReplys(r4);
            if (r1.getReplyCnt() == null) goto L36;
            Long r18 = r1.getReplyCnt();
            Intrinsics.e(r18);
            long r19 = Long.valueOf(r18.longValue() + 1);
        L44:
            r1.setReplyCnt(r19);
            CommonPostListView.V(this.a).set(CommonPostListView.V(this.a).indexOf(r1), r1);
            CommonPostListView.P(this.a).notifyItemChanged(CommonPostListView.V(this.a).indexOf(r1));
            return;
        L36:
            r19 = 1L;
        L37:
            ArrayList<BasePostInfo> r110 = r1.getReplys();
            if (r110 == null) goto L41;
            r110.add(r15);
        L41:
            if (r1.getReplyCnt() == null) goto L43;
            Long r111 = r1.getReplyCnt();
            Intrinsics.e(r111);
            r19 = Long.valueOf(r111.longValue() + 1);
            goto L44
        L43:
            r19 = 1L;
            goto L44
        }

        @Override // com.yy.hiyo.bbs.base.callback.r
        public void b(@NotNull p0 r7, @Nullable String r8, int r9) {
            Intrinsics.checkNotNullParameter(r7, "replyData");
            com.yy.base.logger.m.l(this.a.getTAG(), "sendReply post fail, code:%s, reason:%s, postType:%s", new Object[]{Integer.valueOf(r9), r8, Integer.valueOf(r7.d())});
            if (r9 != ECode.E_CODE_PARENT_NOT_EXIST.getValue()) goto L14;
            if (r7.d() != 2) goto L8;
            Context r10 = this.a.getContext();
            int r11 = R.string.tips_post_deleted;
        L16:
            ToastUtils.l(r10, r11);
            return;
        L8:
            if (r7.d() != 3) goto L11;
            r10 = this.a.getContext();
            r11 = R.string.tips_comment_deleted;
            goto L16
        L11:
            if (r7.d() != 4) goto L24;
            r10 = this.a.getContext();
            r11 = R.string.tips_reply_deleted;
            goto L16
        L24:
            return;
        L14:
            if (r9 != ECode.E_CODE_SENSITIVE.getValue()) goto L18;
            r10 = this.a.getContext();
            r11 = R.string.tips_reply_error_new;
            goto L16
        L18:
            if (r9 == ECode.E_CODE_BLACK_LIST.getValue()) goto L20;
            r10 = this.a.getContext();
            r11 = R.string.tips_reply_fail;
            goto L16
        L20:
            if (TextUtils.isEmpty(r8) == false) goto L22;
            r8 = x0.k(R.string.tips_reply_post_fail_by_black);
        L22:
            CommonPostListView.X(this.a).x(com.yy.appbase.ui.dialog.l.c().k(true).l(true).m(x0.k(R.string.btn_ok)).p(r8).j());
        }
    }

    public static final class i implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ CommonPostListView a;

        i(CommonPostListView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            com.yy.appbase.ui.dialog.g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            com.yy.appbase.ui.dialog.g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            CommonPostListView.f0(this.a).resume();
        }
    }

    static {
        P = new a(null);
        Q = "";
        R = kotlin.k.b(CommonPostListView$Companion$viewPagerLayoutPositionField$1.INSTANCE);
    }

    public CommonPostListView(@NotNull Context r7) {
        Intrinsics.checkNotNullParameter(r7, "context");
        super(r7);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r1 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        n0 r9 = n0.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…ListViewBinding::inflate)");
        this.a = r9;
        this.b = kotlin.k.b(new CommonPostListView$dialogLinkManager$2(this));
        ArrayList r0 = new ArrayList();
        this.f = r0;
        this.g = new me.drakeet.multitype.f(r0);
        this.h = new com.yy.appbase.common.helper.f(0, 1, null);
        this.l = -1;
        this.o = Boolean.FALSE;
        this.p = "";
        this.y = 5;
        this.z = kotlin.k.b(new CommonPostListView$thisEventHandlerProvider$2(this));
        this.A = new PostListPreloadHelper(r0);
        this.C = true;
        this.D = "CommonPostListView-" + hashCode();
        this.E = new com.yy.hiyo.bbs.bussiness.common.f(this);
        this.F = kotlin.k.b(new CommonPostListView$postListLoader$2(this));
        this.G = kotlin.k.b(new CommonPostListView$postDetailExitCallback$2(this));
        this.H = -1;
        this.O = new com.yy.hiyo.bbs.bussiness.post.postitem.g();
        setClipChildren(false);
        setClipToPadding(false);
        setOrientation(1);
        this.d = new LinearLayoutManager(getContext(), 1, false);
        r9.c.T(new com.yy.hiyo.bbs.bussiness.common.g(this));
        r9.c.R(new com.yy.hiyo.bbs.bussiness.common.h(this));
        r9.b.setRequestCallback(new com.yy.hiyo.bbs.bussiness.common.i(this));
        r9.b.setNoDataCallback(new j(this));
        B0();
        y0();
        PostRecyclerView r10 = r9.f;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.rvList");
        this.i = new e0(r10);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r11 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r9 = n0.b(r11, this);
        goto L7
    }

    public CommonPostListView(@NotNull Context r6, @Nullable AttributeSet r7) {
        Intrinsics.checkNotNullParameter(r6, "context");
        super(r6, r7);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        n0 r10 = n0.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Lay…ListViewBinding::inflate)");
        this.a = r10;
        this.b = kotlin.k.b(new CommonPostListView$dialogLinkManager$2(this));
        ArrayList r11 = new ArrayList();
        this.f = r11;
        this.g = new me.drakeet.multitype.f(r11);
        this.h = new com.yy.appbase.common.helper.f(0, 1, null);
        this.l = -1;
        this.o = Boolean.FALSE;
        this.p = "";
        this.y = 5;
        this.z = kotlin.k.b(new CommonPostListView$thisEventHandlerProvider$2(this));
        this.A = new PostListPreloadHelper(r11);
        this.C = true;
        this.D = "CommonPostListView-" + hashCode();
        this.E = new com.yy.hiyo.bbs.bussiness.common.f(this);
        this.F = kotlin.k.b(new CommonPostListView$postListLoader$2(this));
        this.G = kotlin.k.b(new CommonPostListView$postDetailExitCallback$2(this));
        this.H = -1;
        this.O = new com.yy.hiyo.bbs.bussiness.post.postitem.g();
        setClipChildren(false);
        setClipToPadding(false);
        setOrientation(1);
        this.d = new LinearLayoutManager(getContext(), 1, false);
        r10.c.T(new com.yy.hiyo.bbs.bussiness.common.g(this));
        r10.c.R(new com.yy.hiyo.bbs.bussiness.common.h(this));
        r10.b.setRequestCallback(new com.yy.hiyo.bbs.bussiness.common.i(this));
        r10.b.setNoDataCallback(new j(this));
        B0();
        y0();
        PostRecyclerView r12 = r10.f;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.rvList");
        this.i = new e0(r12);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r13 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r10 = n0.b(r13, this);
        goto L7
    }

    public CommonPostListView(@NotNull Context r5, @Nullable AttributeSet r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5, r6, r7);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        n0 r10 = n0.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Lay…ListViewBinding::inflate)");
        this.a = r10;
        this.b = kotlin.k.b(new CommonPostListView$dialogLinkManager$2(this));
        ArrayList r11 = new ArrayList();
        this.f = r11;
        this.g = new me.drakeet.multitype.f(r11);
        this.h = new com.yy.appbase.common.helper.f(0, 1, null);
        this.l = -1;
        this.o = Boolean.FALSE;
        this.p = "";
        this.y = 5;
        this.z = kotlin.k.b(new CommonPostListView$thisEventHandlerProvider$2(this));
        this.A = new PostListPreloadHelper(r11);
        this.C = true;
        this.D = "CommonPostListView-" + hashCode();
        this.E = new com.yy.hiyo.bbs.bussiness.common.f(this);
        this.F = kotlin.k.b(new CommonPostListView$postListLoader$2(this));
        this.G = kotlin.k.b(new CommonPostListView$postDetailExitCallback$2(this));
        this.H = -1;
        this.O = new com.yy.hiyo.bbs.bussiness.post.postitem.g();
        setClipChildren(false);
        setClipToPadding(false);
        setOrientation(1);
        this.d = new LinearLayoutManager(getContext(), 1, false);
        r10.c.T(new com.yy.hiyo.bbs.bussiness.common.g(this));
        r10.c.R(new com.yy.hiyo.bbs.bussiness.common.h(this));
        r10.b.setRequestCallback(new com.yy.hiyo.bbs.bussiness.common.i(this));
        r10.b.setNoDataCallback(new j(this));
        B0();
        y0();
        PostRecyclerView r12 = r10.f;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.rvList");
        this.i = new e0(r12);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r13 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r10 = n0.b(r13, this);
        goto L7
    }

    public static /* synthetic */ void A(CommonPostListView r0, int r1, List r2) {
        y1(r0, r1, r2);
    }

    private static final int A0(int r0, com.yy.hiyo.bbs.base.bean.f r1) {
        Intrinsics.checkNotNullParameter(r1, "bean");
        if (r1.e() != DiscoverUserSource.SQUARE) goto L5;
        return 0;
    L5:
        return 1;
    }

    public static /* synthetic */ void B(CommonPostListView r0, com.scwang.smartrefresh.layout.api.i r1) {
        L(r0, r1);
    }

    private final void B0() {
        this.L = new g(this);
    }

    private static final void B1(CommonPostListView r1, int r2, List r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$tempList");
        r1.g.notifyItemRangeInserted(r2, r3.size() + 1);
    }

    public static /* synthetic */ void C(CommonPostListView r0, int r1, List r2) {
        B1(r0, r1, r2);
    }

    private final void C0() {
        com.yy.framework.core.z r0 = com.yy.framework.core.z.i();
        a1 r1 = a1.a;
        r0.p(r1.i(), this);
        if (this.C == false) goto L5;
        com.yy.framework.core.z.i().p(r1.m(), this);
    L5:
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.e, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.p, this);
        com.yy.framework.core.z.i().p(r1.n(), this);
        com.yy.framework.core.z.i().p(r1.r(), this);
        com.yy.framework.core.z.i().p(r1.s(), this);
        com.yy.framework.core.z.i().p(r1.j(), this);
        com.yy.framework.core.z.i().p(r1.k(), this);
        if (this.m != 2) goto L9;
        com.yy.framework.core.z.i().p(r1.q(), this);
        com.yy.framework.core.z.i().p(r1.o(), this);
        com.yy.framework.core.z.i().p(r1.p(), this);
        return;
    }

    public static /* synthetic */ void D(CommonPostListView r0, int r1) {
        D1(r0, r1);
    }

    private static final void D1(CommonPostListView r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.A.e(r2);
    }

    public static /* synthetic */ void E(CommonPostListView r0) {
        M0(r0);
    }

    public static /* synthetic */ void F(CommonPostListView r0) {
        j0(r0);
    }

    public static /* synthetic */ void G0(CommonPostListView r0, int r1, View.OnClickListener r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.D0(r1, r2);
    }

    public static /* synthetic */ void H(int r0, CommonPostListView r1, View.OnClickListener r2, com.yy.hiyo.voice.base.voiceprogressbar.b r3) {
        H0(r0, r1, r2, r3);
    }

    private static final void H0(int r1, CommonPostListView r2, View.OnClickListener r3, com.yy.hiyo.voice.base.voiceprogressbar.b r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        YYPlaceHolderView r5 = r2.a.d;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.progressView");
        r4.qJ(r1, r5, true, r3);
    }

    public static /* synthetic */ int J(int r0, com.yy.hiyo.bbs.base.bean.f r1) {
        return A0(r0, r1);
    }

    public static /* synthetic */ void K(List r0, CommonPostListView r1, long r2) {
        U0(r0, r1, r2);
    }

    private final void K0(com.yy.hiyo.bbs.base.bean.e0 r7) {
        Iterator<com.yy.hiyo.bbs.base.bean.e0> r0 = this.f.iterator();
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        int r3 = r2 + 1;
        com.yy.hiyo.bbs.base.bean.e0 r4 = r0.next();
        if ((r4 instanceof com.yy.hiyo.bbs.bussiness.tag.bean.y) == true) goto L7;
        r2 = r3;
        goto L4
    L7:
        com.yy.hiyo.bbs.bussiness.tag.bean.y r5 = (com.yy.hiyo.bbs.bussiness.tag.bean.y) r4;
    L10:
        if (r5 == null) goto L13;
        if (r2 <= 0) goto L13;
        this.f.remove(r5);
        this.f.add(0, r5);
        this.f.add(0, r7);
        this.g.notifyDataSetChanged();
    L14:
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.bbs.bussiness.common.c(this), 150);
        return;
    L13:
        x1(new t(r7));
        goto L14
    L9:
        r5 = null;
        r2 = -1;
        goto L10
    }

    private static final void L(CommonPostListView r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        com.yy.hiyo.bbs.base.callback.q r3 = r1.j;
        if (r3 == null) goto L6;
        r3.i();
        return;
    }

    private static final void M(CommonPostListView r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        com.yy.base.imageloader.g.c0(r1.getContext());
        com.yy.hiyo.bbs.base.callback.q r3 = r1.j;
        if (r3 == null) goto L6;
        r3.h();
        return;
    }

    private static final void M0(CommonPostListView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a.f.scrollToPosition(0);
    }

    private static final void N(CommonPostListView r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.bbs.base.callback.q r2 = r0.j;
        if (r2 == null) goto L6;
        r2.T();
        return;
    }

    private final boolean N0(View r7) {
    L2:
        Integer r0 = null;
        if (r7 == null) goto L11;
        if ((r7.getParent() instanceof ViewPager) == true) goto L11;
        if ((r7.getParent() instanceof View) == false) goto L9;
        r7 = (View) r7.getParent();
        goto L2
    L9:
        r7 = null;
    L11:
        if (r7 != null) goto L13;
    L32:
        com.yy.base.logger.m.l(this.D, "No ParentViewPager", new Object[0]);
        return true;
    L13:
        if ((r7.getParent() instanceof ViewPager) == false) goto L32;
        Integer r3 = -1;
        ViewGroup.LayoutParams r4 = r7.getLayoutParams();     // Catch: Throwable -> L20
        Intrinsics.f(r4, "null cannot be cast to non-null type androidx.viewpager.widget.ViewPager.LayoutParams");     // Catch: Throwable -> L20
        ViewPager.LayoutParams r5 = (ViewPager.LayoutParams) r4;     // Catch: Throwable -> L20
        Field r6 = R.getValue();     // Catch: Throwable -> L20
        if (r6 == null) goto L19;
        r0 = Integer.valueOf(r6.getInt(r5));     // Catch: Throwable -> L20
    L19:
        r3 = r0;
    L22:
        ViewParent r8 = r7.getParent();
        Intrinsics.f(r8, "null cannot be cast to non-null type androidx.viewpager.widget.ViewPager");
        ViewPager r9 = (ViewPager) r8;
        com.yy.base.logger.m.l(this.D, "isCurFocusViewInViewPager " + r3 + ' ' + r9.getCurrentItem(), new Object[0]);
        int r1 = r9.getCurrentItem();
        if (r3 != null) goto L26;
    L30:
        return false;
    L26:
        if (r3.intValue() != r1) goto L30;
        if (N0(r9) == false) goto L30;
        return true;
    L20:
        th = move-exception;
        com.yy.base.logger.m.w(this.D, " Get ViewPager Position Failed", new Object[]{th});
        goto L22
    }

    private static final void O(CommonPostListView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.bbs.base.callback.q r2 = r1.j;
        if (r2 == null) goto L6;
        r2.C();
        return;
    }

    public static final /* synthetic */ me.drakeet.multitype.f P(CommonPostListView r0) {
        return r0.g;
    }

    private final boolean S0() {
        ViewParent r0 = getParent();
    L3:
        if (r0 == null) goto L14;
        if ((r0 instanceof AbstractWindow) == false) goto L14;
        AbstractWindow r1 = null;
        r1 = ((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().k2().g(0);     // Catch: Throwable -> L10
    L12:
        com.yy.base.logger.m.l(this.D, "isTopWindowView " + Intrinsics.c(r0, r1), new Object[0]);
        return Intrinsics.c(r0, r1);
    L10:
        th = move-exception;
        com.yy.base.logger.m.c(this.D, "isTopWindowView ERROR", th, new Object[0]);
    L14:
        r0 = r0.getParent();
        goto L3
    }

    public static final /* synthetic */ n0 T(CommonPostListView r0) {
        return r0.a;
    }

    private final com.yy.yylite.commonbase.hiido.a T0() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20042169");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(\"20042169\")");
        return r0;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.base.callback.q U(CommonPostListView r0) {
        return r0.j;
    }

    private static final void U0(List r1, CommonPostListView r2, long r3) {
        Intrinsics.checkNotNullParameter(r1, "$posts");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        b1.a.F0(r1, r2.m, r3);
    }

    public static final /* synthetic */ List V(CommonPostListView r0) {
        return r0.f;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h X(CommonPostListView r0) {
        return r0.getDialogLinkManager();
    }

    private final void X0(String r3) {
        if ((!kotlin.text.h.C(r3)) == true) goto L5;
        return;
    L5:
        if (com.yy.base.env.a.b(r3) == false) goto L11;
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L18;
        i0 r1 = (i0) r0.U(i0.class);
        if (r1 == null) goto L19;
        r1.nO(r3);
        return;
    L19:
        return;
    L18:
        return;
    L11:
        WebEnvSettings r2 = new WebEnvSettings();
        r2.url = r3;
        r2.backBtnResId = R.drawable.nav_back_white;
        r2.usePageTitle = false;
        r2.isFullScreen = true;
        r2.disablePullRefresh = true;
        com.yy.appbase.service.c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L21;
        com.yy.appbase.service.h0 r5 = (com.yy.appbase.service.h0) r4.U(com.yy.appbase.service.h0.class);
        if (r5 == null) goto L22;
        r5.loadUrl(r2);
        return;
    L22:
        return;
    }

    public static final /* synthetic */ LinearLayoutManager Y(CommonPostListView r0) {
        return r0.d;
    }

    private final void Y0(String r3) {
        com.yy.framework.core.v.r().e(com.yy.appbase.a.s.b, r3);
    }

    public static final /* synthetic */ PostListPreloadHelper b0(CommonPostListView r0) {
        return r0.A;
    }

    private final void b1() {
        com.yy.yylite.commonbase.hiido.i.O(T0().p("function_id", "follow_into_room_avatar_click").p("group_type", "2"));
    }

    public static final /* synthetic */ int c0(CommonPostListView r0) {
        return r0.m;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.e d0(CommonPostListView r0) {
        return r0.B;
    }

    public static final /* synthetic */ com.yy.appbase.common.event.c e0(CommonPostListView r0) {
        return r0.k;
    }

    public static /* synthetic */ void e1(CommonPostListView r0, int r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.d1(r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.videorecord.s f0(CommonPostListView r0) {
        return r0.getVideoPlayer();
    }

    public static final /* synthetic */ void g0(CommonPostListView r0, com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.e r1) {
        r0.B = r1;
    }

    private final c getCurrItemShowHandler() {
        c r0 = this.f908J;
        if (r0 != null) goto L6;
        b r1 = new b(this.m, this.l);
        this.f908J = r1;
        return r1;
    L6:
        return r0;
    }

    private final com.yy.framework.core.ui.dialog.frame.h getDialogLinkManager() {
        return (com.yy.framework.core.ui.dialog.frame.h) this.b.getValue();
    }

    private final CommonPostListView$postDetailExitCallback$2.a getPostDetailExitCallback() {
        return (CommonPostListView$postDetailExitCallback$2.a) this.G.getValue();
    }

    private final CommonPostListView$postListLoader$2.a getPostListLoader() {
        return (CommonPostListView$postListLoader$2.a) this.F.getValue();
    }

    private final CommonEventHandlerProvider getThisEventHandlerProvider() {
        return (CommonEventHandlerProvider) this.z.getValue();
    }

    private final com.yy.hiyo.videorecord.s getVideoPlayer() {
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(com.yy.hiyo.videorecord.s.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IVideoPlayService::class.java)");
        return (com.yy.hiyo.videorecord.s) r0;
    }

    public static /* synthetic */ void i1(CommonPostListView r0, kotlin.jvm.functions.n r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = true;
    L5:
        r0.g1(r1, r2);
    }

    private static final void j0(CommonPostListView r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.N == true) goto L6;
        return;
    L6:
        if (r4.a.f.getScrollState() == 0) goto L17;
        return;
    L17:
        com.yy.hiyo.bbs.bussiness.post.postdetail.t r1 = r4.c;     // Catch: Throwable -> L14
        if (r1 != null) goto L12;
        Intrinsics.x("videoViewScrollerListener");     // Catch: Throwable -> L14
        r1 = null;
    L12:
        PostRecyclerView r2 = r4.a.f;     // Catch: Throwable -> L14
        Intrinsics.checkNotNullExpressionValue(r2, "binding.rvList");     // Catch: Throwable -> L14
        r1.onScrollStateChanged(r2, 0);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        com.yy.base.logger.m.c(r4.D, "onScrollStateChanged", th, new Object[0]);
    }

    private final void k0(com.yy.hiyo.bbs.base.bean.e0 r2) {
        int r3 = this.f.indexOf(r2);
        if (r3 != (-1)) goto L5;
        return;
    L5:
        this.f.remove(r3);
        this.g.notifyItemRemoved(r3);
    }

    private final void k1(BasePostInfo r5, String r6, List<com.yy.hiyo.bbs.base.bean.a> r7) {
        p0.a r0 = p0.j.a();
        Long r1 = r5.getCreatorUid();
        Intrinsics.e(r1);
        long r2 = r1.longValue();
        String r3 = r5.getCreatorNick();
        Intrinsics.e(r3);
        p0.a r4 = r0.p(r2, r3);
        String r8 = r5.getPostId();
        Intrinsics.e(r8);
        p0.a r9 = r4.m(r8);
        String r10 = r5.getParentId();
        Intrinsics.e(r10);
        p0.a r11 = r9.o(r10).q(r6, r7, 1).n(2);
        m0 r12 = new m0();
        r12.j(r5.getToken());
        r12.f(this.m);
        p0 r13 = r11.d(r12).b();
        com.yy.appbase.service.c0 r14 = ServiceManagerProxy.d();
        Intrinsics.e(r14);
        ((com.yy.hiyo.bbs.base.service.g) r14.U(com.yy.hiyo.bbs.base.service.g.class)).Ty(r13, new h(this));
    }

    private final void l0(com.yy.hiyo.bbs.bussiness.tag.bean.i r6, ChannelsModuleBean r7) {
        if (kotlin.text.h.C(r6.getId()) == false) goto L6;
        com.yy.base.logger.m.d(this.D, "enterChannel but channelId is blank", new Object[0]);
        return;
    L6:
        EnterParam r0 = EnterParam.of(r6.getId()).V();
        if (r6.getPluginType() <= 0) goto L9;
        r0.setExtra("pluginType", Integer.valueOf(r6.getPluginType()));
    L9:
        int r1 = this.m;
        if (r1 != 2) goto L12;
    L14:
        r0.entry = 35;
        j1 r2 = new j1();
        r2.O("1");
        r2.S("9");
        r2.Y("4");
        if (r7 == null) goto L20;
        int r3 = this.f.indexOf(r7) + 1;
        r2.Q(String.valueOf(r3));
        r2.T(String.valueOf(r3));
        r2.D(String.valueOf(r7.b().indexOf(r6) + 1));
        r2.Z(r7.f());
        String r8 = this.n;
        if (r8 != null) goto L19;
        r8 = "";
    L19:
        r2.W(r8);
    L20:
        r0.setExtra("ROOM_LIST_EVENT", r2);
    L21:
        Message r9 = Message.obtain();
        r9.what = com.yy.appbase.a.d.f;
        r9.obj = r0;
        com.yy.framework.core.v.r().v(r9);
        if (this.H != 1) goto L25;
        b1();
        return;
    L25:
        return;
    L12:
        if (r1 == 3) goto L14;
        r0.entry = 35;
        goto L21
    }

    private final boolean m0(List<? extends com.yy.hiyo.bbs.base.bean.e0> r7) {
        boolean r2 = false;
        if (this.m == 2) goto L5;
    L14:
        return r2;
    L5:
        if ((!r7.isEmpty()) == false) goto L14;
        Iterator<T> r8 = r7.iterator();
        int r0 = 0;
    L8:
        if (r8.hasNext() == false) goto L14;
        com.yy.hiyo.bbs.base.bean.e0 r4 = (com.yy.hiyo.bbs.base.bean.e0) r8.next();
        if ((r4 instanceof BasePostInfo) == false) goto L8;
        r0 = r0 + 1;
        if (r0 != 2) goto L8;
        ((BasePostInfo) r4).setMIsSecondPost(true);
        r2 = true;
        goto L8
    }

    public static /* synthetic */ void o1(CommonPostListView r0, boolean r1, View r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.l1(r1, r2);
    }

    public static /* synthetic */ int r(int r0, ChannelsModuleBean r1) {
        return z0(r0, r1);
    }

    public static /* synthetic */ void s(CommonPostListView r0) {
        O(r0);
    }

    private final void t1() {
        new com.yy.hiyo.bbs.bussiness.family.c(getContext(), com.yy.hiyo.bbs.bussiness.family.d.d.baseInfo.gid).show();
    }

    public static /* synthetic */ void u(CommonPostListView r0, int r1) {
        N(r0, r1);
    }

    private final void v0() {
        Ref$IntRef r0 = new Ref$IntRef();
        r0.element = 4;
        this.a.f.addOnScrollListener(new e(r0, this));
    }

    private final void w0() {
        this.a.f.addOnScrollListener(new f(this));
    }

    private final void y0() {
        PostRecyclerView r1 = this.a.f;
        LinearLayoutManager r2 = this.d;
        if (r2 != null) goto L5;
        Intrinsics.x("layoutManager");
        r2 = null;
    L5:
        r1.setLayoutManager(r2);
        PostRecyclerView r3 = this.a.f;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.rvList");
        b0 r4 = new b0(r3, this.f);
        this.M = r4;
        PostRecyclerView r5 = this.a.f;
        Intrinsics.e(r4);
        r5.addItemDecoration(r4);
        this.a.f.setAdapter(this.g);
        com.yy.hiyo.bbs.bussiness.post.postdetail.t r6 = new com.yy.hiyo.bbs.bussiness.post.postdetail.t();
        this.c = r6;
        this.a.f.addOnScrollListener(r6);
        w0();
        v0();
        this.O.d(this.a.f);
        this.g.w(com.yy.hiyo.bbs.bussiness.tag.bean.c.class, com.yy.hiyo.bbs.bussiness.tag.vh.d.d.a());
        this.g.w(com.yy.hiyo.bbs.base.bean.i.class, com.yy.hiyo.bbs.bussiness.tag.vh.a1.d.a());
        this.g.w(com.yy.hiyo.bbs.base.bean.r.class, e2.d.a());
        this.g.w(com.yy.hiyo.bbs.base.bean.s.class, m2.d.a());
        this.g.w(com.yy.hiyo.bbs.base.bean.q.class, y1.d.a());
        this.g.w(t0.class, q3.d.a());
        this.g.w(com.yy.hiyo.bbs.bussiness.tag.bean.y.class, TagModuleVH.j.a(getThisEventHandlerProvider()));
        this.g.w(CommonPostItemInfo.class, h1.j.a(getThisEventHandlerProvider(), this));
        this.g.w(UnknowPostInfo.class, z3.j.a(getThisEventHandlerProvider(), this));
        this.g.v(ChannelsModuleBean.class).c(new me.drakeet.multitype.d[]{f1.i.a(getThisEventHandlerProvider()), a3.i.a(getThisEventHandlerProvider())}).a(new com.yy.hiyo.bbs.bussiness.common.d());
        this.g.w(com.yy.hiyo.bbs.bussiness.tag.bean.b.class, ARGameModuleVH.j.a(getThisEventHandlerProvider()));
        this.g.w(com.yy.hiyo.bbs.bussiness.tag.bean.f.class, com.yy.hiyo.bbs.bussiness.tag.vh.x.i.a(getThisEventHandlerProvider()));
        this.g.w(com.yy.hiyo.bbs.bussiness.tag.bean.r.class, c3.h.a(getThisEventHandlerProvider()));
        BaseItemBinder r7 = com.yy.appbase.common.vh.a.a.a("recommend", kotlin.jvm.internal.z.b(com.yy.appbase.recommend.bean.a.class), getThisEventHandlerProvider());
        if (r7 == null) goto L8;
        this.g.w(com.yy.appbase.recommend.bean.a.class, r7);
    L8:
        this.g.w(com.yy.hiyo.bbs.base.bean.h.class, com.yy.hiyo.bbs.bussiness.tag.vh.m0.k.a(getThisEventHandlerProvider()));
        this.g.w(com.yy.hiyo.bbs.bussiness.tag.bean.g.class, com.yy.hiyo.bbs.bussiness.tag.vh.a0.f.a(getThisEventHandlerProvider()));
        this.g.w(com.yy.hiyo.bbs.bussiness.tag.bean.t.class, n3.d.a(getThisEventHandlerProvider()));
        this.g.w(com.yy.hiyo.bbs.bussiness.tag.bean.e.class, com.yy.hiyo.bbs.bussiness.tag.vh.o.j.a(getThisEventHandlerProvider()));
        this.g.v(com.yy.hiyo.bbs.base.bean.f.class).c(new me.drakeet.multitype.d[]{com.yy.hiyo.bbs.bussiness.tag.vh.i.k.a(getThisEventHandlerProvider()), BbsFollowTabDiscoverPeopleModuleVH.m.a(getThisEventHandlerProvider())}).a(new com.yy.hiyo.bbs.bussiness.common.e());
        this.g.w(com.yy.hiyo.bbs.bussiness.tag.bean.h.class, BbsRecommendLiveModuleVH.t.a(getThisEventHandlerProvider()));
        this.g.w(com.yy.hiyo.bbs.base.bean.g.class, com.yy.hiyo.bbs.bussiness.tag.vh.j.f.a());
    }

    private static final void y1(CommonPostListView r1, int r2, List r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$tempList");
        r1.g.notifyItemRangeInserted(r2, r3.size());
    }

    public static /* synthetic */ void z(CommonPostListView r0, com.scwang.smartrefresh.layout.api.i r1) {
        M(r0, r1);
    }

    private static final int z0(int r0, ChannelsModuleBean r1) {
        Intrinsics.checkNotNullParameter(r1, "t");
        if (r1.g() != 3) goto L6;
        return 1;
    L6:
        return 0;
    }

    public final void D0(final int r4, @Nullable final View.OnClickListener r5) {
        if (this.a.d != null) goto L5;
        return;
    L5:
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L9;
        r0.d(com.yy.hiyo.voice.base.voiceprogressbar.b.class, new com.yy.hiyo.bbs.bussiness.common.b(r4, this, r5));
        return;
    }

    @Override // com.yy.appbase.common.helper.c
    public void E3(int r3, @NotNull com.yy.appbase.common.helper.i r4) {
        Intrinsics.checkNotNullParameter(r4, "info");
        boolean r0 = false;
        if (r3 >= 0) goto L5;
    L7:
        if (r0 == true) goto L9;
        return;
    L9:
        com.yy.hiyo.bbs.base.bean.e0 r1 = this.f.get(r3);
        getCurrItemShowHandler().a(r3, r1, r4);
        return;
    L5:
        if (r3 > kotlin.collections.r.o(this.f)) goto L7;
        r0 = true;
        goto L7
    }

    public final void J0(int r2, @NotNull com.yy.hiyo.bbs.base.bean.e0 r3) {
        Intrinsics.checkNotNullParameter(r3, "info");
        this.f.add(r2, r3);
        this.g.notifyDataSetChanged();
    }

    public final boolean P0() {
        return this.f.isEmpty();
    }

    public final boolean Q0() {
        return this.N;
    }

    public final void R0(boolean r1) {
        this.o = Boolean.valueOf(r1);
    }

    public final void W0() {
        PostRecyclerView r0 = this.a.f;
        if (r0 == null) goto L6;
        r0.setAdapter(null);
    L6:
        com.yy.base.logger.m.l(this.D, "Recycle CommonPostListView-" + this.m, new Object[0]);
    }

    public final void Z0(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "postId");
        List<?> r0 = this.g.s();
        Intrinsics.checkNotNullExpressionValue(r0, "adapter.items");
        Iterator<T> r1 = r0.iterator();
    L3:
        BasePostInfo r4 = null;
        if (r1.hasNext() == false) goto L13;
        Object r2 = r1.next();
        if ((r2 instanceof BasePostInfo) == true) goto L8;
    L10:
        boolean r5 = false;
    L11:
        if (r5 == false) goto L3;
    L15:
        if ((r2 instanceof BasePostInfo) == false) goto L17;
        r4 = (BasePostInfo) r2;
    L17:
        if (r4 == null) goto L20;
        x1(new v(r4));
    L20:
        if (this.g.s().size() != 0) goto L22;
    L25:
        x1(new h0());
        return;
    L22:
        if (this.g.s().size() == 1) goto L24;
        return;
    L24:
        if ((this.g.s().get(0) instanceof com.yy.hiyo.bbs.bussiness.tag.bean.c) == true) goto L25;
        return;
    L8:
        if (Intrinsics.c(((BasePostInfo) r2).getPostId(), r7) == false) goto L10;
        r5 = true;
        goto L11
    L13:
        r2 = null;
        goto L15
    }

    public final void c1() {
        this.a.b.hideAllStatus();
        this.a.c.w();
        this.a.c.r();
        this.a.c.K(false);
        this.f.clear();
        this.g.notifyDataSetChanged();
        this.A.f();
    }

    public final void d1(int r1, boolean r2) {
        if (r2 == false) goto L4;
        this.a.f.smoothScrollToPosition(r1);
        return;
    L4:
        this.a.f.scrollToPosition(r1);
    }

    @Override // com.yy.appbase.common.helper.d
    public void f(int r11, @NotNull com.yy.appbase.common.helper.m r12) {
        Intrinsics.checkNotNullParameter(r12, "state");
        boolean r1 = false;
        if (r11 >= 0) goto L5;
    L7:
        if (r1 == true) goto L9;
        return;
    L9:
        com.yy.hiyo.bbs.base.bean.e0 r2 = this.f.get(r11);
        if ((r12 instanceof com.yy.appbase.common.helper.a) == true) goto L12;
        return;
    L12:
        if ((r2 instanceof BasePostInfo) == false) goto L25;
        b1 r3 = b1.a;
        BasePostInfo r4 = (BasePostInfo) r2;
        com.yy.appbase.common.helper.a r13 = (com.yy.appbase.common.helper.a) r12;
        r3.M0(r4, this.m, r13.a(), -1, r11);
        int r5 = this.m;
        if (r5 != 2) goto L16;
    L22:
        r3.H0(r4, r5, r13.a(), this.l);
        return;
    L16:
        if (r5 == 32) goto L22;
        if (r5 == 1) goto L22;
        if (r5 == 3) goto L22;
        if (r5 == 8) goto L22;
        return;
    L25:
        return;
    L5:
        if (r11 > kotlin.collections.r.o(this.f)) goto L7;
        r1 = true;
        goto L7
    }

    public final void g1(@Nullable final kotlin.jvm.functions.n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r3, boolean r4) {
        if (r4 == false) goto L6;
        PostRecyclerView r5 = this.a.f;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.rvList");
        Function1<Boolean, Unit> r0 = new CommonPostListView$scrollTopRefresh$1(r3);
    L5:
        ViewExtensionsKt.n(r5, r0);
        return;
    L6:
        LinearLayoutManager r6 = this.d;
        if (r6 != null) goto L10;
        Intrinsics.x("layoutManager");
        r6 = null;
    L10:
        if (r6.findFirstVisibleItemPosition() < 2) goto L13;
        r5 = this.a.f;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.rvList");
        r0 = new CommonPostListView$scrollTopRefresh$2(r3);
        goto L5
    }

    public final boolean getAutoActivityPause() {
        return this.s;
    }

    @Nullable
    public final ChannelPostInfo getChannelPostInfo() {
        return this.K;
    }

    @Nullable
    public final String getCurrentTopicId() {
        return this.n;
    }

    @Nullable
    public final List<com.yy.hiyo.bbs.base.bean.e0> getDatas() {
        return this.f;
    }

    public final int getDetailFrom() {
        return this.l;
    }

    @Nullable
    public final c getItemShowHandler() {
        return this.f908J;
    }

    @NotNull
    public final RecyclerView getListView() {
        PostRecyclerView r0 = this.a.f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.rvList");
        return r0;
    }

    public final int getPostAttachType() {
        return this.m;
    }

    @NotNull
    public final String getTAG() {
        return this.D;
    }

    @Nullable
    public final String getTopicId() {
        return this.n;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void h0(@NotNull RecyclerView.q r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.a.f.addOnScrollListener(r2);
    }

    public final void hide() {
        if (this.t <= 0) goto L5;
        b1.a.s(getPostAttachType(), (int) (System.currentTimeMillis() - this.t), getDetailFrom(), "");
    L5:
        this.t = 0;
        this.N = false;
        com.yy.base.taskexecutor.u.Y(this.E);
        this.h.u();
        com.yy.hiyo.videorecord.s r1 = getVideoPlayer();
        if (r1 == null) goto L8;
        r1.stopPreload();
    L8:
        com.yy.hiyo.videorecord.s r2 = getVideoPlayer();
        if (r2 == null) goto L11;
        r2.pause();
    L11:
        LinearLayoutManager r3 = this.d;
        LinearLayoutManager r4 = null;
        if (r3 != null) goto L14;
        Intrinsics.x("layoutManager");
        r3 = null;
    L14:
        int r5 = r3.findFirstVisibleItemPosition();
        LinearLayoutManager r6 = this.d;
        if (r6 != null) goto L17;
        Intrinsics.x("layoutManager");
    L18:
        int r7 = r4.findLastVisibleItemPosition();
        if (r5 > r7) goto L25;
    L20:
        Object r8 = this.a.f.findViewHolderForAdapterPosition(r5);
        if ((r8 instanceof com.yy.hiyo.bbs.bussiness.post.postitem.c) == false) goto L23;
        ((com.yy.hiyo.bbs.bussiness.post.postitem.c) r8).p0();
    L23:
        if (r5 == r7) goto L25;
        r5 = r5 + 1;
    L25:
        this.i.i();
        com.yy.base.logger.m.l(this.D, "CommonPostListView hide", new Object[0]);
        return;
    L17:
        r4 = r6;
        goto L18
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    @Override // com.yy.appbase.common.event.d
    public boolean interceptEvent(@org.jetbrains.annotations.NotNull com.yy.appbase.common.event.a r18, @org.jetbrains.annotations.Nullable java.util.Map<java.lang.String, ? extends java.lang.Object> r19) {
        /*  JADX ERROR: Simple mode code generation failed
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0006: CONST_STR (r3v0 ?? I:java.lang.String) = "event" A[DECLARE_VAR] in method: com.yy.hiyo.bbs.bussiness.common.CommonPostListView.interceptEvent(com.yy.appbase.common.event.a, java.util.Map<java.lang.String, ? extends java.lang.Object>):boolean, file: classes6.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:348)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.ArgType.getPrimitiveType()" because "type" is null
            	at jadx.core.codegen.ClassGen.useType(ClassGen.java:564)
            	at jadx.core.codegen.InsnGen.useType(InsnGen.java:269)
            	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:166)
            	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:159)
            	at jadx.core.codegen.InsnGen.assignVar(InsnGen.java:152)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:299)
            	... 31 more
            */
        /*
            Method dump skipped, instruction units count: 1190
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yy.hiyo.bbs.bussiness.common.CommonPostListView.interceptEvent(com.yy.appbase.common.event.a, java.util.Map):boolean");
    }

    @Override // com.yy.appbase.common.helper.e
    public void j(@NotNull IntRange r4, @NotNull IntRange r5, final long r6) {
        Intrinsics.checkNotNullParameter(r4, "currRange");
        Intrinsics.checkNotNullParameter(r5, "lastRange");
        if (r5.isEmpty() == false) goto L5;
        return;
    L5:
        final ArrayList r7 = new ArrayList();
        int r0 = r5.d();
        int r8 = r5.e();
        if (r0 > r8) goto L13;
    L7:
        com.yy.hiyo.bbs.base.bean.e0 r1 = (com.yy.hiyo.bbs.base.bean.e0) kotlin.collections.r.k0(this.f, r0);
        if ((r1 instanceof BasePostInfo) == false) goto L10;
        r7.add(r1);
    L10:
        if (r0 == r8) goto L13;
        r0 = r0 + 1;
    L13:
        if ((!r7.isEmpty()) == false) goto L17;
        com.yy.base.taskexecutor.u.q(new n(r7, this, r6));
        return;
    }

    public final void l1(boolean r1, @Nullable View r2) {
        this.q = r1;
        if (r1 == false) goto L10;
        if (r2 != null) goto L6;
        r2 = new NoDataViewWithPostBtn(getContext());
    L6:
        this.r = r2;
        if ((r2 instanceof NoDataViewWithPostBtn) == false) goto L11;
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.bbs.widget.NoDataViewWithPostBtn");
        ((NoDataViewWithPostBtn) r2).setPostAttachType(this.m);
        return;
    L11:
        return;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r18) {
        BasePostInfo r2 = null;
        BasePostInfo r3 = null;
        ArrayList<TagBean> r4 = null;
        DoubleClickGuideAnimView r5 = null;
        Object r6 = null;
        BasePostInfo r7 = null;
        BasePostInfo r8 = null;
        BasePostInfo r9 = null;
        BasePostInfo r10 = null;
        if (r18 == null) goto L5;
        Integer r11 = Integer.valueOf(r18.a);
    L6:
        a1 r12 = a1.a;
        int r13 = r12.i();
        if (r11 != null) goto L10;
    L38:
        int r14 = r12.m();
        String r15 = "";
        if (r11 != null) goto L42;
    L109:
        int r16 = com.yy.framework.core.e.p;
        if (r11 != null) goto L113;
    L119:
        int r17 = r12.q();
        if (r11 != null) goto L123;
    L129:
        int r19 = r12.o();
        if (r11 != null) goto L133;
    L144:
        int r20 = r12.p();
        if (r11 != null) goto L148;
    L164:
        int r21 = com.yy.framework.core.e.e;
        if (r11 != null) goto L168;
    L183:
        int r22 = r12.n();
        if (r11 != null) goto L187;
    L211:
        int r23 = r12.r();
        if (r11 != null) goto L215;
    L263:
        int r24 = r12.s();
        if (r11 != null) goto L267;
    L315:
        int r25 = r12.j();
        if (r11 != null) goto L319;
    L355:
        int r26 = r12.k();
        if (r11 != null) goto L359;
        return;
    L359:
        if (r11.intValue() == r26) goto L361;
        return;
    L361:
        if ((r18.b instanceof String) == false) goto L468;
        List<?> r27 = this.g.s();
        Intrinsics.checkNotNullExpressionValue(r27, "adapter.items");
        Iterator<T> r28 = r27.iterator();
    L364:
        if (r28.hasNext() == false) goto L373;
        Object r29 = r28.next();
        if ((r29 instanceof BasePostInfo) == true) goto L368;
    L370:
        boolean r30 = false;
    L371:
        if (r30 == false) goto L364;
    L375:
        if ((r29 instanceof BasePostInfo) == false) goto L377;
        r2 = (BasePostInfo) r29;
    L377:
        if (r2 == null) goto L469;
        BasePostInfo.b r31 = r2.getExtData();
        if (r31 == null) goto L381;
        boolean r110 = r31.g();
    L382:
        BasePostInfo.b r32 = r2.getExtData();
        if (r32 == null) goto L385;
        boolean r111 = r32.d();
    L386:
        BasePostInfo.b r33 = r2.getExtData();
        if (r33 == null) goto L389;
        boolean r112 = r33.c();
    L390:
        BasePostInfo.b r34 = r2.getExtData();
        if (r34 == null) goto L393;
        boolean r113 = r34.f();
    L394:
        r2.setExtData(new BasePostInfo.b("", "", r110, r111, r112, r113));
        c0 r1 = new w(r2);
    L37:
        x1(r1);
        return;
    L393:
        r113 = false;
        goto L394
    L389:
        r112 = false;
        goto L390
    L385:
        r111 = false;
        goto L386
    L381:
        r110 = false;
        goto L382
    L469:
        return;
    L368:
        if (Intrinsics.c(((BasePostInfo) r29).getPostId(), r18.b) == false) goto L370;
        r30 = true;
        goto L371
    L373:
        r29 = null;
        goto L375
    L468:
        return;
    L319:
        if (r11.intValue() != r25) goto L355;
        if ((r18.b instanceof String) == false) goto L465;
        List<?> r35 = this.g.s();
        Intrinsics.checkNotNullExpressionValue(r35, "adapter.items");
        Iterator<T> r36 = r35.iterator();
    L324:
        if (r36.hasNext() == false) goto L333;
        Object r37 = r36.next();
        if ((r37 instanceof BasePostInfo) == true) goto L328;
    L330:
        boolean r38 = false;
    L331:
        if (r38 == false) goto L324;
    L335:
        if ((r37 instanceof BasePostInfo) == false) goto L337;
        r10 = (BasePostInfo) r37;
    L337:
        if (r10 == null) goto L466;
        String r114 = x0.k(R.string.title_post_digest);
        Intrinsics.checkNotNullExpressionValue(r114, "getString(R.string.title_post_digest)");
        BasePostInfo.b r39 = r10.getExtData();
        if (r39 == null) goto L341;
        boolean r115 = r39.g();
    L342:
        BasePostInfo.b r40 = r10.getExtData();
        if (r40 == null) goto L345;
        boolean r116 = r40.d();
    L346:
        BasePostInfo.b r41 = r10.getExtData();
        if (r41 == null) goto L349;
        boolean r117 = r41.c();
    L350:
        BasePostInfo.b r42 = r10.getExtData();
        if (r42 == null) goto L353;
        boolean r118 = r42.f();
    L354:
        r10.setExtData(new BasePostInfo.b("https://o-static.ihago.net/ikxd/c4885a24d29f5d2e2508fcd5ca646c4c/i-c-o-n-_-jing-hua-tie.png", r114, r115, r116, r117, r118));
        r1 = new w(r10);
        goto L37
    L353:
        r118 = false;
        goto L354
    L349:
        r117 = false;
        goto L350
    L345:
        r116 = false;
        goto L346
    L341:
        r115 = false;
        goto L342
    L466:
        return;
    L328:
        if (Intrinsics.c(((BasePostInfo) r37).getPostId(), r18.b) == false) goto L330;
        r38 = true;
        goto L331
    L333:
        r37 = null;
        goto L335
    L465:
        return;
    L267:
        if (r11.intValue() != r24) goto L315;
        if ((r18.b instanceof String) == true) goto L271;
        return;
    L271:
        if (this.m != 3) goto L463;
        List<?> r43 = this.g.s();
        Intrinsics.checkNotNullExpressionValue(r43, "adapter.items");
        Iterator<T> r44 = r43.iterator();
    L274:
        if (r44.hasNext() == false) goto L283;
        Object r45 = r44.next();
        if ((r45 instanceof BasePostInfo) == true) goto L278;
    L280:
        boolean r46 = false;
    L281:
        if (r46 == false) goto L274;
    L285:
        if ((r45 instanceof BasePostInfo) == false) goto L287;
        r9 = (BasePostInfo) r45;
    L287:
        if (r9 == null) goto L464;
        BasePostInfo.b r47 = r9.getExtData();
        if (r47 == null) goto L294;
        String r48 = r47.a();
        if (r48 == null) goto L294;
        String r119 = r48;
    L295:
        BasePostInfo.b r49 = r9.getExtData();
        if (r49 == null) goto L301;
        String r50 = r49.b();
        if (r50 == null) goto L301;
        String r120 = r50;
    L302:
        BasePostInfo.b r51 = r9.getExtData();
        if (r51 == null) goto L305;
        boolean r121 = r51.g();
    L306:
        BasePostInfo.b r52 = r9.getExtData();
        if (r52 == null) goto L309;
        boolean r122 = r52.d();
    L310:
        BasePostInfo.b r53 = r9.getExtData();
        if (r53 == null) goto L313;
        boolean r123 = r53.c();
    L314:
        r9.setExtData(new BasePostInfo.b(r119, r120, r121, r122, r123, false));
        r1 = new w(r9);
        goto L37
    L313:
        r123 = false;
        goto L314
    L309:
        r122 = false;
        goto L310
    L305:
        r121 = false;
    L301:
        r120 = "";
    L294:
        r119 = "";
        goto L295
    L464:
        return;
    L278:
        if (Intrinsics.c(((BasePostInfo) r45).getPostId(), r18.b) == false) goto L280;
        r46 = true;
        goto L281
    L283:
        r45 = null;
        goto L285
    L463:
        return;
    L215:
        if (r11.intValue() != r23) goto L263;
        if ((r18.b instanceof String) == true) goto L219;
        return;
    L219:
        if (this.m != 3) goto L460;
        List<?> r54 = this.g.s();
        Intrinsics.checkNotNullExpressionValue(r54, "adapter.items");
        Iterator<T> r55 = r54.iterator();
    L222:
        if (r55.hasNext() == false) goto L231;
        Object r56 = r55.next();
        if ((r56 instanceof BasePostInfo) == true) goto L226;
    L228:
        boolean r57 = false;
    L229:
        if (r57 == false) goto L222;
    L233:
        if ((r56 instanceof BasePostInfo) == false) goto L235;
        r8 = (BasePostInfo) r56;
    L235:
        if (r8 == null) goto L461;
        BasePostInfo.b r58 = r8.getExtData();
        if (r58 == null) goto L242;
        String r59 = r58.a();
        if (r59 == null) goto L242;
        String r124 = r59;
    L243:
        BasePostInfo.b r60 = r8.getExtData();
        if (r60 == null) goto L249;
        String r61 = r60.b();
        if (r61 == null) goto L249;
        String r125 = r61;
    L250:
        BasePostInfo.b r62 = r8.getExtData();
        if (r62 == null) goto L253;
        boolean r126 = r62.g();
    L254:
        BasePostInfo.b r63 = r8.getExtData();
        if (r63 == null) goto L257;
        boolean r127 = r63.d();
    L258:
        BasePostInfo.b r64 = r8.getExtData();
        if (r64 == null) goto L261;
        boolean r128 = r64.c();
    L262:
        r8.setExtData(new BasePostInfo.b(r124, r125, r126, r127, r128, true));
        r1 = new w(r8);
        goto L37
    L261:
        r128 = false;
        goto L262
    L257:
        r127 = false;
        goto L258
    L253:
        r126 = false;
    L249:
        r125 = "";
    L242:
        r124 = "";
        goto L243
    L461:
        return;
    L226:
        if (Intrinsics.c(((BasePostInfo) r56).getPostId(), r18.b) == false) goto L228;
        r57 = true;
        goto L229
    L231:
        r56 = null;
        goto L233
    L460:
        return;
    L187:
        if (r11.intValue() != r22) goto L211;
        Object r65 = r18.b;
        if ((r65 instanceof f0) == false) goto L456;
        Intrinsics.f(r65, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.common.TagIdPostBean");
        f0 r66 = (f0) r65;
        List<?> r67 = this.g.s();
        Intrinsics.checkNotNullExpressionValue(r67, "adapter.items");
        Iterator<T> r68 = r67.iterator();
    L192:
        if (r68.hasNext() == false) goto L201;
        Object r69 = r68.next();
        if ((r69 instanceof BasePostInfo) == true) goto L196;
    L198:
        boolean r70 = false;
    L199:
        if (r70 == false) goto L192;
    L203:
        if ((r69 instanceof BasePostInfo) == false) goto L206;
        r7 = (BasePostInfo) r69;
    L206:
        if (this.m != 3) goto L209;
        if (r7 == null) goto L457;
        r1 = new v(r7);
        goto L37
    L457:
        return;
    L209:
        if (r7 == null) goto L458;
        ArrayList<TagBean> r71 = new ArrayList(1);
        r71.add(TagBean.Companion.a().Y(r66.b()).h());
        r7.setMTags(r71);
        r1 = new w(r7);
        goto L37
    L458:
        return;
    L196:
        if (Intrinsics.c(((BasePostInfo) r69).getPostId(), r66.a()) == false) goto L198;
        r70 = true;
        goto L199
    L201:
        r69 = null;
        goto L203
    L456:
        return;
    L168:
        if (r11.intValue() != r21) goto L183;
        if (r18 == null) goto L172;
        r6 = r18.b;
    L172:
        if ((r6 instanceof Boolean) == true) goto L174;
        return;
    L174:
        if (this.s == true) goto L176;
        return;
    L176:
        if (S0() == true) goto L178;
        return;
    L178:
        if (N0(this) == false) goto L453;
        Object r72 = r18.b;
        Intrinsics.f(r72, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) r72).booleanValue() == false) goto L182;
        show();
        return;
    L182:
        hide();
        return;
    L453:
        return;
    L148:
        if (r11.intValue() != r20) goto L164;
        if (this.w == false) goto L448;
        this.w = false;
        com.yy.hiyo.bbs.bussiness.post.postitem.a r73 = this.v;
        if (r73 == null) goto L156;
        DoubleClickGuideAnimView r74 = r73.getMDoubleClickGuideAnimView();
        if (r74 == null) goto L156;
        r74.T();
    L156:
        BasePostInfo r75 = this.x;
        if (r75 == null) goto L160;
        r75.setMIsSecondPost(true);
    L160:
        BasePostInfo r76 = this.x;
        if (r76 == null) goto L472;
        r76.setMIsSecondPostShowGuildAnimIng(false);
        return;
    L472:
        return;
    L448:
        return;
    L133:
        if (r11.intValue() != r19) goto L144;
        com.yy.hiyo.bbs.bussiness.post.postitem.a r77 = this.v;
        if (r77 == null) goto L137;
        r5 = r77.getMDoubleClickGuideAnimView();
    L137:
        if (r5 == null) goto L140;
        r5.setVisibility(8);
    L140:
        this.w = true;
        BasePostInfo r78 = this.x;
        if (r78 == null) goto L471;
        r78.setMIsSecondPost(false);
        return;
    L471:
        return;
    L123:
        if (r11.intValue() != r17) goto L129;
        com.yy.hiyo.bbs.bussiness.post.postitem.a r79 = this.v;
        if (r79 == null) goto L444;
        DoubleClickGuideAnimView r80 = r79.getMDoubleClickGuideAnimView();
        if (r80 == null) goto L445;
        r80.U();
        return;
    L445:
        return;
    L444:
        return;
    L113:
        if (r11.intValue() != r16) goto L119;
        if (com.yy.base.utils.network.g.Q(getContext()) == false) goto L117;
        return;
    L117:
        if (getVideoPlayer().isPlaying() == false) goto L442;
        getVideoPlayer().pause();
        s1();
        return;
    L442:
        return;
    L42:
        if (r11.intValue() != r14) goto L109;
        Object r81 = r18.b;
        if ((r81 instanceof com.yy.hiyo.bbs.h1) == false) goto L46;
        com.yy.hiyo.bbs.h1 r82 = (com.yy.hiyo.bbs.h1) r81;
    L47:
        if (r82 == null) goto L429;
        d r83 = this.I;
        if (r83 != null) goto L51;
    L53:
        boolean r84 = false;
    L54:
        if (r84 == true) goto L430;
        String r85 = this.D;
        StringBuilder r86 = new StringBuilder();
        r86.append("mPostAttachPage: ");
        r86.append(this.m);
        r86.append(" , notify postAttachPage: ");
        r86.append(r82.a());
        r86.append(" BBS_PUBLISH_NOTIFY state:");
        r86.append(r82.c());
        r86.append(",  tags : ");
        BasePostInfo r87 = r82.b();
        if (r87 == null) goto L58;
        r4 = r87.getMTags();
    L58:
        r86.append(r4);
        com.yy.base.logger.m.l(r85, r86.toString(), new Object[0]);
        if (this.m != r82.a()) goto L61;
    L64:
        int r88 = r82.c();
        if (r88 != 0) goto L67;
        BasePostInfo r89 = r82.b();
        if (r89 != null) goto L100;
        return;
    L100:
        if (r82.a() == 3) goto L102;
    L107:
        String r90 = String.valueOf(System.currentTimeMillis());
    L108:
        this.p = r90;
        r89.setPostId(r90);
        r89.setPublishStatus(1);
        K0(r89);
        return;
    L102:
        if (this.m != 3) goto L107;
        if (com.yy.base.utils.r.e(Q) == true) goto L106;
        r90 = Q;
        goto L108
    L106:
        r90 = String.valueOf(System.currentTimeMillis());
        Q = r90;
        goto L108
    L67:
        if (r88 == 2) goto L78;
        if (r88 == 3) goto L74;
        if (r88 != 4) goto L470;
        BasePostInfo r91 = r82.b();
        if (r91 == null) goto L433;
        r91.setPostId(this.p);
        r91.setPublishStatus(2);
        c0 r92 = new z(r91);
    L77:
        x1(r92);
        return;
    L433:
        return;
    L470:
        return;
    L74:
        BasePostInfo r93 = r82.b();
        if (r93 == null) goto L434;
        r93.setPostId(this.p);
        r93.setPublishStatus(2);
        r92 = new z(r93);
        goto L77
    L434:
        return;
    L78:
        BasePostInfo r94 = r82.b();
        if (r94 == null) goto L436;
        r94.setPublishStatus(3);
        x1(new z(r94));
        Q = "";
        if (this.m != 6) goto L437;
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r95 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        String r96 = "1";
        if (r94.getVisibility() != 4) goto L85;
        String r97 = "1";
    L87:
        if (r94.getVisibility() == 0) goto L90;
        r96 = "0";
    L90:
        ChannelPostInfo r98 = this.K;
        if (r98 == null) goto L96;
        String r99 = r98.getMyChannelId();
        if (r99 == null) goto L96;
        r15 = r99;
    L96:
        r95.c(r97, r96, r15);
        return;
    L85:
        r97 = "0";
        goto L87
    L437:
        return;
    L436:
        return;
    L61:
        if (this.m == 2) goto L63;
        return;
    L63:
        if (r82.a() == 10) goto L64;
        return;
    L430:
        return;
    L51:
        if (r83.a() == true) goto L53;
        r84 = true;
        goto L54
    L429:
        return;
    L46:
        r82 = null;
        goto L47
    L10:
        if (r11.intValue() != r13) goto L38;
        if ((r18.b instanceof String) == false) goto L395;
        List<?> r100 = this.g.s();
        Intrinsics.checkNotNullExpressionValue(r100, "adapter.items");
        Iterator<T> r101 = r100.iterator();
    L15:
        if (r101.hasNext() == false) goto L24;
        Object r102 = r101.next();
        if ((r102 instanceof BasePostInfo) == true) goto L19;
    L21:
        boolean r103 = false;
    L22:
        if (r103 == false) goto L15;
    L26:
        if ((r102 instanceof BasePostInfo) == false) goto L28;
        r3 = (BasePostInfo) r102;
    L28:
        if (r3 == null) goto L31;
        x1(new v(r3));
    L31:
        if (this.g.s().size() != 0) goto L33;
    L36:
        r1 = new h0();
        goto L37
    L33:
        if (this.g.s().size() == 1) goto L35;
        return;
    L35:
        if ((this.g.s().get(0) instanceof com.yy.hiyo.bbs.bussiness.tag.bean.c) == true) goto L36;
        return;
    L19:
        if (Intrinsics.c(((BasePostInfo) r102).getPostId(), r18.b) == false) goto L21;
        r103 = true;
        goto L22
    L24:
        r102 = null;
        goto L26
    L395:
        return;
    L5:
        r11 = null;
        goto L6
    }

    @Nullable
    public final com.yy.hiyo.bbs.base.bean.e0 o0(int r2) {
        if (this.f.size() > r2) goto L7;
        return null;
    L7:
        return this.f.get(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0();
        this.h.d(this);
        this.h.e(this);
        this.h.f(this);
        com.yy.appbase.common.helper.f r0 = this.h;
        PostRecyclerView r1 = this.a.f;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.rvList");
        r0.m(r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.framework.core.z r0 = com.yy.framework.core.z.i();
        a1 r1 = a1.a;
        r0.t(r1.i(), this);
        com.yy.framework.core.z.i().t(com.yy.framework.core.e.e, this);
        com.yy.framework.core.z.i().t(r1.m(), this);
        com.yy.framework.core.z.i().t(com.yy.framework.core.e.p, this);
        com.yy.framework.core.z.i().t(r1.n(), this);
        com.yy.framework.core.z.i().t(r1.r(), this);
        com.yy.framework.core.z.i().t(r1.s(), this);
        com.yy.framework.core.z.i().t(r1.j(), this);
        com.yy.framework.core.z.i().t(r1.k(), this);
        if (this.m != 2) goto L5;
        com.yy.framework.core.z.i().t(r1.q(), this);
        com.yy.framework.core.z.i().t(r1.o(), this);
        com.yy.framework.core.z.i().t(r1.p(), this);
        com.yy.framework.core.z.i().t(r1.p(), this);
    L5:
        this.h.j();
        this.L = null;
        com.yy.hiyo.videorecord.s r2 = (com.yy.hiyo.videorecord.s) ServiceManagerProxy.getService(com.yy.hiyo.videorecord.s.class);
        if (r2 == null) goto L9;
        r2.stopPreload();
        return;
    }

    public final void p1() {
        com.yy.hiyo.bbs.base.callback.q r0 = this.j;
        if (r0 == null) goto L6;
        r0.i();
        return;
    }

    @Nullable
    public final BasePostInfo r0(int r3) {
        if (this.g.s().size() <= 0) goto L10;
        Object r4 = this.g.s().get(r3);
        if ((r4 instanceof BasePostInfo) == false) goto L7;
        BasePostInfo r5 = (BasePostInfo) r4;
    L8:
        if (r5 == null) goto L10;
        return r5;
    L7:
        r5 = null;
    L10:
        return null;
    }

    public final void r1() {
        this.a.b.showContent();
    }

    @Nullable
    public final BasePostInfo s0(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "postId");
        List<?> r0 = this.g.s();
        Intrinsics.checkNotNullExpressionValue(r0, "adapter.items");
        Iterator<T> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L13;
        Object r2 = r1.next();
        if ((r2 instanceof BasePostInfo) == true) goto L8;
    L10:
        boolean r3 = false;
    L11:
        if (r3 == false) goto L4;
    L15:
        if ((r2 instanceof BasePostInfo) == false) goto L17;
        BasePostInfo r4 = (BasePostInfo) r2;
    L18:
        if (r4 == null) goto L20;
        return r4;
    L20:
        return null;
    L17:
        r4 = null;
        goto L18
    L8:
        if (Intrinsics.c(((BasePostInfo) r2).getPostId(), r5) == false) goto L10;
        r3 = true;
        goto L11
    L13:
        r2 = null;
        goto L15
    }

    public final void s1() {
        com.yy.appbase.ui.dialog.f0 r0 = new com.yy.appbase.ui.dialog.f0.e().f(x0.k(R.string.dialog_btn_yes)).h(x0.k(R.string.dialog_btn_no)).e(x0.k(R.string.video_not_wifi_play)).d(new i(this)).a();
        new com.yy.framework.core.ui.dialog.frame.h(getContext()).x(r0);
    }

    public final void setAutoActivityPause(boolean r1) {
        this.s = r1;
    }

    public final void setBackGround(@ColorRes int r2) {
        this.a.f.setBackgroundColor(x0.b(r2));
    }

    public final void setCallback(@Nullable com.yy.hiyo.bbs.base.callback.q r1) {
        this.j = r1;
    }

    public final void setChannelPostInfo(@NotNull ChannelPostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        this.K = r2;
    }

    public final void setEnablePublishNotification(boolean r1) {
        this.C = r1;
    }

    public final void setEnableRefresh(boolean r2) {
        this.a.c.L(r2);
    }

    public final void setEnterPostDetailParam(int r4) {
        this.l = r4;
        this.i.n(r4);
        com.yy.base.logger.m.l(this.D, " enterPostDetailParam " + r4 + ' ', new Object[0]);
    }

    public final void setEventHandlerProvider(@NotNull com.yy.appbase.common.event.c r2) {
        Intrinsics.checkNotNullParameter(r2, "provider");
        this.k = r2;
    }

    public final void setFromSource(int r1) {
        this.H = r1;
    }

    public final void setItemShowHandler(@Nullable c r1) {
        this.f908J = r1;
    }

    public final void setOuterCallback(@NotNull d r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.I = r2;
    }

    public final void setPostAttachType(int r4) {
        this.m = r4;
        this.i.m(r4);
        int r0 = this.m;
        if (r0 != 13) goto L5;
    L6:
        b0 r1 = this.M;
        if (r1 == null) goto L13;
        if (r1 == null) goto L11;
        Drawable r2 = r1.d();
    L12:
        r1.e(r2);
        goto L13
    L11:
        r2 = null;
    L13:
        b0 r3 = this.M;
        if (r3 == null) goto L17;
        r3.f(r4);
    L17:
        com.yy.base.logger.m.l(this.D, " setPostAttachType " + r4, new Object[0]);
        return;
    L5:
        if (r0 != 14) goto L13;
        goto L6
    }

    public final void setTAG(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.D = r2;
    }

    public final void setTopicId(@Nullable String r1) {
        this.n = r1;
    }

    public final void show() {
        this.N = true;
        if (this.t != 0) goto L5;
        this.t = System.currentTimeMillis();
    L5:
        this.h.t();
        com.yy.base.taskexecutor.u.Y(this.E);
        com.yy.base.taskexecutor.u.X(this.E, 100);
        LinearLayoutManager r0 = this.d;
        LinearLayoutManager r1 = null;
        if (r0 != null) goto L8;
        Intrinsics.x("layoutManager");
        r0 = null;
    L8:
        int r2 = r0.findFirstVisibleItemPosition();
        LinearLayoutManager r3 = this.d;
        if (r3 != null) goto L11;
        Intrinsics.x("layoutManager");
    L12:
        int r4 = r1.findLastVisibleItemPosition();
        if (r2 > r4) goto L19;
    L14:
        Object r5 = this.a.f.findViewHolderForAdapterPosition(r2);
        if ((r5 instanceof com.yy.hiyo.bbs.bussiness.post.postitem.c) == false) goto L17;
        ((com.yy.hiyo.bbs.bussiness.post.postitem.c) r5).q0();
    L17:
        if (r2 == r4) goto L19;
        r2 = r2 + 1;
    L19:
        this.i.j();
        com.yy.base.logger.m.l(this.D, "CommonPostListView show", new Object[0]);
        return;
    L11:
        r1 = r3;
        goto L12
    }

    public final void showError() {
        this.a.b.showError();
    }

    public final void showLoading() {
        this.a.b.showLoading();
    }

    public final int u0(@NotNull com.yy.hiyo.bbs.base.bean.e0 r2) {
        Intrinsics.checkNotNullParameter(r2, "itemData");
        return this.f.indexOf(r2);
    }

    public final void v1() {
        this.a.b.showNoData();
    }

    public final void w1(@NotNull BasePostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        x1(new w(r2));
        if (this.g.s().size() != 0) goto L5;
    L8:
        x1(new h0());
        return;
    L5:
        if (this.g.s().size() == 1) goto L7;
        return;
    L7:
        if ((this.g.s().get(0) instanceof com.yy.hiyo.bbs.bussiness.tag.bean.c) == true) goto L8;
    }

    public final void x1(@NotNull c0 r11) {
        Intrinsics.checkNotNullParameter(r11, "update");
        CommonStatusLayout r0 = this.a.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.hideAllStatus();
        this.a.c.w();
        this.a.c.r();
        boolean r1 = r11 instanceof s;
        int r2 = R.string.see_more_to_enter_group_zone;
        int r3 = 0;
        if (r1 == false) goto L17;
        com.yy.base.logger.m.l(this.D, "update first page " + this.m, new Object[0]);
        com.yy.base.imageloader.g.m0(getContext());
        this.h.r();
        this.f.clear();
        s r4 = (s) r11;
        this.f.addAll(r4.a());
        this.u = m0(this.f);
        this.A.c(0);
        if (r4.b() == true) goto L14;
        List<com.yy.hiyo.bbs.base.bean.e0> r5 = this.f;
        if (com.yy.hiyo.bbs.bussiness.family.d.c == true) goto L13;
        r2 = R.string.tips_post_list_all_loaded;
    L13:
        r5.add(new com.yy.hiyo.bbs.bussiness.tag.bean.c(r2));
    L14:
        this.a.f.scrollToPosition(0);
        this.g.notifyDataSetChanged();
        this.a.c.K(r4.b());
    L15:
        this.i.k();
    L126:
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.e r6 = this.B;
        if (r6 == null) goto L130;
        r6.Qb(r11);
    L130:
        if (this.N == false) goto L135;
        com.yy.base.taskexecutor.u.Y(this.E);
        com.yy.base.taskexecutor.u.X(this.E, 1500);
        return;
    L135:
        return;
    L17:
        if ((r11 instanceof com.yy.hiyo.bbs.bussiness.common.a) == false) goto L44;
        com.yy.base.logger.m.l(this.D, "update append page", new Object[0]);
        com.yy.base.imageloader.g.m0(getContext());
        com.yy.hiyo.bbs.bussiness.common.a r7 = (com.yy.hiyo.bbs.bussiness.common.a) r11;
        final List<com.yy.hiyo.bbs.base.bean.e0> r8 = r7.a();
        final int r9 = this.f.size();
        this.f.addAll(r8);
        if (this.u == true) goto L21;
        this.u = m0(this.f);
    L21:
        com.yy.base.taskexecutor.u.q(new k(this, r9));
        if (r7.b() == false) goto L30;
        if (this.a.f.isComputingLayout() == false) goto L27;
        PostRecyclerView r10 = this.a.f;
        Runnable r12 = new l(this, r9, r8);
    L26:
        r10.post(r12);
    L42:
        this.a.c.K(r7.b());
        goto L15
    L27:
        me.drakeet.multitype.f r13 = this.g;
        int r14 = r8.size();
    L28:
        r13.notifyItemRangeInserted(r9, r14);
        goto L42
    L30:
        if ((!this.f.isEmpty()) == true) goto L32;
    L34:
        List<com.yy.hiyo.bbs.base.bean.e0> r15 = this.f;
        if (com.yy.hiyo.bbs.bussiness.family.d.c == true) goto L38;
        r2 = R.string.tips_post_list_all_loaded;
    L38:
        r15.add(new com.yy.hiyo.bbs.bussiness.tag.bean.c(r2));
        if (this.a.f.isComputingLayout() == false) goto L41;
        r10 = this.a.f;
        r12 = new m(this, r9, r8);
        goto L26
    L41:
        r13 = this.g;
        r14 = r8.size() + 1;
        goto L28
    L32:
        if ((kotlin.collections.r.t0(this.f) instanceof com.yy.hiyo.bbs.bussiness.tag.bean.c) == false) goto L34;
        com.yy.base.logger.m.l(this.D, "list has add LoadEndItem", new Object[0]);
        goto L42
    L44:
        if ((r11 instanceof w) == false) goto L51;
        w r16 = (w) r11;
        int r17 = this.f.indexOf(r16.a());
        if (r17 < 0) goto L126;
        if (r17 > kotlin.collections.r.o(this.f)) goto L126;
        this.f.set(r17, r16.a());
        this.g.notifyItemChanged(r17);
        goto L126
    L51:
        if ((r11 instanceof v) == false) goto L58;
        int r18 = this.f.indexOf(((v) r11).a());
        if (r18 < 0) goto L126;
        if (r18 > kotlin.collections.r.o(this.f)) goto L126;
        this.f.remove(r18);
        this.g.notifyItemRemoved(r18);
        goto L126
    L58:
        if ((r11 instanceof g0) == false) goto L66;
        com.yy.base.logger.m.l(this.D, "update fail", new Object[0]);
        com.yy.base.imageloader.g.m0(getContext());
        this.f.clear();
        this.g.notifyDataSetChanged();
        g0 r19 = (g0) r11;
        if (r19.a().length() <= 0) goto L62;
        r3 = 1;
    L62:
        if (r3 == 0) goto L64;
        this.a.b.showError(R.drawable.default_error_status, r19.a());
    L65:
        this.A.f();
        goto L126
    L64:
        this.a.b.showError();
        goto L65
    L66:
        String r20 = "";
        if ((r11 instanceof h0) == false) goto L88;
        com.yy.base.logger.m.l(this.D, "update no page", new Object[0]);
        com.yy.base.imageloader.g.m0(getContext());
        this.h.r();
        this.f.clear();
        this.g.notifyDataSetChanged();
        this.a.c.w();
        this.a.c.r();
        int r21 = this.m;
        if (r21 != 2) goto L71;
    L85:
        this.a.b.showNoData(R.string.tips_bbs_square_empty);
    L86:
        this.A.f();
        goto L15
    L71:
        if (r21 == 32) goto L85;
        if (this.q == false) goto L84;
        if (r21 != 6) goto L83;
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r22 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelPostInfo r23 = this.K;
        if (r23 == null) goto L82;
        String r24 = r23.getMyChannelId();
        if (r24 == null) goto L82;
        r20 = r24;
    L82:
        r22.o(r20);
    L83:
        this.a.b.showCustomStatusView(this.r);
        goto L86
    L84:
        this.a.b.showNoData();
        goto L86
    L88:
        if ((r11 instanceof t) == false) goto L102;
        if (this.m == 6) goto L92;
    L100:
        this.f.add(r3, ((t) r11).a());
        this.g.notifyItemInserted(r3);
        goto L126
    L92:
        if (this.f.size() <= 0) goto L100;
        if ((this.f.get(0) instanceof BasePostInfo) == false) goto L100;
        com.yy.hiyo.bbs.base.bean.e0 r25 = this.f.get(0);
        Intrinsics.f(r25, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo");
        BasePostInfo.b r26 = ((BasePostInfo) r25).getExtData();
        if (r26 == null) goto L100;
        if (r26.d() != true) goto L100;
        r3 = 1;
        goto L100
    L102:
        if ((r11 instanceof z) == false) goto L126;
        z r27 = (z) r11;
        if ((r27.a() instanceof BasePostInfo) == false) goto L126;
        Iterator<com.yy.hiyo.bbs.base.bean.e0> r28 = this.f.iterator();
        int r29 = 0;
    L107:
        if (r28.hasNext() == false) goto L117;
        com.yy.hiyo.bbs.base.bean.e0 r30 = r28.next();
        if ((r30 instanceof BasePostInfo) == true) goto L111;
    L113:
        boolean r31 = false;
    L114:
        if (r31 == true) goto L118;
        r29 = r29 + 1;
    L118:
        if (r29 == (-1)) goto L126;
        com.yy.hiyo.bbs.base.bean.e0 r32 = this.f.get(r29);
        Intrinsics.f(r32, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo");
        ((BasePostInfo) r32).setPublishStatus(((BasePostInfo) r27.a()).getPublishStatus());
        Integer r33 = ((BasePostInfo) r27.a()).getPublishStatus();
        if (r33 != null) goto L123;
    L125:
        this.g.notifyItemChanged(r29);
        goto L126
    L123:
        if (r33.intValue() != 3) goto L125;
        this.f.set(r29, r27.a());
        this.p = "";
        goto L125
    L111:
        if (Intrinsics.c(((BasePostInfo) r30).getPostId(), this.p) == false) goto L113;
        r31 = true;
        goto L114
    L117:
        r29 = -1;
        goto L118
    }

    @Nullable
    public final View y(int r2) {
        RecyclerView.m r0 = this.a.f.getLayoutManager();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.findViewByPosition(r2);
    }
}
