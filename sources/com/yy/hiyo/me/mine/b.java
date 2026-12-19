package com.yy.hiyo.me.mine;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.coins.base.g;
import com.yy.hiyo.home.base.widget.DrawerOptionView;
import com.yy.hiyo.me.drawer.DrawerEntryHandler;
import com.yy.hiyo.me.drawer.l;
import com.yy.hiyo.me.drawer.p;
import com.yy.hiyo.relation.base.RelationNumInfo;
import com.yy.hiyo.relation.base.data.LoadState;
import com.yy.hiyo.relation.base.friend.data.FriendInfoList;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public class b extends l {
    private YYFrameLayout H;
    private YYFrameLayout I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private YYLinearLayout f991J;
    private YYImageView K;
    private YYTextView L;
    private YYTextView M;
    private YYTextView N;
    private YYTextView O;
    private YYLinearLayout P;
    private View Q;
    private View R;
    private View S;
    private long T;
    private long U;
    private int V;
    private boolean W;
    private long a0;
    private long b0;

    class a implements Runnable {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            b r0 = this.a;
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
            m.l("HomeDrawerPage", "showLoginGuide : Ltr, pop width = %s, mLogin width = %s", new Object[]{Integer.valueOf(this.a.v.getContentView().getMeasuredWidth()), Integer.valueOf(this.a.h.getWidth())});
            int r2 = Math.abs(this.a.v.getContentView().getMeasuredWidth() - this.a.h.getWidth());
        L13:
            b r3 = this.a;
            r3.v.showAsDropDown(r3.h, (-r2) / 2, w0.d(10.0f));
            return;
        L12:
            m.l("HomeDrawerPage", "showLoginGuide, Rtl, pop width = %s, mLogin width = %s", new Object[]{Integer.valueOf(this.a.v.getContentView().getMeasuredWidth()), Integer.valueOf(this.a.h.getWidth())});
            r2 = this.a.v.getContentView().getMeasuredWidth() + this.a.h.getWidth();
            goto L13
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.me.mine.b$b, reason: collision with other inner class name */
    class RunnableC2084b implements Runnable {
        final /* synthetic */ b a;

        /* JADX INFO: renamed from: com.yy.hiyo.me.mine.b$b$a */
        class a implements com.yy.hiyo.channel.base.l.f {
            final /* synthetic */ RunnableC2084b a;

            /* JADX INFO: renamed from: com.yy.hiyo.me.mine.b$b$a$a, reason: collision with other inner class name */
            class RunnableC2085a implements Runnable {
                final /* synthetic */ ArrayList a;
                final /* synthetic */ a b;

                RunnableC2085a(a r1, ArrayList r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (b.rd(this.b.a.a) == null) goto L6;
                    b.rd(this.b.a.a).setText(String.valueOf(this.a.size()));
                    return;
                }
            }

            a(RunnableC2084b r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.l.f
            public void a(int r1, Exception r2) {
            }

            @Override // com.yy.hiyo.channel.base.l.f
            public void b(ArrayList<MyJoinChannelItem> r2) {
                u.W(new RunnableC2085a(this, r2));
            }
        }

        RunnableC2084b(b r1) {
            this.a = r1;
        }

        public static /* synthetic */ Boolean a(MyJoinChannelItem r0) {
            return b(r0);
        }

        private static /* synthetic */ Boolean b(MyJoinChannelItem r6) {
            ChannelUser r0 = r6.myRoleData;
            boolean r2 = true;
            if (r0 != null) goto L5;
        L11:
            boolean r1 = false;
        L12:
            ChannelUser r4 = r6.myRoleData;
            if (r4 != null) goto L15;
        L21:
            boolean r3 = false;
        L23:
            if (r6.source.equals("hago.game") == true) goto L25;
        L26:
            if (r1 == true) goto L29;
            if (r3 == true) goto L29;
        L31:
            return Boolean.valueOf(r2);
        L29:
            r2 = false;
            goto L31
        L25:
            if (r6.transClient == false) goto L29;
        L15:
            if (r4.roleType != 10) goto L21;
            ChannelPluginData r5 = r6.mPluginData;
            if (r5 == null) goto L21;
            if ("base".equals(r5.getPluginId()) == true) goto L21;
            r3 = true;
            goto L23
        L5:
            if (r0.roleType != 15) goto L11;
            ChannelPluginData r7 = r6.mPluginData;
            if (r7 == null) goto L11;
            if ("base".equals(r7.getPluginId()) == true) goto L11;
            r1 = true;
            goto L12
        }

        @Override // java.lang.Runnable
        public void run() {
            ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).zu(new a(this), true, new c());
        }
    }

    public b(Context r1, p r2, DrawerEntryHandler r3) {
        super(r1, r2, r3);
        this.T = -1;
        this.U = -1;
        this.V = -1;
        this.H = (YYFrameLayout) findViewById(R.id.fr_login);
        this.I = (YYFrameLayout) findViewById(R.id.fr_login_cover);
        this.f991J = (YYLinearLayout) findViewById(R.id.drawer_user_info_layout);
        this.K = (YYImageView) findViewById(R.id.imMineArrow);
        this.L = (YYTextView) findViewById(R.id.tv_fans);
        this.O = (YYTextView) findViewById(R.id.tv_channel);
        this.M = (YYTextView) findViewById(R.id.tv_follows);
        this.N = (YYTextView) findViewById(R.id.tv_friends);
        YYTextView r4 = this.L;
        FontUtils.FontType r5 = FontUtils.FontType.HagoNumber;
        FontUtils.d(r4, FontUtils.b(r5));
        FontUtils.d(this.O, FontUtils.b(r5));
        FontUtils.d(this.M, FontUtils.b(r5));
        FontUtils.d(this.N, FontUtils.b(r5));
        this.P = (YYLinearLayout) findViewById(R.id.ll_extra);
        this.Q = findViewById(R.id.view_fans_red_point);
        this.R = findViewById(R.id.view_follow_red_point);
        this.S = findViewById(R.id.view_friend_red_point);
        this.f991J.setOnClickListener(this);
        findViewById(R.id.layout_fans).setOnClickListener(this);
        findViewById(R.id.layout_friends).setOnClickListener(this);
        findViewById(R.id.layout_follows).setOnClickListener(this);
        findViewById(R.id.layout_channel).setOnClickListener(this);
    }

    private g getCoinsService() {
        return (g) ServiceManagerProxy.getService(g.class);
    }

    private int getYiJiaViTopSize() {
        if (e0.k() == true) goto L5;
    L9:
        float r0 = 174.0f;
    L8:
        return w0.d(r0);
    L5:
        if ("ONEPLUS A5000".equals(Build.MODEL) == false) goto L9;
        r0 = 184.0f;
        goto L8
    }

    static /* synthetic */ YYTextView rd(b r0) {
        return r0.O;
    }

    private void sd(View r3, int r4) {
        if (r3 == null) goto L4;
        r3.setVisibility(8);
    L4:
        Message r5 = Message.obtain();
        Bundle r0 = new Bundle();
        r0.putInt("tab_type", r4);
        r5.obj = r0;
        r5.what = com.yy.hiyo.im.m.h;
        v.r().v(r5);
    }

    @Override // com.yy.hiyo.me.drawer.l
    public void Ec() {
        TranslateAnimation r0 = new TranslateAnimation(0.0f, a1.f().b(210), 0.0f, 0.0f);
        this.u = r0;
        r0.setFillAfter(false);
        this.u.setRepeatCount(-1);
        this.u.setDuration(300);
        this.u.setStartOffset(1000);
    }

    @Override // com.yy.hiyo.me.drawer.l
    public void bd() {
        if (this.v != null) goto L5;
        this.v = new PopupWindow();
        this.v.setContentView(LayoutInflater.from(getContext()).inflate(R.layout.layout_pop_up_login_guide_new, null));
        this.v.setHeight(-2);
        this.v.setWidth(-2);
        this.v.setOutsideTouchable(false);
    L5:
        YYTextView r0 = (YYTextView) this.v.getContentView().findViewById(R.id.tv_tips);
        r0.setTextSize(12.0f);
        r0.setTypeface(Typeface.DEFAULT_BOLD);
        this.h.measure(0, 0);
        if (getCoinsService().WM() == false) goto L8;
        r0.getLayoutParams().width = this.h.getMeasuredWidth() + w0.d(20.0f);
        String r1 = x0.l(R.string.tips_guest_login_coin_reward, new Object[]{Integer.valueOf(getCoinsService().D9())});
    L9:
        r0.setText(r1);
        this.h.post(new a(this));
        return;
    L8:
        r0.getLayoutParams().width = this.h.getMeasuredWidth() + w0.d(10.0f);
        r1 = x0.k(R.string.tips_guest_login_guide);
        goto L9
    }

    @Override // com.yy.hiyo.me.drawer.l, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.me.drawer.l
    public void hd() {
        if (getCoinsService().WM() == false) goto L5;
        SpannableString r2 = new SpannableString(x0.l(R.string.btn_guest_award_login, new Object[]{Integer.valueOf(getCoinsService().D9())}));
        Drawable r0 = x0.e(R.drawable.btn_icon);
        r0.setBounds(0, 0, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        this.h.setCompoundDrawables(r0, null, null, null);
        TextView r1 = this.h;
        r1.setPadding(r1.getPaddingLeft(), this.h.getPaddingTop(), this.h.getPaddingRight(), 0);
        this.h.setTextSize(14.0f);
        this.h.setTypeface(Typeface.DEFAULT_BOLD);
        this.h.setText(r2);
        this.h.setGravity(16);
        this.H.setBackgroundResource(R.drawable.drawer_login_bg_blue);
        this.I.setBackgroundResource(R.drawable.bg_skew_login_coins);
        FrameLayout.LayoutParams r3 = (FrameLayout.LayoutParams) this.I.getLayoutParams();
        float r4 = 10.0f;
    L6:
        r3.leftMargin = w0.d(r4);
        return;
    L5:
        this.h.setText(x0.k(R.string.login));
        TextView r5 = this.h;
        r5.setPadding(r5.getPaddingLeft(), this.h.getPaddingTop(), this.h.getPaddingRight(), 0);
        r4 = 15.0f;
        this.h.setTextSize(15.0f);
        this.h.setTypeface(Typeface.DEFAULT);
        this.h.setGravity(17);
        this.H.setBackgroundResource(R.drawable.bg_login_selector);
        this.I.setBackgroundResource(R.drawable.bg_skew_login);
        r3 = (FrameLayout.LayoutParams) this.I.getLayoutParams();
        goto L6
    }

    @Override // com.yy.hiyo.me.drawer.l
    public void id(int r3) {
        this.a.measure(0, 0);
        int r4 = this.a.getMeasuredWidth();
        ((RelativeLayout.LayoutParams) this.k.getLayoutParams()).leftMargin = ((r4 / 2) + w0.d(25.0f)) - ((int) (((w0.e(getContext()) * 100) * 1.0f) / 320.0f));
    }

    @Override // com.yy.hiyo.me.drawer.l
    protected void od(UserInfoKS r10) {
        super.od(r10);
        if (com.yy.appbase.account.b.n() == this.a0) goto L7;
        this.Q.setVisibility(8);
        this.R.setVisibility(8);
        this.S.setVisibility(8);
        this.L.setText("0");
        this.M.setText("0");
        this.N.setText("0");
        this.O.setText("0");
        com.yy.hiyo.relation.base.a r1 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class);
        r1.lC(r10.uid, null, null);
        RelationNumInfo r2 = r1.Eq(r10.uid);
        this.o.d(r2);
        FriendInfoList r0 = ((com.yy.hiyo.relation.base.friend.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.friend.a.class)).Yh(false);
        this.o.d(r0);
        this.W = false;
        this.a0 = r10.uid;
    L5:
        this.b0 = System.currentTimeMillis();
        return;
    L7:
        if ((System.currentTimeMillis() - this.b0) <= 1000) goto L10;
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class)).lC(r10.uid, null, null);
        ((com.yy.hiyo.relation.base.friend.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.friend.a.class)).Yh(false);
        goto L5
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        LinearLayout r0 = this.g;
        ((DrawerOptionView) r0.getChildAt(r0.getChildCount() - 1)).L3();
    }

    @Override // com.yy.hiyo.me.drawer.l, android.view.View.OnClickListener
    public void onClick(View r3) {
        super.onClick(r3);
        if (r3.getId() != R.id.drawer_user_info_layout) goto L10;
        if (this.r == true) goto L10;
        p r4 = this.n;
        if (r4 == null) goto L22;
        r4.eg();
        this.Q.setVisibility(8);
        this.R.setVisibility(8);
        this.S.setVisibility(8);
        return;
    L22:
        return;
    L10:
        if (r3.getId() != R.id.layout_fans) goto L14;
        View r5 = this.Q;
        int r0 = 2;
    L12:
        sd(r5, r0);
        return;
    L14:
        if (r3.getId() != R.id.layout_follows) goto L17;
        r5 = this.R;
        r0 = 1;
        goto L12
    L17:
        if (r3.getId() != R.id.layout_friends) goto L20;
        r5 = this.S;
        r0 = 0;
        goto L12
    L20:
        if (r3.getId() != R.id.layout_channel) goto L25;
        r5 = null;
        r0 = 3;
        goto L12
    }

    @Override // com.yy.hiyo.me.drawer.l, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        PopupWindow r0 = this.v;
        if (r0 == null) goto L5;
        r0.dismiss();
    L5:
        m.l("HomeDrawerPage", "onDetachedFromWindow", new Object[0]);
    }

    @KvoMethodAnnotation(name = "friendList", sourceClass = FriendInfoList.class, thread = 1)
    public void onFriendsList(com.yy.base.event.kvo.b r4) {
        FriendInfoList r5 = (FriendInfoList) r4.t();
        if (r5.getLoadState() != LoadState.SUCCESS) goto L9;
        if (r5.getUidList().isEmpty() == false) goto L7;
        wd(0);
        return;
    L7:
        wd(r5.getUidList().size());
        return;
    L9:
        if (r5.getLoadState() != LoadState.FAIL) goto L18;
        Object[] r0 = new Object[1];
        if (r5.getFailStateMsg() != null) goto L13;
        String r6 = "";
    L14:
        r0[0] = r6;
        m.l("HomeDrawerPage", "load friend list fail %s", r0);
        return;
    L13:
        r6 = r5.getFailStateMsg().a();
        goto L14
    }

    public void onPageHide() {
        this.W = true;
    }

    public void onPageShow() {
        u.q(new RunnableC2084b(this));
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        this.F.m(R.id.drawer_my_friend);
    }

    @Override // com.yy.hiyo.me.drawer.l
    public void pd(boolean r3) {
        super.pd(r3);
        if (r3 == false) goto L5;
        this.P.setVisibility(8);
        this.I.setVisibility(0);
        this.H.setVisibility(0);
        this.K.setVisibility(8);
        return;
    L5:
        this.P.setVisibility(0);
        this.I.setVisibility(8);
        this.H.setVisibility(8);
        this.K.setVisibility(0);
    }

    @Override // com.yy.hiyo.me.drawer.l
    public void uc() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_mine, this, true);
    }

    @KvoMethodAnnotation(name = "fansNum", sourceClass = RelationNumInfo.class, thread = 1)
    public void updateFansNumber(com.yy.base.event.kvo.b r5) {
        long r0 = ((RelationNumInfo) r5.t()).getFansNum();
        m.l("MinePage", "updateFansNumber:%s", new Object[]{Long.valueOf(r0)});
        this.L.setText(String.valueOf(r0));
        if (this.W == true) goto L5;
    L11:
        this.T = r0;
        return;
    L5:
        if (this.T >= r0) goto L11;
        if (this.r == true) goto L11;
        if (this.Q.getVisibility() != 8) goto L11;
        this.Q.setVisibility(8);
        goto L11
    }

    @KvoMethodAnnotation(name = "followNum", sourceClass = RelationNumInfo.class, thread = 1)
    public void updateFollowNumber(com.yy.base.event.kvo.b r5) {
        long r0 = ((RelationNumInfo) r5.t()).getFollowNum();
        if (r0 >= 0) goto L5;
        r0 = 0;
    L5:
        m.l("MinePage", "updateFollowNumber:%s", new Object[]{Long.valueOf(r0)});
        this.M.setText(String.valueOf(r0));
        if (this.W == true) goto L8;
    L14:
        this.U = r0;
        return;
    L8:
        if (this.U >= r0) goto L14;
        if (this.r == true) goto L14;
        if (this.R.getVisibility() != 8) goto L14;
        this.R.setVisibility(8);
        goto L14
    }

    public void vd(boolean r4) {
        YYLinearLayout r0 = this.P;
        if (r0 == null) goto L10;
        if (r4 == true) goto L6;
    L8:
        int r2 = 8;
    L9:
        r0.setVisibility(r2);
        goto L10
    L6:
        if (this.r == true) goto L8;
        r2 = 0;
    L10:
        ViewGroup.LayoutParams r1 = this.f991J.getLayoutParams();
        if (r4 == true) goto L13;
    L15:
        int r5 = w0.d(115.0f);
    L16:
        r1.height = r5;
        m.d("HomeDrawerPage", "updateExtraVisible:%s", new Object[]{Build.MODEL});
        return;
    L13:
        if (this.r == true) goto L15;
        r5 = getYiJiaViTopSize();
        goto L16
    }

    public void wd(int r3) {
        this.N.setText(String.valueOf(r3));
        if (this.W == true) goto L5;
    L11:
        this.V = r3;
        return;
    L5:
        if (this.V >= r3) goto L11;
        if (this.r == true) goto L11;
        if (this.S.getVisibility() != 8) goto L11;
        this.S.setVisibility(8);
        goto L11
    }
}
