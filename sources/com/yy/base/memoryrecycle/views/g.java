package com.yy.base.memoryrecycle.views;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Animation;

/* JADX INFO: loaded from: classes5.dex */
public interface g {

    public interface a {
        void onStartAnimation(g r1, Animation r2);

        void onViewInvisible(g r1);

        void onViewVisible(g r1);
    }

    void addListener(a r1);

    boolean canRecycleRes();

    boolean closeAutoRecycleDrawables();

    Drawable getBackgroundInner();

    View getTheRealView();

    String getWindowName();

    boolean isAttachToWindow();

    boolean isWindowInVisible();

    void onWindowInvisible();

    void onWindowRealVisible();

    boolean recycleRes();

    void removeListener(a r1);

    void setBackgroundToNull();
}
