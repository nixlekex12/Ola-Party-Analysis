package com.yy.game.wight;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.util.f;
import com.yy.base.ani.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.framework.bean.EmojiBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Random;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class GameEmotionAnimView extends YYFrameLayout {
    public static int j = -1;
    public static int k = -1;
    private Point[] a;
    private Point[] b;
    private Map<ValueAnimator, ImageView> c;
    private boolean d;
    private Random f;
    private Queue<c> g;
    private long h;
    private Runnable i;

    class a implements Runnable {
        final /* synthetic */ GameEmotionAnimView a;

        a(GameEmotionAnimView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (GameEmotionAnimView.gc(this.a).isEmpty() == false) goto L5;
            return;
        L5:
            this.a.removeCallbacks(this);
            c r0 = (c) GameEmotionAnimView.gc(this.a).poll();     // Catch: NoSuchElementException -> L10
            if (r0 == null) goto L13;
            GameEmotionAnimView.hc(this.a, r0.a);     // Catch: NoSuchElementException -> L10
        L13:
            if (GameEmotionAnimView.gc(this.a).isEmpty() == true) goto L18;
            GameEmotionAnimView r1 = this.a;
            r1.postDelayed(GameEmotionAnimView.jc(r1), 200);
            return;
        L18:
            return;
        L10:
            e = move-exception;
            m.e("GameEmotionAnimView", e);
            goto L13
        }
    }

    class b extends AnimatorListenerAdapter {
        final /* synthetic */ GameEmotionAnimView a;

        b(GameEmotionAnimView r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            super.onAnimationEnd(r2);
            View r3 = (View) GameEmotionAnimView.lc(this.a).remove(r2);
            if (r3 == null) goto L6;
            this.a.removeView(r3);
            return;
        }
    }

    private static class c {
        EmojiBean a;

        c(EmojiBean r1) {
            this.a = r1;
        }
    }

    static {
    }

    public GameEmotionAnimView(@NonNull Context r2) {
        this(r2, null);
    }

    public GameEmotionAnimView(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
        if (j != (-1)) goto L6;
        j = w0.d(80.0f);
        k = w0.d(40.0f);
        return;
    }

    public GameEmotionAnimView(@NonNull Context r4, @Nullable AttributeSet r5, int r6) {
        super(r4, r5, r6);
        this.a = new Point[]{new Point(0, 0)};
        this.b = new Point[]{new Point(-120, 450), new Point(120, 450), new Point(0, 450), new Point(-70, 450), new Point(70, 450), new Point(-50, 450), new Point(50, 450)};
        this.c = new HashMap(10);
        this.d = false;
        this.g = new LinkedList();
        this.h = 0;
        this.i = new a(this);
    }

    static /* synthetic */ Queue gc(GameEmotionAnimView r0) {
        return r0.g;
    }

    private Point getEndPointByRandom() {
        Point[] r0 = this.b;
        return r0[this.f.nextInt(r0.length)];
    }

    private Point getStartPointByRandom() {
        Point[] r0 = this.a;
        return r0[this.f.nextInt(r0.length)];
    }

    static /* synthetic */ void hc(GameEmotionAnimView r0, EmojiBean r1) {
        r0.uc(r1);
    }

    static /* synthetic */ Runnable jc(GameEmotionAnimView r0) {
        return r0.i;
    }

    static /* synthetic */ Map lc(GameEmotionAnimView r0) {
        return r0.c;
    }

    private ValueAnimator mc(View r8, Point r9, Point r10) {
        PropertyValuesHolder r1 = PropertyValuesHolder.ofFloat("alpha", new float[]{1.0f, 0.0f});
        int r3 = r9.x;
        PropertyValuesHolder r2 = PropertyValuesHolder.ofFloat("translationX", new float[]{r3, r10.x + r3});
        int r11 = r9.y;
        return g.d(r8, new PropertyValuesHolder[]{r1, r2, PropertyValuesHolder.ofFloat("translationY", new float[]{r11, r10.y + r11})});
    }

    private RecycleImageView pc() {
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(j, k);
        r0.gravity = 1;
        RecycleImageView r1 = new RecycleImageView(getContext());
        addView(r1, r0);
        return r1;
    }

    private void uc(EmojiBean r5) {
        if (r5.getId() < 0) goto L15;
        int r0 = r5.getId();
        List<Integer> r1 = f.a;
        if (r0 < r1.size()) goto L8;
        return;
    L8:
        if (this.d == true) goto L11;
        return;
    L11:
        if (this.f != null) goto L13;
        this.f = new Random();
    L13:
        Point r2 = getStartPointByRandom();
        Point r3 = getEndPointByRandom();
        RecycleImageView r4 = pc();
        r4.setImageDrawable(x0.e(r1.get(r5.getId()).intValue()));
        ValueAnimator r6 = mc(r4, r2, r3);
        r6.addListener(new b(this));
        this.c.put(r6, r4);
        r6.setDuration(2000);
        r6.setInterpolator(new LinearInterpolator());
        r6.start();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d = true;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.d = false;
        if (this.c.isEmpty() == true) goto L8;
        m.l("GameEmotionAnimView", "onDetachedFromWindow remove emotionItems", new Object[0]);
        Set<ValueAnimator> r0 = this.c.keySet();
        ArrayList r1 = new ArrayList();
        r1.addAll(r0);
        Iterator r2 = r1.iterator();
    L6:
        if (r2.hasNext() == false) goto L8;
        ((ValueAnimator) r2.next()).cancel();
    L8:
        super.onDetachedFromWindow();
    }

    public void qc(EmojiBean r8) {
        c r0 = new c(r8);
        if (this.g.size() <= 10) goto L5;
        return;
    L5:
        long r1 = SystemClock.uptimeMillis();
        if ((r1 - this.h) >= 100) goto L8;
        return;
    L8:
        this.h = r1;
        this.g.add(r0);
        if (this.g.size() != 1) goto L12;
        postDelayed(this.i, 200);
        return;
    }
}
