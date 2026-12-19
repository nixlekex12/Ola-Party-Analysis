package com.yy.hiyo.bbs.home;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.deeplink.DeepLinkService;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.home.DiscoverPageType;
import com.yy.appbase.ui.dialog.Gender;
import com.yy.appbase.ui.dialog.GenderDialogType;
import com.yy.appbase.ui.widget.EntranceView;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.sword.SwordHelper;
import com.yy.base.utils.WsConnectUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.apm.pagespeed.PageSpeedMonitor;
import com.yy.hiyo.bbs.a1;
import com.yy.hiyo.bbs.base.bean.FromType;
import com.yy.hiyo.bbs.base.bean.b1;
import com.yy.hiyo.bbs.base.bean.u0;
import com.yy.hiyo.bbs.base.bean.y0;
import com.yy.hiyo.bbs.databinding.i2;
import com.yy.hiyo.bbs.e1;
import com.yy.hiyo.bbs.home.tab.LazySquareMsgTabView;
import com.yy.hiyo.bbs.home.tab.LazySquareTabView;
import com.yy.hiyo.channel.module.recommend.v3.widget.HomeNestedScrollView;
import com.yy.hiyo.dyres.api.DyResLoader;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.EAppEventType;
import net.ihago.bbs.srv.mgr.GetSquareTagEnterRes;
import net.ihago.room.srv.follow.FollowNotify;
import net.ihago.room.srv.follow.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pageitem.Banner;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class DiscoveryPage extends YYFrameLayout implements com.yy.hiyo.mvp.base.g, com.yy.hiyo.bbs.home.ui.j, androidx.lifecycle.m, com.yy.framework.core.t {
    private static int A;

    @NotNull
    private static final a z = null;

    @NotNull
    private final com.yy.hiyo.mvp.base.h a;

    @NotNull
    private final i2 b;

    @NotNull
    private final List<com.yy.hiyo.bbs.home.bean.a> c;

    @NotNull
    private final Map<com.yy.hiyo.bbs.home.bean.a, com.yy.appbase.recommend.base.a> d;

    @Nullable
    private com.yy.hiyo.bbs.home.ui.i f;

    @Nullable
    private com.yy.hiyo.bbs.home.bean.a g;

    @Nullable
    private b h;

    @Nullable
    private com.yy.appbase.recommend.base.a i;
    private boolean j;
    private final int k;
    private final int l;
    private final int m;
    private int n;
    private boolean o;

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.h p;

    @Nullable
    private com.yy.appbase.ui.dialog.w q;

    @Nullable
    private View r;

    @NotNull
    private final f s;

    @NotNull
    private final l t;

    @Nullable
    private ArrayList<ViewTreeObserver.OnScrollChangedListener> u;
    private int v;

    @NotNull
    private final h w;

    @NotNull
    private final e x;

    @NotNull
    private final Runnable y;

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

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[DiscoverPageType.values().length];
            r0[DiscoverPageType.FOLLOW.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[DiscoverPageType.PEOPLE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[DiscoverPageType.SQUARE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.appbase.callback.b<GetSquareTagEnterRes> {
        final /* synthetic */ DiscoveryPage a;

        public static final class a extends com.google.gson.reflect.a<ArrayList<String>> {
            a() {
            }
        }

        d(DiscoveryPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetSquareTagEnterRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.l("DiscoveryPage", "initTagEntranceInfo error code: " + r2 + ",  msg: " + r3, new Object[0]);
        }

        public void a(@Nullable GetSquareTagEnterRes r10, @NotNull Object... r11) {
            Intrinsics.checkNotNullParameter(r11, "ext");
            boolean r1 = false;
            com.yy.base.logger.m.l("DiscoveryPage", "initTagEntranceInfo " + r10, new Object[0]);
            String r12 = null;
            String r2 = d1.p("tagEntranceBannerIds", "");     // Catch: Throwable -> L36
            if (TextUtils.isEmpty(r2) == true) goto L6;
            Object r3 = new com.google.gson.e().m(r2, new a().getType());     // Catch: Throwable -> L36
        L7:
            if (r10 == null) goto L9;
            List<Banner> r4 = r10.banner;     // Catch: Throwable -> L36
        L10:
            boolean r5 = true;
            if (r4 == null) goto L31;
            List<Banner> r6 = r10.banner;     // Catch: Throwable -> L36
            if (r6 == null) goto L15;
            int r7 = r6.size();     // Catch: Throwable -> L36
        L16:
            if (r7 <= 0) goto L31;
            if (r3 != null) goto L19;
        L59:
            com.yy.base.logger.m.l("DiscoveryPage", "show bannerId: " + r3, new Object[0]);     // Catch: Throwable -> L34
        L39:
            if (r5 == false) goto L44;
            if (r10 == null) goto L70;
            List<Banner> r13 = r10.banner;
            if (r13 == null) goto L71;
            DiscoveryPage.hd(this.a, r13);
            return;
        L71:
            return;
        L70:
            return;
        L44:
            if (r10 == null) goto L46;
            r1 = Intrinsics.c(r10.follow_tag, Boolean.TRUE);
        L46:
            if (r1 == false) goto L48;
            DiscoveryPage.kd(this.a, "");
            return;
        L48:
            if (r10 == null) goto L50;
            String r0 = r10.new_tag;
        L52:
            if (TextUtils.isEmpty(r0) == true) goto L57;
            DiscoveryPage r8 = this.a;
            if (r10 == null) goto L56;
            r12 = r10.new_tag;
        L56:
            DiscoveryPage.kd(r8, r12);
            return;
        L57:
            DiscoveryPage.id(this.a);
            return;
        L50:
            r0 = null;
        L34:
            th = th;
            boolean r9 = r5;
        L38:
            com.yy.base.logger.m.c("DiscoveryPage", "initTagEntranceInfo format bannerId error", th, new Object[0]);
            r5 = r9;
            goto L39
        L19:
            if (((ArrayList) r3).size() == 0) goto L59;
            List<Banner> r14 = r10.banner;     // Catch: Throwable -> L36
            Intrinsics.checkNotNullExpressionValue(r14, "data.banner");     // Catch: Throwable -> L36
            Iterator<T> r15 = r14.iterator();     // Catch: Throwable -> L36
            r9 = false;
        L63:
        L29:
            th = th;
            goto L38
        L24:
            if (r15.hasNext() == false) goto L28;
            if (((ArrayList) r3).contains(((Banner) r15.next()).bid) == true) goto L63;
            r9 = true;
            goto L63
        L28:
            r5 = r9;
            goto L59
        L15:
            r7 = 0;
        L31:
            r5 = false;
            goto L59
        L9:
            r4 = null;
            goto L10
        L6:
            r3 = null;
        L36:
            th = th;
            r9 = false;
            goto L38
        }
    }

    public static final class e implements com.yy.hiyo.proto.callback.f<FollowNotify> {
        final /* synthetic */ DiscoveryPage a;

        e(DiscoveryPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull FollowNotify r3) {
            Intrinsics.checkNotNullParameter(r3, "notify");
            Uri r4 = r3.uri;
            if (r4 != Uri.UriFollowNewPostNotify) goto L5;
        L8:
            com.yy.base.logger.m.l("DiscoveryPage", "有新帖", new Object[0]);
            this.a.xe();
            return;
        L5:
            if (r4 == Uri.UriFollowNewTagPostNotify) goto L8;
            if (r4 == Uri.UriChannelOnPlayNotify) goto L8;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.room.srv.follow";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((FollowNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    @SourceDebugExtension
    public static final class f implements ViewPager.OnPageChangeListener {
        final /* synthetic */ DiscoveryPage a;

        f(DiscoveryPage r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r7) {
            com.yy.hiyo.bbs.home.bean.a r0 = DiscoveryPage.Kc(this.a);
            if ((r0 instanceof com.yy.hiyo.bbs.home.bean.d) == false) goto L6;
        L4:
            int r1 = 1;
        L13:
            if (r7 == DiscoveryPage.Vc(this.a)) goto L15;
        L25:
            DiscoveryPage.bd(this.a, r7, true);
            com.yy.hiyo.videorecord.s r8 = (com.yy.hiyo.videorecord.s) ServiceManagerProxy.getService(com.yy.hiyo.videorecord.s.class);
            if (r8 == null) goto L36;
            r8.BH(true);
            return;
        L36:
            return;
        L15:
            if (DiscoveryPage.Sc(this.a) == false) goto L17;
            r1 = DiscoveryPage.Tc(this.a);
            DiscoveryPage.ed(this.a, false);
        L17:
            List r2 = DiscoveryPage.ad(this.a);
            DiscoveryPage r3 = this.a;
            Iterator r4 = r2.iterator();
        L19:
            if (r4.hasNext() == false) goto L25;
            com.yy.hiyo.bbs.home.bean.a r5 = (com.yy.hiyo.bbs.home.bean.a) r4.next();
            if ((r5 instanceof com.yy.hiyo.bbs.home.bean.f) == false) goto L19;
            com.yy.appbase.recommend.base.a r6 = (com.yy.appbase.recommend.base.a) DiscoveryPage.Yc(r3).get(r5);
            if (r6 == null) goto L19;
            r6.setSource(r1);
            goto L19
        L6:
            if ((r0 instanceof com.yy.hiyo.bbs.home.bean.g) == true) goto L4;
            if ((r0 instanceof com.yy.hiyo.bbs.home.bean.f) == true) goto L4;
            r1 = 4;
            goto L13
        }
    }

    public static final class g implements com.yy.appbase.ui.dialog.y {
        final /* synthetic */ DiscoveryPage a;

        g(DiscoveryPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.y
        public void a(@NotNull GenderDialogType r2) {
            Intrinsics.checkNotNullParameter(r2, "genderDialogType");
            com.yy.appbase.recommend.base.a r0 = DiscoveryPage.Mc(this.a);
            if (r0 == null) goto L6;
            r0.refreshTabPage();
        L6:
            if (r2 != GenderDialogType.CLICK_ENTRANCE_TYPE) goto L9;
            DiscoveryPage.Jc(this.a).g.Fc();
            return;
        }
    }

    public static final class h implements com.yy.hiyo.bbs.home.ui.u {
        final /* synthetic */ DiscoveryPage a;

        h(DiscoveryPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.home.ui.u
        public boolean r() {
            UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
            Intrinsics.checkNotNullExpressionValue(r0, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
            if (DiscoveryPage.Oc(this.a, r0) != Gender.NONE) goto L6;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025229").p("page_id", "8").p("function_id", "show"));
            DiscoveryPage.dd(this.a, GenderDialogType.CLICK_ENTRANCE_TYPE);
            return true;
        L6:
            return false;
        }
    }

    @SourceDebugExtension
    public static final class i implements Runnable {
        final /* synthetic */ DiscoveryPage a;

        public i(DiscoveryPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.appbase.recommend.base.a r0 = DiscoveryPage.Mc(this.a);
            if (r0 == null) goto L6;
            r0.refreshTabPage();
            return;
        }
    }

    public static final class j implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ DiscoveryPage a;
        final /* synthetic */ List<Banner> b;

        j(DiscoveryPage r1, List<Banner> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull com.opensource.svgaplayer.z r2) {
            Intrinsics.checkNotNullParameter(r2, "entity");
            DiscoveryPage.gd(this.a, this.b);
            DiscoveryPage.Jc(this.a).l.A();
        }
    }

    public static final class k implements com.yy.appbase.service.callback.t {
        final /* synthetic */ DiscoveryPage a;

        k(DiscoveryPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r5) {
            Intrinsics.checkNotNullParameter(r5, "userInfo");
            com.yy.base.logger.m.l("DiscoveryPage", "onUISuccess", new Object[0]);
            if ((!r5.isEmpty()) == false) goto L6;
            DiscoveryPage r1 = this.a;
            DiscoveryPage.pd(r1, DiscoveryPage.Oc(r1, r5.get(0)), r5.get(0));
            DiscoveryPage.od(this.a);
            return;
        }
    }

    public static final class l implements com.yy.weight.tablayout.e {
        final /* synthetic */ DiscoveryPage a;

        l(DiscoveryPage r1) {
            this.a = r1;
        }

        @Override // com.yy.weight.tablayout.e
        public void H7(int r2) {
            if (r2 == DiscoveryPage.Nc(this.a)) goto L5;
        L9:
            DiscoveryPage.cd(this.a);
            return;
        L5:
            if (DiscoveryPage.Jc(this.a).c.p(DiscoveryPage.Nc(this.a)) == false) goto L9;
            DiscoveryPage.Jc(this.a).c.o(DiscoveryPage.Nc(this.a));
            com.yy.appbase.recommend.base.a r3 = DiscoveryPage.Mc(this.a);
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

    static {
        z = new a(null);
        A = -1;
    }

    public DiscoveryPage(@NotNull com.yy.hiyo.mvp.base.h r7) {
        Intrinsics.checkNotNullParameter(r7, "mvpContext");
        super(r7.getContext());
        this.a = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r1 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        i2 r9 = i2.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Mai…iscoveryBinding::inflate)");
        this.b = r9;
        this.c = new ArrayList();
        this.d = new LinkedHashMap();
        this.f = new com.yy.hiyo.bbs.home.ui.i(this);
        this.k = 2;
        this.l = 1;
        f r2 = new f(this);
        this.s = r2;
        l r3 = new l(this);
        this.t = r3;
        PageSpeedMonitor r4 = PageSpeedMonitor.a;
        r4.b("friend");
        Dd();
        Ld();
        Bd();
        r9.h.q(true);
        r9.h.addOnPageChangeListener(r2);
        r9.c.setOnTabSelectListener(r3);
        r9.f.setOnClickListener(new q(this));
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.x, this);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.w, this);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.v, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.s, this);
        com.yy.framework.core.z r10 = com.yy.framework.core.z.i();
        com.yy.hiyo.home.base.a r0 = com.yy.hiyo.home.base.a.a;
        r10.p(r0.b(), this);
        com.yy.framework.core.z.i().p(r0.a(), this);
        com.yy.framework.core.z.i().p(a0.X, this);
        com.yy.framework.core.z.i().p(a0.Y, this);
        com.yy.framework.core.z.i().p(a0.Z, this);
        com.yy.framework.core.z.i().p(a1.a.m(), this);
        r4.a("friend");
        this.w = new h(this);
        this.x = new e(this);
        this.y = new r(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r11 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r9 = i2.b(r11, this);
        goto L7
    }

    public static /* synthetic */ void Ac(DiscoveryPage r0, View r1) {
        Ic(r0, r1);
    }

    private final void Ae(final String r3) {
        if (this.b.l.m() == false) goto L5;
        this.b.l.I();
    L5:
        this.b.l.setVisibility(8);
        this.b.k.setVisibility(0);
        this.b.i.setVisibility(0);
        this.b.j.setOnClickListener(new m(r3, this));
    }

    public static /* synthetic */ void Bc(String r0, DiscoveryPage r1, View r2) {
        Be(r0, r1, r2);
    }

    private final void Bd() {
        com.yy.base.logger.m.l("DiscoveryPage", "initEntranceView", new Object[0]);
        this.b.n.getIvPostEntrance().setImageResource(R.drawable.icon_create_post_new);
        this.b.n.getIvPostEntrance().setOnClickListener(new o(this));
        Od();
    }

    private static final void Be(String r10, DiscoveryPage r11, View r12) {
        Intrinsics.checkNotNullParameter(r11, "this$0");
        if (TextUtils.isEmpty(r10) == true) goto L5;
        com.yy.framework.core.v r13 = com.yy.framework.core.v.r();
        int r14 = com.yy.appbase.a.s.l;
        b1 r9 = new b1(FromType.TAG_ENTER, null, false, null, null, null, 62, null);
    L6:
        r13.e(r14, r9);
        r11.ue();
        com.yy.hiyo.bbs.home.b.a.h();
        return;
    L5:
        r13 = com.yy.framework.core.v.r();
        r14 = com.yy.appbase.a.s.l;
        r9 = new b1(FromType.TAG_ENTER, "FOLLOWED", false, null, null, null, 60, null);
        goto L6
    }

    public static /* synthetic */ void Cc(List r0, DiscoveryPage r1, View r2) {
        pe(r0, r1, r2);
    }

    private static final void Cd(DiscoveryPage r8, View r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (com.yy.base.utils.xml.a.e(500) == false) goto L5;
        return;
    L5:
        int r10 = 0;
        com.yy.base.logger.m.l("DiscoveryPage", "initEntranceView conclick", new Object[0]);
        com.yy.hiyo.bbs.home.bean.a r0 = r8.g;
        if (r0 == null) goto L32;
        com.yy.appbase.recommend.base.a r1 = r8.B5(r0);
        int r3 = 2;
        String r4 = null;
        if ((r1 instanceof com.yy.hiyo.bbs.base.n) == false) goto L31;
        com.yy.base.logger.m.l("DiscoveryPage", "initEntranceView conclick inner 1", new Object[0]);
        com.yy.appbase.recommend.base.a r2 = r8.i;     // Catch: Exception -> L22
        if (r2 == null) goto L13;
        View r5 = r2.getView();     // Catch: Exception -> L22
    L14:
        Intrinsics.f(r5, "null cannot be cast to non-null type android.widget.FrameLayout");     // Catch: Exception -> L22
        View r6 = ((FrameLayout) r5).getChildAt(0);     // Catch: Exception -> L22
        if (r6 == null) goto L19;
        Intrinsics.checkNotNullExpressionValue(r6, "view");     // Catch: Exception -> L22
        Method r7 = r6.getClass().getDeclaredMethod("currentItem", new Class[0]);     // Catch: Exception -> L22
        if (r7 == null) goto L19;
        Object r11 = r7.invoke(r6, new Object[0]);     // Catch: Exception -> L22
    L20:
        Intrinsics.f(r11, "null cannot be cast to non-null type kotlin.Int");     // Catch: Exception -> L22
        r10 = ((Integer) r11).intValue();     // Catch: Exception -> L22
    L24:
        com.yy.hiyo.bbs.home.base.a r12 = com.yy.hiyo.bbs.home.base.a.a;
        com.yy.hiyo.bbs.base.bean.a1 r13 = ((com.yy.hiyo.bbs.base.n) r1).getCurrTopic();
        if (r13 == null) goto L27;
        r4 = r13.a();
    L27:
        if (r10 == 0) goto L30;
        r3 = 32;
    L30:
        r12.a(r4, r3);
    L19:
        r11 = null;
        goto L20
    L13:
        r5 = null;
    L22:
        e = move-exception;
        com.yy.base.logger.m.d("DiscoveryPage", "initEntranceView error : " + e, new Object[0]);
        goto L24
    L31:
        Message r14 = Message.obtain();
        r14.what = com.yy.appbase.a.v;
        r14.arg1 = 8;
        r14.arg2 = -1;
        com.yy.framework.core.v.r().v(r14);
        com.yy.base.logger.m.l("DiscoveryPage", "initEntranceView conclick inner 2", new Object[0]);
        com.yy.hiyo.bbs.base.a.v(com.yy.hiyo.bbs.base.a.a, "14", null, 2, null);
    L32:
        r8.b.n.qc();
    }

    private final void Dd() {
        View r0 = this.b.getRoot().findViewById(R.id.network_warning_unavailable);
        this.r = r0;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new com.yy.hiyo.bbs.home.l());
    L5:
        Qd(WsConnectUtils.a());
    }

    private final void De() {
        com.yy.base.logger.m.l("DiscoveryPage", "showSecretCallView", new Object[0]);
        if (Intrinsics.c(com.yy.framework.core.v.r().i(com.yy.appbase.a.p.e), Boolean.FALSE) == false) goto L5;
        return;
    L5:
        this.b.g.setCallback(this.w);
        this.b.g.onPageShow();
    }

    public static /* synthetic */ void Ec(DiscoveryPage r0) {
        Le(r0);
    }

    private final void Ee(Gender r3, UserInfoKS r4) {
        GenderDialogType r5 = sd(r3, r4);
        if (r5 == GenderDialogType.NULL_TYPE) goto L6;
        Zd(r5);
        d1.x("key_find_friends_test_show_gender_time" + com.yy.appbase.account.b.n(), System.currentTimeMillis());
        return;
    }

    public static /* synthetic */ void Fc(DiscoveryPage r0) {
        de(r0);
    }

    private static final void Fd(View r1) {
        com.yy.framework.core.v.r().a(com.yy.framework.core.d.MSG_ENTER_NETWORK_DIAGNOSE);
    }

    private final void Fe() {
        com.yy.hiyo.proto.r.o().S(this.x);
    }

    private final void Gd(final com.yy.hiyo.bbs.home.i r2) {
        if (this.f != null) goto L6;
        return;
    L6:
        if (this.u != null) goto L8;
        this.u = new ArrayList();
    L8:
        ViewTreeObserver.OnScrollChangedListener r0 = new v(r2, this);
        ArrayList<ViewTreeObserver.OnScrollChangedListener> r3 = this.u;
        if (r3 == null) goto L11;
        r3.add(r0);
    L11:
        getViewTreeObserver().addOnScrollChangedListener(r0);
    }

    private static final void Ic(DiscoveryPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Wd();
    }

    private final void Ie() {
        com.yy.hiyo.bbs.home.bean.a r0 = this.g;
        int r3 = 2;
        if ((r0 instanceof com.yy.hiyo.bbs.home.bean.d) == false) goto L6;
        EntranceView r1 = this.b.n;
    L5:
        r1.Bc(true, r3);
        return;
    L6:
        int r4 = 0;
        if ((r0 instanceof com.yy.hiyo.bbs.home.bean.g) == false) goto L26;
        com.yy.appbase.recommend.base.a r2 = this.i;     // Catch: Exception -> L19
        Object r5 = null;
        if (r2 == null) goto L11;
        View r6 = r2.getView();     // Catch: Exception -> L19
    L12:
        Intrinsics.f(r6, "null cannot be cast to non-null type android.widget.FrameLayout");     // Catch: Exception -> L19
        View r7 = ((FrameLayout) r6).getChildAt(0);     // Catch: Exception -> L19
        if (r7 == null) goto L17;
        Method r8 = r7.getClass().getDeclaredMethod("currentItem", new Class[0]);     // Catch: Exception -> L19
        if (r8 == null) goto L17;
        r5 = r8.invoke(r7, new Object[0]);     // Catch: Exception -> L19
    L17:
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Int");     // Catch: Exception -> L19
        r4 = ((Integer) r5).intValue();     // Catch: Exception -> L19
    L21:
        r1 = this.b.n;
        if (r4 == 0) goto L5;
        r3 = 32;
        goto L5
    L11:
        r6 = null;
    L19:
        e = move-exception;
        com.yy.base.logger.m.d("DiscoveryPage", "selectPage square error : " + e, new Object[0]);
        goto L21
    L26:
        if ((r0 instanceof com.yy.hiyo.bbs.home.bean.f) == false) goto L32;
        this.b.n.Bc(false, 2);
        return;
    }

    public static final /* synthetic */ i2 Jc(DiscoveryPage r0) {
        return r0.b;
    }

    private final void Je() {
        com.yy.hiyo.bbs.home.bean.a r0 = this.g;
        if ((r0 instanceof com.yy.hiyo.bbs.home.bean.d) == false) goto L6;
    L4:
        RecycleImageView r1 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.searchBtn");
        com.yy.weight.extensions.k.E(r1);
        return;
    L6:
        if ((r0 instanceof com.yy.hiyo.bbs.home.bean.g) == true) goto L4;
        if ((r0 instanceof com.yy.hiyo.bbs.home.bean.f) == true) goto L4;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.home.bean.a Kc(DiscoveryPage r0) {
        return r0.g;
    }

    private static final void Kd(com.yy.hiyo.bbs.home.i r6, DiscoveryPage r7) {
        Intrinsics.checkNotNullParameter(r6, "$presenter");
        Intrinsics.checkNotNullParameter(r7, "this$0");
        if (r6.mo770getLifeCycleOwner().getLifecycle().b() == Lifecycle.State.RESUMED) goto L5;
        return;
    L5:
        com.yy.appbase.recommend.base.a r0 = r7.i;
        HomeNestedScrollView r1 = null;
        HomeNestedScrollView r2 = null;
        LinearLayoutManager r3 = null;
        if (r0 == null) goto L8;
        View r4 = r0.getView();
    L10:
        if ((r4 instanceof ViewGroup) == false) goto L12;
        ViewGroup r5 = (ViewGroup) r4;
    L13:
        if (r5 == null) goto L58;
        com.yy.hiyo.bbs.home.bean.a r8 = r7.g;
        boolean r9 = false;
        if ((r8 instanceof com.yy.hiyo.bbs.home.bean.d) == false) goto L25;
        View r10 = r7.yd(r5, DiscoveryPage$initObserveNavIcon$onScrollChangedListener$1$1$target$1.INSTANCE);
        if ((r10 instanceof HomeNestedScrollView) == false) goto L19;
        r2 = (HomeNestedScrollView) r10;
    L19:
        if (r2 != null) goto L21;
        return;
    L21:
        if (r2.getScrollY() > 0) goto L23;
    L22:
        r9 = true;
    L23:
        r6.F1(r9);
        return;
    L25:
        if ((r8 instanceof com.yy.hiyo.bbs.home.bean.f) == false) goto L50;
        View r11 = r7.yd(r5, DiscoveryPage$initObserveNavIcon$onScrollChangedListener$1$1$target$2.INSTANCE);
        if ((r11 instanceof RecyclerView) == false) goto L29;
        RecyclerView r12 = (RecyclerView) r11;
    L30:
        if (r12 == null) goto L32;
        RecyclerView.m r13 = r12.getLayoutManager();
    L34:
        if ((r13 instanceof LinearLayoutManager) == false) goto L36;
        r3 = (LinearLayoutManager) r13;
    L36:
        if (r3 == null) goto L61;
        RecyclerView.Adapter r14 = r12.getAdapter();
        if (r14 == null) goto L40;
        int r15 = r14.getItemCount();
    L41:
        int r16 = r3.findFirstCompletelyVisibleItemPosition();
        if (r15 <= 0) goto L44;
        if (r16 == 0) goto L44;
    L46:
        if (r12.getScrollState() != 1) goto L48;
    L49:
        r7.b.g.Jc(1);
        goto L23
    L48:
        if (r12.getScrollState() != 2) goto L23;
    L44:
        r9 = true;
        goto L46
    L40:
        r15 = 0;
        goto L41
    L61:
        return;
    L32:
        r13 = null;
        goto L34
    L29:
        r12 = null;
        goto L30
    L50:
        if (r8 == null) goto L62;
        View r17 = r7.yd(r5, DiscoveryPage$initObserveNavIcon$onScrollChangedListener$1$1$target$3.INSTANCE);
        if ((r17 instanceof HomeNestedScrollView) == false) goto L54;
        r1 = (HomeNestedScrollView) r17;
    L54:
        if (r1 != null) goto L56;
        return;
    L56:
        if (r1.getScrollY() > 0) goto L23;
    L62:
        return;
    L58:
        return;
    L12:
        r5 = null;
        goto L13
    L8:
        r4 = null;
        goto L10
    }

    private final void Ke() {
        post(new com.yy.hiyo.bbs.home.k(this));
    }

    private final void Ld() {
        if (this.f != null) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList();
        com.yy.hiyo.bbs.home.bean.f r1 = new com.yy.hiyo.bbs.home.bean.f();
        r1.b(true);
        r0.add(r1);
        r0.add(new com.yy.hiyo.bbs.home.bean.g());
        r0.add(new com.yy.hiyo.bbs.home.bean.d());
        this.c.clear();
        this.c.addAll(r0);
        Iterator<T> r2 = this.c.iterator();
    L7:
        if (r2.hasNext() == false) goto L9;
        com.yy.hiyo.bbs.home.bean.a r3 = (com.yy.hiyo.bbs.home.bean.a) r2.next();
        this.d.put(r3, vd(r3));
        goto L7
    L9:
        this.b.h.setOffscreenPageLimit(3);
        com.yy.hiyo.bbs.home.ui.i r4 = this.f;
        if (r4 == null) goto L12;
        r4.b(this.c);
    L12:
        this.b.h.setAdapter(this.f);
        i2 r5 = this.b;
        r5.c.setViewPager(r5.h);
        int r6 = A;
        if (r6 != (-1)) goto L15;
        r6 = getDefaultSelectedTab();
    L15:
        he(r6);
        if (r6 != this.m) goto L20;
        ce();
        return;
    }

    private static final void Le(DiscoveryPage r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.bbs.home.bean.a r0 = r2.g;
        if ((r0 instanceof com.yy.hiyo.bbs.home.bean.d) == false) goto L6;
    L4:
        r2.b.g.onPageHide();
        return;
    L6:
        if ((r0 instanceof com.yy.hiyo.bbs.home.bean.g) == true) goto L4;
        if ((r0 instanceof com.yy.hiyo.bbs.home.bean.f) == false) goto L13;
        r2.De();
        return;
    }

    public static final /* synthetic */ com.yy.appbase.recommend.base.a Mc(DiscoveryPage r0) {
        return r0.i;
    }

    private final void Md() {
        com.yy.hiyo.bbs.home.b.a.i();
        com.yy.hiyo.bbs.base.service.b r0 = (com.yy.hiyo.bbs.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.b.class);
        if (r0 == null) goto L6;
        r0.un(new d(this));
        return;
    }

    public static final /* synthetic */ int Nc(DiscoveryPage r0) {
        return r0.k;
    }

    public static final /* synthetic */ Gender Oc(DiscoveryPage r0, UserInfoKS r1) {
        return r0.zd(r1);
    }

    private final void Od() {
        ue();
        this.b.j.setVisibility(0);
    }

    private final void Pd() {
        if (d1.e("key_first_enter_channel_list_time") == false) goto L5;
        return;
    L5:
        d1.x("key_first_enter_channel_list_time", s1.k());
    }

    private final void Qd(boolean r3) {
        if (r3 == false) goto L7;
        View r4 = this.r;
        if (r4 == null) goto L10;
        r4.setVisibility(8);
        return;
    L10:
        return;
    L7:
        com.yy.base.taskexecutor.u.X(new n(this), 1500);
    }

    public static final /* synthetic */ boolean Sc(DiscoveryPage r0) {
        return r0.o;
    }

    private static final void Sd(DiscoveryPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        boolean r0 = WsConnectUtils.a();
        View r2 = r1.r;
        if (r2 == null) goto L10;
        if (r0 == false) goto L7;
        int r3 = 8;
    L8:
        r2.setVisibility(r3);
        return;
    L7:
        r3 = 0;
        goto L8
    }

    public static final /* synthetic */ int Tc(DiscoveryPage r0) {
        return r0.n;
    }

    public static final /* synthetic */ com.yy.hiyo.mvp.base.h Uc(DiscoveryPage r0) {
        return r0.a;
    }

    private static final void Ud(DiscoveryPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.xd(false);
        r1.Md();
        com.yy.hiyo.bbs.home.b r0 = com.yy.hiyo.bbs.home.b.a;
        r0.a();
        r0.e();
        r1.se();
    }

    public static final /* synthetic */ int Vc(DiscoveryPage r0) {
        return r0.m;
    }

    private final void Vd(int r3, boolean r4) {
        boolean r0 = false;
        if (r3 >= 0) goto L5;
    L7:
        if (r0 == true) goto L9;
        return;
    L9:
        com.yy.hiyo.bbs.home.bean.a r5 = this.c.get(r3);
        if (Intrinsics.c(r5, this.g) == false) goto L12;
        return;
    L12:
        wd();
        this.g = r5;
        this.i = this.d.get(r5);
        Je();
        if (this.j == false) goto L15;
        xd(r4);
    L15:
        Ke();
        Ie();
        com.yy.hiyo.bbs.home.bean.a r6 = this.g;
        if ((r6 instanceof com.yy.hiyo.bbs.home.bean.d) == false) goto L19;
        com.yy.hiyo.bbs.home.b.a.c();
        return;
    L19:
        if ((r6 instanceof com.yy.hiyo.bbs.home.bean.g) == false) goto L23;
        com.yy.hiyo.bbs.home.b.a.g();
        return;
    L23:
        return;
    L5:
        if (r3 > kotlin.collections.r.o(this.c)) goto L7;
        r0 = true;
        goto L7
    }

    private final void Wd() {
        com.yy.hiyo.bbs.base.service.b r0 = (com.yy.hiyo.bbs.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.b.class);
        if (r0 == null) goto L5;
        r0.Nf(new y0(true, FromType.DISCOVERY_FROM, null));
    L5:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "search_but_click"));
    }

    private final void Xd() {
        com.yy.hiyo.bbs.home.bean.a r0 = this.g;
        if (r0 == null) goto L6;
        com.yy.appbase.recommend.base.a.C0758a.g(B5(r0), null, false, 1, null);
        return;
    }

    public static final /* synthetic */ Map Yc(DiscoveryPage r0) {
        return r0.d;
    }

    private final void Zd(GenderDialogType r4) {
        if (this.q != null) goto L5;
        this.q = new com.yy.appbase.ui.dialog.w(new g(this));
    L5:
        com.yy.framework.core.ui.dialog.frame.h r0 = this.p;
        if (r0 == null) goto L9;
        r0.a();
    L9:
        if (this.p != null) goto L11;
        this.p = new com.yy.framework.core.ui.dialog.frame.h(getContext());
    L11:
        com.yy.framework.core.ui.dialog.frame.h r1 = this.p;
        if (r1 == null) goto L14;
        r1.x(this.q);
    L14:
        com.yy.appbase.ui.dialog.w r2 = this.q;
        if (r2 == null) goto L18;
        r2.u(Gender.NONE);
    L18:
        if (r4 != GenderDialogType.CLICK_ENTRANCE_TYPE) goto L22;
        com.yy.appbase.ui.dialog.w r3 = this.q;
        if (r3 == null) goto L26;
        String r5 = x0.k(R.string.gender_select_dialog_continue);
        String r6 = "getString(com.yy.appbase…r_select_dialog_continue)";
    L25:
        Intrinsics.checkNotNullExpressionValue(r5, r6);
        r3.s(r5);
    L26:
        com.yy.appbase.ui.dialog.w r7 = this.q;
        if (r7 == null) goto L29;
        r7.w();
    L29:
        com.yy.appbase.ui.dialog.w r8 = this.q;
        if (r8 == null) goto L33;
        r8.t(r4);
        return;
    L33:
        return;
    L22:
        r3 = this.q;
        if (r3 == null) goto L26;
        r5 = x0.k(R.string.gender_select_dialog_confirm);
        r6 = "getString(com.yy.appbase…er_select_dialog_confirm)";
        goto L25
    }

    public static final /* synthetic */ List ad(DiscoveryPage r0) {
        return r0.c;
    }

    public static final /* synthetic */ void bd(DiscoveryPage r0, int r1, boolean r2) {
        r0.Vd(r1, r2);
    }

    private final void be() {
        com.yy.hiyo.proto.r.o().B(this.x);
    }

    public static final /* synthetic */ void cd(DiscoveryPage r0) {
        r0.Xd();
    }

    private final void ce() {
        com.yy.base.taskexecutor.u.X(this.y, 800);
    }

    public static final /* synthetic */ void dd(DiscoveryPage r0, GenderDialogType r1) {
        r0.Zd(r1);
    }

    private static final void de(DiscoveryPage r7) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        if (r7.j == true) goto L5;
        return;
    L5:
        if ((r7.g instanceof com.yy.hiyo.bbs.home.bean.f) == false) goto L9;
        com.hgrouter.service.b r8 = ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.g.class);
        Intrinsics.checkNotNullExpressionValue(r8, "getService(IPostService::class.java)");
        com.yy.hiyo.bbs.base.service.g.a.a((com.yy.hiyo.bbs.base.service.g) r8, EAppEventType.E_APP_EVENT_DEF_TAB_PEOPLE.getValue(), null, 2, null);
        return;
    }

    public static final /* synthetic */ void ed(DiscoveryPage r0, boolean r1) {
        r0.o = r1;
    }

    private static final void fe(DiscoveryPage r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.appbase.recommend.base.a r5 = r4.i;     // Catch: Exception -> L13
        if (r5 == null) goto L6;
        View r6 = r5.getView();     // Catch: Exception -> L13
    L7:
        Intrinsics.f(r6, "null cannot be cast to non-null type android.widget.FrameLayout");     // Catch: Exception -> L13
        View r7 = ((FrameLayout) r6).getChildAt(0);     // Catch: Exception -> L13
        if (r7 == null) goto L18;
        Method r1 = r7.getClass().getDeclaredMethod("setToNearBy", new Class[0]);     // Catch: Exception -> L13
        if (r1 == null) goto L19;
        r1.invoke(r7, new Object[0]);     // Catch: Exception -> L13
        return;
    L19:
        return;
    L18:
        return;
    L6:
        r6 = null;
    L13:
        e = move-exception;
        com.yy.base.logger.m.d("DiscoveryPage", "selectPage square error : " + e, new Object[0]);
    }

    public static /* synthetic */ void gc(DiscoveryPage r0) {
        Sd(r0);
    }

    public static final /* synthetic */ void gd(DiscoveryPage r0, List r1) {
        r0.oe(r1);
    }

    private static final void ge(int r3, DiscoveryPage r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r3 == 1) goto L18;
        return;
    L18:
        com.yy.appbase.recommend.base.a r5 = r4.i;     // Catch: Exception -> L15
        if (r5 == null) goto L8;
        View r6 = r5.getView();     // Catch: Exception -> L15
    L9:
        Intrinsics.f(r6, "null cannot be cast to non-null type android.widget.FrameLayout");     // Catch: Exception -> L15
        View r7 = ((FrameLayout) r6).getChildAt(0);     // Catch: Exception -> L15
        if (r7 == null) goto L21;
        Method r0 = r7.getClass().getDeclaredMethod("setToNearBy", new Class[0]);     // Catch: Exception -> L15
        if (r0 == null) goto L22;
        r0.invoke(r7, new Object[0]);     // Catch: Exception -> L15
        return;
    L22:
        return;
    L21:
        return;
    L8:
        r6 = null;
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("DiscoveryPage", "selectPage people error : " + e, new Object[0]);
    }

    private final int getDefaultSelectedTab() {
        com.yy.hiyo.bbs.base.service.g r0 = (com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.g.class);
        if (r0 == null) goto L5;
        com.yy.hiyo.bbs.base.bean.b r1 = r0.w1().f();
        DiscoverPageType r2 = null;
        if (r1 == null) goto L9;
        DiscoverPageType r3 = r1.e();
    L10:
        com.yy.appbase.deeplink.data.a r4 = DeepLinkService.a.s();
        if (r4 == null) goto L13;
        r2 = r4.a();
    L13:
        if (r2 == null) goto L15;
        r3 = r4.a();
    L15:
        if (r3 != null) goto L17;
        int r5 = -1;
    L19:
        if (r5 == 1) goto L28;
        if (r5 == 2) goto L30;
        if (r5 != 3) goto L30;
        return this.l;
    L30:
        return this.m;
    L28:
        return this.k;
    L17:
        r5 = c.a[r3.ordinal()];
        goto L19
    L9:
        r3 = null;
        goto L10
    L5:
        return this.m;
    }

    public static /* synthetic */ void hc(View r0) {
        we(r0);
    }

    public static final /* synthetic */ void hd(DiscoveryPage r0, List r1) {
        r0.re(r1);
    }

    private final void he(int r3) {
        if (r3 >= 0) goto L4;
        return;
    L4:
        if (r3 >= this.c.size()) goto L12;
        this.b.c.v(r3, false);
        if (this.g != null) goto L8;
        Vd(r3, false);
    L8:
        if (r3 <= 0) goto L13;
        this.b.c.D(r3);
        return;
    L13:
        return;
    }

    public static final /* synthetic */ void id(DiscoveryPage r0) {
        r0.ue();
    }

    private static final void ie(DiscoveryPage r1, com.yy.hiyo.bbs.home.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$presenter");
        r1.Gd(r2);
    }

    public static /* synthetic */ void jc(DiscoveryPage r0) {
        Ud(r0);
    }

    public static final /* synthetic */ void kd(DiscoveryPage r0, String r1) {
        r0.Ae(r1);
    }

    public static /* synthetic */ void lc(DiscoveryPage r0) {
        rd(r0);
    }

    public static /* synthetic */ void mc(View r0) {
        Fd(r0);
    }

    public static final /* synthetic */ void od(DiscoveryPage r0) {
        r0.De();
    }

    private final void oe(final List<Banner> r3) {
        this.b.k.setVisibility(8);
        this.b.i.setVisibility(8);
        this.b.l.setVisibility(0);
        this.b.j.setOnClickListener(new u(r3, this));
    }

    public static /* synthetic */ void pc(DiscoveryPage r0, com.yy.hiyo.bbs.home.i r1) {
        ie(r0, r1);
    }

    public static final /* synthetic */ void pd(DiscoveryPage r0, Gender r1, UserInfoKS r2) {
        r0.Ee(r1, r2);
    }

    private static final void pe(List r10, DiscoveryPage r11, View r12) {
        Intrinsics.checkNotNullParameter(r10, "$bannerList");
        Intrinsics.checkNotNullParameter(r11, "this$0");
        ArrayList r1 = new ArrayList();     // Catch: Throwable -> L9
        Iterator r13 = r10.iterator();     // Catch: Throwable -> L9
    L5:
        if (r13.hasNext() == false) goto L7;
        r1.add(((Banner) r13.next()).bid);     // Catch: Throwable -> L9
        goto L5
    L7:
        com.yy.base.logger.m.l("DiscoveryPage", "click bannerId: " + r1, new Object[0]);     // Catch: Throwable -> L9
        d1.y("tagEntranceBannerIds", r1.toString());     // Catch: Throwable -> L9
    L11:
        com.yy.framework.core.v.r().e(com.yy.appbase.a.s.l, new b1(FromType.TAG_ENTER, null, false, null, null, null, 62, null));
        r11.ue();
        com.yy.hiyo.bbs.home.b.a.h();
        return;
    L9:
        th = move-exception;
        com.yy.base.logger.m.c("DiscoveryPage", "cache banner id error", th, new Object[0]);
        goto L11
    }

    public static /* synthetic */ void qc(DiscoveryPage r0) {
        fe(r0);
    }

    private final void qd() {
        if (this.f != null) goto L5;
        return;
    L5:
        com.yy.base.taskexecutor.u.X(new x(this), 2000);
    }

    private static final void rd(DiscoveryPage r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.f != null) goto L5;
        return;
    L5:
        Iterator<T> r5 = r4.d.values().iterator();
    L7:
        if (r5.hasNext() == false) goto L9;
        com.yy.appbase.recommend.base.a.C0758a.e((com.yy.appbase.recommend.base.a) r5.next(), false, 1, null);
        goto L7
    }

    private final void re(List<Banner> r5) {
        if (this.b.l.getVisibility() != 8) goto L5;
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r1 = this.b.l;
        com.yy.hiyo.dyres.inner.d r2 = e1.s;
        Intrinsics.checkNotNullExpressionValue(r2, "square_tag_entrance_activity");
        r0.k(r1, r2, new j(this, r5));
        return;
    L5:
        oe(r5);
    }

    private final GenderDialogType sd(Gender r16, UserInfoKS r17) {
        if ((System.currentTimeMillis() - d1.n("key_find_friends_test_show_gender_time" + com.yy.appbase.account.b.n(), 0)) < 21600000) goto L5;
        GenderDialogType r1 = GenderDialogType.NULL_TYPE;
        if (r16 != Gender.NONE) goto L12;
        int r0 = d1.l("key_find_friends_tab_show_gender_dialog" + com.yy.appbase.account.b.n(), 0);
        if (r0 >= 3) goto L22;
        int r2 = r0 + 1;
        d1.w("key_find_friends_tab_show_gender_dialog" + com.yy.appbase.account.b.n(), r2);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025229").p("page_id", "6").p("show_num", String.valueOf(r2)).p("function_id", "show"));
        return GenderDialogType.GENDER_TYPE;
    L22:
        return r1;
    L12:
        int r3 = d1.l("key_find_friends_test_show_gender_dialog" + com.yy.appbase.account.b.n(), 0);
        if (r3 >= 1) goto L23;
        d1.w("key_find_friends_test_show_gender_dialog" + com.yy.appbase.account.b.n(), r3 + 1);
        Date r4 = com.yy.base.utils.m.g("2021-08-23", "yyyy-MM-dd");
        if (r4 != null) goto L17;
        return r1;
    L17:
        if ((r17.firstLoginTime * ((long) 1000)) < r4.getTime()) goto L19;
        return r1;
    L19:
        if (kotlin.collections.r.r(new Integer[]{13, 14, 17, 18, 19}).contains(Integer.valueOf(com.yy.base.utils.m.e(r17.birthday))) == false) goto L26;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025229").p("page_id", "7").p("show_num", "1").p("function_id", "show"));
        return GenderDialogType.ABTEST_TYPE;
    L26:
        return r1;
    L23:
        return r1;
    L5:
        return GenderDialogType.NULL_TYPE;
    }

    private final void se() {
        if (d1.l("discover_contact_close_times_" + com.yy.appbase.account.b.n(), 0) < 3) goto L6;
        return;
    L6:
        if ((System.currentTimeMillis() - d1.n("discover_contact_last_show_time_" + com.yy.appbase.account.b.n(), 0)) >= 604800000) goto L9;
        return;
    L9:
        if ((System.currentTimeMillis() - d1.n("key_find_friends_test_show_gender_time" + com.yy.appbase.account.b.n(), 0)) >= 21600000) goto L11;
        return;
    L11:
        int r0 = this.v + 1;
        this.v = r0;
        if (r0 == 2) goto L15;
        return;
    L15:
        if (com.yy.appbase.permission.helper.e.r((Activity) getContext()) == true) goto L18;
        com.yy.framework.core.ui.dialog.frame.h r1 = new com.yy.framework.core.ui.dialog.frame.h(getContext());
        Context r2 = getContext();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.app.Activity");
        r1.x(new com.yy.hiyo.bbs.home.h(r1, (Activity) r2));
        return;
    }

    public static /* synthetic */ void uc(int r0, DiscoveryPage r1) {
        ge(r0, r1);
    }

    private final void ue() {
        if (this.b.l.m() == false) goto L5;
        this.b.l.I();
    L5:
        this.b.l.setVisibility(8);
        this.b.k.setVisibility(8);
        this.b.i.setVisibility(0);
        this.b.j.setOnClickListener(new w());
    }

    private final com.yy.appbase.recommend.base.a vd(com.yy.hiyo.bbs.home.bean.a r6) {
        if ((r6 instanceof com.yy.hiyo.bbs.home.bean.g) == false) goto L6;
        com.yy.hiyo.mvp.base.h r0 = this.a;
        return new LazySquareMsgTabView(r0, com.yy.appbase.a.s.d, new com.yy.hiyo.bbs.base.bean.x(r0, u0.a.a(), null));
    L6:
        if ((r6 instanceof com.yy.hiyo.bbs.home.bean.d) == false) goto L9;
        return new LazySquareTabView(this.a, kotlin.k.b(new DiscoveryPage$createTab$1(this)));
    L9:
        if ((r6 instanceof com.yy.hiyo.bbs.home.bean.f) == false) goto L13;
        com.yy.hiyo.mvp.base.h r1 = this.a;
        return new LazySquareMsgTabView(r1, com.yy.appbase.a.s.f, r1);
    L13:
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ void wc(DiscoveryPage r0, View r1) {
        Cd(r0, r1);
    }

    private final void wd() {
        b r0 = this.h;
        if (r0 != null) goto L5;
    L7:
        com.yy.appbase.recommend.base.a r1 = this.i;
        if (r1 == null) goto L10;
        r1.onPageHide();
    L10:
        this.b.g.onPageHide();
        SwordHelper.detachViewLevelAndOverDraw(this);
        return;
    L5:
        if (Intrinsics.c(r0.a(), this.i) == false) goto L7;
        com.yy.base.taskexecutor.u.Y(r0);
        this.h = null;
        goto L7
    }

    private static final void we(View r11) {
        com.yy.framework.core.v.r().e(com.yy.appbase.a.s.l, new b1(FromType.TAG_ENTER, null, false, null, null, null, 62, null));
        com.yy.hiyo.bbs.home.b.a.h();
    }

    public static /* synthetic */ void xc(com.yy.hiyo.bbs.home.i r0, DiscoveryPage r1) {
        Kd(r0, r1);
    }

    private final void xd(boolean r5) {
        com.yy.appbase.recommend.base.a r0 = this.i;
        if (r0 == null) goto L32;
        com.yy.hiyo.bbs.home.bean.a r1 = this.g;
        if ((r1 instanceof com.yy.hiyo.bbs.home.bean.f) == false) goto L9;
        String r2 = "BBSPeopleTab";
    L7:
        SwordHelper.updateVisibleWindow(r2);
    L15:
        if ((this.g instanceof com.yy.hiyo.bbs.home.bean.f) == false) goto L17;
        com.yy.base.logger.m.l("DiscoveryPage", "show people tab", new Object[0]);
        ze();
    L17:
        r0.onPageShow();
        b r3 = this.h;
        if (r3 == null) goto L20;
        com.yy.base.taskexecutor.u.Y(r3);
    L20:
        if (r5 == false) goto L22;
        b r6 = new b(r0);
        com.yy.base.taskexecutor.u.X(r6, 300);
        this.h = r6;
    L24:
        if ((this.g instanceof com.yy.hiyo.bbs.home.bean.d) == true) goto L26;
    L28:
        com.yy.hiyo.bbs.home.bean.a r7 = this.g;
        if (r7 == null) goto L33;
        SwordHelper.checkViewLevelAndOverDraw(this, r7.a());
        return;
    L33:
        return;
    L26:
        if (this.b.c.p(this.k) == false) goto L28;
        this.b.c.o(this.k);
        r0.refreshTabPage();
        goto L28
    L22:
        r0.onPageShown();
        goto L24
    L9:
        if ((r1 instanceof com.yy.hiyo.bbs.home.bean.d) == false) goto L12;
        r2 = "BBSFollowTab";
        goto L7
    L12:
        if ((r1 instanceof com.yy.hiyo.bbs.home.bean.g) == false) goto L15;
        r2 = "BBSSquareTab";
        goto L7
    }

    private final View yd(ViewGroup r5, Function1<? super View, Boolean> r6) {
        if (r6.invoke(r5).booleanValue() == false) goto L5;
        return r5;
    L5:
        int r0 = 0;
        int r1 = r5.getChildCount();
    L6:
        if (r0 >= r1) goto L16;
        View r2 = r5.getChildAt(r0);
        Intrinsics.checkNotNullExpressionValue(r2, "getChildAt(index)");
        if (r6.invoke(r2).booleanValue() == true) goto L9;
        if ((r2 instanceof ViewGroup) == false) goto L15;
        View r3 = yd((ViewGroup) r2, r6);
        if (r3 == null) goto L15;
        return r3;
    L15:
        r0 = r0 + 1;
        goto L6
    L9:
        return r2;
    L16:
        return null;
    }

    private final Gender zd(UserInfoKS r6) {
        if ((r6.flatBit & 2) == 2) goto L5;
        int r7 = r6.sex;
        if (r7 == 0) goto L13;
        if (r7 == 1) goto L15;
        return Gender.NONE;
    L15:
        return Gender.MALE;
    L13:
        return Gender.FEMALE;
    L5:
        return Gender.NONE;
    }

    private final void ze() {
        UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r1, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
        com.yy.base.logger.m.l("DiscoveryPage", "userInfoKS ver:" + r1.ver + ' ', new Object[0]);
        if (r1.ver <= 0) goto L5;
        Ee(zd(r1), r1);
        De();
        return;
    L5:
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(com.yy.appbase.account.b.n(), new k(this));
    }

    @Override // com.yy.hiyo.bbs.home.ui.j
    @NotNull
    public com.yy.appbase.recommend.base.a B5(@NotNull com.yy.hiyo.bbs.home.bean.a r3) {
        Intrinsics.checkNotNullParameter(r3, "tab");
        com.yy.appbase.recommend.base.a r4 = this.d.get(r3);
        if (r4 != null) goto L6;
        Context r0 = getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        return new com.yy.hiyo.bbs.home.ui.a(r0);
    L6:
        return r4;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(@NotNull Canvas r3) {
        Intrinsics.checkNotNullParameter(r3, "canvas");
        super.dispatchDraw(r3);
        PageSpeedMonitor.a.d("friend", false);
    }

    public final void ee(@NotNull DiscoverPageType r3, boolean r4, int r5, final int r6) {
        Intrinsics.checkNotNullParameter(r3, "pageType");
        int r7 = c.a[r3.ordinal()];
        if (r7 == 1) goto L16;
        if (r7 == 2) goto L12;
        if (r7 != 3) goto L17;
        he(1);
        if (r6 != 2) goto L17;
        Runnable r8 = new s(this);
    L15:
        com.yy.base.taskexecutor.u.W(r8);
    L17:
        if (r4 == false) goto L20;
        com.yy.base.taskexecutor.u.X(new i(this), 0);
        return;
    L20:
        return;
    L12:
        if ((this.g instanceof com.yy.hiyo.bbs.home.bean.f) == true) goto L14;
        this.o = true;
        setTabSource(r5);
    L14:
        he(0);
        r8 = new t(r6, this);
        goto L15
    L16:
        he(2);
        goto L17
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r6) {
        if (r6 == null) goto L54;
        int r0 = r6.a;
        if (r0 != com.yy.framework.core.e.s) goto L9;
        if (com.yy.appbase.account.b.n() <= 0) goto L57;
        qd();
        return;
    L57:
        return;
    L9:
        if (r0 != a0.X) goto L11;
        Md();
        return;
    L11:
        com.yy.hiyo.home.base.a r1 = com.yy.hiyo.home.base.a.a;
        if (r0 != r1.a()) goto L15;
        com.yy.base.logger.m.l("DiscoveryPage", "home discover follow red dot", new Object[0]);
        xe();
        return;
    L15:
        if (r6.a != r1.b()) goto L20;
        if (this.b.c.p(this.k) == false) goto L61;
        this.b.c.o(this.k);
        return;
    L61:
        return;
    L20:
        if (r6.a != a1.a.m()) goto L30;
        com.yy.hiyo.bbs.home.bean.a r2 = this.g;
        if ((r2 instanceof com.yy.hiyo.bbs.home.bean.d) == true) goto L26;
        if ((r2 instanceof com.yy.hiyo.bbs.home.bean.g) == true) goto L26;
        return;
    L26:
        if (this.j == false) goto L64;
        Object r7 = r6.b;
        com.yy.appbase.recommend.base.a r3 = this.i;
        if (r3 == null) goto L65;
        r3.publishPost(r7);
        return;
    L65:
        return;
    L64:
        return;
    L30:
        int r4 = r6.a;
        if (r4 != a0.Z) goto L36;
        if ((this.g instanceof com.yy.hiyo.bbs.home.bean.f) == false) goto L67;
        this.b.g.setCallback(this.w);
        this.b.g.xc();
        return;
    L67:
        return;
    L36:
        if (r4 != a0.Y) goto L46;
        Object r8 = r6.b;     // Catch: Exception -> L43
        Intrinsics.f(r8, "null cannot be cast to non-null type kotlin.Int");     // Catch: Exception -> L43
        int r9 = ((Integer) r8).intValue();     // Catch: Exception -> L43
        EntranceView r5 = this.b.n;     // Catch: Exception -> L43
        if (r9 != 0) goto L40;
        int r10 = 2;
    L41:
        r5.Bc(true, r10);     // Catch: Exception -> L43
        return;
    L40:
        r10 = 32;
    L43:
        e = move-exception;
        com.yy.base.logger.m.d("DiscoveryPage", "N_SQUARE_SUBPAGE_CHANGED error: " + e, new Object[0]);
        return;
    L46:
        if (r4 != com.yy.appbase.notify.a.v) goto L49;
        Qd(true);
        return;
    L49:
        if (r4 != com.yy.appbase.notify.a.w) goto L52;
    L50:
        Qd(false);
        return;
    L52:
        if (r4 == com.yy.appbase.notify.a.x) goto L50;
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ArrayList<ViewTreeObserver.OnScrollChangedListener> r0 = this.u;
        if (r0 == null) goto L9;
        if (r0 == null) goto L9;
        Iterator<T> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L9;
        ViewTreeObserver.OnScrollChangedListener r2 = (ViewTreeObserver.OnScrollChangedListener) r1.next();
        getViewTreeObserver().removeOnScrollChangedListener(r2);
        getViewTreeObserver().addOnScrollChangedListener(r2);
    L9:
        Iterator<T> r3 = this.d.values().iterator();
    L11:
        if (r3.hasNext() == false) goto L13;
        ((com.yy.appbase.recommend.base.a) r3.next()).onAttach(false);
        goto L11
    L13:
        be();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        com.yy.base.logger.m.l("DiscoveryPage", "onDetachedFromWindow", new Object[0]);
        ArrayList<ViewTreeObserver.OnScrollChangedListener> r0 = this.u;
        if (r0 == null) goto L9;
        if (r0 == null) goto L9;
        Iterator<T> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L9;
        ViewTreeObserver.OnScrollChangedListener r2 = (ViewTreeObserver.OnScrollChangedListener) r1.next();
        getViewTreeObserver().removeOnScrollChangedListener(r2);
    L9:
        super.onDetachedFromWindow();
        Fe();
        com.yy.framework.core.z.i().t(com.yy.framework.core.e.s, this);
        com.yy.framework.core.z r3 = com.yy.framework.core.z.i();
        com.yy.hiyo.home.base.a r4 = com.yy.hiyo.home.base.a.a;
        r3.t(r4.b(), this);
        com.yy.framework.core.z.i().t(r4.a(), this);
        com.yy.framework.core.z.i().t(a0.X, this);
        com.yy.framework.core.z.i().t(a0.Y, this);
        com.yy.framework.core.z.i().t(a1.a.m(), this);
        com.yy.base.taskexecutor.u.Y(this.y);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPageHide() {
        d1.u("key_in_discover_page", false);
        this.j = false;
        wd();
        this.b.n.qc();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onPageShow() {
        Pd();
        d1.u("key_in_discover_page", true);
        this.j = true;
        post(new com.yy.hiyo.bbs.home.j(this));
    }

    public void setPresenter(@NotNull final com.yy.hiyo.bbs.home.i r4) {
        Intrinsics.checkNotNullParameter(r4, "presenter");
        this.b.b.setPresenter(r4.j3());
        r4.mo770getLifeCycleOwner().getLifecycle().a(this);
        com.yy.base.taskexecutor.u.X(new p(this, r4), 1000);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((com.yy.hiyo.bbs.home.i) r1);
    }

    public final void setTabSource(int r4) {
        Iterator<T> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        com.yy.hiyo.bbs.home.bean.a r1 = (com.yy.hiyo.bbs.home.bean.a) r0.next();
        if ((r1 instanceof com.yy.hiyo.bbs.home.bean.f) == false) goto L4;
        com.yy.appbase.recommend.base.a r2 = this.d.get(r1);
        if (r2 == null) goto L4;
        r2.setSource(r4);
        goto L4
    L10:
        this.n = r4;
    }

    public void setUpdateText(@Nullable String r4) {
        com.yy.appbase.recommend.base.a r0 = this.d.get(this.c.get(0));
        if (r0 == null) goto L6;
        r0.setUpdateText(r4);
        return;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    public final void xe() {
        SlidingTabLayout r0 = this.b.c;
        if (r0 == null) goto L6;
        r0.A(2);
        return;
    }
}
