package com.yy.architecture;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.lifecycle.f0;
import androidx.lifecycle.h0;
import com.yy.base.g;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.mvp.base.h;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ViewConstructor"})
public class ViewModelWindow extends LifecycleWindow {
    private final h0 c;

    public ViewModelWindow(h r1, g0 r2, AbstractWindow.WindowLayerType r3, String r4) {
        super(r1, r2, r3, r4);
        this.c = getMvpContext().getViewModelStore();
    }

    public ViewModelWindow(h r1, g0 r2, String r3) {
        super(r1, r2, r3);
        this.c = getMvpContext().getViewModelStore();
    }

    private f0.b wc() {
        return new f0.a((Application) g.b);
    }

    @Override // com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onDetached() {
        this.c.a();
        super.onDetached();
    }

    public f0 xc() {
        return new f0(this.c, wc());
    }
}
