package com.yy.game.gamemodule.simplegame.single.list.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.live.party.R;
import com.yy.base.ani.a;
import com.yy.base.ani.f;
import com.yy.base.ani.g;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.game.gamemodule.simplegame.single.list.e;

/* JADX INFO: loaded from: classes5.dex */
public class SingleGamePlayButton extends YYFrameLayout {
    private ImageView a;
    private YYTextView b;
    private Button c;
    private AnimatorSet d;
    private AnimatorSet f;
    private int g;

    public SingleGamePlayButton(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public SingleGamePlayButton(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.g = x0.d(R.dimen.game_single_game_list_item_w);
        init();
    }

    private void gc() {
        setOnTouchListener(null);
        setClickable(false);
        AnimatorSet r1 = this.d;
        if (r1 == null) goto L8;
        if (r1.isRunning() == false) goto L8;
        this.d.cancel();
        this.c.setScaleY(1.0f);
    L8:
        if (this.c.getScaleY() == 1.0f) goto L10;
        return;
    L10:
        if (this.f != null) goto L13;
        ObjectAnimator r2 = g.a(this.c, View.SCALE_Y, new float[]{0.2f});
        ObjectAnimator r3 = g.a(this.c, View.ALPHA, new float[]{0.0f});
        AnimatorSet r4 = f.a();
        this.f = r4;
        a.c(r4, this.c, "");
        this.f.playTogether(new Animator[]{r2, r3});
    L13:
        if (this.f.isRunning() == true) goto L17;
        this.f.start();
        return;
    }

    private void hc() {
        e.a(this);
        setClickable(true);
        AnimatorSet r1 = this.f;
        if (r1 == null) goto L8;
        if (r1.isRunning() == false) goto L8;
        this.f.cancel();
        this.c.setScaleY(0.2f);
    L8:
        if (this.c.getScaleY() < 1.0f) goto L10;
        return;
    L10:
        if (this.d != null) goto L13;
        ObjectAnimator r2 = g.a(this.c, View.SCALE_Y, new float[]{1.0f});
        ObjectAnimator r3 = g.a(this.c, View.ALPHA, new float[]{1.0f});
        AnimatorSet r4 = f.a();
        this.d = r4;
        a.c(r4, this.c, "");
        this.d.playTogether(new Animator[]{r2, r3});
    L13:
        if (this.d.isRunning() == true) goto L17;
        this.d.start();
        return;
    }

    private void init() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_single_game_play_btn, this);
        Button r0 = (Button) findViewById(R.id.btn_single_game_play);
        this.c = r0;
        r0.setClickable(false);
        Button r1 = this.c;
        FontUtils.FontType r2 = FontUtils.FontType.WenYueXinQingNianTi;
        r1.setTypeface(FontUtils.b(r2));
        this.a = (ImageView) findViewById(R.id.iv_single_game_download_progress);
        YYTextView r3 = (YYTextView) findViewById(R.id.tv_single_game_downloading_text);
        this.b = r3;
        r3.setTypeface(FontUtils.b(r2));
    }

    public Button getPlayBtn() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void jc() {
        hc();
    }

    public void lc(float r6) {
        gc();
        float r7 = Math.min(1.0f, Math.max(0.0f, r6));
        this.b.setText(p1.p(x0.k(R.string.single_game_middle_page_download), new Object[]{((int) (100.0f * r7)) + "%"}));
        FrameLayout.LayoutParams r0 = (FrameLayout.LayoutParams) this.a.getLayoutParams();
        r0.width = (int) (((float) this.g) * r7);
        this.a.setLayoutParams(r0);
    }
}
