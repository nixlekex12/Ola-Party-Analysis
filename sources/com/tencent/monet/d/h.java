package com.tencent.monet.d;

import android.annotation.TargetApi;
import android.opengl.EGLContext;
import android.os.HandlerThread;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.monet.api.MonetContext;
import com.tencent.monet.api.data.MonetPacket;
import com.tencent.monet.api.outputstream.OnNewPacketAvailableListener;
import com.tencent.monet.process.core.MonetProcessData;
import com.tencent.monet.process.core.MonetProcessNativeWrapper;
import com.tencent.monet.process.core.MonetProcessParams;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(18)
public class h {
    private static int h;
    private HandlerThread a;
    private com.tencent.monet.e.a b;
    private MonetContext c;
    private MonetProcessNativeWrapper d;
    private OnNewPacketAvailableListener e;
    private String f;
    private com.tencent.monet.a.c g;

    public h() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.f = null;
        com.tencent.monet.e.b.f("MonetProcessCore", "MonetProcessCore!");
        t();
    }

    private /* synthetic */ void A(String r1) {
        B(r1);
    }

    private void B(@NonNull String r4) {
        com.tencent.monet.e.b.f("MonetProcessCore", "set protocol:" + r4);
        MonetProcessNativeWrapper r0 = this.d;
        if (r0 != null) goto L7;
        com.tencent.monet.e.b.c("MonetProcessCore", "processor init failed, can not update");
        return;
    L7:
        if (r0.updateProcessProtocol(r4) == false) goto L10;
        this.f = r4;
        return;
    L10:
        if (TextUtils.isEmpty(this.f) == true) goto L14;
        com.tencent.monet.e.b.f("MonetProcessCore", "set protocol:" + this.f);
        this.d.updateProcessProtocol(this.f);
        return;
    }

    public static /* synthetic */ void a(h r0, String r1) {
        r0.A(r1);
    }

    public static /* synthetic */ void b(h r0, EGLContext r1) {
        r0.u(r1);
    }

    public static /* synthetic */ void c(h r0, ArrayList r1) {
        r0.s(r1);
    }

    public static /* synthetic */ void d(h r0, MonetProcessParams r1) {
        r0.q(r1);
    }

    public static /* synthetic */ void e(h r0) {
        r0.y();
    }

    public static /* synthetic */ void f(h r0, String r1) {
        r0.z(r1);
    }

    private void o() {
        com.tencent.monet.e.b.f("MonetProcessCore", "destroyInner start!");
        MonetProcessNativeWrapper r1 = this.d;
        if (r1 == null) goto L5;
        r1.deInitProcessor();
        this.d = null;
    L5:
        com.tencent.monet.a.c r2 = this.g;
        if (r2 == null) goto L8;
        r2.b();
    L8:
        com.tencent.monet.e.b.f("MonetProcessCore", "destroyInner end!");
    }

    private void p(@Nullable EGLContext r3) {
        com.tencent.monet.a.c r0 = new com.tencent.monet.a.c();
        this.g = r0;
        com.tencent.monet.a.b r4 = r0.a(r3);
        if (r4 == null) goto L6;
        this.c = new com.tencent.monet.a.e(this.a.getLooper(), r4);
        com.tencent.monet.e.b.f("MonetProcessCore", "initContextInner success !");
        return;
    }

    private /* synthetic */ void q(MonetProcessParams r1) {
        v(r1);
    }

    private /* synthetic */ void s(ArrayList r1) {
        x(r1);
    }

    private void t() {
        com.tencent.monet.e.b.f("MonetProcessCore", "initHandler!");
        StringBuilder r4 = new StringBuilder();     // Catch: Throwable -> L14
        r4.append("Monet-Thread_");     // Catch: Throwable -> L14
        r4.append(this);     // Catch: Throwable -> L14
        com.yy.base.taskexecutor.hook.b r3 = new com.yy.base.taskexecutor.hook.b(r4.toString(), "\u200bcom.tencent.monet.d.b", "com.tencent.monet.d.b#c");     // Catch: Throwable -> L14
        this.a = r3;     // Catch: Throwable -> L14
        com.yy.base.taskexecutor.hook.f.h(r3, "\u200bcom.tencent.monet.d.b").start();     // Catch: Throwable -> L14
        if (this.a.getLooper() == null) goto L10;
        this.b = new com.tencent.monet.e.a(this.a.getLooper());     // Catch: Throwable -> L14
        com.tencent.monet.e.b.f("MonetProcessCore", "create handler success !");     // Catch: Throwable -> L14
    L20:
        return;
    L10:
        this.a.quitSafely();     // Catch: Throwable -> L14
        this.a = null;     // Catch: Throwable -> L14
        com.tencent.monet.e.b.c("MonetProcessCore", "create handler failed!");     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        com.tencent.monet.e.b.c("MonetProcessCore", "create handler exception! ex= " + th.toString());
        HandlerThread r0 = this.a;
        if (r0 == null) goto L18;
        r0.quitSafely();
        this.a = null;
    L18:
        this.b = null;
    }

    private /* synthetic */ void u(EGLContext r1) {
        p(r1);
    }

    private void v(@NonNull MonetProcessParams r2) {
        MonetProcessNativeWrapper r0 = this.d;
        if (r0 == null) goto L5;
        r0.setParams(r2);
        return;
    L5:
        com.tencent.monet.e.b.g("MonetProcessCore", "setParamsInner fail, monet init fail");
    }

    private void w(@Nullable String r3) {
        com.tencent.monet.e.b.f("MonetProcessCore", "load module, protocol:" + r3);
        if (this.d == null) goto L7;
        com.tencent.monet.e.b.f("MonetProcessCore", "monet process has init");
        return;
    L7:
        if (TextUtils.isEmpty(r3) == false) goto L10;
        com.tencent.monet.e.b.f("MonetProcessCore", "protocol is null");
        return;
    L10:
        MonetProcessNativeWrapper r0 = new MonetProcessNativeWrapper();
        this.d = r0;
        if (r0.initProcessor(r3) == true) goto L14;
        com.tencent.monet.e.b.g("MonetProcessCore", "initProcessorWithProtocolInner, monet init fail");
        this.d.deInitProcessor();
        this.d = null;
        return;
    L14:
        this.f = r3;
    }

    private void x(@NonNull ArrayList<MonetProcessData> r11) {
        OnNewPacketAvailableListener r0 = this.e;
        if (r0 != null) goto L7;
        com.tencent.monet.e.b.f("MonetProcessCore", "processInner not output, no process!");
        return;
    L7:
        if (TextUtils.isEmpty(this.f) == true) goto L11;
        if (this.d == null) goto L11;
    L15:
        if (this.d != null) goto L18;
        com.tencent.monet.e.b.g("MonetProcessCore", "process failed!");
        return;
    L18:
        long r6 = System.currentTimeMillis();
        MonetProcessData r2 = this.d.process(r11);
        i(System.currentTimeMillis() - r6);
        if (r2 == null) goto L23;
        MonetPacket r12 = r2.getPacketData();
    L21:
        r0.onNewPacketAvailable(r12);
        return;
    L23:
        if (r11.size() != 1) goto L25;
        r12 = r11.get(0).getPacketData();
        goto L21
    L25:
        com.tencent.monet.e.b.g("MonetProcessCore", "process failed!");
        return;
    L11:
        if (r11.size() != 1) goto L15;
        r0.onNewPacketAvailable(r11.get(0).getPacketData());
    }

    private /* synthetic */ void y() {
        o();
    }

    private /* synthetic */ void z(String r1) {
        w(r1);
    }

    public MonetContext g(@Nullable final EGLContext r4) {
        com.tencent.monet.e.a r0 = this.b;
        if (r0 != null) goto L7;
        com.tencent.monet.e.b.c("MonetProcessCore", "initContext failed, handler is null!");
        return null;
    L7:
        if (this.c == null) goto L10;
        com.tencent.monet.e.b.f("MonetProcessCore", "duplicate init.");
        return this.c;
    L10:
        com.tencent.monet.e.d.a(r0, new f(this, r4));
        com.tencent.monet.e.b.f("MonetProcessCore", "initContext success.");
        return this.c;
    }

    public void h() {
        com.tencent.monet.e.b.f("MonetProcessCore", "destroy start!");
        com.tencent.monet.e.a r1 = this.b;
        if (r1 != null) goto L6;
        com.tencent.monet.e.b.g("MonetProcessCore", "destroy failed, not init!");
        return;
    L6:
        com.tencent.monet.e.d.a(r1, new e(this));
        this.b.removeCallbacksAndMessages(null);
        this.b = null;
        HandlerThread r2 = this.a;
        if (r2 == null) goto L9;
        r2.quitSafely();
        this.a = null;
    L9:
        com.tencent.monet.e.b.f("MonetProcessCore", "destroy end!");
    }

    public void i(long r3) {
        if ((h % 50) != 0) goto L5;
        com.tencent.monet.e.b.f("MonetProcessCore", "process(frame) = " + r3 + "ms");
        h = 0;
    L5:
        h++;
    }

    public void j(@Nullable OnNewPacketAvailableListener r3) {
        com.tencent.monet.e.b.f("MonetProcessCore", "setProcessOutputListener!");
        this.e = r3;
    }

    public void k(@Nullable final MonetProcessParams r3) {
        com.tencent.monet.e.a r0 = this.b;
        if (r0 != null) goto L5;
    L10:
        com.tencent.monet.e.b.c("MonetProcessCore", "setParams failed, not init or params is null!");
        return;
    L5:
        if (this.c == null) goto L10;
        if (r3 == null) goto L10;
        com.tencent.monet.e.d.a(r0, new d(this, r3));
    }

    public void l(Runnable r3) {
        com.tencent.monet.e.a r0 = this.b;
        if (r0 != null) goto L5;
    L10:
        com.tencent.monet.e.b.c("MonetProcessCore", "postSyncRunnableOnGPU failed, not init or runnable is null!");
        return;
    L5:
        if (this.c == null) goto L10;
        if (r3 == null) goto L10;
        com.tencent.monet.e.d.a(r0, r3);
    }

    public void m(@NonNull final ArrayList<MonetProcessData> r3) {
        com.tencent.monet.e.a r0 = this.b;
        if (r0 != null) goto L5;
    L9:
        com.tencent.monet.e.b.c("MonetProcessCore", "process failed, not init!");
        return;
    L5:
        if (this.c == null) goto L9;
        com.tencent.monet.e.d.a(r0, new c(this, r3));
    }

    public boolean n(@Nullable final String r4) {
        com.tencent.monet.e.a r0 = this.b;
        if (r0 != null) goto L5;
    L11:
        com.tencent.monet.e.b.c("MonetProcessCore", "setProcessProtocol failed, not init!");
        return false;
    L5:
        if (this.c == null) goto L11;
        com.tencent.monet.e.d.a(r0, new b(this, r4));
        if (this.d == null) goto L13;
        return true;
    L13:
        return false;
    }

    public void r(@Nullable final String r3) {
        if (this.b != null) goto L5;
    L13:
        com.tencent.monet.e.b.c("MonetProcessCore", "setProcessProtocol failed, not init!");
        return;
    L5:
        if (this.c == null) goto L13;
        if (TextUtils.isEmpty(r3) == false) goto L11;
        this.f = r3;
        com.tencent.monet.e.b.c("MonetProcessCore", "setProcessProtocol null");
        return;
    L11:
        com.tencent.monet.e.d.a(this.b, new g(this, r3));
    }
}
