package com.yy.im.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;

/* JADX INFO: loaded from: classes9.dex */
public class GameCountdownView extends YYFrameLayout {
    private boolean a;
    private b b;
    private GameCountdownBgView c;
    private YYTextView d;
    private AnimationSet f;
    private int g;
    private Runnable h;

    class a implements Runnable {
        final /* synthetic */ GameCountdownView a;

        a(GameCountdownView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            GameCountdownView.gc(this.a).d();
            GameCountdownView.lc(this.a).setText(String.valueOf((int) (GameCountdownView.hc(this.a) - GameCountdownView.jc(this.a))));
            GameCountdownView.lc(this.a).startAnimation(GameCountdownView.mc(this.a));
            if (GameCountdownView.jc(this.a) >= GameCountdownView.hc(this.a)) goto L5;
            this.a.postDelayed(this, 1000);
            return;
        L5:
            if (GameCountdownView.pc(this.a) == null) goto L9;
            GameCountdownView.pc(this.a).c();
            return;
        }
    }

    public interface b {
        void c();
    }

    public GameCountdownView(Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public GameCountdownView(Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.g = 1;
        this.h = new a(this);
        LayoutInflater.from(r1).inflate(R.layout.im_game_countdown_layout, this);
        this.c = (GameCountdownBgView) findViewById(R.id.game_countdown_bg);
        YYTextView r4 = (YYTextView) findViewById(R.id.number);
        this.d = r4;
        FontUtils.d(r4, FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
        this.f = (AnimationSet) AnimationUtils.loadAnimation(getContext(), R.anim.game_countdown_number_anim);
    }

    static /* synthetic */ GameCountdownBgView gc(GameCountdownView r0) {
        return r0.c;
    }

    private float getMax() {
        return 30.0f;
    }

    private int getProgress() {
        return this.c.getProgress();
    }

    static /* synthetic */ float hc(GameCountdownView r0) {
        return r0.getMax();
    }

    static /* synthetic */ int jc(GameCountdownView r0) {
        return r0.getProgress();
    }

    static /* synthetic */ YYTextView lc(GameCountdownView r0) {
        return r0.d;
    }

    static /* synthetic */ AnimationSet mc(GameCountdownView r0) {
        return r0.f;
    }

    static /* synthetic */ b pc(GameCountdownView r0) {
        return r0.b;
    }

    public void destroy() {
        this.a = true;
        removeCallbacks(this.h);
        this.c.destroy();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        destroy();
    }

    @Override // android.view.View
    public void setBackgroundColor(int r2) {
        GameCountdownBgView r0 = this.c;
        if (r0 == null) goto L6;
        r0.setBackgroundColor(r2);
        return;
    }

    public void setCountdownFinishListener(b r1) {
        this.b = r1;
    }

    public void setStartTime(long r3) {
        this.c.c(this.g, r3);
    }

    public void setState(int r1) {
        this.g = r1;
    }
}
