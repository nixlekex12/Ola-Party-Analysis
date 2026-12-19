package com.yy.architecture;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.h0;
import androidx.lifecycle.i0;
import androidx.lifecycle.n;
import androidx.lifecycle.o;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.mvp.base.q;

/* JADX INFO: loaded from: classes5.dex */
public class LifecycleWindow2 extends DefaultWindow implements n, i0 {
    private Application a;
    private final o b;
    private h0 c;
    private f0 d;

    public LifecycleWindow2(Context r1, g0 r2, AbstractWindow.WindowLayerType r3, String r4) {
        super(r1, r2, r3, r4);
        this.b = new q(this);
        uc(r1);
    }

    public LifecycleWindow2(Context r1, g0 r2, String r3) {
        super(r1, r2, r3);
        this.b = new q(this);
        uc(r1);
    }

    public LifecycleWindow2(h r2, g0 r3, String r4) {
        super(r2.getContext(), r3, r4);
        this.b = new q(this);
        uc(r2.getContext());
    }

    private void uc(Context r2) {
        this.a = (Application) r2.getApplicationContext();
        this.b.o(Lifecycle.State.INITIALIZED);
    }

    @Override // com.yy.framework.core.ui.r
    public void beforeHide() {
        this.b.o(Lifecycle.State.STARTED);
        super.beforeHide();
        onPause();
    }

    @Override // com.yy.framework.core.ui.r
    public void beforeShow() {
        super.beforeShow();
        onStart();
        this.b.o(Lifecycle.State.STARTED);
    }

    @Override // androidx.lifecycle.n
    @NonNull
    public Lifecycle getLifecycle() {
        return this.b;
    }

    @Override // androidx.lifecycle.i0
    @NonNull
    public h0 getViewModelStore() {
        if (this.c != null) goto L6;
        this.c = new h0();
    L6:
        return this.c;
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        onCreate();
        this.b.o(Lifecycle.State.CREATED);
    }

    protected void onCreate() {
    }

    protected void onDestroy() {
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        this.b.o(Lifecycle.State.DESTROYED);
        super.onDetached();
        onDestroy();
        h0 r0 = this.c;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        this.b.o(Lifecycle.State.CREATED);
        super.onHidden();
        onStop();
    }

    protected void onPause() {
    }

    protected void onResume() {
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        onResume();
        this.b.o(Lifecycle.State.RESUMED);
    }

    protected void onStart() {
    }

    protected void onStop() {
    }

    public <VM extends d0> VM wc(Class<VM> r4) {
        if (this.d != null) goto L6;
        this.d = new f0(this, new f0.a(this.a));
    L6:
        return (VM) this.d.a(r4);
    }
}
