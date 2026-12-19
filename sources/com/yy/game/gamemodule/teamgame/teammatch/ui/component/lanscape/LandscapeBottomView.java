package com.yy.game.gamemodule.teamgame.teammatch.ui.component.lanscape;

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
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.teamgame.IInviteCallback;
import com.yy.hiyo.game.base.teamgame.InviteItem;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class LandscapeBottomView extends YYRelativeLayout implements com.yy.game.gamemodule.teamgame.teammatch.ui.base.a {
    private TextView a;
    private View b;
    private YYImageView c;
    private View d;
    private View f;
    private com.yy.game.gamemodule.teamgame.teammatch.ui.base.a.InterfaceC0956a g;
    private boolean h;
    private Animation i;
    private d j;
    private SVGAImageView k;
    private Button l;
    private Button m;

    class a implements View.OnClickListener {
        final /* synthetic */ LandscapeBottomView a;

        a(LandscapeBottomView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (LandscapeBottomView.S(this.a) != null) goto L5;
            return;
        L5:
            int r3 = r2.getId();
            if (r3 != R.id.tv_center_btn) goto L9;
            LandscapeBottomView.S(this.a).d();
            return;
        L9:
            if (r3 != R.id.iv_chat_btn) goto L12;
            LandscapeBottomView.S(this.a).b();
            return;
        L12:
            if (r3 != R.id.test_play_btn) goto L15;
            LandscapeBottomView.S(this.a).u2();
            return;
        L15:
            if (r3 != R.id.test_add_btn) goto L21;
            LandscapeBottomView.S(this.a).a3();
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ LandscapeBottomView a;

        b(LandscapeBottomView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            LandscapeBottomView.S(this.a).a();
        }
    }

    class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ LandscapeBottomView a;

        c(LandscapeBottomView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            if (LandscapeBottomView.T(this.a) == null) goto L6;
            LandscapeBottomView.T(this.a).A();
            return;
        }
    }

    class d implements Runnable {
        final /* synthetic */ LandscapeBottomView a;

        d(LandscapeBottomView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (LandscapeBottomView.U(this.a) != null) goto L5;
            return;
        L5:
            if (LandscapeBottomView.U(this.a).getVisibility() != 0) goto L9;
            this.a.q();
            return;
        }
    }

    public LandscapeBottomView(Context r1, AttributeSet r2) {
        super(r1, r2);
        createView(r1);
    }

    public LandscapeBottomView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        createView(r1);
    }

    static /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.ui.base.a.InterfaceC0956a S(LandscapeBottomView r0) {
        return r0.g;
    }

    static /* synthetic */ SVGAImageView T(LandscapeBottomView r0) {
        return r0.k;
    }

    static /* synthetic */ View U(LandscapeBottomView r0) {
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
        LayoutInflater.from(r3).inflate(R.layout.view_land_bottom_operation, this, true);
        this.a = (TextView) findViewById(R.id.tv_center_btn);
        YYImageView r4 = (YYImageView) findViewById(R.id.iv_chat_btn);
        this.c = r4;
        r4.setImageDrawable(new com.yy.weight.drawable.c(x0.e(R.drawable.ic_room_chat)));
        this.d = findViewById(R.id.view_invite_tips);
        this.f = findViewById(R.id.iv_invite_tips_arrow);
        this.k = (SVGAImageView) findViewById(R.id.svga_matching_guide);
        this.l = (Button) findViewById(R.id.test_play_btn);
        this.m = (Button) findViewById(R.id.test_add_btn);
        this.a.setTypeface(FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
        a r5 = new a(this);
        this.a.setOnClickListener(r5);
        this.c.setOnClickListener(r5);
        this.l.setOnClickListener(r5);
        this.m.setOnClickListener(r5);
        i();
        if (g.f == false) goto L5;
        Button r6 = this.l;
        int r0 = 0;
    L6:
        r6.setVisibility(r0);
        this.m.setVisibility(r0);
        return;
    L5:
        r6 = this.l;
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
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.h == true) goto L8;
        return;
    L8:
        RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) r0.getLayoutParams();
        r1.addRule(10);
        r1.addRule(3, 0);
        r1.topMargin = 0;
        this.d.setVisibility(0);
        Animation r2 = this.i;
        if (r2 != null) goto L11;
    L13:
        ScaleAnimation r3 = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 1.0f);
        this.i = r3;
        r3.setDuration(200);
        this.i.setInterpolator(new AccelerateDecelerateInterpolator());
        this.d.setAnimation(this.i);
        this.i.start();
        if (this.j != null) goto L16;
        this.j = new d(this);
    L16:
        postDelayed(this.j, 3000);
        return;
    L11:
        if (r2.hasEnded() == true) goto L13;
        this.i.cancel();
        goto L13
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
        d r1 = this.j;
        if (r1 == null) goto L13;
        removeCallbacks(r1);
    L13:
        this.d.setVisibility(8);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a
    public void setBarrageBtnShow(boolean r2) {
        YYImageView r0 = this.c;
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
        r0 = 8;
        goto L5
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a
    public void setInviteCallback(IInviteCallback r1) {
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a
    public void setInviteDatas(List<InviteItem> r1) {
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a
    public void setInviteTotalGone(boolean r1) {
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a
    public void setInviteViewShow(boolean r1) {
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a
    public void setMatchGuideVisible(boolean r4) {
        SVGAImageView r0 = this.k;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r4 == false) goto L7;
        r0.setVisibility(0);
        DyResLoader.a.k(this.k, com.yy.game.a.M, new c(this));
        return;
    L7:
        r0.setVisibility(8);
        this.k.I();
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a
    public void setMatching(boolean r3) {
        this.h = r3;
        View r0 = this.b;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
        return;
    }

    public void setMatchingCancelView(View r2) {
        this.b = r2;
        r2.setOnClickListener(new b(this));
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
