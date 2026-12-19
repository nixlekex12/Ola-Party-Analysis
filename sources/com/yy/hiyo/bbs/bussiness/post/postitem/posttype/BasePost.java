package com.yy.hiyo.bbs.bussiness.post.postitem.posttype;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.i0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q0;
import com.yy.appbase.unifyconfig.config.r0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.bbs.a1;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.ChannelPostInfo;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.m0;
import com.yy.hiyo.bbs.base.bean.p;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommonPostItemInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.KtvSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.o;
import com.yy.hiyo.bbs.base.bean.w0;
import com.yy.hiyo.bbs.bussiness.common.a0;
import com.yy.hiyo.bbs.bussiness.post.postmore.PostItemMoreManager;
import com.yy.hiyo.bbs.bussiness.publish.n0;
import com.yy.hiyo.bbs.widget.DoubleClickToLikeRelativeLayout;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.webservice.WebEnvSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.ECode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public abstract class BasePost implements l, com.yy.hiyo.bbs.bussiness.post.postitem.view.a, com.yy.appbase.service.audioplay.f {

    @NotNull
    public static final a p = null;

    @NotNull
    private Context a;

    @NotNull
    private BasePostInfo b;

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.post.postitem.e c;

    @Nullable
    private m d;
    private int f;
    private int g;
    private int h;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.post.b i;

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.h j;

    @Nullable
    private PostItemMoreManager k;

    @Nullable
    private ChannelPostInfo l;

    @Nullable
    private com.yy.hiyo.share.base.bean.c m;
    private long n;

    @NotNull
    private final t o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.camera.base.photo.a {
        private long a;
        final /* synthetic */ BasePost b;

        public static final class a implements DoubleClickToLikeRelativeLayout.b {
            final /* synthetic */ BasePost a;

            a(BasePost r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.bbs.widget.DoubleClickToLikeRelativeLayout.b
            public void onDoubleClick() {
                this.a.l3();
            }
        }

        b(BasePost r1) {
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
            r0.setMOnClickBack(new a(this.b));
            return r0;
        }

        @Override // com.yy.hiyo.camera.base.photo.a
        public void c() {
            if (this.a <= 0) goto L6;
            BasePostInfo r5 = this.b.q();
            b1.a.H0(r5, this.b.Md(), System.currentTimeMillis() - this.a, this.b.getPostDetailFrom());
            this.a = 0;
            return;
        }
    }

    public static final class c implements com.yy.hiyo.bbs.base.callback.l {
        final /* synthetic */ boolean a;
        final /* synthetic */ long b;
        final /* synthetic */ BasePost c;

        c(boolean r1, long r2, BasePost r4) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
        }

        @Override // com.yy.hiyo.bbs.base.callback.l
        public void a(@NotNull String r1, @Nullable String r2, int r3) {
            Intrinsics.checkNotNullParameter(r1, "pid");
            if (r3 != ECode.E_CODE_POST_NOT_EXIST.getValue()) goto L6;
            ToastUtils.l(this.c.p(), R.string.tips_post_deleted);
            return;
        }

        @Override // com.yy.hiyo.bbs.base.callback.l
        public void c(@NotNull String r10, long r11) {
            Intrinsics.checkNotNullParameter(r10, "pid");
            a0 r0 = new a0(r10, this.a, r11, false, this.b);
            z.i().l(y.b(a1.a.l(), r0));
        }
    }

    public static final class d implements com.yy.hiyo.bbs.base.callback.g {
        final /* synthetic */ TagBean a;
        final /* synthetic */ BasePost b;

        d(TagBean r1, BasePost r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.bbs.base.callback.g
        public void a(@NotNull TagBean r2) {
            Intrinsics.checkNotNullParameter(r2, "tagBean");
            this.a.setMText(r2.getMText());
            m r3 = this.b.s();
            if (r3 == null) goto L6;
            r3.setTagView(this.a);
            return;
        }

        @Override // com.yy.hiyo.bbs.base.callback.g
        public void onError() {
            com.yy.hiyo.bbs.base.callback.g.a.a(this);
        }
    }

    public static final class e implements com.yy.hiyo.bbs.base.callback.l {
        final /* synthetic */ boolean a;
        final /* synthetic */ long b;
        final /* synthetic */ BasePost c;

        e(boolean r1, long r2, BasePost r4) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
        }

        @Override // com.yy.hiyo.bbs.base.callback.l
        public void a(@NotNull String r1, @Nullable String r2, int r3) {
            Intrinsics.checkNotNullParameter(r1, "pid");
            if (r3 != ECode.E_CODE_POST_NOT_EXIST.getValue()) goto L6;
            ToastUtils.l(this.c.p(), R.string.tips_post_deleted);
            return;
        }

        @Override // com.yy.hiyo.bbs.base.callback.l
        public void c(@NotNull String r10, long r11) {
            Intrinsics.checkNotNullParameter(r10, "pid");
            a0 r0 = new a0(r10, this.a, r11, true, this.b);
            z.i().l(y.b(a1.a.l(), r0));
        }
    }

    public static final class f implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ BasePost a;

        f(BasePost r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r4) {
            Intrinsics.checkNotNullParameter(r4, "permission");
            Message r5 = Message.obtain();
            Bundle r0 = new Bundle();
            r0.putString("city", this.a.q().getLocation());
            if (this.a.q().getToken() != null) goto L5;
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
            r1 = this.a.q().getToken();
            goto L6
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r4) {
            Intrinsics.checkNotNullParameter(r4, "permission");
            Message r5 = Message.obtain();
            Bundle r0 = new Bundle();
            r0.putString("city", this.a.q().getLocation());
            if (this.a.q().getToken() != null) goto L5;
            String r1 = "";
        L6:
            r0.putString("token", r1);
            r0.putInt("source", 2);
            r0.putBoolean("isFromList", false);
            r5.setData(r0);
            r5.what = com.yy.appbase.a.C0726a.j;
            v.r().v(r5);
            return;
        L5:
            r1 = this.a.q().getToken();
            goto L6
        }
    }

    public static final class g implements com.yy.hiyo.bbs.base.callback.i {
        final /* synthetic */ TagBean a;
        final /* synthetic */ BasePost b;

        g(TagBean r1, BasePost r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.bbs.base.callback.i
        public void a(@NotNull com.yy.hiyo.bbs.base.bean.a1 r4) {
            Intrinsics.checkNotNullParameter(r4, "topic");
            com.yy.base.logger.m.l("BasePost", "getTopicInfo success topicInfo: " + r4, new Object[0]);
            this.a.setMTopicId(r4.a());
            m r0 = this.b.s();
            if (r0 == null) goto L6;
            r0.m0(r4);
            return;
        }

        @Override // com.yy.hiyo.bbs.base.callback.i
        public void onError() {
            com.yy.base.logger.m.l("BasePost", "getTopicInfo fail", new Object[0]);
        }
    }

    static {
        p = new a(null);
    }

    public BasePost(@NotNull Context r3, @NotNull BasePostInfo r4) {
        Intrinsics.checkNotNullParameter(r3, "mContext");
        Intrinsics.checkNotNullParameter(r4, "mInfo");
        this.a = r3;
        this.b = r4;
        this.c = new com.yy.hiyo.bbs.bussiness.post.postitem.e();
        this.g = -1;
        this.h = -1;
        t r5 = new com.yy.hiyo.bbs.bussiness.post.postitem.posttype.a(this);
        this.o = r5;
        z r6 = z.i();
        a1 r0 = a1.a;
        r6.p(r0.l(), r5);
        z.i().p(r0.h(), r5);
        t();
    }

    private final void A(String r10) {
        v r0 = v.r();
        int r1 = com.yy.appbase.a.s.a;
        w0 r8 = new w0(r10, 1, false, 4, null);
        r8.f(this.b);
        Unit r11 = Unit.a;
        r0.e(r1, r8);
    }

    private static final void C(BasePost r8, y r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        boolean r0 = true;
        if (r9 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L10;
        if (r9 != null) goto L47;
    L49:
        r0 = false;
    L50:
        if (r0 == false) goto L68;
        Object r10 = r9.b;
        if ((r10 instanceof com.yy.hiyo.bbs.bussiness.common.y) == false) goto L69;
        com.yy.hiyo.bbs.bussiness.common.y r11 = (com.yy.hiyo.bbs.bussiness.common.y) r10;
        if (r.k(r8.b.getRootId(), r11.b()) == false) goto L70;
        r8.b.setReplyCnt(Long.valueOf(r11.a()));
        m r12 = r8.d;
        if (r12 == null) goto L71;
        r12.o0(r11.a());
        return;
    L71:
        return;
    L70:
        return;
    L69:
        return;
    L68:
        return;
    L47:
        if (r9.a != a1.a.h()) goto L49;
    L10:
        if (r8.f == 1) goto L61;
        Object r13 = r9.b;
        if ((r13 instanceof a0) == false) goto L62;
        a0 r14 = (a0) r13;
        if (r.k(r8.b.getRootId(), r14.d()) == false) goto L63;
        r8.b.setLiked(r14.b());
        r8.b.setLikeCnt(Long.valueOf(r14.c()));
        ArrayList r3 = new ArrayList();
        if (r8.b.getLikedUsers() == null) goto L19;
        List<UserInfoKS> r4 = r8.b.getLikedUsers();
        Intrinsics.e(r4);
        r3.addAll(r4);
    L19:
        if (r14.b() == false) goto L21;
        UserInfoKS r5 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r5, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
        r3.add(0, r5);
    L22:
        r8.b.setLikedUsers(r3);
        if (r14.e() == false) goto L31;
        m r1 = r8.d;
        if (r1 == null) goto L39;
        boolean r6 = r14.b();
        long r7 = r14.c();
        List r15 = kotlin.collections.r.N0(r3, 3);
        ArrayList r16 = new ArrayList(kotlin.collections.r.w(r15, 10));
        Iterator r17 = r15.iterator();
    L28:
        if (r17.hasNext() == false) goto L30;
        r16.add(((UserInfoKS) r17.next()).avatar);
        goto L28
    L30:
        r1.h0(r6, r7, r16);
    L39:
        if (r14.b() == false) goto L64;
        long r18 = r8.n;
        if (r18 > 0) goto L43;
        return;
    L43:
        if (r18 != r14.a()) goto L66;
        r8.K(true);
        return;
    L66:
        return;
    L64:
        return;
    L31:
        m r19 = r8.d;
        if (r19 == null) goto L39;
        boolean r20 = r14.b();
        long r21 = r14.c();
        List r22 = kotlin.collections.r.N0(r3, 3);
        ArrayList r23 = new ArrayList(kotlin.collections.r.w(r22, 10));
        Iterator r24 = r22.iterator();
    L35:
        if (r24.hasNext() == false) goto L37;
        r23.add(((UserInfoKS) r24.next()).avatar);
        goto L35
    L37:
        r19.l0(r20, r21, r23);
        goto L39
    L21:
        kotlin.collections.r.H(r3, BasePost$mNotify$1$1.INSTANCE);
        goto L22
    L63:
        return;
    L62:
        return;
    L61:
        return;
    L5:
        if (r9.a != a1.a.l()) goto L7;
        r2 = true;
        goto L8
    }

    private final void H() {
        if (this.j != null) goto L5;
        this.j = new com.yy.framework.core.ui.dialog.frame.h(this.a);
    L5:
        ArrayList r0 = new ArrayList();
        r0.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.btn_post_publish_close_dialog_save), new com.yy.hiyo.bbs.bussiness.post.postitem.posttype.b(this)));
        r0.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.btn_post_publish_close_dialog_delete), new com.yy.hiyo.bbs.bussiness.post.postitem.posttype.c(this)));
        com.yy.framework.core.ui.dialog.frame.h r1 = this.j;
        if (r1 == null) goto L9;
        r1.v(r0, true, true);
        return;
    }

    private static final void I(BasePost r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        n0.j.a().I();
        r1.j();
    }

    private static final void J(BasePost r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.j();
    }

    private static final void L(BasePost r1, boolean r2, com.yy.hiyo.share.base.bean.c r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.m = r3;
        if (r3 == null) goto L8;
        com.yy.hiyo.bbs.util.a.a.b();
        m r4 = r1.d;
        if (r4 == null) goto L9;
        r4.P(r3, !r2);
        return;
    L9:
        return;
    }

    public static /* synthetic */ void e(BasePost r0) {
        J(r0);
    }

    public static /* synthetic */ void f(BasePost r0, boolean r1, com.yy.hiyo.share.base.bean.c r2) {
        L(r0, r1, r2);
    }

    public static /* synthetic */ void g(BasePost r0) {
        I(r0);
    }

    public static /* synthetic */ void h(BasePost r0, y r1) {
        C(r0, r1);
    }

    private final EntryInfo i(String r10) {
        int r0 = this.f;
        if (r0 != 2) goto L5;
        EntryInfo r1 = new EntryInfo(FirstEntType.FRIENDS, "3", r10);
    L22:
        return r1;
    L5:
        if (r0 != 3) goto L7;
        r1 = new EntryInfo(FirstEntType.FRIENDS, "1", r10);
        goto L22
    L7:
        if (r0 != 6) goto L9;
    L18:
        r1 = new EntryInfo(FirstEntType.FRIENDS, "6", r10);
        goto L22
    L9:
        if (r0 != 19) goto L11;
        r1 = new EntryInfo(FirstEntType.FRIENDS, "7", r10);
        goto L22
    L11:
        if (r0 == 21) goto L18;
        switch(r0) {
            case 8: goto L16;
            case 9: goto L15;
            case 10: goto L14;
            default: goto L23;
        };
    L14:
        r1 = new EntryInfo(FirstEntType.BIG_PROFILE_CARD, "3", r10);
        goto L22
    L15:
        r1 = new EntryInfo(FirstEntType.FRIENDS, "5", r10);
        goto L22
    L16:
        r1 = new EntryInfo(FirstEntType.FRIENDS, "4", r10);
        goto L22
    L23:
        return new EntryInfo(FirstEntType.FRIENDS, null, null, 6, null);
    }

    private final void j() {
        if (r.e(this.b.getPostId()) == true) goto L7;
        com.yy.hiyo.bbs.bussiness.post.b r0 = this.i;
        if (r0 == null) goto L7;
        String r1 = this.b.getPostId();
        Intrinsics.e(r1);
        r0.a(r1);
    L7:
        z.i().l(y.b(a1.a.i(), this.b.getPostId()));
    }

    private final void l(String r3, boolean r4, m0 r5, long r6) {
        this.c.h(r3, r4, r5, new c(r4, r6, this));
    }

    private final com.yy.appbase.service.audioplay.g m() {
        c0 r0 = ServiceManagerProxy.c();
        if (r0 != null) goto L7;
        return null;
    L7:
        return (com.yy.appbase.service.audioplay.g) r0.U(com.yy.appbase.service.audioplay.g.class);
    }

    private final void t() {
        if (this.b.getMTags() == null) goto L11;
        ArrayList<TagBean> r0 = this.b.getMTags();
        Intrinsics.e(r0);
        if (r0.size() <= 0) goto L12;
        ArrayList<TagBean> r1 = this.b.getMTags();
        Intrinsics.e(r1);
        TagBean r2 = r1.get(0);
        Intrinsics.checkNotNullExpressionValue(r2, "mInfo.mTags!![0]");
        TagBean r3 = r2;
        if (r.e(r3.getMText()) == true) goto L9;
        return;
    L9:
        this.c.f(r3.getMId(), new d(r3, this));
        return;
    L12:
        return;
    }

    private final void u(m r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (this.f != 3) goto L14;
        ArrayList<TagBean> r0 = this.b.getMTags();
        if (r0 == null) goto L15;
        TagBean r1 = (TagBean) kotlin.collections.r.j0(r0);
        if (r1 != null) goto L10;
        return;
    L10:
        if (com.yy.hiyo.bbs.base.bean.x0.a.a(r1.getMode(), 32) == false) goto L17;
        r7.e2(true);
        return;
    L17:
        return;
    L15:
        return;
    }

    private final void v(Long r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        Bundle r0 = new Bundle();
        Message r1 = Message.obtain();
        r1.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        r0.putLong("target_uid", r5.longValue());
        r0.putSerializable("im_post", this.b);
        r0.putInt("im_page_scene", 3);
        if (Md() != 10) goto L7;
        r0.putInt("im_page_source", 13);
    L7:
        r1.setData(r0);
        v.r().n(r1);
    }

    private final void w(boolean r2, Integer r3) {
        com.yy.hiyo.bbs.bussiness.post.b r0 = this.i;
        if (r0 == null) goto L6;
        r0.b(r2, r3);
        return;
    }

    static /* synthetic */ void x(BasePost r0, boolean r1, Integer r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L6;
        r2 = null;
    L6:
        r0.w(r1, r2);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: jumpPostDetail");
    }

    private final void y(boolean r3, int r4) {
        com.yy.hiyo.bbs.bussiness.post.b r0 = this.i;
        if (r0 == null) goto L6;
        r0.c(r3, r4, null);
        return;
    }

    private final void z() {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(this.b.getCreatorUid());
        if (this.f != 19) goto L5;
        int r1 = ProfileReportBean.ShowSource.e();
    L6:
        r0.setShowSource(Integer.valueOf(r1));
        r0.setSource(17);
        r0.setPostInfo(this.b);
        v.r().d(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, 1, -1, r0);
        if (Md() == 10) goto L12;
        com.yy.hiyo.bbs.base.bean.a0 r2 = new com.yy.hiyo.bbs.base.bean.a0();
        r2.a = this.g;
        r2.b = this.b.getPostId();
        r2.c = this.b.getToken();
        com.yy.hiyo.bbs.base.service.b r3 = (com.yy.hiyo.bbs.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.b.class);
        if (r3 == null) goto L13;
        r3.f3(r2);
        return;
    L13:
        return;
    L12:
        return;
    L5:
        r1 = ProfileReportBean.ShowSource.c();
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void A2() {
        if (this.b.getPostId() == null) goto L5;
        this.c.v(this.b, this.m, Md());
    L5:
        com.yy.hiyo.bbs.bussiness.share.helper.d.a.d();
        if (Md() != 1) goto L9;
        String r0 = "2";
    L12:
        b1.a.d1(this.b, this.m, r0);
        return;
    L9:
        if (Md() != 3) goto L11;
        r0 = "3";
        goto L12
    L11:
        r0 = "1";
        goto L12
    }

    public final void B(@NotNull String r3, boolean r4, @Nullable m0 r5, long r6) {
        Intrinsics.checkNotNullParameter(r3, "postId");
        this.c.h(r3, r4, r5, new e(r4, r6, this));
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void B8() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.l(this);
        PostItemMoreManager r0 = this.k;
        if (r0 != null) goto L5;
        this.k = new PostItemMoreManager(this.a, this.b, this.f);
    L7:
        PostItemMoreManager r1 = this.k;
        if (r1 == null) goto L10;
        r1.B0(this.h);
    L10:
        ChannelPostInfo r2 = this.l;
        if (r2 == null) goto L15;
        PostItemMoreManager r3 = this.k;
        if (r3 == null) goto L15;
        r3.y0(r2);
    L15:
        PostItemMoreManager r4 = this.k;
        if (r4 == null) goto L18;
        r4.C0(this.g);
    L18:
        PostItemMoreManager r5 = this.k;
        if (r5 == null) goto L22;
        r5.G0(PostItemMoreManager.FollowType.USER);
        return;
    L22:
        return;
    L5:
        if (r0 == null) goto L7;
        r0.b1(this.b);
        goto L7
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void C5(@Nullable KtvSectionInfo r6) {
        BasePostInfo r0 = this.b;
        if ((r0 instanceof CommonPostItemInfo) == true) goto L5;
        return;
    L5:
        if (o.e(r0) == null) goto L78;
        String r1 = null;
        if (r6 == null) goto L9;
        String r2 = r6.getMAudioUrl();
    L11:
        if (r.e(r2) == true) goto L79;
        com.yy.hiyo.voice.base.voiceprogressbar.i r3 = new com.yy.hiyo.voice.base.voiceprogressbar.i();
        if (r6 == null) goto L15;
        r3.k(r6.getMSongName());
        r3.h(r6.getMOriginSinger());
        r3.j(r6.getMSongId());
        r3.g(r6.getMLyricUrl());
        r3.i(r6.getMCoverUrl());
        r3.l(r6.getMAudioUrl());
    L15:
        ((com.yy.hiyo.voice.base.voiceprogressbar.b) ServiceManagerProxy.getService(com.yy.hiyo.voice.base.voiceprogressbar.b.class)).BC(r3);
        com.yy.appbase.service.audioplay.g r4 = m();
        if (r4 == null) goto L18;
        String r5 = r4.zf();
    L19:
        if (r6 == null) goto L21;
        String r7 = r6.getMAudioUrl();
    L23:
        if (Intrinsics.c(r5, r7) == false) goto L50;
        com.yy.appbase.service.audioplay.g r8 = m();
        if (r8 != null) goto L27;
    L29:
        boolean r9 = false;
    L30:
        if (r9 == false) goto L50;
        com.yy.appbase.service.audioplay.g r10 = m();
        if (r10 != null) goto L34;
    L36:
        boolean r11 = false;
    L37:
        if (r11 == false) goto L44;
        com.yy.appbase.service.audioplay.g r12 = m();
        if (r12 == null) goto L41;
        r12.pause();
    L41:
        m r13 = this.d;
        if (r13 == null) goto L80;
        r13.setKtvPlayView(false);
        return;
    L80:
        return;
    L44:
        com.yy.appbase.service.audioplay.g r14 = m();
        if (r14 == null) goto L47;
        r14.resume();
    L47:
        m r15 = this.d;
        if (r15 == null) goto L82;
        r15.setKtvPlayView(true);
        return;
    L82:
        return;
    L34:
        if (r10.P2() != 3) goto L36;
        r11 = true;
        goto L37
    L27:
        if (r8.my() != this.f) goto L29;
        r9 = true;
    L50:
        com.yy.appbase.service.audioplay.g r16 = m();
        if (r16 == null) goto L53;
        r16.S8(this);
    L53:
        com.yy.appbase.service.audioplay.g r17 = m();
        if (r17 == null) goto L56;
        r17.X9(this.f);
    L56:
        com.yy.appbase.service.audioplay.g r18 = m();
        if (r18 == null) goto L62;
        if (r6 == null) goto L60;
        String r19 = r6.getMAudioUrl();
    L61:
        r18.play(r19);
        goto L62
    L60:
        r19 = null;
    L62:
        com.yy.appbase.service.audioplay.g r20 = m();
        if (r20 == null) goto L65;
        r20.CA();
    L65:
        m r21 = this.d;
        if (r21 == null) goto L68;
        r21.setKtvPlayView(true);
    L68:
        com.yy.hiyo.channel.base.l r22 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.l.class);
        if (r22 == null) goto L74;
        com.yy.hiyo.channel.base.service.j r23 = r22.T0();
        if (r23 == null) goto L74;
        r1 = r23.e();
    L74:
        if (r.e(r1) == true) goto L84;
        v.r().d(com.yy.appbase.a.d.g, -1, -1, r1);
        return;
    L84:
        return;
    L21:
        r7 = null;
        goto L23
    L18:
        r5 = null;
        goto L19
    L79:
        return;
    L9:
        r2 = null;
        goto L11
    }

    public void D(int r1) {
        this.f = r1;
    }

    protected final void E(@Nullable m r1) {
        this.d = r1;
    }

    public void F(int r3) {
        this.g = r3;
        if (this.f == 1) goto L5;
        return;
    L5:
        if (r3 == 4) goto L9;
        if (r3 == 5) goto L9;
        return;
    L9:
        if (this.b.getMTags() == null) goto L16;
        ArrayList<TagBean> r4 = this.b.getMTags();
        Intrinsics.e(r4);
        if (r4.size() <= 0) goto L17;
        ArrayList<TagBean> r5 = this.b.getMTags();
        Intrinsics.e(r5);
        TagBean r6 = r5.get(0);
        Intrinsics.checkNotNullExpressionValue(r6, "mInfo.mTags!![0]");
        TagBean r7 = r6;
        this.c.g(r7, new g(r7, this));
        return;
    L17:
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void F2() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.m(this);
        x(this, false, null, 2, null);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void Fe() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.t(this);
        if (this.b.getShareChannelId().length() != 0) goto L5;
        boolean r0 = true;
    L6:
        String r2 = null;
        if (r0 == false) goto L9;
    L16:
        com.yy.base.logger.m.l("BasePost", "share channel id is empty or is off", new Object[0]);
        x(this, false, null, 2, null);
        return;
    L9:
        if (this.b.isShareChannelShowOff() == true) goto L16;
        b1.a.k0(this.f, this.b, this.h, "5", "", -1, this.g);
        v r1 = v.r();
        Message r3 = Message.obtain();
        r3.what = com.yy.appbase.a.d.f;
        EnterParam.b r4 = EnterParam.of(this.b.getShareChannelId()).Z(188).a0(i("6"));
        Long r5 = this.b.getCreatorUid();
        if (r5 == null) goto L14;
        r2 = r5.toString();
    L14:
        r3.obj = r4.o0("follow_uid", r2).V();
        r1.v(r3);
        return;
    L5:
        r0 = false;
        goto L6
    }

    public void G(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        r2.setViewEventListener(this);
        u(r2);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void Gb() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.s(this);
        Integer r0 = this.b.getPublishStatus();
        if (r0 != null) goto L6;
    L8:
        this.b.setPublishStatus(1);
        a(this.b);
        n0.j.a().H();
        return;
    L6:
        if (r0.intValue() != 1) goto L8;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void I5() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.u(this);
        if (this.b.getMTags() == null) goto L12;
        ArrayList<TagBean> r0 = this.b.getMTags();
        Intrinsics.e(r0);
        if (r0.size() <= 0) goto L12;
        ArrayList<TagBean> r1 = this.b.getMTags();
        if (r1 == null) goto L9;
        TagBean r2 = (TagBean) kotlin.collections.r.j0(r1);
    L10:
        if (r2 == null) goto L12;
        A(r2.getMId());
        goto L12
    L9:
        r2 = null;
    L12:
        b1.a.J0(this.f, this.b, this.h, this.g);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void J9() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.v(this);
        PostItemMoreManager r0 = this.k;
        if (r0 != null) goto L5;
        this.k = new PostItemMoreManager(this.a, this.b, this.f);
    L7:
        PostItemMoreManager r1 = this.k;
        if (r1 == null) goto L10;
        r1.B0(this.h);
    L10:
        PostItemMoreManager r2 = this.k;
        if (r2 == null) goto L14;
        r2.G0(PostItemMoreManager.FollowType.NONE);
        return;
    L14:
        return;
    L5:
        if (r0 == null) goto L7;
        r0.b1(this.b);
        goto L7
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void Ja() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.o(this);
        z();
    }

    public void K(final boolean r10) {
        m r0 = this.d;
        boolean r1 = false;
        if (r0 != null) goto L5;
    L7:
        if (r1 == false) goto L9;
        return;
    L9:
        com.yy.appbase.unifyconfig.config.a r2 = UnifyConfig.INSTANCE.getConfigData(BssCode.BBS_SHARE_CONFIG);
        if ((r2 instanceof q0) == false) goto L29;
        r0 r3 = ((q0) r2).a();
        if (r3 != null) goto L14;
        return;
    L14:
        if (r3.a() == false) goto L31;
        if (r10 == false) goto L21;
        if (com.yy.hiyo.bbs.bussiness.share.helper.d.a.q() == false) goto L21;
        this.m = null;
        return;
    L21:
        if (r3.c() <= 0) goto L26;
        this.m = new com.yy.hiyo.share.base.bean.c(0, "", "", r3.c());
        com.yy.hiyo.bbs.util.a.a.b();
        m r4 = this.d;
        if (r4 == null) goto L28;
        com.yy.hiyo.share.base.bean.c r5 = this.m;
        Intrinsics.e(r5);
        r4.P(r5, !r10);
        return;
    L28:
        return;
    L26:
        com.yy.hiyo.bbs.bussiness.share.helper.d.a.f(new com.yy.hiyo.bbs.bussiness.post.postitem.posttype.d(this, r10));
        return;
    L31:
        return;
    L29:
        return;
    L5:
        if (r0.w0() != true) goto L7;
        r1 = true;
        goto L7
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void K7() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.w(this);
        x(this, false, null, 2, null);
        b1.a.k0(this.f, this.b, this.h, "4", "", -1, this.g);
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
        return this.f;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void O2() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.A(this);
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        com.yy.hiyo.bbs.base.service.h r1 = (com.yy.hiyo.bbs.base.service.h) r0.U(com.yy.hiyo.bbs.base.service.h.class);
        if (r1 == null) goto L7;
        r1.Ef(this.b.getPostId());
    L7:
        b1 r2 = b1.a;
        String r3 = this.b.getPostId();
        String r4 = "";
        if (r3 != null) goto L10;
        r3 = "";
    L10:
        ArrayList<TagBean> r5 = this.b.getMTags();
        if (r5 == null) goto L16;
        TagBean r6 = (TagBean) kotlin.collections.r.j0(r5);
        if (r6 == null) goto L16;
        String r7 = r6.getMId();
        if (r7 == null) goto L16;
    L17:
        int r8 = this.f;
        String r9 = this.b.getToken();
        if (r9 == null) goto L21;
        r4 = r9;
    L21:
        r2.I0(r3, r7, r8, r4);
        return;
    L16:
        r7 = "";
        goto L17
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void O7(@NotNull com.yy.hiyo.bbs.base.bean.sectioninfo.a r5) {
        Intrinsics.checkNotNullParameter(r5, "info");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.f(this, r5);
        if (r5.g() != 4) goto L9;
        r5.b();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L10;
        i0 r1 = (i0) r0.U(i0.class);
        if (r1 == null) goto L10;
        r1.nO(r5.b());
    L10:
        b1.a.d0(this.b);
        return;
    L9:
        p r2 = new p(r5.e(), r5.g(), r5.a());
        v.r().d(com.yy.appbase.a.C0726a.n, -1, -1, r2);
        goto L10
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void Pd() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.z(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void Pe() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.q(this);
        x(this, false, null, 2, null);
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
    public void T1(@Nullable KtvSectionInfo r5) {
        if (r5 == null) goto L9;
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.C0726a.g;
        Bundle r1 = new Bundle();
        r1.putString("songId", r5.getMSongId());
        r1.putString("songName", r5.getMSongName());
        r1.putString("songCover", r5.getMCoverUrl());
        r1.putString("originSinger", r5.getMOriginSinger());
        if (r5.getMSingerAvatar() != null) goto L6;
        String r6 = "";
    L7:
        r1.putString("playerAvatar", r6);
        r1.putString("postId", this.b.getPostId());
        r0.setData(r1);
        v.r().v(r0);
        return;
    L6:
        r6 = r5.getMSingerAvatar();
        Intrinsics.e(r6);
        goto L7
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void Ua() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.g(this);
        v(this.b.getCreatorUid());
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void W5(@NotNull VideoSectionInfo r12) {
        Intrinsics.checkNotNullParameter(r12, "info");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.x(this, r12);
        x(this, false, null, 2, null);
        b1.a.k0(this.f, this.b, this.h, "3", r12.getMUrl(), -1, this.g);
        c0 r13 = ServiceManagerProxy.d();
        if (r13 == null) goto L8;
        com.yy.hiyo.bbs.base.service.h r14 = (com.yy.hiyo.bbs.base.service.h) r13.U(com.yy.hiyo.bbs.base.service.h.class);
        if (r14 == null) goto L9;
        r14.Ef(this.b.getPostId());
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void Yc(@NotNull com.yy.hiyo.bbs.base.bean.sectioninfo.a r6) {
        Intrinsics.checkNotNullParameter(r6, "info");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.d(this, r6);
        if (r6.g() == 4) goto L5;
        String r1 = r6.b() + "&openGameSource=18";
        if (r6.g() != 3) goto L14;
        r1 = com.yy.base.env.a.a() + "game/jumpGame?autoMatch=true&gameId=" + r6.a() + "&openGameSource=18";
    L14:
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r1);
        com.yy.base.logger.m.l("BasePost", "onClickBannerBtn, type=" + r6.g() + ", jumpLink=" + r1, new Object[0]);
    L15:
        b1.a.c0(this.b);
        return;
    L5:
        if (r.e(r6.b()) == true) goto L15;
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L15;
        i0 r0 = (i0) r2.U(i0.class);
        if (r0 == null) goto L15;
        r0.nO(r6.b());
        goto L15
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.posttype.l
    public void a(@NotNull BasePostInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "info");
        this.b = r3;
        m r0 = this.d;
        if (r0 == null) goto L5;
        r0.f3(r3);
    L5:
        com.yy.hiyo.bbs.bussiness.post.b r1 = this.i;
        if ((r1 instanceof com.yy.hiyo.bbs.bussiness.post.e) == false) goto L8;
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.post.PostEventAdapter");
        ((com.yy.hiyo.bbs.bussiness.post.e) r1).d(r3);
    L8:
        t();
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.posttype.l
    public void b(int r1) {
        this.h = r1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.posttype.l
    public void c(@NotNull com.yy.appbase.common.event.b r2, @NotNull BasePostInfo r3) {
        Intrinsics.checkNotNullParameter(r2, "handler");
        Intrinsics.checkNotNullParameter(r3, "postInfo");
        this.i = new com.yy.hiyo.bbs.bussiness.post.e(r2, r3);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void c0() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.h(this);
        if (com.yy.hiyo.bbs.base.f.a.h() == false) goto L6;
        return;
    L6:
        if (this.b.getReplyCnt() == null) goto L10;
        Long r0 = this.b.getReplyCnt();
        Intrinsics.e(r0);
        if (r0.longValue() <= 0) goto L10;
        w(false, 1);
    L11:
        b1.a.g0(this.f, this.b, this.h, this.g);
        return;
    L10:
        w(true, 1);
        goto L11
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.posttype.l
    public void d(@NotNull com.yy.hiyo.bbs.bussiness.post.b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.i = r2;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void da() {
        if (this.b.getPostId() == null) goto L5;
        com.yy.hiyo.bbs.bussiness.post.postitem.e r0 = this.c;
        BasePostInfo r1 = this.b;
        com.yy.hiyo.share.base.bean.c r2 = this.m;
        Intrinsics.e(r2);
        r0.w(r1, r2, Md());
    L5:
        com.yy.hiyo.bbs.bussiness.share.helper.d.a.d();
        if (Md() != 1) goto L9;
        String r3 = "2";
    L12:
        b1.a.d1(this.b, this.m, r3);
        return;
    L9:
        if (Md() != 3) goto L11;
        r3 = "3";
        goto L12
    L11:
        r3 = "1";
        goto L12
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    @Nullable
    public BasePostInfo g4() {
        return this.b;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public int getPostDetailFrom() {
        return this.g;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void h6(@NotNull VideoSectionInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "info");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.i(this, r3);
        x(this, false, null, 2, null);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void h8() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.c(this);
        if (TextUtils.isEmpty(this.b.getCid()) == false) goto L5;
        z();
    L14:
        b1.a.v0(this.f, this.b, this.h, this.g);
        return;
    L5:
        String r1 = this.b.getCid();
        String r2 = this.b.getPostId();
        String r3 = this.b.getToken();
        Long r0 = this.b.getCreatorUid();
        Intrinsics.e(r0);
        long r4 = r0.longValue();
        com.yy.hiyo.bbs.base.d r5 = com.yy.hiyo.bbs.base.d.a;
        EnterParam.b r6 = EnterParam.of(r1, r2, r3, r4, r5.b(this.f)).Z(41).a0(i("2"));
        Long r7 = this.b.getCreatorUid();
        if (r7 == null) goto L8;
        String r8 = r7.toString();
    L9:
        EnterParam r9 = r6.o0("follow_uid", r8).V();
        Long r10 = this.b.getCreatorUid();
        if (r10 == null) goto L12;
        long r11 = r10.longValue();
    L13:
        r9.enterUid = r11;
        Message r12 = Message.obtain();
        r12.what = com.yy.appbase.a.d.f;
        r12.obj = r9;
        v.r().v(r12);
        BasePostInfo r13 = this.b;
        b1.a.u(r13.getPostId(), String.valueOf(r13.getCreatorUid()), r5.b(this.f));
        goto L14
    L12:
        r11 = 0;
        goto L13
    L8:
        r8 = null;
        goto L9
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void hb() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.k(this);
        w(false, 0);
    }

    protected final void k(int r6, @NotNull List<PostImage> r7) {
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
        r0.obj = new b(this);
        r1.putString("watermark_nick", this.b.getCreatorNick());
        Long r10 = this.b.getCreatorUid();
        if (r10 == null) goto L12;
        long r11 = r10.longValue();
    L13:
        r1.putLong("uid", r11);
        r0.what = com.yy.framework.core.d.OPEN_WINDOW_PHOTO_FOR_POST;
        r0.setData(r1);
        v.r().v(r0);
        return;
    L12:
        r11 = 0;
        goto L13
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void l3() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.k(this);
        if (r.e(this.b.getPostId()) == false) goto L5;
    L11:
        b1 r7 = b1.a;
        int r8 = this.f;
        BasePostInfo r9 = this.b;
        r7.s0(r8, r9, this.h, !r9.getLiked(), this.g);
        return;
    L5:
        if (this.b.getLiked() == true) goto L11;
        if (com.yy.base.utils.network.g.N(this.a) == true) goto L10;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        return;
    L10:
        this.n = System.currentTimeMillis();
        String r2 = this.b.getPostId();
        Intrinsics.e(r2);
        boolean r3 = !this.b.getLiked();
        m0 r4 = new m0();
        r4.j(this.b.getToken());
        r4.f(this.f);
        Unit r0 = Unit.a;
        l(r2, r3, r4, this.n);
        goto L11
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void m6(@NotNull String r10) {
        Intrinsics.checkNotNullParameter(r10, "activityId");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.n(this, r10);
        b1 r0 = b1.a;
        r0.D0(this.f, this.b, this.h, "1", "", -1, this.g);
        String r1 = this.b.getPostId();
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        r0.R1(r10, r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void mb(@NotNull BasePostInfo r1) {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.a(this, r1);
    }

    @Nullable
    protected ArrayList<PostImage> n() {
        return new ArrayList();
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void n6() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.k(this);
        if (r.e(this.b.getPostId()) == true) goto L5;
        this.n = System.currentTimeMillis();
        String r2 = this.b.getPostId();
        Intrinsics.e(r2);
        boolean r3 = !this.b.getLiked();
        m0 r4 = new m0();
        r4.j(this.b.getToken());
        r4.f(this.f);
        Unit r0 = Unit.a;
        B(r2, r3, r4, this.n);
    L5:
        b1 r7 = b1.a;
        int r8 = this.f;
        BasePostInfo r9 = this.b;
        r7.s0(r8, r9, this.h, !r9.getLiked(), this.g);
    }

    protected final int o() {
        return this.f;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void ob() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.r(this);
        H();
    }

    @Override // com.yy.appbase.service.audioplay.f
    public void onDataCapture(@Nullable byte[] r1) {
        com.yy.appbase.service.audioplay.f.a.a(this, r1);
    }

    @Override // com.yy.appbase.service.audioplay.f
    public void onDurationChanged(int r1) {
    }

    @Override // com.yy.appbase.service.audioplay.f
    public void onPlayComplete() {
        BasePostInfo r0 = this.b;
        if ((r0 instanceof CommonPostItemInfo) == true) goto L5;
        return;
    L5:
        if (o.e(r0) == null) goto L20;
        BasePostInfo r1 = this.b;
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.postinfo.CommonPostItemInfo");
        CommonPostItemInfo r2 = (CommonPostItemInfo) r1;
        com.yy.appbase.service.audioplay.g r3 = m();
        String r4 = null;
        if (r3 == null) goto L9;
        String r5 = r3.zf();
    L10:
        KtvSectionInfo r6 = r2.getKtvSection();
        if (r6 == null) goto L14;
        r4 = r6.getMAudioUrl();
    L14:
        if (Intrinsics.c(r5, r4) == false) goto L21;
        m r7 = this.d;
        if (r7 == null) goto L22;
        r7.setKtvPlayView(false);
        return;
    L22:
        return;
    L21:
        return;
    L9:
        r5 = null;
        goto L10
    }

    @Override // com.yy.appbase.service.audioplay.f
    public void onProgressChanged(int r1) {
    }

    @Override // com.yy.appbase.service.audioplay.f
    public void onStateChanged(int r9) {
        BasePostInfo r0 = this.b;
        if ((r0 instanceof CommonPostItemInfo) == true) goto L5;
        return;
    L5:
        if (o.e(r0) == null) goto L98;
        BasePostInfo r1 = this.b;
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.postinfo.CommonPostItemInfo");
        CommonPostItemInfo r2 = (CommonPostItemInfo) r1;
        com.yy.appbase.service.audioplay.g r3 = m();
        Integer r4 = null;
        if (r3 == null) goto L9;
        String r5 = r3.zf();
    L10:
        KtvSectionInfo r6 = r2.getKtvSection();
        if (r6 == null) goto L13;
        String r7 = r6.getMAudioUrl();
    L15:
        if (Intrinsics.c(r5, r7) == false) goto L90;
        com.yy.appbase.service.audioplay.g r8 = m();
        if (r8 != null) goto L19;
    L21:
        boolean r10 = false;
    L22:
        if (r10 == false) goto L90;
        com.yy.appbase.service.audioplay.g r11 = m();
        if (r11 == null) goto L27;
        String r12 = r11.zf();
    L29:
        if (r.e(r12) == true) goto L50;
        com.yy.appbase.service.audioplay.g r13 = m();
        if (r13 != null) goto L33;
    L35:
        boolean r14 = false;
    L36:
        if (r14 == true) goto L44;
        com.yy.appbase.service.audioplay.g r15 = m();
        if (r15 != null) goto L40;
    L42:
        boolean r16 = false;
    L43:
        if (r16 == false) goto L50;
    L40:
        if (r15.P2() != 7) goto L42;
        r16 = true;
    L44:
        com.yy.appbase.service.audioplay.g r17 = m();
        if (r17 == null) goto L47;
        r17.E9(this);
    L47:
        m r18 = this.d;
        if (r18 == null) goto L50;
        r18.setKtvPlayView(false);
        goto L50
    L33:
        if (r13.P2() != 8) goto L35;
        r14 = true;
    L50:
        com.yy.appbase.service.audioplay.g r19 = m();
        if (r19 == null) goto L53;
        r4 = Integer.valueOf(r19.P2());
    L53:
        if (r4 == null) goto L58;
        if (r4.intValue() != 1) goto L58;
    L89:
        ((com.yy.hiyo.voice.base.voiceprogressbar.b) ServiceManagerProxy.getService(com.yy.hiyo.voice.base.voiceprogressbar.b.class)).show();
        return;
    L58:
        if (r4 == null) goto L64;
        if (r4.intValue() == 3) goto L89;
    L64:
        if (r4 != null) goto L67;
    L70:
        if (r4 != null) goto L73;
    L74:
        if (r4 == null) goto L79;
        if (r4.intValue() != 7) goto L79;
    L88:
        ((com.yy.hiyo.voice.base.voiceprogressbar.b) ServiceManagerProxy.getService(com.yy.hiyo.voice.base.voiceprogressbar.b.class)).close();
    L69:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "music_close_click").p("music_close_click", this.b.getPostId()));
        return;
    L79:
        if (r4 == null) goto L84;
        if (r4.intValue() == (-1)) goto L88;
    L84:
        if (r4 != null) goto L87;
        return;
    L87:
        if (r4.intValue() == 5) goto L88;
        return;
    L73:
        if (r4.intValue() == 8) goto L88;
    L67:
        if (r4.intValue() != 4) goto L70;
        ((com.yy.hiyo.voice.base.voiceprogressbar.b) ServiceManagerProxy.getService(com.yy.hiyo.voice.base.voiceprogressbar.b.class)).pause();
        goto L69
    L27:
        r12 = null;
        goto L29
    L19:
        if (r8.my() != this.f) goto L21;
        r10 = true;
    L90:
        com.yy.appbase.service.audioplay.g r20 = m();
        if (r20 == null) goto L93;
        r20.E9(this);
    L93:
        m r21 = this.d;
        if (r21 == null) goto L102;
        r21.setKtvPlayView(false);
        return;
    L102:
        return;
    L13:
        r7 = null;
        goto L15
    L9:
        r5 = null;
        goto L10
    }

    @NotNull
    public final Context p() {
        return this.a;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public boolean pa() {
        return com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.B(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void pb(@Nullable String r3) {
        if (r3 == null) goto L5;
        ((h0) ServiceManagerProxy.c().U(h0.class)).sw(r3, "");
        return;
    }

    @NotNull
    public final BasePostInfo q() {
        return this.b;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    @CallSuper
    public void q6(int r11, @NotNull PostImage r12) {
        Intrinsics.checkNotNullParameter(r12, "postImage");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.j(this, r11, r12);
        ArrayList<TagBean> r0 = this.b.getMTags();
        if (r0 == null) goto L5;
        TagBean r1 = (TagBean) kotlin.collections.r.k0(r0, 0);
    L6:
        b1.a.k0(this.f, this.b, this.h, "1", r12.getMUrl(), r11, this.g);
        if (r1 != null) goto L9;
    L11:
        c0 r13 = ServiceManagerProxy.d();
        if (r13 == null) goto L17;
        com.yy.hiyo.bbs.base.service.h r14 = (com.yy.hiyo.bbs.base.service.h) r13.U(com.yy.hiyo.bbs.base.service.h.class);
        if (r14 == null) goto L17;
        r14.Ef(this.b.getPostId());
    L17:
        if (this.f != 1) goto L23;
        ArrayList<PostImage> r15 = n();
        if (r15 != null) goto L21;
        return;
    L21:
        if (r.f(r15) == true) goto L27;
        k(r11, r15);
        return;
    L27:
        return;
    L23:
        y(false, r11);
        return;
    L9:
        if (r1.getMType() != 8) goto L11;
        ((i0) ServiceManagerProxy.c().U(i0.class)).FI(Uri.parse(r1.getMJumpUrl()));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("post_id", this.b.getPostId()).p("activity_id", this.b.getActivityId()).p("function_id", "activity_post_link_click"));
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void q9() {
        if (com.yy.location.d.d() == false) goto L9;
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putString("city", this.b.getLocation());
        if (this.b.getToken() != null) goto L7;
        String r2 = "";
    L8:
        r1.putString("token", r2);
        r1.putBoolean("isFromList", false);
        r1.putInt("source", 2);
        r0.setData(r1);
        r0.what = com.yy.appbase.a.C0726a.j;
        v.r().v(r0);
        return;
    L7:
        r2 = this.b.getToken();
        goto L8
    L9:
        Context r3 = this.a;
        if ((r3 instanceof Activity) == false) goto L14;
        Intrinsics.f(r3, "null cannot be cast to non-null type android.app.Activity");
        com.yy.appbase.permission.helper.e.H((Activity) r3, new f(this), true);
        return;
    }

    protected final int r() {
        return this.h;
    }

    @Nullable
    protected final m s() {
        return this.d;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void s9() {
        if (this.j != null) goto L5;
        this.j = new com.yy.framework.core.ui.dialog.frame.h(this.a);
    L5:
        com.yy.hiyo.bbs.bussiness.post.postdetail.r r0 = new com.yy.hiyo.bbs.bussiness.post.postdetail.r(this.b);
        com.yy.framework.core.ui.dialog.frame.h r1 = this.j;
        if (r1 == null) goto L9;
        r1.y(r0);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.posttype.l
    public void setChannelPostInfo(@Nullable ChannelPostInfo r1) {
        this.l = r1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void u4(@NotNull com.yy.hiyo.bbs.base.bean.sectioninfo.a r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a.C1110a.p(this, r2);
        I5();
        b1.a.d0(this.b);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void u7() {
        if (this.b.getPostId() == null) goto L5;
        this.c.u(this.b, Md());
    L5:
        b1 r3 = b1.a;
        ArrayList<TagBean> r0 = this.b.getMTags();
        if (r0 == null) goto L13;
        TagBean r1 = (TagBean) kotlin.collections.r.k0(r0, 0);
        if (r1 == null) goto L13;
        String r2 = r1.getMId();
        if (r2 == null) goto L13;
        String r4 = r2;
    L14:
        String r5 = this.b.getPostId();
        if (r5 != null) goto L17;
        String r6 = "";
    L18:
        String r7 = this.b.getToken();
        if (r7 != null) goto L21;
        String r8 = "";
    L22:
        r3.f1(r4, r6, "1", r8, Md(), this.g);
        return;
    L21:
        r8 = r7;
        goto L22
    L17:
        r6 = r5;
    L13:
        r4 = "";
        goto L14
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.a
    public void y7(@Nullable KtvSectionInfo r3) {
        x(this, false, null, 2, null);
    }
}
