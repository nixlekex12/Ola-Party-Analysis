package com.yy.game.gamemodule.teamgame.teammatch.ui.component.normal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AnimationSet;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.ui.utils.b;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x1;
import com.yy.game.gamemodule.teamgame.teammatch.ui.base.d;

/* JADX INFO: loaded from: classes5.dex */
public class NormalUserView extends YYRelativeLayout implements d {
    private RecycleImageView a;
    private TextView b;
    private TextView c;
    private View d;
    private View f;
    private View g;
    private View h;
    private AnimationSet i;

    class a implements Runnable {
        final /* synthetic */ NormalUserView a;

        a(NormalUserView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.S();
        }
    }

    public NormalUserView(Context r1, AttributeSet r2) {
        super(r1, r2);
        createView(r1);
    }

    public NormalUserView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        createView(r1);
    }

    private void T() {
        AnimationSet r0 = this.i;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        this.i = null;
    }

    private void createView(Context r4) {
        LayoutInflater.from(r4).inflate(R.layout.view_teamgame_record, this, true);
        this.a = (RecycleImageView) findViewById(R.id.iv_avatar);
        this.b = (TextView) findViewById(R.id.tv_win_count);
        this.c = (TextView) findViewById(R.id.tv_play_count);
        this.d = findViewById(R.id.iv_avatar_deco_top);
        this.f = findViewById(R.id.iv_avatar_deco_left);
        this.g = findViewById(R.id.iv_avatar_deco_right);
        this.h = findViewById(R.id.iv_back_light);
        TextView r5 = this.b;
        FontUtils.FontType r0 = FontUtils.FontType.DINMittelschriftAlternate;
        r5.setTypeface(FontUtils.b(r0));
        this.b.getPaint().setFakeBoldText(true);
        this.c.setTypeface(FontUtils.b(r0));
        this.c.getPaint().setFakeBoldText(true);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.d
    public void R(String r3, int r4) {
        g.R(this.a, "" + r3 + x1.s(75), b.a(r4));
        post(new a(this));
    }

    public void S() {
        if (this.i == null) goto L5;
        return;
    L5:
        int r1 = 0;
        this.i = new AnimationSet(false);
        RotateAnimation r0 = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        r0.setDuration(8000);
        r0.setFillAfter(true);
        r0.setInterpolator(new LinearInterpolator());
        r0.setRepeatMode(1);
        r0.setRepeatCount(-1);
        this.h.setAnimation(r0);
        this.i.addAnimation(r0);
        View[] r4 = {this.d, this.f, this.g};
    L6:
        if (r1 >= 3) goto L8;
        View r5 = r4[r1];
        TranslateAnimation r7 = new TranslateAnimation(0.0f, 0.0f, -10.0f, 10.0f);
        r7.setDuration(1000);
        r7.setFillAfter(true);
        r7.setInterpolator(new LinearInterpolator());
        r7.setRepeatMode(2);
        r7.setRepeatCount(-1);
        r5.setAnimation(r7);
        this.i.addAnimation(r7);
        r1 = r1 + 1;
        goto L6
    L8:
        this.i.start();
    }

    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.d
    public void setPlayCount(int r4) {
        this.c.setText("" + r4);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.View
    public void setVisibility(int r2) {
        if (r2 != getVisibility()) goto L5;
        return;
    L5:
        if (r2 != 0) goto L7;
        S();
    L8:
        super.setVisibility(r2);
        return;
    L7:
        T();
        goto L8
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.d
    public void setWinCount(int r4) {
        this.b.setText("" + r4);
    }
}
