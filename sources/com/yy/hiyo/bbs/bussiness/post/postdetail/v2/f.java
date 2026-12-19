package com.yy.hiyo.bbs.bussiness.post.postdetail.v2;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.q;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.c0;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.d0;
import com.yy.hiyo.bbs.base.bean.p0;
import com.yy.hiyo.bbs.base.bean.postinfo.BackFlowInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.bussiness.common.a0;
import com.yy.hiyo.bbs.bussiness.common.y;
import com.yy.hiyo.bbs.databinding.a1;
import com.yy.hiyo.bbs.widget.BbsEditText;
import com.yy.hiyo.proto.r;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class f extends YYFrameLayout implements com.yy.hiyo.bbs.bussiness.post.postdetail.f.b, com.yy.hiyo.bbs.bussiness.post.postdetail.a, com.yy.framework.core.ui.l.e, c0 {

    @NotNull
    private final Context a;

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.post.postdetail.c b;
    private final int c;

    @NotNull
    private final a1 d;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.post.postdetail.bean.b f;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.post.postdetail.like.b g;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.post.postdetail.bean.a h;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.post.postdetail.comment.d i;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.post.postdetail.f j;

    @NotNull
    private final com.yy.framework.core.ui.dialog.frame.h k;

    @Nullable
    private com.yy.hiyo.bbs.widget.i l;

    @Nullable
    private WeakReference<e0> m;

    @Nullable
    private com.yy.framework.core.ui.l n;

    @Nullable
    private BasePostInfo o;
    private int p;
    private int q;

    @Nullable
    private ViewPagerBottomSheetBehavior<?> r;

    @Nullable
    private Function1<? super Integer, Unit> s;

    @Nullable
    private Function1<? super Integer, Unit> t;

    @NotNull
    private final b u;

    public static final class a extends ViewPagerBottomSheetBehavior.d {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        public static /* synthetic */ void c(f r0) {
            d(r0);
        }

        private static final void d(f r3) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            WeakReference r0 = f.qc(r3);
            if (r0 == null) goto L8;
            e0 r1 = (e0) r0.get();
            if (r1 == null) goto L9;
            r1.jc(f.uc(r3), false);
            f.Ac(r3, null);
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.ViewPagerBottomSheetBehavior.d
        public void a(@NotNull View r1, float r2) {
            Intrinsics.checkNotNullParameter(r1, "bottomSheet");
            Function1 r3 = f.wc(this.a);
            if (r3 == null) goto L6;
            r3.invoke(Integer.valueOf(r1.getTop()));
            return;
        }

        @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.ViewPagerBottomSheetBehavior.d
        public void b(@NotNull View r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "bottomSheet");
            if (r3 != 4) goto L5;
        L7:
            final f r4 = this.a;
            u.W(new e(r4));
            Function1 r5 = f.xc(this.a);
            if (r5 == null) goto L11;
            r5.invoke(Integer.valueOf(r3));
            return;
        L11:
            return;
        L5:
            if (r3 == 5) goto L7;
        }
    }

    public static final class b implements com.yy.hiyo.bbs.widget.i.a {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.widget.i.a
        public void k() {
        }

        @Override // com.yy.hiyo.bbs.widget.i.a
        public void o(boolean r1, @NotNull q r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
        }

        @Override // com.yy.hiyo.bbs.widget.i.a
        public void openAtWindow(int r2, int r3, @Nullable BasePostInfo r4, @NotNull CharSequence r5) {
            Intrinsics.checkNotNullParameter(r5, "text");
            this.a.getMUiCallback().openAtWindow(r2, r3, r4, r5);
        }

        @Override // com.yy.hiyo.bbs.widget.i.a
        public void p0(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            if (TextUtils.isEmpty(r2) == false) goto L7;
            YYTextView r3 = f.mc(this.a).g;
            if (r3 == null) goto L12;
            r3.setText(R.string.tips_bbs_quick_reply_hint);
            return;
        L12:
            return;
        L7:
            YYTextView r0 = f.mc(this.a).g;
            if (r0 == null) goto L14;
            r0.setText(r2);
            return;
        }

        @Override // com.yy.hiyo.bbs.widget.i.a
        public void q0(@Nullable BasePostInfo r1, @Nullable BasePostInfo r2, @Nullable String r3, int r4, @NotNull List<com.yy.hiyo.bbs.base.bean.a> r5) {
            Intrinsics.checkNotNullParameter(r5, "list");
            if (r1 == null) goto L6;
            com.yy.hiyo.bbs.bussiness.post.postdetail.c r6 = this.a.getMUiCallback();
            Intrinsics.e(r3);
            r6.sendReply(r1, r2, r3, r5);
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ f a;

        public c(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewPagerBottomSheetBehavior r0 = f.pc(this.a);
            boolean r2 = false;
            if (r0 != null) goto L5;
        L7:
            if (r2 == true) goto L13;
            ViewPagerBottomSheetBehavior r1 = f.pc(this.a);
            if (r1 == null) goto L14;
            r1.setState(3);
            return;
        L14:
            return;
        L13:
            return;
        L5:
            if (r0.getState() != 3) goto L7;
            r2 = true;
            goto L7
        }
    }

    public static final class d extends com.yy.framework.core.ui.l {
        final /* synthetic */ f a;

        d(f r1, Context r2) {
            this.a = r1;
            super(r2);
        }

        @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
        public /* bridge */ /* synthetic */ String getWindowName() {
            return com.yy.base.memoryrecycle.views.e.b(this);
        }

        @Override // com.yy.framework.core.ui.l
        protected void hide(boolean r4) {
            ViewPagerBottomSheetBehavior r5 = f.pc(this.a);
            boolean r0 = true;
            if (r5 != null) goto L5;
        L7:
            boolean r6 = false;
        L8:
            if (r6 == true) goto L18;
            ViewPagerBottomSheetBehavior r7 = f.pc(this.a);
            if (r7 != null) goto L12;
        L14:
            r0 = false;
        L15:
            if (r0 == true) goto L18;
            this.a.j();
            return;
        L12:
            if (r7.getState() != 4) goto L14;
        L18:
            super.hide(false);
            return;
        L5:
            if (r5.getState() != 5) goto L7;
            r6 = true;
            goto L8
        }
    }

    public f(@NotNull Context r3, @NotNull com.yy.hiyo.bbs.bussiness.post.postdetail.c r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "mContext");
        Intrinsics.checkNotNullParameter(r4, "mUiCallback");
        super(r3);
        this.a = r3;
        this.b = r4;
        this.c = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        a1 r8 = a1.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…entPanelBinding::inflate)");
        this.d = r8;
        this.k = new com.yy.framework.core.ui.dialog.frame.h(getContext());
        this.p = 150;
        initView();
        this.u = new b(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = a1.c(r9, this, true);
        goto L7
    }

    public static final /* synthetic */ void Ac(f r0, WeakReference r1) {
        r0.m = r1;
    }

    private final void Bc() {
        ViewPagerBottomSheetBehavior<?> r0 = ViewPagerBottomSheetBehavior.from(this.d.d);
        r0.setPeekHeight(0);
        r0.setHideable(true);
        r0.setState(5);
        r0.setBottomSheetCallback(new a(this));
        this.r = r0;
    }

    private final void Cc() {
        this.d.c.setOnClickListener(new com.yy.hiyo.bbs.bussiness.post.postdetail.v2.b(this));
        this.d.g.setOnClickListener(new com.yy.hiyo.bbs.bussiness.post.postdetail.v2.c(this));
    }

    private static final void Ec(f r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        BasePostInfo r5 = r3.o;
        if (r5 == null) goto L6;
        r3.b.openAtWindow(1, 2, r5, "");
        return;
    }

    private static final void Fc(f r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.Nc(null);
        b1 r5 = b1.a;
        BasePostInfo r0 = r3.o;
        if (r0 != null) goto L5;
        r0 = new BasePostInfo();
    L5:
        r5.g0(1, r0, -1, r3.q);
    }

    private final void Ic(int r8, boolean r9) {
        if (this.j != null) goto L19;
        ArrayList r10 = new ArrayList(2);
        if (r9 == true) goto L7;
        Context r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        this.g = new com.yy.hiyo.bbs.bussiness.post.postdetail.like.b(r4, this.b, this.k);
        String r5 = x0.k(R.string.title_post_like_list);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.title_post_like_list)");
        com.yy.hiyo.bbs.bussiness.post.postdetail.like.b r6 = this.g;
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.post.postdetail.base.ITypeTabView");
        com.yy.hiyo.bbs.bussiness.post.postdetail.bean.b r3 = new com.yy.hiyo.bbs.bussiness.post.postdetail.bean.b(r5, r6);
        this.f = r3;
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.post.postdetail.bean.TabBean");
        r10.add(r3);
    L7:
        this.i = new com.yy.hiyo.bbs.bussiness.post.postdetail.comment.d(getContext(), this.b, this, this.k);
        String r7 = x0.k(R.string.title_post_comment_list);
        Intrinsics.checkNotNullExpressionValue(r7, "getString(R.string.title_post_comment_list)");
        com.yy.hiyo.bbs.bussiness.post.postdetail.comment.d r11 = this.i;
        Intrinsics.f(r11, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.post.postdetail.base.ITypeTabView");
        com.yy.hiyo.bbs.bussiness.post.postdetail.bean.a r12 = new com.yy.hiyo.bbs.bussiness.post.postdetail.bean.a(r7, r11);
        this.h = r12;
        Intrinsics.f(r12, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.post.postdetail.bean.TabBean");
        r10.add(r12);
        int r1 = this.c;
        if (r1 != 1) goto L11;
    L9:
        Object r2 = this.h;
    L10:
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.post.postdetail.bean.TabBean");
        int r13 = r10.indexOf(r2);
        Context r14 = getContext();
        Intrinsics.checkNotNullExpressionValue(r14, "context");
        com.yy.hiyo.bbs.bussiness.post.postdetail.f r15 = new com.yy.hiyo.bbs.bussiness.post.postdetail.f(r14, r10, r13, this);
        this.j = r15;
        r15.setTabLayoutVisibility(!r9);
        RelativeLayout.LayoutParams r16 = new RelativeLayout.LayoutParams(-1, -1);
        com.yy.hiyo.bbs.bussiness.post.postdetail.f r17 = this.j;
        if (r17 == null) goto L16;
        r17.setLayoutParams(r16);
    L16:
        com.yy.hiyo.bbs.bussiness.post.postdetail.f r18 = this.j;
        if (r18 == null) goto L19;
        r18.setBackgroundResource(R.drawable.bg_like_and_comment_panel);
        goto L19
    L11:
        if (r1 != 0) goto L9;
        r2 = this.f;
    L19:
        com.yy.hiyo.bbs.bussiness.post.postdetail.f r19 = this.j;
        if (r19 == null) goto L22;
        r19.getCloseView().setVisibility(0);
        r19.getCloseView().setOnClickListener(new com.yy.hiyo.bbs.bussiness.post.postdetail.v2.d(this));
    L22:
        this.d.f.addView(this.j);
    }

    private static final void Jc(f r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.j();
    }

    private static final void Kc(f r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.j();
    }

    private final void Mc(BasePostInfo r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_detail_comment_pop_show");
        if (r4 == null) goto L5;
        String r5 = r4.getPostId();
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("post_id", r5).p("post_pg_source", com.yy.hiyo.bbs.base.d.a.b(1)).p("post_person_active", "1"));
        return;
    L5:
        r5 = null;
        goto L6
    }

    private final void Nc(Spannable r5) {
        if (com.yy.hiyo.bbs.base.f.a.h() == false) goto L6;
        return;
    L6:
        if (this.o != null) goto L10;
        com.yy.base.logger.m.l("LikeAndCommentPanel", "clickReply postInfo null", new Object[0]);
        return;
    L10:
        if (this.l != null) goto L12;
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        com.yy.hiyo.bbs.widget.i r0 = new com.yy.hiyo.bbs.widget.i(r2);
        this.l = r0;
        Intrinsics.e(r0);
        r0.n0(this.p);
        com.yy.hiyo.bbs.widget.i r1 = this.l;
        Intrinsics.e(r1);
        r1.o0(this.u);
    L12:
        com.yy.hiyo.bbs.widget.i r3 = this.l;
        Intrinsics.e(r3);
        r3.q0(2);
        com.yy.hiyo.bbs.widget.i r4 = this.l;
        Intrinsics.e(r4);
        r4.v0(false, r5);
        com.yy.hiyo.bbs.widget.i r6 = this.l;
        Intrinsics.e(r6);
        r6.h0(this.o);
    }

    private final void da(BasePostInfo r4, boolean r5, BackFlowInfo r6) {
        if (r4 == null) goto L24;
        this.o = r4;
        com.yy.base.logger.m.l("LikeAndCommentPanel", "addPostInfo, info:%s, showTme:%s", new Object[]{r4, Boolean.valueOf(r5)});
        if (r5 == false) goto L8;
        k7(r4, null);
        com.yy.hiyo.bbs.widget.i r7 = this.l;
        if (r7 == null) goto L8;
        String r8 = x0.k(R.string.tips_bbs_quick_reply_hint);
        Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.tips_bbs_quick_reply_hint)");
        r7.k0(r8);
    L8:
        setCommentCount(r4);
        setLikeCount(r4);
        com.yy.hiyo.bbs.bussiness.post.postdetail.comment.d r9 = this.i;
        if (r9 == null) goto L11;
        r9.setMainPostInfo(r4);
    L11:
        com.yy.hiyo.bbs.bussiness.post.postdetail.comment.d r10 = this.i;
        if (r10 == null) goto L14;
        r10.setFromNotice(false);
    L14:
        com.yy.hiyo.bbs.bussiness.post.postdetail.comment.d r11 = this.i;
        if (r11 == null) goto L17;
        r11.j4();
    L17:
        com.yy.hiyo.bbs.bussiness.post.postdetail.like.b r12 = this.g;
        if (r12 == null) goto L20;
        r12.setMainPost(r4);
    L20:
        com.yy.hiyo.bbs.bussiness.post.postdetail.like.b r13 = this.g;
        if (r13 == null) goto L25;
        r13.C3();
        return;
    L25:
        return;
    }

    public static /* synthetic */ void gc(f r0, View r1) {
        Jc(r0, r1);
    }

    public static /* synthetic */ void hc(f r0, View r1) {
        Kc(r0, r1);
    }

    private final void initView() {
        setOnClickListener(new com.yy.hiyo.bbs.bussiness.post.postdetail.v2.a(this));
        Bc();
        Ic(0, false);
        Cc();
    }

    public static /* synthetic */ void jc(f r0, View r1) {
        Ec(r0, r1);
    }

    public static /* synthetic */ void lc(f r0, View r1) {
        Fc(r0, r1);
    }

    public static final /* synthetic */ a1 mc(f r0) {
        return r0.d;
    }

    public static final /* synthetic */ ViewPagerBottomSheetBehavior pc(f r0) {
        return r0.r;
    }

    public static final /* synthetic */ WeakReference qc(f r0) {
        return r0.m;
    }

    private final void setCommentCount(BasePostInfo r4) {
        if (r4.getReplyCnt() == null) goto L11;
        com.yy.hiyo.bbs.bussiness.post.postdetail.bean.a r0 = this.h;
        if (r0 == null) goto L12;
        if (r0 == null) goto L9;
        Long r5 = r4.getReplyCnt();
        Intrinsics.e(r5);
        r0.c(r5.longValue());
    L9:
        com.yy.hiyo.bbs.bussiness.post.postdetail.f r6 = this.j;
        Intrinsics.e(r6);
        r6.H3(this.h);
        return;
    L12:
        return;
    }

    private final void setLikeCount(BasePostInfo r4) {
        if (r4.getLikeCnt() == null) goto L11;
        com.yy.hiyo.bbs.bussiness.post.postdetail.bean.b r0 = this.f;
        if (r0 == null) goto L12;
        if (r0 == null) goto L9;
        Long r5 = r4.getLikeCnt();
        Intrinsics.e(r5);
        r0.c(r5.longValue());
    L9:
        com.yy.hiyo.bbs.bussiness.post.postdetail.f r6 = this.j;
        Intrinsics.e(r6);
        r6.H3(this.f);
        return;
    L12:
        return;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.l uc(f r0) {
        return r0.n;
    }

    public static final /* synthetic */ Function1 wc(f r0) {
        return r0.s;
    }

    public static final /* synthetic */ Function1 xc(f r0) {
        return r0.t;
    }

    @Override // com.yy.framework.core.ui.c0
    public boolean G1() {
        return false;
    }

    public void Ib(@NotNull d0 r2) {
        Intrinsics.checkNotNullParameter(r2, "pageData");
        com.yy.hiyo.bbs.bussiness.post.postdetail.like.b r0 = this.g;
        if (r0 == null) goto L6;
        r0.y3(r2);
        return;
    }

    public void K0(@Nullable UserInfoKS r3, @Nullable p0 r4, @Nullable BasePostInfo r5) {
        com.yy.hiyo.bbs.widget.i r0 = this.l;
        if (r0 == null) goto L8;
        if (r5 == null) goto L6;
        String r1 = r5.getParentId();
    L7:
        Intrinsics.e(r1);
        r0.S(r1);
        goto L8
    L6:
        r1 = null;
    L8:
        YYTextView r2 = this.d.g;
        if (r2 == null) goto L11;
        r2.setText(R.string.tips_bbs_quick_reply_hint);
    L11:
        com.yy.hiyo.bbs.bussiness.post.postdetail.comment.d r6 = this.i;
        if (r6 == null) goto L15;
        r6.K0(r3, r4, r5);
        return;
    }

    public void K7(@Nullable String r2, @Nullable r.d r3, @Nullable List<? extends BasePostInfo> r4) {
        com.yy.hiyo.bbs.bussiness.post.postdetail.comment.d r0 = this.i;
        if (r0 == null) goto L6;
        r0.v4(r2, r3, r4);
        return;
    }

    @Override // com.yy.framework.core.ui.l.e
    public void N8(@Nullable com.yy.framework.core.ui.l r1, boolean r2) {
        this.b.setWindowEnableSwipeGesture(true);
    }

    public final void Oc(@NotNull e0 r7, @Nullable BasePostInfo r8) {
        Intrinsics.checkNotNullParameter(r7, "layer");
        this.o = r8;
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -1);
        r0.addRule(12);
        if (this.n != null) goto L5;
        this.n = new d(this, getContext());
    L5:
        com.yy.framework.core.ui.l r1 = this.n;
        Intrinsics.e(r1);
        r1.setContent(this, r0);
        com.yy.framework.core.ui.l r2 = this.n;
        Intrinsics.e(r2);
        r2.setListener(this);
        WeakReference<e0> r3 = this.m;
        boolean r4 = false;
        if (r3 == null) goto L10;
        e0 r5 = r3.get();
        if (r5 == null) goto L10;
        r5.jc(this.n, false);
    L10:
        this.m = new WeakReference(r7);
        r7.xc(this.n, false);
        if (r8 == null) goto L18;
        Long r9 = r8.getReplyCnt();
        if (r9 == null) goto L18;
        if (r9.longValue() != 0) goto L18;
        r4 = true;
    L18:
        da(r8, r4, null);
        Mc(r8);
    }

    public void T8(long r8, @NotNull String r10, int r11, @Nullable CharSequence r12) {
        Intrinsics.checkNotNullParameter(r10, "atNick");
        BbsEditText.a r1 = BbsEditText.h;
        if (r12 != null) goto L5;
        r12 = "";
    L5:
        CharSequence r2 = r12;
        if (r11 != 2) goto L8;
        boolean r6 = true;
    L9:
        Nc(r1.a(r2, r10, r8, r6));
        return;
    L8:
        r6 = false;
        goto L9
    }

    public void U0(@Nullable y r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (this.h != null) goto L6;
        return;
    L6:
        if (this.j == null) goto L11;
        BasePostInfo r0 = this.o;
        Intrinsics.e(r0);
        r0.setReplyCnt(Long.valueOf(r4.a()));
        com.yy.hiyo.bbs.bussiness.post.postdetail.bean.a r1 = this.h;
        Intrinsics.e(r1);
        r1.c(r4.a());
        com.yy.hiyo.bbs.bussiness.post.postdetail.f r5 = this.j;
        Intrinsics.e(r5);
        r5.H3(this.h);
        return;
    }

    @Override // com.yy.framework.core.ui.l.e
    public void Yd(@Nullable com.yy.framework.core.ui.l r1, boolean r2) {
        setVisibility(0);
        this.b.setWindowEnableSwipeGesture(false);
    }

    public void a4(int r2) {
        this.p = r2;
        com.yy.hiyo.bbs.widget.i r0 = this.l;
        if (r0 == null) goto L6;
        r0.n0(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.f.b
    public void a7(@NotNull com.yy.hiyo.bbs.bussiness.post.postdetail.bean.c r3) {
        Intrinsics.checkNotNullParameter(r3, "tab");
        BasePostInfo r0 = this.o;
        if (r0 == null) goto L15;
        Intrinsics.e(r0);
        if (r0.getToken() == null) goto L7;
        BasePostInfo r1 = this.o;
        Intrinsics.e(r1);
        String r2 = r1.getToken();
    L9:
        if ((r3 instanceof com.yy.hiyo.bbs.bussiness.post.postdetail.bean.a) == false) goto L13;
        b1 r4 = b1.a;
        Intrinsics.e(r2);
        String r5 = "1";
    L11:
        r4.q0(r5, r2);
        return;
    L13:
        if ((r3 instanceof com.yy.hiyo.bbs.bussiness.post.postdetail.bean.b) == false) goto L17;
        r4 = b1.a;
        Intrinsics.e(r2);
        r5 = "2";
        goto L11
    L17:
        return;
    L7:
        r2 = "";
        goto L9
    }

    public void c2(long r8, @Nullable String r10, int r11, @Nullable BasePostInfo r12, @Nullable CharSequence r13) {
        if (r13 != null) goto L4;
        return;
    L4:
        com.yy.hiyo.bbs.widget.i r0 = this.l;
        if (r0 == null) goto L7;
        r0.h0(r12);
    L7:
        com.yy.hiyo.bbs.widget.i r14 = this.l;
        if (r14 == null) goto L10;
        r14.q0(3);
    L10:
        BbsEditText.a r1 = BbsEditText.h;
        if (r10 != null) goto L13;
        r10 = "";
    L13:
        String r3 = r10;
        if (r11 != 2) goto L16;
        boolean r6 = true;
    L17:
        SpannableStringBuilder r9 = r1.a(r13, r3, r8, r6);
        com.yy.hiyo.bbs.widget.i r15 = this.l;
        if (r15 == null) goto L20;
        r15.s0(r9);
    L20:
        com.yy.hiyo.bbs.widget.i r16 = this.l;
        if (r16 == null) goto L23;
        r16.show();
    L23:
        com.yy.hiyo.bbs.widget.i r17 = this.l;
        if (r17 == null) goto L27;
        com.yy.hiyo.bbs.widget.i.y0(r17, false, 1, null);
        return;
    L27:
        return;
    L16:
        r6 = false;
        goto L17
    }

    public void d(@Nullable String r2) {
        com.yy.hiyo.bbs.bussiness.post.postdetail.comment.d r0 = this.i;
        if (r0 == null) goto L6;
        r0.d(r2);
        return;
    }

    public void e6(@Nullable a0 r4) {
        com.yy.hiyo.bbs.bussiness.post.postdetail.bean.b r0 = this.f;
        if (r0 == null) goto L9;
        if (r4 == null) goto L10;
        Intrinsics.e(r0);
        r0.c(r4.c());
        com.yy.hiyo.bbs.bussiness.post.postdetail.f r5 = this.j;
        if (r5 == null) goto L11;
        r5.H3(this.f);
        return;
    L11:
        return;
    L10:
        return;
    }

    public void f5(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "postId");
        com.yy.hiyo.bbs.bussiness.post.postdetail.like.b r0 = this.g;
        if (r0 == null) goto L6;
        r0.w3(r2);
        return;
    }

    @NotNull
    public final Context getMContext() {
        return this.a;
    }

    public final int getMDefaultTab() {
        return this.c;
    }

    @NotNull
    public final com.yy.hiyo.bbs.bussiness.post.postdetail.c getMUiCallback() {
        return this.b;
    }

    public final int getPostDetailFrom() {
        return this.q;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void j() {
        WeakReference<e0> r0 = this.m;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L12;
        ViewPagerBottomSheetBehavior<?> r1 = this.r;
        if (r1 == null) goto L13;
        r1.setState(5);
        return;
    L13:
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.a
    public void k7(@NotNull BasePostInfo r7, @Nullable BasePostInfo r8) {
        Intrinsics.checkNotNullParameter(r7, "postInfo");
        if (com.yy.hiyo.bbs.base.f.a.h() == false) goto L6;
        return;
    L6:
        if (this.l != null) goto L10;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        com.yy.hiyo.bbs.widget.i r0 = new com.yy.hiyo.bbs.widget.i(r1);
        this.l = r0;
        r0.n0(this.p);
        com.yy.hiyo.bbs.widget.i r2 = this.l;
        if (r2 == null) goto L10;
        r2.o0(this.u);
    L10:
        com.yy.hiyo.bbs.widget.i r3 = this.l;
        if (r3 == null) goto L13;
        r3.q0(3);
    L13:
        com.yy.hiyo.bbs.widget.i r4 = this.l;
        if (r4 == null) goto L16;
        String r5 = x0.l(R.string.tips_reply_reply_hint, new Object[]{r7.getCreatorNick()});
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.tips_…nt, postInfo.creatorNick)");
        r4.k0(r5);
    L16:
        com.yy.hiyo.bbs.widget.i r6 = this.l;
        if (r6 == null) goto L19;
        r6.p0(r7);
    L19:
        com.yy.hiyo.bbs.widget.i r9 = this.l;
        if (r9 == null) goto L22;
        r9.m0(r8);
    L22:
        com.yy.hiyo.bbs.widget.i r10 = this.l;
        if (r10 == null) goto L25;
        r10.show();
    L25:
        com.yy.hiyo.bbs.widget.i r11 = this.l;
        if (r11 == null) goto L29;
        com.yy.hiyo.bbs.widget.i.y0(r11, false, 1, null);
        return;
    }

    @Override // com.yy.framework.core.ui.l.e
    public void o9(@Nullable com.yy.framework.core.ui.l r1) {
        setVisibility(4);
    }

    public void onBack() {
        com.yy.hiyo.bbs.widget.i r0 = this.l;
        if (r0 == null) goto L6;
        r0.j0();
        return;
    }

    public void s1() {
        com.yy.hiyo.bbs.bussiness.post.postdetail.comment.d r0 = this.i;
        if (r0 == null) goto L6;
        r0.u4();
        return;
    }

    public final void setPanelMaxHeight(int r2) {
        this.d.d.getLayoutParams().height = r2;
        requestLayout();
    }

    public final void setPanelSlideListener(@Nullable Function1<? super Integer, Unit> r1) {
        this.s = r1;
    }

    public final void setPanelStateListener(@Nullable Function1<? super Integer, Unit> r1) {
        this.t = r1;
    }

    public final void setPostDetailFrom(int r1) {
        this.q = r1;
    }

    @Override // com.yy.framework.core.ui.l.e
    public void t3(@Nullable com.yy.framework.core.ui.l r3) {
        u.X(new c(this), 0);
    }

    @Override // com.yy.framework.core.ui.l.e
    public /* synthetic */ void w5() {
        com.yy.framework.core.ui.m.a(this);
    }

    public void w6(@Nullable String r5, long r6) {
        if (com.yy.base.utils.r.e(r5) == true) goto L31;
        BasePostInfo r0 = this.o;
        if (r0 == null) goto L31;
        if (r0 == null) goto L8;
        String r1 = r0.getPostId();
    L10:
        if (Intrinsics.c(r1, r5) == false) goto L31;
        BasePostInfo r2 = this.o;
        if (r2 == null) goto L14;
        r2.getLiked();
    L14:
        BasePostInfo r3 = this.o;
        boolean r4 = false;
        if (r3 != null) goto L17;
    L19:
        BasePostInfo r7 = this.o;
        if (r7 == null) goto L23;
        r7.setLiked(!r4);
    L23:
        com.yy.hiyo.bbs.bussiness.post.postdetail.c r8 = this.b;
        Intrinsics.e(r5);
        r8.likeChanged(r5, r4, r6);
        com.yy.hiyo.bbs.bussiness.post.postdetail.like.b r9 = this.g;
        if (r9 == null) goto L35;
        if (r4 == false) goto L28;
        if (r9 == null) goto L36;
        r9.B3(com.yy.appbase.account.b.n());
        return;
    L36:
        return;
    L28:
        UserInfoKS r10 = ((g0) ServiceManagerProxy.c().U(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r10, "getInstance().getService…                        )");
        com.yy.hiyo.bbs.bussiness.post.postdetail.like.b r11 = this.g;
        if (r11 == null) goto L38;
        r11.u3(new com.yy.hiyo.bbs.base.bean.c0(r10, true));
        return;
    L38:
        return;
    L35:
        return;
    L17:
        if (r3.getLiked() != true) goto L19;
        r4 = true;
        goto L19
    L8:
        r1 = null;
    L31:
        com.yy.hiyo.bbs.bussiness.post.postdetail.comment.d r12 = this.i;
        if (r12 == null) goto L40;
        r12.Y3(r5, r6);
        return;
    }
}
