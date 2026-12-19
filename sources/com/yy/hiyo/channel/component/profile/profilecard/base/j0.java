package com.yy.hiyo.channel.component.profile.profilecard.base;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.duowan.hiyo.dress.base.bean.DressUpListInfo;
import com.live.party.R;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.c3;
import com.yy.appbase.unifyconfig.config.d3;
import com.yy.appbase.unifyconfig.config.o3;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.base.bean.UserTagLocation;
import com.yy.hiyo.channel.base.bean.UserTagSource;
import com.yy.hiyo.channel.base.bean.e2;
import com.yy.hiyo.channel.base.widget.UserTagsLayout;
import com.yy.hiyo.channel.component.profile.profilecard.spacelevel.SpaceRoomProfileCardLevelView;
import com.yy.hiyo.channel.component.profile.profilecard.widget.DriveInfoView;
import com.yy.hiyo.channel.component.profile.profilecard.widget.HorFunctionListView;
import com.yy.hiyo.channel.component.profile.profilecard.widget.ProfileCardGiftWallView;
import com.yy.hiyo.channel.component.profile.profilecard.widget.ProfileCardMedalsView;
import com.yy.hiyo.channel.component.profile.profilecard.widget.ProfileCardWishListView;
import com.yy.hiyo.channel.component.profile.profilecard.widget.ProfileFamilyView;
import com.yy.hiyo.channel.component.profile.profilecard.widget.ProfileSymbolView;
import com.yy.hiyo.channel.module.recommend.base.widget.MaxHeightScrollView;
import com.yy.hiyo.channel.x2;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.YYPlaceHolderView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.ihago.growth.srv.influence.CAchieveInfo;
import net.ihago.money.api.dressup.EGender;
import net.ihago.money.api.usercard.ECardType;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class j0 implements com.yy.framework.core.ui.dialog.frame.f, ProfileFamilyView.a {
    private ProfileCardMedalsView A;
    private ProfileCardGiftWallView B;
    private ProfileCardWishListView C;
    private YYView D;
    private LinearLayout E;
    private YYTextView F;
    private LinearLayout G;
    private YYTextView H;
    private RecycleImageView I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private YYFrameLayout f938J;
    private YYLinearLayout K;
    private YYFrameLayout L;
    private YYTextView M;
    private RecycleImageView N;
    private RecycleImageView O;
    private YYTextView P;
    private ViewGroup Q;
    private com.yy.hiyo.channel.component.profile.fanslv.b R;
    private UserTagsLayout S;
    private YYTextView T;
    private Animation U;
    private YYSvgaImageView V;
    private YYSvgaImageView W;
    private View X;
    private RecycleImageView Y;
    private ProfileFamilyView Z;
    private final Context a;
    private ProfileCpView a0;
    private final o b;
    private YYPlaceHolderView b0;
    private View c;
    private YYPlaceHolderView c0;
    private HeadFrameImageView d;
    private com.yy.hiyo.channel.component.profile.profilecard.widget.g d0;
    private SpaceRoomProfileCardLevelView e0;
    private YYSvgaImageView f;
    private YYPlaceHolderView f0;
    private YYView g;
    private Dialog g0;
    private YYTextView h;
    private View h0;
    private RecycleImageView i;
    private View i0;
    private YYTextView j;
    private MaxHeightScrollView j0;
    private YYImageView k;
    private HagoOfficialLabel k0;
    private YYTextView l;
    private YYPlaceHolderView l0;
    private YYTextView m;
    private YYPlaceHolderView m0;
    private RecycleImageView n;
    private n n0;
    private YYTextView o;
    private YYLinearLayout o0;
    private RecycleImageView p;
    private YYLinearLayout p0;
    private YYTextView q;
    private YYLinearLayout q0;
    private YYLinearLayout r;
    private ProfileSymbolView r0;
    private HorFunctionListView s;
    boolean s0;
    private HorFunctionListView t;
    boolean t0;
    private HorFunctionListView u;
    public View v;
    private YYTextView w;
    private YYTextView x;
    private HorFunctionListView y;
    private final p0 z;

    class a implements View.OnClickListener {
        final /* synthetic */ long a;
        final /* synthetic */ com.yy.hiyo.cp.base.bean.g b;
        final /* synthetic */ j0 c;

        a(j0 r1, long r2, com.yy.hiyo.cp.base.bean.g r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (j0.o(this.c) == null) goto L5;
            j0.o(this.c).dismiss();
        L5:
            com.yy.hiyo.channel.cbase.channelhiido.a.a.r1(this.a);
            ((com.yy.appbase.service.i0) ServiceManagerProxy.getService(com.yy.appbase.service.i0.class)).nO(this.b.g());
        }
    }

    class b implements Function1<String, Unit> {
        final /* synthetic */ o0 a;
        final /* synthetic */ j0 b;

        b(j0 r1, o0 r2) {
            this.b = r1;
            this.a = r2;
        }

        public Unit a(String r2) {
            o0 r0 = this.a;
            if (r0 == null) goto L7;
            r0.a(r2);
            return null;
        L7:
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String r1) {
            return a(r1);
        }
    }

    class c implements com.yy.appbase.service.callback.d {
        final /* synthetic */ j0 a;

        c(j0 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.d
        public void a(boolean r2) {
            if (r2 == false) goto L4;
            HagoOfficialLabel r3 = j0.w(this.a);
            int r0 = 0;
        L5:
            r3.setVisibility(r0);
            return;
        L4:
            r3 = j0.w(this.a);
            r0 = 8;
            goto L5
        }

        @Override // com.yy.appbase.service.callback.d
        public void onFailed() {
            j0.w(this.a).setVisibility(8);
        }
    }

    class d implements View.OnClickListener {
        final /* synthetic */ long a;
        final /* synthetic */ int b;
        final /* synthetic */ long c;
        final /* synthetic */ j0 d;

        d(j0 r1, long r2, int r4, long r5) {
            this.d = r1;
            this.a = r2;
            this.b = r4;
            this.c = r5;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r6) {
            if (j0.t(this.d) == null) goto L10;
            o r7 = j0.t(this.d);
            if (this.a <= 0) goto L7;
            boolean r0 = true;
        L8:
            r7.W0(r0, this.b, this.c);
            return;
        L7:
            r0 = false;
            goto L8
        }
    }

    class e implements com.yy.hiyo.channel.base.callback.o {
        final /* synthetic */ Dialog a;
        final /* synthetic */ j0 b;

        e(j0 r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.callback.o
        public void a(int r1) {
            this.a.dismiss();
        }
    }

    class f implements com.yy.hiyo.channel.component.profile.profilecard.spacelevel.a {
        final /* synthetic */ j0 a;

        f(j0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.spacelevel.a
        public void a() {
            if (j0.o(this.a) == null) goto L6;
            j0.o(this.a).dismiss();
            return;
        }
    }

    class g implements Runnable {
        final /* synthetic */ j0 a;

        g(j0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            j0 r0 = this.a;
            j0.q(r0, AnimationUtils.loadAnimation(j0.r(r0), R.anim.profile_avatar_shake));
            j0.s(this.a).startAnimation(j0.p(this.a));
            if (j0.t(this.a) == null) goto L6;
            com.yy.base.logger.m.m("ProfileCardDialog", "onAvatarGuideShow", new Object[0]);
            j0.t(this.a).V0();
            return;
        }
    }

    class h implements Runnable {
        final /* synthetic */ Drawable a;
        final /* synthetic */ j0 b;

        h(j0 r1, Drawable r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            j0.u(this.b).setBackgroundDrawable(this.a);
        }
    }

    class i implements kotlin.jvm.functions.n<Integer, String, List<DressUpListInfo>, Unit> {
        final /* synthetic */ UserInfoKS a;
        final /* synthetic */ d3 b;
        final /* synthetic */ j0 c;

        i(j0 r1, UserInfoKS r2, d3 r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public Unit a(Integer r3, String r4, List<DressUpListInfo> r5) {
            com.yy.base.logger.m.l("ProfileCardDialog", "setAvatar code: " + r3 + ", msg: " + r4, new Object[0]);
            if (com.yy.base.utils.r.f(r5) == false) goto L6;
            com.yy.base.logger.m.d("ProfileCardDialog", "setAvatar failed list is null", new Object[0]);
        L5:
            com.yy.base.imageloader.g.Z(com.yy.appbase.ui.utils.b.a(this.a.sex), j0.s(this.c).getCircleImageView(), com.yy.base.imageloader.d.a());
            return null;
        L6:
            DressUpListInfo r6 = r5.get(0);
            if (r6 == null) goto L23;
            com.yy.base.logger.m.l("ProfileCardDialog", "setAvatar gender: " + r6.getGender(), new Object[0]);
            if (r6.getGender() != EGender.GENDER_MAN.getValue()) goto L13;
            o3 r7 = this.b.b();
        L11:
            String r8 = r7.a();
            if (TextUtils.isEmpty(r8) == false) goto L19;
            com.yy.base.logger.m.d("ProfileCardDialog", "setAvatar url is null", new Object[0]);
            goto L5
        L19:
            com.yy.base.imageloader.g.D(j0.s(this.c).getCircleImageView(), r8, 75, 75, com.yy.appbase.ui.utils.b.a(this.a.sex));
            return null;
        L13:
            if (this.a.sex != EGender.GENDER_WOMEN.getValue()) goto L15;
            r7 = this.b.a();
            goto L11
        L15:
            r7 = this.b.c();
            goto L11
        L23:
            return null;
        }

        @Override // kotlin.jvm.functions.n
        public /* bridge */ /* synthetic */ Unit invoke(Integer r1, String r2, List<DressUpListInfo> r3) {
            return a(r1, r2, r3);
        }
    }

    class j implements View.OnClickListener {
        final /* synthetic */ j0 a;

        j(j0 r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            j0 r0 = this.a;
            if (r0.s0 == false) goto L8;
            com.yy.hiyo.user.base.service.a r5 = (com.yy.hiyo.user.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.user.base.service.a.class);
            if (r5 == null) goto L14;
            com.yy.framework.core.ui.dialog.frame.h r1 = new com.yy.framework.core.ui.dialog.frame.h(j0.r(this.a));
            r1.x(r5.rM(new com.yy.hiyo.user.base.basic.c(), r1, 3));
            return;
        L14:
            return;
        L8:
            if (r0.t0 == false) goto L12;
            com.yy.hiyo.user.base.service.a r6 = (com.yy.hiyo.user.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.user.base.service.a.class);
            if (r6 == null) goto L16;
            r6.Aq(new com.yy.hiyo.user.base.basic.b());
            return;
        L16:
            return;
        L12:
            j0.t(r0).Y0();
        }
    }

    class k implements View.OnClickListener {
        final /* synthetic */ String a;
        final /* synthetic */ j0 b;

        k(j0 r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (j0.t(this.b) == null) goto L6;
            j0.t(this.b).a1(this.a);
            return;
        }
    }

    class l implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ j0 a;

        l(j0 r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(com.opensource.svgaplayer.z r2) {
            j0.v(this.a).G(0, false);
        }
    }

    class m implements com.opensource.svgaplayer.e {
        final /* synthetic */ j0 a;

        m(j0 r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
            j0.v(this.a).I();
            j0.v(this.a).setVisibility(8);
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    public j0(@NonNull Context r1, @NonNull p0 r2, @NonNull o r3) {
        this.a = r1;
        this.z = r2;
        this.b = r3;
    }

    private void A() {
        if (this.t != null) goto L5;
        return;
    L5:
        List<HorFunctionListView.b> r0 = this.z.g();
        if (com.yy.base.utils.r.f(r0) == false) goto L8;
        this.t.setVisibility(8);
        return;
    L8:
        this.t.setVisibility(0);
        this.t.setData(r0);
    }

    private void C(Dialog r4) {
        Window r0 = r4.getWindow();
        WindowManager.LayoutParams r1 = r0.getAttributes();
        r1.gravity = 80;
        r1.width = -1;
        r1.horizontalMargin = 0.0f;
        r1.verticalMargin = 0.0f;
        r0.setAttributes(r1);
        r0.getDecorView().setPadding(0, 0, 0, 0);
        r0.setWindowAnimations(R.style.bottom_dialog_anim);
        r4.setOnDismissListener(new b0(this));
    }

    private void D() {
        if (this.B != null) goto L5;
        return;
    L5:
        boolean r0 = this.z.b();
        int r1 = 0;
        if (r0 == false) goto L8;
        this.h0.setVisibility(0);
    L8:
        YYView r2 = this.D;
        if (r0 == true) goto L11;
    L13:
        int r4 = 8;
    L14:
        r2.setVisibility(r4);
        ProfileCardGiftWallView r3 = this.B;
        if (r0 == true) goto L18;
        r1 = 8;
    L18:
        r3.setVisibility(r1);
        return;
    L11:
        if (this.z.j() == false) goto L13;
        r4 = 0;
        goto L14
    }

    private void E() {
        t r0 = this.z.i();
        if (r0.a == false) goto L8;
        this.i.setVisibility(0);
        this.i.setImageResource(r0.b);
        this.i.setOnClickListener(r0.f);
        if (this.i.getLayoutParams() == null) goto L7;
        ViewGroup.LayoutParams r1 = this.i.getLayoutParams();
        r1.width = r0.c;
        ViewGroup.LayoutParams r2 = this.i.getLayoutParams();
        r2.height = r0.d;
        this.i.requestLayout();
    L7:
        this.j.setOnClickListener(r0.f);
        this.j.setText(r0.e);
        this.j.setVisibility(0);
        return;
    L8:
        this.i.setVisibility(8);
        this.j.setVisibility(8);
    }

    private void F() {
        if (this.s != null) goto L5;
        return;
    L5:
        List<HorFunctionListView.b> r0 = this.z.p();
        if (com.yy.base.utils.r.f(r0) == false) goto L8;
        this.s.setVisibility(8);
        return;
    L8:
        this.s.setVisibility(0);
        this.s.setData(r0);
    }

    private void G() {
        if (this.A != null) goto L5;
        return;
    L5:
        boolean r0 = this.z.j();
        int r1 = 0;
        if (r0 == false) goto L8;
        this.h0.setVisibility(0);
    L8:
        ProfileCardMedalsView r2 = this.A;
        if (r0 == true) goto L12;
        r1 = 8;
    L12:
        r2.setVisibility(r1);
    }

    private void I() {
        if (this.z.h() == false) goto L5;
        this.k.setVisibility(0);
        this.l.setVisibility(0);
        this.w.setVisibility(8);
        YYTextView r0 = this.x;
    L6:
        r0.setVisibility(8);
        return;
    L5:
        this.k.setVisibility(8);
        r0 = this.l;
        goto L6
    }

    private void J() {
        E();
        F();
        A();
        B();
        H();
        I();
        D();
        G();
        int r0 = (int) (((double) a1.f().m()) * 0.853d);
        ViewGroup.LayoutParams r1 = this.W.getLayoutParams();
        r1.height = r0;
        if ((r1 instanceof RelativeLayout.LayoutParams) == false) goto L5;
        int r5 = (int) (((double) (-r0)) * 0.153d);
        ((RelativeLayout.LayoutParams) r1).topMargin = r5;
    L5:
        this.W.setLayoutParams(r1);
        ViewGroup.LayoutParams r2 = this.V.getLayoutParams();
        r2.height = r0;
        if ((r2 instanceof RelativeLayout.LayoutParams) == false) goto L8;
        int r3 = (int) (((double) (-r0)) * 0.153d);
        ((RelativeLayout.LayoutParams) r2).topMargin = r3;
    L8:
        this.V.setLayoutParams(r2);
        this.g.setOnClickListener(new c0(this));
        if (this.z.d() == false) goto L11;
        com.yy.base.taskexecutor.u.X(new g(this), 500);
    L11:
        this.d.setOnClickListener(new d0(this));
        this.k.setOnClickListener(new e0(this));
        this.l.setOnClickListener(new f0(this));
        this.w.setOnClickListener(new g0(this));
        this.x.setOnClickListener(new h0(this));
        p0 r4 = this.z;
        if (r4 == null) goto L14;
        r4.c();
    L14:
        t0();
        this.e0.X(this.z.k());
        this.r0.s3(this.z.k().b);
    }

    private /* synthetic */ void K(View r2) {
        this.b.S0(this.R);
    }

    private /* synthetic */ Unit L() {
        Dialog r0 = this.g0;
        if (r0 == null) goto L7;
        r0.dismiss();
        return null;
    L7:
        return null;
    }

    private /* synthetic */ void M(DialogInterface r1) {
        Y();
    }

    private /* synthetic */ void N(View r1) {
        this.b.T();
    }

    private /* synthetic */ void O(View r1) {
        this.b.S();
    }

    private /* synthetic */ void P(View r1) {
        this.b.Z0();
    }

    private /* synthetic */ void Q(View r1) {
        this.b.Z0();
    }

    private /* synthetic */ void R(View r1) {
        this.b.L0();
    }

    private /* synthetic */ void S(View r1) {
        this.b.L0();
    }

    private /* synthetic */ Unit T(CAchieveInfo r2) {
        this.g0.dismiss();
        ((com.yy.appbase.service.i0) ServiceManagerProxy.getService(com.yy.appbase.service.i0.class)).nO(r2.jump_url);
        return Unit.a;
    }

    private /* synthetic */ void U(View r1) {
        this.b.X0();
    }

    private /* synthetic */ void V(com.yy.hiyo.channel.component.profile.giftwall.a r1, View r2) {
        com.yy.hiyo.channel.cbase.channelhiido.a.a.W1();
        o r3 = this.b;
        if (r3 == null) goto L6;
        r3.N0(r1.c());
        return;
    }

    private /* synthetic */ void W(long r3, String r5, View r6) {
        o r7 = this.b;
        if (r7 == null) goto L6;
        r7.U0(r3);
    L6:
        if (com.yy.appbase.account.b.n() == r3) goto L8;
        String r4 = "1";
    L9:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131092").p("function_id", "card_wish_list_entry_click").p("gid", r5).p("uid_type", r4));
        return;
    L8:
        r4 = "0";
        goto L9
    }

    private void X(String r2, int r3, YYSvgaImageView r4) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        if (com.yy.base.imageloader.o.n(r2) == false) goto L7;
        com.yy.base.imageloader.g.C(r4, r2, w0.k(a1.f().m()), w0.k(r3));
        return;
    L7:
        com.yy.framework.core.ui.svga.i.m(r4, r2, true);
    }

    private void Y() {
        Animation r0 = this.U;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        this.z.a();
        YYSvgaImageView r1 = this.f;
        if (r1 != null) goto L8;
        return;
    L8:
        if (r1.m() == false) goto L12;
        this.f.I();
        return;
    }

    private List<e2> Z(List<e2> r8) {
        if (r8 == null) goto L22;
        if (r8.size() <= 0) goto L22;
        e2 r0 = null;
        Iterator<e2> r1 = r8.iterator();
        int r2 = 0;
        int r3 = 0;
    L8:
        if (r1.hasNext() == false) goto L18;
        e2 r4 = r1.next();
        if (r4.e() == false) goto L13;
        r0 = r4;
    L13:
        if (r4.a() != ECardType.CARD_TYPE_VIP.getValue()) goto L15;
    L16:
        r2 = r3;
    L17:
        r3 = r3 + 1;
        goto L8
    L15:
        if (r4.a() != ECardType.CARD_TYPE_USER_GROWTH.getValue()) goto L17;
    L18:
        if (r0 == null) goto L20;
        r8.remove(r0);
        r8.add(r2, r0);
    L20:
        return r8;
    L22:
        return new ArrayList();
    }

    private void a0(UserInfoKS r5, ProfileCardStyle r6) {
        if (this.d != null) goto L7;
        com.yy.base.logger.m.d("ProfileCardDialog", "setAvatar view is null", new Object[0]);
        return;
    L7:
        if (r6 == ProfileCardStyle.THREE_DIMEN_ROOM) goto L10;
        int r7 = a1.f().b(75);
        com.yy.base.imageloader.g.s0(this.d.getCircleImageView(), r5.avatar).w(false).p(com.yy.appbase.ui.utils.b.a(r5.sex)).y(r7, r7).m();
        return;
    L10:
        if (TextUtils.isEmpty(r5.avatar3d) == false) goto L15;
        com.yy.base.logger.m.l("ProfileCardDialog", "setAvatar 3d avatar is null", new Object[0]);
        com.yy.appbase.unifyconfig.config.a r8 = UnifyConfig.INSTANCE.getConfigData(BssCode.DEFAULT_GENDER_DRESS);
        if ((r8 instanceof c3) == false) goto L14;
        d3 r9 = ((c3) r8).a();
        ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).Xz("", Collections.singletonList(Long.valueOf(r5.uid)), true, new i(this, r5, r9));
        return;
    L14:
        com.yy.base.logger.m.d("ProfileCardDialog", "setAvatar config is null", new Object[0]);
        com.yy.base.imageloader.g.Z(com.yy.appbase.ui.utils.b.a(r5.sex), this.d.getCircleImageView(), com.yy.base.imageloader.d.a());
        return;
    L15:
        com.yy.base.imageloader.g.D(this.d.getCircleImageView(), r5.avatar3d, 75, 75, com.yy.appbase.ui.utils.b.a(r5.sex));
    }

    public static /* synthetic */ void b(j0 r0, com.yy.hiyo.channel.component.profile.giftwall.a r1, View r2) {
        r0.V(r1, r2);
    }

    private void b0(UserInfoKS r7, ProfileCardStyle r8) {
        YYTextView r0 = this.o;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r7.hideLocation != 1) goto L8;
        r0.setVisibility(8);
        this.n.setVisibility(8);
    L13:
        if (r8 != ProfileCardStyle.THREE_DIMEN_ROOM) goto L18;
        this.o.setTextSize(12.0f);
        this.o.setTextColor(-6710887);
        this.n.setImageResource(R.drawable.filter_split);
        if (this.n.getLayoutParams() == null) goto L19;
        ViewGroup.LayoutParams r9 = this.n.getLayoutParams();
        r9.width = w0.d(1.0f);
        ViewGroup.LayoutParams r10 = this.n.getLayoutParams();
        r10.height = w0.d(10.0f);
        this.n.requestLayout();
        return;
    L19:
        return;
    L18:
        return;
    L8:
        r0.setVisibility(0);
        this.n.setVisibility(0);
        if (p1.E(r7.lastLoginLocation) == true) goto L11;
        this.o.setText(r7.lastLoginLocation);
        goto L13
    L11:
        this.o.setText(x0.k(R.string.profile_no_location));
        goto L13
    }

    public static /* synthetic */ void c(j0 r0, long r1, String r3, View r4) {
        r0.W(r1, r3, r4);
    }

    public static /* synthetic */ void d(j0 r0, View r1) {
        r0.O(r1);
    }

    private void d0(UserInfoKS r5) {
        if (this.I == null) goto L12;
        if (r5 == null) goto L15;
        String r0 = com.yy.hiyo.channel.base.utils.m.a.a(r5.country);
        if (p1.G(r0) == false) goto L13;
        this.I.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.I, r0);
        if (r5.hideLocation != 1) goto L14;
        LinearLayout.LayoutParams r6 = (LinearLayout.LayoutParams) this.f938J.getLayoutParams();
        r6.setMarginStart(w0.d(5.0f));
        this.f938J.setLayoutParams(r6);
        return;
    L14:
        return;
    L13:
        return;
    L15:
        return;
    }

    public static /* synthetic */ Unit e(j0 r0, CAchieveInfo r1) {
        return r0.T(r1);
    }

    private void e0(UserInfoKS r2) {
        YYTextView r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setText(r2.nick);
    }

    public static /* synthetic */ Unit f(j0 r0) {
        return r0.L();
    }

    private void f0(UserInfoKS r13, ProfileCardStyle r14) {
        if (this.m != null) goto L6;
        return;
    L6:
        if (com.yy.appbase.account.b.n() != r13.uid) goto L22;
        if ((r13.flatBit & 3) <= 0) goto L22;
        this.m.setVisibility(8);
        this.G.setVisibility(0);
        com.yy.weight.e.b(this.H, null, null, x0.e(R.drawable.icon_no_userinfo_edit), null);
        this.H.setCompoundDrawablePadding(w0.d(1.0f));
        long r0 = r13.flatBit;
        if ((r0 & 3) != 3) goto L14;
        YYTextView r15 = this.H;
        int r1 = R.string.mini_profile_lack_user_info_tip_age_sex;
    L12:
        r15.setText(x0.k(r1));
    L20:
        this.G.setOnClickListener(new j(this));
        com.yy.hiyo.channel.component.profile.profilecard.helper.b.a.j();
    L40:
        if (r14 != ProfileCardStyle.THREE_DIMEN_ROOM) goto L43;
        this.m.setTextSize(12.0f);
        this.m.setTextColor(-6710887);
        return;
    L43:
        return;
    L14:
        if ((r0 & 1) != 1) goto L17;
        this.t0 = true;
        r15 = this.H;
        r1 = R.string.mini_profile_lack_user_info_tip_age;
        goto L12
    L17:
        if ((r0 & 2) != 2) goto L19;
        this.s0 = true;
        r15 = this.H;
        r1 = R.string.mini_profile_lack_user_info_tip_sex;
        goto L12
    L19:
        this.G.setVisibility(8);
    L22:
        if (com.yy.appbase.account.b.n() == r13.uid) goto L28;
        long r2 = r13.flatBit;
        if (r2 <= 0) goto L28;
        if ((r2 & 2) != 2) goto L28;
        this.m.setVisibility(8);
        this.G.setVisibility(8);
    L28:
        this.m.setVisibility(0);
        this.G.setVisibility(8);
        if (r13.sex != 0) goto L35;
        if (r14 != ProfileCardStyle.THREE_DIMEN_ROOM) goto L33;
        YYTextView r3 = this.m;
        int r4 = R.drawable.icon_female_mini_round;
    L38:
        r3.setCompoundDrawablesWithIntrinsicBounds(x0.e(r4), null, null, null);
        this.m.setText(String.valueOf(com.yy.base.utils.m.e(r13.birthday)));
        goto L40
    L33:
        r3 = this.m;
        r4 = R.drawable.icon_profile_card_female;
        goto L38
    L35:
        if (r14 != ProfileCardStyle.THREE_DIMEN_ROOM) goto L37;
        r3 = this.m;
        r4 = R.drawable.icon_male_mini_round;
        goto L38
    L37:
        r3 = this.m;
        r4 = R.drawable.icon_profile_card_male;
        goto L38
    }

    public static /* synthetic */ void g(j0 r0, View r1) {
        r0.K(r1);
    }

    public static /* synthetic */ void h(j0 r0, View r1) {
        r0.N(r1);
    }

    public static /* synthetic */ void i(j0 r0, View r1) {
        r0.R(r1);
    }

    public static /* synthetic */ void j(j0 r0, DialogInterface r1) {
        r0.M(r1);
    }

    public static /* synthetic */ void k(j0 r0, View r1) {
        r0.U(r1);
    }

    public static /* synthetic */ void l(j0 r0, View r1) {
        r0.P(r1);
    }

    public static /* synthetic */ void m(j0 r0, View r1) {
        r0.Q(r1);
    }

    public static /* synthetic */ void n(j0 r0, View r1) {
        r0.S(r1);
    }

    static /* synthetic */ Dialog o(j0 r0) {
        return r0.g0;
    }

    static /* synthetic */ Animation p(j0 r0) {
        return r0.U;
    }

    static /* synthetic */ Animation q(j0 r0, Animation r1) {
        r0.U = r1;
        return r1;
    }

    static /* synthetic */ Context r(j0 r0) {
        return r0.a;
    }

    static /* synthetic */ HeadFrameImageView s(j0 r0) {
        return r0.d;
    }

    static /* synthetic */ o t(j0 r0) {
        return r0.b;
    }

    static /* synthetic */ RecycleImageView u(j0 r0) {
        return r0.Y;
    }

    static /* synthetic */ YYSvgaImageView v(j0 r0) {
        return r0.f;
    }

    static /* synthetic */ HagoOfficialLabel w(j0 r0) {
        return r0.k0;
    }

    private void x(Dialog r4) {
        this.g0 = r4;
        View r0 = LayoutInflater.from(this.a).inflate(R.layout.dialog_bottom_profile_card_channel, null);
        this.c = r0;
        r4.setContentView(r0);
        this.b0 = (YYPlaceHolderView) this.c.findViewById(R.id.family_data);
        this.c0 = (YYPlaceHolderView) this.c.findViewById(R.id.cp_place_holder);
        this.f0 = (YYPlaceHolderView) this.c.findViewById(R.id.teamup_data);
        this.g = (YYView) this.c.findViewById(R.id.view_top_space);
        YYTextView r1 = (YYTextView) this.c.findViewById(R.id.tv_nick);
        this.h = r1;
        r1.setMaxWidth(w0.i() - w0.d(72.0f));
        YYTextView r2 = (YYTextView) this.c.findViewById(R.id.tv_sex_age);
        this.m = r2;
        FontUtils.FontType r3 = FontUtils.FontType.DINMittelschriftAlternate;
        FontUtils.d(r2, FontUtils.b(r3));
        this.n = (RecycleImageView) this.c.findViewById(R.id.dot);
        YYTextView r5 = (YYTextView) this.c.findViewById(R.id.tv_location);
        this.o = r5;
        FontUtils.d(r5, FontUtils.b(r3));
        this.Y = (RecycleImageView) this.c.findViewById(R.id.iv_status_badge);
        this.i = (RecycleImageView) this.c.findViewById(R.id.iv_left_action);
        this.j = (YYTextView) this.c.findViewById(R.id.profile_report);
        this.d = (HeadFrameImageView) this.c.findViewById(R.id.iv_avatar);
        this.f = (YYSvgaImageView) this.c.findViewById(R.id.follow_icon);
        this.s = (HorFunctionListView) this.c.findViewById(R.id.list_lite_browser);
        this.t = (HorFunctionListView) this.c.findViewById(R.id.list_data);
        this.y = (HorFunctionListView) this.c.findViewById(R.id.list_function);
        this.v = this.c.findViewById(R.id.ll_function);
        this.u = (HorFunctionListView) this.c.findViewById(R.id.list_btn);
        this.k = (YYImageView) this.c.findViewById(R.id.iv_profile_mention);
        this.l = (YYTextView) this.c.findViewById(R.id.tvMention);
        this.p = (RecycleImageView) this.c.findViewById(R.id.iv_role_icon);
        this.q = (YYTextView) this.c.findViewById(R.id.tv_role_name);
        this.r = (YYLinearLayout) this.c.findViewById(R.id.ll_role_info);
        this.w = (YYTextView) this.c.findViewById(R.id.tv_golden_bean);
        this.x = (YYTextView) this.c.findViewById(R.id.tv_supper_bean);
        YYTextView r6 = this.w;
        FontUtils.FontType r7 = FontUtils.FontType.HagoNumber;
        FontUtils.d(r6, FontUtils.b(r7));
        FontUtils.d(this.x, FontUtils.b(r7));
        this.h0 = this.c.findViewById(R.id.gift_medal_container);
        this.i0 = this.c.findViewById(R.id.wishs_container);
        this.A = (ProfileCardMedalsView) this.c.findViewById(R.id.profile_card_medals);
        this.B = (ProfileCardGiftWallView) this.c.findViewById(R.id.profile_gift_wall);
        this.C = (ProfileCardWishListView) this.c.findViewById(R.id.profile_wish_list);
        this.D = (YYView) this.c.findViewById(R.id.gift_divide_line);
        this.E = (LinearLayout) this.c.findViewById(R.id.ll_other_followings);
        this.F = (YYTextView) this.c.findViewById(R.id.tv_other_followings);
        this.G = (LinearLayout) this.c.findViewById(R.id.ll_no_user_info);
        this.H = (YYTextView) this.c.findViewById(R.id.tv_no_user_info);
        this.I = (RecycleImageView) this.c.findViewById(R.id.iv_nation_flag);
        this.f938J = (YYFrameLayout) this.c.findViewById(R.id.layout_nation_flag);
        this.K = (YYLinearLayout) this.c.findViewById(R.id.ll_anchor_level);
        this.L = (YYFrameLayout) this.c.findViewById(R.id.ll_fans_group);
        this.N = (RecycleImageView) this.c.findViewById(R.id.fans_group_icon);
        this.M = (YYTextView) this.c.findViewById(R.id.fans_group_name);
        this.O = (RecycleImageView) this.c.findViewById(R.id.level_icon);
        this.P = (YYTextView) this.c.findViewById(R.id.level_name);
        this.X = this.c.findViewById(R.id.rl_content);
        this.V = (YYSvgaImageView) this.c.findViewById(R.id.imgBodyBg);
        this.W = (YYSvgaImageView) this.c.findViewById(R.id.imgHeadBg);
        this.Q = (ViewGroup) this.c.findViewById(R.id.ll_top);
        this.T = (YYTextView) this.c.findViewById(R.id.tv_channel_nick);
        UserTagsLayout r8 = (UserTagsLayout) this.c.findViewById(R.id.userTagLayout);
        this.S = r8;
        r8.setClickSource(UserTagSource.MINI_USER_CARD);
        this.S.setOnItemClickListener(new e(this, r4));
        this.L.setOnClickListener(new i0(this));
        MaxHeightScrollView r9 = (MaxHeightScrollView) this.c.findViewById(R.id.mh_sl_info);
        this.j0 = r9;
        r9.setMaxHeight(w0.d(270.0f));
        this.k0 = (HagoOfficialLabel) this.c.findViewById(R.id.hagoOfficial);
        this.m0 = (YYPlaceHolderView) this.c.findViewById(R.id.drive_container);
        this.l0 = (YYPlaceHolderView) this.c.findViewById(R.id.achievement_info);
        this.o0 = (YYLinearLayout) this.c.findViewById(R.id.ll_nick);
        this.p0 = (YYLinearLayout) this.c.findViewById(R.id.ll_user_info);
        this.q0 = (YYLinearLayout) this.c.findViewById(R.id.bottomViewContainer);
        SpaceRoomProfileCardLevelView r10 = (SpaceRoomProfileCardLevelView) this.c.findViewById(R.id.dbpcc_space_level);
        this.e0 = r10;
        r10.setListener(new f(this));
        ProfileSymbolView r11 = (ProfileSymbolView) this.c.findViewById(R.id.symbolView);
        this.r0 = r11;
        r11.setOnClickListener(new x(this));
    }

    private List<e2> y(List<e2> r6) {
        if (r6 == null) goto L20;
        if (r6.size() <= 0) goto L20;
        e2 r0 = null;
        Iterator<e2> r1 = r6.iterator();
    L8:
        if (r1.hasNext() == false) goto L16;
        e2 r2 = r1.next();
        if (r2.a() != ECardType.CARD_TYPE_FAMILY_MEDAL.getValue()) goto L8;
        com.yy.hiyo.channel.base.service.j r3 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r2.c());
        if (r3 == null) goto L8;
        if (r3.E3().k0().getFuncScore() == true) goto L8;
        r0 = r2;
        goto L8
    L16:
        if (r0 == null) goto L18;
        r6.remove(r0);
    L18:
        return r6;
    L20:
        return new ArrayList();
    }

    public void A0(UserInfoKS r1, ProfileCardStyle r2) {
        if (r1 != null) goto L4;
        return;
    L4:
        a0(r1, r2);
        e0(r1);
        b0(r1, r2);
        f0(r1, r2);
        d0(r1);
        B0(r2);
    }

    public void B() {
        List<HorFunctionListView.b> r0 = this.z.e();
        this.u.setData(r0);
        this.u.getLayoutParams().width = -1;
        if (com.yy.base.utils.r.f(r0) == false) goto L5;
        HorFunctionListView r1 = this.u;
        int r2 = 8;
    L6:
        r1.setVisibility(r2);
        return;
    L5:
        r1 = this.u;
        r2 = 0;
        goto L6
    }

    public void B0(ProfileCardStyle r3) {
        if (r3 != ProfileCardStyle.THREE_DIMEN_ROOM) goto L29;
        this.s.setVisibility(8);
        YYLinearLayout r4 = this.o0;
        if (r4 == null) goto L12;
        if (r4.getLayoutParams() == null) goto L12;
        if ((this.o0.getLayoutParams() instanceof RelativeLayout.LayoutParams) == false) goto L12;
        RelativeLayout.LayoutParams r5 = (RelativeLayout.LayoutParams) this.o0.getLayoutParams();
        r5.topMargin = w0.d(56.0f);
    L12:
        if (this.p0 != null) goto L14;
        return;
    L14:
        if (this.S.getLayoutParams() == null) goto L19;
        if ((this.S.getLayoutParams() instanceof RelativeLayout.LayoutParams) == false) goto L19;
        RelativeLayout.LayoutParams r6 = (RelativeLayout.LayoutParams) this.S.getLayoutParams();
        r6.topMargin = w0.d(0.0f);
    L19:
        if (this.Q.getLayoutParams() == null) goto L24;
        if ((this.Q.getLayoutParams() instanceof RelativeLayout.LayoutParams) == false) goto L24;
        RelativeLayout.LayoutParams r7 = (RelativeLayout.LayoutParams) this.Q.getLayoutParams();
        r7.topMargin = w0.d(0.0f);
    L24:
        if (this.p0.getLayoutParams() != null) goto L26;
        return;
    L26:
        if ((this.p0.getLayoutParams() instanceof RelativeLayout.LayoutParams) == false) goto L32;
        RelativeLayout.LayoutParams r8 = (RelativeLayout.LayoutParams) this.p0.getLayoutParams();
        r8.topMargin = w0.d(8.0f);
        return;
    L32:
        return;
    }

    public void C0(List<String> r7, final long r8) {
        if (this.C != null) goto L6;
        return;
    L6:
        if (r7.size() <= 0) goto L8;
        boolean r0 = true;
    L9:
        ProfileCardWishListView r3 = this.C;
        if (r0 == false) goto L12;
        int r4 = 0;
    L13:
        r3.setVisibility(r4);
        if (r0 == true) goto L16;
        return;
    L16:
        this.i0.setVisibility(0);
        final String r1 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).sN().b();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131092").p("function_id", "card_wish_list_entry_show").p("gid", r1));
        ArrayList r2 = new ArrayList(r7.size());
        Iterator<String> r5 = r7.iterator();
    L18:
        if (r5.hasNext() == false) goto L20;
        com.yy.hiyo.channel.component.profile.profilecard.voiceroom.medals.a r6 = new com.yy.hiyo.channel.component.profile.profilecard.voiceroom.medals.a(r5.next());
        r6.c(true);
        r2.add(r6);
        goto L18
    L20:
        this.C.u3(r2, r7.size(), r7.size());
        this.C.setOnClickListener(new w(this, r8, r1));
        return;
    L12:
        r4 = 8;
        goto L13
    L8:
        r0 = false;
        goto L9
    }

    public void H() {
        List<HorFunctionListView.b> r0 = this.z.f();
        if (com.yy.base.utils.r.f(r0) == true) goto L5;
        this.v.setVisibility(0);
        this.y.setData(r0);
        return;
    L5:
        this.v.setVisibility(8);
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.widget.ProfileFamilyView.a
    public void a() {
        Dialog r0 = this.g0;
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    public void c0(boolean r2) {
        if (r2 == false) goto L4;
        YYImageView r3 = this.k;
        int r0 = 0;
    L5:
        r3.setVisibility(r0);
        this.l.setVisibility(r0);
        return;
    L4:
        r3 = this.k;
        r0 = 8;
        goto L5
    }

    public void g0(List<e2> r7, long r8) {
        List<e2> r1 = Z(y(r7));
        if (r1.size() <= 0) goto L5;
        UserTagsLayout r9 = this.S;
        int r0 = 0;
    L6:
        r9.setVisibility(r0);
        this.S.t(r1, UserTagLocation.LOCATION_MINI_CARD.getLocation(), r8, com.yy.appbase.f.C);
        return;
    L5:
        r9 = this.S;
        r0 = 8;
        goto L6
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.B;
    }

    public void h0(String r11, long r12, String r14, int r15, int r16, long r17) {
        DriveInfoView r8 = new DriveInfoView(this.a);
        r8.s3(r11, r14, r12);
        this.m0.c(r8);
        LinearLayout.LayoutParams r0 = (LinearLayout.LayoutParams) this.m0.getLayoutParams();
        r0.bottomMargin = w0.d(r15);
        if (this.z.k().d != 19) goto L5;
        r0.setMarginStart(w0.d(15.0f));
        r0.setMarginEnd(w0.d(15.0f));
    L5:
        r8.setOnClickListener(new d(this, r12, r16, r17));
    }

    public void i0(List<CAchieveInfo> r5) {
        if (this.n0 != null) goto L6;
        n r0 = new n(this.a);
        this.n0 = r0;
        r0.setOnItemClickListener(new z(this));
    L6:
        if (r5.isEmpty() == false) goto L9;
        this.n0.setVisibility(8);
        return;
    L9:
        LinearLayout.LayoutParams r1 = (LinearLayout.LayoutParams) this.l0.getLayoutParams();
        r1.bottomMargin = w0.d(15.0f);
        n r2 = this.n0;
        if (this.z.k().d == 19) goto L12;
        boolean r3 = true;
    L13:
        r2.setAchievementTextVisible(r3);
        this.n0.u3(r5);
        this.n0.setVisibility(0);
        if (this.l0.f() == true) goto L17;
        this.l0.c(this.n0);
        return;
    L17:
        return;
    L12:
        r3 = false;
        goto L13
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r1) {
        x(r1);
        C(r1);
        J();
    }

    public void j0(String r3, String r4) {
        this.K.setVisibility(0);
        this.Q.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.O, r3);
        this.P.setText(r4);
    }

    public void k0(com.yy.hiyo.channel.component.profile.profilecard.b r5) {
        if (r5.c() == true) goto L5;
        return;
    L5:
        int r0 = (int) (((double) a1.f().m()) * 0.853d);
        X(r5.b(), r0, this.W);
        X(r5.a(), r0, this.V);
    }

    public void l0(ProfileCardStyle r2) {
        if (r2 != ProfileCardStyle.THREE_DIMEN_ROOM) goto L19;
        YYLinearLayout r3 = this.q0;
        if (r3 != null) goto L7;
        return;
    L7:
        if (r3.getLayoutParams() != null) goto L9;
    L11:
        HorFunctionListView r4 = this.u;
        if (r4 != null) goto L14;
        return;
    L14:
        if (r4.getLayoutParams() != null) goto L16;
        return;
    L16:
        if ((this.u.getLayoutParams() instanceof LinearLayout.LayoutParams) == false) goto L23;
        LinearLayout.LayoutParams r5 = (LinearLayout.LayoutParams) this.u.getLayoutParams();
        r5.topMargin = w0.d(0.0f);
        LinearLayout.LayoutParams r6 = (LinearLayout.LayoutParams) this.u.getLayoutParams();
        r6.bottomMargin = w0.d(6.0f);
        return;
    L23:
        return;
    L9:
        if ((this.q0.getLayoutParams() instanceof RelativeLayout.LayoutParams) == false) goto L11;
        RelativeLayout.LayoutParams r7 = (RelativeLayout.LayoutParams) this.q0.getLayoutParams();
        r7.bottomMargin = w0.d(9.0f);
        goto L11
    }

    public void m0(ChannelUser r6) {
        if (r6 != null) goto L5;
    L13:
        this.T.setVisibility(8);
        com.yy.base.logger.m.l("ProfileCardDialog", "updateChannelMemberInfo user null or remark null", new Object[0]);
        return;
    L5:
        if (com.yy.base.utils.r.e(r6.remark) == true) goto L13;
        if (r6.isShowChannelNick == true) goto L11;
        com.yy.base.logger.m.l("ProfileCardDialog", "updateChannelMemberInfo user isShowChannelNick false", new Object[0]);
        this.T.setVisibility(8);
        return;
    L11:
        com.yy.base.logger.m.l("ProfileCardDialog", "updateChannelMemberInfo user remark:%s", new Object[]{r6.remark});
        this.T.setVisibility(0);
        this.T.setText(x0.l(R.string.tips_profilke_card_channel_nick, new Object[]{r6.remark}));
    }

    public void n0(com.yy.hiyo.cp.base.bean.g r1, String r2, int r3, long r4) {
        if (this.a0 != null) goto L6;
        this.a0 = new ProfileCpView(this.a);
    L6:
        if (this.c0.f() == true) goto L8;
        this.c0.c(this.a0);
    L8:
        LinearLayout.LayoutParams r5 = (LinearLayout.LayoutParams) this.b0.getLayoutParams();
        r5.bottomMargin = w0.d(10.0f);
        this.a0.setOnClickListener(new a(this, r4, r1));
        this.a0.setData(r1);
    }

    public void o0(ChannelInfo r3, com.yy.hiyo.channel.base.bean.z r4) {
        if (this.Z != null) goto L6;
        ProfileFamilyView r0 = new ProfileFamilyView(this.a);
        this.Z = r0;
        r0.setListener(this);
    L6:
        if (this.b0.f() == true) goto L8;
        this.b0.c(this.Z);
    L8:
        LinearLayout.LayoutParams r1 = (LinearLayout.LayoutParams) this.b0.getLayoutParams();
        r1.bottomMargin = w0.d(10.0f);
        this.Z.setVisibility(0);
        this.Z.B(r3, r4);
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.widget.ProfileFamilyView.a
    public void onJump(@Nullable String r3) {
        if (com.yy.base.utils.r.e(r3) == false) goto L5;
        return;
    L5:
        Dialog r0 = this.g0;
        if (r0 == null) goto L8;
        r0.dismiss();
    L8:
        HashMap r1 = new HashMap();
        r1.put("familyId", r3);
        r1.put("source", "7");
        String r4 = t1.b(UriProvider.O(), r1);
        ((com.yy.appbase.service.i0) ServiceManagerProxy.d().U(com.yy.appbase.service.i0.class)).nO(r4);
    }

    public void p0(com.yy.hiyo.channel.component.profile.fanslv.b r6) {
        if (r6.b().f() != null) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.I2(r6.a(), r6.c(), r6.e());
        this.R = r6;
        this.L.setVisibility(0);
        this.Q.setVisibility(0);
        this.M.setText(r6.d());
        com.yy.base.imageloader.g.Q(this.N, r6.b().f().a().a() + x1.s(75));
    }

    public void q0(Relation r5) {
        com.yy.base.logger.m.l("ProfileCardDialog", "updateFollowIconOnAvatar relation:" + r5, new Object[0]);
        if (r5 == Relation.FOLLOW) goto L8;
        if (r5 == Relation.FRIEND) goto L8;
        this.f.setVisibility(0);
        DyResLoader.a.k(this.f, x2.N, new l(this));
        this.f.setOnClickListener(new a0(this));
        return;
    L8:
        if (this.f.getVisibility() != 0) goto L12;
        this.f.setCallback(new m(this));
        if (this.f.m() == true) goto L15;
        this.f.setLoops(1);
        this.f.A();
        return;
    L15:
        return;
    L12:
        this.f.setVisibility(8);
    }

    public void r0(final com.yy.hiyo.channel.component.profile.giftwall.a r7) {
        if (this.B != null) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList(r7.b().size());
        Iterator<com.yy.hiyo.channel.component.profile.giftwall.b> r1 = r7.b().iterator();
    L7:
        if (r1.hasNext() == false) goto L9;
        com.yy.hiyo.channel.component.profile.giftwall.b r2 = r1.next();
        com.yy.hiyo.channel.component.profile.profilecard.voiceroom.medals.a r3 = new com.yy.hiyo.channel.component.profile.profilecard.voiceroom.medals.a(r2.a());
        r3.c(r2.b());
        r0.add(r3);
        goto L7
    L9:
        this.B.u3(r0, (int) r7.d(), (int) r7.a());
        this.B.setOnClickListener(new y(this, r7));
    }

    public void s0(boolean r6, long r7, Boolean r9, Long r10) {
        if (this.w != null) goto L5;
        return;
    L5:
        if (this.x != null) goto L8;
        return;
    L8:
        if (r9.booleanValue() == true) goto L10;
    L12:
        this.x.setVisibility(8);
    L13:
        if (r6 == true) goto L15;
    L17:
        this.w.setVisibility(8);
        return;
    L15:
        if (this.z.h() == true) goto L17;
        this.w.setVisibility(0);
        this.w.setText(p1.t(r7, 1));
        return;
    L10:
        if (this.z.h() == true) goto L12;
        this.x.setVisibility(0);
        this.x.setText(p1.t(r10.longValue(), 1));
        goto L13
    }

    public void t0() {
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).Qt(this.z.k().b, new c(this));
    }

    public void u0(String r2) {
        HeadFrameImageView r0 = this.d;
        if (r0 == null) goto L6;
        r0.setHeadFrame(r2);
        return;
    }

    public void v0(List<com.yy.hiyo.channel.base.bean.h0> r6, List<com.yy.hiyo.channel.base.bean.h0> r7, int r8, String r9) {
        if (this.A == null) goto L28;
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        Iterator<com.yy.hiyo.channel.base.bean.h0> r10 = r6.iterator();
    L6:
        if (r10.hasNext() == false) goto L10;
        com.yy.hiyo.channel.base.bean.h0 r2 = r10.next();
        if (r2 == null) goto L6;
        r0.add(new com.yy.hiyo.channel.component.profile.profilecard.voiceroom.medals.a(r2.a()));
        r1.add(Integer.valueOf(r2.d()));
        goto L6
    L10:
        Iterator<com.yy.hiyo.channel.base.bean.h0> r11 = r7.iterator();
    L12:
        if (r11.hasNext() == false) goto L16;
        com.yy.hiyo.channel.base.bean.h0 r12 = r11.next();
        if (r12 == null) goto L12;
        r0.add(new com.yy.hiyo.channel.component.profile.profilecard.voiceroom.medals.a(r12.b()));
        r1.add(Integer.valueOf(r12.d()));
        goto L12
    L16:
        this.A.u3(r0, r8, 0);
        this.A.setClickListener(new k(this, r9));
        return;
    }

    public void w0(long r5) {
        if (this.z.l() == false) goto L10;
        LinearLayout r0 = this.E;
        if (r0 != null) goto L7;
        return;
    L7:
        if (this.F == null) goto L12;
        r0.setVisibility(0);
        this.F.setText(p1.p("%s %s", new Object[]{p1.t(r5, 1), x0.k(R.string.title_profile_card_fans)}));
        return;
    L12:
        return;
    }

    public void x0(int r5, boolean r6, boolean r7) {
        YYLinearLayout r0 = this.r;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.p != null) goto L7;
        return;
    L7:
        if (this.q != null) goto L10;
        return;
    L10:
        if (15 != r5) goto L14;
        r0.setVisibility(0);
        this.p.setImageResource(R.drawable.icon_profile_card_administorter);
        YYTextView r8 = this.q;
        int r9 = R.string.title_channel_owner;
    L12:
        r8.setText(x0.k(r9));
        return;
    L14:
        if (10 != r5) goto L16;
        r0.setVisibility(0);
        this.p.setImageResource(R.drawable.icon_profile_card_administorter);
        r8 = this.q;
        r9 = R.string.title_manage_administrator;
        goto L12
    L16:
        if (r6 == false) goto L21;
        r0.setVisibility(0);
        RecycleImageView r10 = this.p;
        if (r7 == false) goto L20;
        r10.setImageResource(R.drawable.icon_room_host);
        r8 = this.q;
        r9 = R.string.title_channel_party_host;
        goto L12
    L20:
        r10.setImageResource(R.drawable.icon_profile_card_common_member);
        r8 = this.q;
        r9 = R.string.title_manage_member;
        goto L12
    L21:
        r0.setVisibility(8);
    }

    public void y0(Drawable r2) {
        com.yy.base.taskexecutor.u.W(new h(this, r2));
    }

    public void z() {
        ProfileFamilyView r0 = this.Z;
        if (r0 == null) goto L5;
        r0.setVisibility(8);
    L5:
        YYPlaceHolderView r1 = this.b0;
        if (r1 == null) goto L9;
        ((LinearLayout.LayoutParams) r1.getLayoutParams()).bottomMargin = 0;
        return;
    }

    public void z0(List<TeamUpGameInfoBean> r3, o0 r4) {
        if (this.d0 != null) goto L6;
        this.d0 = new com.yy.hiyo.channel.component.profile.profilecard.widget.g(this.a);
    L6:
        if (this.f0.f() == true) goto L8;
        this.f0.c(this.d0);
    L8:
        LinearLayout.LayoutParams r0 = (LinearLayout.LayoutParams) this.d0.getLayoutParams();
        r0.bottomMargin = w0.d(10.0f);
        this.d0.setVisibility(0);
        this.d0.jc(r3);
        this.d0.setItemClickListener(new b(this, r4));
    }
}
