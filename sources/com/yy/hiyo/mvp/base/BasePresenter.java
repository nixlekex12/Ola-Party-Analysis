package com.yy.hiyo.mvp.base;

import android.util.Log;
import androidx.annotation.CallSuper;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import com.yy.hiyo.mvp.base.h;
import javax.annotation.Nonnull;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public abstract class BasePresenter<T extends h> extends d0 implements e, androidx.lifecycle.m {

    @NotNull
    private final androidx.lifecycle.t<Boolean> _isDestroyedData;
    private boolean isInited;
    private T mMvpContext;

    @Nullable
    private androidx.lifecycle.d mObserverDestroy;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ BasePresenter a;
        final /* synthetic */ h b;

        public a(BasePresenter r1, h r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.isDestroyed() == true) goto L6;
            BasePresenter.access$addObserver(this.a, this.b);
            return;
        }
    }

    protected BasePresenter() {
        this._isDestroyedData = new androidx.lifecycle.t();
        this.mObserverDestroy = new BasePresenter$mObserverDestroy$1(this);
    }

    public static final /* synthetic */ void access$addObserver(BasePresenter r0, h r1) {
        r0.addObserver(r1);
    }

    private final void addObserver(T r3) {
        if (r3.isDestroy() == true) goto L5;
        r3.G2().getLifecycle().a(this);
        return;
    L5:
        com.yy.base.logger.m.d("BasePresenter", "出现了 mvpContext destroy 但是 presenter 没 destroy 的情况", new Object[0]);
        onDestroy();
    }

    private final void observeDestroy(T r2) {
        androidx.lifecycle.d r0 = this.mObserverDestroy;
        if (r0 == null) goto L6;
        r2.G2().getLifecycle().a(r0);
        return;
    }

    /* JADX INFO: renamed from: getLifeCycleOwner */
    public /* synthetic */ i mo770getLifeCycleOwner() {
        return d.a(this);
    }

    @Override // com.yy.hiyo.mvp.base.e
    @NotNull
    public T getMvpContext() {
        T r0 = this.mMvpContext;
        if (r0 != null) goto L6;
        Intrinsics.x("mMvpContext");
        return null;
    L6:
        return r0;
    }

    public /* synthetic */ BasePresenter getPresenter(Class r1) {
        return d.b(this, r1);
    }

    public /* synthetic */ h getPresenterContext() {
        return d.c(this);
    }

    public /* synthetic */ BasePresenter getViewModel(Class r1) {
        return d.d(this, r1);
    }

    @NotNull
    public LiveData<Boolean> isDestroyData() {
        return this._isDestroyedData;
    }

    public final boolean isDestroyed() {
        if (Intrinsics.c(Boolean.TRUE, this._isDestroyedData.f()) == true) goto L11;
        T r0 = this.mMvpContext;
        if (r0 != null) goto L8;
        Intrinsics.x("mMvpContext");
        r0 = null;
    L8:
        if (r0.isDestroy() == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final boolean isInited() {
        return this.isInited;
    }

    @CallSuper
    public void onDestroy() {
        this._isDestroyedData.q(Boolean.TRUE);
        getMvpContext().G2().getLifecycle().c(this);     // Catch: Exception -> L8
        androidx.lifecycle.d r0 = this.mObserverDestroy;     // Catch: Exception -> L8
        if (r0 == null) goto L6;
        getMvpContext().G2().getLifecycle().c(r0);     // Catch: Exception -> L8
    L6:
        this.mObserverDestroy = null;     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.d("BasePresenter", "onDestroy error: " + Log.getStackTraceString(e), new Object[0]);
    }

    @CallSuper
    public void onInit(@Nonnull @NotNull T r5) {
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        if (com.yy.base.utils.g.e() == false) goto L5;
        com.yy.base.logger.m.l("BasePresenter", "onInit %s, mvpContext %s", new Object[]{this, r5});
    L5:
        this.isInited = true;
        this.mMvpContext = r5;
        com.yy.base.taskexecutor.u.X(new a(this, r5), 0);
        observeDestroy(r5);
    }
}
