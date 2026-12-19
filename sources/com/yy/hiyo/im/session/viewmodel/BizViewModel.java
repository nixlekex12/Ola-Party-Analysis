package com.yy.hiyo.im.session.viewmodel;

import android.app.Activity;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.g0;
import com.yy.appbase.service.c0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.im.session.viewmodel.mvvm.AbstractAndroidViewModel;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes8.dex */
public class BizViewModel extends AbstractAndroidViewModel implements t {
    private c0 b;
    private WeakReference<com.yy.framework.core.ui.dialog.frame.h> c;
    private WeakReference<Activity> d;

    public BizViewModel(@NonNull Application r2) {
        super(r2);
        z.i().p(com.yy.framework.core.e.s, this);
        z.i().p(com.yy.framework.core.e.e, this);
    }

    public static <VM extends BizViewModel> VM bf(FragmentActivity r1, Class<VM> r2, c0 r3, com.yy.framework.core.ui.dialog.frame.h r4) {
        return (VM) ((BizViewModel) g0.a(r1).a(r2)).df(r1).ef(r4).ff(r3);
    }

    public Activity Ze() {
        WeakReference<Activity> r0 = this.d;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    public c0 af() {
        return this.b;
    }

    protected void cf() {
    }

    protected BizViewModel df(Activity r2) {
        this.d = new WeakReference(r2);
        return this;
    }

    protected BizViewModel ef(com.yy.framework.core.ui.dialog.frame.h r2) {
        this.c = new WeakReference(r2);
        return this;
    }

    protected BizViewModel ff(c0 r1) {
        this.b = r1;
        return this;
    }

    @Override // com.yy.framework.core.t
    public void notify(y r3) {
        int r0 = r3.a;
        if (r0 != com.yy.framework.core.e.s) goto L6;
        cf();
        return;
    L6:
        if (r0 == com.yy.framework.core.e.e) goto L8;
        return;
    L8:
        if (((Boolean) r3.b).booleanValue() == false) goto L10;
        onResume();
        return;
    L10:
        onPause();
    }
}
