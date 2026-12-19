package com.yy.framework.core.ui;

import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
public interface g0 {
    void beforeWindowHide(AbstractWindow r1);

    void beforeWindowShow(AbstractWindow r1);

    void dealWithNewPage(float r1, int r2);

    void onDrag(int r1);

    View onGetViewBehind(View r1);

    void onWindowAttach(AbstractWindow r1);

    void onWindowDetach(AbstractWindow r1);

    void onWindowExitEvent(boolean r1);

    void onWindowHidden(AbstractWindow r1);

    boolean onWindowKeyEvent(int r1, KeyEvent r2);

    void onWindowShown(AbstractWindow r1);
}
