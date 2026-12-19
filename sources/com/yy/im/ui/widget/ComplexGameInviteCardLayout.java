package com.yy.im.ui.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import com.live.party.R;
import com.yy.appbase.ui.toast.h;
import com.yy.appbase.ui.widget.RoundedImageView;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.widget.GameLabelView;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class ComplexGameInviteCardLayout extends YYRelativeLayout implements NewGameCountdownView.b, View.OnClickListener {
    private GameHeaderView A;
    private YYTextView B;
    private ClickAndScaleButton a;
    private ClickAndScaleAutoFixButton b;
    private ClickAndScaleAutoFixButton c;
    private View d;
    private NewGameCountdownView f;
    private YYTextView g;
    private RecycleImageView h;
    private RoundedImageView i;
    private RoundedImageView j;
    private RoundedImageView k;
    private YYImageView l;
    private View m;
    private GameLabelView n;
    private int o;
    private GameInfo p;
    private d q;
    private String r;
    private String s;
    private Map<String, Object> t;
    private boolean u;
    private boolean v;
    private Animation w;
    private YYImageView x;
    private YYTextView y;
    private GameHeaderView z;

    class a implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ ComplexGameInviteCardLayout b;

        a(ComplexGameInviteCardLayout r1, View r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.setEnabled(true);
        }
    }

    class b implements Runnable {
        final /* synthetic */ ComplexGameInviteCardLayout a;

        b(ComplexGameInviteCardLayout r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ComplexGameInviteCardLayout r0 = this.a;
            ComplexGameInviteCardLayout.U(r0, ComplexGameInviteCardLayout.S(r0).getMeasuredWidth() + ComplexGameInviteCardLayout.T(this.a).getMeasuredWidth());
            if (ComplexGameInviteCardLayout.V(this.a) == null) goto L6;
            ComplexGameInviteCardLayout.T(this.a).startAnimation(ComplexGameInviteCardLayout.V(this.a));
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ ComplexGameInviteCardLayout a;

        c(ComplexGameInviteCardLayout r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ComplexGameInviteCardLayout.V(this.a) == null) goto L6;
            ComplexGameInviteCardLayout.V(this.a).cancel();
            return;
        }
    }

    public interface d {
        void a(int r1, boolean r2, GameInfo r3, String r4, ComplexGameInviteCardLayout r5, Map<String, Object> r6);
    }

    public ComplexGameInviteCardLayout(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public ComplexGameInviteCardLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.o = 1;
        View.inflate(r1, R.layout.layout_im_game_card, this);
        this.f = (NewGameCountdownView) findViewById(R.id.countdown_view);
        this.a = (ClickAndScaleButton) findViewById(R.id.btn_cancel);
        this.b = (ClickAndScaleAutoFixButton) findViewById(R.id.btn_decline);
        this.c = (ClickAndScaleAutoFixButton) findViewById(R.id.btn_join);
        this.g = (YYTextView) findViewById(R.id.game_title_tv);
        this.z = (GameHeaderView) findViewById(R.id.gameHeaderView);
        this.A = (GameHeaderView) findViewById(R.id.gameOtherHeaderView);
        this.x = (YYImageView) findViewById(R.id.mGameMask);
        this.y = (YYTextView) findViewById(R.id.mGameMaskTip);
        this.i = (RoundedImageView) findViewById(R.id.rciv_game_cover);
        this.j = (RoundedImageView) findViewById(R.id.rciv_zhezhao);
        this.h = (RecycleImageView) findViewById(R.id.game_cover_iv);
        this.k = (RoundedImageView) findViewById(R.id.mask_layout);
        this.m = findViewById(R.id.fl_join);
        this.l = (YYImageView) findViewById(R.id.iv_light);
        this.n = (GameLabelView) findViewById(R.id.game_label);
        this.d = findViewById(R.id.mGameOverTip);
        this.B = (YYTextView) findViewById(R.id.tv_win_count);
        this.f.setCountdownFinishListener(this);
        this.a.setOnClickListener(this);
        this.b.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.f.setBackgroundColor(1308622847);
        this.y.setTypeface(FontUtils.b(FontUtils.FontType.HagoTitle));
        Z();
        W();
    }

    private void K1() {
        u.W(new b(this));
    }

    static /* synthetic */ ClickAndScaleAutoFixButton S(ComplexGameInviteCardLayout r0) {
        return r0.c;
    }

    static /* synthetic */ YYImageView T(ComplexGameInviteCardLayout r0) {
        return r0.l;
    }

    static /* synthetic */ void U(ComplexGameInviteCardLayout r0, int r1) {
        r0.Y(r1);
    }

    static /* synthetic */ Animation V(ComplexGameInviteCardLayout r0) {
        return r0.w;
    }

    private void W() {
        if ("ru".equalsIgnoreCase(Locale.getDefault().getLanguage()) == false) goto L5;
    L8:
        ClickAndScaleAutoFixButton r0 = this.c;
        boolean r1 = true;
    L9:
        r0.setAutoFit(r1);
        this.b.setAutoFit(r1);
        return;
    L5:
        if ("pt".equalsIgnoreCase(Locale.getDefault().getLanguage()) == true) goto L8;
        r0 = this.c;
        r1 = false;
        goto L9
    }

    private void X(View r4) {
        r4.setEnabled(false);
        r4.postDelayed(new a(this, r4), 1000);
    }

    private void Y(int r3) {
        if (this.w != null) goto L11;
        if (r3 > 0) goto L7;
        return;
    L7:
        if (e0.i() == false) goto L9;
        r3 = -r3;
    L9:
        TranslateAnimation r0 = new TranslateAnimation(0.0f, r3, 0.0f, 0.0f);
        this.w = r0;
        r0.setFillAfter(false);
        this.w.setRepeatCount(-1);
        this.w.setDuration(300);
        this.w.setStartOffset(1000);
        return;
    }

    private void Z() {
        String r0 = this.c.getText().toString();
        if (TextUtils.isEmpty(r0) == false) goto L6;
        return;
    L6:
        if (r0.equalsIgnoreCase(getResources().getString(R.string.join)) == true) goto L8;
        return;
    L8:
        if ("ru".equalsIgnoreCase(Locale.getDefault().getLanguage()) == false) goto L12;
        this.c.setText(getResources().getString(R.string.accept));
        return;
    }

    private void b0(int r9, boolean r10) {
        this.j.setVisibility(0);
        this.f.setVisibility(8);
        this.k.setVisibility(8);
        this.f.destroy();
        d r1 = this.q;
        if (r1 == null) goto L6;
        r1.a(r9, r10, this.p, this.r, this, this.t);
        return;
    }

    private void k0() {
        u.W(new c(this));
    }

    @Override // com.yy.im.ui.widget.NewGameCountdownView.b
    public void c() {
        int r0 = this.o;
        if (r0 != 1) goto L6;
        b0(0, true);
        return;
    L6:
        if (r0 != 2) goto L10;
        b0(1, true);
        return;
    }

    public void c0() {
        this.x.setVisibility(8);
        this.z.setVisibility(8);
        this.A.setVisibility(8);
        this.d.setVisibility(8);
        this.y.setVisibility(8);
        this.y.setText("");
    }

    public void d0(GameInfo r1, String r2, String r3, Map<String, Object> r4) {
        this.p = r1;
        this.r = r2;
        this.s = r3;
        this.t = r4;
        g.Q(this.i, r1.getImIconUrl());
        if (p1.E(this.s) == true) goto L5;
        YYTextView r5 = this.g;
        String r6 = r1.getGname() + "-" + this.s;
    L6:
        r5.setText(r6);
        this.n.setGameLabel(r1.getGameLabel());
        return;
    L5:
        r5 = this.g;
        r6 = r1.getGname();
        goto L6
    }

    public void f0(String r5, String r6) {
        this.x.setVisibility(0);
        this.y.setVisibility(0);
        this.y.setText(x0.k(R.string.im_game_lost));
        this.z.setVisibility(0);
        this.z.gc(r5 + x1.s(75));
        this.z.hc(2);
        this.z.jc(false);
        this.A.setVisibility(0);
        this.A.gc(r6 + x1.s(75));
        this.A.hc(2);
        this.A.jc(false);
        this.x.setImageResource(R.drawable.im_game_result_lost_mask);
        this.f.setVisibility(8);
    }

    public void g0(String r5, String r6) {
        this.x.setVisibility(0);
        this.y.setVisibility(0);
        this.y.setText(x0.k(R.string.im_game_tie));
        this.z.setVisibility(0);
        this.z.gc(r5 + x1.s(75));
        this.z.hc(3);
        this.z.jc(false);
        this.A.setVisibility(0);
        this.A.gc(r6 + x1.s(75));
        this.A.hc(3);
        this.A.jc(false);
        this.x.setImageResource(R.drawable.im_game_result_tie_mask);
        this.f.setVisibility(8);
    }

    public GameInfo getData() {
        return this.p;
    }

    public String getPkId() {
        return this.r;
    }

    public int getState() {
        return this.o;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void h0(String r5, String r6) {
        this.x.setVisibility(0);
        this.y.setVisibility(0);
        this.y.setText(x0.k(R.string.im_game_win));
        this.z.setVisibility(0);
        this.z.gc(r5 + x1.s(75));
        this.z.hc(1);
        this.z.jc(false);
        this.A.setVisibility(0);
        this.A.gc(r6 + x1.s(75));
        this.A.hc(1);
        this.A.jc(true);
        this.x.setImageResource(R.drawable.im_game_result_win_mask);
        this.f.setVisibility(8);
    }

    public void i0() {
        if (this.v == true) goto L6;
        this.j.setVisibility(8);
        this.k.setVisibility(0);
        this.f.setVisibility(0);
        this.f.uc();
        return;
    }

    public void j0() {
        NewGameCountdownView r0 = this.f;
        if (r0 == null) goto L6;
        r0.wc();
        return;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r5) {
        if (r5.getId() != R.id.btn_cancel) goto L7;
        m.l("GameInviteCardLayout", "点击cancel", new Object[0]);
        b0(0, false);
    L5:
        X(r5);
        return;
    L7:
        if (r5.getId() != R.id.btn_decline) goto L11;
        int r0 = 1;
    L9:
        b0(r0, false);
        goto L5
    L11:
        if (r5.getId() == R.id.btn_join) goto L13;
        return;
    L13:
        if (this.u == false) goto L16;
        return;
    L16:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L19;
        h.c(x0.k(R.string.network_error), 0);
        return;
    L19:
        this.c.setText(R.string.im_game_launching);
        r0 = 2;
        goto L9
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k0();
    }

    public void setJoinBtnStatus(boolean r2) {
        ClickAndScaleAutoFixButton r0 = this.c;
        if (r0 == null) goto L6;
        r0.setEnabled(r2);
        return;
    }

    public void setLostState(String r4) {
        this.x.setVisibility(0);
        this.y.setVisibility(0);
        this.y.setText(x0.k(R.string.im_game_lost));
        this.z.setVisibility(0);
        this.z.gc(r4 + x1.s(75));
        this.z.hc(2);
        this.z.jc(false);
        this.x.setImageResource(R.drawable.im_game_result_lost_mask);
        this.f.setVisibility(8);
    }

    public void setOperateListener(d r1) {
        this.q = r1;
    }

    public void setStartTime(long r2) {
        this.f.setStartTime(r2);
    }

    public void setState(int r4) {
        this.o = r4;
        this.f.setState(r4);
        if (r4 != 2) goto L6;
        c0();
        this.a.setVisibility(8);
        this.b.setVisibility(0);
        this.c.setVisibility(0);
        this.m.setVisibility(0);
        K1();
        return;
    L6:
        if (r4 != 1) goto L8;
        c0();
        this.a.setVisibility(0);
        this.b.setVisibility(8);
        this.c.setVisibility(8);
        this.m.setVisibility(8);
        return;
    L8:
        this.a.setVisibility(8);
        this.b.setVisibility(8);
        this.c.setVisibility(8);
        this.m.setVisibility(8);
        this.d.setVisibility(0);
    }

    public void setTieState(String r4) {
        this.x.setVisibility(0);
        this.y.setVisibility(0);
        this.y.setText(x0.k(R.string.im_game_tie));
        this.z.setVisibility(0);
        this.z.gc(r4 + x1.s(75));
        this.z.hc(3);
        this.z.jc(false);
        this.x.setImageResource(R.drawable.im_game_result_tie_mask);
        this.f.setVisibility(8);
    }

    public void setWinCount(int r6) {
        if (r6 <= 0) goto L4;
        this.B.setVisibility(0);
        this.B.setText(x0.l(R.string.game_match_win_count_title, new Object[]{Integer.valueOf(r6)}));
        this.i.n();
        this.j.n();
        this.k.n();
        return;
    L4:
        this.B.setVisibility(8);
        this.i.o(w0.d(12.0f), w0.d(3.0f), 0.0f, 0.0f);
        this.j.o(w0.d(12.0f), w0.d(3.0f), 0.0f, 0.0f);
        this.k.o(w0.d(12.0f), w0.d(3.0f), 0.0f, 0.0f);
    }

    public void setWinState(String r4) {
        this.x.setVisibility(0);
        this.y.setVisibility(0);
        this.y.setText(x0.k(R.string.im_game_win));
        this.z.setVisibility(0);
        this.z.gc(r4 + x1.s(75));
        this.z.hc(1);
        this.z.jc(true);
        this.x.setImageResource(R.drawable.im_game_result_win_mask);
        this.f.setVisibility(8);
    }
}
