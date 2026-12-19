package com.scwang.smartrefresh.layout.api;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public interface d {
    void a(MotionEvent r1);

    void b(j r1);

    void c(boolean r1);

    ValueAnimator.AnimatorUpdateListener d(int r1);

    void e(h r1, View r2, View r3);

    boolean f();

    void g(int r1);

    @NonNull
    View getView();

    @NonNull
    View h();

    boolean i();
}
