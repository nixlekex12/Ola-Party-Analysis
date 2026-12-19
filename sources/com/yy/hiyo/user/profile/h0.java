package com.yy.hiyo.user.profile;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.huawei.hms.framework.common.ContainerUtils;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.data.GameHistoryBean;
import com.yy.appbase.data.relation.BlacklistInfo;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.status.LoadingStatusLayout;
import com.yy.appbase.unifyconfig.config.data.ProfileLabel;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.bean.DiscoveryChannelParams;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.cp.base.bean.CpModuleData;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.hiyo.relation.base.RelationNumInfo;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.hiyo.user.profile.bbs.NewProfileBbsView;
import com.yy.hiyo.user.profile.bean.ModelData;
import com.yy.hiyo.user.profile.family.FamilyModuleView;
import com.yy.hiyo.user.profile.gifwall.GiftWallModuleView;
import com.yy.hiyo.user.profile.influence.InfluenceModuleView;
import com.yy.hiyo.user.profile.medal.MedalModuleView;
import com.yy.hiyo.user.profile.widget.ElasticScrollView;
import com.yy.hiyo.user.profile.widget.ProfileTabLayout;
import com.yy.hiyo.user.profile.widget.ProfileViewPager;
import com.yy.hiyo.user.profile.widget.oftenplaylayout.OftenPlayLayout;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.srv.iplocation.GetClientIPRes;
import net.ihago.base.srv.iplocation.IPInfo;
import net.ihago.base.srv.strategy.GetUserStatusRes;
import net.ihago.base.srv.strategy.UserStatus;
import net.ihago.money.api.couples.GetUserCpCountReq;
import net.ihago.money.api.couples.GetUserCpCountRes;
import net.ihago.online.srv.online.GetOnlineStatusRes;
import net.ihago.online.srv.online.OnlineStatus;
import net.ihago.room.srv.follow.GetCommonFollowListRes;
import net.ihago.uinfo.api.uinfo.ERet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class h0 extends YYFrameLayout implements View.OnClickListener {
    private static int[] D0;
    private YYSvgaImageView A;
    private final com.yy.location.a A0;
    private YYLinearLayout B;
    private ValueAnimator.AnimatorUpdateListener B0;
    private ProfileTabLayout C;
    private ModelData C0;
    private List<com.yy.hiyo.user.profile.bean.g> D;
    private ProfileViewPager E;
    private com.yy.hiyo.user.profile.adapter.c F;
    private View G;
    private NewProfileBbsView H;
    private ProfileMusicWindow I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private CollapsingToolbarLayout f997J;
    private Toolbar K;
    private AppBarLayout L;
    private YYTextView M;
    private YYTextView N;
    private FollowView O;
    private d0 P;
    private ValueAnimator Q;
    private LinearLayout.LayoutParams R;
    private com.yy.framework.core.g0 S;
    private PersonalMessage T;
    private ProfileNewHeader U;
    private com.yy.hiyo.user.profile.widget.j V;
    private YYImageView W;
    protected long a;
    private YYImageView a0;
    protected boolean b;
    private com.yy.hiyo.user.profile.widget.e b0;
    private Context c;
    private boolean c0;
    private DefaultWindow d;
    private int d0;
    private YYLinearLayout e0;
    private com.yy.hiyo.user.databinding.s f;
    private boolean f0;
    private com.yy.hiyo.user.databinding.k g;
    private YYImageView g0;
    private ViewGroup h;
    private CircleImageView h0;
    private YYLinearLayout i;
    private View i0;
    private YYTextView j;
    private ElasticScrollView j0;
    private RecyclerView k;
    private boolean k0;
    private YYLinearLayout l;
    private boolean l0;
    private YYTextView m;
    private boolean m0;
    private YYLinearLayout n;
    private PageMvpContext n0;
    private YYFrameLayout o;
    private int o0;
    private YYTextView p;
    private OnlineStatus p0;
    private LoadingStatusLayout q;
    private OftenPlayLayout q0;
    private View r;
    private MyJoinChannelsContainer r0;
    public UserInfoKS s;
    boolean s0;
    private com.yy.base.event.kvo.helper.a t;
    private boolean t0;
    public BlacklistInfo u;
    private View u0;
    public com.yy.hiyo.user.profile.e v;
    private View v0;
    private List<com.yy.framework.core.ui.dialog.popmenu.a> w;
    private TextView w0;
    private String x;
    private ViewTreeObserver.OnPreDrawListener x0;
    private List<GameHistoryBean> y;
    private com.yy.hiyo.user.base.photo.b y0;
    private List<String> z;
    private com.yy.hiyo.user.base.photo.a z0;

    class a implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ h0 b;

        a(h0 r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            YYLinearLayout r0 = h0.vd(this.b);
            if (this.a == false) goto L5;
            int r1 = 0;
        L6:
            r0.setVisibility(r1);
            return;
        L5:
            r1 = 8;
            goto L6
        }
    }

    class a0 implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ h0 b;

        a0(h0 r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            h0.kd(this.b).lc(this.a);
        }
    }

    class b implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ List b;
        final /* synthetic */ List c;
        final /* synthetic */ h0 d;

        class a implements com.yy.hiyo.user.profile.adapter.b.c {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.user.profile.adapter.b.c
            public void a(View r4, int r5) {
                h0 r0 = this.a.d;
                r0.v.lf(r4, h0.wd(r0), r5, 3);
            }
        }

        b(h0 r1, boolean r2, List r3, List r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == true) goto L10;
            List r0 = this.b;
            if (r0 != null) goto L7;
        L8:
            h0.rd(this.d).setVisibility(8);
            return;
        L7:
            if (r0.isEmpty() == true) goto L8;
        L10:
            List r1 = this.b;
            List r2 = this.c;
            h0.qd(this.d).setVisibility(0);
            h0.rd(this.d).setVisibility(8);
            if (r1 != null) goto L13;
        L20:
            h0.xd(this.d, r2);
            h0.sd(this.d).setVisibility(8);
        L21:
            LinearLayoutManager r3 = new LinearLayoutManager(h0.yd(this.d));
            r3.setOrientation(0);
            h0.qd(this.d).setLayoutManager(r3);
            com.yy.hiyo.user.profile.adapter.b r4 = new com.yy.hiyo.user.profile.adapter.b(r1);
            h0.qd(this.d).setAdapter(r4);
            r4.u(new a(this));
            return;
        L13:
            if (r1.size() <= 7) goto L20;
            h0.sd(this.d).setVisibility(0);
            r1 = r1.subList(0, 7);
            List r5 = r2.subList(0, 7);
            int r6 = 0;
        L16:
            if (r6 >= r5.size()) goto L21;
            if (r6 > 7) goto L21;
            h0.wd(this.d).add((String) r5.get(r6));
            r6 = r6 + 1;
            goto L16
        }
    }

    class b0 implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ h0 b;

        b0(h0 r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        public static /* synthetic */ void a(b0 r0, BaseQuickAdapter r1, View r2, int r3) {
            r0.b(r1, r2, r3);
        }

        private /* synthetic */ void b(BaseQuickAdapter r9, View r10, int r11) {
            k2.f("often_play_click");
            if (h0.od(this.b).size() <= r11) goto L6;
            if (r11 < 0) goto L6;
            GameHistoryBean r12 = (GameHistoryBean) h0.od(this.b).get(r11);
        L7:
            if (r12 != null) goto L9;
            return;
        L9:
            if (this.b.s == null) goto L11;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "game_click").p("other_uid", this.b.s.uid + "").p("gid", r12.gameId));
        L11:
            com.yy.hiyo.game.service.i r13 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
            if (r13 == null) goto L21;
            GameInfo r14 = r13.getGameInfoByGid(r12.gameId);
            if (r14 != null) goto L16;
        L18:
            StringBuilder r15 = new StringBuilder();
            String r7 = "hago://game/jumpGame?scrollTo=true&gameId=";
        L19:
            r15.append(r7);
            r15.append(r12.gameId);
            r15.append(ContainerUtils.FIELD_DELIMITER);
            r15.append("first_ent_type");
            r15.append("=9&");
            r15.append("second_ent_type");
            r15.append("=1&");
            r15.append("third_ent_type");
            r15.append("=1");
            ((com.yy.appbase.service.i0) ServiceManagerProxy.c().U(com.yy.appbase.service.i0.class)).nO(r15.toString());
            goto L21
        L16:
            if (r14.fromSource != GameInfoSource.FLOAT_PLAY) goto L18;
            r15 = new StringBuilder();
            r7 = "hago://float/play?type=1&playId=";
        L21:
            if (this.b.v.getUid() != com.yy.appbase.account.b.n()) goto L23;
            int r16 = 1;
        L24:
            k2.t("often_play_click", r16);
            return;
        L23:
            r16 = 2;
        L6:
            r12 = null;
            goto L7
        }

        @Override // java.lang.Runnable
        public void run() {
            h0.pd(this.b, this.a);
            if (h0.od(this.b) != null) goto L5;
        L12:
            h0.kd(this.b).setVisibility(8);
        L13:
            List<GameHistoryBean> r0 = new ArrayList();
            List r2 = this.a;
            if (r2 == null) goto L20;
            com.yy.hiyo.user.profile.e r1 = this.b.v;
            if (r2.size() <= 4) goto L18;
            List<GameHistoryBean> r3 = h0.od(this.b).subList(0, 4);
        L19:
            r0 = r1.yd(r3);
            goto L20
        L18:
            r3 = this.a;
        L20:
            OftenPlayLayout r4 = h0.kd(this.b);
            if (r0 != null) goto L23;
            r0 = new ArrayList();
        L23:
            r4.jc(r0, this.b.s.uid);
            if (h0.od(this.b) == null) goto L27;
            h0.kd(this.b).setOnItemClickListener(new i0(this));
            return;
        L27:
            return;
        L5:
            if (h0.od(this.b).size() == 0) goto L12;
            h0.kd(this.b).setVisibility(0);
            if (this.b.v.getUid() != com.yy.appbase.account.b.n()) goto L10;
            int r5 = 1;
        L11:
            k2.t("often_play_show", r5);
            goto L13
        L10:
            r5 = 2;
            goto L11
        }
    }

    class c implements Runnable {
        final /* synthetic */ com.yy.base.event.kvo.b a;
        final /* synthetic */ h0 b;

        c(h0 r1, com.yy.base.event.kvo.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            h0.zd(this.b).w0((UserInfoKS) this.a.t());     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            e.printStackTrace();
        }
    }

    class c0 implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ h0 b;

        c0(h0 r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.qf(true);
            if (this.a == false) goto L5;
            h0.qd(this.b).setVisibility(0);
            h0.rd(this.b).setVisibility(8);
            return;
        L5:
            h0.qd(this.b).setVisibility(8);
            h0.rd(this.b).setVisibility(0);
            h0.sd(this.b).setVisibility(8);
        }
    }

    class d implements Runnable {
        final /* synthetic */ com.yy.base.event.kvo.b a;
        final /* synthetic */ h0 b;

        d(h0 r1, com.yy.base.event.kvo.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            UserInfoKS r0 = (UserInfoKS) this.a.t();
            h0.zd(this.b).y0(r0);
        }
    }

    static class d0 {
        private List<Runnable> a;
        private List<Runnable> b;
        private boolean c;
        private boolean d;

        d0() {
        }

        static /* synthetic */ boolean a(d0 r0, boolean r1) {
            r0.d = r1;
            return r1;
        }

        @MainThread
        void b(Runnable r3) {
            if (this.d == false) goto L6;
            return;
        L6:
            if (this.c == false) goto L12;
            if (com.yy.base.utils.xml.a.d() == false) goto L10;
            r3.run();
            return;
        L10:
            com.yy.base.taskexecutor.u.W(r3);
            return;
        L12:
            if (this.b != null) goto L14;
            this.b = new ArrayList(5);
        L14:
            this.b.add(r3);
        }

        @MainThread
        void c(Runnable r3) {
            if (this.d == false) goto L6;
            return;
        L6:
            if (this.c == false) goto L12;
            if (com.yy.base.utils.xml.a.d() == false) goto L10;
            r3.run();
            return;
        L10:
            com.yy.base.taskexecutor.u.W(r3);
            return;
        L12:
            if (this.a != null) goto L14;
            this.a = new ArrayList(5);
        L14:
            this.a.add(r3);
        }

        @MainThread
        void d() {
            List<Runnable> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.isEmpty() == false) goto L7;
            return;
        L7:
            if (this.d == true) goto L16;
            Iterator<Runnable> r1 = this.a.iterator();
        L11:
            if (r1.hasNext() == false) goto L17;
            r1.next().run();
            goto L11
        L17:
            return;
        }

        @MainThread
        void e() {
            List<Runnable> r0 = this.b;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.isEmpty() == false) goto L7;
            return;
        L7:
            if (this.d == true) goto L16;
            Iterator<Runnable> r1 = this.b.iterator();
        L11:
            if (r1.hasNext() == false) goto L17;
            r1.next().run();
            goto L11
        L17:
            return;
        }

        void f() {
            List<Runnable> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.isEmpty() == true) goto L13;
            Iterator<Runnable> r1 = this.b.iterator();
        L9:
            if (r1.hasNext() == false) goto L14;
            com.yy.base.taskexecutor.u.Y(r1.next());
            goto L9
        L14:
            return;
        }

        @MainThread
        public void g(boolean r1) {
            this.c = r1;
        }
    }

    class e implements Runnable {
        final /* synthetic */ com.yy.base.event.kvo.b a;
        final /* synthetic */ h0 b;

        e(h0 r1, com.yy.base.event.kvo.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            h0.zd(this.b).D0((UserInfoKS) this.a.t());     // Catch: Exception -> L4
            h0.zd(this.b).s0((UserInfoKS) this.a.t());     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            e.printStackTrace();
        }
    }

    class f implements Runnable {
        final /* synthetic */ com.yy.base.event.kvo.b a;
        final /* synthetic */ h0 b;

        f(h0 r1, com.yy.base.event.kvo.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            h0.zd(this.b).D0((UserInfoKS) this.a.t());     // Catch: Exception -> L4
            h0.zd(this.b).s0((UserInfoKS) this.a.t());     // Catch: Exception -> L4
            h0.zd(this.b).w0((UserInfoKS) this.a.t());     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            e.printStackTrace();
        }
    }

    class g implements Runnable {
        final /* synthetic */ com.yy.base.event.kvo.b a;
        final /* synthetic */ h0 b;

        g(h0 r1, com.yy.base.event.kvo.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            UserInfoKS r0 = (UserInfoKS) this.a.t();
            h0.zd(this.b).v0(r0, this.b);
        }
    }

    class h implements Runnable {
        final /* synthetic */ h0 a;

        h(h0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            h0.Cd(this.a).e4(false, null);
        }
    }

    class i implements com.yy.location.a {
        final /* synthetic */ h0 a;

        i(h0 r1) {
            this.a = r1;
        }

        @Override // com.yy.location.a
        public void onLocationChanged(com.yy.location.e r1, boolean r2) {
            h0.Dd(this.a, r1);
        }
    }

    class j implements Runnable {
        final /* synthetic */ com.yy.location.e a;
        final /* synthetic */ h0 b;

        j(h0 r1, com.yy.location.e r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            h0.Cd(this.b).e4(true, this.a.a());
        }
    }

    class k implements com.yy.hiyo.user.base.photo.a {
        final /* synthetic */ h0 a;

        k(h0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.user.base.photo.a
        public void a() {
            h0.Mc(this.a).t();
        }

        @Override // com.yy.hiyo.user.base.photo.a
        public void hideLoading() {
            this.a.hideLoading();
        }

        @Override // com.yy.hiyo.user.base.photo.a
        public void onPageScrollStateChanged(int r2) {
            h0.Oc(this.a, r2);
        }

        @Override // com.yy.hiyo.user.base.photo.a
        public void showLoading() {
            this.a.showLoading();
        }
    }

    class l implements com.yy.location.g {
        final /* synthetic */ h0 a;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ l b;

            a(l r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                h0.Cd(this.b.a).e4(true, this.a);
            }
        }

        l(h0 r1) {
            this.a = r1;
        }

        @Override // com.yy.location.g
        public void a(String r8) {
            UserInfoKS r0 = this.a.s;
            if (r0 != null) goto L5;
        L11:
            com.yy.base.logger.m.l("ProfileInfoPageV2", "set location return", new Object[0]);
            return;
        L5:
            if (r0.uid != com.yy.appbase.account.b.n()) goto L11;
            com.yy.base.logger.m.l("ProfileInfoPageV2", "getLocationStrFromLatAndLon: " + r8, new Object[0]);
            if (TextUtils.isEmpty(r8) == true) goto L13;
            com.yy.base.taskexecutor.u.W(new a(this, r8));
            return;
        }
    }

    class m implements Runnable {
        final /* synthetic */ IPInfo a;
        final /* synthetic */ h0 b;

        m(h0 r1, IPInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TextUtils.isEmpty(this.a.city) == true) goto L6;
            h0.Cd(this.b).e4(true, this.a.city);
            return;
        }
    }

    class n extends com.yy.hiyo.proto.callback.k<GetClientIPRes> {
        final /* synthetic */ h0 g;

        class a implements Runnable {
            final /* synthetic */ GetClientIPRes a;
            final /* synthetic */ n b;

            a(n r1, GetClientIPRes r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(this.a.info.city) == true) goto L6;
                h0.Cd(this.b.g).e4(true, this.a.info.city);
                return;
            }
        }

        n(h0 r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((GetClientIPRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((GetClientIPRes) r1, r2, r4);
        }

        public void x(@NonNull GetClientIPRes r1, long r2, String r4) {
            super.w(r1, r2, r4);
            if (com.yy.hiyo.proto.r.u(r2) == false) goto L6;
            com.yy.base.taskexecutor.u.W(new a(this, r1));
            return;
        }
    }

    class o implements com.yy.appbase.service.callback.m {
        final /* synthetic */ h0 a;

        class a implements com.yy.appbase.service.callback.c0 {
            final /* synthetic */ String a;
            final /* synthetic */ o b;

            a(o r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.appbase.service.callback.c0
            public void c(@NotNull String r4, int r5) {
                Intrinsics.g(r4, "imageUrl");
                com.yy.base.featurelog.c.l("onChangeAvatarClick upload onUISuccess path = " + this.a + " imageUrl = " + r4);
                com.yy.base.logger.m.l("NewProfileInfoPageV2", "onChangeAvatarClick upload onUISuccess path = " + this.a + " imageUrl = " + r4, new Object[0]);
                com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.framework.core.a0.A, Long.valueOf(com.yy.appbase.account.b.n())));
                this.b.a.hideLoading();
                ToastUtils.q(this.b.a.getContext(), com.yy.base.utils.x0.k(R.string.upload_success), 0);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20027251").p("event", "click").p("element_id", "10015"));
            }

            @Override // com.yy.appbase.service.callback.b0
            public void k(int r3, @Nullable String r4, @Nullable String r5) {
                com.yy.base.featurelog.c.l("onChangeAvatarClick upload onResponseError response = " + r5);
                com.yy.base.logger.m.l("NewProfileInfoPageV2", "onChangeAvatarClick upload onResponseError response = " + r5, new Object[0]);
                if (r3 == ERet.KRetUinfoAvatarLimit.getValue()) goto L5;
                ToastUtils.q(this.b.a.getContext(), com.yy.base.utils.x0.k(R.string.upload_failed), 0);
            L5:
                this.b.a.hideLoading();
            }

            @Override // com.yy.appbase.service.callback.b0
            public void onError(@Nullable com.hiyo.grace.g r2, @Nullable Exception r3, int r4) {
                com.yy.base.featurelog.c.l("onChangeAvatarClick upload onError = " + r3);
                com.yy.base.logger.m.l("NewProfileInfoPageV2", "onChangeAvatarClick upload onError = " + r3, new Object[0]);
                ToastUtils.q(this.b.a.getContext(), com.yy.base.utils.x0.k(R.string.upload_failed), 0);
                this.b.a.hideLoading();
            }
        }

        o(h0 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.m
        public final void L5(String r5) {
            if (TextUtils.isEmpty(r5) == false) goto L5;
            ToastUtils.q(this.a.getContext(), com.yy.base.utils.x0.k(R.string.upload_failed), 0);
            com.yy.base.featurelog.c.l("onChangeAvatarClick avatar path is null");
            com.yy.base.logger.m.l("NewProfileInfoPageV2", "onChangeAvatarClick avatar path is null", new Object[0]);
            return;
        L5:
            com.yy.base.featurelog.c.l("onChangeAvatarClick path = " + r5);
            com.yy.base.logger.m.l("NewProfileInfoPageV2", "onChangeAvatarClick path = " + r5, new Object[0]);
            this.a.showLoading();
            com.yy.base.featurelog.c.l("onChangeAvatarClick start upload image");
            com.yy.base.logger.m.l("NewProfileInfoPageV2", "onChangeAvatarClick start upload image", new Object[0]);
            ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).updateAvatar(r5, new a(this, r5));
        }

        @Override // com.yy.appbase.service.callback.m
        public /* synthetic */ void j8() {
            com.yy.appbase.service.callback.l.b(this);
        }

        @Override // com.yy.appbase.service.callback.m
        public /* synthetic */ void onBackPress() {
            com.yy.appbase.service.callback.l.a(this);
        }
    }

    class p implements Runnable {
        final /* synthetic */ h0 a;

        p(h0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            h0.Fd(this.a);
            if (h0.Gd(this.a) == null) goto L6;
            h0.Gd(this.a).setVisibility(8);
            return;
        }
    }

    class q implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ h0 b;

        q(h0 r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            h0.Kd(this.b, this.a);
            h0.Ld(this.b).d();
            this.b.v.q8();
        }
    }

    class r implements MyJoinChannelsContainer.a {
        final /* synthetic */ h0 a;

        r(h0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.user.profile.MyJoinChannelsContainer.a
        public void a() {
            com.yy.hiyo.user.profile.e r0 = this.a.v;
            if (r0 == null) goto L10;
            r0.gE();
            if (this.a.v.getUid() != com.yy.appbase.account.b.n()) goto L7;
            int r1 = 1;
        L8:
            k2.t("profile_channel_more_click", r1);
            return;
        L7:
            r1 = 2;
            goto L8
        }

        @Override // com.yy.hiyo.user.profile.MyJoinChannelsContainer.a
        public void d2(@NotNull com.yy.hiyo.user.profile.bean.b r5) {
            if (this.a.v == null) goto L10;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("room_id", r5.a()).p("function_id", "channel_im_group_click").p("discoverd_group_source", DiscoveryChannelParams.From.PROFILE_PAGE.getIndex() + ""));
            this.a.v.d2(r5);
            if (this.a.v.getUid() != com.yy.appbase.account.b.n()) goto L7;
            int r6 = 1;
        L8:
            k2.t("profile_channel_click", r6);
            return;
        L7:
            r6 = 2;
            goto L8
        }

        @Override // com.yy.hiyo.user.profile.MyJoinChannelsContainer.a
        public long getUid() {
            return this.a.v.getUid();
        }
    }

    class s implements com.yy.hiyo.relation.base.follow.view.a {
        final /* synthetic */ h0 a;

        s(h0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(RelationInfo r2) {
            this.a.v.pF(r2);
            return true;
        }
    }

    class t implements Runnable {
        final /* synthetic */ h0 a;

        t(h0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            h0.zd(this.a).r0();
        }
    }

    class u implements Runnable {
        final /* synthetic */ h0 a;

        u(h0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            h0.Mc(this.a).i();
        }
    }

    class v implements ViewTreeObserver.OnPreDrawListener {
        final /* synthetic */ h0 a;

        v(h0 r1) {
            this.a = r1;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            com.yy.hiyo.user.profile.utils.c.a.b();
            ((ViewGroup) this.a.getParent()).getViewTreeObserver().removeOnPreDrawListener(this);     // Catch: Exception -> L5
            return true;
        L5:
            e = move-exception;
            e.printStackTrace();
            return true;
        }
    }

    class w extends com.yy.hiyo.proto.callback.k<GetUserStatusRes> {
        final /* synthetic */ h0 g;

        w(h0 r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull @NotNull Object r1, long r2, String r4) {
            x((GetUserStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull @NotNull AndroidMessage r1, long r2, String r4) {
            x((GetUserStatusRes) r1, r2, r4);
        }

        public void x(@NonNull @NotNull GetUserStatusRes r8, long r9, String r11) {
            super.w(r8, r9, r11);
            StringBuilder r10 = new StringBuilder();
            r10.append("getNewOnlineInfo : ");
            r10.append(r8.toString());
            r10.append(", isParty: ");
            boolean r12 = true;
            if (h0.hd(this.g).getVisibility() != 0) goto L5;
            boolean r13 = true;
        L6:
            r10.append(r13);
            com.yy.base.logger.m.l("ProfileInfoPageV2", r10.toString(), new Object[0]);
            if (r8.users.size() > 0) goto L9;
            return;
        L9:
            if (h0.hd(this.g).getVisibility() == 0) goto L32;
            h0.Bd(this.g).setVisibility(0);
            UserStatus r14 = r8.users.get(0);
            boolean r15 = r14.online.booleanValue();
            com.yy.base.logger.m.l("ProfileInfoPageV2", "getNewOnlineInfo online: " + r14.online, new Object[0]);
            View r2 = h0.Md(this.g);
            if (r15 == false) goto L14;
            r2.setVisibility(0);
        L15:
            TextUtils.isEmpty(r14.dist);
            if (r14.online.booleanValue() == false) goto L18;
        L20:
            r12 = false;
        L21:
            com.yy.base.logger.m.l("ProfileInfoPageV2", "getNewOnlineInfo offline_time: " + r14.offline_at, new Object[0]);
            if (r12 == false) goto L24;
            h0.Md(this.g).setVisibility(8);
            h0.Od(this.g).setVisibility(0);
            h0.Od(this.g).setText(com.yy.hiyo.bbs.base.f.a.d(r14.offline_at));
        L25:
            if (r15 == true) goto L30;
            if (r12 == true) goto L31;
            h0.Bd(this.g).setVisibility(8);
            return;
        L31:
            return;
        L30:
            return;
        L24:
            h0.Od(this.g).setVisibility(8);
            goto L25
        L18:
            if (r14.offline_at.longValue() <= 0) goto L20;
        L14:
            r2.setVisibility(8);
            goto L15
        L32:
            return;
        L5:
            r13 = false;
            goto L6
        }
    }

    class x implements View.OnClickListener {
        final /* synthetic */ h0 a;

        x(h0 r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.v.onBack();
        }
    }

    class y implements AppBarLayout.OnOffsetChangedListener {
        final /* synthetic */ YYImageView a;
        final /* synthetic */ h0 b;

        y(h0 r1, YYImageView r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public void onOffsetChanged(AppBarLayout r9, int r10) {
            if (h0.Pd(this.b) != null) goto L5;
            return;
        L5:
            float r0 = (Math.abs(r10) * 1.0f) / r9.getTotalScrollRange();
            h0.Qd(this.b).setAlpha(r0);
            boolean r11 = true;
            if (r0 <= 0.2d) goto L14;
            h0 r12 = this.b;
            if (r12.s0 == false) goto L24;
            r12.s0 = false;
            this.a.setImageResource(R.drawable.icon_nav_back);
            h0.Sd(this.b).setText(this.b.s.nick);
            h0.Ud(this.b).setImageResource(R.drawable.profilr_tittle_more_black);
            h0.Nc(this.b).setImageDrawable(new com.yy.weight.drawable.a(com.yy.base.utils.x0.e(R.drawable.profile_tittle_icon_share_black)));
            h0.Sc(this.b).i.setImageResource(R.drawable.profile_tittle_icon_setting_black);
            h0.Tc(this.b).setVisibility(0);
            if (StatusBarManager.INSTANCE.isTranslucent() == false) goto L24;
            if (h0.Uc(this.b) == false) goto L24;
            h0.Vc(this.b, false);
            h0 r13 = this.b;
            r13.v.Uq(true, StatusBarManager.COLOR_WHITE, h0.Pd(r13));
        L24:
            if (h0.ad(this.b) == null) goto L31;
            ElasticScrollView r14 = h0.ad(this.b);
            if (r0 == 1.0f) goto L29;
            r11 = false;
        L29:
            r14.setScrollerBottom(r11);
            return;
        L31:
            return;
        L14:
            h0 r2 = this.b;
            if (r2.s0 == true) goto L24;
            r2.s0 = true;
            this.a.setImageResource(R.drawable.icon_profile_back);
            h0.Yc(this.b).setTitle("");
            h0.Sd(this.b).setText("");
            h0.Tc(this.b).setVisibility(8);
            h0.Ud(this.b).setImageResource(R.drawable.profilr_tittle_more_white);
            h0.Nc(this.b).setImageDrawable(new com.yy.weight.drawable.a(com.yy.base.utils.x0.e(R.drawable.profile_tittle_icon_share_white)));
            h0.Sc(this.b).i.setImageResource(R.drawable.profile_tittle_icon_setting_white);
            if (r10 == 0) goto L24;
            if (StatusBarManager.INSTANCE.isTranslucent() == false) goto L24;
            if (h0.Uc(this.b) == true) goto L24;
            h0.Vc(this.b, true);
            h0 r15 = this.b;
            r15.v.Uq(false, 0, h0.Pd(r15));
            goto L24
        }
    }

    class z implements ViewPager.OnPageChangeListener {
        final /* synthetic */ h0 a;

        z(h0 r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r6) {
            if (r6 != 0) goto L4;
            k2.c("label_enter_show", this.a.v.getUid() + "");
        L4:
            h0 r0 = this.a;
            h0.dd(r0, h0.bd(r0));
            h0.ed(this.a, r6);
            h0.cd(this.a, r6);
            boolean r1 = true;
            if (r6 == 1) goto L7;
        L9:
            r1 = false;
        L10:
            h0.id(this.a, r1);
            return;
        L7:
            if (this.a.v.getUid() != com.yy.appbase.account.b.n()) goto L9;
            h0.gd(this.a);
            goto L10
        }
    }

    static {
        D0 = new int[]{20, 19, 21, 20, 21, 22, 23, 23, 23, 24, 23, 22};
    }

    public h0(Context r3, com.yy.hiyo.user.profile.e r4, DefaultWindow r5) {
        super(r3);
        this.b = true;
        this.t = new com.yy.base.event.kvo.helper.a(this);
        this.x = "";
        this.z = new ArrayList();
        this.D = new ArrayList(2);
        this.c0 = false;
        this.d0 = -1;
        this.f0 = false;
        this.k0 = false;
        this.l0 = false;
        this.m0 = false;
        this.o0 = 0;
        this.s0 = false;
        this.t0 = false;
        this.z0 = new k(this);
        this.A0 = new i(this);
        this.B0 = new com.yy.hiyo.user.profile.d0(this);
        this.c = r3;
        this.d = r5;
        this.v = r4;
        this.P = new d0();
        this.n0 = PageMvpContext.f(this);
        be();
        this.x0 = new v(this);
        ((ViewGroup) getParent()).getViewTreeObserver().addOnPreDrawListener(this.x0);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    public static /* synthetic */ void Ac(View r0) {
        Pe(r0);
    }

    private void Ae() {
        Context r0 = this.c;
        if ((r0 instanceof AppCompatActivity) == false) goto L5;
        ((AppCompatActivity) r0).setSupportActionBar(this.K);
    L5:
        YYImageView r1 = (YYImageView) findViewById(R.id.iv_back);
        this.l0 = true;
        ie();
        this.v.Uq(false, 0, this.K);
        this.f997J.setContentScrimColor(com.yy.base.utils.x0.b(R.color.white));
        r1.setOnClickListener(new x(this));
        this.L.addOnOffsetChangedListener(new y(this, r1));
    }

    public static /* synthetic */ void Bc(h0 r0) {
        r0.Se();
    }

    static /* synthetic */ View Bd(h0 r0) {
        return r0.u0;
    }

    private /* synthetic */ void Be() {
        this.T.setRefreshAnimator(this.V);
    }

    public static /* synthetic */ void Cc(h0 r0, com.yy.hiyo.user.profile.bbs.d r1) {
        r0.Ke(r1);
    }

    static /* synthetic */ ProfileNewHeader Cd(h0 r0) {
        return r0.U;
    }

    static /* synthetic */ void Dd(h0 r0, com.yy.location.e r1) {
        r0.de(r1);
    }

    private /* synthetic */ void De() {
        if (this.C.getCurrentItem() != 0) goto L6;
        this.v.BM();
        this.C.postDelayed(new u(this), 500);
        return;
    L6:
        if (this.C.getCurrentItem() != 1) goto L9;
        getBbsHolderView().setRefresh(this.V);
        return;
    L9:
        if (this.C.getCurrentItem() != 2) goto L14;
        getMusicWindow().setRefresh(this.V);
        return;
    }

    public static /* synthetic */ void Ec(h0 r0) {
        r0.De();
    }

    private /* synthetic */ void Ee(RelationInfo r4, Relation r5) {
        if (this.O.getMIsNewUi() == true) goto L12;
        if (r4.isFollow() == false) goto L7;
        sf(3, 1);
        return;
    L7:
        if (r5 != r4.getRelation()) goto L9;
        setFollowParams(3.0f);
        return;
    L9:
        sf(1, 3);
        return;
    L12:
        if (r4.isFollow() == false) goto L14;
        YYFrameLayout r6 = this.o;
        int r7 = R.drawable.shape_bg_profile_follow_base;
    L15:
        r6.setBackgroundResource(r7);
        return;
    L14:
        r6 = this.o;
        r7 = R.drawable.profile_selector_bg_chat_new;
        goto L15
    }

    private void Ef() {
        bf(this.p0);
    }

    public static /* synthetic */ void Fc(h0 r0) {
        r0.Be();
    }

    static /* synthetic */ void Fd(h0 r0) {
        r0.ue();
    }

    private /* synthetic */ void Fe(boolean r1, View r2, int r3, ViewGroup r4) {
        xe(r2);
        com.yy.base.taskexecutor.u.X(new q(this, r1), 250);
    }

    static /* synthetic */ YYLinearLayout Gd(h0 r0) {
        return r0.n;
    }

    public static /* synthetic */ Unit Ic(h0 r0, GetUserCpCountRes r1) {
        return r0.Ye(r1);
    }

    private /* synthetic */ void Ie(int r4) {
        if (r4 != 0) goto L4;
        k2.c("label_enter_click", this.v.getUid() + "");
    L4:
        gf(r4);
    }

    public static /* synthetic */ void Jc(h0 r0) {
        r0.Ue();
    }

    private /* synthetic */ void Je(com.yy.hiyo.bbs.base.bean.d r8) {
        if (r8 != null) goto L6;
        setHasQualityComment(false);
        return;
    L6:
        long r1 = r8.a();
        com.yy.base.logger.m.l("ProfileInfoPageV2", "quality comment count: %s", new Object[]{Long.valueOf(r1)});
        if (r1 > 0) goto L9;
        setHasQualityComment(false);
        setPostTotalCount(r8.c());
        return;
    L9:
        setHasQualityComment(true);
        getBbsHolderView().O(r8);
    }

    public static /* synthetic */ void Kc(h0 r0, boolean r1, View r2, int r3, ViewGroup r4) {
        r0.Fe(r1, r2, r3, r4);
    }

    static /* synthetic */ void Kd(h0 r0, boolean r1) {
        r0.ze(r1);
    }

    private /* synthetic */ void Ke(com.yy.hiyo.user.profile.bbs.d r4) {
        if (r4 == null) goto L5;
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.framework.core.a0.S, Boolean.valueOf(!r4.a().isEmpty())));
        setPostTotalCount(r4.b().c());
        return;
    }

    static /* synthetic */ d0 Ld(h0 r0) {
        return r0.P;
    }

    private /* synthetic */ void Le(com.yy.hiyo.user.profile.bbs.d r3) {
        if (r3 == null) goto L5;
        setPostTotalCount(r3.b().c());
        return;
    }

    static /* synthetic */ com.yy.hiyo.user.profile.widget.j Mc(h0 r0) {
        return r0.V;
    }

    static /* synthetic */ View Md(h0 r0) {
        return r0.v0;
    }

    static /* synthetic */ YYImageView Nc(h0 r0) {
        return r0.a0;
    }

    static /* synthetic */ int Oc(h0 r0, int r1) {
        r0.o0 = r1;
        return r1;
    }

    static /* synthetic */ TextView Od(h0 r0) {
        return r0.w0;
    }

    private /* synthetic */ void Oe(Boolean r4) {
        if (r4.booleanValue() == true) goto L5;
        return;
    L5:
        if (this.D.size() >= 3) goto L9;
        this.D.add(new com.yy.hiyo.user.profile.bean.g(getMusicWindow(), com.yy.base.utils.x0.k(R.string.title_music)));
        this.F.b(this.D);
        this.C.g();
        return;
    }

    static /* synthetic */ Toolbar Pd(h0 r0) {
        return r0.K;
    }

    private static /* synthetic */ void Pe(View r2) {
        Message r3 = Message.obtain();
        r3.what = com.yy.appbase.a.v;
        r3.arg1 = 10;
        r3.arg2 = -1;
        com.yy.framework.core.v.r().v(r3);
        com.yy.hiyo.bbs.base.a.a.t("3", "");
    }

    static /* synthetic */ View Qd(h0 r0) {
        return r0.i0;
    }

    private /* synthetic */ void Re(ValueAnimator r1) {
        setFollowParams(((Float) r1.getAnimatedValue()).floatValue());
    }

    static /* synthetic */ com.yy.hiyo.user.databinding.k Sc(h0 r0) {
        return r0.g;
    }

    static /* synthetic */ YYTextView Sd(h0 r0) {
        return r0.M;
    }

    private /* synthetic */ void Se() {
        this.v.Uj();
    }

    static /* synthetic */ CircleImageView Tc(h0 r0) {
        return r0.h0;
    }

    private /* synthetic */ void Te() {
        this.v.VA();
    }

    static /* synthetic */ boolean Uc(h0 r0) {
        return r0.l0;
    }

    static /* synthetic */ YYImageView Ud(h0 r0) {
        return r0.W;
    }

    private /* synthetic */ void Ue() {
        this.v.p();
    }

    static /* synthetic */ boolean Vc(h0 r0, boolean r1) {
        r0.l0 = r1;
        return r1;
    }

    private void Vd(View r10) {
        if (this.s != null) goto L5;
        return;
    L5:
        int r4 = 2;
        boolean r5 = true;
        if (this.v.getUid() != com.yy.appbase.account.b.n()) goto L8;
        int r0 = 1;
    L10:
        if (this.f0 == true) goto L13;
        r4 = 1;
    L13:
        k2.u("avatar_click", r0, r4);
        boolean r1 = com.yy.appbase.extensions.f.a(this.s);
        String r2 = "1";
        if (this.f0 == false) goto L23;
        this.v.OF();
        com.yy.hiyo.user.profile.e r11 = this.v;
        if (r11 == null) goto L47;
        long r3 = r11.getUid();
        if (r1 == true) goto L21;
        r2 = "2";
    L21:
        k2.a(r3, r2);
        return;
    L47:
        return;
    L23:
        k2.b("personal_head_click");
        if (this.s.uid == com.yy.appbase.account.b.n()) goto L27;
        r5 = false;
    L27:
        if (r1 == false) goto L39;
        if (TextUtils.isEmpty(this.s.shot3d) == true) goto L31;
        String r12 = this.s.shot3d;
    L32:
        if (r12 != null) goto L34;
        r12 = "";
    L34:
        com.yy.appbase.dress.a r6 = new com.yy.appbase.dress.a(r12, r5, this.s.uid);
        Message r13 = Message.obtain();
        r13.what = com.yy.framework.core.d.OPEN_DRESS_PREVIEW_WINDOW;
        r13.obj = r6;
        com.yy.framework.core.v.r().v(r13);
        com.yy.hiyo.user.profile.e r14 = this.v;
        if (r14 == null) goto L48;
        k2.a(r14.getUid(), "1");
        return;
    L48:
        return;
    L31:
        r12 = this.s.scene;
        goto L32
    L39:
        if (this.s.avatar.contains("guest") == false) goto L43;
        if (r5 == false) goto L43;
        hf();
        return;
    L43:
        ArrayList r7 = new ArrayList();
        r7.add(this.s.avatar);
        com.yy.hiyo.user.profile.e r8 = this.v;
        if (r8 == null) goto L49;
        r8.lf(r10, r7, 0, 5);
        return;
    L49:
        return;
    L8:
        r0 = 2;
        goto L10
    }

    private /* synthetic */ void Ve() {
        this.v.O0();
    }

    private /* synthetic */ void Xe(String r5) {
        PersonalMessage r0 = this.T;
        long r1 = this.v.getUid();
        UserInfoKS r3 = this.s;
        if (r3 == null) goto L5;
        int r4 = r3.sex;
    L6:
        r0.f0(r1, r4, r5);
        return;
    L5:
        r4 = 0;
        goto L6
    }

    static /* synthetic */ CollapsingToolbarLayout Yc(h0 r0) {
        return r0.f997J;
    }

    private /* synthetic */ Unit Ye(GetUserCpCountRes r3) {
        TextView r0 = (TextView) this.U.findViewById(R.id.tvCpCount);
        if (r0 == null) goto L7;
        com.yy.weight.extensions.k.H(r0);
        r0.setText(String.valueOf(r3.cp_count));
        return null;
    L7:
        return null;
    }

    private void Zd() {
        if (com.yy.appbase.permission.helper.e.v((FragmentActivity) getContext()) == false) goto L5;
        getLocation();
        return;
    L5:
        com.yy.base.taskexecutor.u.W(new h(this));
    }

    private /* synthetic */ void Ze(UserInfoKS r2) {
        this.T.y0(r2);
        this.T.v0(r2, this);
    }

    static /* synthetic */ ElasticScrollView ad(h0 r0) {
        return r0.j0;
    }

    private void af() {
        ViewStub r0 = (ViewStub) findViewById(R.id.profile_post_stub);
        if (r0 == null) goto L6;
        View r1 = r0.inflate();
        this.r = r1;
        r1.setOnClickListener(new com.yy.hiyo.user.profile.x());
        return;
    }

    static /* synthetic */ int bd(h0 r0) {
        return r0.d0;
    }

    private void be() {
        this.f = com.yy.hiyo.user.databinding.s.c(LayoutInflater.from(this.c), this, true);
        ee();
        Ae();
        se();
        ViewGroup.LayoutParams r0 = this.h.getLayoutParams();
        r0.height = getDefaultBgHeight();
        this.h.setLayoutParams(r0);
        oe();
        if (this.v.getUid() != com.yy.appbase.account.b.n()) goto L8;
        YYLinearLayout r1 = this.n;
        if (r1 == null) goto L7;
        r1.setVisibility(8);
    L7:
        this.W.setVisibility(8);
        this.a0.setVisibility(0);
        this.g.i.setVisibility(0);
    L9:
        this.W.setOnClickListener(this);
        we();
        return;
    L8:
        ue();
        this.n.setVisibility(0);
        this.W.setVisibility(0);
        this.a0.setVisibility(8);
        this.g.i.setVisibility(8);
        goto L9
    }

    static /* synthetic */ int cd(h0 r0, int r1) {
        r0.d0 = r1;
        return r1;
    }

    private void cf() {
        Bundle r0 = new Bundle();
        r0.putBoolean("profile_home_town", true);
        com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.f, -1, -1, r0);
    }

    static /* synthetic */ void dd(h0 r0, int r1) {
        r0.ef(r1);
    }

    private void de(@Nullable com.yy.location.e r7) {
        if (r7 != null) goto L6;
        com.yy.base.logger.m.d("ProfileInfoPageV2", "doUpdateLocation locationInfo is null", new Object[0]);
        return;
    L6:
        com.yy.base.logger.m.l("ProfileInfoPageV2", "doUpdateLocation: " + r7.f() + " " + r7.e() + " " + r7.a(), new Object[0]);
        if (TextUtils.isEmpty(r7.a()) == true) goto L10;
        com.yy.base.taskexecutor.u.W(new j(this, r7));
        return;
    L10:
        if (r7.f() != 0.0d) goto L12;
        return;
    L12:
        if (r7.e() == 0.0d) goto L17;
        com.yy.location.f.c(com.yy.appbase.account.b.n(), r7.f() + "_" + r7.e(), new l(this));
        return;
    }

    private void df() {
        k2.c("profile_pg_enter_click", com.yy.appbase.account.b.n() + "");
        Bundle r0 = new Bundle();
        r0.putBoolean("profile", false);
        r0.putBoolean("profile_bio", true);
        com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.f, -1, -1, r0);
    }

    static /* synthetic */ void ed(h0 r0, int r1) {
        r0.ff(r1);
    }

    private void ee() {
        com.yy.hiyo.user.databinding.k r0 = this.f.c;
        this.g = r0;
        this.W = r0.f;
        com.yy.hiyo.user.base.photo.c r1 = (com.yy.hiyo.user.base.photo.c) ServiceManagerProxy.c().U(com.yy.hiyo.user.base.photo.c.class);
        if (r1 == null) goto L5;
        com.yy.hiyo.user.base.photo.b r2 = r1.vp(this.v.getUid(), this.d);
        this.y0 = r2;
        this.h = (ViewGroup) r2.f(this.g.l, this.z0);
        this.y0.b();
        this.h.setVisibility(0);
    L5:
        this.q = this.f.g;
        ProfileNewHeader r3 = this.g.h;
        this.U = r3;
        YYSvgaImageView r4 = r3.getProfileAvatar().getMaskSvgaImg();
        this.A = r4;
        r4.setVisibility(8);
        YYLinearLayout r5 = (YYLinearLayout) this.U.findViewById(R.id.inRoomLayout);
        this.B = r5;
        r5.setOnClickListener(this);
        this.u0 = this.U.findViewById(R.id.newOnlineLayout);
        this.v0 = this.U.findViewById(R.id.new_online_online);
        this.w0 = (TextView) this.U.findViewById(R.id.new_online_time);
        com.yy.hiyo.user.databinding.k r6 = this.g;
        this.f997J = r6.b;
        com.yy.hiyo.user.databinding.s r7 = this.f;
        this.L = r7.b;
        this.K = r6.o;
        this.C = r7.h;
        this.E = r7.i;
        this.M = r6.q;
        this.N = r6.p;
        YYImageView r8 = r6.d;
        this.a0 = r8;
        this.i0 = r6.r;
        r8.setOnClickListener(this);
        this.g.i.setOnClickListener(this);
        com.yy.hiyo.user.databinding.s r9 = this.f;
        this.e0 = r9.f;
        this.g0 = r9.d;
        this.h0 = this.g.m;
        this.U.findViewById(R.id.followerLayout).setOnClickListener(this);
        this.U.findViewById(R.id.followingLayout).setOnClickListener(this);
        this.U.findViewById(R.id.friendLayout).setOnClickListener(this);
        this.U.findViewById(R.id.cpLayout).setOnClickListener(this);
    }

    private void ef(int r2) {
        if (r2 >= 0) goto L4;
        return;
    L4:
        if (r2 < this.D.size()) goto L7;
        return;
    L7:
        if (this.c0 == true) goto L9;
        return;
    L9:
        com.yy.hiyo.user.profile.bean.g r3 = this.D.get(r2);
        if ((r3.b() instanceof com.yy.hiyo.user.profile.bean.e) == false) goto L14;
        ((com.yy.hiyo.user.profile.bean.e) r3.b()).p0();
        return;
    }

    private void ff(int r7) {
        if (r7 >= 0) goto L4;
        return;
    L4:
        if (r7 < this.D.size()) goto L7;
        return;
    L7:
        if (this.c0 == true) goto L9;
        return;
    L9:
        com.yy.hiyo.user.profile.bean.g r8 = this.D.get(r7);
        if (r8.a() != com.yy.base.utils.x0.k(R.string.profile_info_tab_about_me)) goto L13;
        this.v.Eu();
    L13:
        if ((r8.b() instanceof com.yy.hiyo.user.profile.bean.e) == false) goto L15;
        ((com.yy.hiyo.user.profile.bean.e) r8.b()).onPageShown();
    L15:
        int r2 = 1;
        if (r8.b() != this.G) goto L24;
        if (this.v.getUid() == com.yy.appbase.account.b.n()) goto L21;
        r2 = 2;
    L21:
        String r9 = "about_show";
    L22:
        k2.t(r9, r2);
        return;
    L24:
        if (r8.b() == this.H) goto L26;
        return;
    L26:
        if (this.v.getUid() == com.yy.appbase.account.b.n()) goto L29;
        r2 = 2;
    L29:
        r9 = "post_show";
        goto L22
    }

    public static /* synthetic */ void gc(h0 r0, RelationInfo r1, Relation r2) {
        r0.Ee(r1, r2);
    }

    static /* synthetic */ void gd(h0 r0) {
        r0.af();
    }

    public static int ge(String r3) {
        Date r0 = com.yy.base.utils.m.g(r3, "yyyy-MM-dd");     // Catch: Exception -> L9
        if (r0 != null) goto L5;
        r0 = com.yy.base.utils.m.g(r3, "yyyy - MM - dd");     // Catch: Exception -> L9
    L5:
        Calendar r4 = Calendar.getInstance();     // Catch: Exception -> L9
        r4.setTime(r0);     // Catch: Exception -> L9
        int r1 = r4.get(2);     // Catch: Exception -> L9
        int r2 = r1 + 1;     // Catch: Exception -> L9
        if (r4.get(5) < D0[r1]) goto L8;
        return r2;
    L8:
        return r2 - 1;
    L9:
        e = move-exception;
        e.printStackTrace();
        return 0;
    }

    private int getDefaultBgHeight() {
        return (com.yy.base.utils.a1.f().m() * 250) / 360;
    }

    private void getLocation() {
        com.yy.location.d.c(this.A0);
        de(com.yy.location.d.f(true));
        getLocationFromIp();
    }

    private void getLocationFromIp() {
        IPInfo r1 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).m9();
        if (r1 == null) goto L5;
        com.yy.base.logger.m.l("ProfileInfoPageV2", "getLocationFromIp: " + r1.latwgs + " " + r1.lngwgs + " " + r1.city, new Object[0]);
        com.yy.base.taskexecutor.u.W(new m(this, r1));
        return;
    L5:
        com.yy.base.logger.m.l("ProfileInfoPageV2", "getLocationFromIp: cache ipinfo is null", new Object[0]);
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).Lk(new n(this));
    }

    private ProfileMusicWindow getMusicWindow() {
        if (this.I != null) goto L6;
        this.I = new ProfileMusicWindow(this.c, this.v.Vi());
    L6:
        return this.I;
    }

    private void getNewOnlineInfo() {
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).RE(this.s.uid, new w(this));
    }

    private void gf(int r7) {
        if (r7 >= 0) goto L4;
        return;
    L4:
        if (r7 >= this.D.size()) goto L24;
        com.yy.hiyo.user.profile.bean.g r8 = this.D.get(r7);
        int r2 = 1;
        if (r8.b() != this.G) goto L15;
        if (this.v.getUid() == com.yy.appbase.account.b.n()) goto L12;
        r2 = 2;
    L12:
        String r9 = "about_click";
    L13:
        k2.t(r9, r2);
        return;
    L15:
        if (r8.b() == this.H) goto L17;
        return;
    L17:
        if (this.v.getUid() == com.yy.appbase.account.b.n()) goto L20;
        r2 = 2;
    L20:
        r9 = "post_tab_click";
        goto L13
    }

    public static /* synthetic */ void hc(h0 r0) {
        r0.Te();
    }

    static /* synthetic */ YYLinearLayout hd(h0 r0) {
        return r0.B;
    }

    private void he(int r7) {
        if (com.yy.appbase.account.b.n() == this.s.uid) goto L7;
        int r8 = 2;
    L5:
        k2.t("relationship_click", r8);
        return;
    L7:
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putInt("tab_type", r7);
        r0.obj = r1;
        r0.what = com.yy.hiyo.im.m.h;
        com.yy.framework.core.v.r().v(r0);
        r8 = 1;
        goto L5
    }

    static /* synthetic */ void id(h0 r0, boolean r1) {
        r0.setPostBbsViewShow(r1);
    }

    private void ie() {
        StatusBarManager r0 = StatusBarManager.INSTANCE;
        r0.offsetView((Activity) getContext(), findViewById(R.id.llyt_spots_container));
        r0.offsetView((Activity) getContext(), findViewById(R.id.viewBg));
        CoordinatorLayout.d r1 = (CoordinatorLayout.d) this.g0.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) r1).topMargin = com.yy.base.utils.w0.d(83.0f);
    }

    public static /* synthetic */ void jc(h0 r0, com.yy.hiyo.user.profile.bbs.d r1) {
        r0.Le(r1);
    }

    static /* synthetic */ OftenPlayLayout kd(h0 r0) {
        return r0.q0;
    }

    public static /* synthetic */ void lc(h0 r0, int r1) {
        r0.Ie(r1);
    }

    private void lf() {
        com.yy.framework.core.g0 r0 = this.S;
        if (r0 == null) goto L6;
        r0.b();
        this.S = null;
        return;
    }

    public static /* synthetic */ void mc(h0 r0, com.yy.hiyo.bbs.base.bean.d r1) {
        r0.Je(r1);
    }

    private void mf() {
        if (this.v.getUid() != com.yy.appbase.account.b.n()) goto L5;
        int r1 = 1;
    L6:
        k2.t("relationship_show", r1);
        if (((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).Iq().isOverAge() == true) goto L9;
        this.U.findViewById(R.id.cpLayout).setVisibility(8);
        return;
    L9:
        if (this.v.getUid() != com.yy.appbase.account.b.n()) goto L11;
        this.t.d(((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).Iq());
        return;
    L11:
        ((net.ihago.money.api.couples.a) com.yy.hiyo.proto.p0.a(net.ihago.money.api.couples.a.class)).d(new GetUserCpCountReq.Builder().req_uid(Long.valueOf(this.s.uid)).build()).a().a(new f0(this));
        return;
    L5:
        r1 = 2;
        goto L6
    }

    static /* synthetic */ List od(h0 r0) {
        return r0.y;
    }

    private void oe() {
        if (this.V != null) goto L5;
        this.V = new com.yy.hiyo.user.profile.widget.j(this.L, this.g0, getContext(), this.h);
    L5:
        this.P.c(new com.yy.hiyo.user.profile.q(this));
        this.V.s(new com.yy.hiyo.user.profile.r(this));
    }

    public static /* synthetic */ void pc(h0 r0, ValueAnimator r1) {
        r0.Re(r1);
    }

    static /* synthetic */ List pd(h0 r0, List r1) {
        r0.y = r1;
        return r1;
    }

    private void pe() {
        com.yy.hiyo.user.base.photo.b r0 = this.y0;
        if (r0 == null) goto L6;
        r0.d();
        return;
    }

    public static /* synthetic */ void qc(h0 r0, UserInfoKS r1) {
        r0.Ze(r1);
    }

    static /* synthetic */ RecyclerView qd(h0 r0) {
        return r0.k;
    }

    static /* synthetic */ YYLinearLayout rd(h0 r0) {
        return r0.l;
    }

    private void re() {
        this.o.setVisibility(8);
        LinearLayout.LayoutParams r0 = (LinearLayout.LayoutParams) this.O.getLayoutParams();
        if (r0 == null) goto L6;
        r0.leftMargin = 0;
        return;
    }

    static /* synthetic */ YYTextView sd(h0 r0) {
        return r0.j;
    }

    private void se() {
        this.f997J.setContentScrimColor(com.yy.base.utils.x0.b(R.color.white));
        this.f997J.setExpandedTitleTextAppearance(R.style.toolbar_expand_text_style);
        this.f997J.setCollapsedTitleTextAppearance(R.style.toolbar_text_style);
        this.f997J.setExpandedTitleMargin(com.yy.base.utils.a1.f().b(15), 0, 0, com.yy.base.utils.a1.f().b(83));
        if (com.yy.base.utils.e0.i() == false) goto L6;
        this.f997J.setCollapsedTitleGravity(8388613);
        this.f997J.setExpandedTitleGravity(8388693);
        return;
    }

    private void setFollowParams(float r2) {
        LinearLayout.LayoutParams r0 = this.R;
        r0.weight = r2;
        this.O.setLayoutParams(r0);
    }

    private void setPostBbsViewShow(boolean r2) {
        View r0 = this.r;
        if (r0 == null) goto L9;
        if (r2 == false) goto L6;
        int r3 = 0;
    L7:
        r0.setVisibility(r3);
        return;
    L6:
        r3 = 8;
        goto L7
    }

    private void sf(int r3, int r4) {
        ValueAnimator r0 = this.Q;
        if (r0 == null) goto L5;
        r0.end();
    L5:
        ValueAnimator r5 = com.yy.base.ani.h.ofFloat(new float[]{r3, r4});
        this.Q = r5;
        r5.addUpdateListener(this.B0);
        this.Q.setDuration(100);
        com.yy.base.ani.a.c(this.Q, this, "NewProfileInfoPageV2");
        this.Q.start();
    }

    private void tf(boolean r4) {
        View r0 = LayoutInflater.from(this.c).inflate(R.layout.layout_new_profile_info_v2, null);
        this.G = r0;
        xe(r0);
        ze(r4);
        this.P.d();
    }

    public static /* synthetic */ void uc(h0 r0, Boolean r1) {
        r0.Oe(r1);
    }

    private void ue() {
        if (this.n != null) goto L16;
        ViewStub r0 = (ViewStub) findViewById(R.id.stubGuestBottom);
        if (r0 == null) goto L7;
        this.n = (YYLinearLayout) r0.inflate();
    L7:
        this.p = (YYTextView) findViewById(R.id.tv_chat);
        this.o = (YYFrameLayout) findViewById(R.id.fl_chat);
        FollowView r1 = (FollowView) findViewById(R.id.follow_view);
        this.O = r1;
        if (r1.getMIsNewUi() == false) goto L10;
        findViewById(R.id.ll_new).setVisibility(0);
        findViewById(R.id.ll_old).setVisibility(8);
        FollowView r2 = (FollowView) findViewById(R.id.follow_view_new);
        this.O = r2;
        r2.setWidthMathParent(true);
        this.O.setMFollowBackString(this.c.getString(R.string.follow_back));
        this.o = (YYFrameLayout) findViewById(R.id.fl_chat_new);
        YYTextView r3 = (YYTextView) findViewById(R.id.tv_chat_new);
        this.p = r3;
        r3.setTypeface(Typeface.DEFAULT_BOLD);
    L10:
        this.O.setClickInterceptor(new s(this));
        this.R = (LinearLayout.LayoutParams) this.O.getLayoutParams();
        this.O.setFollowStatusListener(new e0(this));
        this.o.setOnClickListener(this);
        if (this.O.getMIsNewUi() == true) goto L13;
        YYTextView r4 = this.p;
        FontUtils.FontType r5 = FontUtils.FontType.WenYueXinQingNianTi;
    L14:
        r4.setTypeface(FontUtils.b(r5));
        goto L16
    L13:
        r4 = this.p;
        r5 = FontUtils.FontType.ROBOTO_BOLD;
    L16:
        if (this.n == null) goto L19;
        this.b0 = new com.yy.hiyo.user.profile.widget.e(this.e0, getContext());
        return;
    }

    static /* synthetic */ YYLinearLayout vd(h0 r0) {
        return r0.i;
    }

    public static /* synthetic */ void wc(h0 r0) {
        r0.Ve();
    }

    static /* synthetic */ List wd(h0 r0) {
        return r0.z;
    }

    private void we() {
        final boolean r1 = ((com.yy.hiyo.user.profile.bbs.c) ServiceManagerProxy.c().U(com.yy.hiyo.user.profile.bbs.c.class)).No(this.v.getUid());
        this.k0 = true;
        com.yy.base.logger.m.l("ProfileInfoPageV2", "initProfileView begin", new Object[0]);     // Catch: Exception -> L5
        lf();     // Catch: Exception -> L5
        com.yy.framework.core.g0 r3 = new com.yy.framework.core.g0(this.c);     // Catch: Exception -> L5
        this.S = r3;     // Catch: Exception -> L5
        r3.a(R.layout.layout_new_profile_info_v2, null, new g0(this, r1));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.c("ProfileInfoPageV2", "Async Inflate error", e, new Object[0]);
        lf();
        tf(r1);
    }

    public static /* synthetic */ void xc(h0 r0, String r1) {
        r0.Xe(r1);
    }

    static /* synthetic */ List xd(h0 r0, List r1) {
        r0.z = r1;
        return r1;
    }

    private void xe(View r4) {
        this.G = r4;
        this.i = (YYLinearLayout) r4.findViewById(R.id.llyt_instagram);
        this.j = (YYTextView) this.G.findViewById(R.id.tv_ins_more);
        this.k = (RecyclerView) this.G.findViewById(R.id.ins_recycler_view);
        this.l = (YYLinearLayout) this.G.findViewById(R.id.llyt_ins_status);
        this.m = (YYTextView) this.G.findViewById(R.id.tv_ins_status);
        this.q0 = (OftenPlayLayout) this.G.findViewById(R.id.oftenPlayLayout);
        if (com.yy.base.env.a.e() == false) goto L5;
        this.q0.setVisibility(8);
    L5:
        this.q0.setMoreClick(this);
        this.j.setOnClickListener(this);
        this.m.setOnClickListener(this);
        PersonalMessage r5 = (PersonalMessage) this.G.findViewById(R.id.personalMessage);
        this.T = r5;
        r5.N0(this.v.getUid());
        this.j0 = (ElasticScrollView) this.G.findViewById(R.id.scrollView);
        this.P.g(true);
        this.P.e();
        this.T.K0(this.s.sign, this.v.getUid(), this);
        MyJoinChannelsContainer r6 = (MyJoinChannelsContainer) this.G.findViewById(R.id.channel_container);
        this.r0 = r6;
        r6.setChannelViewContainerCallback(new r(this));
        ModelData r7 = this.C0;
        if (r7 == null) goto L8;
        Wd(r7);
    L8:
        ((GiftWallModuleView) this.G.findViewById(R.id.giftWallView)).setUid(this.v.getUid());
        ((MedalModuleView) this.G.findViewById(R.id.medalModuleView)).setUid(this.v.getUid());
        if (com.yy.base.env.a.e() == true) goto L11;
        ((InfluenceModuleView) this.G.findViewById(R.id.influenceModuleView)).setUid(this.v.getUid());
    L11:
        ((FamilyModuleView) this.G.findViewById(R.id.familyModuleView)).setUid(this.v.getUid());
    }

    static /* synthetic */ Context yd(h0 r0) {
        return r0.c;
    }

    static /* synthetic */ PersonalMessage zd(h0 r0) {
        return r0.T;
    }

    private void ze(boolean r8) {
        this.D.add(new com.yy.hiyo.user.profile.bean.g(this.G, com.yy.base.utils.x0.k(R.string.profile_info_tab_about_me)));
        this.D.add(new com.yy.hiyo.user.profile.bean.g(getBbsHolderView(), getPostTabText()));
        if (getBbsHolderView().getPersonMusic() != null) goto L5;
    L6:
        if (r8 == false) goto L8;
    L7:
        this.D.add(new com.yy.hiyo.user.profile.bean.g(getMusicWindow(), com.yy.base.utils.x0.k(R.string.title_music)));
    L8:
        com.yy.hiyo.user.profile.adapter.c r9 = new com.yy.hiyo.user.profile.adapter.c(this.D);
        this.F = r9;
        this.E.setAdapter(r9);
        this.C.setViewPager(this.E);
        this.E.addOnPageChangeListener(new z(this));
        boolean r10 = ((com.yy.hiyo.user.profile.bbs.c) ServiceManagerProxy.c().U(com.yy.hiyo.user.profile.bbs.c.class)).Vn(this.v.getUid());
        int r5 = 1;
        if (com.yy.appbase.account.b.n() != this.v.getUid()) goto L11;
        boolean r0 = true;
    L12:
        boolean r1 = this.v.En();
        com.yy.base.logger.m.l("ProfileInfoPageV2", "select tab containPost:%s, isMe:%s", new Object[]{Boolean.valueOf(r10), Boolean.valueOf(r0)});
        if (r10 == false) goto L16;
        if (r1 == false) goto L16;
        this.C.setCurrentTab(1);
    L21:
        this.C.setTabClickListener(new com.yy.hiyo.user.profile.s(this));
        this.v.sr().e().j(this.n0.G2(), new com.yy.hiyo.user.profile.t(this));
        this.v.sr().f().j(this.n0.G2(), new com.yy.hiyo.user.profile.u(this));
        this.v.sr().d().j(this.n0.G2(), new com.yy.hiyo.user.profile.v(this));
        getBbsHolderView().getMusicPerson().j(this.n0.G2(), new com.yy.hiyo.user.profile.w(this));
        return;
    L16:
        this.C.setCurrentTab(0);
        if (this.v.getUid() == com.yy.appbase.account.b.n()) goto L20;
        r5 = 2;
    L20:
        k2.t("about_show", r5);
        goto L21
    L11:
        r0 = false;
        goto L12
    L5:
        if (getBbsHolderView().getPersonMusic().booleanValue() == true) goto L7;
        goto L6
    }

    void Af() {
        if (this.b == false) goto L6;
        getBbsHolderView().H(this.a);
        return;
    L6:
        if (this.D.size() <= 1) goto L10;
        com.yy.hiyo.user.profile.bean.g r0 = this.D.remove(1);
        this.D.add(1, new com.yy.hiyo.user.profile.bean.g(r0.b(), getPostTabText()));
        this.C.g();
        return;
    }

    public void Bf() {
        if (this.k0 == true) goto L6;
        this.v.q8();
        return;
    }

    public void Cf(BlacklistInfo r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.u = r2;
        this.t.d(r2);
    }

    public void Df(GetOnlineStatusRes r2) {
        if (r2.online_list.isEmpty() == true) goto L5;
        this.p0 = r2.online_list.get(0);
    L5:
        Ef();
        com.yy.hiyo.user.profile.widget.j r3 = this.V;
        if (r3 == null) goto L9;
        r3.i();
        return;
    }

    public void Ff(int r2) {
        PersonalMessage r0 = this.T;
        if (r0 == null) goto L6;
        r0.J0(r2);
        return;
    }

    public void Gf(List<TeamUpGameInfoBean> r3) {
        if (com.yy.base.env.a.e() == false) goto L5;
        return;
    L5:
        this.P.c(new a0(this, r3));
    }

    @SuppressLint({"NoChineseForFile"})
    public void Hf(final UserInfoKS r8) {
        if (r8 != null) goto L5;
        return;
    L5:
        if (this.t0 == true) goto L20;
        this.s = r8;
        com.yy.hiyo.user.base.photo.b r1 = this.y0;
        if (r1 == null) goto L10;
        r1.c(r8);
    L10:
        this.t.a();
        this.t.d(this.s);
        this.t.d(((com.yy.hiyo.user.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.user.base.service.a.class)).YL(r8.uid));
        RelationNumInfo r2 = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).Eq(r8.uid);
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).lC(r8.uid, null, null);
        this.t.d(r2);
        mf();
        if (com.yy.base.g.f == false) goto L13;
        this.N.setVisibility(0);
        this.N.setText(com.yy.base.utils.p1.o("测试信息:%d,%s,%s", new Object[]{Long.valueOf(r8.uid), r8.country, r8.region}));
    L14:
        this.U.l4(r8, this);
        this.U.X3(this.v.getUid());
        this.U.c4(this.v.getUid());
        this.P.b(new com.yy.hiyo.user.profile.p(this, r8));
        com.yy.base.imageloader.g.Q(this.h0, r8.avatar + com.yy.base.utils.x1.r());
        if (com.yy.appbase.account.b.n() == r8.uid) goto L19;
        getNewOnlineInfo();
        ((com.yy.hiyo.relation.base.symbol.c) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.symbol.c.class)).z4(r8.uid, false, null);
        return;
    L19:
        return;
    L13:
        this.N.setVisibility(8);
        goto L14
    }

    public void If(boolean r5) {
        com.yy.base.logger.m.l("ProfileInfoPageV2", "updateViewByLoginType isGuest %s", new Object[]{Boolean.valueOf(r5)});
        if (r5 == false) goto L5;
        this.a0.setVisibility(8);
        this.g.i.setVisibility(8);
        return;
    L5:
        this.a0.setVisibility(0);
        this.g.i.setVisibility(0);
    }

    public void Jf(int r1) {
    }

    public void Wd(ModelData r2) {
        this.C0 = r2;
        MyJoinChannelsContainer r0 = this.r0;
        if (r0 == null) goto L6;
        r0.u3(r2);
        return;
    }

    public void Xd(long r4) {
        FollowView r0 = this.O;
        if (r0 == null) goto L6;
        r0.lc(r4, com.yy.hiyo.relation.base.follow.c.a.b("2"));
        return;
    }

    public void bf(OnlineStatus r8) {
        this.P.c(new t(this));
        boolean r0 = false;
        this.f0 = false;
        int r2 = 1;
        if (r8 != null) goto L5;
    L28:
        this.A.setVisibility(8);
        this.B.setVisibility(8);
    L30:
        if (this.v.getUid() != com.yy.appbase.account.b.n()) goto L32;
        int r1 = 1;
    L33:
        if (r0 == false) goto L35;
        r2 = 2;
    L35:
        k2.u("avatar_show", r1, r2);
        return;
    L32:
        r1 = 2;
        goto L33
    L5:
        if (TextUtils.isEmpty(r8.cid) == true) goto L9;
        if (r8.inroom.booleanValue() == false) goto L9;
    L11:
        if (TextUtils.isEmpty(r8.cid) == false) goto L13;
    L15:
        boolean r3 = false;
    L16:
        this.f0 = r3;
        com.yy.hiyo.user.profile.e r4 = this.v;
        if (r4 == null) goto L19;
        r4.Zw(r8.cid);
    L19:
        this.A.setVisibility(0);
        this.B.setVisibility(0);
        YYSvgaImageView r5 = (YYSvgaImageView) this.U.findViewById(R.id.svgaParty);
        DyResLoader r6 = DyResLoader.a;
        r6.m(this.A, com.yy.hiyo.user.a.k, true);
        YYTextView r7 = (YYTextView) this.U.findViewById(R.id.onlineTv);
        if (r8.ingame.booleanValue() == false) goto L23;
        r5.clearAnimation();
        r5.setImageResource(R.drawable.icon_profile_online);
        r7.setText(com.yy.base.utils.x0.k(R.string.profile_online_game));
    L27:
        this.u0.setVisibility(8);
        this.U.getProfileAvatar().setOnClickListener(this);
        r0 = true;
        goto L30
    L23:
        if ("radio_video".equals(r8.plugin) == false) goto L25;
        int r9 = R.string.profile_in_room_live;
    L26:
        r7.setText(com.yy.base.utils.x0.k(r9));
        r6.m(r5, com.yy.hiyo.user.a.l, true);
        goto L27
    L25:
        r9 = R.string.profile_in_room_party;
        goto L26
    L13:
        if (r8.inroom.booleanValue() == false) goto L15;
        r3 = true;
    L9:
        if (r8.ingame.booleanValue() == false) goto L28;
        goto L28
    }

    public void ce() {
        MyJoinChannelsContainer r0 = this.r0;
        if (r0 == null) goto L6;
        r0.destroy();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent r6) {
        if (com.yy.appbase.account.b.n() == this.v.getUid()) goto L8;
        com.yy.hiyo.user.profile.widget.e r0 = this.b0;
        if (r0 == null) goto L8;
        r0.a(r6);
    L8:
        com.yy.hiyo.user.profile.widget.j r1 = this.V;
        if (r1 == null) goto L16;
        if (this.o0 != 0) goto L16;
        if (r1.h(r6) == false) goto L16;
        return true;
    L16:
        if ((r6.getAction() & 255) != 1) goto L19;
        pe();
    L19:
        return super.dispatchTouchEvent(r6);
    }

    public void fe(int r2) {
        FollowView r0 = this.O;
        if (r0 == null) goto L6;
        r0.xc(r2);
        return;
    }

    public NewProfileBbsView getBbsHolderView() {
        if (this.H != null) goto L10;
        Context r2 = this.c;
        if (this.v.getUid() != com.yy.appbase.account.b.n()) goto L7;
        boolean r3 = true;
    L8:
        this.H = new NewProfileBbsView(r2, r3, this.v.getUid(), this.n0, this.v.sr());
        goto L10
    L7:
        r3 = false;
    L10:
        return this.H;
    }

    public List<GameHistoryBean> getGameHistoryList() {
        return this.y;
    }

    public View getNeedOffsetView() {
        ie();
        return this.K;
    }

    protected CharSequence getPostTabText() {
        String r0 = com.yy.base.utils.x0.k(R.string.short_title_post);
        if (this.b == false) goto L5;
        return r0;
    L5:
        StringBuilder r1 = new StringBuilder();
        r1.append(r0);
        if (this.a <= 0) goto L8;
        String r2 = "-" + this.a;
    L9:
        r1.append(r2);
        return r1.toString();
    L8:
        r2 = "";
        goto L9
    }

    ProfileMusicWindow getProfileMusicWindow() {
        return getMusicWindow();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void hf() {
        com.yy.base.logger.m.l("NewProfileInfoPageV2", "onChangeAvatarClick", new Object[0]);
        com.yy.base.featurelog.c.l("onChangeAvatarClick");
        o r0 = new o(this);
        ((com.yy.hiyo.camera.base.a) ServiceManagerProxy.getService(com.yy.hiyo.camera.base.a.class)).ok("FTEditAvatarProfile", r0, 1);
    }

    public void hideLoading() {
        this.q.setVisibility(8);
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    void m806if() {
        ef(this.d0);
        this.c0 = false;
        com.yy.base.logger.m.l("ProfileInfoPageV2", "onHiden", new Object[0]);
        com.yy.hiyo.user.base.photo.b r0 = this.y0;
        if (r0 == null) goto L6;
        r0.onHide();
        return;
    }

    public void jf() {
        com.yy.hiyo.user.profile.e r0 = this.v;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L9:
        if (this.v != null) goto L11;
    L13:
        boolean r3 = false;
    L14:
        if (r3 == false) goto L17;
        if (r1 == false) goto L17;
        boolean r4 = true;
    L18:
        com.yy.base.logger.m.l("ProfileInfoPageV2", "openPostTab bbsEntry:%s, containPost:%s", new Object[]{Boolean.valueOf(r1), Boolean.valueOf(r3)});
        if (r4 == true) goto L21;
        return;
    L21:
        if (this.C.getTabCount() <= 1) goto L25;
        this.C.setCurrentTab(1);
        return;
    L25:
        return;
    L17:
        r4 = false;
        goto L18
    L11:
        if (((com.yy.hiyo.user.profile.bbs.c) ServiceManagerProxy.c().U(com.yy.hiyo.user.profile.bbs.c.class)).Vn(this.v.getUid()) == false) goto L13;
        r3 = true;
        goto L14
    L5:
        if (r0.En() == false) goto L7;
        r1 = true;
        goto L9
    }

    public void kf(boolean r2) {
        com.yy.hiyo.user.base.photo.b r0 = this.y0;
        if (r0 == null) goto L6;
        r0.e(r2);
        return;
    }

    public void nf(List<String> r3, List<String> r4, boolean r5) {
        this.P.c(new b(this, r5, r3, r4));
    }

    @KvoMethodAnnotation(name = "avatar", sourceClass = UserInfoKS.class, thread = 1)
    public void onAvatarUpdate(com.yy.base.event.kvo.b r4) {
        if (com.yy.base.utils.g.e() == false) goto L6;
        com.yy.base.logger.m.l("ProfileInfoPageV2", "onAvatarUpdate userinfo: " + r4.t().toString() + ", mIsRecycle: " + this.t0, new Object[0]);
    L6:
        if (this.t0 == false) goto L8;
        return;
    L8:
        UserInfoKS r5 = (UserInfoKS) r4.t();
        this.U.l4(r5, this);
        this.x = r5.avatar;
        com.yy.base.imageloader.g.Q(this.h0, this.x + com.yy.base.utils.x1.r());
    }

    public void onBack() {
        com.yy.hiyo.user.base.photo.b r0 = this.y0;
        if (r0 == null) goto L6;
        r0.onBack();
        return;
    }

    @KvoMethodAnnotation(name = "birthday", sourceClass = UserInfoKS.class, thread = 1)
    public void onBirthdayUpdate(com.yy.base.event.kvo.b r3) {
        if (this.t0 == false) goto L5;
        return;
    L5:
        UserInfoKS r0 = (UserInfoKS) r3.t();
        this.U.W3(r0);
        this.P.c(new e(this, r3));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r9) {
        int r0 = r9.getId();
        if (r0 != R.id.fl_chat) goto L5;
    L70:
        this.v.Az();
        com.yy.yylite.commonbase.hiido.a r10 = com.yy.yylite.commonbase.hiido.a.o().d("20023793").p("function_id", "say_hi");
    L71:
        com.yy.yylite.commonbase.hiido.i.O(r10);
        return;
    L5:
        if (r0 == R.id.fl_chat_new) goto L70;
        if (r0 != R.id.profileSetting) goto L11;
        k2.c("profile_pg_enter_click", com.yy.appbase.account.b.n() + "");
        this.v.si();
        k2.f("personal_edit_click");
        return;
    L11:
        if (r0 != R.id.tv_ins_status) goto L14;
        com.yy.base.logger.m.l("ProfileInfoPageV2", "on instagram connect click", new Object[0]);
        this.v.wj();
        return;
    L14:
        if (r0 != R.id.tv_ins_more) goto L17;
        com.yy.base.logger.m.l("ProfileInfoPageV2", "on instagram photoes click", new Object[0]);
        this.v.mz();
        return;
    L17:
        if (r0 != R.id.ivMore) goto L20;
        this.v.Bo(this.w);
        return;
    L20:
        if (r0 != R.id.oftenPlayTitleLayout) goto L23;
        com.yy.base.logger.m.l("ProfileInfoPageV2", "on game history click", new Object[0]);
        this.v.AE();
        return;
    L23:
        if (r0 != R.id.noAlbumDefaultImage) goto L26;
        return;
    L26:
        if (r0 != R.id.profileAvatar) goto L29;
        Vd(r9);
        return;
    L29:
        if (r0 != R.id.noSetSignature) goto L33;
        df();
        k2.f("personal_edit_click");
        com.yy.yylite.commonbase.hiido.a r11 = com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "profile_add_tab_click");
        String r1 = "4";
    L31:
        r10 = r11.p("profile_type", r1);
        goto L71
    L33:
        if (r0 != R.id.noSetCityLayout) goto L36;
        cf();
        r11 = com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "profile_add_tab_click");
        r1 = "3";
        goto L31
    L36:
        if (r0 != R.id.ivGuestShare) goto L38;
        com.yy.base.logger.m.l("ProfileInfoPageV2", "on share click", new Object[0]);
        this.v.O0();
        return;
    L38:
        int r2 = 1;
        if (r0 != R.id.followerLayout) goto L47;
        he(2);
        if (this.v.getUid() == com.yy.appbase.account.b.n()) goto L44;
        r2 = 2;
    L44:
        String r12 = "follower_click";
    L45:
        k2.t(r12, r2);
        return;
    L47:
        if (r0 != R.id.followingLayout) goto L54;
        he(1);
        if (this.v.getUid() == com.yy.appbase.account.b.n()) goto L52;
        r2 = 2;
    L52:
        r12 = "following_click";
        goto L45
    L54:
        if (r0 != R.id.friendLayout) goto L61;
        he(0);
        if (this.v.getUid() == com.yy.appbase.account.b.n()) goto L59;
        r2 = 2;
    L59:
        r12 = "friends_click";
        goto L45
    L61:
        if (r0 != R.id.cpLayout) goto L68;
        he(4);
        if (this.v.getUid() == com.yy.appbase.account.b.n()) goto L66;
        r2 = 2;
    L66:
        r12 = "couple_click";
        goto L45
    L68:
        if (r0 != R.id.inRoomLayout) goto L81;
        this.v.OF();
        return;
    }

    public void onDestroy() {
        onDetach();
        if (this.x0 != null) goto L10;
    L8:
        this.x0 = null;
        return;
    L10:
        ((ViewGroup) getParent()).getViewTreeObserver().removeOnPreDrawListener(this.x0);     // Catch: Exception -> L6
    L6:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    public void onDetach() {
        this.t0 = true;
        d0 r1 = this.P;
        if (r1 == null) goto L5;
        d0.a(r1, true);
        this.P.f();
    L5:
        FollowView r0 = this.O;
        if (r0 == null) goto L8;
        r0.uc();
    L8:
        NewProfileBbsView r2 = this.H;
        if (r2 == null) goto L11;
        r2.K();
    L11:
        ProfileMusicWindow r3 = this.I;
        if (r3 == null) goto L14;
        r3.i1();
    L14:
        com.yy.base.event.kvo.helper.a r4 = this.t;
        if (r4 == null) goto L17;
        r4.a();
    L17:
        ce();
        com.yy.hiyo.user.base.photo.b r5 = this.y0;
        if (r5 == null) goto L21;
        r5.onDetach();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = null;
        Context r1 = this.c;
        if ((r1 instanceof AppCompatActivity) == false) goto L5;
        ((AppCompatActivity) r1).setSupportActionBar(null);
    L5:
        lf();
        com.yy.location.d.i(this.A0);
    }

    @KvoMethodAnnotation(name = "flatBit", sourceClass = UserInfoKS.class, thread = 1)
    public void onFlagbitUpdate(com.yy.base.event.kvo.b r7) {
        if (this.t0 == false) goto L5;
        return;
    L5:
        UserInfoKS r0 = (UserInfoKS) r7.t();
        this.U.W3(r0);
        this.U.n4(r0);
        if ((r0.flatBit & 1) == 1) goto L8;
    L10:
        this.P.c(new f(this, r7));
        return;
    L8:
        if (com.yy.appbase.account.b.n() != r0.uid) goto L10;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "profile_add_tab_show").p("profile_type", "2"));
        goto L10
    }

    @KvoMethodAnnotation(name = "hometown", sourceClass = UserInfoKS.class, thread = 1)
    public void onHometownUpdate(com.yy.base.event.kvo.b r3) {
        if (this.t0 == false) goto L5;
        return;
    L5:
        this.P.c(new g(this, r3));
    }

    @KvoMethodAnnotation(name = "nick", sourceClass = UserInfoKS.class, thread = 1)
    public void onNickUpdate(com.yy.base.event.kvo.b r2) {
        if (this.t0 == false) goto L5;
        return;
    L5:
        UserInfoKS r3 = (UserInfoKS) r2.t();
        this.U.i4(r3.nick);
    }

    @KvoMethodAnnotation(name = "blacked", sourceClass = BlacklistInfo.class, thread = 1)
    public void onRelationShipUpdate(com.yy.base.event.kvo.b r5) {
        this.w = new ArrayList();
        this.o.setEnabled(true);
        this.o.setVisibility(0);
        if (((Boolean) r5.n(Boolean.FALSE)).booleanValue() == false) goto L5;
        List<com.yy.framework.core.ui.dialog.popmenu.a> r6 = this.w;
        com.yy.framework.core.ui.dialog.popmenu.a r0 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.remove_from_black_list), new com.yy.hiyo.user.profile.z(this));
    L6:
        r6.add(r0);
        if (this.v.kD() != 6) goto L9;
    L12:
        re();
    L13:
        this.w.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.report_user), new com.yy.hiyo.user.profile.b0(this)));
        this.w.add(0, new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.share_btn_text), new com.yy.hiyo.user.profile.c0(this)));
        return;
    L9:
        if (this.v.dr() == true) goto L12;
        if (this.v.kD() != 12) goto L13;
    L5:
        r6 = this.w;
        r0 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.add_to_black_list), new com.yy.hiyo.user.profile.a0(this));
        goto L6
    }

    @KvoMethodAnnotation(name = "sex", sourceClass = UserInfoKS.class, thread = 1)
    public void onSexUpdate(com.yy.base.event.kvo.b r3) {
        if (this.t0 == false) goto L5;
        return;
    L5:
        UserInfoKS r0 = (UserInfoKS) r3.t();
        this.U.n4(r0);
        this.P.c(new c(this, r3));
    }

    void onShown() {
        this.c0 = true;
        ff(this.d0);
        com.yy.base.logger.m.l("ProfileInfoPageV2", "onShow", new Object[0]);
        com.yy.hiyo.user.base.photo.b r0 = this.y0;
        if (r0 == null) goto L6;
        r0.onShow();
        return;
    }

    @KvoMethodAnnotation(name = "sign", sourceClass = UserInfoKS.class, thread = 1)
    public void onSignUpdate(com.yy.base.event.kvo.b r4) {
        if (this.t0 == false) goto L5;
        return;
    L5:
        UserInfoKS r5 = (UserInfoKS) r4.t();
        PersonalMessage r0 = this.T;
        if (r0 == null) goto L9;
        r0.K0(r5.sign, this.v.getUid(), this);
        return;
    }

    @KvoMethodAnnotation(name = "hideLocation", sourceClass = UserInfoKS.class, thread = 1)
    public void onUpdateLocationVisible(com.yy.base.event.kvo.b r10) {
        UserInfoKS r11 = (UserInfoKS) r10.t();
        long r0 = com.yy.appbase.account.b.n();
        long r2 = r11.uid;
        boolean r4 = true;
        ProfileNewHeader r1 = this.U;
        long r3 = r11.hideLocation;
        if (r0 == r2) goto L8;
        if (r3 != 1) goto L7;
        r4 = false;
    L7:
        r1.j4(r4, r11.lastLoginLocation);
        return;
    L8:
        if (r3 != 1) goto L11;
        r4 = false;
    L11:
        r1.f4(r4);
        if (r11.hideLocation == 1) goto L16;
        Zd();
        return;
    }

    @KvoMethodAnnotation(name = "lastLoginLocation", sourceClass = UserInfoKS.class, thread = 1)
    public void onUpdateLoginLocation(com.yy.base.event.kvo.b r7) {
        UserInfoKS r8 = (UserInfoKS) r7.t();
        if (com.yy.appbase.account.b.n() == r8.uid) goto L10;
        ProfileNewHeader r0 = this.U;
        if (r8.hideLocation == 1) goto L7;
        boolean r1 = true;
    L8:
        r0.j4(r1, r8.lastLoginLocation);
        return;
    L7:
        r1 = false;
        goto L8
    }

    @KvoMethodAnnotation(name = "label", sourceClass = UserInfoKS.class, thread = 1)
    public void onUserLabelUpdate(com.yy.base.event.kvo.b r3) {
        if (this.t0 == false) goto L5;
        return;
    L5:
        final String r4 = (String) r3.n("");
        if (com.yy.base.utils.p1.E(r4) == false) goto L8;
        return;
    L8:
        this.P.c(new com.yy.hiyo.user.profile.y(this, r4));
    }

    @KvoMethodAnnotation(name = "vid", sourceClass = UserInfoKS.class, thread = 1)
    public void onVidUpdate(com.yy.base.event.kvo.b r4) {
        if (this.t0 == false) goto L5;
        return;
    L5:
        this.P.b(new d(this, r4));
        UserInfoKS r5 = (UserInfoKS) r4.t();
        this.U.p4(r5.vid);
    }

    public void pf() {
        com.yy.base.taskexecutor.u.X(new p(this), 200);
    }

    public void qf(boolean r3) {
        this.P.c(new a(this, r3));
    }

    public void rf() {
    }

    public void setHadShowCompleteTip(boolean r2) {
        com.yy.hiyo.user.base.photo.b r0 = this.y0;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    public void setHasQualityComment(boolean r1) {
        this.b = r1;
    }

    public void setPostTotalCount(long r4) {
        if (r4 != this.a) goto L5;
        return;
    L5:
        this.a = r4;
        Af();
    }

    public void showLoading() {
        this.q.setVisibility(0);
    }

    public void uf() {
        FollowView r0 = this.O;
        if (r0 == null) goto L6;
        r0.Ac();
        return;
    }

    @KvoMethodAnnotation(name = "kvo_cp_count", sourceClass = CpModuleData.class)
    public void updateCpCount(com.yy.base.event.kvo.b r3) {
        Integer r0 = 0;
        Integer r4 = (Integer) r3.n(r0);
        if (r4.intValue() < 0) goto L6;
        r0 = r4;
    L6:
        com.yy.weight.extensions.k.H((TextView) this.U.findViewById(R.id.tvCpCount));
        ((YYTextView) this.U.findViewById(R.id.tvCpCount)).setText(String.valueOf(r0));
    }

    @KvoMethodAnnotation(name = "fansNum", sourceClass = RelationNumInfo.class)
    public void updateFollowerNumber(com.yy.base.event.kvo.b r7) {
        Long r2 = 0L;
        Long r8 = (Long) r7.n(r2);
        if (r8.longValue() < 0) goto L6;
        r2 = r8;
    L6:
        com.yy.weight.extensions.k.H((TextView) this.U.findViewById(R.id.tvFollowerCount));
        ((YYTextView) this.U.findViewById(R.id.tvFollowerCount)).setText(String.valueOf(r2));
    }

    @KvoMethodAnnotation(name = "followNum", sourceClass = RelationNumInfo.class)
    public void updateFollowingNumber(com.yy.base.event.kvo.b r7) {
        Long r2 = 0L;
        Long r8 = (Long) r7.n(r2);
        if (r8.longValue() < 0) goto L6;
        r2 = r8;
    L6:
        com.yy.weight.extensions.k.H((TextView) this.U.findViewById(R.id.tvFollowingCount));
        ((YYTextView) this.U.findViewById(R.id.tvFollowingCount)).setText(String.valueOf(r2));
    }

    @KvoMethodAnnotation(name = "friendNum", sourceClass = RelationNumInfo.class)
    public void updateFriendsList(com.yy.base.event.kvo.b r7) {
        Long r2 = 0L;
        Long r8 = (Long) r7.n(r2);
        if (r8.longValue() < 0) goto L6;
        r2 = r8;
    L6:
        com.yy.weight.extensions.k.H((TextView) this.U.findViewById(R.id.tvFriendCount));
        ((YYTextView) this.U.findViewById(R.id.tvFriendCount)).setText(String.valueOf(r2));
    }

    public void vf(com.yy.hiyo.user.profile.bean.c r1) {
    }

    public void wf(GetCommonFollowListRes r2) {
        this.U.Y3(r2);
    }

    public void xf(List<GameHistoryBean> r3) {
        if (com.yy.base.env.a.e() == false) goto L5;
        return;
    L5:
        this.P.c(new b0(this, r3));
    }

    public void yf(List<ProfileLabel> r4) {
        PersonalMessage r0 = this.T;
        UserInfoKS r1 = this.s;
        if (r1 != null) goto L5;
        long r2 = 0;
    L6:
        r0.G0(r4, r2);
        return;
    L5:
        r2 = r1.uid;
        goto L6
    }

    public void zf(boolean r3) {
        this.P.c(new c0(this, r3));
    }
}
