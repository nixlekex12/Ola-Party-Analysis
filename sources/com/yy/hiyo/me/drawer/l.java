package com.yy.hiyo.me.drawer;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.appbase.data.ViewDimension;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.c0;
import com.yy.appbase.service.d0;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.h0;
import com.yy.appbase.socialmdeia.SocialMediaInfo;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.appbase.ui.widget.status.LoadingStatusLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.d1;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.a0;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.UserTagLocation;
import com.yy.hiyo.channel.base.bean.e2;
import com.yy.hiyo.channel.base.widget.UserTagsLayout;
import com.yy.hiyo.coins.base.GameCoinStateData;
import com.yy.hiyo.home.base.widget.DrawerOptionView;
import com.yy.webservice.WebEnvSettings;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.appconfigcenter.ActivityBannerInfo;
import net.ihago.money.api.appconfigcenter.ActivityType;
import net.ihago.money.api.appconfigcenter.GetActivityBannerInfoRsp;
import net.ihago.money.api.rechargepage.RechargeScene;
import net.ihago.money.api.usercard.ECardType;
import net.ihago.money.api.userlevel.GetPersonalCenterInfoRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class l extends YYFrameLayout implements View.OnClickListener, n, o {
    private YYTextView A;
    private boolean B;
    private List<Integer> C;
    private com.yy.appbase.abtest.i D;
    private Boolean E;
    public com.yy.hiyo.me.drawer.h F;
    public UserTagsLayout G;
    public HeadFrameImageView a;
    public RecycleImageView b;
    public CircleImageView c;
    private TextView d;
    private YYImageView f;
    public LinearLayout g;
    public TextView h;
    private YYImageView i;
    private View j;
    public YYRelativeLayout k;
    private YYRelativeLayout l;
    private LoadingStatusLayout m;
    public final p n;
    protected com.yy.base.event.kvo.helper.a o;
    private UserInfoKS p;
    private HeadFrameType q;
    public boolean r;
    private boolean s;
    private int t;
    public Animation u;
    public PopupWindow v;
    private DrawerEntryHandler w;
    private String x;
    private boolean y;
    private boolean z;

    class a implements m.a {
        final /* synthetic */ com.yy.hiyo.me.drawer.j a;
        final /* synthetic */ l b;

        a(l r1, com.yy.hiyo.me.drawer.j r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.me.drawer.m
        public void Y2() {
            p r0 = this.b.n;
            if (r0 == null) goto L6;
            r0.Vm(this.a);
            return;
        }

        @Override // com.yy.hiyo.me.drawer.m
        @Nullable
        public String a() {
            return this.a.h();
        }

        @Override // com.yy.hiyo.me.drawer.m.a
        @NotNull
        public com.yy.hiyo.me.drawer.j c() {
            return this.a;
        }

        @Override // com.yy.hiyo.me.drawer.m
        @Nullable
        public String d() {
            return this.a.i();
        }

        @Override // com.yy.hiyo.me.drawer.m
        public void onClick() {
            p r0 = this.b.n;
            if (r0 == null) goto L6;
            r0.NF(this.a);
            return;
        }
    }

    class b implements com.yy.appbase.callback.b<SocialMediaInfo> {
        final /* synthetic */ l a;

        class a implements m {
            final /* synthetic */ SocialMediaInfo a;
            final /* synthetic */ b b;

            a(b r1, SocialMediaInfo r2) {
                this.b = r1;
                this.a = r2;
            }
        }

        b(l r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(SocialMediaInfo r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
            l.qc(this.a, false);
        }

        public void a(SocialMediaInfo r3, Object... r4) {
            if (r3 != null) goto L4;
            return;
        L4:
            if (r3.a() == false) goto L12;
            this.a.F.d(R.id.drawer_social_dedia, new a(this, r3));
            if (l.pc(this.a) == false) goto L11;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20038709").p("function_id", "follow_but_show").p("follow_enter_type", "2"));
            return;
        L11:
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ l b;

        c(l r1, Context r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            l.hc(this.b, this.a);
        }
    }

    class d implements Runnable {
        final /* synthetic */ UserInfoKS a;
        final /* synthetic */ l b;

        d(l r1, UserInfoKS r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.od(this.a);
        }
    }

    class e implements com.yy.base.imageloader.g.f {
        final /* synthetic */ int a;
        final /* synthetic */ l b;

        e(l r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(Drawable r1, boolean r2, DataSource r3) {
            this.b.id(this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r2) {
            this.b.id(this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    class f implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ l b;

        f(l r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            RelativeLayout.LayoutParams r0 = (RelativeLayout.LayoutParams) this.b.k.getLayoutParams();
            if (this.a != 0) goto L5;
            r0.topMargin = w0.d(108.0f);
            r0.leftMargin = w0.d(15.0f);
            int r1 = w0.d(15.0f);
        L6:
            r0.setMarginStart(r1);
            this.b.k.setLayoutParams(r0);
            return;
        L5:
            r0.topMargin = w0.d(108.0f);
            int r2 = x0.d(R.dimen.home_drawer_head_size);
            int r3 = this.b.a.getWidth();
            int r4 = (r3 - r2) / 2;
            r0.leftMargin = w0.d(15.0f) + r4;
            r1 = w0.d(15.0f) + r4;
            goto L6
        }
    }

    class g implements m.b {
        final /* synthetic */ r a;
        final /* synthetic */ l b;

        g(l r1, r r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.me.drawer.m
        @Nullable
        public String a() {
            return this.a.b();
        }

        @Override // com.yy.hiyo.me.drawer.m.b
        public boolean b() {
            return l.jc(this.b);
        }

        @Override // com.yy.hiyo.me.drawer.m
        @Nullable
        public String d() {
            return this.a.c();
        }

        @Override // com.yy.hiyo.me.drawer.m.b
        @Nullable
        public r getTag() {
            return this.a;
        }
    }

    class h implements Runnable {
        final /* synthetic */ l a;

        h(l r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            l r0 = this.a;
            PopupWindow r1 = r0.v;
            if (r1 != null) goto L5;
            return;
        L5:
            if (r0.h != null) goto L8;
            return;
        L8:
            if (r1.isShowing() == true) goto L16;
            this.a.v.getContentView().measure(l.Oc(this.a.v.getWidth()), l.Oc(this.a.v.getHeight()));
            if (e0.i() == true) goto L12;
            com.yy.base.logger.m.l("HomeDrawerPage", "showLoginGuide : Ltr, pop width = %s, mLogin width = %s", new Object[]{Integer.valueOf(this.a.v.getContentView().getMeasuredWidth()), Integer.valueOf(this.a.h.getWidth())});
            int r2 = Math.abs(this.a.v.getContentView().getMeasuredWidth() - this.a.h.getWidth());
        L13:
            l r3 = this.a;
            r3.v.showAsDropDown(r3.h, (-r2) / 2, w0.d(5.0f));
            return;
        L12:
            com.yy.base.logger.m.l("HomeDrawerPage", "showLoginGuide, Rtl, pop width = %s, mLogin width = %s", new Object[]{Integer.valueOf(this.a.v.getContentView().getMeasuredWidth()), Integer.valueOf(this.a.h.getWidth())});
            r2 = this.a.v.getContentView().getMeasuredWidth() + this.a.h.getWidth();
            goto L13
        }
    }

    class i implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ l b;

        i(l r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            l.lc(this.b, this.a);
        }
    }

    class j implements Runnable {
        final /* synthetic */ l a;

        j(l r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            l.mc(this.a).setVisibility(0);
        }
    }

    class k implements com.yy.appbase.service.callback.m {
        final /* synthetic */ l a;

        class a implements c0 {
            final /* synthetic */ String a;
            final /* synthetic */ k b;

            a(k r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.appbase.service.callback.c0
            public void c(@NotNull String r4, int r5) {
                Intrinsics.g(r4, "imageUrl");
                com.yy.base.featurelog.c.l("onChangeAvatarClick upload onUISuccess path = " + this.a + " imageUrl = " + r4);
                com.yy.base.logger.m.l("HomeDrawerPage", "onChangeAvatarClick upload onUISuccess path = " + this.a + " imageUrl = " + r4, new Object[0]);
                z.i().l(y.b(a0.A, Long.valueOf(com.yy.appbase.account.b.n())));
                this.b.a.hideLoading();
                ToastUtils.q(this.b.a.getContext(), x0.k(R.string.upload_success), 0);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20027251").p("event", "click").p("element_id", "10015"));
            }

            @Override // com.yy.appbase.service.callback.b0
            public void k(int r2, @Nullable String r3, @Nullable String r4) {
                com.yy.base.featurelog.c.l("onChangeAvatarClick upload onResponseError response = " + r4);
                com.yy.base.logger.m.l("HomeDrawerPage", "onChangeAvatarClick upload onResponseError response = " + r4, new Object[0]);
                ToastUtils.q(this.b.a.getContext(), x0.k(R.string.upload_failed), 0);
                this.b.a.hideLoading();
            }

            @Override // com.yy.appbase.service.callback.b0
            public void onError(@androidx.annotation.Nullable com.hiyo.grace.g r2, @androidx.annotation.Nullable Exception r3, int r4) {
                com.yy.base.featurelog.c.l("onChangeAvatarClick upload onError = " + r3);
                com.yy.base.logger.m.l("HomeDrawerPage", "onChangeAvatarClick upload onError = " + r3, new Object[0]);
                ToastUtils.q(this.b.a.getContext(), x0.k(R.string.upload_failed), 0);
                this.b.a.hideLoading();
            }
        }

        k(l r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.m
        public final void L5(String r5) {
            if (TextUtils.isEmpty(r5) == false) goto L5;
            ToastUtils.q(this.a.getContext(), x0.k(R.string.upload_failed), 0);
            com.yy.base.featurelog.c.l("onChangeAvatarClick avatar path is null");
            com.yy.base.logger.m.l("HomeDrawerPage", "onChangeAvatarClick avatar path is null", new Object[0]);
            return;
        L5:
            com.yy.base.featurelog.c.l("onChangeAvatarClick path = " + r5);
            com.yy.base.logger.m.l("HomeDrawerPage", "onChangeAvatarClick path = " + r5, new Object[0]);
            this.a.showLoading();
            com.yy.base.featurelog.c.l("onChangeAvatarClick start upload image");
            com.yy.base.logger.m.l("HomeDrawerPage", "onChangeAvatarClick start upload image", new Object[0]);
            ((g0) ServiceManagerProxy.getService(g0.class)).updateAvatar(r5, new a(this, r5));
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

    public l(Context r3, p r4, DrawerEntryHandler r5) {
        super(r3);
        this.o = new com.yy.base.event.kvo.helper.a(this);
        this.r = false;
        this.t = 0;
        this.z = false;
        this.B = false;
        this.C = new ArrayList();
        this.D = null;
        this.E = null;
        this.F = new com.yy.hiyo.me.drawer.h(this, this, getContext());
        this.w = r5;
        r5.F(this);
        this.n = r4;
        if ((this instanceof com.yy.hiyo.me.mine.b) == false) goto L5;
        Nc(r3);
    L7:
        if (com.yy.base.g.o == false) goto L10;
        dd();
        return;
    L10:
        return;
    L5:
        u.X(new c(this, r3), 600);
        goto L7
    }

    private void Ac() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60006377").p("function_id", "rules_personal_pg_show"));
    }

    private int Bc(int r2) {
        if (r2 != ECardType.CARD_TYPE_NOBLE.getValue()) goto L6;
        return R.id.drawer_noble;
    L6:
        if (r2 != ECardType.CARD_TYPE_PAY_LEVEL.getValue()) goto L8;
        return R.id.drawer_vip;
    L8:
        return 0;
    }

    private void Fc() {
        this.F.c(R.id.drawer_wallet);
        this.F.c(R.id.drawer_invite_friend);
        this.F.c(R.id.drawer_my_friend);
        this.F.c(R.id.drawer_fans_club);
        this.F.c(R.id.drawer_setting);
        this.F.c(R.id.drawer_rules);
        this.F.c(R.id.drawer_user_lv);
        this.F.c(R.id.drawer_family);
        this.F.c(R.id.drawer_my_divider1);
        this.F.c(R.id.drawer_my_divider2);
        this.F.c(R.id.drawer_my_divider3);
        Ac();
        if (com.yy.base.g.f == false) goto L5;
    L6:
        this.F.c(R.id.drawer_report_bug);
    L8:
        if (com.yy.base.utils.g.e() == false) goto L11;
        this.F.c(R.id.drawer_env_setting);
        this.F.c(R.id.drawer_remote_debug);
        this.F.c(R.id.drawer_quick_game);
        return;
    L11:
        return;
    L5:
        if (com.yy.base.utils.g.e() == false) goto L8;
        goto L6
    }

    private void Ic(com.yy.hiyo.me.drawer.j r3, int r4) {
        this.F.d(r4, new a(this, r3));
    }

    private boolean Jc(int r2, List<com.yy.hiyo.me.drawer.j> r3) {
        Iterator<com.yy.hiyo.me.drawer.j> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        if (r4.next().c() != r2) goto L4;
        return true;
    L9:
        return false;
    }

    private /* synthetic */ void Mc(String r1, View r2) {
        p r3 = this.n;
        if (r3 == null) goto L6;
        r3.kh(r1);
        return;
    }

    private void Nc(Context r1) {
        uc();
        createView(r1);
        wc();
        this.z = true;
    }

    public static int Oc(int r1) {
        if (r1 != (-2)) goto L5;
        int r0 = 0;
    L7:
        return View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(r1), r0);
    L5:
        r0 = 1073741824;
        goto L7
    }

    private void Tc() {
        com.yy.hiyo.me.drawer.e r0 = this.F.k().get(Integer.valueOf(R.id.drawer_web_diamond));
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.a().getRedPointView().getVisibility() != 0) goto L9;
        r0.a().setRedPointVisible(8);
        return;
    }

    private void Yc() {
        if (com.yy.appbase.abtest.newab.a.d.equals(this.D) == true) goto L5;
        return;
    L5:
        if (this.E != null) goto L8;
        this.E = Boolean.valueOf(com.yy.appbase.account.a.a().getBoolean("key_wallet_back_diamond_red_point", true));
    L8:
        if (this.E.booleanValue() == false) goto L14;
        this.E = Boolean.FALSE;
        com.yy.appbase.account.a.a().putBoolean("key_wallet_back_diamond_red_point", false);
        com.yy.hiyo.me.drawer.e r0 = this.F.k().get(Integer.valueOf(R.id.drawer_web_diamond));
        if (r0 == null) goto L15;
        r0.a().setRedPointVisible(0);
        return;
    L15:
        return;
    }

    private void createView(Context r1) {
        this.a = (HeadFrameImageView) findViewById(R.id.drawer_head_icon);
        this.b = (RecycleImageView) findViewById(R.id.default_head_icon);
        this.c = (CircleImageView) findViewById(R.id.defaultAvatarShade);
        this.d = (TextView) findViewById(R.id.drawer_nickname);
        this.f = (YYImageView) findViewById(R.id.drawer_share_profile);
        this.g = (LinearLayout) findViewById(R.id.drawer_option_container);
        this.h = (TextView) findViewById(R.id.drawer_login);
        this.i = (YYImageView) findViewById(R.id.drawer_login_light);
        this.j = findViewById(R.id.drawer_name_layout);
        this.k = (YYRelativeLayout) findViewById(R.id.rlyt_update_profile_tip);
        this.l = (YYRelativeLayout) findViewById(R.id.drawer_ad_rlyt_container);
        this.G = (UserTagsLayout) findViewById(R.id.user_tag_layout);
        this.A = (YYTextView) findViewById(R.id.tv_vid);
        this.m = (LoadingStatusLayout) findViewById(R.id.lsl_loading);
        this.a.setOnClickListener(this);
        this.k.setOnClickListener(this);
        this.h.setOnClickListener(this);
        this.f.setOnClickListener(this);
        findViewById(R.id.ivAvatarShadow).setOnClickListener(this);
        Fc();
        Ec();
    }

    private void ed(@NonNull String r3, @NonNull String r4, @NonNull final String r5, boolean r6) {
        com.yy.hiyo.me.drawer.e r0 = this.F.k().get(Integer.valueOf(R.id.drawer_data_center));
        if (r0 != null) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r3) == true) goto L9;
        r0.a().setLeftIcon(r3);
    L9:
        if (TextUtils.isEmpty(r4) == true) goto L11;
        r0.a().setDesc(r4);
    L11:
        P1(r6);
        if (TextUtils.isEmpty(r5) == true) goto L15;
        r0.a().setOnClickListener(new com.yy.hiyo.me.drawer.k(this, r5));
        return;
    }

    public static /* synthetic */ void gc(l r0, String r1, View r2) {
        r0.Mc(r1, r2);
    }

    private com.yy.hiyo.coins.base.g getCoinsService() {
        return (com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class);
    }

    static /* synthetic */ void hc(l r0, Context r1) {
        r0.Nc(r1);
    }

    static /* synthetic */ boolean jc(l r0) {
        return r0.B;
    }

    static /* synthetic */ void lc(l r0, boolean r1) {
        r0.qd(r1);
    }

    static /* synthetic */ YYImageView mc(l r0) {
        return r0.i;
    }

    static /* synthetic */ boolean pc(l r0) {
        return r0.s;
    }

    static /* synthetic */ boolean qc(l r0, boolean r1) {
        r0.y = r1;
        return r1;
    }

    private void qd(boolean r3) {
        this.r = r3;
        if (r3 == false) goto L5;
        this.j.setVisibility(8);
        this.h.setVisibility(0);
        u.X(new j(this), 200);
        return;
    L5:
        this.j.setVisibility(0);
        this.h.setVisibility(8);
        this.i.setVisibility(8);
        this.i.clearAnimation();
    }

    private void wc() {
        com.yy.base.event.kvo.helper.a r0 = this.o;
        if (r0 == null) goto L6;
        r0.d(((com.yy.hiyo.coins.base.g) ServiceManagerProxy.d().U(com.yy.hiyo.coins.base.g.class)).CL());
        return;
    }

    private void xc() {
        if (com.yy.base.g.o == false) goto L5;
    L7:
        this.y = true;
        d0 r0 = (d0) ServiceManagerProxy.getService(d0.class);
        if (r0 == null) goto L11;
        r0.pm(new b(this));
        return;
    L11:
        return;
    L5:
        if (this.y == false) goto L7;
    }

    @Override // com.yy.hiyo.me.drawer.n
    public void Aa() {
        this.F.c(R.id.drawer_privilege);
    }

    public void Cc() {
        PopupWindow r0 = this.v;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isShowing() == false) goto L9;
        this.v.dismiss();
        return;
    }

    public void Ec() {
        TranslateAnimation r0 = new TranslateAnimation(0.0f, a1.f().b(129), 0.0f, 0.0f);
        this.u = r0;
        r0.setFillAfter(false);
        this.u.setRepeatCount(-1);
        this.u.setDuration(300);
        this.u.setStartOffset(1000);
    }

    @Override // com.yy.hiyo.me.drawer.n
    public void J2(boolean r3) {
        if (r3 == false) goto L5;
        this.F.c(R.id.drawer_feedback);
        this.F.m(R.id.drawer_customer_service);
        return;
    L5:
        this.F.c(R.id.drawer_customer_service);
        this.F.m(R.id.drawer_feedback);
    }

    public boolean Kc() {
        com.yy.hiyo.me.drawer.e r0 = this.F.k().get(Integer.valueOf(R.id.drawer_setting));
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.a().w3();
    }

    @Override // com.yy.hiyo.me.drawer.n
    public void N2(r r4) {
        if (this.g != null) goto L6;
        return;
    L6:
        if (r4.d() == true) goto L9;
        this.F.m(R.id.drawer_privilege_mall);
        return;
    L9:
        this.F.d(R.id.drawer_privilege_mall, new g(this, r4));
    }

    @Override // com.yy.hiyo.me.drawer.n
    public void O7(List<e2> r10) {
        if (this.G == null) goto L8;
        if (r10 == null) goto L8;
        if (r10.isEmpty() == true) goto L8;
        this.G.t(r10, UserTagLocation.LOCATION_USER_CENTER.getLocation(), com.yy.appbase.account.b.n(), com.yy.appbase.f.c);
        this.A.setVisibility(8);
        this.G.setVisibility(0);
        return;
    L8:
        this.A.setVisibility(0);
        this.G.setVisibility(8);
    }

    @Override // com.yy.hiyo.me.drawer.n
    public void P1(boolean r4) {
        int r2 = 0;
        boolean r0 = com.yy.appbase.account.a.a().getBoolean("key_data_center_red_point_show", false);
        if (r4 == true) goto L7;
        if (r0 == true) goto L7;
        boolean r5 = false;
    L8:
        com.yy.appbase.account.a.a().putBoolean("key_data_center_red_point_show", r5);
        com.yy.hiyo.me.drawer.e r1 = this.F.k().get(Integer.valueOf(R.id.drawer_data_center));
        if (r1 != null) goto L11;
        return;
    L11:
        DrawerOptionView r3 = r1.a();
        if (r5 == true) goto L15;
        r2 = 8;
    L15:
        r3.setRedPointVisible(r2);
        return;
    L7:
        r5 = true;
        goto L8
    }

    @Override // com.yy.hiyo.me.drawer.n
    public void P2(boolean r2, @NonNull String r3, @NonNull String r4, @NonNull String r5, boolean r6) {
        if (r2 == false) goto L5;
        this.F.c(R.id.drawer_data_center);
        ed(r3, r4, r5, r6);
        return;
    L5:
        this.F.m(R.id.drawer_data_center);
    }

    @Override // com.yy.hiyo.me.drawer.n
    public void P6(boolean r4) {
        if (r4 == false) goto L5;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131010").p("function_id", "ME_sidebar_detail_show").p("share_broker_id", "19"));
        this.F.c(R.id.drawer_ad_remove);
        return;
    L5:
        this.F.m(R.id.drawer_ad_remove);
    }

    @Override // com.yy.hiyo.me.drawer.n
    public void Pa(@NotNull List<com.yy.hiyo.me.drawer.j> r6) {
        int r0 = 0;
    L4:
        if (r0 >= this.C.size()) goto L11;
        Integer r1 = this.C.get(r0);
        if (r1.intValue() <= 0) goto L10;
        if (Jc(r1.intValue(), r6) == true) goto L10;
        this.F.m(Bc(r1.intValue()));
        this.C.remove(r1);
    L10:
        r0 = r0 + 1;
        goto L4
    L11:
        Iterator<com.yy.hiyo.me.drawer.j> r7 = r6.iterator();
    L13:
        if (r7.hasNext() == false) goto L22;
        com.yy.hiyo.me.drawer.j r2 = r7.next();
        int r3 = Bc(r2.c());
        int r4 = r2.c();
        if (r4 <= 0) goto L17;
        this.C.add(Integer.valueOf(r4));
        Ic(r2, r3);
    L17:
        if (r3 <= 0) goto L13;
        com.yy.hiyo.me.drawer.e r5 = this.F.k().get(Integer.valueOf(r3));
        if (r5 == null) goto L13;
        r5.a().setLeftIcon(r2.h());
        r5.a().setDesc(r2.i());
        r5.a().J3(r2.d(), 1);
        r5.a().setRightActPic(r2.k());
        goto L13
    }

    @Override // com.yy.hiyo.me.drawer.o
    public void Q(@Nullable View r2) {
        if (r2 == null) goto L8;
        LinearLayout r0 = this.g;
        if (r0 == null) goto L9;
        r0.removeView(r2);
        return;
    L9:
        return;
    }

    public void Sc() {
        com.yy.base.logger.m.l("HomeDrawerPage", "onChangeAvatarClick", new Object[0]);
        com.yy.base.featurelog.c.l("onChangeAvatarClick");
        k r1 = new k(this);
        boolean r2 = Intrinsics.c(com.yy.appbase.abtest.newab.d.n.getTest(), com.yy.appbase.abtest.newab.a.f);
        com.yy.hiyo.camera.base.a r0 = (com.yy.hiyo.camera.base.a) ServiceManagerProxy.getService(com.yy.hiyo.camera.base.a.class);
        if (r2 == false) goto L5;
        r0.ok("FTEditAvatarProfile", r1, 1);
        return;
    L5:
        r0.vu("FTEditAvatarProfile", r1, 1);
    }

    @Override // com.yy.hiyo.me.drawer.o
    public void T4(@Nullable View r3, @Nullable DrawerOptionView r4) {
        if (r3 == null) goto L13;
        LinearLayout r0 = this.g;
        if (r0 == null) goto L14;
        int r1 = 0;
        if (r4 != null) goto L9;
    L11:
        this.g.addView(r3, r1);
        return;
    L9:
        if (r0.indexOfChild(r4) < 0) goto L11;
        r1 = this.g.indexOfChild(r4) + 1;
        goto L11
    L14:
        return;
    }

    public void Uc() {
        this.s = false;
        p r0 = this.n;
        if (r0 == null) goto L6;
        r0.Xc();
    L6:
        if (this.r == false) goto L9;
        this.i.clearAnimation();
        return;
    }

    public void Vc() {
        com.yy.hiyo.wallet.base.l r0 = (com.yy.hiyo.wallet.base.l) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.l.class);
        if (r0 == null) goto L5;
        r0.Kw(RechargeScene.RechargeSceneSideBar);
    L5:
        this.s = true;
        p r1 = this.n;
        if (r1 == null) goto L9;
        r1.RC();
    L9:
        if (this.r == false) goto L12;
        this.i.startAnimation(this.u);
    L12:
        if (com.yy.appbase.account.b.r() == false) goto L14;
        hd();
        bd();
    L14:
        com.yy.hiyo.me.drawer.e r2 = this.F.k().get(Integer.valueOf(R.id.drawer_customer_service));
        com.yy.hiyo.me.drawer.e r3 = this.F.k().get(Integer.valueOf(R.id.drawer_feedback));
        if (r2 == null) goto L17;
        this.x = "help_center_show";
    L17:
        if (r3 == null) goto L19;
        this.x = "feedback_but_show";
    L19:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023807").p("function_id", this.x));
    }

    public void ad(GameCoinStateData r6) {
        StringBuilder r0 = new StringBuilder();
        r0.append("showCoinsMallView：");
        if (com.yy.appbase.account.b.s() == false) goto L5;
        String r1 = "新用户---";
    L6:
        r0.append(r1);
        r0.append("uid为：");
        r0.append(com.yy.appbase.account.b.n());
        r0.append("---");
        r0.append("金币数量：");
        r0.append(r6.gameCoinCount);
        r0.append("---");
        r0.append("是否是金币国家---");
        r0.append(r6.isGoldCountry);
        com.yy.base.logger.m.l("HomeDrawerPage", r0.toString(), new Object[0]);
        if (r6.isGoldCountry == false) goto L16;
        this.F.c(R.id.drawer_coinsmall);
        com.yy.hiyo.me.drawer.e r2 = this.F.k().get(Integer.valueOf(R.id.drawer_coinsmall));
        if (r2 != null) goto L11;
        return;
    L11:
        if (r6.isInit == true) goto L13;
    L15:
        r2.a().K3(x0.k(R.string.short_tips_get_free_coins), String.valueOf(r6.gameCoinCount), R.drawable.icon_gold);
        return;
    L13:
        if (r6.isGotLoginAward == false) goto L15;
        r2.a().K3(String.valueOf(r6.gameCoinCount), "", R.drawable.icon_gold);
        return;
    L16:
        this.F.m(R.id.drawer_coinsmall);
        return;
    L5:
        r1 = "老用户---";
        goto L6
    }

    public void bd() {
        if (this.v != null) goto L5;
        this.v = new PopupWindow();
        this.v.setContentView(LayoutInflater.from(getContext()).inflate(R.layout.layout_pop_up_login_guide, null));
        this.v.setHeight(-2);
        this.v.setWidth(-2);
        this.v.setOutsideTouchable(false);
    L5:
        YYTextView r0 = (YYTextView) this.v.getContentView().findViewById(R.id.tv_tips);
        r0.setTextSize(12.0f);
        r0.setTypeface(Typeface.DEFAULT_BOLD);
        if (getCoinsService().WM() == false) goto L8;
        String r1 = x0.l(R.string.tips_guest_login_coin_reward, new Object[]{Integer.valueOf(getCoinsService().D9())});
    L9:
        r0.setText(r1);
        TextView r2 = this.h;
        if (r2 == null) goto L13;
        r2.post(new h(this));
        return;
    L13:
        return;
    L8:
        r1 = x0.k(R.string.tips_guest_login_guide);
        goto L9
    }

    @Override // com.yy.hiyo.me.drawer.n
    public void c7(@NotNull CharSequence r3, boolean r4) {
        com.yy.base.logger.m.l("HomeDrawerPage", "updateDiamondShareEntrance rightContent = %s, entrance = %s", new Object[]{r3, Boolean.valueOf(r4)});
        this.F.m(R.id.drawer_web_diamond);
    }

    public void cd(boolean r3) {
        this.B = r3;
        com.yy.hiyo.me.drawer.e r0 = this.F.k().get(Integer.valueOf(R.id.drawer_privilege_mall));
        if (r0 != null) goto L5;
        return;
    L5:
        if (r3 == false) goto L7;
        DrawerOptionView r4 = r0.a();
        int r1 = 0;
    L8:
        r4.setRedPointVisible(r1);
        return;
    L7:
        r4 = r0.a();
        r1 = 8;
        goto L8
    }

    public void dd() {
        xc();
    }

    @Override // com.yy.hiyo.me.drawer.n
    @Nullable
    public com.yy.hiyo.me.drawer.e eb(int r2) {
        return this.F.k().get(Integer.valueOf(r2));
    }

    public void gd(boolean r5, boolean r6) {
        com.yy.hiyo.me.drawer.e r0 = this.F.k().get(Integer.valueOf(R.id.drawer_invite_friend));
        if (r0 == null) goto L14;
        DrawerOptionView r1 = r0.a();
        int r2 = 0;
        if (r6 == false) goto L7;
        int r7 = 0;
    L8:
        r1.setGiftBagVisible(r7);
        DrawerOptionView r8 = r0.a();
        if (r5 == true) goto L12;
        r2 = 8;
    L12:
        r8.setRedPointVisible(r2);
        return;
    L7:
        r7 = 8;
        goto L8
    }

    public ViewGroup getAdContainer() {
        return this.l;
    }

    public boolean getCoinsMallRedPointShow() {
        com.yy.hiyo.me.drawer.e r0 = this.F.k().get(Integer.valueOf(R.id.drawer_coinsmall));
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.a().getRedPointView().getVisibility() != 0) goto L9;
        return true;
    L9:
        return false;
    }

    public int getUpdateProfileTipVisibility() {
        YYRelativeLayout r0 = this.k;
        if (r0 != null) goto L5;
        return 4;
    L5:
        return r0.getVisibility();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void hd() {
        if (getCoinsService().WM() == false) goto L5;
        int r0 = getCoinsService().D9();
        SpannableString r3 = new SpannableString(x0.l(R.string.btn_guest_award_login, new Object[]{Integer.valueOf(r0)}));
        Drawable r2 = x0.e(R.drawable.icon_gold);
        int r4 = w0.d(20.0f);
        r2.setBounds(0, 0, r4, r4);
        r3.setSpan(new com.yy.weight.b(r2), 0, String.valueOf(r0).length(), 17);
        TextView r1 = this.h;
        r1.setPadding(r1.getPaddingLeft(), this.h.getPaddingTop(), this.h.getPaddingRight(), w0.d(5.0f));
        this.h.setTextSize(14.0f);
        this.h.setTypeface(Typeface.DEFAULT_BOLD);
        this.h.setText(r3);
        this.h.setBackgroundResource(R.drawable.drawer_login_bg_blue);
        return;
    L5:
        this.h.setText(x0.k(R.string.login));
        this.h.setBackgroundResource(R.drawable.drawer_login_bg_selector);
        TextView r5 = this.h;
        r5.setPadding(r5.getPaddingLeft(), this.h.getPaddingTop(), this.h.getPaddingRight(), 0);
        this.h.setTextSize(15.0f);
        this.h.setTypeface(Typeface.DEFAULT);
    }

    void hideLoading() {
        this.m.setVisibility(4);
    }

    public void id(int r4) {
        u.X(new f(this, r4), 600);
    }

    public void kd(UserInfoKS r4) {
        if (this.z == false) goto L5;
        od(r4);
        return;
    L5:
        u.X(new d(this, r4), 600);
    }

    protected void od(UserInfoKS r2) {
        if (this.p != r2) goto L5;
        return;
    L5:
        if (r2 == null) goto L11;
        this.p = r2;
        this.o.d(r2);
        if (this.q != null) goto L9;
        this.q = ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p0();
    L9:
        this.o.d(this.q);
        return;
    }

    @KvoMethodAnnotation(name = "avatar", sourceClass = UserInfoKS.class, thread = 1)
    public void onAvatarUpdate(com.yy.base.event.kvo.b r3) {
        HeadFrameImageView r4 = this.a;
        if (r4 == null) goto L14;
        com.yy.base.imageloader.g.R(r4.getCircleImageView(), this.p.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(this.p.sex));
        if (this.b == null) goto L15;
        String r5 = this.p.avatar;
        if (r5 != null) goto L9;
    L11:
        RecycleImageView r6 = this.b;
        int r0 = 8;
    L12:
        r6.setVisibility(r0);
        this.c.setVisibility(r0);
        return;
    L9:
        if (r5.contains("guest") == false) goto L11;
        r6 = this.b;
        r0 = 0;
        goto L12
    L15:
        return;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r9) {
        Cc();
        int r0 = r9.getId();
        if (r0 == R.id.drawer_head_icon) goto L139;
        if (r0 == R.id.ivAvatarShadow) goto L139;
        if (r0 != R.id.rlyt_update_profile_tip) goto L13;
        if (this.n == null) goto L153;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023793").p("function_id", "complete_click"));
        p r10 = this.n;
    L142:
        r10.eg();
        return;
    L153:
        return;
    L13:
        if (r0 != R.id.drawer_login) goto L18;
        p r11 = this.n;
        if (r11 == null) goto L154;
        r11.us();
        return;
    L154:
        return;
    L18:
        if (r0 != R.id.drawer_share_profile) goto L23;
        p r12 = this.n;
        if (r12 == null) goto L156;
        r12.ms();
        return;
    L156:
        return;
    L23:
        if (r0 != R.id.drawer_my_friend) goto L28;
        p r13 = this.n;
        if (r13 == null) goto L158;
        r13.JK();
        return;
    L158:
        return;
    L28:
        if (r0 != R.id.drawer_invite_friend) goto L32;
        p r14 = this.n;
        if (r14 == null) goto L160;
        r14.w4();
        return;
    L160:
        return;
    L32:
        String r5 = "1";
        if (r0 != R.id.drawer_setting) goto L43;
        p r15 = this.n;
        if (r15 == null) goto L37;
        r15.Hi();
    L37:
        com.yy.yylite.commonbase.hiido.a r16 = com.yy.yylite.commonbase.hiido.a.o().d("20023807").p("function_id", "settings_but_click");
        if (Kc() == true) goto L41;
        r5 = "0";
    L41:
        com.yy.yylite.commonbase.hiido.a r17 = r16.p("red_status", r5);
    L151:
        com.yy.yylite.commonbase.hiido.i.O(r17);
        return;
    L43:
        if (r0 != R.id.drawer_feedback) goto L48;
        p r18 = this.n;
        if (r18 == null) goto L162;
        r18.h0();
        return;
    L162:
        return;
    L48:
        if (r0 != R.id.drawer_family) goto L53;
        p r19 = this.n;
        if (r19 == null) goto L164;
        r19.vI();
        return;
    L164:
        return;
    L53:
        if (r0 != R.id.drawer_wallet) goto L59;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60032040").p("function_id", "wallet_status_click").p("show_status", String.valueOf(this.t)));
        p r20 = this.n;
        if (r20 == null) goto L57;
        r20.Mn();
    L57:
        Yc();
        return;
    L59:
        if (r0 != R.id.drawer_env_setting) goto L64;
        p r21 = this.n;
        if (r21 == null) goto L167;
        r21.W4();
        return;
    L167:
        return;
    L64:
        if (r0 != R.id.drawer_report_bug) goto L69;
        p r22 = this.n;
        if (r22 == null) goto L169;
        r22.ol();
        return;
    L169:
        return;
    L69:
        if (r0 != R.id.drawer_remote_debug) goto L74;
        p r23 = this.n;
        if (r23 == null) goto L171;
        r23.C9();
        return;
    L171:
        return;
    L74:
        if (r0 != R.id.drawer_customer_service) goto L79;
        p r24 = this.n;
        if (r24 == null) goto L173;
        r24.dh();
        return;
    L173:
        return;
    L79:
        if (r0 != R.id.drawer_coinsmall) goto L84;
        p r25 = this.n;
        if (r25 == null) goto L175;
        r25.wB();
        return;
    L175:
        return;
    L84:
        if (r0 != R.id.drawer_privilege) goto L89;
        p r26 = this.n;
        if (r26 == null) goto L177;
        r26.uN();
        return;
    L177:
        return;
    L89:
        if (r0 != R.id.drawer_web_diamond) goto L95;
        p r27 = this.n;
        if (r27 == null) goto L93;
        r27.am();
    L93:
        Tc();
        return;
    L95:
        if (r0 != R.id.drawer_quick_game) goto L100;
        p r28 = this.n;
        if (r28 == null) goto L180;
        r28.IG();
        return;
    L180:
        return;
    L100:
        if (r0 != R.id.drawer_privilege_mall) goto L113;
        Object r29 = r9.getTag();
        this.B = false;
        com.yy.hiyo.me.drawer.e r1 = this.F.k().get(Integer.valueOf(R.id.drawer_privilege_mall));
        if (r1 != null) goto L104;
        return;
    L104:
        if (r1.a().w3() == true) goto L107;
        r5 = "2";
    L107:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60032040").p("function_id", "privilege_mall_red_point_click").p("is_red_point", r5));
        r1.a().setRedPointVisible(8);
        if ((r29 instanceof r) == false) goto L183;
        p r2 = this.n;
        if (r2 == null) goto L184;
        r2.Ea((r) r29);
        return;
    L184:
        return;
    L183:
        return;
    L113:
        if (r0 != R.id.drawer_rules) goto L116;
        String r30 = x0.k(R.string.short_tips_rules_and_policies);
        WebEnvSettings r3 = new WebEnvSettings();
        r3.url = UriProvider.T0("myMenu");
        r3.enableTranslucent = true;
        r3.title = r30;
        ((h0) ServiceManagerProxy.getService(h0.class)).loadUrl(r3);
        return;
    L116:
        if (r0 != R.id.drawer_user_lv) goto L121;
        p r31 = this.n;
        if (r31 == null) goto L187;
    L119:
        r31.Ue();
        return;
    L187:
        return;
    L121:
        if (r0 != R.id.drawer_fans_club) goto L125;
        p r32 = this.n;
        if (r32 == null) goto L189;
        r32.vJ();
        return;
    L189:
        return;
    L125:
        if (r0 != R.id.drawer_rules) goto L129;
        p r33 = this.n;
        if (r33 == null) goto L191;
        r33.Lp();
        return;
    L191:
        return;
    L129:
        if (r0 != R.id.drawer_user_lv) goto L134;
        r31 = this.n;
        if (r31 != null) goto L119;
        return;
    L134:
        if (r0 != R.id.drawer_ad_remove) goto L194;
        p r34 = this.n;
        if (r34 == null) goto L195;
        r34.oA();
        return;
    L195:
        return;
    L194:
        return;
    L139:
        if (this.r == false) goto L143;
        r10 = this.n;
        if (r10 != null) goto L142;
        return;
    L143:
        UserInfoKS r4 = this.p;
        if (r4 != null) goto L147;
        return;
    L147:
        if (r4.avatar.contains("guest") == false) goto L150;
        Sc();
        return;
    L150:
        Message r6 = Message.obtain();
        Bundle r7 = new Bundle();
        r7.putLong("uid", com.yy.appbase.account.b.n());
        r7.putInt("index", 0);
        ArrayList<String> r8 = new ArrayList();
        r8.add(this.p.avatar);
        r7.putStringArrayList("photo_list", r8);
        com.yy.hiyo.camera.base.b.a.e(r9);
        r7.putParcelable("view_dimension", new ViewDimension(r9));
        r7.putBoolean("add_water_mark", true);
        r7.putInt("from_entrance", 5);
        r6.what = com.yy.framework.core.d.OPEN_WINDOW_PHOTO;
        r6.setData(r7);
        v.r().v(r6);
        r17 = com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "per_avatar_click");
        goto L151
    }

    @KvoMethodAnnotation(name = "isGoldCountry", sourceClass = GameCoinStateData.class, thread = 1)
    public void onCoinCountryChanged(com.yy.base.event.kvo.b r1) {
        ad((GameCoinStateData) r1.t());
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.o.a();
    }

    @KvoMethodAnnotation(name = "gameCoinCount", sourceClass = GameCoinStateData.class, thread = 1)
    public void onGameCoinCountChanged(com.yy.base.event.kvo.b r1) {
        ad((GameCoinStateData) r1.t());
    }

    @KvoMethodAnnotation(name = "headFrameType", sourceClass = HeadFrameType.class)
    public void onHeadFrameTypeUpdate(com.yy.base.event.kvo.b r4) {
        if (this.a != null) goto L5;
        return;
    L5:
        if (this.n == null) goto L12;
        int r5 = (int) ((HeadFrameType) r4.t()).headFrameType;
        String r0 = this.n.A(r5);
        if (r0.endsWith(".svga") == true) goto L9;
        x1.s(75);
    L9:
        this.a.Ic(r0, new e(this, r5));
        return;
    }

    @KvoMethodAnnotation(name = "nick", sourceClass = UserInfoKS.class, thread = 1)
    public void onNickUpdate(com.yy.base.event.kvo.b r2) {
        TextView r3 = this.d;
        if (r3 == null) goto L6;
        r3.setText(this.p.nick);
        return;
    }

    @KvoMethodAnnotation(name = "sex", sourceClass = UserInfoKS.class)
    public void onSexUpdate(com.yy.base.event.kvo.b r2) {
        UserInfoKS r3 = this.p;
        if (r3 == null) goto L6;
        d1.w("myself_sex", r3.sex);
        return;
    }

    @KvoMethodAnnotation(name = "vid", sourceClass = UserInfoKS.class, thread = 1)
    public void onVidUpdate(com.yy.base.event.kvo.b r4) {
        this.A.setText(p1.o("ID:%s", new Object[]{Long.valueOf(this.p.vid)}));
    }

    @Override // com.yy.hiyo.me.drawer.n
    public void p6(@Nullable GetActivityBannerInfoRsp r7, @Nullable com.yy.appbase.common.c r8) {
        if (r7 == null) goto L21;
        ActivityBannerInfo r0 = r7.info;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.type.intValue() != ActivityType.FirstRechargeActivity.getValue()) goto L11;
        int r1 = 2;
    L9:
        this.t = r1;
    L13:
        com.yy.hiyo.me.drawer.e r2 = this.F.k().get(Integer.valueOf(R.id.drawer_wallet));
        if (r2 != null) goto L16;
        return;
    L16:
        DrawerOptionView r3 = r2.a();
        int r4 = r7.info.pic_type.intValue();
        ActivityBannerInfo r5 = r7.info;
        r3.D3(r4, r5.pic_url, r5.pic_width.intValue(), r7.info.pic_height.intValue());
        if (r7.info.countdown_remain_seconds.intValue() <= 0) goto L19;
        r2.a().B3(r7.info.countdown_remain_seconds.intValue(), r8);
        return;
    L19:
        r2.a().J3(r7.info.title, 0);
        return;
    L11:
        if (r7.info.type.intValue() != ActivityType.LimitPack.getValue()) goto L13;
        r1 = 3;
        goto L9
    }

    public void pd(boolean r4) {
        if (this.z == false) goto L5;
        qd(r4);
        return;
    L5:
        u.X(new i(this, r4), 600);
    }

    public void setCoinsMallRedPoint(int r3) {
        com.yy.hiyo.me.drawer.e r0 = this.F.k().get(Integer.valueOf(R.id.drawer_coinsmall));
        if (r0 != null) goto L5;
        return;
    L5:
        r0.a().setRedPointVisible(r3);
    }

    public void setCustomerSerViceRedPoint(int r3) {
        com.yy.hiyo.me.drawer.e r0 = this.F.k().get(Integer.valueOf(R.id.drawer_customer_service));
        if (r0 != null) goto L5;
        return;
    L5:
        r0.a().setRedPointVisible(r3);
    }

    public void setFamilyRedPoint(int r3) {
        com.yy.hiyo.me.drawer.e r0 = this.F.k().get(Integer.valueOf(R.id.drawer_family));
        if (r0 == null) goto L6;
        r0.a().setRedPointVisible(r3);
        return;
    }

    @Override // com.yy.hiyo.me.drawer.n
    public void setRightActivityHide(int r2) {
        com.yy.hiyo.me.drawer.e r3 = this.F.k().get(Integer.valueOf(r2));
        if (r3 != null) goto L5;
        return;
    L5:
        r3.a().C3();
    }

    public void setSettingRedPoint(int r3) {
        com.yy.hiyo.me.drawer.e r0 = this.F.k().get(Integer.valueOf(R.id.drawer_setting));
        if (r0 != null) goto L5;
        return;
    L5:
        r0.a().setRedPointVisible(r3);
    }

    public void setUpdateProfileTipVisibility(int r2) {
        YYRelativeLayout r0 = this.k;
        if (r0 == null) goto L6;
        r0.setVisibility(r2);
        return;
    }

    void showLoading() {
        this.m.setVisibility(0);
    }

    public void uc() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_home_drawer_page, this, true);
    }

    @Override // com.yy.hiyo.me.drawer.n
    public void w7(GetPersonalCenterInfoRes r7) {
        com.yy.hiyo.me.drawer.e r0 = this.F.k().get(Integer.valueOf(R.id.drawer_user_lv));
        if (r0 == null) goto L12;
        if (r7 != null) goto L7;
        return;
    L7:
        if (r7.desc.isEmpty() == true) goto L9;
        r0.a().J3(r7.desc, 1);
    L10:
        r0.a().H3(r7.exp_pic_url, -1);
        com.yy.base.logger.m.l("HomeDrawerPage", "updateLvInfo lv %s, show_guide %s", new Object[]{r7.level, r7.show_guide});
        d1.u("key_user_tab_red_point", r7.show_guide.booleanValue());
        z.i().l(y.a(a0.o0));
        return;
    L9:
        r0.a().J3(String.format(x0.k(R.string.user_level_lv_prefix), new Object[]{r7.level}), 1);
        goto L10
    }

    @Override // com.yy.hiyo.me.drawer.n
    public void z4(@NonNull List<com.yy.hiyo.me.drawer.j> r6) {
        if (r6.isEmpty() == false) goto L7;
        this.F.m(R.id.drawer_share_gift);
    L5:
        this.F.m(R.id.drawer_integral_task);
    L9:
        Iterator<com.yy.hiyo.me.drawer.j> r7 = r6.iterator();
    L11:
        if (r7.hasNext() == false) goto L25;
        com.yy.hiyo.me.drawer.j r0 = r7.next();
        if (r0.e() == null) goto L11;
        int r1 = r0.e().intValue();
        if (r1 <= 0) goto L11;
        Ic(r0, r1);
        com.yy.hiyo.me.drawer.e r2 = this.F.k().get(Integer.valueOf(r1));
        if (r2 == null) goto L11;
        r2.a().setLeftIcon(r0.h());
        r2.a().setDesc(r0.i());
        r2.a().J3(r0.d(), 1);
        r2.a().setRightActPic(r0.k());
        DrawerOptionView r3 = r2.a();
        if (r0.j() == false) goto L23;
        int r4 = 0;
    L24:
        r3.setRedPointVisible(r4);
        goto L11
    L23:
        r4 = 8;
        goto L24
    L25:
        ((com.yy.hiyo.me.base.a) ServiceManagerProxy.getService(com.yy.hiyo.me.base.a.class)).k().getTabStatus().getRedDotData().setRedDotCount(com.yy.hiyo.me.a.a.e());
        return;
    L7:
        if (r6.size() != 1) goto L9;
        goto L9
    }
}
