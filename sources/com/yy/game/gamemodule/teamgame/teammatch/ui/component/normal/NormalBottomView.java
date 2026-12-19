package com.yy.game.gamemodule.teamgame.teammatch.ui.component.normal;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.base.g;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.game.gamemodule.teamgame.teammatch.ui.widget.InviteListView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.teamgame.IInviteCallback;
import com.yy.hiyo.game.base.teamgame.InviteItem;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class NormalBottomView extends YYRelativeLayout implements com.yy.game.gamemodule.teamgame.teammatch.ui.base.a {
    private TextView a;
    private View b;
    private View c;
    private View d;
    private View f;
    private com.yy.game.gamemodule.teamgame.teammatch.ui.base.a.InterfaceC0956a g;
    private boolean h;
    private Animation i;
    private c j;
    private InviteListView k;
    private SVGAImageView l;
    private Button m;
    private Button n;

    class a implements View.OnClickListener {
        final /* synthetic */ NormalBottomView a;

        a(NormalBottomView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (NormalBottomView.S(this.a) != null) goto L5;
            return;
        L5:
            int r3 = r2.getId();
            if (r3 != R.id.tv_center_btn) goto L9;
            NormalBottomView.S(this.a).d();
            return;
        L9:
            if (r3 != R.id.iv_matching_cancel) goto L12;
            NormalBottomView.S(this.a).a();
            return;
        L12:
            if (r3 != R.id.iv_chat_btn) goto L15;
            NormalBottomView.S(this.a).b();
            return;
        L15:
            if (r3 != R.id.test_play_btn) goto L18;
            NormalBottomView.S(this.a).u2();
            return;
        L18:
            if (r3 != R.id.test_add_btn) goto L25;
            NormalBottomView.S(this.a).a3();
            return;
        }
    }

    class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ NormalBottomView a;

        b(NormalBottomView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            if (NormalBottomView.T(this.a) == null) goto L6;
            NormalBottomView.T(this.a).A();
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ NormalBottomView a;

        c(NormalBottomView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NormalBottomView.U(this.a) != null) goto L5;
            return;
        L5:
            if (NormalBottomView.U(this.a).getVisibility() != 0) goto L9;
            this.a.q();
            return;
        }
    }

    public NormalBottomView(Context r1, AttributeSet r2) {
        super(r1, r2);
        createView(r1);
    }

    public NormalBottomView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        createView(r1);
    }

    static /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.ui.base.a.InterfaceC0956a S(NormalBottomView r0) {
        return r0.g;
    }

    static /* synthetic */ SVGAImageView T(NormalBottomView r0) {
        return r0.l;
    }

    static /* synthetic */ View U(NormalBottomView r0) {
        return r0.d;
    }

    private Drawable V(int r7) {
        StateListDrawable r0 = new StateListDrawable();
        GradientDrawable r1 = new GradientDrawable();
        r1.setColor((16777215 & r7) | (-1308622848));
        r1.setCornerRadius(w0.d(24.0f));
        r0.addState(new int[]{android.R.attr.state_pressed}, r1);
        GradientDrawable r2 = new GradientDrawable();
        r2.setColor(r7);
        r2.setCornerRadius(w0.d(24.0f));
        r0.addState(new int[0], r2);
        return r0;
    }

    private void W(View r1, Drawable r2) {
        r1.setBackground(r2);
    }

    private void createView(Context r3) {
        LayoutInflater.from(r3).inflate(R.layout.view_bottom_operation, this, true);
        this.a = (TextView) findViewById(R.id.tv_center_btn);
        this.b = findViewById(R.id.iv_matching_cancel);
        this.c = findViewById(R.id.iv_chat_btn);
        this.d = findViewById(R.id.view_invite_tips);
        this.f = findViewById(R.id.iv_invite_tips_arrow);
        this.k = (InviteListView) findViewById(R.id.view_invite);
        this.l = (SVGAImageView) findViewById(R.id.svga_matching_guide);
        this.m = (Button) findViewById(R.id.test_play_btn);
        this.n = (Button) findViewById(R.id.test_add_btn);
        this.a.setTypeface(FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
        a r4 = new a(this);
        this.a.setOnClickListener(r4);
        this.b.setOnClickListener(r4);
        this.c.setOnClickListener(r4);
        this.m.setOnClickListener(r4);
        this.n.setOnClickListener(r4);
        i();
        if (g.f == false) goto L5;
        Button r5 = this.m;
        int r0 = 0;
    L6:
        r5.setVisibility(r0);
        this.n.setVisibility(r0);
        return;
    L5:
        r5 = this.m;
        r0 = 8;
        goto L6
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a
    public void E() {
        View r0 = this.b;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a
    public void I() {
        View r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) r0.getLayoutParams();
        if (this.h == false) goto L8;
        r1.addRule(10);
        r1.topMargin = w0.d(50.0f);
        r1.addRule(2, 0);
        this.f.setVisibility(4);
    L9:
        this.d.setVisibility(0);
        Animation r2 = this.i;
        if (r2 != null) goto L12;
    L14:
        ScaleAnimation r3 = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 1.0f);
        this.i = r3;
        r3.setDuration(200);
        this.i.setInterpolator(new AccelerateDecelerateInterpolator());
        this.d.setAnimation(this.i);
        this.i.start();
        if (this.j != null) goto L17;
        this.j = new c(this);
    L17:
        postDelayed(this.j, 3000);
        return;
    L12:
        if (r2.hasEnded() == true) goto L14;
        this.i.cancel();
        goto L14
    L8:
        r1.addRule(10, 0);
        r1.topMargin = 0;
        r1.addRule(2, R.id.view_invite);
        this.f.setVisibility(0);
        goto L9
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a
    public boolean P() {
        TextView r0 = this.a;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.getVisibility() != 0) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a
    public View getChatBtn() {
        return this.c;
    }

    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a
    public void i() {
        W(this.a, V(-16126));
        this.a.setText(x0.k(R.string.team_game_btn_match));
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a
    public void q() {
        Animation r0 = this.i;
        if (r0 == null) goto L8;
        if (r0.hasEnded() == true) goto L8;
        this.i.cancel();
    L8:
        if (this.d != null) goto L10;
        return;
    L10:
        this.i = null;
        c r1 = this.j;
        if (r1 == null) goto L13;
        removeCallbacks(r1);
    L13:
        this.d.setVisibility(8);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a
    public void setBarrageBtnShow(boolean r2) {
        View r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r2 == false) goto L7;
        int r3 = 0;
    L8:
        r0.setVisibility(r3);
        return;
    L7:
        r3 = 8;
        goto L8
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a
    public void setCenterBtnShow(boolean r2) {
        if (r2 == false) goto L4;
        TextView r3 = this.a;
        int r0 = 0;
    L5:
        r3.setVisibility(r0);
        return;
    L4:
        r3 = this.a;
        r0 = 4;
        goto L5
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a
    public void setInviteCallback(IInviteCallback r2) {
        InviteListView r0 = this.k;
        if (r0 == null) goto L6;
        r0.setCallback(r2);
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a
    public void setInviteDatas(List<InviteItem> r2) {
        InviteListView r0 = this.k;
        if (r0 == null) goto L6;
        r0.setDatas(r2);
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a
    public void setInviteTotalGone(boolean r2) {
        InviteListView r0 = this.k;
        if (r0 == null) goto L6;
        r0.setTotalGone(r2);
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a
    public void setInviteViewShow(boolean r2) {
        if (r2 == false) goto L4;
        InviteListView r3 = this.k;
        int r0 = 0;
    L5:
        r3.setVisibility(r0);
        return;
    L4:
        r3 = this.k;
        r0 = 4;
        goto L5
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a
    public void setMatchGuideVisible(boolean r4) {
        SVGAImageView r0 = this.l;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r4 == false) goto L7;
        r0.setVisibility(0);
        DyResLoader.a.k(this.l, com.yy.game.a.M, new b(this));
        return;
    L7:
        r0.setVisibility(8);
        this.l.I();
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a
    public void setMatching(boolean r2) {
        this.h = r2;
        int r0 = 8;
        if (r2 == false) goto L5;
        this.b.setVisibility(8);
        InviteListView r3 = this.k;
    L6:
        r3.setVisibility(r0);
        return;
    L5:
        this.b.setVisibility(8);
        r3 = this.k;
        r0 = 0;
        goto L6
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a
    public void setUiCallback(com.yy.game.gamemodule.teamgame.teammatch.ui.base.a.InterfaceC0956a r1) {
        this.g = r1;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a
    public void v() {
        W(this.a, V(-46483));
        this.a.setText(x0.k(R.string.team_game_btn_play));
    }
}
