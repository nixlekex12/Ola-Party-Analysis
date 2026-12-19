package com.yy.hiyo.user.profile.soloshow;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.RelativeLayout;
import androidx.annotation.DrawableRes;
import androidx.core.view.ViewCompat;
import androidx.core.view.g3;
import androidx.viewpager.widget.ViewPager;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.live.party.R;
import com.yy.appbase.data.Like.LikeInfo;
import com.yy.appbase.data.Like.LikeListBean;
import com.yy.appbase.data.ViewDimension;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.w;
import com.yy.appbase.service.callback.x;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.widget.MoveSpotLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.d1;
import com.yy.base.utils.e0;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.channelgame.IRoomGameListCallback;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.im.q;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.user.base.moduledata.UserProfileData;
import com.yy.hiyo.user.profile.adapter.ProfilePhotosVPAdapter;
import com.yy.hiyo.user.profile.widget.LikeLayout;
import com.yy.weight.YYPlaceHolderView;
import commodity.CommodityType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import net.ihago.ikxd.srv.like.CancelLikeReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class PhotoContainerView implements com.yy.hiyo.user.base.photo.b, View.OnClickListener {

    @NotNull
    public static final a D = null;

    @Nullable
    private com.yy.hiyo.user.profile.c A;

    @NotNull
    private final t B;

    @NotNull
    private final com.yy.appbase.service.callback.m C;
    private final long a;

    @NotNull
    private final DefaultWindow b;

    @Nullable
    private com.yy.hiyo.user.base.photo.a c;

    @Nullable
    private ProfilePhotosVPAdapter d;

    @NotNull
    private List<String> f;

    @NotNull
    private final List<com.yy.hiyo.user.profile.soloshow.c> g;

    @Nullable
    private ViewPager h;

    @Nullable
    private RecycleImageView i;

    @Nullable
    private ViewGroup j;

    @Nullable
    private MoveSpotLayout k;

    @Nullable
    private LikeLayout l;

    @Nullable
    private UserInfoKS m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;

    @Nullable
    private View r;

    @NotNull
    private final com.yy.base.event.kvo.helper.a s;

    @Nullable
    private View t;

    @Nullable
    private ObjectAnimator u;

    @Nullable
    private ObjectAnimator v;

    @Nullable
    private YYImageView w;
    private boolean x;
    private int y;
    private boolean z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements IRoomGameListCallback {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.base.callback.a<Boolean> b;

        b(String r1, com.yy.base.callback.a<Boolean> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.base.channelgame.IRoomGameListCallback
        public void onSuccess(int r5) {
            c0 r0 = ServiceManagerProxy.d();
            if (r0 == null) goto L7;
            com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
            if (r1 == null) goto L7;
            GameInfo r2 = r1.get3DSceneGameInfoByGid(this.a);
        L8:
            com.yy.base.logger.m.l("PhotoContainerView", "requestInVoiceRoomGameList code:" + r5 + " gameInfo:" + r2, new Object[0]);
            if (r2 == null) goto L11;
            com.yy.base.callback.a<Boolean> r6 = this.b;
            Boolean r3 = Boolean.TRUE;
        L12:
            r6.onResponse(r3);
            return;
        L11:
            com.yy.base.logger.m.d("PhotoContainerView", "requestInVoiceRoomGameList gameInfo is null gid:" + this.a, new Object[0]);
            r6 = this.b;
            r3 = Boolean.FALSE;
        L7:
            r2 = null;
            goto L8
        }
    }

    public static final class c implements x {
        final /* synthetic */ PhotoContainerView a;

        c(PhotoContainerView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.x
        public void b(@Nullable List<? extends LikeListBean.Uid> r4, int r5) {
            boolean r0 = false;
            com.yy.base.logger.m.d("PhotoContainerView", Thread.currentThread().getName() + ":getLikeStatus onUISuccess", new Object[0]);
            if (PhotoContainerView.t(this.a) == false) goto L5;
            return;
        L5:
            if (r.f(r4) == true) goto L9;
            Intrinsics.e(r4);
            if (r4.get(0).stat != 1) goto L9;
            r0 = true;
        L9:
            LikeLayout r6 = PhotoContainerView.u(this.a);
            if (r6 == null) goto L14;
            r6.i0(r0, this.a.V());
            return;
        }

        @Override // com.yy.appbase.service.callback.b0
        public void k(int r1, @Nullable String r2, @Nullable String r3) {
        }

        @Override // com.yy.appbase.service.callback.b0
        public void onError(@Nullable com.hiyo.grace.g<?> r1, @Nullable Exception r2, int r3) {
        }
    }

    public static final class d extends com.yy.appbase.callback.f {
        final /* synthetic */ PhotoContainerView a;

        d(PhotoContainerView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            super.onAnimationEnd(r3);
            if (PhotoContainerView.q(this.a) == null) goto L12;
            View r4 = PhotoContainerView.z(this.a);
            if ((r4 instanceof ViewGroup) == false) goto L7;
            ViewGroup r5 = (ViewGroup) r4;
        L8:
            if (r5 == null) goto L10;
            r5.removeView(PhotoContainerView.q(this.a));
        L10:
            PhotoContainerView.D(this.a, null);
            PhotoContainerView.E(this.a, null);
            return;
        L7:
            r5 = null;
            goto L8
        }
    }

    public static final class e implements ViewPager.OnPageChangeListener {
        final /* synthetic */ PhotoContainerView a;

        e(PhotoContainerView r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r2) {
            com.yy.hiyo.user.base.photo.a r0 = PhotoContainerView.s(this.a);
            if (r0 == null) goto L6;
            r0.onPageScrollStateChanged(r2);
            return;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r2, float r3, int r4) {
            if (PhotoContainerView.v(this.a) == null) goto L6;
            MoveSpotLayout r0 = PhotoContainerView.v(this.a);
            Intrinsics.e(r0);
            r0.S(r2, r3);
        L6:
            if (PhotoContainerView.y(this.a) == null) goto L9;
            ProfilePhotosVPAdapter r1 = PhotoContainerView.y(this.a);
            Intrinsics.e(r1);
            r1.onPageScrolled(r2, r3, r4);
            return;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r6) {
            if (this.a.R() == null) goto L9;
            com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "pic_click");
            StringBuilder r2 = new StringBuilder();
            UserInfoKS r3 = this.a.R();
            if (r3 == null) goto L7;
            Long r4 = Long.valueOf(r3.uid);
        L8:
            r2.append(r4);
            r2.append("");
            com.yy.yylite.commonbase.hiido.i.O(r0.p("other_uid", r2.toString()).p("num", PhotoContainerView.x(this.a).size() + ""));
            goto L9
        L7:
            r4 = null;
        L9:
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20027251").p("event", "slide").p("element_id", "10015"));
            ProfilePhotosVPAdapter r1 = PhotoContainerView.y(this.a);
            if (r1 == null) goto L13;
            r1.onPageSelected(r6);
        L13:
            if (r6 < PhotoContainerView.r(this.a).size()) goto L15;
            return;
        L15:
            if ((PhotoContainerView.r(this.a).get(r6) instanceof com.yy.hiyo.user.profile.soloshow.a) == false) goto L19;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("event", "generate_guide_expose").p("group_type", String.valueOf(2)));
            return;
        }
    }

    public static final class f implements com.yy.hiyo.user.profile.widget.c {
        final /* synthetic */ PhotoContainerView a;

        f(PhotoContainerView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.user.profile.widget.c
        public void a(boolean r2) {
            this.a.a0(r2);
        }

        @Override // com.yy.hiyo.user.profile.widget.c
        public long getUid() {
            return this.a.V();
        }
    }

    public static final class g implements com.yy.hiyo.user.profile.utils.a.InterfaceC2425a {
        final /* synthetic */ PhotoContainerView a;

        g(PhotoContainerView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.user.profile.utils.a.InterfaceC2425a
        public void a(boolean r3) {
            com.yy.hiyo.user.base.photo.a r0 = PhotoContainerView.s(this.a);
            if (r0 == null) goto L6;
            r0.hideLoading();
        L6:
            if (r3 == false) goto L8;
            Context r4 = this.a.S().getContext();
            int r1 = R.string.upload_success;
        L9:
            ToastUtils.q(r4, x0.k(r1), 0);
            return;
        L8:
            r4 = this.a.S().getContext();
            r1 = R.string.upload_failed;
            goto L9
        }
    }

    public static final class h implements w {
        final /* synthetic */ PhotoContainerView a;

        h(PhotoContainerView r1) {
            this.a = r1;
        }

        public static /* synthetic */ void p(PhotoContainerView r0) {
            q(r0);
        }

        private static final void q(PhotoContainerView r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            ToastUtils.q(r2.S().getContext(), x0.k(R.string.toast_block_already), 0);
        }

        @Override // com.yy.appbase.service.callback.w
        public void g(@NotNull LikeInfo r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "info");
            if (this.a.R() != null) goto L5;
            return;
        L5:
            if (PhotoContainerView.t(this.a) == true) goto L15;
            LikeLayout r5 = PhotoContainerView.u(this.a);
            if (r5 == null) goto L9;
            r5.i0(true, this.a.V());
        L9:
            LikeLayout r6 = PhotoContainerView.u(this.a);
            if (r6 == null) goto L12;
            r6.W(this.a.V());
        L12:
            LikeLayout r7 = PhotoContainerView.u(this.a);
            if (r7 == null) goto L15;
            r7.Y();
        L15:
            z r8 = z.i();
            int r9 = q.e;
            UserInfoKS r0 = this.a.R();
            if (r0 == null) goto L18;
            Long r1 = Long.valueOf(r0.uid);
        L19:
            r8.l(y.b(r9, r1));
            return;
        L18:
            r1 = null;
            goto L19
        }

        @Override // com.yy.appbase.service.callback.b0
        public void k(int r1, @Nullable String r2, @Nullable String r3) {
            PhotoContainerView.G(this.a);
        }

        @Override // com.yy.appbase.service.callback.w
        public void l() {
            final PhotoContainerView r0 = this.a;
            u.W(new m(r0));
        }

        @Override // com.yy.appbase.service.callback.b0
        public void onError(@Nullable com.hiyo.grace.g<?> r1, @Nullable Exception r2, int r3) {
            PhotoContainerView.G(this.a);
        }
    }

    public static final class i extends g3 {
        final /* synthetic */ PhotoContainerView a;

        i(PhotoContainerView r1) {
            this.a = r1;
        }

        @Override // androidx.core.view.f3
        public void b(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
            if (PhotoContainerView.w(this.a) == null) goto L6;
            RecycleImageView r3 = PhotoContainerView.w(this.a);
            Intrinsics.e(r3);
            r3.setVisibility(8);
            return;
        }
    }

    public static final class j implements x {
        final /* synthetic */ PhotoContainerView a;

        j(PhotoContainerView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.x
        public void b(@Nullable List<? extends LikeListBean.Uid> r5, int r6) {
            if (r5 != null) goto L4;
            return;
        L4:
            if (r5.size() > 0) goto L6;
            return;
        L6:
            if (PhotoContainerView.t(this.a) == true) goto L13;
            LikeLayout r7 = PhotoContainerView.u(this.a);
            if (r7 == null) goto L14;
            r7.h0(r5.get(0).mLikeNum, r5.get(0).newLikeNum, this.a.V());
            return;
        L14:
            return;
        }

        @Override // com.yy.appbase.service.callback.b0
        public void k(int r1, @Nullable String r2, @Nullable String r3) {
        }

        @Override // com.yy.appbase.service.callback.b0
        public void onError(@Nullable com.hiyo.grace.g<?> r1, @Nullable Exception r2, int r3) {
        }
    }

    @SourceDebugExtension
    public static final class k implements ProfilePhotosVPAdapter.d {
        final /* synthetic */ PhotoContainerView a;

        k(PhotoContainerView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.user.profile.adapter.ProfilePhotosVPAdapter.d
        public void a(@Nullable View r6, @NotNull com.yy.hiyo.user.profile.soloshow.c r7) {
            Intrinsics.checkNotNullParameter(r7, "type");
            if ((r7 instanceof com.yy.hiyo.user.profile.soloshow.d) == false) goto L13;
            int r8 = PhotoContainerView.x(this.a).indexOf(((com.yy.hiyo.user.profile.soloshow.d) r7).a());
            if (r8 >= 0) goto L7;
            r8 = 0;
        L7:
            PhotoContainerView r0 = this.a;
            PhotoContainerView.p(r0, r6, PhotoContainerView.x(r0), r8, 3);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20027251").p("element_id", "10004").p("event", "click"));
            if (this.a.R() != null) goto L10;
            return;
        L10:
            if (PhotoContainerView.x(this.a).isEmpty() == false) goto L17;
            com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "pic_click");
            StringBuilder r10 = new StringBuilder();
            UserInfoKS r1 = this.a.R();
            Intrinsics.e(r1);
            r10.append(r1.uid);
            r10.append("");
            com.yy.yylite.commonbase.hiido.i.O(r9.p("other_uid", r10.toString()).p("num", PhotoContainerView.x(this.a).size() + ""));
            return;
        L17:
            return;
        L13:
            if ((r7 instanceof com.yy.hiyo.user.profile.soloshow.a) == false) goto L19;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("event", "generate_avatar_click").p("group_type", String.valueOf(2)));
            PhotoContainerView.C(this.a);
            return;
        }

        @Override // com.yy.hiyo.user.profile.adapter.ProfilePhotosVPAdapter.d
        public void b() {
            com.yy.hiyo.channel.creator.service.c.a.a((com.yy.hiyo.channel.creator.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.creator.service.c.class), "10", null, 2, null);
        }
    }

    public static final class l implements ProfilePhotosVPAdapter.c {
        final /* synthetic */ PhotoContainerView a;

        l(PhotoContainerView r1) {
            this.a = r1;
        }

        public static /* synthetic */ void b(PhotoContainerView r0) {
            c(r0);
        }

        private static final void c(PhotoContainerView r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            PhotoContainerView.H(r1);
        }

        @Override // com.yy.hiyo.user.profile.adapter.ProfilePhotosVPAdapter.c
        public void a() {
            ViewPager r0 = PhotoContainerView.A(this.a);
            if (r0 == null) goto L6;
            final PhotoContainerView r1 = this.a;
            r0.postDelayed(new n(r1), 100);
            return;
        }
    }

    static {
        D = new a(null);
    }

    public PhotoContainerView(long r2, @NotNull DefaultWindow r4) {
        Intrinsics.checkNotNullParameter(r4, "mWindow");
        this.a = r2;
        this.b = r4;
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.s = new com.yy.base.event.kvo.helper.a(this);
        this.B = new com.yy.hiyo.user.profile.soloshow.h(this);
        this.C = new com.yy.hiyo.user.profile.soloshow.i(this);
    }

    public static final /* synthetic */ ViewPager A(PhotoContainerView r0) {
        return r0.h;
    }

    public static final /* synthetic */ int B(PhotoContainerView r0) {
        return r0.y;
    }

    public static final /* synthetic */ void C(PhotoContainerView r0) {
        r0.W();
    }

    public static final /* synthetic */ void D(PhotoContainerView r0, View r1) {
        r0.t = r1;
    }

    public static final /* synthetic */ void E(PhotoContainerView r0, ObjectAnimator r1) {
        r0.v = r1;
    }

    public static final /* synthetic */ void F(PhotoContainerView r0, int r1) {
        r0.y = r1;
    }

    public static final /* synthetic */ void G(PhotoContainerView r0) {
        r0.f0();
    }

    public static final /* synthetic */ void H(PhotoContainerView r0) {
        r0.k0();
    }

    private final void I() {
        if (com.yy.base.env.a.e() == false) goto L7;
        this.y |= 4;
        return;
    L7:
        if (this.a == com.yy.appbase.account.b.n()) goto L10;
        this.y |= 4;
        return;
    L10:
        ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).c2(new com.duowan.hiyo.dress.base.bean.b(this.a, false, false, false, true, 14, null), new PhotoContainerView$checkCreateDressGuide$1(this));
    }

    private final void J(boolean r5, com.yy.base.callback.a<Boolean> r6) {
        if (com.yy.base.env.a.e() == false) goto L6;
        r6.onResponse(Boolean.FALSE);
        return;
    L6:
        String r0 = ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).kO();
        if (r5 == false) goto L15;
        com.yy.hiyo.game.service.i r7 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r7 == null) goto L11;
        GameInfo r8 = r7.get3DSceneGameInfoByGid(r0);
    L12:
        if (r8 != null) goto L14;
        com.yy.base.logger.m.d("PhotoContainerView", "openShow gameInfo is null gid:" + r0, new Object[0]);
        ((IGameService) ServiceManagerProxy.getService(IGameService.class)).Lj().requestInVoiceRoomGameList(new b(r0, r6));
        return;
    L14:
        com.yy.base.logger.m.l("PhotoContainerView", "has solo game gid:" + r0, new Object[0]);
        Boolean r9 = Boolean.TRUE;
    L16:
        r6.onResponse(r9);
        return;
    L11:
        r8 = null;
        goto L12
    L15:
        com.yy.base.logger.m.l("PhotoContainerView", "soloshow not sync", new Object[0]);
        r9 = Boolean.FALSE;
        goto L16
    }

    private final void K() {
        StringBuilder r0 = new StringBuilder();
        r0.append("checkSetData ");
        String r1 = Integer.toString(this.y, CharsKt.checkRadix(2));
        Intrinsics.checkNotNullExpressionValue(r1, "toString(this, checkRadix(radix))");
        r0.append(r1);
        r0.append(", mAlbumDataList: ");
        r0.append(this.g.size());
        com.yy.base.logger.m.l("PhotoContainerView", r0.toString(), new Object[0]);
        if ((this.y & 7) == 7) goto L5;
        return;
    L5:
        l0();
    }

    private final void L() {
        ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).Rf(this.a, new com.yy.hiyo.user.profile.soloshow.j(this));
    }

    private static final void M(final PhotoContainerView r3, Boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r3.a);
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoService>().getUserInfo(uid)");
        boolean r1 = com.yy.appbase.extensions.f.g(r0);
        Intrinsics.checkNotNullExpressionValue(r4, "had");
        if (r4.booleanValue() == false) goto L6;
        if (r1 == false) goto L6;
        boolean r5 = true;
    L7:
        r3.J(r5, new com.yy.hiyo.user.profile.soloshow.k(r3));
        return;
    L6:
        r5 = false;
        goto L7
    }

    private static final void N(PhotoContainerView r3, Boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.y |= 2;
        kotlin.collections.r.H(r3.g, PhotoContainerView$checkSoloShow$1$1$1.INSTANCE);
        Intrinsics.checkNotNullExpressionValue(r4, "hadGame");
        if (r4.booleanValue() == false) goto L5;
        com.yy.base.logger.m.l("PhotoContainerView", "checkSoloShow show solo and remove create dress guide", new Object[0]);
        kotlin.collections.r.H(r3.g, PhotoContainerView$checkSoloShow$1$1$2.INSTANCE);
        r3.g.add(0, new p());
    L5:
        r3.K();
    }

    private final void O(View r6, List<String> r7, int r8, int r9) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.isEmpty() == true) goto L12;
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putLong("uid", this.a);
        r1.putInt("index", r8);
        r1.putStringArrayList("photo_list", new ArrayList(r7));
        if (r6 == null) goto L9;
        com.yy.hiyo.camera.base.b.a.e(r6);
        r1.putParcelable("view_dimension", new ViewDimension(r6));
    L9:
        r1.putBoolean("add_water_mark", true);
        r1.putInt("from_entrance", r9);
        UserInfoKS r10 = this.m;
        Intrinsics.e(r10);
        r1.putString("watermark_nick", r10.nick);
        r0.what = com.yy.framework.core.d.OPEN_WINDOW_PHOTO;
        r0.setData(r1);
        v.r().v(r0);
        return;
    }

    private final int P() {
        return (a1.f().m() * 250) / 360;
    }

    private final int T() {
        return (a1.f().m() * 17) / 18;
    }

    private final int U() {
        return this.g.size();
    }

    private final void W() {
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(com.yy.base.env.a.a() + "game/openDressPanel?category=" + CommodityType.CommodityTypeMakeUp.getValue() + "&source=10&delaySyncAvatar=30");
        kotlin.collections.r.H(this.g, PhotoContainerView$gotoDressMall$1.INSTANCE);
        this.z = true;
    }

    private static final void X(PhotoContainerView r5, y r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        boolean r1 = false;
        if (r6 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L13;
        Object r7 = r6.b;
        if ((r7 instanceof Boolean) == false) goto L12;
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.Boolean");
        r5.x = ((Boolean) r7).booleanValue();
    L12:
        ((com.yy.hiyo.user.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.user.base.service.a.class)).Yt(r5.a);
        return;
    L13:
        if (r6 != null) goto L15;
    L17:
        if (r1 == true) goto L19;
        return;
    L19:
        if (r5.d != null) goto L21;
        return;
    L21:
        if (r5.a == com.yy.appbase.account.b.n()) goto L23;
        return;
    L23:
        if (com.yy.hiyo.game.framework.engine.d.h(((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).kO()) != 1) goto L25;
        return;
    L25:
        ProfilePhotosVPAdapter r8 = r5.d;
        if (r8 == null) goto L28;
        r8.n();
    L28:
        r5.d = null;
        r5.L();
        return;
    L15:
        if (r6.a != a0.v0) goto L17;
        r1 = true;
        goto L17
    L5:
        if (r6.a != a0.B) goto L7;
        r2 = true;
        goto L8
    }

    private static final void Y(PhotoContainerView r3, String r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (TextUtils.isEmpty(r4) == false) goto L6;
        com.yy.base.featurelog.c.k("onAddPhotoClick album photo path is null");
        com.yy.base.featurelog.d.b("FTAddAvatarProfile", "onAddPhotoClick album photo path is null", new Object[0]);
        ToastUtils.q(r3.b.getContext(), x0.k(R.string.upload_failed), 0);
        return;
    L6:
        com.yy.hiyo.user.base.photo.a r0 = r3.c;
        if (r0 == null) goto L9;
        r0.showLoading();
    L9:
        Context r1 = r3.b.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mWindow.context");
        Intrinsics.checkNotNullExpressionValue(r4, "path");
        com.yy.hiyo.user.profile.utils.a.c(r1, r4, new g(r3));
    }

    private final void Z(boolean r7, @DrawableRes int r8) {
        View r0 = this.r;
        ViewGroup r2 = null;
        if ((r0 instanceof ViewGroup) == false) goto L5;
        ViewGroup r1 = (ViewGroup) r0;
    L6:
        if (r1 == null) goto L8;
        ViewGroup.LayoutParams r3 = r1.getLayoutParams();
    L9:
        if (r3 == null) goto L12;
        r3.height = P();
    L12:
        View r4 = this.r;
        if ((r4 instanceof ViewGroup) == false) goto L15;
        r2 = (ViewGroup) r4;
    L15:
        if (r2 == null) goto L18;
        r2.setLayoutParams(r3);
    L18:
        com.yy.hiyo.user.base.photo.a r5 = this.c;
        if (r5 == null) goto L21;
        r5.a();
    L21:
        ViewGroup r6 = this.j;
        if (r6 == null) goto L25;
        r6.setVisibility(8);
    L25:
        if (r7 == false) goto L31;
        long r9 = d1.n("key_last_time_show_add_photos_guidance", 0);
        if (this.f.size() > 3) goto L31;
        if ((System.currentTimeMillis() - r9) <= (com.yy.base.utils.m.a * ((long) 3))) goto L31;
        d1.x("key_last_time_show_add_photos_guidance", System.currentTimeMillis());
        d0();
    L31:
        n0(true, r8);
        return;
    L8:
        r3 = null;
        goto L9
    L5:
        r1 = null;
        goto L6
    }

    private final void b0() {
        long r1 = d1.n("key_last_time_show_add_photos_guidance", 0);
        d1.x("key_last_time_show_add_photos_guidance", Math.max(System.currentTimeMillis() - (((long) 2) * com.yy.base.utils.m.a), r1));
    }

    private final void c0(int r3, boolean r4) {
        if (this.g.isEmpty() == false) goto L5;
        return;
    L5:
        if (this.g.size() > r3) goto L8;
        return;
    L8:
        if (e0.i() == false) goto L10;
        ViewPager r0 = this.h;
        Intrinsics.e(r0);
        r0.setCurrentItem((this.g.size() - 1) - r3, r4);
        return;
    L10:
        ViewPager r1 = this.h;
        Intrinsics.e(r1);
        r1.setCurrentItem(r3, r4);
    }

    private final void d0() {
        if (this.t != null) goto L12;
        View r0 = this.r;
        if (r0 == null) goto L12;
        Intrinsics.e(r0);
        ViewStub r1 = (ViewStub) r0.findViewById(R.id.addPhotosGuidance);
        if (r1 == null) goto L11;
        ViewGroup.LayoutParams r2 = r1.getLayoutParams();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r3 = (RelativeLayout.LayoutParams) r2;
        View r4 = this.r;
        Intrinsics.e(r4);
        r3.bottomMargin = (int) (((((double) r4.getLayoutParams().height) * 0.238889d) + ((double) w0.d(15.0f))) - ((double) (w0.d(102.0f) / 2)));
        r1.setLayoutParams(r3);
        View r5 = r1.inflate();
        this.t = r5;
        if (r5 == null) goto L11;
        r5.setOnClickListener(this);
    L11:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "small_album_floatingtag_show"));
    L12:
        View r6 = this.r;
        if (r6 == null) goto L16;
        r6.post(new com.yy.hiyo.user.profile.soloshow.f(this));
        return;
    }

    private static final void e0(PhotoContainerView r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        View r0 = r5.t;
        if (r0 == null) goto L28;
        float[] r1 = new float[2];
        if (r0 == null) goto L7;
        float r3 = r0.getWidth();
    L8:
        r1[0] = r3;
        r1[1] = 0.0f;
        ObjectAnimator r2 = com.yy.base.ani.g.b(r0, "translationX", r1);
        r5.u = r2;
        if (r2 == null) goto L12;
        r2.setDuration(500);
    L12:
        ObjectAnimator r4 = r5.u;
        if (r4 == null) goto L16;
        r4.setInterpolator(new AccelerateDecelerateInterpolator());
    L16:
        ObjectAnimator r6 = r5.u;
        if (r6 == null) goto L20;
        r6.setRepeatCount(0);
    L20:
        ObjectAnimator r7 = r5.u;
        if (r7 == null) goto L23;
        r7.start();
    L23:
        View r8 = r5.t;
        if (r8 == null) goto L29;
        r8.setVisibility(0);
        return;
    L29:
        return;
    L7:
        r3 = 0.0f;
        goto L8
    }

    private final void f0() {
        u.W(new com.yy.hiyo.user.profile.soloshow.l(this));
    }

    public static /* synthetic */ void g(PhotoContainerView r0, String r1) {
        Y(r0, r1);
    }

    private static final void g0(PhotoContainerView r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.p == false) goto L5;
        return;
    L5:
        ToastUtils.q(r2.b.getContext(), x0.k(R.string.check_network_and_retry), 0);
    }

    public static /* synthetic */ void h(PhotoContainerView r0, y r1) {
        X(r0, r1);
    }

    private final void h0(int r5) {
        com.yy.base.logger.m.l("PhotoContainerView", "guide animator：" + r5, new Object[0]);
        if (this.n == true) goto L6;
        return;
    L6:
        if (this.o == false) goto L9;
        return;
    L9:
        if (r5 > 1) goto L11;
        return;
    L11:
        if (d1.g("show_scroll_photo_animator", true) == false) goto L15;
        this.q = true;
        c0(0, false);
        d1.u("show_scroll_photo_animator", false);
        com.yy.hiyo.user.profile.c r0 = new com.yy.hiyo.user.profile.c(this.r, this.h, r5);
        this.A = r0;
        r0.i();
        return;
    }

    public static /* synthetic */ void i(PhotoContainerView r0, Boolean r1) {
        M(r0, r1);
    }

    public static /* synthetic */ void j(PhotoContainerView r0) {
        j0(r0);
    }

    private static final void j0(PhotoContainerView r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.q == false) goto L5;
    L21:
        r4.h0(r4.U());
        return;
    L5:
        if (d1.g("show_scroll_photo_animator", true) == true) goto L21;
        if ((!r4.f.isEmpty()) == false) goto L21;
        if (r4.f.size() < 2) goto L21;
        if (r4.p == true) goto L21;
        int r2 = 0;
        Iterator<com.yy.hiyo.user.profile.soloshow.c> r0 = r4.g.iterator();
    L14:
        if (r0.hasNext() == false) goto L19;
        if ((r0.next() instanceof com.yy.hiyo.user.profile.soloshow.d) == true) goto L20;
        r2 = r2 + 1;
    L20:
        r4.c0(r2 + 1, true);
        goto L21
    L19:
        r2 = -1;
        goto L20
    }

    public static /* synthetic */ void k(PhotoContainerView r0) {
        e0(r0);
    }

    private final void k0() {
        RecycleImageView r0 = this.i;
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.n == false) goto L10;
        Intrinsics.e(r0);
        if (r0.getVisibility() != 0) goto L10;
        RecycleImageView r1 = this.i;
        Intrinsics.e(r1);
        ViewCompat.e(r1).b(0.0f).i(1000).j(new AccelerateDecelerateInterpolator()).k(new i(this)).o();
        return;
    L10:
        RecycleImageView r2 = this.i;
        Intrinsics.e(r2);
        r2.setVisibility(8);
    }

    public static /* synthetic */ void l(PhotoContainerView r0) {
        g0(r0);
    }

    private final void l0() {
        if (com.yy.appbase.account.b.n() != this.a) goto L5;
        boolean r0 = true;
    L6:
        int r1 = R.drawable.img_user_profile_no_album;
        if (r0 == false) goto L9;
        r1 = R.drawable.img_my_user_profile_no_album;
    L9:
        if (r0 == false) goto L11;
        b0();
    L11:
        Z(r0, r1);
        return;
    L5:
        r0 = false;
        goto L6
    }

    public static /* synthetic */ void m(PhotoContainerView r0, int r1) {
        o0(r0, r1);
    }

    private final void m0() {
        ((g0) ServiceManagerProxy.getService(g0.class)).PM(this.a, new j(this));
    }

    public static /* synthetic */ void n(PhotoContainerView r0, Boolean r1) {
        N(r0, r1);
    }

    private final void n0(boolean r8, @DrawableRes int r9) {
        if (e0.i() == false) goto L5;
        kotlin.collections.r.V(this.f);
        kotlin.collections.r.V(this.g);
    L5:
        ProfilePhotosVPAdapter r0 = this.d;
        if (r0 != null) goto L17;
        ProfilePhotosVPAdapter r1 = new ProfilePhotosVPAdapter(this.g, this.a, this.b, this.C);
        this.d = r1;
        r1.t(new k(this));
        ProfilePhotosVPAdapter r2 = this.d;
        if (r2 == null) goto L10;
        r2.s(new l(this));
    L10:
        int r3 = a1.f().m();
        ProfilePhotosVPAdapter r4 = this.d;
        if (r4 == null) goto L13;
        r4.u(r3, T());
    L13:
        ProfilePhotosVPAdapter r5 = this.d;
        if (r5 == null) goto L16;
        r5.v(r9);
    L16:
        ViewPager r10 = this.h;
        Intrinsics.e(r10);
        r10.setAdapter(this.d);
    L19:
        final int r11 = U();
        c0(0, false);
        MoveSpotLayout r6 = this.k;
        Intrinsics.e(r6);
        ViewPager r7 = this.h;
        Intrinsics.e(r7);
        r6.T(r11, r7.getCurrentItem());
        if (r8 == false) goto L23;
        u.X(new com.yy.hiyo.user.profile.soloshow.e(this, r11), 500);
        return;
    L23:
        return;
    L17:
        if (r0 == null) goto L19;
        r0.r(this.g);
        goto L19
    }

    public static final /* synthetic */ void o(PhotoContainerView r0) {
        r0.K();
    }

    private static final void o0(PhotoContainerView r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.p == true) goto L6;
        r1.h0(r2);
        return;
    }

    public static final /* synthetic */ void p(PhotoContainerView r0, View r1, List r2, int r3, int r4) {
        r0.O(r1, r2, r3, r4);
    }

    public static final /* synthetic */ View q(PhotoContainerView r0) {
        return r0.t;
    }

    public static final /* synthetic */ List r(PhotoContainerView r0) {
        return r0.g;
    }

    public static final /* synthetic */ com.yy.hiyo.user.base.photo.a s(PhotoContainerView r0) {
        return r0.c;
    }

    public static final /* synthetic */ boolean t(PhotoContainerView r0) {
        return r0.p;
    }

    public static final /* synthetic */ LikeLayout u(PhotoContainerView r0) {
        return r0.l;
    }

    public static final /* synthetic */ MoveSpotLayout v(PhotoContainerView r0) {
        return r0.k;
    }

    public static final /* synthetic */ RecycleImageView w(PhotoContainerView r0) {
        return r0.i;
    }

    public static final /* synthetic */ List x(PhotoContainerView r0) {
        return r0.f;
    }

    public static final /* synthetic */ ProfilePhotosVPAdapter y(PhotoContainerView r0) {
        return r0.d;
    }

    public static final /* synthetic */ View z(PhotoContainerView r0) {
        return r0.r;
    }

    public final void Q() {
        ((g0) ServiceManagerProxy.getService(g0.class)).y5(this.a, new c(this));
        com.yy.base.logger.m.l("PhotoContainerView", "start to get like count", new Object[0]);
        m0();
    }

    @Nullable
    public final UserInfoKS R() {
        return this.m;
    }

    @NotNull
    public final DefaultWindow S() {
        return this.b;
    }

    public final long V() {
        return this.a;
    }

    @Override // com.yy.hiyo.user.base.photo.b
    public void a(boolean r4) {
        com.yy.base.logger.m.l("PhotoContainerView", "setHadShowCompleteTip:" + r4, new Object[0]);
        this.o = r4;
    }

    public final void a0(boolean r5) {
        if (r5 == true) goto L4;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "like_click").p("other_uid", String.valueOf(this.a)));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023793").p("function_id", "like_click"));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20027251").p("event", "click").p("element_id", "10003 "));
        ((g0) ServiceManagerProxy.getService(g0.class)).Zt(this.a, new h(this));
        return;
    L4:
        CancelLikeReq r6 = new CancelLikeReq.Builder().target_uid(Long.valueOf(this.a)).build();
        p0.a r0 = p0.a;
        Object r1 = net.ihago.ikxd.srv.like.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r6, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.ikxd.srv.like.a) ((com.yy.hiyo.proto.l) r1)).a(r6).a().a(new PhotoContainerView$onLikeLayoutClick$2(this));
    }

    @Override // com.yy.hiyo.user.base.photo.b
    public void b() {
        com.yy.base.logger.m.l("PhotoContainerView", "initView", new Object[0]);
        Q();
        MoveSpotLayout r0 = this.k;
        if (r0 == null) goto L5;
        r0.setSpotHorizontalPadding(1);
    L5:
        MoveSpotLayout r1 = this.k;
        if (r1 == null) goto L8;
        r1.setSmoothSpotSelectRes(R.drawable.profile_image_select);
    L8:
        MoveSpotLayout r2 = this.k;
        if (r2 == null) goto L11;
        r2.setSmoothSpotNormalRes(R.drawable.profile_image_normal);
    L11:
        ViewPager r3 = this.h;
        if (r3 == null) goto L14;
        r3.addOnPageChangeListener(new e(this));
    L14:
        LikeLayout r4 = this.l;
        if (r4 == null) goto L17;
        r4.d0(this.a);
    L17:
        LikeLayout r5 = this.l;
        if (r5 == null) goto L20;
        r5.setLikeBtnClickListener(new f(this));
    L20:
        LikeLayout r6 = this.l;
        if (r6 == null) goto L24;
        r6.k0(this.a);
        return;
    }

    @Override // com.yy.hiyo.user.base.photo.b
    public void c(@Nullable UserInfoKS r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (this.p == true) goto L9;
        com.yy.base.logger.m.l("PhotoContainerView", "updateUserInfo", new Object[0]);
        this.m = r4;
        z.i().p(a0.B, this.B);
        z.i().p(a0.v0, this.B);
        this.s.a();
        this.s.d(this.m);
        UserProfileData r5 = ((com.yy.hiyo.user.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.user.base.service.a.class)).YL(r4.uid);
        this.s.d(r5);
        return;
    }

    @Override // com.yy.hiyo.user.base.photo.b
    public void d() {
        ObjectAnimator r0 = this.u;
        if (r0 == null) goto L27;
        if (r0 == null) goto L6;
        r0.cancel();
    L6:
        this.u = null;
        View r1 = this.t;
        if (r1 != null) goto L9;
        return;
    L9:
        float[] r2 = new float[2];
        float r3 = 0.0f;
        r2[0] = 0.0f;
        if (r1 == null) goto L12;
        r3 = r1.getWidth();
    L12:
        r2[1] = r3;
        ObjectAnimator r4 = com.yy.base.ani.g.b(r1, "translationX", r2);
        this.v = r4;
        if (r4 == null) goto L15;
        r4.addListener(new d(this));
    L15:
        ObjectAnimator r5 = this.v;
        if (r5 == null) goto L19;
        r5.setDuration(500);
    L19:
        ObjectAnimator r6 = this.v;
        if (r6 == null) goto L23;
        r6.setRepeatCount(0);
    L23:
        ObjectAnimator r7 = this.v;
        if (r7 == null) goto L28;
        r7.start();
        return;
    L28:
        return;
    }

    @Override // com.yy.hiyo.user.base.photo.b
    public void e(boolean r4) {
        com.yy.base.logger.m.l("PhotoContainerView", "playLikeSvga:" + r4, new Object[0]);
        if (r4 == false) goto L8;
        LikeLayout r5 = this.l;
        if (r5 == null) goto L9;
        r5.Z();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.user.base.photo.b
    @NotNull
    public View f(@NotNull YYPlaceHolderView r4, @NotNull com.yy.hiyo.user.base.photo.a r5) {
        Intrinsics.checkNotNullParameter(r4, "stub");
        Intrinsics.checkNotNullParameter(r5, "callback");
        com.yy.base.logger.m.l("PhotoContainerView", "inflate", new Object[0]);
        this.c = r5;
        View r6 = View.inflate(r4.getContext(), R.layout.layout_new_photos_container_view, null);
        this.h = (ViewPager) r6.findViewById(R.id.vp_photos);
        this.i = (RecycleImageView) r6.findViewById(R.id.noAlbumDefaultImage);
        this.j = (ViewGroup) r6.findViewById(R.id.add_album_container);
        this.k = (MoveSpotLayout) r6.findViewById(R.id.llyt_spots_container);
        this.l = (LikeLayout) r6.findViewById(R.id.likeLayout);
        this.w = (YYImageView) r6.findViewById(R.id.topShadow);
        Intrinsics.checkNotNullExpressionValue(r6, "root");
        r4.c(r6);
        this.r = r6;
        L();
        I();
        return r6;
    }

    public void i0() {
        u.X(new com.yy.hiyo.user.profile.soloshow.g(this), 500);
    }

    @KvoMethodAnnotation(name = "albumListReqFinish", sourceClass = UserProfileData.class)
    public final void onAlbumReqFinish(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        UserProfileData r5 = (UserProfileData) r4.t();
        if (r5.getAlbumListReqFinish() == false) goto L10;
        int r0 = this.y;
        if ((r0 & 1) == 1) goto L11;
        this.y = r0 | 1;
        if (r5.getAlbumList().isEmpty() == false) goto L12;
        K();
        return;
    L12:
        return;
    L11:
        return;
    }

    @KvoMethodAnnotation(name = "albumList", sourceClass = UserProfileData.class)
    public final void onAlbumUpdate(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "event");
        com.yy.base.logger.m.l("PhotoContainerView", "onAlbumUpdate mIsRecycle:" + this.p, new Object[0]);
        if (this.p == false) goto L6;
        return;
    L6:
        if (((UserProfileData) r6.t()).getAlbumListReqFinish() == false) goto L8;
        this.y |= 1;
    L8:
        Object r7 = r6.o();
        Intrinsics.e(r7);
        com.yy.base.event.kvo.list.a r8 = (com.yy.base.event.kvo.list.a) r7;
        this.f.clear();
        this.f.addAll(r8);
        kotlin.collections.r.H(this.g, AnonymousClass1.INSTANCE);
        if (r8.isEmpty() == false) goto L11;
        this.g.add(new com.yy.hiyo.user.profile.soloshow.b());
    L16:
        ProfilePhotosVPAdapter r9 = this.d;
        if (r9 == null) goto L19;
        r9.n();
    L19:
        this.d = null;
        K();
        return;
    L11:
        this.y |= 1;
        List<com.yy.hiyo.user.profile.soloshow.c> r0 = this.g;
        ArrayList r1 = new ArrayList(kotlin.collections.r.w(r8, 10));
        Iterator<T> r10 = r8.iterator();
    L13:
        if (r10.hasNext() == false) goto L15;
        String r2 = (String) r10.next();
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.add(new com.yy.hiyo.user.profile.soloshow.d(r2));
        goto L13
    L15:
        r0.addAll(r1);
        goto L16
    }

    @Override // com.yy.hiyo.user.base.photo.b
    public void onBack() {
        ProfilePhotosVPAdapter r0 = this.d;
        if (r0 == null) goto L6;
        r0.l();
        return;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r4) {
        if (r4 != null) goto L5;
    L7:
        boolean r5 = false;
    L8:
        if (r5 == false) goto L11;
        O(null, this.f, 0, 4);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "small_album_floatingtag_click"));
        return;
    L11:
        return;
    L5:
        if (r4.getId() != R.id.addPhotosGuidance) goto L7;
        r5 = true;
        goto L8
    }

    @Override // com.yy.hiyo.user.base.photo.b
    public void onDetach() {
        com.yy.base.logger.m.l("PhotoContainerView", "onDetach", new Object[0]);
        this.p = true;
        ProfilePhotosVPAdapter r0 = this.d;
        if (r0 == null) goto L5;
        r0.n();
    L5:
        LikeLayout r1 = this.l;
        if (r1 == null) goto L8;
        r1.g0();
    L8:
        RecycleImageView r2 = this.i;
        if (r2 == null) goto L11;
        r2.clearAnimation();
    L11:
        this.s.a();
        com.yy.hiyo.user.profile.c r3 = this.A;
        if (r3 == null) goto L14;
        r3.g();
    L14:
        this.A = null;
    }

    @Override // com.yy.hiyo.user.base.photo.b
    public void onHide() {
        com.yy.base.logger.m.l("PhotoContainerView", "onHide", new Object[0]);
        this.n = false;
        ProfilePhotosVPAdapter r0 = this.d;
        if (r0 == null) goto L6;
        r0.p();
        return;
    }

    @Override // com.yy.hiyo.user.base.photo.b
    public void onShow() {
        com.yy.base.logger.m.l("PhotoContainerView", "onShow", new Object[0]);
        this.n = true;
        if (this.z == false) goto L5;
        this.z = false;
        K();
    L5:
        ProfilePhotosVPAdapter r1 = this.d;
        if (r1 == null) goto L9;
        r1.q();
    L9:
        if (this.x == false) goto L12;
        i0();
        this.x = false;
        return;
    }
}
