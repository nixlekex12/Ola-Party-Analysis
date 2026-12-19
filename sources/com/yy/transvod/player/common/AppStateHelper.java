package com.yy.transvod.player.common;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.m;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
public class AppStateHelper implements m {
    private Context mContext;
    private WeakReference<IAppStateChangedListener> mIAppStateChangedListener;
    private boolean mIsAppOnBackground;

    public interface IAppStateChangedListener {
        void onAppInbackground();

        void onAppInfront();
    }

    public AppStateHelper(Context r3) {
        this.mIAppStateChangedListener = new WeakReference(null);
        this.mIsAppOnBackground = false;
        this.mContext = r3;
    }

    private boolean isMainThread() {
        if (Looper.getMainLooper() != Looper.myLooper()) goto L5;
        return true;
    L5:
        return false;
    }

    private void postMainThread(final Runnable r3) {
        if (isMainThread() == true) goto L5;
        new Handler(Looper.getMainLooper()).post(new AnonymousClass3(this, r3));
        return;
    L5:
        r3.run();
    }

    public void deinit() {
        postMainThread(new AnonymousClass2(this));
    }

    public void init() {
        postMainThread(new AnonymousClass1(this));
    }

    public boolean isAppOnBackground() {
        monitor-enter(this);
        boolean r0 = this.mIsAppOnBackground;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    void onBackground() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.mIsAppOnBackground == true) goto L8;
        this.mIsAppOnBackground = true;     // Catch: Throwable -> L10
        IAppStateChangedListener r0 = this.mIAppStateChangedListener.get();     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.onAppInbackground();     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    void onForeground() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.mIsAppOnBackground == false) goto L8;
        this.mIsAppOnBackground = false;     // Catch: Throwable -> L10
        IAppStateChangedListener r0 = this.mIAppStateChangedListener.get();     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.onAppInfront();     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
    }

    public void setListener(IAppStateChangedListener r2) {
        monitor-enter(this);
        this.mIAppStateChangedListener = new WeakReference(r2);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
