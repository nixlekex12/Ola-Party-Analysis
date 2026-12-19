package com.yy.game.gamemodule.teamgame.teammatch.ui.component.lanscape;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.game.gamemodule.teamgame.helper.a;
import com.yy.game.gamemodule.teamgame.teammatch.ui.base.c;
import com.yy.game.gamemodule.teamgame.teammatch.ui.widget.ModeSwitcher;

/* JADX INFO: loaded from: classes5.dex */
public class LandscapeTopView extends YYRelativeLayout implements c, View.OnClickListener {
    private TextView a;
    private View b;
    private View c;
    private View d;
    private c.a f;
    private View g;
    private LinearLayout h;
    private ImageView i;
    private ModeSwitcher j;
    private a k;
    private YYTextView l;
    private YYTextView m;
    private YYLinearLayout n;
    private com.yy.game.gamemodule.teamgame.teammatch.ui.a o;

    public LandscapeTopView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.o = new com.yy.game.gamemodule.teamgame.teammatch.ui.a();
        createView(r1);
    }

    public LandscapeTopView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.o = new com.yy.game.gamemodule.teamgame.teammatch.ui.a();
        createView(r1);
    }

    private void createView(Context r3) {
        LayoutInflater.from(r3).inflate(R.layout.view_room_land_top, this, true);
        this.a = (TextView) findViewById(R.id.tv_title);
        this.b = findViewById(R.id.iv_back);
        this.c = findViewById(R.id.iv_rules);
        this.d = findViewById(R.id.team_tip);
        this.g = findViewById(R.id.guide_tip_back);
        this.h = (LinearLayout) findViewById(R.id.rl_mode_select);
        this.i = (ImageView) findViewById(R.id.iv_mode_select_arrow);
        this.j = (ModeSwitcher) findViewById(R.id.ts_mode);
        this.l = (YYTextView) findViewById(R.id.tv_gold_tips);
        this.l = (YYTextView) findViewById(R.id.tv_gold_tips);
        this.m = (YYTextView) findViewById(R.id.tv_gold_change);
        this.n = (YYLinearLayout) findViewById(R.id.ll_coins);
        this.a.setTypeface(FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
        this.b.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.d.setOnClickListener(this);
        this.h.setOnClickListener(this);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.c
    public void D() {
        a r0 = this.k;
        if (r0 == null) goto L6;
        r0.j();
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.c
    public void K(boolean r2) {
        YYLinearLayout r0 = this.n;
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

    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.c
    public void k() {
        if (this.k != null) goto L5;
        this.k = new a(this.c, this.g, this.d);
    L5:
        this.k.i();
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.c
    public void l(String r12, long r13, long r15, boolean r17) {
        YYLinearLayout r5 = this.n;
        if (r5 == null) goto L6;
        this.o.d(r12, this.l, this.m, r5, r13, r15, r17);
        return;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (this.f != null) goto L5;
        return;
    L5:
        int r3 = r2.getId();
        if (r3 != R.id.iv_back) goto L9;
        this.f.d();
        return;
    L9:
        if (r3 != R.id.iv_rules) goto L12;
        this.f.a();
        return;
    L12:
        if (r3 != R.id.team_tip) goto L15;
        this.f.b();
        return;
    L15:
        if (r3 != R.id.rl_mode_select) goto L21;
        this.f.c();
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.c
    public void setBackIconShow(boolean r2) {
        if (r2 == false) goto L4;
        View r3 = this.b;
        int r0 = 0;
    L5:
        r3.setVisibility(r0);
        return;
    L4:
        r3 = this.b;
        r0 = 8;
        goto L5
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.c
    public void setMode(String r2) {
        this.j.setText(r2);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.c
    public void setModeClickEnable(boolean r2) {
        if (r2 == false) goto L4;
        this.j.setTextColor(-1);
        ImageView r3 = this.i;
        int r0 = R.drawable.ic_game_mode_select_arrow;
    L5:
        r3.setImageResource(r0);
        return;
    L4:
        this.j.setTextColor(Integer.MAX_VALUE);
        r3 = this.i;
        r0 = R.drawable.ic_game_mode_select_arrow_disable;
        goto L5
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.c
    public void setModeClickable(boolean r3) {
        int r0 = 0;
        if (r3 == false) goto L5;
        this.h.setBackgroundResource(R.drawable.selector_game_mode_select);
        ImageView r4 = this.i;
    L6:
        r4.setVisibility(r0);
        return;
    L5:
        this.h.setBackgroundResource(0);
        r4 = this.i;
        r0 = 4;
        goto L6
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.c
    public void setRulesIconShow(boolean r2) {
        if (r2 == false) goto L4;
        View r3 = this.c;
        int r0 = 0;
    L5:
        r3.setVisibility(r0);
        return;
    L4:
        r3 = this.c;
        r0 = 8;
        goto L5
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.c
    public void setTitle(String r2) {
        this.a.setText(r2);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.c
    public void setUiCallback(c.a r1) {
        this.f = r1;
    }
}
