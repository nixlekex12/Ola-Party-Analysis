package com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.t;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.bbs.a1;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.c1;
import com.yy.hiyo.bbs.base.bean.e0;
import com.yy.hiyo.bbs.base.bean.g1;
import com.yy.hiyo.bbs.base.bean.m0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.o;
import com.yy.hiyo.bbs.base.bean.w0;
import com.yy.hiyo.bbs.base.callback.l;
import com.yy.hiyo.bbs.bussiness.common.a0;
import com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.SerializableWrapper;
import com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.TagDetailTabModel;
import com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p;
import com.yy.hiyo.bbs.h1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.ECode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class VideoTabPresenter extends p implements com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.a, t {

    @Nullable
    private w0 p;

    @Nullable
    private f q;

    @Nullable
    private b r;

    @NotNull
    private final kotlin.j s;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.e t;

    @NotNull
    private final kotlin.j u;

    @NotNull
    private final kotlin.j v;

    @NotNull
    private final u<com.yy.hiyo.bbs.bussiness.tag.bean.u<e0>> w;

    public static final class a implements l {
        final /* synthetic */ boolean a;
        final /* synthetic */ VideoTabPresenter b;

        a(boolean r1, VideoTabPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.bbs.base.callback.l
        public void a(@NotNull String r1, @Nullable String r2, int r3) {
            Intrinsics.checkNotNullParameter(r1, "pid");
            if (r3 != ECode.E_CODE_POST_NOT_EXIST.getValue()) goto L6;
            ToastUtils.l(this.b.p().getContext(), R.string.tips_post_deleted);
            return;
        }

        @Override // com.yy.hiyo.bbs.base.callback.l
        public void c(@NotNull String r3, long r4) {
            Intrinsics.checkNotNullParameter(r3, "pid");
            a0 r0 = new a0(r3, this.a, r4);
            z.i().l(y.b(a1.a.l(), r0));
        }
    }

    public VideoTabPresenter(@NotNull com.yy.hiyo.mvp.base.h r11, @NotNull String r12, int r13, @Nullable TagBean r14, @Nullable UserInfoKS r15, @Nullable w0 r16) {
        Intrinsics.checkNotNullParameter(r11, "mvpContext");
        Intrinsics.checkNotNullParameter(r12, "tagId");
        super(r11, r12, r13, r14, r15, null, 32, null);
        this.p = r16;
        this.s = kotlin.k.b(new VideoTabPresenter$mRefreshRunnable$2(this));
        this.u = kotlin.k.b(new VideoTabPresenter$postListLoader$2(this));
        this.v = kotlin.k.b(new VideoTabPresenter$postDetailExitCallback$2(this));
        this.w = new i(this);
    }

    private final void D(final com.yy.hiyo.bbs.bussiness.tag.bean.u<e0> r5) {
        final f r0 = this.q;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r5.a().isEmpty() == false) goto L8;
        r0.showError();
        return;
    L8:
        if (o() == true) goto L10;
        com.yy.base.taskexecutor.u.X(new j(r0, r5), 200);
        return;
    L10:
        r0.setData(r5.a());
    }

    public static /* synthetic */ void G(VideoTabPresenter r0, com.yy.hiyo.bbs.bussiness.tag.bean.u r1) {
        V(r0, r1);
    }

    public static /* synthetic */ void H(f r0, com.yy.hiyo.bbs.bussiness.tag.bean.u r1) {
        W(r0, r1);
    }

    public static /* synthetic */ void I(VideoTabPresenter r0, com.yy.hiyo.bbs.bussiness.tag.bean.u r1) {
        Q(r0, r1);
    }

    public static /* synthetic */ void J(VideoTabPresenter r0, List r1) {
        R(r0, r1);
    }

    public static final /* synthetic */ f K(VideoTabPresenter r0) {
        return r0.q;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.e L(VideoTabPresenter r0) {
        return r0.t;
    }

    public static final /* synthetic */ void M(VideoTabPresenter r0, com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.e r1) {
        r0.t = r1;
    }

    private final Runnable N() {
        return (Runnable) this.s.getValue();
    }

    private final VideoTabPresenter$postDetailExitCallback$2.a O() {
        return (VideoTabPresenter$postDetailExitCallback$2.a) this.v.getValue();
    }

    private final VideoTabPresenter$postListLoader$2.a P() {
        return (VideoTabPresenter$postListLoader$2.a) this.u.getValue();
    }

    private static final void Q(VideoTabPresenter r1, com.yy.hiyo.bbs.bussiness.tag.bean.u r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L6;
        r1.D(r2);
        return;
    }

    private static final void R(VideoTabPresenter r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L8;
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.d r3 = r1.j();
        if (r3 == null) goto L9;
        r3.b(r2);
        return;
    L9:
        return;
    }

    private final boolean S() {
        com.yy.hiyo.bbs.base.bean.b r0 = ((com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.g.class)).w1().f();
        if (r0 == null) goto L9;
        SparseArray<c1> r1 = r0.y();
        if (r1 == null) goto L9;
        c1 r2 = r1.get(3);
        if (r2 == null) goto L9;
        Boolean r3 = Boolean.valueOf(r2.b());
    L11:
        return com.yy.appbase.extension.a.a(r3);
    L9:
        r3 = null;
        goto L11
    }

    private final void U(BasePostInfo r6) {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(r6.getCreatorUid());
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
        r0.setSource(17);
        r0.setPostInfo(r6);
        v.r().d(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, 1, -1, r0);
        com.yy.hiyo.bbs.base.bean.a0 r1 = new com.yy.hiyo.bbs.base.bean.a0();
        r1.a = 3;
        r1.b = r6.getPostId();
        r1.c = r6.getToken();
        com.yy.hiyo.bbs.base.service.b r7 = (com.yy.hiyo.bbs.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.b.class);
        if (r7 == null) goto L6;
        r7.f3(r1);
        return;
    }

    private static final void V(VideoTabPresenter r4, com.yy.hiyo.bbs.bussiness.tag.bean.u r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r5 == null) goto L22;
        f r0 = r4.q;
        if (r0 == null) goto L7;
        r0.C3(r5.a());
    L7:
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.e r6 = r4.t;
        if (r6 == null) goto L23;
        ArrayList r1 = new ArrayList();
        Iterator r2 = r5.a().iterator();
    L11:
        if (r2.hasNext() == false) goto L15;
        e0 r3 = (e0) r2.next();
        if ((r3 instanceof BasePostInfo) == false) goto L11;
        r1.add(r3);
        goto L11
    L15:
        r6.Qb(new com.yy.hiyo.bbs.bussiness.common.a(r1, r5.b().e()));
        return;
    L23:
        return;
    }

    private static final void W(f r1, com.yy.hiyo.bbs.bussiness.tag.bean.u r2) {
        Intrinsics.checkNotNullParameter(r1, "$this_run");
        Intrinsics.checkNotNullParameter(r2, "$pageData");
        r1.setData(r2.a());
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.a
    public void a(@NotNull BasePostInfo r6) {
        Intrinsics.checkNotNullParameter(r6, "postInfo");
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.C0726a.a;
        Bundle r1 = new Bundle();
        r1.putString("bbs_post_detail_postid", r6.getPostId());
        r1.putBoolean("bbs_post_detail_entry_video", true);
        r1.putSerializable("bbs_post_detail_entry_sup_loadmore_video", Boolean.TRUE);
        r1.putSerializable("bbs_post_detail_postinfo", r6);
        r1.putInt("bbs_post_detail_from", 3);
        if (S() == false) goto L15;
        ArrayList r7 = new ArrayList();
        f r2 = this.q;
        if (r2 == null) goto L14;
        List<e0> r3 = r2.getData();
        if (r3 == null) goto L14;
        Iterator<T> r4 = r3.iterator();
    L10:
        if (r4.hasNext() == false) goto L14;
        e0 r5 = (e0) r4.next();
        if ((r5 instanceof BasePostInfo) == false) goto L10;
        r7.add(r5);
    L14:
        r1.putSerializable("bbs_post_detail_post_list", r7);
    L15:
        r1.putSerializable("bbs_post_detail_post_list_callback", new SerializableWrapper(P()));
        r1.putSerializable("bbs_post_detail_exit_callback", new SerializableWrapper(O()));
        r0.setData(r1);
        v.r().v(r0);
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.a
    public void b(@NotNull BasePostInfo r9) {
        Intrinsics.checkNotNullParameter(r9, "mInfo");
        if (TextUtils.isEmpty(r9.getCid()) == false) goto L5;
        U(r9);
    L10:
        f r0 = this.q;
        if (r0 == null) goto L15;
        List<e0> r1 = r0.getData();
        if (r1 == null) goto L15;
        int r4 = r1.indexOf(r9);
    L16:
        b1.w0(b1.a, 3, r9, r4, 0, 8, null);
        return;
    L15:
        r4 = -1;
        goto L16
    L5:
        String r2 = r9.getCid();
        String r3 = r9.getPostId();
        String r5 = r9.getToken();
        Long r6 = r9.getCreatorUid();
        Intrinsics.e(r6);
        long r7 = r6.longValue();
        com.yy.hiyo.bbs.base.d r8 = com.yy.hiyo.bbs.base.d.a;
        EnterParam.b r10 = EnterParam.of(r2, r3, r5, r7, r8.b(3)).Z(41);
        Long r11 = r9.getCreatorUid();
        if (r11 == null) goto L8;
        String r12 = r11.toString();
    L9:
        EnterParam r13 = r10.o0("follow_uid", r12).V();
        Message r14 = Message.obtain();
        r14.what = com.yy.appbase.a.d.f;
        r14.obj = r13;
        v.r().v(r14);
        b1.a.u(r9.getPostId(), String.valueOf(r9.getCreatorUid()), r8.b(3));
        goto L10
    L8:
        r12 = null;
        goto L9
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p, com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c
    public void l() {
        y(false);
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.video.a
    public void like(@NotNull String r3, boolean r4, @Nullable m0 r5) {
        Intrinsics.checkNotNullParameter(r3, "postId");
        if (this.r != null) goto L5;
        this.r = new b();
    L5:
        b r0 = this.r;
        if (r0 == null) goto L9;
        r0.b(r3, r4, r5, new a(r4, this));
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.a
    public void loadMore() {
        TagDetailTabModel r0 = n();
        if (r0 == null) goto L6;
        r0.v();
        return;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r4) {
        h1 r0 = null;
        if (r4 == null) goto L5;
        Integer r1 = Integer.valueOf(r4.a);
    L6:
        int r2 = a1.a.m();
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.intValue() != r2) goto L27;
        Object r5 = r4.b;
        if ((r5 instanceof h1) == false) goto L14;
        r0 = (h1) r5;
    L14:
        if (r0 != null) goto L16;
        return;
    L16:
        if (r0.a() == 3) goto L18;
        return;
    L18:
        if (r0.c() != 2) goto L30;
        BasePostInfo r6 = r0.b();
        if (r6 != null) goto L22;
        return;
    L22:
        if (o.i(r6) == null) goto L32;
        f r3 = this.q;
        if (r3 == null) goto L33;
        r3.u3(r6);
        return;
    L33:
        return;
    L32:
        return;
    L30:
        return;
    L27:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p, com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c
    public void onDetached() {
        super.onDetached();
        this.t = null;
        TagDetailTabModel r1 = n();
        if (r1 == null) goto L7;
        androidx.lifecycle.t<com.yy.hiyo.bbs.bussiness.tag.bean.u<e0>> r2 = r1.n();
        if (r2 == null) goto L7;
        r2.o(this.w);
    L7:
        z.i().t(a1.a.m(), this);
        com.yy.base.taskexecutor.u.Z(N());
        f r3 = this.q;
        if (r3 == null) goto L10;
        r3.D3();
    L10:
        this.q = null;
        A(null);
        B(false);
        z(null);
        y(true);
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p, com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c
    public void onPageHide() {
        f r0 = this.q;
        if (r0 == null) goto L6;
        r0.onPageHide();
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p, com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c
    public void onPageShow() {
        B(true);
        f r0 = this.q;
        if (r0 == null) goto L6;
        r0.onPageShow();
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.a
    public void refresh() {
        TagDetailTabModel r0 = n();
        if (r0 == null) goto L6;
        r0.s(q(), true);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p
    protected void s() {
        TagDetailTabModel r0 = new TagDetailTabModel(r(), k());
        r0.w(q());
        com.yy.hiyo.bbs.base.service.d r1 = (com.yy.hiyo.bbs.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.d.class);
        if (r1 == null) goto L5;
        boolean r2 = r1.iz(new g1(q()));
    L6:
        r0.x(r2);
        r0.p().j(p().G2(), new g(this));
        r0.n().k(this.w);
        r0.m().j(p().G2(), new h(this));
        if (m() == null) goto L11;
        com.yy.hiyo.bbs.bussiness.tag.bean.u<e0> r3 = m();
        if (r3 == null) goto L12;
        r0.y(r3.b());
        D(r3);
    L12:
        A(r0);
        return;
    L11:
        TagDetailTabModel.t(r0, q(), false, 2, null);
        goto L12
    L5:
        r2 = true;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p
    @Nullable
    public com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.b w() {
        f r0 = new f(p().getContext(), this);
        w0 r2 = this.p;
        if (r2 == null) goto L5;
        BasePostInfo r3 = r2.d();
    L6:
        r0.setVideoItemShowHandler(new com.yy.hiyo.bbs.bussiness.tag.tagdetail.l(r3));
        this.q = r0;
        s();
        z.i().p(a1.a.m(), this);
        return this.q;
    L5:
        r3 = null;
        goto L6
    }
}
