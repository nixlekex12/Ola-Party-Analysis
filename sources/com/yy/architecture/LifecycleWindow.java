package com.yy.architecture;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.n;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.mvp.base.h;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ViewConstructor"})
public class LifecycleWindow extends DefaultWindow implements n {
    private h a;
    private boolean b;

    public LifecycleWindow(h r2, g0 r3, AbstractWindow.WindowLayerType r4, String r5) {
        super(r2.getContext(), r3, r4, r5);
        this.b = true;
        uc(r2);
    }

    public LifecycleWindow(h r2, g0 r3, String r4) {
        super(r2.getContext(), r3, r4);
        this.b = true;
        uc(r2);
    }

    private void uc(h r2) {
        this.a = r2;
        r2.G2().E0(Lifecycle.Event.ON_CREATE);
    }

    @Override // com.yy.framework.core.ui.r
    public void beforeHide() {
        super.beforeHide();
        this.a.G2().E0(Lifecycle.Event.ON_PAUSE);
    }

    @Override // androidx.lifecycle.n
    @NonNull
    public Lifecycle getLifecycle() {
        return this.a.getLifecycle();
    }

    public h getMvpContext() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        this.a.G2().E0(Lifecycle.Event.ON_START);
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        if (this.b == false) goto L6;
        this.a.G2().E0(Lifecycle.Event.ON_DESTROY);
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        this.a.G2().E0(Lifecycle.Event.ON_STOP);
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        this.a.G2().E0(Lifecycle.Event.ON_RESUME);
    }

    public void setDestroyWhenDetach(boolean r1) {
        this.b = r1;
    }
}
