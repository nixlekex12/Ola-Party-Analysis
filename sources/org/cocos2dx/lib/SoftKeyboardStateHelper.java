package org.cocos2dx.lib;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes11.dex */
public class SoftKeyboardStateHelper implements ViewTreeObserver.OnGlobalLayoutListener {
    private View mActivityRootView;
    private boolean mIsSoftKeyboardOpened;
    private int mKeyboardHeight;
    private OnSoftKeyboardStateListener mListener;

    public interface OnSoftKeyboardStateListener {
        void onSoftKeyboardClosed();

        void onSoftKeyboardHeightChanged(int r1);

        void onSoftKeyboardOpened(int r1);
    }

    public SoftKeyboardStateHelper(View r1) {
        this.mActivityRootView = r1;
        reset();
    }

    private void notifyOnSoftKeyboardClosed() {
        Log.d("SoftKeyboardStateHelper", "notifyOnSoftKeyboardClosed");
        OnSoftKeyboardStateListener r0 = this.mListener;
        if (r0 == null) goto L6;
        r0.onSoftKeyboardClosed();
        return;
    }

    private void notifyOnSoftKeyboardHeightChanged(int r3) {
        Log.d("SoftKeyboardStateHelper", "notifyOnSoftKeyboardHeightChanged: " + r3);
        OnSoftKeyboardStateListener r0 = this.mListener;
        if (r0 == null) goto L6;
        r0.onSoftKeyboardHeightChanged(r3);
        return;
    }

    private void notifyOnSoftKeyboardOpened(int r3) {
        Log.d("SoftKeyboardStateHelper", "notifyOnSoftKeyboardOpened: " + r3);
        OnSoftKeyboardStateListener r0 = this.mListener;
        if (r0 == null) goto L6;
        r0.onSoftKeyboardOpened(r3);
        return;
    }

    private void reset() {
        this.mIsSoftKeyboardOpened = false;
        this.mKeyboardHeight = 0;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        Rect r0 = new Rect();
        this.mActivityRootView.getWindowVisibleDisplayFrame(r0);
        int r1 = this.mActivityRootView.getRootView().getHeight();
        int r2 = r1 / 3;
        int r3 = r1 - (r0.bottom - r0.top);
        Log.d("SoftKeyboardStateHelper", "onGlobalLayout: screenHeight: " + r1 + ", diffHeight: " + r3);
        if (this.mIsSoftKeyboardOpened == true) goto L9;
        if (r3 <= r2) goto L7;
        this.mIsSoftKeyboardOpened = true;
        notifyOnSoftKeyboardOpened(r3);
    L14:
        this.mKeyboardHeight = r3;
        return;
    L7:
        if (r3 == this.mKeyboardHeight) goto L14;
    L13:
        notifyOnSoftKeyboardHeightChanged(r3);
        goto L14
    L9:
        if (r3 >= r2) goto L12;
        this.mIsSoftKeyboardOpened = false;
        notifyOnSoftKeyboardClosed();
        goto L14
    L12:
        if (r3 == this.mKeyboardHeight) goto L14;
        goto L13
    }

    public void setOnSoftKeyboardStateListener(OnSoftKeyboardStateListener r1) {
        this.mListener = r1;
    }

    public void subscribe() {
        this.mActivityRootView.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    public void unsubcribe() {
        this.mActivityRootView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        reset();
    }
}
