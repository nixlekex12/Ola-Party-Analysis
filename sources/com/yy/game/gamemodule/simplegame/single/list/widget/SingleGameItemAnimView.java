package com.yy.game.gamemodule.simplegame.single.list.widget;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.annotation.FloatRange;
import com.live.party.R;
import com.yy.base.ani.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.a1;
import com.yy.hiyo.game.base.SingleGameExtInfo;

/* JADX INFO: loaded from: classes5.dex */
public class SingleGameItemAnimView extends YYRelativeLayout {
    private static final int h = 0;
    private RecycleImageView a;
    private RecycleImageView b;
    private RecycleImageView c;
    private RecycleImageView[] d;
    private Animator[][] f;
    private int g;

    static {
        h = a1.f().b(20);
    }

    public SingleGameItemAnimView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public SingleGameItemAnimView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        init();
    }

    private Animator[] S(View r8, float r9, @FloatRange float r10, long r11) {
        double r2 = r9;
        double r12 = ((double) (r10 / 180.0f)) * 3.141592653589793d;
        float[] r1 = {(float) (Math.cos(r12) * r2), (float) (r2 * Math.sin(r12))};
        ObjectAnimator r13 = g.a(r8, View.TRANSLATION_X, new float[]{0.0f, r1[0]});
        r13.setInterpolator(new LinearInterpolator());
        r13.setRepeatCount(-1);
        r13.setRepeatMode(2);
        r13.setDuration(r11);
        ObjectAnimator r14 = g.a(r8, View.TRANSLATION_Y, new float[]{0.0f, r1[1]});
        r14.setInterpolator(new LinearInterpolator());
        r14.setRepeatCount(-1);
        r14.setRepeatMode(2);
        r14.setDuration(r11);
        return new Animator[]{r13, r14};
    }

    private void T() {
        double r0 = Math.cos(0.7853981633974483d);
        int r2 = h;
        float r3 = (float) ((((double) r2) * r0) * (-1.0d));
        float r4 = (float) ((((double) r2) * r0) * (-1.0d));
        float r5 = (float) (((double) r2) * r0);
        this.a.setTranslationX(r3);
        this.a.setTranslationY(r4);
        this.a.setAlpha(0.0f);
        RecycleImageView r1 = this.c;
        r1.setTranslationX((float) (((double) r2) * r0));
        this.c.setTranslationY(r5);
        this.c.setAlpha(0.0f);
        this.b.setTranslationX(r3);
        this.b.setTranslationY(r5);
        this.b.setAlpha(0.0f);
    }

    private void U() {
        if (this.f != null) goto L14;
        Animator[][] r0 = new Animator[3][];
        this.f = r0;
        RecycleImageView r2 = this.a;
        if (r2 == null) goto L7;
        r0[0] = S(r2, a1.f().b(8), 45.0f, 3500);
    L7:
        RecycleImageView r9 = this.c;
        if (r9 == null) goto L10;
        this.f[1] = S(r9, a1.f().b(12), 100.0f, 3000);
    L10:
        RecycleImageView r5 = this.b;
        if (r5 == null) goto L15;
        this.f[2] = S(r5, a1.f().b(12), 315.0f, 3000);
        return;
    L15:
        return;
    }

    private void V() {
        RecycleImageView[] r0 = this.d;
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        RecycleImageView r3 = r0[r2];
        if (r3 == null) goto L7;
        r3.setTranslationX(0.0f);
        r3.setTranslationY(0.0f);
    L7:
        r2 = r2 + 1;
        goto L3
    }

    private void init() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_single_game_anim_view, this);
        this.a = (RecycleImageView) findViewById(R.id.iv_single_game_anim_item_lt);
        this.b = (RecycleImageView) findViewById(R.id.iv_single_game_anim_item_lb);
        RecycleImageView r0 = (RecycleImageView) findViewById(R.id.iv_single_game_anim_item_rc);
        this.c = r0;
        this.d = new RecycleImageView[]{this.a, r0, this.b};
        U();
        setClipChildren(false);
        T();
    }

    public void W() {
        V();
        Animator[][] r0 = this.f;
        if (r0 == null) goto L15;
        int r1 = r0.length;
        int r3 = 0;
    L5:
        if (r3 >= r1) goto L21;
        Animator[] r4 = r0[r3];
        if (r4 == null) goto L14;
        int r5 = r4.length;
        int r6 = 0;
    L9:
        if (r6 >= r5) goto L14;
        Animator r7 = r4[r6];
        if (r7 == null) goto L13;
        r7.start();
    L13:
        r6 = r6 + 1;
    L14:
        r3 = r3 + 1;
        goto L5
    L21:
        return;
    }

    public void X() {
        Animator[][] r0 = this.f;
        if (r0 == null) goto L15;
        int r1 = r0.length;
        int r3 = 0;
    L5:
        if (r3 >= r1) goto L15;
        Animator[] r4 = r0[r3];
        if (r4 == null) goto L14;
        int r5 = r4.length;
        int r6 = 0;
    L9:
        if (r6 >= r5) goto L14;
        Animator r7 = r4[r6];
        if (r7 == null) goto L13;
        r7.cancel();
    L13:
        r6 = r6 + 1;
    L14:
        r3 = r3 + 1;
    L15:
        V();
    }

    public void Y(@FloatRange float r7) {
        if (m.o() == true) goto L5;
        m.o();
    L5:
        float r8 = Math.min(0.1f, Math.abs(r7));
        float r0 = 1.0f - (r8 / 0.1f);
        float r9 = (r8 / 0.2f) + 1.0f;
        RecycleImageView[] r1 = this.d;
        int r2 = r1.length;
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L13;
        RecycleImageView r4 = r1[r3];
        r4.setAlpha(r0);
        if (Float.isNaN(r9) == true) goto L17;
        if (Float.isInfinite(r9) == true) goto L18;
        r4.setScaleX(r9);
        r4.setScaleY(r9);
        r3 = r3 + 1;
        goto L6
    L18:
        return;
    L17:
        return;
    }

    public void Z(int r2, SingleGameExtInfo r3) {
        this.g = r2;
        this.a.setImageDrawable(null);
        this.c.setImageDrawable(null);
        this.b.setImageDrawable(null);
        if (r3 == null) goto L6;
        com.yy.base.imageloader.g.Q(this.a, r3.animLeftTop);
        com.yy.base.imageloader.g.Q(this.c, r3.animRightCenter);
        com.yy.base.imageloader.g.Q(this.b, r3.animLeftBottom);
        return;
    }

    public int getCurPosition() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
