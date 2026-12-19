package com.yy.framework.core.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ViewConstructor"})
public class DefaultWindow extends r implements com.hgrouter.navigate.common.c {
    private final String TAG;
    Bundle mArguments;

    @Deprecated
    public interface a extends a0 {
        void e(DefaultWindow r1);

        void f(DefaultWindow r1);

        void l(DefaultWindow r1);

        void n(DefaultWindow r1);

        void p(DefaultWindow r1);
    }

    public DefaultWindow() {
        this.TAG = "DefaultWindow";
    }

    public DefaultWindow(Context r1, g0 r2, AbstractWindow.WindowLayerType r3, String r4) {
        super(r1, r2, r3, r4);
        this.TAG = "DefaultWindow";
        onInit(null);
    }

    public DefaultWindow(Context r1, g0 r2, String r3) {
        super(r1, r2, r3);
        this.TAG = "DefaultWindow";
    }

    @Deprecated
    public static void addGlobalMonitor(a r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        CopyOnWriteArrayList<a0> r0 = r.sGlobalMonitors;
        if (r0.contains(r2) == true) goto L8;
        r0.add(r2);
        return;
    }

    @Deprecated
    public static void removeGlobalMonitor(a r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        r.sGlobalMonitors.remove(r1);
    }

    public final Bundle getArguments() {
        return this.mArguments;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public void init(Context r1, g0 r2, AbstractWindow.WindowLayerType r3, String r4) {
        super.init(r1, r2, r3, r4);
    }

    @Override // com.hgrouter.navigate.common.c
    public void onInit(Bundle r1) {
        setArguments(r1);
    }

    @Override // com.hgrouter.navigate.common.c
    public void setArguments(Bundle r1) {
        this.mArguments = r1;
    }
}
