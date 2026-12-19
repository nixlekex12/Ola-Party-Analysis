package com.yy.architecture;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.f0;
import androidx.lifecycle.h0;
import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import androidx.lifecycle.k0;
import androidx.lifecycle.n;
import androidx.lifecycle.o;
import com.hgrouter.HgRouter;
import com.yy.framework.core.ui.DefaultWindow;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public class DefaultRouterPage extends DefaultWindow implements n, i0 {

    @NotNull
    private final o a;

    @Nullable
    private h0 b;

    @NotNull
    private final j c;

    public DefaultRouterPage() {
        this.a = new o(this);
        this.c = k.b(DefaultRouterPage$mDefaultFactory$2.INSTANCE);
        xc();
    }

    public static /* synthetic */ void wc(DefaultRouterPage r0, boolean r1, int r2, Object r3) {
        if (r3 != null) goto L9;
        if ((r2 & 1) == 0) goto L6;
        r1 = true;
    L6:
        r0.uc(r1);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: finish");
    }

    private final void xc() {
        j0.a(this, this);
        k0.a(this, this);
    }

    protected void Ac(@Nullable Bundle r1) {
    }

    @Override // com.yy.framework.core.ui.r
    public void beforeHide() {
        super.beforeHide();
        this.a.h(Lifecycle.Event.ON_PAUSE);
        onPause();
    }

    @Override // com.yy.framework.core.ui.r
    public void beforeShow() {
        super.beforeShow();
        this.a.h(Lifecycle.Event.ON_START);
        onStart();
    }

    @Override // androidx.lifecycle.n
    @NotNull
    public Lifecycle getLifecycle() {
        return this.a;
    }

    @NotNull
    public final f0.b getMDefaultFactory() {
        return (f0.b) this.c.getValue();
    }

    @Override // androidx.lifecycle.i0
    @NotNull
    public h0 getViewModelStore() {
        if ((!isDetached()) == false) goto L10;
        if (this.b != null) goto L7;
        this.b = new h0();
    L7:
        h0 r0 = this.b;
        Intrinsics.e(r0);
        return r0;
    L10:
        throw new IllegalStateException("Can't access ViewModels from detached window".toString());
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        this.a.h(Lifecycle.Event.ON_CREATE);
        Ac(getArguments());
    }

    protected void onDestroy() {
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        this.a.h(Lifecycle.Event.ON_DESTROY);
        onDestroy();
        h0 r0 = this.b;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        this.a.h(Lifecycle.Event.ON_STOP);
        onStop();
    }

    protected void onPause() {
    }

    protected void onResume() {
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        this.a.h(Lifecycle.Event.ON_RESUME);
        onResume();
    }

    protected void onStart() {
    }

    protected void onStop() {
    }

    protected final void uc(boolean r1) {
        HgRouter.m(r1);
    }
}
