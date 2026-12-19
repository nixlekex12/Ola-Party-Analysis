package com.yy.hiyo.user.profile.profilecard;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Pair;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.MoveSpotLayout;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.im.n;
import com.yy.hiyo.im.r;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class e implements com.yy.framework.core.ui.dialog.frame.f {
    private FollowView A;
    private boolean B;
    private int C;

    @Nullable
    public Map<String, String> D;
    private ViewPager a;
    private com.yy.hiyo.user.profile.profilecard.g b;
    private List<String> c;
    private com.yy.appbase.service.callback.g d;
    private com.yy.appbase.service.callback.f f;
    private MoveSpotLayout g;
    private List<String> h;
    private TextView i;
    private ImageView j;
    private TextView k;
    private TextView l;
    private TextView m;
    private LinearLayout n;
    private LinearLayout o;
    private RelativeLayout p;
    private FrameLayout q;
    private FrameLayout r;
    private FrameLayout s;
    private LinearLayout t;
    private int u;
    private UserInfoKS v;
    private boolean w;
    private ImageView x;
    private View y;
    private long z;

    class a implements View.OnClickListener {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (e.c(this.a) == null) goto L6;
            e.c(this.a).Oj();
            return;
        }
    }

    class b implements ViewPager.OnPageChangeListener {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r2, float r3, int r4) {
            if (e.d(this.a) == null) goto L6;
            e.d(this.a).onPageScrolled(r2, r3, r4);
        L6:
            if (e.e(this.a) == null) goto L9;
            e.e(this.a).S(r2, r3);
            return;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r2) {
            if (e.d(this.a) == null) goto L6;
            e.d(this.a).onPageSelected(r2);
            return;
        }
    }

    class c implements com.yy.hiyo.relation.base.follow.view.a {
        final /* synthetic */ String a;
        final /* synthetic */ UserInfoKS b;
        final /* synthetic */ e c;

        c(e r1, String r2, UserInfoKS r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(RelationInfo r4) {
            if (r4.isFollow() == true) goto L5;
            com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
            String r2 = "follow_click";
        L6:
            i.O(r5.p("function_id", r2).q(this.c.D).p("follow_enter_type", this.a));
            e.f(this.c, x0.k(R.string.im_follow_msg), this.b);
            return false;
        L5:
            r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
            r2 = "no_follow_click";
            goto L6
        }
    }

    class d implements com.yy.hiyo.user.profile.profilecard.b {
        final /* synthetic */ e a;

        d(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.user.profile.profilecard.b
        public void a(View r1, int r2) {
            if (e.c(this.a) == null) goto L6;
            e.c(this.a).U3();
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.user.profile.profilecard.e$e, reason: collision with other inner class name */
    class DialogInterfaceOnDismissListenerC2419e implements DialogInterface.OnDismissListener {
        final /* synthetic */ e a;

        DialogInterfaceOnDismissListenerC2419e(e r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface r1) {
            if (e.g(this.a) == null) goto L6;
            e.g(this.a).onDismiss();
            return;
        }
    }

    class f implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ e b;

        f(e r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
        }
    }

    class g implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ e b;

        g(e r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
        }
    }

    class h implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ e b;

        h(e r1, View r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Rect r0 = new Rect();
            this.a.setEnabled(true);
            this.a.getHitRect(r0);
            r0.top = this.a.getTop() + w0.d(150.0f);
            r0.bottom = this.a.getBottom() + w0.d(150.0f);
            r0.left = this.a.getLeft() + w0.d(150.0f);
            r0.right = this.a.getRight() + w0.d(150.0f);
            TouchDelegate r1 = new TouchDelegate(r0, this.a);
            if (View.class.isInstance(this.a.getParent()) == false) goto L6;
            ((View) this.a.getParent()).setTouchDelegate(r1);
            return;
        }
    }

    public e(Context r2, com.yy.appbase.service.callback.g r3, com.yy.appbase.service.callback.f r4, int r5, boolean r6, boolean r7, int r8) {
        this.h = new ArrayList();
        this.d = r3;
        this.f = r4;
        this.u = r5;
        this.B = r7;
        this.C = r8;
        this.w = r6;
        View r9 = View.inflate(r2, R.layout.layout_profile_card_view, null);
        this.y = r9;
        l(r9);
    }

    public static /* synthetic */ void a(e r0, RelationInfo r1, Relation r2) {
        r0.n(r1, r2);
    }

    public static /* synthetic */ void b(String r0, UserInfoKS r1) {
        m(r0, r1);
    }

    static /* synthetic */ com.yy.appbase.service.callback.g c(e r0) {
        return r0.d;
    }

    static /* synthetic */ com.yy.hiyo.user.profile.profilecard.g d(e r0) {
        return r0.b;
    }

    static /* synthetic */ MoveSpotLayout e(e r0) {
        return r0.g;
    }

    static /* synthetic */ void f(e r0, String r1, UserInfoKS r2) {
        r0.o(r1, r2);
    }

    static /* synthetic */ com.yy.appbase.service.callback.f g(e r0) {
        return r0.f;
    }

    private void h(View r3) {
        ((View) r3.getParent()).post(new h(this, r3));
    }

    private int i() {
        List<String> r0 = this.c;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.size();
    }

    private int j() {
        int r0 = a1.f().m();
        if (r0 < 720) goto L7;
        return 225;
    L7:
        return (r0 * 275) / 720;
    }

    private void k(List<String> r3) {
        if (r3 != null) goto L6;
        m.l("ProfileCardPopupWindow", "获取相册为空", new Object[0]);
        return;
    L6:
        if (this.h != null) goto L8;
        this.h = new ArrayList();
    L8:
        this.h.clear();
        this.h.addAll(r3);
        Collections.reverse(this.h);
        q(this.h);
    }

    private void l(View r5) {
        this.p = (RelativeLayout) r5.findViewById(R.id.rl_profile_card);
        this.q = (FrameLayout) r5.findViewById(R.id.rlyt_card_header);
        if (this.w == false) goto L11;
        LinearLayout.LayoutParams r0 = (LinearLayout.LayoutParams) this.p.getLayoutParams();
        RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) this.q.getLayoutParams();
        int r2 = this.u;
        if (r2 != 1) goto L8;
        float r3 = 275.0f;
    L7:
        r0.width = w0.d(r3);
        r1.height = w0.d(r3);
        r1.width = w0.d(r3);
    L10:
        this.p.setLayoutParams(r0);
        this.q.setLayoutParams(r1);
        goto L11
    L8:
        if (r2 != 0) goto L10;
        r3 = j();
    L11:
        this.o = (LinearLayout) r5.findViewById(R.id.llyt_profile_card_location);
        this.a = (ViewPager) r5.findViewById(R.id.vp_card_photos);
        this.g = (MoveSpotLayout) r5.findViewById(R.id.llyt_card_spots_container);
        this.n = (LinearLayout) r5.findViewById(R.id.ll_profile_card_sex_age);
        this.i = (TextView) r5.findViewById(R.id.tv_profile_card_age);
        this.l = (TextView) r5.findViewById(R.id.tv_profile_card_sign);
        this.k = (TextView) r5.findViewById(R.id.tv_profile_card_location);
        this.m = (TextView) r5.findViewById(R.id.tv_profile_card_name);
        this.j = (ImageView) r5.findViewById(R.id.iv_profile_card_sex);
        this.A = (FollowView) r5.findViewById(R.id.follow_view);
        this.x = (ImageView) r5.findViewById(R.id.iv_profile_card_close);
        this.s = (FrameLayout) r5.findViewById(R.id.fl_left_operation);
        TextView r4 = this.i;
        FontUtils.FontType r6 = FontUtils.FontType.DINMittelschriftAlternate;
        r4.setTypeface(FontUtils.b(r6));
        this.k.setTypeface(FontUtils.b(r6));
        this.r = (FrameLayout) r5.findViewById(R.id.fl_profile_card_custom);
        this.p.setOnClickListener(new a(this));
        this.a.addOnPageChangeListener(new b(this));
        if (this.v == null) goto L14;
        m.l("ProfileCardPopupWindow", "init时候显示相册", new Object[0]);
        x(this.v, this.h);
    L14:
        this.t = (LinearLayout) r5.findViewById(R.id.ll_profile_card_root);
        h(this.x);
    }

    private static /* synthetic */ void m(String r8, UserInfoKS r9) {
        Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r10 = n.a.J(r8, r9.uid, r9.avatar, r9.nick, null, false);
        ((r) ServiceManagerProxy.d().U(r.class)).wx().c((com.yy.hiyo.im.base.m) r10.first, (ImMessageDBBean) r10.second, null);
    }

    private /* synthetic */ void n(RelationInfo r1, Relation r2) {
        FollowView r3 = this.A;
        if (r1.isFollow() == false) goto L5;
        int r4 = 8;
    L6:
        r3.setVisibility(r4);
        return;
    L5:
        r4 = 0;
        goto L6
    }

    private void o(final String r2, final UserInfoKS r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        u.q(new com.yy.hiyo.user.profile.profilecard.d(r2, r3));
    }

    private void q(List<String> r1) {
        this.h = r1;
        u(r1);
    }

    private void s(boolean r4) {
        if (r4 == false) goto L8;
        LinearLayout r5 = this.n;
        if (r5 != null) goto L6;
        return;
    L6:
        if (this.o == null) goto L16;
        RelativeLayout.LayoutParams r6 = (RelativeLayout.LayoutParams) r5.getLayoutParams();
        RelativeLayout.LayoutParams r0 = (RelativeLayout.LayoutParams) this.o.getLayoutParams();
        float r1 = 6.0f;
    L13:
        r6.bottomMargin = w0.d(r1);
        r0.bottomMargin = w0.d(r1);
        this.n.setLayoutParams(r6);
        this.o.setLayoutParams(r0);
        return;
    L16:
        return;
    L8:
        LinearLayout r7 = this.n;
        if (r7 != null) goto L11;
        return;
    L11:
        if (this.o == null) goto L18;
        r6 = (RelativeLayout.LayoutParams) r7.getLayoutParams();
        r0 = (RelativeLayout.LayoutParams) this.o.getLayoutParams();
        r1 = 13.0f;
        goto L13
    }

    private void u(List<String> r3) {
        if (this.a != null) goto L5;
        return;
    L5:
        List<String> r0 = this.c;
        if (r0 != null) goto L8;
        this.c = r3;
    L9:
        com.yy.hiyo.user.profile.profilecard.g r4 = this.b;
        if (r4 != null) goto L12;
        com.yy.hiyo.user.profile.profilecard.g r5 = new com.yy.hiyo.user.profile.profilecard.g(this.c);
        this.b = r5;
        r5.e(w0.d(j()), w0.d(j()));
        this.a.setAdapter(this.b);
    L13:
        this.b.d(new d(this));
        this.g.T(i(), this.a.getCurrentItem());
        return;
    L12:
        r4.c(this.c);
        goto L13
    L8:
        r0.clear();
        this.c.addAll(r3);
        goto L9
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.A;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r4) {
        if (this.y == null) goto L14;
        if (r4 != null) goto L6;
        return;
    L6:
        if (r4.getWindow() == null) goto L16;
        r4.getWindow().setLayout(-1, -1);
        r4.setContentView(this.y, new ViewGroup.LayoutParams(-1, -1));
        r4.setOnDismissListener(new DialogInterfaceOnDismissListenerC2419e(this));
        ImageView r0 = this.x;
        if (r0 == null) goto L10;
        r0.setOnClickListener(new f(this, r4));
    L10:
        LinearLayout r1 = this.t;
        if (r1 == null) goto L17;
        r1.setOnClickListener(new g(this, r4));
        return;
    L17:
        return;
    L16:
        return;
    }

    public void p(String r3) {
        TextView r0 = this.i;
        if (r0 == null) goto L6;
        r0.setText(com.yy.base.utils.m.e(r3) + "");
        return;
    }

    public void r(long r5, String r7) {
        LinearLayout r0 = this.o;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.k != null) goto L7;
        return;
    L7:
        if (r5 != 1) goto L10;
        r0.setVisibility(8);
        return;
    L10:
        if (r5 != 0) goto L19;
        r0.setVisibility(0);
        if (TextUtils.isEmpty(r7) == true) goto L14;
        this.k.setText(r7);
        return;
    L14:
        this.k.setText(x0.k(R.string.profile_no_location));
        return;
    }

    public void t(String r2) {
        TextView r0 = this.m;
        if (r0 == null) goto L6;
        r0.setText(r2);
        return;
    }

    public void v(int r3) {
        LinearLayout r0 = this.n;
        if (r0 == null) goto L10;
        ImageView r1 = this.j;
        if (r1 == null) goto L11;
        if (r3 != 0) goto L8;
        r0.setBackgroundDrawable(x0.e(R.drawable.bg_profile_sex_female));
        this.j.setImageDrawable(x0.e(R.drawable.icon_female));
        return;
    L8:
        r1.setImageDrawable(x0.e(R.drawable.icon_male));
        this.n.setBackgroundDrawable(x0.e(R.drawable.bg_profile_sex_male));
        return;
    L11:
        return;
    }

    public void w(String r3) {
        if (this.l != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r3) == false) goto L7;
        this.l.setVisibility(8);
        s(false);
        return;
    L7:
        this.l.setVisibility(0);
        this.l.setText(r3);
        s(true);
    }

    public void x(UserInfoKS r9, List<String> r10) {
        if (r9 != null) goto L4;
        return;
    L4:
        this.z = r9.uid;
        k(r10);
        this.v = r9;
        TextView r11 = this.m;
        if (r11 == null) goto L7;
        r11.setText(r9.nick);
    L7:
        TextView r12 = this.i;
        if (r12 == null) goto L11;
        r12.setText(com.yy.base.utils.m.e(r9.birthday) + "");
    L11:
        if (this.l != null) goto L13;
    L16:
        LinearLayout r13 = this.o;
        if (r13 != null) goto L19;
    L30:
        LinearLayout r14 = this.n;
        if (r14 == null) goto L39;
        ImageView r3 = this.j;
        if (r3 == null) goto L39;
        if (r9.sex != 0) goto L37;
        r14.setBackgroundDrawable(x0.e(R.drawable.bg_profile_sex_female));
        this.j.setImageDrawable(x0.e(R.drawable.icon_female));
        goto L39
    L37:
        r3.setImageDrawable(x0.e(R.drawable.icon_male));
        this.n.setBackgroundDrawable(x0.e(R.drawable.bg_profile_sex_male));
    L39:
        if (this.B == false) goto L48;
        this.A.setFollowStatusListener(new com.yy.hiyo.user.profile.profilecard.c(this));
        int r15 = 50;
        String r1 = String.valueOf(50);
        int r4 = this.C;
        if (r4 != 1) goto L45;
        r15 = 52;
    L43:
        r1 = String.valueOf(r15);
    L47:
        this.A.setClickInterceptor(new c(this, r1, r9));
        this.A.setVisibility(0);
        this.A.lc(this.z, com.yy.hiyo.relation.base.follow.c.a.b(r1));
        return;
    L45:
        if (r4 != 2) goto L47;
    L48:
        this.A.setVisibility(8);
        return;
    L19:
        if (this.k == null) goto L30;
        long r5 = r9.hideLocation;
        if (r5 != 1) goto L24;
        r13.setVisibility(8);
        goto L30
    L24:
        if (r5 != 0) goto L30;
        r13.setVisibility(0);
        if (TextUtils.isEmpty(r9.lastLoginLocation) == true) goto L28;
        TextView r16 = this.k;
        String r6 = r9.lastLoginLocation;
    L29:
        r16.setText(r6);
        goto L30
    L28:
        r16 = this.k;
        r6 = x0.k(R.string.profile_no_location);
        goto L29
    L13:
        if (TextUtils.isEmpty(r9.sign) == false) goto L15;
        this.l.setVisibility(8);
        s(false);
        goto L16
    L15:
        this.l.setVisibility(0);
        this.l.setText(r9.sign);
        s(true);
        goto L16
    }
}
