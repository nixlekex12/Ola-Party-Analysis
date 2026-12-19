package com.yy.im.module.room.refactor.viewmodel;

import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.im.base.data.ListDataState;
import com.yy.hiyo.mixmodule.base.whatsappsticker.bean.Sticker;
import com.yy.im.chatim.IMContext;
import com.yy.im.chatim.IMViewModel;
import com.yy.im.module.room.post.NoSocialGuideAndNewPostComponent;
import com.yy.im.module.room.post.PostQuoteView;
import com.yy.im.module.room.utils.NoSocialGuideHandler;
import com.yy.im.module.room.widget.ChatBottomEmotionGuideLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.tag.VerifyStatus;
import net.ihago.bbs.srv.mgr.ECode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class IMPostVM extends IMViewModel implements com.yy.im.module.room.refactor.callback.c, com.yy.hiyo.im.base.e {

    @NotNull
    public static final a m = null;

    @Nullable
    private ChatBottomEmotionGuideLayout f;

    @Nullable
    private PostQuoteView g;

    @NotNull
    private final NoSocialGuideAndNewPostComponent h;

    @Nullable
    private YYImageView i;

    @Nullable
    private com.yy.im.model.a j;
    private boolean k;

    @NotNull
    private final kotlin.j l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Animation.AnimationListener {
        final /* synthetic */ IMPostVM a;

        b(IMPostVM r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@NotNull Animation r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            YYImageView r3 = IMPostVM.ff(this.a);
            if (r3 == null) goto L7;
            r3.setVisibility(8);
            return;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(@NotNull Animation r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(@NotNull Animation r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }
    }

    public static final class c implements PostQuoteView.a {
        final /* synthetic */ IMPostVM a;

        c(IMPostVM r1) {
            this.a = r1;
        }

        @Override // com.yy.im.module.room.post.PostQuoteView.a
        public void close() {
            this.a.lf();
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ IMPostVM a;
        final /* synthetic */ List b;

        public d(IMPostVM r1, List r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            IMPostVM r0 = this.a;
            List r1 = this.b;
            if (r1 != null) goto L6;
            r1 = kotlin.collections.r.m();
        L6:
            IMPostVM.gf(r0, r1);
        }
    }

    public static final class e implements com.yy.hiyo.bbs.base.callback.f {
        final /* synthetic */ IMPostVM a;
        final /* synthetic */ com.yy.hiyo.im.base.data.c b;

        e(IMPostVM r1, com.yy.hiyo.im.base.data.c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.bbs.base.callback.f
        public void a(@NotNull String r1, @Nullable String r2, int r3) {
            Intrinsics.checkNotNullParameter(r1, "postId");
            if (r3 != ECode.E_CODE_POST_NOT_EXIST.getValue()) goto L6;
            IMPostVM.hf(this.a, this.b);
            return;
        }

        @Override // com.yy.hiyo.bbs.base.callback.f
        public void b(@NotNull String r2, @Nullable BasePostInfo r3) {
            Intrinsics.checkNotNullParameter(r2, "postId");
            boolean r4 = false;
            if (r3 != null) goto L5;
        L7:
            if (r4 == false) goto L10;
            IMPostVM.hf(this.a, this.b);
            return;
        L10:
            return;
        L5:
            if (r3.getVerifyStatus() != VerifyStatus.VERIFY_STATUS_ILLEGAL.getValue()) goto L7;
            r4 = true;
            goto L7
        }
    }

    @SourceDebugExtension
    public static final class f implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ IMPostVM b;

        public f(String r1, IMPostVM r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            List r0 = com.yy.base.utils.json.a.i(this.a, Sticker.class);     // Catch: Exception -> L4
        L6:
            com.yy.base.taskexecutor.u.X(new g(this.b, r0), 0);
            return;
        L4:
            e = move-exception;
            com.yy.base.logger.m.l("IMViewModel", "parse sticker json failed: " + e, new Object[0]);
            r0 = kotlin.collections.r.m();
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class g implements Runnable {
        final /* synthetic */ IMPostVM a;
        final /* synthetic */ List b;

        public g(IMPostVM r1, List r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ChatBottomEmotionGuideLayout r0 = IMPostVM.ef(this.a);
            if (r0 == null) goto L5;
            Intrinsics.checkNotNullExpressionValue(this.b, "stickerList");
            r0.s3(this.b);
        L5:
            this.a.getMvpContext().D().Cf(false);
        }
    }

    static {
        m = new a(null);
    }

    public IMPostVM() {
        this.h = new NoSocialGuideAndNewPostComponent();
        this.l = kotlin.k.a(LazyThreadSafetyMode.NONE, new IMPostVM$mAutoSayHiRunnable$2(this));
    }

    private final void Af() {
        UserInfoKS r1 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r1, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
        final UserInfoKS r0 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(Ye());
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IUserInfoServ… .getUserInfo(mTargetUid)");
        this.h.e(getMvpContext().Q().n(), r1, r0, new IMPostVM$triggerSayHi$1(this, r0));
    }

    public static /* synthetic */ void bf(IMPostVM r0) {
        mf(r0);
    }

    public static /* synthetic */ void cf(IMPostVM r0, com.yy.hiyo.im.r r1) {
        uf(r0, r1);
    }

    public static /* synthetic */ void df(IMPostVM r0, View r1) {
        rf(r0, r1);
    }

    public static final /* synthetic */ ChatBottomEmotionGuideLayout ef(IMPostVM r0) {
        return r0.f;
    }

    public static final /* synthetic */ YYImageView ff(IMPostVM r0) {
        return r0.i;
    }

    public static final /* synthetic */ void gf(IMPostVM r0, List r1) {
        r0.xf(r1);
    }

    public static final /* synthetic */ void hf(IMPostVM r0, com.yy.hiyo.im.base.data.c r1) {
        r0.yf(r1);
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public static final /* synthetic */ void m810if(IMPostVM r0, boolean r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void jf(IMPostVM r0) {
        r0.Af();
    }

    private final void kf(long r2) {
        if (this.k == false) goto L6;
        com.yy.base.taskexecutor.u.Y(nf());
        com.yy.base.taskexecutor.u.X(nf(), r2);
        return;
    }

    private static final void mf(IMPostVM r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        PostQuoteView r2 = r1.g;
        if (r2 == null) goto L7;
        r2.setVisibility(8);
        return;
    }

    private final Runnable nf() {
        return (Runnable) this.l.getValue();
    }

    private static final void rf(IMPostVM r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Af();
    }

    private static final void uf(IMPostVM r1, com.yy.hiyo.im.r r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r2.wx().h(r1);
    }

    private final void vf() {
        if (this.h.l() == false) goto L5;
    L8:
        this.h.h();
        pf();
        return;
    L5:
        if (this.h.k() == true) goto L8;
        if (this.j != null) goto L8;
    }

    @WorkerThread
    private final void xf(List<? extends com.yy.hiyo.im.base.data.c> r8) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L23;
        Object r1 = r9.next();
        com.yy.hiyo.im.base.data.c r2 = (com.yy.hiyo.im.base.data.c) r1;
        ImMessageDBBean r3 = r2.a();
        boolean r4 = true;
        if (r3 != null) goto L8;
    L10:
        boolean r5 = false;
    L11:
        if (r5 == true) goto L21;
        ImMessageDBBean r6 = r2.a();
        if (r6 != null) goto L15;
    L17:
        boolean r7 = false;
    L18:
        if (r7 == true) goto L21;
        r4 = false;
        goto L21
    L15:
        if (r6.getMsgType() != 68) goto L17;
        r7 = true;
    L21:
        if (r4 == false) goto L4;
        r0.add(r1);
        goto L4
    L8:
        if (r3.getMsgType() != 57) goto L10;
        r5 = true;
        goto L11
    L23:
        Iterator r10 = r0.iterator();
    L25:
        if (r10.hasNext() == false) goto L39;
        com.yy.hiyo.im.base.data.c r11 = (com.yy.hiyo.im.base.data.c) r10.next();
        ImMessageDBBean r12 = r11.a();
        String r13 = null;
        if (r12 == null) goto L29;
        String r14 = r12.getPostId();
    L31:
        if (CommonExtensionsKt.k(r14) == false) goto L25;
        com.yy.hiyo.bbs.base.service.g r15 = (com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.g.class);
        ImMessageDBBean r16 = r11.a();
        if (r16 == null) goto L35;
        r13 = r16.getPostId();
    L35:
        if (r13 != null) goto L37;
        r13 = "";
    L38:
        r15.hz(r13, new e(this, r11));
        goto L25
    L37:
        Intrinsics.checkNotNullExpressionValue(r13, "it.getMessageDBBean()?.postId ?: \"\"");
        goto L38
    L29:
        r14 = null;
        goto L31
    }

    private final void yf(final com.yy.hiyo.im.base.data.c r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append("requestRevoke ");
        ImMessageDBBean r1 = r4.a();
        if (r1 == null) goto L5;
        String r2 = r1.getPostId();
    L6:
        r0.append(r2);
        com.yy.base.logger.m.l("IMViewModel", r0.toString(), new Object[0]);
        getMvpContext().A().vf(r4.a());
        com.yy.weight.extensions.k.w(this, new IMPostVM$requestRevoke$1(this, r4));
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.im.module.room.refactor.callback.c
    public void A6(long r4, @Nullable String r6, @Nullable String r7) {
        UserInfoKS r0 = getMvpContext().I().pf();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L11;
        com.yy.base.logger.m.l("IMViewModel", "addRecommendGameMsg return isChatAi", new Object[0]);
        return;
    L11:
        com.yy.im.model.a r5 = com.yy.im.module.room.utils.b.j(r6, r4, r7);
        Intrinsics.checkNotNullExpressionValue(r5, "generateLocalRecommendGa…a(gameId, toUid, content)");
        ImMsgVM.pf(getMvpContext().A(), r5, false, 2, null);
        kf(500);
        return;
    L5:
        if (com.yy.appbase.extensions.f.b(r0) != true) goto L7;
        goto L7
    }

    @Override // com.yy.im.module.room.refactor.callback.c
    public void M2(boolean r3) {
        if (r3 == false) goto L4;
        long r0 = 2500;
    L5:
        kf(r0);
        return;
    L4:
        r0 = 500;
        goto L5
    }

    @Override // com.yy.im.module.room.refactor.callback.c
    public void P1(long r4, @Nullable String r6) {
        UserInfoKS r0 = getMvpContext().I().pf();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L12;
        com.yy.base.logger.m.l("IMViewModel", "addEmotionGuideMsg return isChatAi", new Object[0]);
        return;
    L12:
        if (this.j == null) goto L14;
    L16:
        kf(500);
        return;
    L14:
        if (getMvpContext().Q().c() == true) goto L16;
        this.j = com.yy.im.module.room.utils.b.h(r4, r6);
        ImMsgVM r5 = getMvpContext().A();
        com.yy.im.model.a r7 = this.j;
        Intrinsics.e(r7);
        r5.nf(r7, false);
        goto L16
    L5:
        if (com.yy.appbase.extensions.f.b(r0) != true) goto L7;
        goto L7
    }

    @Override // com.yy.hiyo.im.base.e
    public void ad(@Nullable com.yy.hiyo.im.base.m r1, @Nullable ImMessageDBBean r2) {
        vf();
    }

    @Override // com.yy.hiyo.im.base.e
    public void f4(@Nullable com.yy.hiyo.im.base.data.d r1) {
        vf();
    }

    public final void lf() {
        if (getMvpContext().Q().r() == null) goto L6;
        getMvpContext().Q().f0(null);
        com.yy.base.taskexecutor.u.W(new com.yy.im.module.room.refactor.viewmodel.g(this));
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        ((com.yy.hiyo.im.r) getServiceManager().U(com.yy.hiyo.im.r.class)).wx().g(this);
        super.onDestroy();
        com.yy.hiyo.channel.base.service.e r0 = (com.yy.hiyo.channel.base.service.e) getServiceManager().U(com.yy.hiyo.channel.base.service.e.class);
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        this.k = false;
        com.yy.base.taskexecutor.u.Y(nf());
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        tf((IMContext) r1);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        com.yy.hiyo.im.h r0 = getMvpContext().Q().r();
        if (r0 == null) goto L6;
        zf(r0);
        return;
    }

    public final void pf() {
        if (q1() == false) goto L7;
        ChatBottomEmotionGuideLayout r0 = this.f;
        if (r0 == null) goto L21;
        com.yy.weight.extensions.k.E(r0);
        return;
    L21:
        return;
    L7:
        com.yy.im.model.a r1 = this.j;
        boolean r2 = true;
        if (r1 == null) goto L10;
        getMvpContext().A().Df(new com.yy.hiyo.im.base.data.e(kotlin.collections.r.r(new com.yy.im.model.a[]{r1}), ListDataState.DEL));
        this.j = null;
    L10:
        YYImageView r3 = this.i;
        if (r3 != null) goto L13;
    L15:
        r2 = false;
    L16:
        if (r2 == false) goto L23;
        Animation r4 = AnimationUtils.loadAnimation(Xe(), R.anim.hi_button_slide_out_left);
        r4.setInterpolator(new AccelerateInterpolator());
        r4.setAnimationListener(new b(this));
        YYImageView r5 = this.i;
        if (r5 == null) goto L24;
        r5.startAnimation(r4);
        return;
    L24:
        return;
    L23:
        return;
    L13:
        if (r3.getVisibility() != 0) goto L15;
        goto L15
    }

    @Override // com.yy.im.module.room.refactor.callback.c
    public boolean q1() {
        return getMvpContext().g0().cf();
    }

    @Override // com.yy.im.module.room.refactor.callback.c
    public void q3(long r9) {
        UserInfoKS r0 = getMvpContext().I().pf();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L12;
        com.yy.base.logger.m.l("IMViewModel", "showHiGuideInput return isChatAi", new Object[0]);
        return;
    L12:
        if (getMvpContext().Q().c() == true) goto L21;
        YYImageView r2 = this.i;
        if (r2 == null) goto L17;
        r2.setVisibility(0);
    L17:
        Animation r3 = AnimationUtils.loadAnimation(Xe(), R.anim.hi_button_slide_in_left);
        r3.setInterpolator(new DecelerateInterpolator());
        YYImageView r4 = this.i;
        if (r4 == null) goto L20;
        r4.startAnimation(r3);
    L20:
        getMvpContext().r().ig(new NoSocialGuideHandler.c(1, r9, null, null));
    L21:
        kf(500);
        return;
    L5:
        if (com.yy.appbase.extensions.f.b(r0) != true) goto L7;
        goto L7
    }

    @Override // com.yy.im.module.room.refactor.callback.c
    public void qa(long r3, @Nullable String r5) {
        UserInfoKS r4 = getMvpContext().I().pf();
        boolean r6 = true;
        if (r4 != null) goto L5;
    L7:
        r6 = false;
    L8:
        if (r6 == false) goto L12;
        com.yy.base.logger.m.l("IMViewModel", "showBottomEmotionGuide return isChatAi", new Object[0]);
        return;
    L12:
        if (getMvpContext().Q().c() == true) goto L17;
        ChatBottomEmotionGuideLayout r7 = this.f;
        if (r7 == null) goto L16;
        com.yy.weight.extensions.k.Y(r7);
    L16:
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        com.yy.base.taskexecutor.u.T(new f(r5, this), 0, r0.a());
        getMvpContext().r().Af();
    L17:
        kf(500);
        return;
    L5:
        if (com.yy.appbase.extensions.f.b(r4) != true) goto L7;
        goto L7
    }

    public final void qf(@Nullable ChatBottomEmotionGuideLayout r2, @Nullable PostQuoteView r3, @NotNull YYImageView r4) {
        Intrinsics.checkNotNullParameter(r4, "btnHiGuide");
        this.f = r2;
        this.i = r4;
        this.g = r3;
        if (r3 == null) goto L5;
        r3.setOnViewEventListener(new c(this));
    L5:
        YYImageView r5 = this.i;
        if (r5 == null) goto L8;
        r5.setOnClickListener(new com.yy.im.module.room.refactor.viewmodel.f(this));
    L8:
        ChatBottomEmotionGuideLayout r6 = this.f;
        if (r6 == null) goto L12;
        r6.setOnSayHiClick(new IMPostVM$initView$3(this));
    L12:
        ChatBottomEmotionGuideLayout r7 = this.f;
        if (r7 == null) goto L16;
        r7.setOnEmotionClick(new IMPostVM$initView$4(this));
    L16:
        ChatBottomEmotionGuideLayout r8 = this.f;
        if (r8 == null) goto L21;
        r8.setOnCloseClick(new IMPostVM$initView$5(this));
        return;
    }

    public final void sf(@Nullable List<? extends com.yy.hiyo.im.base.data.c> r11) {
        if (getMvpContext().Q().o() != 18) goto L5;
        return;
    L5:
        NoSocialGuideAndNewPostComponent r2 = this.h;
        int r3 = getMvpContext().Q().n();
        int r4 = getMvpContext().Q().o();
        String r5 = getMvpContext().Q().h();
        long r6 = Ye();
        if (r11 != null) goto L8;
        List<? extends com.yy.hiyo.im.base.data.c> r8 = kotlin.collections.r.m();
    L9:
        r2.m(r3, r4, r5, r6, r8, this);
        if (com.yy.base.taskexecutor.u.O() == false) goto L12;
        com.yy.base.taskexecutor.u.S(new d(this, r11));
        return;
    L12:
        if (r11 != null) goto L14;
        r11 = kotlin.collections.r.m();
    L14:
        gf(this, r11);
        return;
    L8:
        r8 = r11;
        goto L9
    }

    public void tf(@NotNull IMContext r4) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.onInit(r4);
        com.yy.hiyo.im.r r1 = (com.yy.hiyo.im.r) getServiceManager().U(com.yy.hiyo.im.r.class);
        if (r1 != null) goto L5;
        getServiceManager().d(com.yy.hiyo.im.r.class, new com.yy.im.module.room.refactor.viewmodel.e(this));
    L6:
        this.k = r4.Q().c();
        return;
    L5:
        r1.wx().h(this);
        goto L6
    }

    @Override // com.yy.im.module.room.refactor.callback.c
    public void w7(@Nullable com.yy.im.model.a r5) {
        if (getMvpContext().Q().c() == true) goto L7;
        if (r5 == null) goto L8;
        ImMsgVM.pf(getMvpContext().A(), r5, false, 2, null);
        return;
    L8:
        return;
    }

    public final void wf(@NotNull ImMessageDBBean r2) {
        Intrinsics.checkNotNullParameter(r2, "postMessage");
        this.h.g(r2);
    }

    public final void zf(@NotNull com.yy.hiyo.im.h r4) {
        Intrinsics.checkNotNullParameter(r4, "imPostData");
        UserInfoKS r0 = getMvpContext().I().pf();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L11;
        com.yy.base.logger.m.l("IMViewModel", "showPostQuote return isChatAi", new Object[0]);
        return;
    L11:
        PostQuoteView r2 = this.g;
        if (r2 == null) goto L15;
        r2.setVisibility(0);
    L15:
        PostQuoteView r3 = this.g;
        if (r3 == null) goto L19;
        r3.setData(r4);
        return;
    L19:
        return;
    L5:
        if (com.yy.appbase.extensions.f.b(r0) != true) goto L7;
        goto L7
    }
}
