package com.yy.hiyo.bbs.bussiness.post.channelpost;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.m;
import androidx.viewpager.widget.ViewPager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.widget.EntranceView;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.s1;
import com.yy.base.utils.w0;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.bussiness.post.channelpost.ui.ChannelPostNoticeIcon;
import com.yy.hiyo.bbs.bussiness.post.channelpost.ui.ChannelPostNoticePresenter;
import com.yy.hiyo.bbs.bussiness.post.channelpost.ui.p;
import com.yy.hiyo.bbs.bussiness.post.channelpost.ui.q;
import com.yy.hiyo.bbs.bussiness.post.channelpost.ui.s;
import com.yy.hiyo.bbs.databinding.n;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelTag;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.b0;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class ChannelPostPage extends YYFrameLayout implements q, m {

    @NotNull
    private static final a v = null;

    @NotNull
    private final com.yy.hiyo.mvp.base.h a;

    @NotNull
    private ChannelDetailInfo b;
    private int c;
    private int d;

    @Nullable
    private final Boolean f;

    @NotNull
    private final n g;

    @NotNull
    private final List<com.yy.hiyo.bbs.bussiness.post.channelpost.bean.a> h;

    @NotNull
    private final Map<com.yy.hiyo.bbs.bussiness.post.channelpost.bean.a, com.yy.appbase.recommend.base.a> i;

    @NotNull
    private final p j;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.post.channelpost.bean.a k;

    @Nullable
    private b l;

    @Nullable
    private com.yy.appbase.recommend.base.a m;
    private boolean n;
    private long o;
    private final int p;
    private final int q;

    @Nullable
    private final String r;

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.h s;
    private boolean t;
    private boolean u;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Runnable {

        @NotNull
        private final com.yy.appbase.recommend.base.a a;

        public b(@NotNull com.yy.appbase.recommend.base.a r2) {
            Intrinsics.checkNotNullParameter(r2, "tabPage");
            this.a = r2;
        }

        @NotNull
        public final com.yy.appbase.recommend.base.a a() {
            return this.a;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onPageShown();
        }
    }

    @SourceDebugExtension
    public static final class c implements y.d {
        final /* synthetic */ ChannelPostPage a;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ ChannelPostPage a;

            public a(ChannelPostPage r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ChannelPostPage.Ic(this.a);
            }
        }

        c(ChannelPostPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.d
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            com.yy.base.logger.m.l("ChannelPostPage", "initChannelInfo error:%s", new Object[]{Integer.valueOf(r2)});
        }

        @Override // com.yy.hiyo.channel.base.service.y.d
        public void b(@Nullable String r3, @Nullable ChannelInfo r4) {
            Object[] r5 = new Object[0];
            if (r4 == null) goto L8;
            com.yy.base.logger.m.l("ChannelPostPage", "initChannelInfo success", r5);
            ChannelPostPage.Mc(this.a, new ChannelDetailInfo());
            ChannelPostPage.uc(this.a).baseInfo = r4;
            if (ChannelPostPage.Bc(this.a) == false) goto L7;
            u.X(new a(this.a), 0);
            return;
        L7:
            ChannelPostPage.Nc(this.a, true);
            return;
        L8:
            com.yy.base.logger.m.l("ChannelPostPage", "initChannelInfo error, info null", r5);
        }
    }

    @SourceDebugExtension
    public static final class d implements d1.f {
        final /* synthetic */ ChannelPostPage a;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ ChannelPostPage a;

            public a(ChannelPostPage r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ChannelPostPage.Ic(this.a);
            }
        }

        d(ChannelPostPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            com.yy.base.logger.m.l("ChannelPostPage", "get my roleType failed, cid: " + r1 + "  errorCode: " + r2, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void onSuccess(@Nullable String r3, int r4) {
            com.yy.base.logger.m.l("ChannelPostPage", "my roleType: " + r4, new Object[0]);
            ChannelPostPage.Sc(this.a, r4);
            if (ChannelPostPage.xc(this.a) == false) goto L5;
            u.X(new a(this.a), 0);
            return;
        L5:
            ChannelPostPage.Oc(this.a, true);
        }
    }

    public static final class e implements s.b {
        final /* synthetic */ ChannelPostPage a;

        public static final class a implements y.l {
            final /* synthetic */ int a;
            final /* synthetic */ int b;
            final /* synthetic */ ChannelPostPage c;

            a(int r1, int r2, ChannelPostPage r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.hiyo.channel.base.service.y.l
            public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
                com.yy.base.logger.m.l("ChannelPostPage", "updatePostPermission onError:%s, tips:%s", new Object[]{Integer.valueOf(r2), r3});
            }

            @Override // com.yy.hiyo.channel.base.service.y.l
            public void b(@Nullable j r4) {
                com.yy.base.logger.m.l("ChannelPostPage", "updatePostPermission onSuccess, postPerm:%s, topPerm:%s", new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b)});
                com.yy.framework.core.ui.dialog.frame.h r5 = ChannelPostPage.Ac(this.c);
                if (r5 == null) goto L5;
                r5.a();
            L5:
                com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r6 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
                String r0 = String.valueOf(this.a);
                String r1 = String.valueOf(this.b);
                ChannelInfo r2 = ChannelPostPage.uc(this.c).baseInfo;
                if (r2 == null) goto L8;
                String r3 = r2.getChannelId();
            L9:
                if (r3 != null) goto L11;
                r3 = "";
            L11:
                r6.f(r0, r1, r3);
                ToastUtils.l(ChannelPostPage.Cc(this.c).getContext(), R.string.channel_post_perm_set_suc);
                return;
            L8:
                r3 = null;
                goto L9
            }

            @Override // com.yy.hiyo.channel.base.service.y.l
            public void c() {
            }

            @Override // com.yy.hiyo.channel.base.service.y.l
            public /* synthetic */ void d() {
                b0.a(this);
            }

            @Override // com.yy.hiyo.channel.base.service.y.l
            public void e() {
            }

            @Override // com.yy.hiyo.channel.base.service.y.l
            public /* synthetic */ void f(String r1) {
                b0.b(this, r1);
            }
        }

        e(ChannelPostPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.post.channelpost.ui.s.b
        public void a(int r5, int r6) {
            com.yy.base.logger.m.l("ChannelPostPage", "updatePostPermission postPerm:%s, topPerm:%s", new Object[]{Integer.valueOf(r5), Integer.valueOf(r6)});
            c0 r0 = ServiceManagerProxy.d();
            j r1 = null;
            if (r0 == null) goto L5;
            l r2 = (l) r0.U(l.class);
        L6:
            if (r2 == null) goto L8;
            r1 = r2.tm(ChannelPostPage.qc(this.a));
        L8:
            if (r1 == null) goto L13;
            y r3 = r1.x();
            if (r3 == null) goto L14;
            r3.s2(0, r5, r6, new a(r5, r6, this.a));
            return;
        L14:
            return;
        L13:
            return;
        L5:
            r2 = null;
            goto L6
        }
    }

    public static final class f implements ViewPager.OnPageChangeListener {
        final /* synthetic */ ChannelPostPage a;

        f(ChannelPostPage r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r3) {
            ChannelPostPage.Jc(this.a, r3, true);
            com.yy.hiyo.videorecord.s r4 = (com.yy.hiyo.videorecord.s) ServiceManagerProxy.getService(com.yy.hiyo.videorecord.s.class);
            if (r4 == null) goto L6;
            r4.BH(true);
            return;
        }
    }

    public static final class g implements com.yy.weight.tablayout.e {
        final /* synthetic */ ChannelPostPage a;

        g(ChannelPostPage r1) {
            this.a = r1;
        }

        @Override // com.yy.weight.tablayout.e
        public void H7(int r2) {
            if (r2 == ChannelPostPage.Fc(this.a)) goto L5;
        L9:
            ChannelPostPage.Kc(this.a);
            return;
        L5:
            if (ChannelPostPage.pc(this.a).c.p(ChannelPostPage.Fc(this.a)) == false) goto L9;
            ChannelPostPage.pc(this.a).c.o(ChannelPostPage.Fc(this.a));
            com.yy.appbase.recommend.base.a r3 = ChannelPostPage.wc(this.a);
            if (r3 == null) goto L11;
            r3.refreshTabPage();
            return;
        }

        @Override // com.yy.weight.tablayout.e
        public /* synthetic */ boolean M0(int r1) {
            return com.yy.weight.tablayout.d.a(this, r1);
        }

        @Override // com.yy.weight.tablayout.e
        public void o4(int r1) {
        }
    }

    public static final class h implements y.d {
        final /* synthetic */ ChannelPostPage a;

        h(ChannelPostPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.d
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            com.yy.base.logger.m.l("ChannelPostPage", "onPostPublic error:%s", new Object[]{Integer.valueOf(r3)});
            v.r().d(com.yy.appbase.a.v, 6, -1, null);
        }

        @Override // com.yy.hiyo.channel.base.service.y.d
        public void b(@Nullable String r7, @Nullable ChannelInfo r8) {
            com.yy.base.logger.m.l("ChannelPostPage", "onPostPublic success", new Object[0]);
            if (r8 == null) goto L7;
            ChannelTag r9 = r8.tag;
            if (r9 == null) goto L7;
            ChannelTagItem r10 = r9.getFirstTag();
        L8:
            Message r3 = new Message();
            r3.what = com.yy.appbase.a.v;
            Bundle r4 = new Bundle();
            r3.arg1 = 6;
            r3.arg2 = -1;
            r4.putString(RemoteMessageConst.Notification.CHANNEL_ID, r7);
            r4.putInt("userRole", ChannelPostPage.Ec(this.a));
            r3.setData(r4);
            if (r10 != null) goto L11;
        L22:
            com.yy.base.logger.m.l("ChannelPostPage", "onPostPublic success channel null", new Object[0]);
            r3.obj = null;
        L23:
            v.r().v(r3);
            return;
        L11:
            if (r.e(r10.getName()) == true) goto L22;
            if (r.e(r10.getTagId()) == true) goto L22;
            TagBean.a r11 = TagBean.Companion.a();
            String r0 = r10.getName();
            String r1 = "";
            if (r0 != null) goto L17;
            r0 = "";
        L17:
            TagBean.a r12 = r11.o0(r0);
            String r13 = r10.getTagId();
            if (r13 == null) goto L21;
            r1 = r13;
        L21:
            r3.obj = r12.Y(r1).f(true).h();
        L7:
            r10 = null;
            goto L8
        }
    }

    static {
        v = new a(null);
    }

    public ChannelPostPage(@NotNull com.yy.hiyo.mvp.base.h r3, @NotNull ChannelDetailInfo r4, int r5, int r6, @Nullable Boolean r7) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        Intrinsics.checkNotNullParameter(r4, "channelInfo");
        super(r3.getContext());
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.f = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        int r9 = 1;
        LayoutInflater r10 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");     // Catch: Exception -> L5
        n r11 = n.c(r10, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(this, Cha…PostPageBinding::inflate)");
        this.g = r11;
        this.h = new ArrayList();
        this.i = new LinkedHashMap();
        this.j = new p(this);
        this.p = 500;
        if (this.d == 2) goto L11;
        r9 = 0;
    L11:
        this.q = r9;
        ChannelInfo r12 = this.b.baseInfo;
        if (r12 == null) goto L14;
        String r13 = r12.getChannelId();
    L15:
        this.r = r13;
        od();
        if ((-1000) != this.c) goto L18;
        Yc();
        ed();
        return;
    L18:
        qd();
        return;
    L14:
        r13 = null;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r14 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        r11 = n.c(r14, this, true);
        goto L7
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h Ac(ChannelPostPage r0) {
        return r0.s;
    }

    public static final /* synthetic */ boolean Bc(ChannelPostPage r0) {
        return r0.u;
    }

    public static final /* synthetic */ com.yy.hiyo.mvp.base.h Cc(ChannelPostPage r0) {
        return r0.a;
    }

    public static final /* synthetic */ int Ec(ChannelPostPage r0) {
        return r0.c;
    }

    public static final /* synthetic */ int Fc(ChannelPostPage r0) {
        return r0.q;
    }

    public static final /* synthetic */ void Ic(ChannelPostPage r0) {
        r0.qd();
    }

    public static final /* synthetic */ void Jc(ChannelPostPage r0, int r1, boolean r2) {
        r0.vd(r1, r2);
    }

    public static final /* synthetic */ void Kc(ChannelPostPage r0) {
        r0.wd();
    }

    public static final /* synthetic */ void Mc(ChannelPostPage r0, ChannelDetailInfo r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void Nc(ChannelPostPage r0, boolean r1) {
        r0.t = r1;
    }

    public static final /* synthetic */ void Oc(ChannelPostPage r0, boolean r1) {
        r0.u = r1;
    }

    public static final /* synthetic */ void Sc(ChannelPostPage r0, int r1) {
        r0.c = r1;
    }

    private final com.yy.appbase.recommend.base.a Tc(com.yy.hiyo.bbs.bussiness.post.channelpost.bean.a r5) {
        if ((r5 instanceof com.yy.hiyo.bbs.bussiness.post.channelpost.bean.b) == false) goto L6;
        return new com.yy.hiyo.bbs.bussiness.post.channelpost.tab.a(this.a, this.b, this.c);
    L6:
        if ((r5 instanceof com.yy.hiyo.bbs.bussiness.post.channelpost.bean.c) == false) goto L10;
        return new com.yy.hiyo.bbs.bussiness.post.channelpost.tab.b(this.a, this.b, this.c, this.f);
    L10:
        throw new NoWhenBranchMatchedException();
    }

    private final void Uc() {
        b r0 = this.l;
        if (r0 != null) goto L5;
    L7:
        com.yy.appbase.recommend.base.a r1 = this.m;
        if (r1 == null) goto L10;
        r1.onPageHide();
    L10:
        com.yy.hiyo.videorecord.s r2 = (com.yy.hiyo.videorecord.s) ServiceManagerProxy.getService(com.yy.hiyo.videorecord.s.class);
        if (r2 == null) goto L14;
        r2.pause();
        return;
    L14:
        return;
    L5:
        if (Intrinsics.c(r0.a(), this.m) == false) goto L7;
        u.Y(r0);
        this.l = null;
        goto L7
    }

    private final void Vc(boolean r4) {
        com.yy.appbase.recommend.base.a r0 = this.m;
        if (r0 == null) goto L20;
        r0.onPageShow();
        b r1 = this.l;
        if (r1 == null) goto L7;
        u.Y(r1);
    L7:
        if (r4 == false) goto L9;
        b r5 = new b(r0);
        u.X(r5, 300);
        this.l = r5;
    L11:
        if ((r0 instanceof com.yy.hiyo.bbs.bussiness.post.channelpost.tab.b) == false) goto L17;
        if (this.g.c.p(this.q) == false) goto L15;
        this.g.c.o(this.q);
        r0.refreshTabPage();
    L15:
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a.r();
        return;
    L17:
        if ((r0 instanceof com.yy.hiyo.bbs.bussiness.post.channelpost.tab.a) == false) goto L22;
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a.h();
        return;
    L22:
        return;
    L9:
        r0.onPageShown();
        goto L11
    }

    private final void Yc() {
        ((l) ServiceManagerProxy.getService(l.class)).tm(this.r).x().qa(new c(this));
    }

    private final void ad() {
        int r0 = 0;
        com.yy.base.logger.m.l("ChannelPostPage", "initEntranceView", new Object[0]);
        EntranceView r1 = this.g.k;
        if (Intrinsics.c(this.f, Boolean.FALSE) == true) goto L6;
        r0 = 8;
    L6:
        r1.setVisibility(r0);
        int r2 = this.b.baseInfo.postSyncRole;
        if (r2 != 2) goto L12;
        if (this.c >= 10) goto L16;
    L10:
        this.g.k.setVisibility(8);
    L16:
        this.g.k.getIvPostEntrance().setOnClickListener(new com.yy.hiyo.bbs.bussiness.post.channelpost.c(this));
        this.g.k.Bc(true, 6);
        return;
    L12:
        if (r2 != 3) goto L16;
        if (this.c >= 15) goto L16;
        goto L16
    }

    private static final void bd(ChannelPostPage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.base.logger.m.l("ChannelPostPage", "initEntranceView onclick", new Object[0]);
        if (r2.k == null) goto L5;
        r2.sd();
    L5:
        r2.g.k.qc();
    }

    private final void cd() {
        this.g.b.setPresenter(getNoticePresenter());
        ChannelPostNoticeIcon r0 = this.g.b;
        ChannelInfo r1 = this.b.baseInfo;
        String r2 = null;
        if (r1 == null) goto L5;
        String r3 = r1.getChannelId();
    L6:
        String r4 = "";
        if (r3 != null) goto L9;
        r3 = "";
    L9:
        r0.setChannelId(r3);
        com.yy.base.logger.m.l("ChannelPostPage", "roleTyoe: " + this.c + ",  operPer: " + this.b.baseInfo.postOperRole, new Object[0]);
        int r5 = this.c;
        if (r5 != 15) goto L12;
    L15:
        StringBuilder r6 = new StringBuilder();
        r6.append("master_oper_notice_key");
        r6.append(com.yy.appbase.account.b.n());
        ChannelInfo r7 = this.b.baseInfo;
        if (r7 == null) goto L18;
        String r8 = r7.getChannelId();
    L19:
        if (r8 != null) goto L21;
        r8 = "";
    L21:
        r6.append(r8);
        final String r9 = r6.toString();
        String r10 = com.yy.base.utils.d1.p(r9, "");
        Intrinsics.checkNotNullExpressionValue(r10, "localCacheStr");
        List r11 = kotlin.text.h.J0(r10, new String[]{"_"}, false, 0, 6, null);
        if (TextUtils.isEmpty(r10) == false) goto L24;
    L27:
        final Ref$IntRef r12 = new Ref$IntRef();
        final Ref$BooleanRef r13 = new Ref$BooleanRef();
        if (r11.size() <= 1) goto L30;
        r12.element = Integer.parseInt((String) r11.get(0));
        r13.element = Boolean.parseBoolean((String) r11.get(1));
    L30:
        StringBuilder r14 = new StringBuilder();
        r14.append(r12.element + 1);
        r14.append('_');
        r14.append(r13.element);
        com.yy.base.utils.d1.y(r9, r14.toString());
        this.g.d.setVisibility(0);
        this.g.d.setOnTouchListener(new com.yy.hiyo.bbs.bussiness.post.channelpost.b(this, r13, r9, r12));
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r15 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelInfo r16 = this.b.baseInfo;
        if (r16 == null) goto L33;
        r2 = r16.getChannelId();
    L33:
        if (r2 == null) goto L36;
        r4 = r2;
    L36:
        r15.l(r4);
        return;
    L24:
        if (Integer.parseInt((String) r11.get(0)) < 3) goto L26;
        return;
    L26:
        if (Boolean.parseBoolean((String) r11.get(1)) == false) goto L27;
        return;
    L18:
        r8 = null;
        goto L19
    L12:
        if (r5 == 10) goto L14;
        return;
    L14:
        if (this.b.baseInfo.postOperRole == 1) goto L15;
        return;
    L5:
        r3 = null;
        goto L6
    }

    private static final boolean dd(ChannelPostPage r1, Ref$BooleanRef r2, String r3, Ref$IntRef r4, View r5, MotionEvent r6) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$hasClickClose");
        Intrinsics.checkNotNullParameter(r3, "$masterPerKey");
        Intrinsics.checkNotNullParameter(r4, "$showNum");
        Drawable r7 = r1.g.d.getCompoundDrawables()[2];
        if (r7 != null) goto L5;
        return false;
    L5:
        if (r6.getX() <= (r1.g.d.getWidth() - r7.getBounds().width())) goto L16;
        r1.g.d.setVisibility(8);
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r8 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelInfo r9 = r1.b.baseInfo;
        if (r9 == null) goto L9;
        String r10 = r9.getChannelId();
    L10:
        if (r10 != null) goto L12;
        r10 = "";
    L12:
        r8.k(r10);
        r2.element = true;
        StringBuilder r11 = new StringBuilder();
        r11.append(r4.element + 1);
        r11.append('_');
        r11.append(r2.element);
        com.yy.base.utils.d1.y(r3, r11.toString());
        return false;
    L9:
        r10 = null;
        goto L10
    L16:
        return false;
    }

    private final void ed() {
        c0 r0 = ServiceManagerProxy.d();
        j r1 = null;
        if (r0 == null) goto L5;
        l r2 = (l) r0.U(l.class);
    L6:
        if (r2 == null) goto L8;
        r1 = r2.tm(this.r);
    L8:
        if (r1 == null) goto L13;
        d1 r3 = r1.t3();
        if (r3 == null) goto L14;
        r3.wd(new d(this));
        return;
    L14:
        return;
    L13:
        return;
    L5:
        r2 = null;
        goto L6
    }

    public static /* synthetic */ void gc(ChannelPostPage r0, DialogInterface r1) {
        id(r0, r1);
    }

    private final void gd() {
        if (this.c == 15) goto L5;
        return;
    L5:
        if (this.s != null) goto L7;
        this.s = new com.yy.framework.core.ui.dialog.frame.h(this.a.getContext());
    L7:
        this.g.i.setVisibility(0);
        this.g.i.setOnClickListener(new com.yy.hiyo.bbs.bussiness.post.channelpost.d(this));
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r0 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelInfo r1 = this.b.baseInfo;
        if (r1 == null) goto L10;
        String r2 = r1.getChannelId();
    L11:
        if (r2 != null) goto L13;
        r2 = "";
    L13:
        r0.g(r2);
        return;
    L10:
        r2 = null;
        goto L11
    }

    private final com.yy.hiyo.bbs.bussiness.post.channelpost.ui.n getNoticePresenter() {
        ChannelPostNoticePresenter r0 = (ChannelPostNoticePresenter) this.a.getPresenter(ChannelPostNoticePresenter.class);
        if (r0 == null) goto L11;
        ChannelInfo r1 = this.b.baseInfo;
        if (r1 == null) goto L7;
        String r2 = r1.getChannelId();
    L8:
        if (r2 != null) goto L10;
        r2 = "";
    L10:
        r0.setChannelId(r2);
        goto L11
    L7:
        r2 = null;
    L11:
        return r0;
    }

    public static /* synthetic */ void hc(ChannelPostPage r0, View r1) {
        hd(r0, r1);
    }

    private static final void hd(final ChannelPostPage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r4 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelInfo r0 = r2.b.baseInfo;
        if (r0 == null) goto L5;
        String r1 = r0.getChannelId();
    L6:
        if (r1 != null) goto L8;
        r1 = "";
    L8:
        r4.d(r1);
        s r5 = new s(r2.b, new e(r2));
        com.yy.framework.core.ui.dialog.frame.h r6 = r2.s;
        if (r6 == null) goto L11;
        r6.x(r5);
    L11:
        com.yy.framework.core.ui.dialog.frame.h r7 = r2.s;
        if (r7 == null) goto L15;
        r7.r(new com.yy.hiyo.bbs.bussiness.post.channelpost.f(r2));
        return;
    L15:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void id(ChannelPostPage r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r2 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelInfo r3 = r0.b.baseInfo;
        if (r3 == null) goto L5;
        String r4 = r3.getChannelId();
    L6:
        if (r4 != null) goto L8;
        r4 = "";
    L8:
        r2.e(r4);
        return;
    L5:
        r4 = null;
        goto L6
    }

    public static /* synthetic */ void jc(View r0) {
        pd(r0);
    }

    private final void kd() {
        if (this.g.f != null) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList();
        r0.add(new com.yy.hiyo.bbs.bussiness.post.channelpost.bean.c());
        com.yy.hiyo.bbs.bussiness.post.channelpost.bean.b r1 = new com.yy.hiyo.bbs.bussiness.post.channelpost.bean.b();
        r1.b(true);
        r0.add(r1);
        this.h.clear();
        this.h.addAll(r0);
        Iterator<T> r2 = this.h.iterator();
    L7:
        if (r2.hasNext() == false) goto L9;
        com.yy.hiyo.bbs.bussiness.post.channelpost.bean.a r3 = (com.yy.hiyo.bbs.bussiness.post.channelpost.bean.a) r2.next();
        this.i.put(r3, Tc(r3));
        goto L7
    L9:
        this.j.b(this.h);
        this.g.f.setAdapter(this.j);
        n r4 = this.g;
        r4.c.setViewPager(r4.f);
        xd(this.q);
    }

    public static /* synthetic */ void lc(ChannelPostPage r0, View r1) {
        bd(r0, r1);
    }

    public static /* synthetic */ boolean mc(ChannelPostPage r0, Ref$BooleanRef r1, String r2, Ref$IntRef r3, View r4, MotionEvent r5) {
        return dd(r0, r1, r2, r3, r4, r5);
    }

    private final void od() {
        SimpleTitleBar r0 = this.g.g;
        r0.getLeftTextView().setMaxWidth(w0.d(300.0f));
        r0.getLeftTextView().setMaxLines(1);
        r0.getLeftTextView().setEllipsize(TextUtils.TruncateAt.MIDDLE);
        r0.setLeftTitle(this.a.getContext().getResources().getString(R.string.title_channel_post));
        r0.C3(R.drawable.icon_nav_back, new com.yy.hiyo.bbs.bussiness.post.channelpost.e());
    }

    public static final /* synthetic */ n pc(ChannelPostPage r0) {
        return r0.g;
    }

    private static final void pd(View r1) {
        v.r().a(com.yy.appbase.a.C0726a.o);
    }

    public static final /* synthetic */ String qc(ChannelPostPage r0) {
        return r0.r;
    }

    private final void qd() {
        if (com.yy.appbase.util.u.j(this) == false) goto L5;
        return;
    L5:
        gd();
        kd();
        ad();
        cd();
        YYLinearLayout r0 = this.g.j;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.topBarContainer");
        String r3 = null;
        k.V(r0, 0.0f, 0.0f, 3, null);
        this.g.f.q(true);
        this.g.f.addOnPageChangeListener(new f(this));
        this.g.c.setOnTabSelectListener(new g(this));
        b1 r1 = b1.a;
        ChannelInfo r2 = this.b.baseInfo;
        if (r2 == null) goto L8;
        r3 = r2.getChannelId();
    L8:
        if (r3 != null) goto L10;
        r3 = "";
    L10:
        r1.a(r3, String.valueOf(this.c));
    }

    private final void rd() {
        if (com.yy.base.utils.d1.e("key_first_enter_channel_list_time") == false) goto L5;
        return;
    L5:
        com.yy.base.utils.d1.x("key_first_enter_channel_list_time", s1.k());
    }

    private final void sd() {
        com.yy.hiyo.bbs.base.a r0 = com.yy.hiyo.bbs.base.a.a;
        String r1 = com.yy.hiyo.bbs.base.d.a.b(6);
        String r2 = this.r;
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        r0.u(r1, r2, String.valueOf(this.c));
        ((l) ServiceManagerProxy.getService(l.class)).tm(this.r).x().qa(new h(this));
    }

    public static final /* synthetic */ ChannelDetailInfo uc(ChannelPostPage r0) {
        return r0.b;
    }

    private final void vd(int r3, boolean r4) {
        boolean r0 = false;
        if (r3 >= 0) goto L5;
    L7:
        if (r0 == true) goto L9;
        return;
    L9:
        com.yy.hiyo.bbs.bussiness.post.channelpost.bean.a r5 = this.h.get(r3);
        if (Intrinsics.c(r5, this.k) == false) goto L12;
        return;
    L12:
        Uc();
        this.k = r5;
        this.m = this.i.get(r5);
        if (this.n == false) goto L16;
        Vc(r4);
        return;
    L16:
        return;
    L5:
        if (r3 > kotlin.collections.r.o(this.h)) goto L7;
        r0 = true;
        goto L7
    }

    public static final /* synthetic */ com.yy.appbase.recommend.base.a wc(ChannelPostPage r0) {
        return r0.m;
    }

    private final void wd() {
        long r0 = System.currentTimeMillis();
        if ((r0 - this.o) > this.p) goto L7;
        com.yy.hiyo.bbs.bussiness.post.channelpost.bean.a r2 = this.k;
        if (r2 == null) goto L7;
        com.yy.appbase.recommend.base.a.C0758a.g(z7(r2), null, false, 3, null);
    L7:
        this.o = r0;
    }

    public static final /* synthetic */ boolean xc(ChannelPostPage r0) {
        return r0.t;
    }

    private final void xd(int r3) {
        if (r3 >= 0) goto L4;
        return;
    L4:
        if (r3 >= this.h.size()) goto L12;
        this.g.c.v(r3, false);
        if (this.k != null) goto L8;
        vd(r3, false);
    L8:
        if (r3 <= 0) goto L13;
        this.g.c.D(r3);
        return;
    L13:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Iterator<T> r0 = this.i.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.yy.appbase.recommend.base.a) r0.next()).onAttach(false);
        goto L4
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPageHide() {
        v.r().e(com.yy.appbase.a.C0726a.p, Boolean.FALSE);
        this.n = false;
        Uc();
        EntranceView r0 = this.g.k;
        if (r0 == null) goto L6;
        r0.qc();
        return;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onPageShow() {
        v.r().e(com.yy.appbase.a.C0726a.p, Boolean.TRUE);
        rd();
        this.n = true;
        Vc(false);
        getNoticePresenter().L();
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.channelpost.ui.q
    @NotNull
    public com.yy.appbase.recommend.base.a z7(@NotNull com.yy.hiyo.bbs.bussiness.post.channelpost.bean.a r3) {
        Intrinsics.checkNotNullParameter(r3, "tab");
        com.yy.appbase.recommend.base.a r4 = this.i.get(r3);
        if (r4 != null) goto L6;
        Context r0 = getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        return new com.yy.hiyo.bbs.bussiness.post.channelpost.ui.e(r0);
    L6:
        return r4;
    }
}
