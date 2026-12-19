package com.yy.game.module.gameroom.ui;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.t;
import com.yy.game.wight.GameEmotionAnimView;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.bean.EmojiBean;

/* JADX INFO: loaded from: classes5.dex */
public class i extends a {
    View e;
    View f;
    private GameEmotionAnimView g;
    private GameEmotionAnimView h;

    public i(Activity r1, RelativeLayout r2) {
        super(r1, r2);
    }

    @Override // com.yy.game.module.gameroom.ui.a
    public void g(boolean r2) {
        super.g(r2);
        if (r2 == true) goto L5;
        return;
    L5:
        if (this.e == null) goto L9;
        t.j(f(), this.e);
        return;
    }

    @Override // com.yy.game.module.gameroom.ui.a
    public void j(EmojiBean r2) {
        GameEmotionAnimView r0 = this.g;
        if (r0 == null) goto L6;
        r0.qc(r2);
        return;
    }

    @Override // com.yy.game.module.gameroom.ui.a
    public void k(EmojiBean r2) {
        GameEmotionAnimView r0 = this.h;
        if (r0 == null) goto L6;
        r0.qc(r2);
        return;
    }

    @Override // com.yy.game.module.gameroom.ui.a
    public void l(GameInfo r1) {
        super.l(r1);
        m(r1);
    }

    public void m(GameInfo r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        g r0 = this.d;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.Ja() != null) goto L9;
        return;
    L9:
        if (this.d.CC() != null) goto L12;
        return;
    L12:
        if (this.e != null) goto L16;
        View r1 = this.d.Ja().vO(r7);
        this.e = r1;
        if (r1 == null) goto L16;
        r1.setId(R.id.top_bar);
    L16:
        View r2 = this.e;
        if (r2 == null) goto L22;
        if ((r2.getParent() instanceof ViewGroup) == false) goto L22;
        ((ViewGroup) this.e.getParent()).removeView(this.e);
    L22:
        if (this.f != null) goto L24;
        this.f = this.d.CC().uO(r7);
    L24:
        View r8 = this.f;
        if (r8 == null) goto L30;
        if ((r8.getParent() instanceof ViewGroup) == false) goto L30;
        ((ViewGroup) this.f.getParent()).removeView(this.f);
    L30:
        if (this.g != null) goto L32;
        this.g = new GameEmotionAnimView(f());
    L32:
        GameEmotionAnimView r9 = this.g;
        if (r9 == null) goto L38;
        if ((r9.getParent() instanceof ViewGroup) == false) goto L38;
        ((ViewGroup) this.g.getParent()).removeView(this.g);
    L38:
        if (this.h != null) goto L40;
        this.h = new GameEmotionAnimView(f());
    L40:
        GameEmotionAnimView r10 = this.h;
        if (r10 == null) goto L46;
        if ((r10.getParent() instanceof ViewGroup) == false) goto L46;
        ((ViewGroup) this.h.getParent()).removeView(this.h);
    L46:
        if (this.f == null) goto L49;
        RelativeLayout.LayoutParams r11 = new RelativeLayout.LayoutParams(-1, -2);
        r11.addRule(12);
        r11.setMargins(0, 0, 0, x0.d(R.dimen.game_express_bottom));
        e().addView(this.f, r11);
    L49:
        if (this.e == null) goto L52;
        RelativeLayout.LayoutParams r12 = new RelativeLayout.LayoutParams(-2, -2);
        r12.addRule(10);
        r12.setMargins(0, x0.d(R.dimen.ver_game_top_padding), 0, 0);
        e().addView(this.e, r12);
    L52:
        if (this.g == null) goto L55;
        RelativeLayout.LayoutParams r13 = new RelativeLayout.LayoutParams(x0.d(R.dimen.game_emotion_dp), -1);
        r13.setMargins(0, x0.d(R.dimen.game_emotion_top_margin), 0, 0);
        r13.addRule(9);
        e().addView(this.g, r13);
    L55:
        if (this.h == null) goto L60;
        RelativeLayout.LayoutParams r14 = new RelativeLayout.LayoutParams(x0.d(R.dimen.game_emotion_dp), -1);
        r14.setMargins(0, x0.d(R.dimen.game_emotion_top_margin), 0, 0);
        r14.addRule(11);
        e().addView(this.h, r14);
        return;
    }
}
