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
public class NewGameCountdownView extends YYFrameLayout {
    private b a;
    private NewGameCountdownBgView b;
    private YYTextView c;
    private AnimationSet d;
    private int f;
    private boolean g;
    private Runnable h;

    class a implements Runnable {
        final /* synthetic */ NewGameCountdownView a;

        a(NewGameCountdownView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NewGameCountdownView.gc(this.a) == true) goto L5;
            return;
        L5:
            NewGameCountdownView.hc(this.a).e();
            NewGameCountdownView.mc(this.a).setText(String.valueOf((int) (NewGameCountdownView.jc(this.a) - NewGameCountdownView.lc(this.a))));
            NewGameCountdownView.mc(this.a).startAnimation(NewGameCountdownView.pc(this.a));
            if (NewGameCountdownView.lc(this.a) >= NewGameCountdownView.jc(this.a)) goto L8;
            this.a.postDelayed(this, 1000);
            return;
        L8:
            if (NewGameCountdownView.qc(this.a) == null) goto L12;
            NewGameCountdownView.qc(this.a).c();
            return;
        }
    }

    public interface b {
        void c();
    }

    public NewGameCountdownView(Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public NewGameCountdownView(Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.f = 1;
        this.h = new a(this);
        LayoutInflater.from(r1).inflate(R.layout.im_game_countdown_layout_new, this);
        this.b = (NewGameCountdownBgView) findViewById(R.id.game_countdown_bg);
        YYTextView r4 = (YYTextView) findViewById(R.id.number);
        this.c = r4;
        FontUtils.d(r4, FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
        this.d = (AnimationSet) AnimationUtils.loadAnimation(getContext(), R.anim.game_countdown_number_anim);
    }

    static /* synthetic */ boolean gc(NewGameCountdownView r0) {
        return r0.g;
    }

    private float getMax() {
        return 30.0f;
    }

    private int getProgress() {
        return this.b.getProgress();
    }

    static /* synthetic */ NewGameCountdownBgView hc(NewGameCountdownView r0) {
        return r0.b;
    }

    static /* synthetic */ float jc(NewGameCountdownView r0) {
        return r0.getMax();
    }

    static /* synthetic */ int lc(NewGameCountdownView r0) {
        return r0.getProgress();
    }

    static /* synthetic */ YYTextView mc(NewGameCountdownView r0) {
        return r0.c;
    }

    static /* synthetic */ AnimationSet pc(NewGameCountdownView r0) {
        return r0.d;
    }

    static /* synthetic */ b qc(NewGameCountdownView r0) {
        return r0.a;
    }

    public void destroy() {
        this.g = false;
        removeCallbacks(this.h);
        this.b.destroy();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void setBackgroundColor(int r2) {
        NewGameCountdownBgView r0 = this.b;
        if (r0 == null) goto L6;
        r0.setBackgroundColor(r2);
        return;
    }

    public void setCountdownFinishListener(b r1) {
        this.a = r1;
    }

    public void setStartTime(long r3) {
        this.b.d(this.f, r3);
    }

    public void setState(int r1) {
        this.f = r1;
    }

    public void uc() {
        this.g = true;
        this.c.setText(String.valueOf((int) (getMax() - getProgress())));
        removeCallbacks(this.h);
        post(this.h);
    }

    public void wc() {
        removeCallbacks(this.h);
        this.b.f();
    }
}
