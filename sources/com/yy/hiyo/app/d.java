package com.yy.hiyo.app;

import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    public static /* synthetic */ void a(int r0, int r1, Intent r2) {
        i(r0, r1, r2);
    }

    public static /* synthetic */ void b(int r0, int r1, Intent r2) {
        j(r0, r1, r2);
    }

    public static /* synthetic */ void c(int r0, int r1, Intent r2) {
        h(r0, r1, r2);
    }

    public static void d(com.yy.hiyo.home.base.startup.j r7, int r8, int r9, Intent r10) {
        if (r8 == 1) goto L24;
        if (r8 == 2) goto L24;
        if (r8 == 4) goto L24;
        if (r8 != 101) goto L12;
        e(r8, r9, r10);
    L25:
        if (r7 == null) goto L27;
        r7.l(r8, r9, r10);
    L27:
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.appbase.notify.a.K0, new Object[]{Integer.valueOf(r8), Integer.valueOf(r9), r10}));
        return;
    L12:
        if (r8 != 2001) goto L15;
        g(r8, r9, r10);
        goto L25
    L15:
        if (r8 != 3002) goto L19;
        Object[] r4 = {Integer.valueOf(r8), Integer.valueOf(r9), r10};
        com.yy.framework.core.z r5 = com.yy.framework.core.z.i();
        com.yy.framework.core.y r6 = com.yy.framework.core.y.b(com.yy.hiyo.channel.b.v, r4);
    L17:
        r5.l(r6);
        goto L25
    L19:
        if (r8 != 20000) goto L22;
        Object[] r11 = {Integer.valueOf(r8), Integer.valueOf(r9), r10};
        r5 = com.yy.framework.core.z.i();
        r6 = com.yy.framework.core.y.b(com.yy.framework.core.a0.j0, r11);
        goto L17
    L22:
        if (r8 != 1111) goto L25;
        com.yy.base.logger.m.l("AppActivityResultHandler", "handleActivityResult requestCode == Constants.REQUEST_CODE_CONFIRMATION_DIALOG", new Object[0]);
    L24:
        f(r8, r9, r10);
        goto L25
    }

    private static void e(final int r4, final int r5, final Intent r6) {
        com.yy.framework.service.d r0 = (com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class);
        if (r0 != null) goto L6;
        com.yy.base.logger.m.d("AppActivityResultHandler", "handleImagePathResult service is null", new Object[0]);
        return;
    L6:
        Runnable r3 = new a(r4, r5, r6);
        boolean r7 = r0.r2(com.yy.hiyo.report.base.h.c);
        com.yy.base.logger.m.l("AppActivityResultHandler", "handleImagePathResult hasControllerInit: " + r7, new Object[0]);
        if (r7 == false) goto L9;
        r3.run();
        return;
    L9:
        com.yy.base.taskexecutor.u.X(r3, 5000);
    }

    private static void f(final int r4, final int r5, final Intent r6) {
        com.yy.framework.service.d r0 = (com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class);
        if (r0 != null) goto L6;
        com.yy.base.logger.m.d("AppActivityResultHandler", "handlePhotoResultForWindow service is null", new Object[0]);
        return;
    L6:
        Runnable r3 = new b(r4, r5, r6);
        boolean r7 = r0.r2(com.yy.framework.core.f.c);
        com.yy.base.logger.m.l("AppActivityResultHandler", "handlePhotoResultForWindow hasControllerInit: " + r7, new Object[0]);
        if (r7 == false) goto L9;
        r3.run();
        return;
    L9:
        com.yy.base.taskexecutor.u.X(r3, 5000);
    }

    private static void g(final int r4, final int r5, final Intent r6) {
        com.yy.framework.service.d r0 = (com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class);
        if (r0 != null) goto L6;
        com.yy.base.logger.m.d("AppActivityResultHandler", "handleStickerResult service is null", new Object[0]);
        return;
    L6:
        Runnable r3 = new c(r4, r5, r6);
        boolean r7 = r0.r2(com.yy.hiyo.mixmodule.base.whatsappsticker.a.b);
        com.yy.base.logger.m.l("AppActivityResultHandler", "handleStickerResult hasControllerInit: " + r7, new Object[0]);
        if (r7 == false) goto L9;
        r3.run();
        return;
    L9:
        com.yy.base.taskexecutor.u.X(r3, 5000);
    }

    private static /* synthetic */ void h(int r3, int r4, Intent r5) {
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.report.base.h.c;
        Bundle r1 = new Bundle();
        r1.putInt("requestCode", r3);
        r1.putInt("resultCode", r4);
        r1.putParcelable(RemoteMessageConst.DATA, r5);
        r0.setData(r1);
        com.yy.framework.core.v.r().n(r0);
    }

    private static /* synthetic */ void i(int r3, int r4, Intent r5) {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.f.c;
        Bundle r1 = new Bundle();
        r1.putInt("requestCode", r3);
        r1.putInt("resultCode", r4);
        r1.putParcelable(RemoteMessageConst.DATA, r5);
        r0.setData(r1);
        com.yy.framework.core.v.r().n(r0);
    }

    private static /* synthetic */ void j(int r3, int r4, Intent r5) {
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.mixmodule.base.whatsappsticker.a.b;
        Bundle r1 = new Bundle();
        r1.putInt("requestCode", r3);
        r1.putInt("resultCode", r4);
        r1.putParcelable(RemoteMessageConst.DATA, r5);
        r0.setData(r1);
        com.yy.framework.core.v.r().v(r0);
    }
}
