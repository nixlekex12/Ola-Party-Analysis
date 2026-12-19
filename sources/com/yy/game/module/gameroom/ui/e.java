package com.yy.game.module.gameroom.ui;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.game.wight.GameEmotionAnimView;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.bean.EmojiBean;

/* JADX INFO: loaded from: classes5.dex */
public class e extends a {
    View e;
    View f;
    private GameEmotionAnimView g;
    private GameEmotionAnimView h;

    public e(Activity r1, RelativeLayout r2) {
        super(r1, r2);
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

    public void m(GameInfo r8) {
        g r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.Ja() != null) goto L7;
        return;
    L7:
        if (this.d.CC() != null) goto L10;
        return;
    L10:
        if (this.e != null) goto L12;
        this.e = this.d.Ja().vO(r8);
    L12:
        View r1 = this.e;
        if (r1 == null) goto L18;
        if ((r1.getParent() instanceof ViewGroup) == false) goto L18;
        ((ViewGroup) this.e.getParent()).removeView(this.e);
    L18:
        if (this.f != null) goto L20;
        this.f = this.d.CC().uO(r8);
    L20:
        View r9 = this.f;
        if (r9 == null) goto L26;
        if ((r9.getParent() instanceof ViewGroup) == false) goto L26;
        ((ViewGroup) this.f.getParent()).removeView(this.f);
    L26:
        if (this.g != null) goto L28;
        this.g = new GameEmotionAnimView(f());
    L28:
        GameEmotionAnimView r10 = this.g;
        if (r10 == null) goto L34;
        if ((r10.getParent() instanceof ViewGroup) == false) goto L34;
        ((ViewGroup) this.g.getParent()).removeView(this.g);
    L34:
        if (this.h != null) goto L36;
        this.h = new GameEmotionAnimView(f());
    L36:
        GameEmotionAnimView r11 = this.h;
        if (r11 != null) goto L39;
    L41:
        RelativeLayout.LayoutParams r12 = new RelativeLayout.LayoutParams(-2, -2);
        r12.addRule(11);
        r12.addRule(15);
        r12.setMargins(0, 0, x0.d(R.dimen.game_express_bottom), 0);
        e().addView(this.f, r12);
        e().addView(this.e);
        RelativeLayout.LayoutParams r13 = new RelativeLayout.LayoutParams(x0.d(R.dimen.game_emotion_dp), -1);
        r13.setMargins(0, x0.d(R.dimen.ver_game_top_padding), 0, 0);
        e().addView(this.g, r13);
        RelativeLayout.LayoutParams r14 = new RelativeLayout.LayoutParams(x0.d(R.dimen.game_emotion_dp), -1);
        r14.setMargins(0, x0.d(R.dimen.ver_game_top_padding), 0, 0);
        r14.addRule(11);
        e().addView(this.h, r14);
        return;
    L39:
        if ((r11.getParent() instanceof ViewGroup) == false) goto L41;
        ((ViewGroup) this.h.getParent()).removeView(this.h);
        goto L41
    }
}
