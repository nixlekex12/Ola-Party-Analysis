package com.yy.hiyo.bbs.bussiness.post.postdetail.v2.presenters;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.audioplay.g;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.i0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q0;
import com.yy.appbase.unifyconfig.config.r0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.bbs.a1;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.m0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommonPostItemInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.KtvSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.o;
import com.yy.hiyo.bbs.base.bean.w0;
import com.yy.hiyo.bbs.base.callback.i;
import com.yy.hiyo.bbs.base.callback.l;
import com.yy.hiyo.bbs.bussiness.common.a0;
import com.yy.hiyo.bbs.bussiness.post.postmore.PostItemMoreManager;
import com.yy.hiyo.bbs.bussiness.publish.n0;
import com.yy.hiyo.bbs.widget.DoubleClickToLikeRelativeLayout;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.KTVPlayerInfo;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.hiyo.videorecord.p;
import com.yy.webservice.WebEnvSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.entity.SourceType;
import net.ihago.bbs.srv.mgr.ECode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class PostDetailEventPresenter extends BasePresenter<h> implements com.yy.hiyo.bbs.bussiness.post.postitem.view.a, com.yy.appbase.service.audioplay.f {

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.post.postitem.e a;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b b;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.post.postdetail.b c;
    private int d;
    private int f;
    private int g;

    @Nullable
    private BasePostInfo h;

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.h i;

    @Nullable
    private PostItemMoreManager j;

    @Nullable
    private com.yy.hiyo.share.base.bean.c k;
    private long l;
    private boolean m;

    @NotNull
    private final t n;

    @NotNull
    private final Runnable o;

    public static final class a implements com.yy.hiyo.camera.base.photo.a {
        private long a;
        final /* synthetic */ PostDetailEventPresenter b;

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.post.postdetail.v2.presenters.PostDetailEventPresenter$a$a, reason: collision with other inner class name */
        public static final class C1102a implements DoubleClickToLikeRelativeLayout.b {
            final /* synthetic */ PostDetailEventPresenter a;

            C1102a(PostDetailEventPresenter r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.bbs.widget.DoubleClickToLikeRelativeLayout.b
            public void onDoubleClick() {
                this.a.l3();
            }
        }

        a(PostDetailEventPresenter r1) {
            this.b = r1;
        }

        @Override // com.yy.hiyo.camera.base.photo.a
        public void a() {
            this.a = System.currentTimeMillis();
        }

        @Override // com.yy.hiyo.camera.base.photo.a
        @NotNull
        public ViewGroup b(@NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r4, "container");
            Context r5 = r4.getContext();
            Intrinsics.checkNotNullExpressionValue(r5, "container.context");
            DoubleClickToLikeRelativeLayout r0 = new DoubleClickToLikeRelativeLayout(r5, null, 2, null);
            r0.setMOnClickBack(new C1102a(this.b));
            return r0;
        }

        @Override // com.yy.hiyo.camera.base.photo.a
        public void c() {
            if (this.a <= 0) goto L9;
            BasePostInfo r5 = this.b.gf();
            if (r5 != null) goto L7;
            return;
        L7:
            b1.a.H0(r5, this.b.Md(), System.currentTimeMillis() - this.a, this.b.getPostDetailFrom());
            this.a = 0;
            return;
        }
    }

    public static final class b implements l {
        final /* synthetic */ boolean a;
        final /* synthetic */ long b;
        final /* synthetic */ PostDetailEventPresenter c;

        b(boolean r1, long r2, PostDetailEventPresenter r4) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
        }

        @Override // com.yy.hiyo.bbs.base.callback.l
        public void a(@NotNull String r1, @Nullable String r2, int r3) {
            Intrinsics.checkNotNullParameter(r1, "pid");
            if (r3 != ECode.E_CODE_POST_NOT_EXIST.getValue()) goto L6;
            ToastUtils.l(this.c.getMvpContext().getContext(), R.string.tips_post_deleted);
            return;
        }

        @Override // com.yy.hiyo.bbs.base.callback.l
        public void c(@NotNull String r10, long r11) {
            Intrinsics.checkNotNullParameter(r10, "pid");
            a0 r0 = new a0(r10, this.a, r11, false, this.b);
            z.i().l(y.b(a1.a.l(), r0));
        }
    }

    public static final class c implements l {
        final /* synthetic */ boolean a;
        final /* synthetic */ long b;
        final /* synthetic */ PostDetailEventPresenter c;

        c(boolean r1, long r2, PostDetailEventPresenter r4) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
        }

        @Override // com.yy.hiyo.bbs.base.callback.l
        public void a(@NotNull String r1, @Nullable String r2, int r3) {
            Intrinsics.checkNotNullParameter(r1, "pid");
            if (r3 != ECode.E_CODE_POST_NOT_EXIST.getValue()) goto L6;
            ToastUtils.l(this.c.getMvpContext().getContext(), R.string.tips_post_deleted);
            return;
        }

        @Override // com.yy.hiyo.bbs.base.callback.l
        public void c(@NotNull String r10, long r11) {
            Intrinsics.checkNotNullParameter(r10, "pid");
            a0 r0 = new a0(r10, this.a, r11, true, this.b);
            z.i().l(y.b(a1.a.l(), r0));
        }
    }

    public static final class d implements p {
        final /* synthetic */ PostDetailEventPresenter a;

        public static final class a implements DoubleClickToLikeRelativeLayout.b {
            final /* synthetic */ PostDetailEventPresenter a;

            a(PostDetailEventPresenter r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.bbs.widget.DoubleClickToLikeRelativeLayout.b
            public void onDoubleClick() {
                this.a.l3();
            }
        }

        d(PostDetailEventPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.videorecord.p
        @NotNull
        public ViewGroup b(@NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r4, "container");
            Context r5 = r4.getContext();
            Intrinsics.checkNotNullExpressionValue(r5, "container.context");
            DoubleClickToLikeRelativeLayout r0 = new DoubleClickToLikeRelativeLayout(r5, null, 2, null);
            r0.setMOnClickBack(new a(this.a));
            return r0;
        }
    }

    public static final class e implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ BasePostInfo a;

        e(BasePostInfo r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r4) {
            Intrinsics.checkNotNullParameter(r4, "permission");
            Message r5 = Message.obtain();
            Bundle r0 = new Bundle();
            r0.putString("city", this.a.getLocation());
            if (this.a.getToken() != null) goto L5;
            String r1 = "";
        L6:
            r0.putString("token", r1);
            r0.putBoolean("isFromList", false);
            r0.putInt("source", 2);
            r5.setData(r0);
            r5.what = com.yy.appbase.a.C0726a.j;
            v.r().v(r5);
            return;
        L5:
            r1 = this.a.getToken();
            goto L6
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r4) {
            Intrinsics.checkNotNullParameter(r4, "permission");
            Message r5 = Message.obtain();
            Bundle r0 = new Bundle();
            r0.putString("city", this.a.getLocation());
            if (this.a.getToken() != null) goto L5;
            String r1 = "";
        L6:
            r0.putString("token", r1);
            r0.putBoolean("isFromList", false);
            r0.putInt("source", 2);
            r5.setData(r0);
            r5.what = com.yy.appbase.a.C0726a.j;
            v.r().v(r5);
            return;
        L5:
            r1 = this.a.getToken();
            goto L6
        }
    }

    public static final class f implements i {
        final /* synthetic */ TagBean a;
        final /* synthetic */ PostDetailEventPresenter b;

        f(TagBean r1, PostDetailEventPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.bbs.base.callback.i
        public void a(@NotNull com.yy.hiyo.bbs.base.bean.a1 r4) {
            Intrinsics.checkNotNullParameter(r4, "topic");
            m.l("BasePost", "getTopicInfo success topicInfo: " + r4, new Object[0]);
            this.a.setMTopicId(r4.a());
            com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b r0 = this.b.m712if();
            if (r0 == null) goto L6;
            r0.m0(r4);
            return;
        }

        @Override // com.yy.hiyo.bbs.base.callback.i
        public void onError() {
            m.l("BasePost", "getTopicInfo fail", new Object[0]);
        }
    }

    public PostDetailEventPresenter() {
        this.a = new com.yy.hiyo.bbs.bussiness.post.postitem.e();
        this.d = 1;
        this.f = -1;
        this.g = -1;
        this.n = new com.yy.hiyo.bbs.bussiness.post.postdetail.v2.presenters.c(this);
        this.o = new com.yy.hiyo.bbs.bussiness.post.postdetail.v2.presenters.d(this);
    }

    private static final void Af(PostDetailEventPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.cf();
    }

    private static final void Cf(PostDetailEventPresenter r1, boolean r2, com.yy.hiyo.share.base.bean.c r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.k = r3;
        if (r3 == null) goto L8;
        com.yy.hiyo.bbs.util.a.a.b();
        com.yy.hiyo.bbs.bussiness.post.postdetail.b r4 = r1.c;
        if (r4 == null) goto L9;
        r4.P(r3, r2);
        return;
    L9:
        return;
    }

    public static /* synthetic */ void Xe(PostDetailEventPresenter r0) {
        Af(r0);
    }

    public static /* synthetic */ void Ye(PostDetailEventPresenter r0, y r1) {
        qf(r0, r1);
    }

    public static /* synthetic */ void Ze(PostDetailEventPresenter r0) {
        rf(r0);
    }

    public static /* synthetic */ void af(PostDetailEventPresenter r0) {
        zf(r0);
    }

    public static /* synthetic */ void bf(PostDetailEventPresenter r0, boolean r1, com.yy.hiyo.share.base.bean.c r2) {
        Cf(r0, r1, r2);
    }

    private final void cf() {
        BasePostInfo r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        z.i().l(y.b(a1.a.i(), r0.getPostId()));
    }

    private final void ef(String r3, boolean r4, m0 r5, long r6) {
        this.a.h(r3, r4, r5, new b(r4, r6, this));
    }

    private final g ff() {
        c0 r0 = ServiceManagerProxy.c();
        if (r0 != null) goto L7;
        return null;
    L7:
        return (g) r0.U(g.class);
    }

    private final void jf(String r4) {
        if (r4 == null) goto L17;
        BasePostInfo r0 = this.h;
        boolean r1 = false;
        if (r0 == null) goto L12;
        Integer r2 = r0.getSource();
        int r3 = SourceType.VIDEO_EXPORT.getValue();
        if (r2 == null) goto L12;
        if (r2.intValue() != r3) goto L12;
        r1 = true;
    L12:
        if (r1 == false) goto L14;
        StringBuilder r5 = new StringBuilder();
        r5.append(com.yy.base.env.a.a());
        String r6 = "bbs/post/publishtool?focus_tab=video&songId=";
    L15:
        r5.append(r6);
        r5.append(r4);
        String r7 = r5.toString();
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r7);
        b1.a.Z();
        return;
    L14:
        r5 = new StringBuilder();
        r5.append(com.yy.base.env.a.a());
        r6 = "bbs/post/publishtool?focus_tab=mtv&songId=";
        goto L15
    }

    private final void kf(Long r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        Bundle r0 = new Bundle();
        Message r1 = Message.obtain();
        r1.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        r0.putLong("target_uid", r5.longValue());
        r0.putSerializable("im_post", this.h);
        r0.putInt("im_page_scene", 3);
        r1.setData(r0);
        v.r().n(r1);
    }

    private final void lf(boolean r6, Integer r7) {
        BasePostInfo r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.C0726a.a;
        Bundle r2 = new Bundle();
        r2.putString("bbs_post_detail_postid", r0.getPostId());
        r2.putSerializable("bbs_post_detail_postinfo", r0);
        r2.putBoolean("bbs_post_detail_show_ime", r6);
        r2.putInt("bbs_post_detail_from", this.f);
        if (r7 == null) goto L8;
        r2.putInt("default_tab", r7.intValue());
    L8:
        r1.setData(r2);
        v.r().v(r1);
    }

    private final void mf() {
        ProfileReportBean r0 = new ProfileReportBean();
        BasePostInfo r1 = this.h;
        if (r1 != null) goto L5;
        return;
    L5:
        r0.setUid(r1.getCreatorUid());
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
        r0.setSource(17);
        r0.setPostInfo(r1);
        v.r().d(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, 1, -1, r0);
        com.yy.hiyo.bbs.base.bean.a0 r2 = new com.yy.hiyo.bbs.base.bean.a0();
        r2.a = this.f;
        r2.b = r1.getPostId();
        r2.c = r1.getToken();
        com.yy.hiyo.bbs.base.service.b r3 = (com.yy.hiyo.bbs.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.b.class);
        if (r3 == null) goto L9;
        r3.f3(r2);
        return;
    }

    private final void nf(String r10) {
        v r0 = v.r();
        int r1 = com.yy.appbase.a.s.a;
        w0 r8 = new w0(r10, 1, false, 4, null);
        r8.f(this.h);
        Unit r11 = Unit.a;
        r0.e(r1, r8);
    }

    private static final void qf(PostDetailEventPresenter r8, y r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        boolean r0 = true;
        if (r9 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        String r3 = null;
        if (r2 == false) goto L51;
        Object r10 = r9.b;
        if ((r10 instanceof a0) == false) goto L74;
        BasePostInfo r1 = r8.h;
        if (r1 == null) goto L15;
        r3 = r1.getRootId();
    L15:
        a0 r11 = (a0) r10;
        if (r.k(r3, r11.d()) == false) goto L75;
        BasePostInfo r4 = r8.h;
        Intrinsics.e(r4);
        r4.setLiked(r11.b());
        BasePostInfo r5 = r8.h;
        Intrinsics.e(r5);
        r5.setLikeCnt(Long.valueOf(r11.c()));
        ArrayList r6 = new ArrayList();
        BasePostInfo r7 = r8.h;
        Intrinsics.e(r7);
        if (r7.getLikedUsers() == null) goto L21;
        BasePostInfo r12 = r8.h;
        Intrinsics.e(r12);
        List<UserInfoKS> r13 = r12.getLikedUsers();
        Intrinsics.e(r13);
        r6.addAll(r13);
    L21:
        if (r11.b() == false) goto L23;
        UserInfoKS r14 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r14, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
        r6.add(0, r14);
    L24:
        BasePostInfo r15 = r8.h;
        if (r15 == null) goto L29;
        r15.setLikedUsers(r6);
    L29:
        if (r11.e() == false) goto L37;
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b r16 = r8.b;
        if (r16 == null) goto L45;
        boolean r17 = r11.b();
        long r18 = r11.c();
        List r19 = kotlin.collections.r.N0(r6, 3);
        ArrayList r20 = new ArrayList(kotlin.collections.r.w(r19, 10));
        Iterator r21 = r19.iterator();
    L34:
        if (r21.hasNext() == false) goto L36;
        r20.add(((UserInfoKS) r21.next()).avatar);
        goto L34
    L36:
        r16.h0(r17, r18, r20);
    L45:
        if (r11.b() == false) goto L76;
        long r22 = r8.l;
        if (r22 > 0) goto L49;
        return;
    L49:
        if (r22 != r11.a()) goto L78;
        r8.Bf(false);
        return;
    L78:
        return;
    L76:
        return;
    L37:
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b r23 = r8.b;
        if (r23 == null) goto L45;
        boolean r24 = r11.b();
        long r25 = r11.c();
        List r26 = kotlin.collections.r.N0(r6, 3);
        ArrayList r27 = new ArrayList(kotlin.collections.r.w(r26, 10));
        Iterator r28 = r26.iterator();
    L41:
        if (r28.hasNext() == false) goto L43;
        r27.add(((UserInfoKS) r28.next()).avatar);
        goto L41
    L43:
        r23.l0(r24, r25, r27);
        goto L45
    L23:
        kotlin.collections.r.H(r6, PostDetailEventPresenter$mNotify$1$1.INSTANCE);
        goto L24
    L75:
        return;
    L74:
        return;
    L51:
        if (r9 != null) goto L53;
    L55:
        r0 = false;
    L56:
        if (r0 == false) goto L80;
        Object r29 = r9.b;
        if ((r29 instanceof com.yy.hiyo.bbs.bussiness.common.y) == false) goto L81;
        BasePostInfo r30 = r8.h;
        if (r30 == null) goto L62;
        r3 = r30.getRootId();
    L62:
        com.yy.hiyo.bbs.bussiness.common.y r31 = (com.yy.hiyo.bbs.bussiness.common.y) r29;
        if (r.k(r3, r31.b()) == false) goto L82;
        BasePostInfo r32 = r8.h;
        if (r32 == null) goto L68;
        r32.setReplyCnt(Long.valueOf(r31.a()));
    L68:
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b r33 = r8.b;
        if (r33 == null) goto L83;
        r33.o0(r31.a());
        return;
    L83:
        return;
    L82:
        return;
    L81:
        return;
    L80:
        return;
    L53:
        if (r9.a != a1.a.h()) goto L55;
    L5:
        if (r9.a != a1.a.l()) goto L7;
        r2 = true;
        goto L8
    }

    private static final void rf(PostDetailEventPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Bf(true);
    }

    private final void yf() {
        if (this.i != null) goto L5;
        this.i = new com.yy.framework.core.ui.dialog.frame.h(getMvpContext().getContext());
    L5:
        ArrayList r0 = new ArrayList();
        r0.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.btn_post_publish_close_dialog_save), new com.yy.hiyo.bbs.bussiness.post.postdetail.v2.presenters.a(this)));
        r0.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.btn_post_publish_close_dialog_delete), new com.yy.hiyo.bbs.bussiness.post.postdetail.v2.presenters.b(this)));
        com.yy.framework.core.ui.dialog.frame.h r1 = this.i;
        if (r1 == null) goto L9;
        r1.v(r0, true, true);
        return;
    }

    private static final void zf(PostDetailEventPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        n0.j.a().I();
        r1.cf();
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void A2() {
        BasePostInfo r0 = this.h;
        if (r0 == null) goto L5;
        this.a.v(r0, this.k, Md());
    L5:
        com.yy.hiyo.bbs.bussiness.share.helper.d.a.d();
        if (Md() != 1) goto L9;
        String r1 = "2";
    L12:
        b1.a.d1(this.h, this.k, r1);
        return;
    L9:
        if (Md() != 3) goto L11;
        r1 = "3";
        goto L12
    L11:
        r1 = "1";
        goto L12
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void B8() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.l(this);
        BasePostInfo r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        PostItemMoreManager r1 = this.j;
        if (r1 != null) goto L8;
        this.j = new PostItemMoreManager(getMvpContext().getContext(), r0, this.d);
    L10:
        PostItemMoreManager r2 = this.j;
        if (r2 == null) goto L13;
        r2.B0(this.g);
    L13:
        PostItemMoreManager r3 = this.j;
        if (r3 == null) goto L17;
        r3.G0(PostItemMoreManager.FollowType.USER);
        return;
    L17:
        return;
    L8:
        if (r1 == null) goto L10;
        r1.b1(r0);
        goto L10
    }

    public final void Bf(final boolean r9) {
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b r0 = this.b;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L10;
        return;
    L10:
        com.yy.appbase.unifyconfig.config.a r2 = UnifyConfig.INSTANCE.getConfigData(BssCode.BBS_SHARE_CONFIG);
        if ((r2 instanceof q0) == false) goto L30;
        r0 r3 = ((q0) r2).a();
        if (r3 != null) goto L15;
        return;
    L15:
        if (r3.a() == false) goto L32;
        if (r9 == true) goto L22;
        if (com.yy.hiyo.bbs.bussiness.share.helper.d.a.q() == false) goto L22;
        this.k = null;
        return;
    L22:
        if (r3.c() <= 0) goto L27;
        com.yy.hiyo.share.base.bean.c r4 = new com.yy.hiyo.share.base.bean.c(0, "", "", r3.c());
        com.yy.hiyo.bbs.util.a.a.b();
        this.k = r4;
        com.yy.hiyo.bbs.bussiness.post.postdetail.b r5 = this.c;
        if (r5 == null) goto L29;
        r5.P(r4, r9);
        return;
    L29:
        return;
    L27:
        com.yy.hiyo.bbs.bussiness.share.helper.d.a.f(new com.yy.hiyo.bbs.bussiness.post.postdetail.v2.presenters.e(this, r9));
        return;
    L32:
        return;
    L30:
        return;
    L5:
        if (r0.w0() != true) goto L7;
        goto L7
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void C5(@Nullable KtvSectionInfo r6) {
        if ((this.h instanceof CommonPostItemInfo) == false) goto L75;
        String r0 = null;
        if (r6 == null) goto L7;
        String r1 = r6.getMAudioUrl();
    L9:
        if (r.e(r1) == true) goto L76;
        com.yy.hiyo.voice.base.voiceprogressbar.i r2 = new com.yy.hiyo.voice.base.voiceprogressbar.i();
        if (r6 == null) goto L13;
        r2.k(r6.getMSongName());
        r2.h(r6.getMOriginSinger());
        r2.j(r6.getMSongId());
        r2.g(r6.getMLyricUrl());
        r2.i(r6.getMCoverUrl());
        r2.l(r6.getMAudioUrl());
    L13:
        ((com.yy.hiyo.voice.base.voiceprogressbar.b) ServiceManagerProxy.getService(com.yy.hiyo.voice.base.voiceprogressbar.b.class)).BC(r2);
        g r3 = ff();
        if (r3 == null) goto L16;
        String r4 = r3.zf();
    L17:
        if (r6 == null) goto L19;
        String r5 = r6.getMAudioUrl();
    L21:
        if (Intrinsics.c(r4, r5) == false) goto L48;
        g r7 = ff();
        if (r7 != null) goto L25;
    L27:
        boolean r8 = false;
    L28:
        if (r8 == false) goto L48;
        g r9 = ff();
        if (r9 != null) goto L32;
    L34:
        boolean r10 = false;
    L35:
        if (r10 == false) goto L42;
        g r11 = ff();
        if (r11 == null) goto L39;
        r11.pause();
    L39:
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b r12 = this.b;
        if (r12 == null) goto L77;
        r12.setKtvPlayView(false);
        return;
    L77:
        return;
    L42:
        g r13 = ff();
        if (r13 == null) goto L45;
        r13.resume();
    L45:
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b r14 = this.b;
        if (r14 == null) goto L79;
        r14.setKtvPlayView(true);
        return;
    L79:
        return;
    L32:
        if (r9.P2() != 3) goto L34;
        r10 = true;
        goto L35
    L25:
        if (r7.my() != this.d) goto L27;
        r8 = true;
    L48:
        g r15 = ff();
        if (r15 == null) goto L51;
        r15.S8(this);
    L51:
        g r16 = ff();
        if (r16 == null) goto L54;
        r16.X9(this.d);
    L54:
        g r17 = ff();
        if (r17 == null) goto L60;
        if (r6 == null) goto L58;
        String r18 = r6.getMAudioUrl();
    L59:
        r17.play(r18);
        goto L60
    L58:
        r18 = null;
    L60:
        g r19 = ff();
        if (r19 == null) goto L63;
        r19.CA();
    L63:
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b r20 = this.b;
        if (r20 == null) goto L66;
        r20.setKtvPlayView(true);
    L66:
        com.yy.hiyo.channel.base.l r21 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.l.class);
        if (r21 == null) goto L72;
        j r22 = r21.T0();
        if (r22 == null) goto L72;
        r0 = r22.e();
    L72:
        if (r.e(r0) == true) goto L81;
        v.r().d(com.yy.appbase.a.d.g, -1, -1, r0);
        return;
    L81:
        return;
    L19:
        r5 = null;
        goto L21
    L16:
        r4 = null;
        goto L17
    L76:
        return;
    L7:
        r1 = null;
        goto L9
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void F2() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.m(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void Fe() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.t(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void Gb() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.s(this);
        BasePostInfo r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        Integer r1 = r0.getPublishStatus();
        if (r1 != null) goto L9;
    L11:
        r0.setPublishStatus(1);
        n0.j.a().H();
        return;
    L9:
        if (r1.intValue() != 1) goto L11;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void I5() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.u(this);
        BasePostInfo r0 = this.h;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.getMTags() == null) goto L15;
        ArrayList<TagBean> r1 = r0.getMTags();
        Intrinsics.e(r1);
        if (r1.size() <= 0) goto L15;
        ArrayList<TagBean> r2 = r0.getMTags();
        if (r2 == null) goto L12;
        TagBean r3 = (TagBean) kotlin.collections.r.j0(r2);
    L13:
        if (r3 == null) goto L15;
        nf(r3.getMId());
        goto L15
    L12:
        r3 = null;
    L15:
        b1.a.J0(this.d, r0, this.g, this.f);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void J9() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.v(this);
        BasePostInfo r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        PostItemMoreManager r1 = this.j;
        if (r1 != null) goto L8;
        this.j = new PostItemMoreManager(getMvpContext().getContext(), r0, this.d);
    L10:
        PostItemMoreManager r2 = this.j;
        if (r2 == null) goto L13;
        r2.B0(this.g);
    L13:
        PostItemMoreManager r3 = this.j;
        if (r3 == null) goto L17;
        r3.G0(PostItemMoreManager.FollowType.NONE);
        return;
    L17:
        return;
    L8:
        if (r1 == null) goto L10;
        r1.b1(r0);
        goto L10
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void Ja() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.o(this);
        mf();
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void K7() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.w(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void Kd() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.y(this);
        WebEnvSettings r0 = new WebEnvSettings();
        r0.isShowBackBtn = false;
        r0.isFullScreen = true;
        r0.disablePullRefresh = true;
        r0.usePageTitle = false;
        r0.hideLastWindow = false;
        r0.hideTitleBar = true;
        r0.webWindowAnimator = false;
        r0.webViewBackgroundColor = x0.b(R.color.transparent);
        r0.url = UriProvider.t1();
        c0 r1 = ServiceManagerProxy.d();
        Intrinsics.e(r1);
        h0 r2 = (h0) r1.U(h0.class);
        if (r2 == null) goto L6;
        r2.loadUrl(r0);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public int Md() {
        return this.d;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void O2() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.A(this);
        BasePostInfo r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L10;
        com.yy.hiyo.bbs.base.service.h r2 = (com.yy.hiyo.bbs.base.service.h) r1.U(com.yy.hiyo.bbs.base.service.h.class);
        if (r2 == null) goto L10;
        r2.Ef(r0.getPostId());
    L10:
        b1 r3 = b1.a;
        String r4 = r0.getPostId();
        String r5 = "";
        if (r4 != null) goto L13;
        r4 = "";
    L13:
        ArrayList<TagBean> r6 = r0.getMTags();
        if (r6 == null) goto L19;
        TagBean r7 = (TagBean) kotlin.collections.r.j0(r6);
        if (r7 == null) goto L19;
        String r8 = r7.getMId();
        if (r8 == null) goto L19;
    L20:
        int r9 = this.d;
        String r10 = r0.getToken();
        if (r10 == null) goto L24;
        r5 = r10;
    L24:
        r3.I0(r4, r8, r9, r5);
        return;
    L19:
        r8 = "";
        goto L20
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void O7(@NotNull com.yy.hiyo.bbs.base.bean.sectioninfo.a r6) {
        Intrinsics.checkNotNullParameter(r6, "info");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.f(this, r6);
        BasePostInfo r0 = this.h;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r6.g() == 4) goto L8;
        com.yy.hiyo.bbs.base.bean.p r1 = new com.yy.hiyo.bbs.base.bean.p(r6.e(), r6.g(), r6.a());
        v.r().d(com.yy.appbase.a.C0726a.n, -1, -1, r1);
    L15:
        b1.a.d0(r0);
        return;
    L8:
        if (r.e(r6.b()) == true) goto L15;
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L15;
        i0 r3 = (i0) r2.U(i0.class);
        if (r3 == null) goto L15;
        r3.nO(r6.b());
        goto L15
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void Pd() {
        BasePostInfo r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        b1 r1 = b1.a;
        String r2 = r0.getPostId();
        String r3 = "";
        if (r2 != null) goto L8;
        r2 = "";
    L8:
        r1.U(r2, this.f);
        if (o.a(r0) == null) goto L11;
        com.yy.hiyo.bbs.base.bean.sectioninfo.a r4 = o.a(r0);
        Intrinsics.e(r4);
        Yc(r4);
        return;
    L11:
        VideoSectionInfo r5 = o.i(r0);
        String r6 = null;
        if (r5 == null) goto L14;
        String r7 = r5.getMMtvSongId();
    L16:
        if (CommonExtensionsKt.k(r7) == false) goto L31;
        String r8 = r0.getPostId();
        if (r8 == null) goto L21;
        r3 = r8;
    L21:
        VideoSectionInfo r9 = o.i(r0);
        if (r9 == null) goto L24;
        String r10 = r9.getMMtvSongId();
    L25:
        r1.V(r3, r10);
        VideoSectionInfo r11 = o.i(r0);
        if (r11 == null) goto L28;
        r6 = r11.getMMtvSongId();
    L28:
        jf(r6);
        return;
    L24:
        r10 = null;
        goto L25
    L31:
        return;
    L14:
        r7 = null;
        goto L16
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void Pe() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.q(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void Re(long r4) {
        if (r4 <= 0) goto L6;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.b(this, r4);
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r4));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
        r0.setSource(0);
        r0.setPostTab(true);
        v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r0);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void T1(@Nullable KtvSectionInfo r6) {
        BasePostInfo r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r6 == null) goto L12;
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.C0726a.g;
        Bundle r2 = new Bundle();
        r2.putString("songId", r6.getMSongId());
        r2.putString("songName", r6.getMSongName());
        r2.putString("songCover", r6.getMCoverUrl());
        r2.putString("originSinger", r6.getMOriginSinger());
        if (r6.getMSingerAvatar() != null) goto L9;
        String r7 = "";
    L10:
        r2.putString("playerAvatar", r7);
        r2.putString("postId", r0.getPostId());
        r1.setData(r2);
        v.r().v(r1);
        return;
    L9:
        r7 = r6.getMSingerAvatar();
        Intrinsics.e(r7);
        goto L10
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void Ua() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.g(this);
        BasePostInfo r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        kf(r0.getCreatorUid());
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void W5(@NotNull VideoSectionInfo r10) {
        Intrinsics.checkNotNullParameter(r10, "info");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.x(this, r10);
        BasePostInfo r3 = this.h;
        if (r3 != null) goto L5;
        return;
    L5:
        b1.a.k0(this.d, r3, this.g, "2", r10.getMUrl(), -1, this.f);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void Yc(@NotNull com.yy.hiyo.bbs.base.bean.sectioninfo.a r7) {
        Intrinsics.checkNotNullParameter(r7, "info");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.d(this, r7);
        BasePostInfo r1 = this.h;
        if (r1 != null) goto L6;
        return;
    L6:
        if (r7.g() == 4) goto L8;
        String r2 = r7.b() + "&openGameSource=18";
        if (r7.g() != 3) goto L17;
        r2 = com.yy.base.env.a.a() + "game/jumpGame?autoMatch=true&gameId=" + r7.a() + "&openGameSource=18";
    L17:
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r2);
        m.l("BasePost", "onClickBannerBtn, type=" + r7.g() + ", jumpLink=" + r2, new Object[0]);
    L18:
        b1.a.c0(r1);
        return;
    L8:
        if (r.e(r7.b()) == true) goto L18;
        c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L18;
        i0 r0 = (i0) r3.U(i0.class);
        if (r0 == null) goto L18;
        r0.nO(r7.b());
        goto L18
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void c0() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.h(this);
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b r0 = this.b;
        if (r0 == null) goto L6;
        r0.c0();
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void da() {
        com.yy.hiyo.share.base.bean.c r0 = this.k;
        if (r0 != null) goto L6;
        u7();
        return;
    L6:
        BasePostInfo r1 = this.h;
        if (r1 == null) goto L9;
        this.a.w(r1, r0, Md());
    L9:
        com.yy.hiyo.bbs.bussiness.share.helper.d.a.d();
        if (Md() != 1) goto L13;
        String r2 = "2";
    L16:
        b1.a.d1(this.h, r0, r2);
        return;
    L13:
        if (Md() != 3) goto L15;
        r2 = "3";
        goto L16
    L15:
        r2 = "1";
        goto L16
    }

    protected final void df(int r6, @NotNull List<PostImage> r7) {
        Intrinsics.checkNotNullParameter(r7, "imageList");
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putInt("index", r6);
        r1.putBoolean("disable_channel_miniview", false);
        ArrayList<String> r8 = new ArrayList();
        ArrayList<String> r2 = new ArrayList();
        Iterator<T> r9 = r7.iterator();
    L4:
        if (r9.hasNext() == false) goto L9;
        PostImage r3 = (PostImage) r9.next();
        String r4 = r3.getMUrl();
        if (r4 != null) goto L8;
        r4 = "";
    L8:
        r8.add(r4);
        r2.add(r3.getThumbnailUrl());
        goto L4
    L9:
        r1.putStringArrayList("photo_list", r8);
        r1.putStringArrayList("thumbnail_list", r2);
        r1.putBoolean("add_water_mark", true);
        r0.obj = new a(this);
        BasePostInfo r10 = this.h;
        if (r10 == null) goto L14;
        Long r11 = r10.getCreatorUid();
        if (r11 == null) goto L14;
        long r12 = r11.longValue();
    L15:
        r1.putLong("uid", r12);
        BasePostInfo r13 = this.h;
        if (r13 == null) goto L18;
        String r14 = r13.getCreatorNick();
    L19:
        r1.putString("watermark_nick", r14);
        r0.what = com.yy.framework.core.d.OPEN_WINDOW_PHOTO_FOR_POST;
        r0.setData(r1);
        v.r().v(r0);
        return;
    L18:
        r14 = null;
    L14:
        r12 = 0;
        goto L15
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    @Nullable
    public BasePostInfo g4() {
        return this.h;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public int getPostDetailFrom() {
        return this.f;
    }

    @Nullable
    public final BasePostInfo gf() {
        return this.h;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void h6(@NotNull VideoSectionInfo r5) {
        Intrinsics.checkNotNullParameter(r5, "info");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.i(this, r5);
        Bundle r0 = new Bundle();
        r0.putString(RemoteMessageConst.Notification.URL, r5.getMUrl());
        Integer r1 = r5.getMWidth();
        float r2 = 0.0f;
        if (r1 == null) goto L5;
        float r3 = r1.intValue();
    L6:
        r0.putFloat("width", r3);
        Integer r4 = r5.getMHeight();
        if (r4 == null) goto L9;
        r2 = r4.intValue();
    L9:
        r0.putFloat("height", r2);
        r0.putString("cover_url", r5.getMSnap());
        BasePostInfo r6 = this.h;
        if (r6 == null) goto L14;
        com.yy.hiyo.bbs.base.bean.sectioninfo.a r7 = o.a(r6);
        if (r7 == null) goto L14;
        r0.putString("jump_link", r7.b());
    L14:
        Message r8 = new Message();
        r8.what = com.yy.appbase.a.C;
        r8.setData(r0);
        r8.obj = new d(this);
        v.r().v(r8);
        z.i().l(y.a(a1.a.o()));
        return;
    L5:
        r3 = 0.0f;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void h8() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.c(this);
        BasePostInfo r0 = this.h;
        if (r0 != null) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r0.getCid()) == false) goto L8;
        mf();
    L37:
        b1.a.v0(this.d, r0, this.g, this.f);
        return;
    L8:
        int r1 = this.f;
        if (r1 != 1) goto L11;
        EntryInfo r2 = new EntryInfo(FirstEntType.FRIENDS, "5", "-1");
    L32:
        String r3 = r0.getCid();
        String r4 = r0.getPostId();
        String r5 = r0.getToken();
        Long r6 = r0.getCreatorUid();
        Intrinsics.e(r6);
        long r7 = r6.longValue();
        com.yy.hiyo.bbs.base.d r9 = com.yy.hiyo.bbs.base.d.a;
        EnterParam r8 = EnterParam.of(r3, r4, r5, r7, r9.b(1)).Z(41).a0(r2).V();
        Long r10 = r0.getCreatorUid();
        if (r10 == null) goto L35;
        long r11 = r10.longValue();
    L36:
        r8.enterUid = r11;
        r8.setExtra("follow_uid", String.valueOf(r11));
        Message r12 = Message.obtain();
        r12.what = com.yy.appbase.a.d.f;
        r12.obj = r8;
        v.r().v(r12);
        b1.a.u(r0.getPostId(), String.valueOf(r0.getCreatorUid()), r9.b(1));
        goto L37
    L35:
        r11 = 0;
        goto L36
    L11:
        if (r1 != 2) goto L13;
        r2 = new EntryInfo(FirstEntType.FRIENDS, "3", "3");
        goto L32
    L13:
        if (r1 != 3) goto L15;
        r2 = new EntryInfo(FirstEntType.FRIENDS, "1", "3");
        goto L32
    L15:
        if (r1 != 4) goto L17;
        r2 = new EntryInfo(FirstEntType.BIG_PROFILE_CARD, "3", "3");
        goto L32
    L17:
        if (r1 != 9) goto L19;
        r2 = new EntryInfo(FirstEntType.FRIENDS, "4", "3");
        goto L32
    L19:
        if (r1 != 13) goto L21;
    L26:
        r2 = new EntryInfo(FirstEntType.BIG_PROFILE_CARD, "6", "3");
        goto L32
    L21:
        if (r1 != 16) goto L23;
        r2 = new EntryInfo(FirstEntType.FRIENDS, "7", "3");
        goto L32
    L23:
        if (r1 == 21) goto L26;
        r2 = new EntryInfo(FirstEntType.FRIENDS, null, null, 6, null);
        goto L32
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void hb() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.k(this);
        lf(false, 0);
    }

    public final int hf() {
        return this.f;
    }

    @Nullable
    /* JADX INFO: renamed from: if, reason: not valid java name */
    public final com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b m712if() {
        return this.b;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void l3() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.k(this);
        BasePostInfo r2 = this.h;
        if (r2 != null) goto L6;
        return;
    L6:
        if (r.e(r2.getPostId()) == false) goto L8;
    L10:
        b1.a.s0(this.d, r2, this.g, !r2.getLiked(), this.f);
        return;
    L8:
        if (r2.getLiked() == true) goto L10;
        this.l = System.currentTimeMillis();
        String r4 = r2.getPostId();
        Intrinsics.e(r4);
        boolean r5 = !r2.getLiked();
        m0 r6 = new m0();
        r6.j(r2.getToken());
        r6.f(this.d);
        Unit r0 = Unit.a;
        ef(r4, r5, r6, this.l);
        goto L10
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void m6(@NotNull String r10) {
        Intrinsics.checkNotNullParameter(r10, "activityId");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.n(this, r10);
        BasePostInfo r3 = this.h;
        if (r3 == null) goto L11;
        b1 r0 = b1.a;
        int r2 = this.d;
        Intrinsics.e(r3);
        r0.k0(r2, r3, this.g, "1", "", -1, this.f);
        BasePostInfo r1 = this.h;
        if (r1 == null) goto L8;
        String r4 = r1.getPostId();
        if (r4 == null) goto L8;
    L9:
        r0.R1(r10, r4);
        return;
    L8:
        r4 = "";
        goto L9
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void mb(@NotNull BasePostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b r0 = this.b;
        if (r0 == null) goto L6;
        r0.A2(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void n6() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.k(this);
        BasePostInfo r2 = this.h;
        if (r2 != null) goto L6;
        return;
    L6:
        if (r.e(r2.getPostId()) == true) goto L8;
        this.l = System.currentTimeMillis();
        String r4 = r2.getPostId();
        Intrinsics.e(r4);
        boolean r5 = !r2.getLiked();
        m0 r6 = new m0();
        r6.j(r2.getToken());
        r6.f(this.d);
        Unit r0 = Unit.a;
        pf(r4, r5, r6, this.l);
    L8:
        b1.a.s0(this.d, r2, this.g, !r2.getLiked(), this.f);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void ob() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.r(this);
        yf();
    }

    @Override // androidx.lifecycle.d0
    protected void onCleared() {
        super.onCleared();
        u.Z(this.o);
    }

    @Override // com.yy.appbase.service.audioplay.f
    public void onDataCapture(@Nullable byte[] r1) {
        com.yy.appbase.service.audioplay.f.a.a(this, r1);
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        g r0 = ff();
        if (r0 == null) goto L5;
        r0.E9(this);
    L5:
        z r1 = z.i();
        a1 r2 = a1.a;
        r1.t(r2.l(), this.n);
        z.i().t(r2.h(), this.n);
    }

    @Override // com.yy.appbase.service.audioplay.f
    public void onDurationChanged(int r1) {
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onInit(@NotNull h r4) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.onInit(r4);
        z r5 = z.i();
        a1 r0 = a1.a;
        r5.p(r0.l(), this.n);
        z.i().p(r0.h(), this.n);
        g r6 = ff();
        if (r6 == null) goto L6;
        r6.S8(this);
        return;
    }

    @Override // com.yy.appbase.service.audioplay.f
    public void onPlayComplete() {
        g r0 = ff();
        String r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.zf();
    L6:
        BasePostInfo r3 = this.h;
        if (r3 == null) goto L12;
        KtvSectionInfo r4 = o.e(r3);
        if (r4 == null) goto L12;
        r1 = r4.getMAudioUrl();
    L12:
        if (Intrinsics.c(r2, r1) == false) goto L17;
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b r5 = this.b;
        if (r5 == null) goto L18;
        r5.setKtvPlayView(false);
        return;
    L18:
        return;
    L17:
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.appbase.service.audioplay.f
    public void onProgressChanged(int r1) {
    }

    @Override // com.yy.appbase.service.audioplay.f
    public void onStateChanged(int r11) {
        BasePostInfo r1 = this.h;
        if (r1 != null) goto L6;
        return;
    L6:
        if ((r1 instanceof CommonPostItemInfo) == false) goto L59;
        CommonPostItemInfo r2 = (CommonPostItemInfo) r1;
        if (r2.getKtvSectionInfo() == null) goto L60;
        g r3 = ff();
        String r4 = null;
        if (r3 == null) goto L12;
        String r5 = r3.zf();
    L13:
        KtvSectionInfo r6 = r2.getKtvSection();
        if (r6 == null) goto L16;
        String r7 = r6.getMAudioUrl();
    L18:
        if (Intrinsics.c(r5, r7) == false) goto L55;
        g r8 = ff();
        if (r8 != null) goto L22;
    L24:
        boolean r9 = false;
    L25:
        if (r9 == false) goto L55;
        g r10 = ff();
        if (r10 == null) goto L31;
        r4 = r10.zf();
    L31:
        if (r.e(r4) == true) goto L41;
        if (r11 == (-1)) goto L37;
        if (r11 == 5) goto L37;
        if (r11 == 7) goto L37;
        if (r11 != 8) goto L41;
    L37:
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b r12 = this.b;
        if (r12 == null) goto L41;
        r12.setKtvPlayView(false);
    L41:
        if (r11 == (-1)) goto L53;
        if (r11 != 1) goto L44;
    L52:
        ((com.yy.hiyo.voice.base.voiceprogressbar.b) ServiceManagerProxy.getService(com.yy.hiyo.voice.base.voiceprogressbar.b.class)).show();
        return;
    L44:
        if (r11 == 3) goto L52;
        if (r11 == 4) goto L51;
        if (r11 == 5) goto L53;
        if (r11 == 7) goto L53;
        if (r11 == 8) goto L53;
        return;
    L51:
        ((com.yy.hiyo.voice.base.voiceprogressbar.b) ServiceManagerProxy.getService(com.yy.hiyo.voice.base.voiceprogressbar.b.class)).pause();
    L54:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "music_close_click").p("music_close_click", r1.getPostId()));
        return;
    L53:
        ((com.yy.hiyo.voice.base.voiceprogressbar.b) ServiceManagerProxy.getService(com.yy.hiyo.voice.base.voiceprogressbar.b.class)).close();
        goto L54
    L22:
        if (r8.my() != this.d) goto L24;
        r9 = true;
    L55:
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b r13 = this.b;
        if (r13 == null) goto L63;
        r13.setKtvPlayView(false);
        return;
    L63:
        return;
    L16:
        r7 = null;
        goto L18
    L12:
        r5 = null;
        goto L13
    L60:
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public boolean pa() {
        return this.m;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void pb(@Nullable String r1) {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.e(this, r1);
    }

    public final void pf(@NotNull String r3, boolean r4, @Nullable m0 r5, long r6) {
        Intrinsics.checkNotNullParameter(r3, "postId");
        this.a.h(r3, r4, r5, new c(r4, r6, this));
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void q6(int r11, @NotNull PostImage r12) {
        Intrinsics.checkNotNullParameter(r12, "postImage");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.j(this, r11, r12);
        BasePostInfo r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        ArrayList<TagBean> r1 = r0.getMTags();
        if (r1 == null) goto L8;
        TagBean r2 = (TagBean) kotlin.collections.r.k0(r1, 0);
    L9:
        TagBean r9 = r2;
        b1.a.k0(this.d, r0, this.g, "1", r12.getMUrl(), r11, this.f);
        if (r9 != null) goto L12;
    L14:
        c0 r13 = ServiceManagerProxy.d();
        if (r13 == null) goto L19;
        com.yy.hiyo.bbs.base.service.h r14 = (com.yy.hiyo.bbs.base.service.h) r13.U(com.yy.hiyo.bbs.base.service.h.class);
        if (r14 == null) goto L19;
        r14.Ef(r0.getPostId());
    L19:
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r15 = o.d(r0);
        if (r15 == null) goto L28;
        ArrayList<PostImage> r16 = r15.a();
        if (r16 != null) goto L24;
        return;
    L24:
        if (r.f(r16) == true) goto L30;
        df(r11, r16);
        return;
    L30:
        return;
    L28:
        return;
    L12:
        if (r9.getMType() != 8) goto L14;
        ((i0) ServiceManagerProxy.c().U(i0.class)).FI(Uri.parse(r9.getMJumpUrl()));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("post_id", r0.getPostId()).p("activity_id", r0.getActivityId()).p("function_id", "activity_post_link_click"));
        return;
    L8:
        r2 = null;
        goto L9
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void q9() {
        BasePostInfo r0 = this.h;
        if (r0 != null) goto L6;
        return;
    L6:
        if (com.yy.location.d.d() == false) goto L12;
        Message r1 = Message.obtain();
        Bundle r2 = new Bundle();
        r2.putString("city", r0.getLocation());
        if (r0.getToken() != null) goto L10;
        String r3 = "";
    L11:
        r2.putString("token", r3);
        r2.putBoolean("isFromList", false);
        r2.putInt("source", 2);
        r1.setData(r2);
        r1.what = com.yy.appbase.a.C0726a.j;
        v.r().v(r1);
        return;
    L10:
        r3 = r0.getToken();
        goto L11
    L12:
        Context r4 = getMvpContext().getContext();
        if ((r4 instanceof Activity) == false) goto L17;
        com.yy.appbase.permission.helper.e.H((Activity) r4, new e(r0), true);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void s9() {
        if (this.i != null) goto L5;
        this.i = new com.yy.framework.core.ui.dialog.frame.h(getMvpContext().getContext());
    L5:
        BasePostInfo r1 = this.h;
        Intrinsics.e(r1);
        com.yy.hiyo.bbs.bussiness.post.postdetail.r r0 = new com.yy.hiyo.bbs.bussiness.post.postdetail.r(r1);
        com.yy.framework.core.ui.dialog.frame.h r2 = this.i;
        if (r2 == null) goto L9;
        r2.y(r0);
        return;
    }

    public final void sf() {
        u.Z(this.o);
    }

    public final void tf(@Nullable BasePostInfo r1) {
        this.h = r1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void u4(@NotNull com.yy.hiyo.bbs.base.bean.sectioninfo.a r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.p(this, r2);
        I5();
        BasePostInfo r3 = this.h;
        if (r3 != null) goto L5;
        return;
    L5:
        b1.a.d0(r3);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void u7() {
        BasePostInfo r0 = this.h;
        if (r0 == null) goto L5;
        this.a.u(r0, Md());
    L5:
        b1 r3 = b1.a;
        BasePostInfo r1 = this.h;
        if (r1 == null) goto L15;
        ArrayList<TagBean> r2 = r1.getMTags();
        if (r2 == null) goto L15;
        TagBean r4 = (TagBean) kotlin.collections.r.k0(r2, 0);
        if (r4 == null) goto L15;
        String r5 = r4.getMId();
        if (r5 == null) goto L15;
        String r6 = r5;
    L16:
        BasePostInfo r7 = this.h;
        String r8 = null;
        if (r7 == null) goto L19;
        String r9 = r7.getPostId();
    L20:
        if (r9 != null) goto L22;
        String r10 = "";
    L23:
        BasePostInfo r11 = this.h;
        if (r11 == null) goto L26;
        r8 = r11.getToken();
    L26:
        if (r8 != null) goto L28;
        String r12 = "";
    L29:
        r3.f1(r6, r10, "2", r12, Md(), this.f);
        return;
    L28:
        r12 = r8;
        goto L29
    L22:
        r10 = r9;
        goto L23
    L19:
        r9 = null;
    L15:
        r6 = "";
        goto L16
    }

    public final void uf(@Nullable com.yy.hiyo.bbs.bussiness.post.postdetail.b r1) {
        this.c = r1;
    }

    public final void vf(@Nullable com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b r1) {
        this.b = r1;
    }

    public final void wf(int r4) {
        this.f = r4;
        BasePostInfo r0 = this.h;
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.d == 1) goto L8;
        return;
    L8:
        if (r4 == 4) goto L12;
        if (r4 == 5) goto L12;
        return;
    L12:
        if (r0.getMTags() == null) goto L19;
        ArrayList<TagBean> r5 = r0.getMTags();
        Intrinsics.e(r5);
        if (r5.size() <= 0) goto L20;
        ArrayList<TagBean> r6 = r0.getMTags();
        Intrinsics.e(r6);
        TagBean r7 = r6.get(0);
        Intrinsics.checkNotNullExpressionValue(r7, "mInfo.mTags!![0]");
        TagBean r8 = r7;
        this.a.g(r8, new f(r8, this));
        return;
    L20:
        return;
    }

    public final void xf(boolean r4) {
        m.l("peterTest", "setShowHagoTvTag " + r4, new Object[0]);
        this.m = r4;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void y7(@Nullable KtvSectionInfo r5) {
        g r0 = ff();
        if (r0 == null) goto L5;
        r0.stop();
    L5:
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b r1 = this.b;
        if (r1 == null) goto L8;
        r1.setKtvPlayView(false);
    L8:
        Message r2 = Message.obtain();
        r2.what = com.yy.hiyo.channel.b.d;
        KTVPlayerInfo r3 = new KTVPlayerInfo();
        String r4 = null;
        if (r5 == null) goto L11;
        String r6 = r5.getMSongId();
    L12:
        r3.setSongId(r6);
        if (r5 == null) goto L15;
        String r7 = r5.getMLyricUrl();
    L16:
        r3.setLyricUrl(r7);
        if (r5 == null) goto L19;
        String r8 = r5.getMOriginSinger();
    L20:
        r3.setSinger(r8);
        if (r5 == null) goto L23;
        String r9 = r5.getMCoverUrl();
    L24:
        r3.setSongCover(r9);
        if (r5 == null) goto L27;
        String r10 = r5.getMAudioUrl();
    L28:
        r3.setSongUrl(r10);
        if (r5 == null) goto L31;
        r4 = r5.getMSongName();
    L31:
        r3.setSongName(r4);
        Bundle r11 = new Bundle();
        r11.putSerializable("KTVPlayerInfo", r3);
        r2.setData(r11);
        if (this.d != 1) goto L34;
        int r12 = 2;
    L35:
        r2.arg1 = r12;
        v.r().v(r2);
        return;
    L34:
        r12 = 3;
        goto L35
    L27:
        r10 = null;
        goto L28
    L23:
        r9 = null;
        goto L24
    L19:
        r8 = null;
        goto L20
    L15:
        r7 = null;
        goto L16
    L11:
        r6 = null;
        goto L12
    }
}
