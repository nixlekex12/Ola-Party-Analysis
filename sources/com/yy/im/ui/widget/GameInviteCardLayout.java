package com.yy.im.ui.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.appbase.ui.toast.h;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.e0;
import com.yy.base.utils.network.g;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.widget.GameLabelView;
import com.yy.weight.image.RoundConerImageView;
import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
public class GameInviteCardLayout extends YYRelativeLayout implements GameCountdownView.b, View.OnClickListener {
    private ClickAndScaleButton a;
    private ClickAndScaleAutoFixButton b;
    private ClickAndScaleAutoFixButton c;
    private GameCountdownView d;
    private YYTextView f;
    private RecycleImageView g;
    private RoundConerImageView h;
    private View i;
    private YYImageView j;
    private View k;
    private GameLabelView l;
    private int m;
    private GameInfo n;
    private d o;
    private String p;
    private boolean q;
    private boolean r;
    private Animation s;
    private boolean t;

    class a implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ GameInviteCardLayout b;

        a(GameInviteCardLayout r1, View r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.setEnabled(true);
        }
    }

    class b implements Runnable {
        final /* synthetic */ GameInviteCardLayout a;

        b(GameInviteCardLayout r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            GameInviteCardLayout r0 = this.a;
            GameInviteCardLayout.U(r0, GameInviteCardLayout.S(r0).getMeasuredWidth() + GameInviteCardLayout.T(this.a).getMeasuredWidth());
            if (GameInviteCardLayout.V(this.a) == null) goto L6;
            GameInviteCardLayout.T(this.a).startAnimation(GameInviteCardLayout.V(this.a));
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ GameInviteCardLayout a;

        c(GameInviteCardLayout r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (GameInviteCardLayout.V(this.a) == null) goto L6;
            GameInviteCardLayout.V(this.a).cancel();
            return;
        }
    }

    public interface d {
        void h(int r1, boolean r2, GameInfo r3, String r4, GameInviteCardLayout r5, boolean r6);
    }

    public GameInviteCardLayout(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public GameInviteCardLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.m = 1;
        View.inflate(r1, R.layout.im_game_invite_card_layout_a, this);
        this.d = (GameCountdownView) findViewById(R.id.countdown_view);
        this.a = (ClickAndScaleButton) findViewById(R.id.btn_cancel);
        this.b = (ClickAndScaleAutoFixButton) findViewById(R.id.btn_decline);
        this.c = (ClickAndScaleAutoFixButton) findViewById(R.id.btn_join);
        this.f = (YYTextView) findViewById(R.id.game_title_tv);
        this.h = (RoundConerImageView) findViewById(R.id.rciv_game_cover);
        this.g = (RecycleImageView) findViewById(R.id.game_cover_iv);
        this.i = findViewById(R.id.mask_layout);
        this.k = findViewById(R.id.fl_join);
        this.j = (YYImageView) findViewById(R.id.iv_light);
        this.l = (GameLabelView) findViewById(R.id.game_label);
        this.d.setCountdownFinishListener(this);
        this.a.setOnClickListener(this);
        this.b.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.d.setBackgroundColor(-872415232);
        YYTextView r4 = this.f;
        FontUtils.FontType r5 = FontUtils.FontType.WenYueXinQingNianTi;
        r4.setTypeface(FontUtils.b(r5));
        this.a.setTypeface(FontUtils.b(r5));
        this.b.setTypeface(FontUtils.b(r5));
        this.c.setTypeface(FontUtils.b(r5));
        Z();
        W();
    }

    private void K1() {
        u.W(new b(this));
    }

    static /* synthetic */ ClickAndScaleAutoFixButton S(GameInviteCardLayout r0) {
        return r0.c;
    }

    static /* synthetic */ YYImageView T(GameInviteCardLayout r0) {
        return r0.j;
    }

    static /* synthetic */ void U(GameInviteCardLayout r0, int r1) {
        r0.Y(r1);
    }

    static /* synthetic */ Animation V(GameInviteCardLayout r0) {
        return r0.s;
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
        if (this.s != null) goto L11;
        if (r3 > 0) goto L7;
        return;
    L7:
        if (e0.i() == false) goto L9;
        r3 = -r3;
    L9:
        TranslateAnimation r0 = new TranslateAnimation(0.0f, r3, 0.0f, 0.0f);
        this.s = r0;
        r0.setFillAfter(false);
        this.s.setRepeatCount(-1);
        this.s.setDuration(300);
        this.s.setStartOffset(1000);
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
        this.d.setVisibility(8);
        this.i.setVisibility(8);
        this.d.destroy();
        d r1 = this.o;
        if (r1 == null) goto L6;
        r1.h(r9, r10, this.n, this.p, this, this.t);
        this.t = false;
        return;
    }

    private void g0() {
        u.W(new c(this));
    }

    @Override // com.yy.im.ui.widget.GameCountdownView.b
    public void c() {
        int r0 = this.m;
        if (r0 != 1) goto L6;
        b0(0, true);
        return;
    L6:
        if (r0 != 2) goto L10;
        b0(1, true);
        return;
    }

    public void c0() {
        this.i.setVisibility(8);
        this.d.setVisibility(8);
        this.d.destroy();
    }

    public void d0(int r2, boolean r3) {
        int r0 = (r2 * 3) / 400;
        int r4 = (r2 * 7) / 400;
        if (r3 == false) goto L5;
        int r1 = r0 + 13;
    L6:
        this.f.setTextSize(r1);
        return;
    L5:
        r1 = 16 - r0;
        goto L6
    }

    public void f0() {
        this.r = true;
        this.d.setVisibility(8);
        this.i.setVisibility(8);
        this.d.destroy();
    }

    public GameInfo getData() {
        return this.n;
    }

    public String getPkId() {
        return this.p;
    }

    public int getState() {
        return this.m;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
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
        if (this.q == false) goto L16;
        return;
    L16:
        if (g.N(com.yy.base.g.b) == true) goto L19;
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
        g0();
    }

    public void setCoverHeight(int r3) {
        RoundConerImageView r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.i == null) goto L9;
        RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) r0.getLayoutParams();
        r1.height = r3;
        this.h.setLayoutParams(r1);
        RelativeLayout.LayoutParams r2 = (RelativeLayout.LayoutParams) this.i.getLayoutParams();
        r2.height = r3;
        this.i.setLayoutParams(r2);
        return;
    }

    public void setDownloadState(boolean r3) {
        this.q = r3;
        ClickAndScaleAutoFixButton r0 = this.c;
        if (r3 == false) goto L5;
        int r1 = R.string.im_download;
    L6:
        r0.setText(r1);
        Z();
        this.c.setDownloading(r3);
        if (r3 == false) goto L9;
        g0();
        return;
    L9:
        K1();
        return;
    L5:
        r1 = R.string.join;
        goto L6
    }

    public void setJoinBtnStatus(boolean r2) {
        ClickAndScaleAutoFixButton r0 = this.c;
        if (r0 == null) goto L6;
        r0.setEnabled(r2);
        return;
    }

    public void setOnlyOne(boolean r2) {
        if (r2 == false) goto L4;
        YYTextView r3 = this.f;
        float r0 = 16.0f;
    L5:
        r3.setTextSize(r0);
        return;
    L4:
        r3 = this.f;
        r0 = 13.0f;
        goto L5
    }

    public void setOperateListener(d r1) {
        this.o = r1;
    }

    public void setStartTime(long r2) {
        this.d.setStartTime(r2);
    }

    public void setState(int r4) {
        this.m = r4;
        this.d.setState(r4);
        if (r4 != 2) goto L6;
        this.a.setVisibility(8);
        this.b.setVisibility(0);
        this.c.setVisibility(0);
        this.k.setVisibility(0);
        K1();
        return;
    L6:
        if (r4 != 1) goto L10;
        this.a.setVisibility(0);
        this.b.setVisibility(8);
        this.c.setVisibility(8);
        this.k.setVisibility(8);
        return;
    }
}
