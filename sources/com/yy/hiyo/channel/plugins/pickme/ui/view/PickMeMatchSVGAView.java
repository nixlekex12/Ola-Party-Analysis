package com.yy.hiyo.channel.plugins.pickme.ui.view;

import android.content.Context;
import android.graphics.Color;
import android.text.TextPaint;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.taskexecutor.u;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class PickMeMatchSVGAView extends SVGAImageView {
    private TextPaint s;
    private TextPaint t;
    private TextPaint u;
    private TextPaint v;
    private com.yy.hiyo.channel.plugins.pickme.ui.callback.e w;
    private com.opensource.svgaplayer.e x;

    class a implements com.opensource.svgaplayer.e {
        final /* synthetic */ PickMeMatchSVGAView a;

        a(PickMeMatchSVGAView r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(a r0) {
            r0.c();
        }

        private /* synthetic */ void c() {
            PickMeMatchSVGAView.K(this.a, true);
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
            u.W(new e(this));
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    public PickMeMatchSVGAView(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        this.x = new a(this);
        M(r1);
    }

    public PickMeMatchSVGAView(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.x = new a(this);
        M(r1);
    }

    static /* synthetic */ void K(PickMeMatchSVGAView r0, boolean r1) {
        r0.L(r1);
    }

    private void L(boolean r2) {
        com.yy.hiyo.channel.plugins.pickme.ui.callback.e r0 = this.w;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    private void M(Context r1) {
        setLoops(1);
        setCallback(this.x);
    }

    private TextPaint getCharmValuePaint() {
        if (this.v != null) goto L5;
        this.v = new TextPaint();
    L5:
        this.v.setColor(-1);
        this.v.setTextSize(20.0f);
        return this.v;
    }

    private TextPaint getLeftIndexPaint() {
        if (this.t != null) goto L5;
        this.t = new TextPaint();
    L5:
        this.t.setColor(Color.parseColor("#ea3c74"));
        this.t.setTextSize(20.0f);
        return this.t;
    }

    private TextPaint getNickNamePaint() {
        if (this.s != null) goto L5;
        this.s = new TextPaint();
    L5:
        this.s.setTextSize(25.0f);
        this.s.setColor(-1);
        return this.s;
    }

    private TextPaint getRightIndexPaint() {
        if (this.u != null) goto L5;
        this.u = new TextPaint();
    L5:
        this.u.setTextSize(20.0f);
        this.u.setColor(Color.parseColor("#15cade"));
        return this.u;
    }

    @Override // com.opensource.svgaplayer.SVGAImageView, android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        clearAnimation();
    }

    public void setPlayMatchEffectEnd(@NonNull com.yy.hiyo.channel.plugins.pickme.ui.callback.e r1) {
        this.w = r1;
    }
}
