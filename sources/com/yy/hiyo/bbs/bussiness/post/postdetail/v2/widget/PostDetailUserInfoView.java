package com.yy.hiyo.bbs.bussiness.post.postdetail.v2.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.h;
import com.opensource.svgaplayer.z;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.d;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.j0;
import com.yy.appbase.service.t;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.appbase.user.UserBBSMedalInfo;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.k;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.a0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.databinding.d3;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.webservice.WebEnvSettings;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.medal.srv.mgr.MedalInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class PostDetailUserInfoView extends YYLinearLayout implements View.OnClickListener {

    @NotNull
    private final String a;

    @NotNull
    private final d3 b;

    @Nullable
    private BasePostInfo c;

    @Nullable
    private UserBBSMedalInfo d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;
    private int g;
    private int h;

    @Nullable
    private AttributeSet i;
    private int j;

    public static final class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ PostDetailUserInfoView a;

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.post.postdetail.v2.widget.PostDetailUserInfoView$a$a, reason: collision with other inner class name */
        public static final class C1103a implements g.d {
            final /* synthetic */ PostDetailUserInfoView a;
            final /* synthetic */ z b;

            C1103a(PostDetailUserInfoView r1, z r2) {
                this.a = r1;
                this.b = r2;
            }

            private final void a(Bitmap r4) {
                PostDetailUserInfoView.z(this.a).c.setVisibility(4);
                SVGADynamicEntity r0 = new SVGADynamicEntity();
                if (r4 == null) goto L5;
                r0.n(r4, "img_56");
            L5:
                h r5 = new h(this.b, r0);
                PostDetailUserInfoView.z(this.a).c.setImageDrawable(r5);
                PostDetailUserInfoView.z(this.a).c.A();
                PostDetailUserInfoView.z(this.a).c.setVisibility(0);
                PostDetailUserInfoView.z(this.a).b.setVisibility(4);
            }

            @Override // com.hiyo.hgimage.api.g
            public void onLoadFailed(@NotNull Exception r2) {
                Intrinsics.checkNotNullParameter(r2, "e");
                a(null);
            }

            @Override // com.yy.base.imageloader.g.d
            public void onResourceReady(@Nullable Bitmap r1) {
                a(r1);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.yy.base.imageloader.g.d
            public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
                k.a(this, r1, r2, r3);
            }

            @Override // com.hiyo.hgimage.api.g
            public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
                k.b(this, r1, r2, r3);
            }
        }

        a(PostDetailUserInfoView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r5) {
            if (r5 == null) goto L9;
            Context r0 = this.a.getContext();
            StringBuilder r1 = new StringBuilder();
            BasePostInfo r2 = PostDetailUserInfoView.A(this.a);
            if (r2 == null) goto L6;
            String r3 = r2.getCreatorAvatar();
        L7:
            r1.append(r3);
            r1.append(PostDetailUserInfoView.u(this.a));
            g.H(r0, r1.toString(), new C1103a(this.a, r5));
            return;
        L6:
            r3 = null;
            goto L7
        }
    }

    public static final class b implements j0 {
        final /* synthetic */ PostDetailUserInfoView a;

        b(PostDetailUserInfoView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.j0
        public void n(@Nullable List<Integer> r7) {
            BasePostInfo r0 = PostDetailUserInfoView.A(this.a);
            boolean r1 = false;
            if (r0 == null) goto L10;
            long r2 = PostDetailUserInfoView.z(this.a).b.getUid();
            Long r3 = r0.getCreatorUid();
            if (r3 == null) goto L10;
            if (r2 != r3.longValue()) goto L10;
            r1 = true;
        L10:
            if (r1 == true) goto L12;
            return;
        L12:
            if (r7 == null) goto L14;
            Integer r8 = (Integer) r.j0(r7);
        L15:
            PostDetailUserInfoView r4 = this.a;
            if (r8 == null) goto L19;
            PostDetailUserInfoView.z(r4).b.setHeadFrame(((t) ServiceManagerProxy.getService(t.class)).JD(r8.intValue()));
            return;
        L19:
            return;
        L14:
            r8 = null;
            goto L15
        }
    }

    public static final class c implements d {
        final /* synthetic */ PostDetailUserInfoView a;

        c(PostDetailUserInfoView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.d
        public void a(boolean r2) {
            HagoOfficialLabel r0 = PostDetailUserInfoView.z(this.a).f;
            if (r0 == null) goto L10;
            if (r2 == false) goto L7;
            int r3 = 0;
        L8:
            r0.setVisibility(r3);
            return;
        L7:
            r3 = 8;
            goto L8
        }

        @Override // com.yy.appbase.service.callback.d
        public void onFailed() {
            HagoOfficialLabel r0 = PostDetailUserInfoView.z(this.a).f;
            if (r0 == null) goto L7;
            r0.setVisibility(8);
            return;
        }
    }

    public PostDetailUserInfoView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5);
        String r6 = x1.j(75);
        Intrinsics.checkNotNullExpressionValue(r6, "getCircleThumbnailPostfi…HUMBNAIL_SMALL_SIZE\n    )");
        this.a = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r1 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        d3 r8 = d3.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…UserInfoBinding::inflate)");
        this.b = r8;
        this.f = new com.yy.base.event.kvo.helper.a(this);
        this.g = 1;
        this.h = -1;
        this.i = r5;
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r9 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = d3.b(r9, this);
        goto L7
    }

    public PostDetailUserInfoView(@NotNull Context r4, @NotNull AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5, r6);
        String r7 = x1.j(75);
        Intrinsics.checkNotNullExpressionValue(r7, "getCircleThumbnailPostfi…HUMBNAIL_SMALL_SIZE\n    )");
        this.a = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        d3 r10 = d3.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Vie…UserInfoBinding::inflate)");
        this.b = r10;
        this.f = new com.yy.base.event.kvo.helper.a(this);
        this.g = 1;
        this.h = -1;
        this.i = r5;
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r11 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r10 = d3.b(r11, this);
        goto L7
    }

    public static final /* synthetic */ BasePostInfo A(PostDetailUserInfoView r0) {
        return r0.c;
    }

    public static final /* synthetic */ void B(PostDetailUserInfoView r0, RelationInfo r1) {
        r0.V(r1);
    }

    private final void C(long r3) {
        this.f.d(((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(r3));
    }

    private final boolean D() {
        BasePostInfo r0 = this.c;
        String r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.getMCertificationIcon();
    L7:
        if (r2 != null) goto L9;
    L12:
        boolean r3 = true;
    L13:
        if (r3 == true) goto L19;
        this.b.s.setVisibility(0);
        this.b.r.setVisibility(8);
        RecycleImageView r4 = this.b.s;
        BasePostInfo r5 = this.c;
        if (r5 == null) goto L17;
        r1 = r5.getMCertificationIcon();
    L17:
        g.R(r4, r1, R.drawable.hago_offical);
        return true;
    L19:
        return false;
    L9:
        if (r2.length() == 0) goto L12;
        r3 = false;
        goto L13
    L5:
        r2 = null;
        goto L7
    }

    private final void E() {
        BasePostInfo r0 = this.c;
        if (r0 == null) goto L5;
        String r1 = r0.getCreatorVip();
    L7:
        if (Intrinsics.c(r1, "true") == false) goto L9;
        RecycleImageView r2 = this.b.r;
        int r3 = 0;
    L10:
        r2.setVisibility(r3);
        return;
    L9:
        r2 = this.b.r;
        r3 = 8;
        goto L10
    L5:
        r1 = null;
        goto L7
    }

    private final void F() {
        BasePostInfo r0 = this.c;
        Long r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.getCid();
    L7:
        if (TextUtils.isEmpty(r2) == false) goto L9;
        L();
    L57:
        BasePostInfo r3 = this.c;
        if (r3 == null) goto L60;
        b1.a.v0(this.g, r3, this.h, this.j);
    L60:
        b1.a.v1();
        return;
    L9:
        int r4 = this.j;
        if (r4 != 1) goto L12;
        EntryInfo r5 = new EntryInfo(FirstEntType.FRIENDS, "5", "-1");
    L33:
        BasePostInfo r6 = this.c;
        if (r6 == null) goto L36;
        String r7 = r6.getCid();
    L37:
        BasePostInfo r8 = this.c;
        if (r8 == null) goto L40;
        String r9 = r8.getPostId();
    L41:
        BasePostInfo r10 = this.c;
        if (r10 == null) goto L44;
        String r11 = r10.getToken();
    L45:
        BasePostInfo r12 = this.c;
        if (r12 == null) goto L48;
        r1 = r12.getCreatorUid();
    L48:
        Intrinsics.e(r1);
        long r13 = r1.longValue();
        com.yy.hiyo.bbs.base.d r14 = com.yy.hiyo.bbs.base.d.a;
        EnterParam.b r15 = EnterParam.of(r7, r9, r11, r13, r14.b(this.g)).Z(41).a0(r5);
        BasePostInfo r16 = this.c;
        if (r16 == null) goto L53;
        Long r17 = r16.getCreatorUid();
        if (r17 == null) goto L53;
        long r18 = r17.longValue();
    L54:
        EnterParam r19 = r15.o0("follow_uid", String.valueOf(r18)).V();
        Message r20 = Message.obtain();
        r20.what = com.yy.appbase.a.d.f;
        r20.obj = r19;
        v.r().v(r20);
        BasePostInfo r21 = this.c;
        if (r21 == null) goto L57;
        b1.a.u(r21.getPostId(), String.valueOf(r21.getCreatorUid()), r14.b(this.g));
    L53:
        r18 = -1;
        goto L54
    L44:
        r11 = null;
        goto L45
    L40:
        r9 = null;
        goto L41
    L36:
        r7 = null;
        goto L37
    L12:
        if (r4 != 2) goto L14;
        r5 = new EntryInfo(FirstEntType.FRIENDS, "3", "3");
        goto L33
    L14:
        if (r4 != 3) goto L16;
        r5 = new EntryInfo(FirstEntType.FRIENDS, "1", "3");
        goto L33
    L16:
        if (r4 != 4) goto L18;
        r5 = new EntryInfo(FirstEntType.BIG_PROFILE_CARD, "3", "3");
        goto L33
    L18:
        if (r4 != 9) goto L20;
        r5 = new EntryInfo(FirstEntType.FRIENDS, "4", "3");
        goto L33
    L20:
        if (r4 != 13) goto L22;
    L27:
        r5 = new EntryInfo(FirstEntType.BIG_PROFILE_CARD, "6", "3");
        goto L33
    L22:
        if (r4 != 16) goto L24;
        r5 = new EntryInfo(FirstEntType.FRIENDS, "7", "3");
        goto L33
    L24:
        if (r4 == 21) goto L27;
        r5 = new EntryInfo(FirstEntType.FRIENDS, null, null, 6, null);
        goto L33
    L5:
        r2 = null;
        goto L7
    }

    private final void H() {
        BasePostInfo r0 = this.c;
        if (r0 == null) goto L5;
        String r1 = r0.getMCertificationJump();
    L6:
        boolean r2 = true;
        if (r1 != null) goto L9;
    L12:
        boolean r3 = true;
    L13:
        if (r3 == true) goto L29;
        BasePostInfo r4 = this.c;
        if (r4 == null) goto L22;
        Long r5 = r4.getCreatorUid();
        long r6 = com.yy.appbase.account.b.n();
        if (r5 == null) goto L22;
        if (r5.longValue() != r6) goto L22;
    L23:
        if (r2 == true) goto L31;
        BasePostInfo r7 = this.c;
        if (r7 == null) goto L32;
        String r8 = r7.getMCertificationJump();
        if (r8 == null) goto L33;
        ((h0) ServiceManagerProxy.c().U(h0.class)).sw(r8, "");
        return;
    L33:
        return;
    L32:
        return;
    L31:
        return;
    L22:
        r2 = false;
        goto L23
    L29:
        com.yy.appbase.user.d.a(this.b.s);
        return;
    L9:
        if (r1.length() == 0) goto L12;
        r3 = false;
        goto L13
    L5:
        r1 = null;
        goto L6
    }

    private final void J() {
        BasePostInfo r0 = this.c;
        if (r0 == null) goto L8;
        Long r1 = r0.getCreatorUid();
        if (r1 == null) goto L9;
        long r9 = r1.longValue();
        com.yy.hiyo.relation.base.a.C2277a.b((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class), r9, com.yy.hiyo.relation.base.follow.c.a.b("9"), new PostDetailUserInfoView$follow$1$1(this), null, 8, null);
        com.yy.hiyo.bbs.base.a.o(com.yy.hiyo.bbs.base.a.a, this.c, r9, "9", this.g, this.j, null, 32, null);
        return;
    L9:
        return;
    }

    private final void K(Long r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        Bundle r0 = new Bundle();
        Message r1 = Message.obtain();
        r1.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        r0.putLong("target_uid", r5.longValue());
        r0.putSerializable("im_post", this.c);
        r1.setData(r0);
        v.r().n(r1);
    }

    private final void L() {
        ProfileReportBean r0 = new ProfileReportBean();
        BasePostInfo r1 = this.c;
        String r2 = null;
        if (r1 == null) goto L5;
        Long r3 = r1.getCreatorUid();
    L6:
        r0.setUid(r3);
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.f()));
        r0.setSource(17);
        r0.setPostInfo(this.c);
        v.r().d(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, 1, -1, r0);
        a0 r4 = new a0();
        r4.a = this.j;
        BasePostInfo r5 = this.c;
        if (r5 == null) goto L9;
        String r6 = r5.getPostId();
    L10:
        r4.b = r6;
        BasePostInfo r7 = this.c;
        if (r7 == null) goto L13;
        r2 = r7.getToken();
    L13:
        r4.c = r2;
        com.yy.hiyo.bbs.base.service.b r8 = (com.yy.hiyo.bbs.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.b.class);
        if (r8 == null) goto L17;
        r8.f3(r4);
        return;
    L17:
        return;
    L9:
        r6 = null;
        goto L10
    L5:
        r3 = null;
        goto L6
    }

    private final void M() {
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

    private final void N() {
        BasePostInfo r0 = this.c;
        if (r0 == null) goto L5;
        String r1 = r0.getCid();
    L7:
        if (TextUtils.isEmpty(r1) == false) goto L10;
        this.b.c.setVisibility(8);
        this.b.b.setVisibility(0);
        return;
    L10:
        if (isAttachToWindow() == true) goto L12;
        return;
    L12:
        DyResLoader r2 = DyResLoader.a;
        YYSvgaImageView r3 = this.b.c;
        com.yy.hiyo.dyres.inner.d r4 = com.yy.hiyo.channel.base.h.a;
        Intrinsics.checkNotNullExpressionValue(r4, "avatar_in_channel_wave");
        r2.k(r3, r4, new a(this));
        this.b.c.setVisibility(0);
        return;
    L5:
        r1 = null;
        goto L7
    }

    private static final void P(Long r2, PostDetailUserInfoView r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L7;
        com.yy.hiyo.relation.base.a r6 = (com.yy.hiyo.relation.base.a) r5.U(com.yy.hiyo.relation.base.a.class);
        if (r6 == null) goto L7;
        RelationInfo r7 = r6.zE(r2.longValue());
    L8:
        boolean r8 = true;
        if (r7 != null) goto L11;
    L13:
        r8 = false;
    L14:
        if (r8 == false) goto L16;
        r3.U();
        return;
    L16:
        r3.J();
        b1.a.w1("1");
        return;
    L11:
        if (r7.isFollow() != true) goto L13;
    L7:
        r7 = null;
        goto L8
    }

    private static final void T(PostDetailUserInfoView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        BasePostInfo r2 = r0.c;
        if (r2 == null) goto L5;
        Long r3 = r2.getCreatorUid();
    L6:
        r0.K(r3);
        b1.a.w1("2");
        return;
    L5:
        r3 = null;
        goto L6
    }

    private final void U() {
        BasePostInfo r0 = this.c;
        if (r0 == null) goto L8;
        Long r1 = r0.getCreatorUid();
        if (r1 == null) goto L9;
        long r2 = r1.longValue();
        com.yy.hiyo.relation.base.a.C2277a.f((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class), r2, new PostDetailUserInfoView$unFollow$1$1(this), null, 4, null);
        return;
    L9:
        return;
    }

    private final void V(RelationInfo r6) {
        if (r6.isFollow() == false) goto L21;
        BasePostInfo r0 = this.c;
        if (r0 == null) goto L9;
        r0.setRelation(r6);
    L9:
        if (((RelativeLayout) findViewById(R.id.rl_follow_and_chat)) == null) goto L26;
        this.b.j.setVisibility(8);
        BasePostInfo r7 = this.c;
        if (r7 == null) goto L18;
        Long r8 = r7.getCreatorUid();
        long r1 = com.yy.appbase.account.b.n();
        if (r8 == null) goto L18;
        if (r8.longValue() != r1) goto L18;
        boolean r9 = true;
    L19:
        if (r9 == true) goto L27;
        this.b.i.setVisibility(0);
        return;
    L27:
        return;
    L18:
        r9 = false;
        goto L19
    L26:
        return;
    L21:
        BasePostInfo r2 = this.c;
        if (r2 == null) goto L29;
        r2.setRelation(r6);
        return;
    }

    private final void X(long r3) {
        ((g0) ServiceManagerProxy.getService(g0.class)).Qt(r3, new c(this));
    }

    public static /* synthetic */ void r(PostDetailUserInfoView r0, View r1) {
        T(r0, r1);
    }

    public static /* synthetic */ void s(Long r0, PostDetailUserInfoView r1, View r2) {
        P(r0, r1, r2);
    }

    private final void setupNormalStyle(BasePostInfo r9) {
        this.b.l.setOnClickListener(this);
        this.b.b.setOnClickListener(this);
        this.b.c.setOnClickListener(this);
        this.b.s.setOnClickListener(this);
        this.b.r.setOnClickListener(this);
        this.b.r.setVisibility(8);
        g.R(this.b.b.getCircleImageView(), r9.getCreatorAvatar() + this.a, R.drawable.icon_avatar_default_male);
        this.b.b.setHeadFrame("");
        HeadFrameImageView r0 = this.b.b;
        Long r2 = r9.getCreatorUid();
        long r3 = 0;
        if (r2 == null) goto L5;
        long r5 = r2.longValue();
    L6:
        r0.setUid(r5);
        t r1 = (t) ServiceManagerProxy.getService(t.class);
        if (r1 == null) goto L12;
        Long r4 = r9.getCreatorUid();
        if (r4 == null) goto L11;
        r3 = r4.longValue();
    L11:
        r1.at(r3, new b(this));
    L12:
        this.b.l.setText(r9.getCreatorNick());
        this.b.k.setVisibility(8);
        String r6 = r9.getCid();
        boolean r7 = true;
        if (r6 != null) goto L15;
    L18:
        boolean r8 = true;
    L19:
        if (r8 == false) goto L28;
        BasePostInfo.a r10 = r9.getExtUserData();
        if (r10 != null) goto L23;
    L25:
        r7 = false;
    L26:
        if (r7 == false) goto L28;
        this.b.q.setVisibility(0);
    L29:
        Long r11 = r9.getCreatorUid();
        if (r11 == null) goto L32;
        UserBBSMedalInfo r12 = UserBBSMedalInfo.info(r11.longValue());
    L33:
        this.d = r12;
        this.f.d(r12);
        BasePostInfo r13 = this.c;
        if (r13 == null) goto L38;
        Long r14 = r13.getCreatorUid();
        if (r14 == null) goto L38;
        C(r14.longValue());
    L38:
        final Long r15 = r9.getCreatorUid();
        if (r15 == null) goto L45;
        r15.longValue();
        if (r15.longValue() != com.yy.appbase.account.b.n()) goto L43;
        this.b.j.setVisibility(8);
    L44:
        this.b.i.setVisibility(8);
        this.b.j.setOnClickListener(new com.yy.hiyo.bbs.bussiness.post.postdetail.v2.widget.a(r15, this));
        this.b.i.setOnClickListener(new com.yy.hiyo.bbs.bussiness.post.postdetail.v2.widget.b(this));
        goto L45
    L43:
        this.b.j.setVisibility(0);
    L45:
        this.b.r.setVisibility(8);
        this.b.k.setVisibility(8);
        return;
    L32:
        r12 = null;
        goto L33
    L23:
        if (r10.a() != true) goto L25;
    L28:
        this.b.q.setVisibility(8);
        goto L29
    L15:
        if (r6.length() == 0) goto L18;
        r8 = false;
        goto L19
    L5:
        r5 = 0;
        goto L6
    }

    public static final /* synthetic */ String u(PostDetailUserInfoView r0) {
        return r0.a;
    }

    public static final /* synthetic */ d3 z(PostDetailUserInfoView r0) {
        return r0.b;
    }

    public final void O(int r2, int r3, @NotNull BasePostInfo r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        if (Intrinsics.c(this.c, r4) == false) goto L5;
        return;
    L5:
        this.h = r2;
        this.j = r3;
        this.c = r4;
        setupNormalStyle(r4);
        Long r5 = r4.getCreatorUid();
        if (r5 == null) goto L8;
        UserBBSMedalInfo r6 = UserBBSMedalInfo.info(r5.longValue());
    L9:
        this.d = r6;
        this.f.d(r6);
        Long r7 = r4.getCreatorUid();
        if (r7 == null) goto L12;
        C(r7.longValue());
    L12:
        N();
        Long r8 = r4.getCreatorUid();
        if (r8 == null) goto L16;
        X(r8.longValue());
        return;
    L16:
        return;
    L8:
        r6 = null;
        goto L9
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@Nullable MotionEvent r5) {
        BasePostInfo r0 = this.c;
        boolean r1 = true;
        if (r0 == null) goto L10;
        Integer r2 = r0.getPublishStatus();
        if (r2 == null) goto L10;
        if (r2.intValue() != 2) goto L10;
        boolean r3 = true;
    L11:
        if (r3 == false) goto L33;
        if (r5 != null) goto L14;
    L16:
        boolean r4 = false;
    L17:
        if (r4 == false) goto L19;
        getParent().requestDisallowInterceptTouchEvent(true);
        goto L33
    L19:
        if (r5 != null) goto L21;
    L23:
        boolean r6 = false;
    L24:
        if (r6 == true) goto L31;
        if (r5 != null) goto L27;
    L29:
        r1 = false;
    L30:
        if (r1 == false) goto L33;
    L27:
        if (r5.getAction() != 3) goto L29;
    L31:
        getParent().requestDisallowInterceptTouchEvent(false);
        goto L33
    L21:
        if (r5.getAction() != 1) goto L23;
        r6 = true;
        goto L24
    L14:
        if (r5.getAction() != 0) goto L16;
        r4 = true;
    L33:
        return super.dispatchTouchEvent(r5);
    L10:
        r3 = false;
        goto L11
    }

    protected final int getMAttachPage() {
        return this.g;
    }

    public final int getMPostDetailFrom() {
        return this.j;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void initView() {
        TypedArray r0 = getContext().obtainStyledAttributes(this.i, new int[]{R.attr.attacthPage});
        Intrinsics.checkNotNullExpressionValue(r0, "context.obtainStyledAttr…trs, R.styleable.topView)");
        setOrientation(1);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        r0.recycle();
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        BasePostInfo r0 = this.c;
        if (r0 == null) goto L7;
        Long r1 = r0.getCreatorUid();
        if (r1 == null) goto L7;
        C(r1.longValue());
    L7:
        UserBBSMedalInfo r2 = this.d;
        if (r2 == null) goto L10;
        this.f.d(r2);
    L10:
        N();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r3) {
        if (r3 == null) goto L4;
        Integer r4 = Integer.valueOf(r3.getId());
    L6:
        if (r4 == null) goto L12;
        if (r4.intValue() != R.id.nickTv) goto L12;
        L();
        return;
    L12:
        if (r4 == null) goto L18;
        if (r4.intValue() != R.id.avatarIv) goto L18;
    L16:
        F();
        return;
    L18:
        if (r4 == null) goto L24;
        if (r4.intValue() == R.id.avatarSvga) goto L16;
    L24:
        if (r4 == null) goto L30;
        if (r4.intValue() != R.id.vpt_bbs_logo) goto L30;
        H();
        return;
    L30:
        if (r4 != null) goto L33;
        return;
    L33:
        if (r4.intValue() != R.id.vipIv) goto L39;
        M();
        return;
    L39:
        return;
    L4:
        r4 = null;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a();
        this.d = null;
        HeadFrameImageView r0 = this.b.b;
        if (r0 == null) goto L6;
        r0.clearAnimation();
        return;
    }

    @KvoMethodAnnotation(name = "medalInfoList", sourceClass = UserBBSMedalInfo.class, thread = 1)
    public void onUserMedalList(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        if (D() == false) goto L5;
        return;
    L5:
        Object r5 = r4.n(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(r5, "event.caseNewValue(ArrayList<MedalInfo>())");
        ArrayList r6 = (ArrayList) r5;
        if (r6.isEmpty() == false) goto L8;
        this.b.s.setVisibility(8);
        E();
        return;
    L8:
        this.b.s.setVisibility(0);
        this.b.r.setVisibility(8);
        RecycleImageView r0 = this.b.s;
        Object r7 = r6.get(0);
        Intrinsics.f(r7, "null cannot be cast to non-null type net.ihago.medal.srv.mgr.MedalInfo");
        g.Q(r0, ((MedalInfo) r7).url);
    }

    protected final void setMAttachPage(int r1) {
        this.g = r1;
    }

    public final void setMPostDetailFrom(int r1) {
        this.j = r1;
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public void updateFollowStatus(@NotNull com.yy.base.event.kvo.b r9) {
        Intrinsics.checkNotNullParameter(r9, "event");
        com.yy.base.event.kvo.e r10 = r9.t();
        Intrinsics.checkNotNullExpressionValue(r10, "event.source<RelationInfo>()");
        RelationInfo r11 = (RelationInfo) r10;
        boolean r0 = true;
        m.l("FollowView", "updateFollowStatus follow status: %d", new Object[]{Integer.valueOf(r11.getRelation().getValue())});
        if (r11.isFollow() == false) goto L15;
        this.b.j.setVisibility(8);
        BasePostInfo r12 = this.c;
        if (r12 == null) goto L12;
        Long r13 = r12.getCreatorUid();
        long r1 = com.yy.appbase.account.b.n();
        if (r13 == null) goto L12;
        if (r13.longValue() != r1) goto L12;
    L13:
        if (r0 == true) goto L28;
        this.b.i.setVisibility(0);
        return;
    L28:
        return;
    L12:
        r0 = false;
        goto L13
    L15:
        BasePostInfo r14 = this.c;
        if (r14 == null) goto L23;
        Long r15 = r14.getCreatorUid();
        long r4 = com.yy.appbase.account.b.n();
        if (r15 == null) goto L23;
        if (r15.longValue() != r4) goto L23;
    L24:
        if (r0 == true) goto L26;
        this.b.j.setVisibility(0);
    L26:
        this.b.i.setVisibility(8);
        return;
    L23:
        r0 = false;
        goto L24
    }
}
