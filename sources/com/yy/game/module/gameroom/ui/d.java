package com.yy.game.module.gameroom.ui;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.game.module.gameroom.topbar.BaseInfoView;
import com.yy.game.module.gameroom.topbar.m;
import com.yy.game.wight.GameEmotionAnimView;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.bean.EmojiBean;

/* JADX INFO: loaded from: classes5.dex */
public class d extends e implements f {
    com.yy.game.module.gameroom.topbar.a i;
    private GameEmotionAnimView j;
    private GameEmotionAnimView k;
    private GameEmotionAnimView l;
    private GameEmotionAnimView m;

    class a implements Runnable {
        final /* synthetic */ BaseInfoView a;
        final /* synthetic */ d b;

        a(d r1, BaseInfoView r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            d r0 = this.b;
            r0.r(this.a, d.n(r0));
        }
    }

    class b implements Runnable {
        final /* synthetic */ BaseInfoView a;
        final /* synthetic */ d b;

        b(d r1, BaseInfoView r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            d r0 = this.b;
            r0.r(this.a, d.o(r0));
        }
    }

    class c implements Runnable {
        final /* synthetic */ BaseInfoView a;
        final /* synthetic */ d b;

        c(d r1, BaseInfoView r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            d r0 = this.b;
            r0.r(this.a, d.p(r0));
        }
    }

    /* JADX INFO: renamed from: com.yy.game.module.gameroom.ui.d$d, reason: collision with other inner class name */
    class RunnableC0983d implements Runnable {
        final /* synthetic */ BaseInfoView a;
        final /* synthetic */ d b;

        RunnableC0983d(d r1, BaseInfoView r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            d r0 = this.b;
            r0.r(this.a, d.q(r0));
        }
    }

    public d(Activity r1, RelativeLayout r2) {
        super(r1, r2);
    }

    static /* synthetic */ GameEmotionAnimView n(d r0) {
        return r0.j;
    }

    static /* synthetic */ GameEmotionAnimView o(d r0) {
        return r0.k;
    }

    static /* synthetic */ GameEmotionAnimView p(d r0) {
        return r0.l;
    }

    static /* synthetic */ GameEmotionAnimView q(d r0) {
        return r0.m;
    }

    @Override // com.yy.game.module.gameroom.ui.f
    public void a(EmojiBean r2) {
        GameEmotionAnimView r0 = this.k;
        if (r0 == null) goto L6;
        r0.qc(r2);
        return;
    }

    @Override // com.yy.game.module.gameroom.ui.f
    public void b(EmojiBean r2) {
        GameEmotionAnimView r0 = this.l;
        if (r0 == null) goto L6;
        r0.qc(r2);
        return;
    }

    @Override // com.yy.game.module.gameroom.ui.f
    public void c(EmojiBean r2) {
        GameEmotionAnimView r0 = this.j;
        if (r0 == null) goto L6;
        r0.qc(r2);
        return;
    }

    @Override // com.yy.game.module.gameroom.ui.f
    public void d(EmojiBean r2) {
        GameEmotionAnimView r0 = this.m;
        if (r0 == null) goto L6;
        r0.qc(r2);
        return;
    }

    @Override // com.yy.game.module.gameroom.ui.e
    public void m(GameInfo r6) {
        if (r6 != null) goto L4;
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
        if (this.f != null) goto L14;
        this.f = this.d.CC().uO(r6);
    L14:
        View r1 = this.f;
        if (r1 == null) goto L20;
        if ((r1.getParent() instanceof ViewGroup) == false) goto L20;
        ((ViewGroup) this.f.getParent()).removeView(this.f);
    L20:
        if (this.e != null) goto L24;
        View r7 = this.d.Ja().vO(r6);
        this.e = r7;
        if (r7 == null) goto L24;
        r7.setId(R.id.top_bar);
    L24:
        View r8 = this.e;
        if (r8 != null) goto L27;
    L29:
        this.i = this.d.Ja().tO();
        if (this.f == null) goto L33;
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(-2, -1);
        r9.addRule(11);
        r9.setMargins(0, w0.d(60.0f), x0.d(R.dimen.game_express_bottom), 0);
        e().addView(this.f, r9);
    L33:
        if (this.e == null) goto L35;
        RelativeLayout.LayoutParams r10 = new RelativeLayout.LayoutParams(-1, -2);
        r10.addRule(10);
        r10.setMargins(0, x0.d(R.dimen.ver_game_top_padding), 0, 0);
        e().addView(this.e, r10);
    L35:
        this.j = new GameEmotionAnimView(f());
        RelativeLayout.LayoutParams r11 = new RelativeLayout.LayoutParams(x0.d(R.dimen.game_emotion_dp), -1);
        e().addView(this.j, r11);
        this.k = new GameEmotionAnimView(f());
        RelativeLayout.LayoutParams r12 = new RelativeLayout.LayoutParams(x0.d(R.dimen.game_emotion_dp), -1);
        e().addView(this.k, r12);
        this.l = new GameEmotionAnimView(f());
        RelativeLayout.LayoutParams r13 = new RelativeLayout.LayoutParams(x0.d(R.dimen.game_emotion_dp), -1);
        e().addView(this.l, r13);
        this.m = new GameEmotionAnimView(f());
        RelativeLayout.LayoutParams r14 = new RelativeLayout.LayoutParams(x0.d(R.dimen.game_emotion_dp), -1);
        e().addView(this.m, r14);
        com.yy.game.module.gameroom.topbar.a r15 = this.i;
        if ((r15 instanceof m) == false) goto L41;
        BaseInfoView r16 = ((m) r15).m();
        r16.post(new a(this, r16));
        BaseInfoView r17 = ((m) this.i).n();
        r17.post(new b(this, r17));
        BaseInfoView r18 = ((m) this.i).o();
        r18.post(new c(this, r18));
        BaseInfoView r19 = ((m) this.i).p();
        r19.post(new RunnableC0983d(this, r19));
        return;
    L41:
        return;
    L27:
        if ((r8.getParent() instanceof ViewGroup) == false) goto L29;
        ((ViewGroup) this.e.getParent()).removeView(this.e);
        goto L29
    }

    public void r(BaseInfoView r5, GameEmotionAnimView r6) {
        int[] r1 = new int[2];
        r5.getLocationInWindow(r1);
        RelativeLayout.LayoutParams r2 = (RelativeLayout.LayoutParams) r6.getLayoutParams();
        r2.topMargin = r1[1];
        r2.leftMargin = (r1[0] + (r5.getWidth() / 2)) - (w0.d(150.0f) / 2);
        r2.addRule(9);
        r6.setLayoutParams(r2);
    }
}
