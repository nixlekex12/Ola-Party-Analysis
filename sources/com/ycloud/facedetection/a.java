package com.ycloud.facedetection;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.orangefilter.OrangeFilter;
import com.venus.Venus;
import com.ycloud.api.videorecord.CameraDataUtils;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static volatile a A = null;
    private static volatile a B = null;
    private static AtomicBoolean C = null;
    private static final String z = "a";
    private final Object a;
    private final Object b;
    private final Object c;
    private final Object d;
    private Context e;
    private AtomicBoolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private HandlerThread l;
    private Handler m;
    private com.ycloud.toolbox.camera.core.g n;
    private int o;
    private int p;
    private byte[] q;
    private byte[] r;
    private CameraDataUtils.CameraDataFormat s;
    private AtomicBoolean t;
    private AtomicBoolean u;
    private com.ycloud.api.videorecord.b v;
    private f w;
    private boolean x;
    private boolean y;

    /* JADX INFO: renamed from: com.ycloud.facedetection.a$a, reason: collision with other inner class name */
    class HandlerC0710a extends Handler {
        final /* synthetic */ a a;

        HandlerC0710a(a r1, Looper r2) {
            this.a = r1;
            super(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r3) {
            Object r0 = a.a(this.a);
            monitor-enter(r0);
        L25:
            th = move-exception;
            throw th;
        L5:
            switch(r3.what) {
                case 99: goto L21;
                case 100: goto L19;
                case 101: goto L23;
                case 102: goto L23;
                case 103: goto L17;
                case 104: goto L13;
                case 105: goto L11;
                case 106: goto L8;
                default: goto L23;
            };     // Catch: Throwable -> L25
        L13:
            int r4 = ((Integer) r3.obj).intValue();     // Catch: Throwable -> L25
            if (a.b(this.a) == false) goto L23;
            a.c(this.a).y(r4);     // Catch: Throwable -> L25
            goto L23
        L19:
            a.d(this.a, r3);     // Catch: Throwable -> L25
        L23:
            monitor-exit(r0);     // Catch: Throwable -> L25
            return;
        L8:
            if (a.b(this.a) == false) goto L23;
            a.c(this.a).w();     // Catch: Throwable -> L25
            goto L23
        L11:
            if (a.b(this.a) == false) goto L23;
            a.c(this.a).v();     // Catch: Throwable -> L25
            goto L23
        L17:
            if (a.b(this.a) == false) goto L23;
            a.c(this.a).p();     // Catch: Throwable -> L25
            goto L23
        L21:
            if (a.b(this.a) == false) goto L23;
            a.c(this.a).o();     // Catch: Throwable -> L25
            goto L23
        }
    }

    static {
        C = new AtomicBoolean(true);
    }

    private a(Context r4, boolean r5) {
        this.a = new Object();
        this.b = new Object();
        this.c = new Object();
        this.d = new Object();
        this.f = new AtomicBoolean(false);
        this.g = false;
        this.h = false;
        this.i = false;
        this.j = false;
        this.k = false;
        this.n = null;
        this.o = 0;
        this.p = 0;
        this.s = CameraDataUtils.CameraDataFormat.CameraDataUnknown;
        this.t = new AtomicBoolean(false);
        this.u = new AtomicBoolean(false);
        this.v = null;
        this.w = null;
        this.x = false;
        this.e = r4.getApplicationContext();
        this.x = r5;
        this.w = new f(r4);
        f();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void B(long r17, boolean r19, float r20) {
        if (this.f.get() == true) goto L5;
        return;
    L5:
        Object r2 = this.b;
        monitor-enter(r2);
        byte[] r3 = this.r;     // Catch: Throwable -> L87
        if (r3 != null) goto L10;
    L11:
        this.r = new byte[(this.p * this.o) * 4];     // Catch: Throwable -> L87
    L12:
        byte[] r4 = this.q;     // Catch: Throwable -> L87
        if (r4 == null) goto L85;
        byte[] r5 = this.r;     // Catch: Throwable -> L87
        if (r5.length != r4.length) goto L85;
        System.arraycopy(r4, 0, r5, 0, r4.length);     // Catch: Throwable -> L87
        monitor-exit(r2);     // Catch: Throwable -> L87
        if (r19 == false) goto L31;
        int r0 = Accelerometer.b();
        if (r0 == 1) goto L32;
        if (r0 != 0) goto L26;
    L25:
        r0 = 3;
    L43:
        if (this.y == false) goto L51;
        boolean r6 = s().k();
        if (this.g == true) goto L47;
    L48:
        if (r6 == false) goto L51;
    L49:
        int r10 = r0;
        s().f(false, r10, this.n, this.r, this.p, this.o, CameraDataUtils.CameraDataFormat.CameraDataRGBA8888);
        goto L51
    L47:
        if (this.h == true) goto L49;
    L51:
        if (this.g == false) goto L65;
        if (this.h == true) goto L65;
        boolean r13 = this.x;
        if (r0 == 0) goto L59;
        if (r0 == 1) goto L62;
        if (r0 == 2) goto L61;
        if (r0 != 3) goto L59;
        int r15 = 2;
    L63:
        this.w.m(this.r, this.p, this.o, this.n, r13 ? 1 : 0, 4, r15);
        goto L65
    L61:
        r15 = 4;
        goto L63
    L62:
        r15 = 1;
    L59:
        r15 = 0;
    L65:
        if (this.x == false) goto L75;
        Object r7 = this.b;
        monitor-enter(r7);
        this.q = null;     // Catch: Throwable -> L72
        this.r = null;     // Catch: Throwable -> L72
        monitor-exit(r7);     // Catch: Throwable -> L72
    L72:
        th = move-exception;
        throw th;
    L75:
        Object r8 = this.d;
        monitor-enter(r8);
    L82:
        th = move-exception;
        throw th;
    L78:
        if (this.t.get() == false) goto L80;
        com.ycloud.toolbox.log.c.l(z, "onVideoFrame notify");     // Catch: Throwable -> L82
        this.t.set(false);     // Catch: Throwable -> L82
        this.d.notify();     // Catch: Throwable -> L82
    L80:
        monitor-exit(r8);     // Catch: Throwable -> L82
        return;
    L26:
        if (r0 == 2) goto L35;
        if (r0 != 3) goto L43;
    L38:
        r0 = 2;
    L35:
        r0 = 1;
    L32:
        r0 = 0;
        goto L43
    L31:
        if (Float.compare(r20, 0.0f) == 0) goto L32;
        if (Float.compare(r20, 90.0f) == 0) goto L35;
        if (Float.compare(r20, 180.0f) == 0) goto L38;
        if (Float.compare(r20, 270.0f) != 0) goto L32;
    L85:
        monitor-exit(r2);     // Catch: Throwable -> L87
        return;
    L10:
        if (r3.length == ((this.o * this.p) * 4)) goto L12;
    L87:
        th = move-exception;
        throw th;
    }

    private void L(boolean r3, int r4, int r5) {
        if (r3 == false) goto L14;
        Object r0 = this.a;
        monitor-enter(r0);
        com.ycloud.toolbox.camera.core.g r1 = this.n;     // Catch: Throwable -> L10
        if (r1 == null) goto L8;
        r4 = r1.d;     // Catch: Throwable -> L10
        r5 = r1.e;     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    L14:
        if (this.p == r4) goto L16;
    L18:
        Object r2 = this.b;
        monitor-enter(r2);
        this.p = r4;     // Catch: Throwable -> L34
        this.o = r5;     // Catch: Throwable -> L34
        com.ycloud.toolbox.log.c.j(this, "bCameraModel " + r3 + " [face] mImageWidth: " + this.p + " ,mImageHeight: " + this.o);     // Catch: Throwable -> L34
        if (r3 == false) goto L31;
        CameraDataUtils.CameraDataFormat r6 = this.s;     // Catch: Throwable -> L34
        if (r6 != CameraDataUtils.CameraDataFormat.CameraDataNV21) goto L26;
        int r7 = this.p;     // Catch: Throwable -> L34
        int r8 = this.o;     // Catch: Throwable -> L34
        this.q = new byte[((r7 * r8) * 3) / 2];     // Catch: Throwable -> L34
        this.r = new byte[((r7 * r8) * 3) / 2];     // Catch: Throwable -> L34
    L32:
        monitor-exit(r2);     // Catch: Throwable -> L34
        return;
    L26:
        if (r6 != CameraDataUtils.CameraDataFormat.CameraDataGray8) goto L29;
        int r9 = this.p;     // Catch: Throwable -> L34
        int r10 = this.o;     // Catch: Throwable -> L34
        this.q = new byte[r9 * r10];     // Catch: Throwable -> L34
        this.r = new byte[(r9 * r10) * 3];     // Catch: Throwable -> L34
        goto L32
    L29:
        if (r6 != CameraDataUtils.CameraDataFormat.CameraDataYUV_888_Skip1) goto L32;
        int r11 = this.p;     // Catch: Throwable -> L34
        int r12 = this.o;     // Catch: Throwable -> L34
        this.q = new byte[(r11 * r12) * 2];     // Catch: Throwable -> L34
        this.r = new byte[(r11 * r12) * 2];     // Catch: Throwable -> L34
        goto L32
    L31:
        int r13 = this.p;     // Catch: Throwable -> L34
        int r14 = this.o;     // Catch: Throwable -> L34
        this.q = new byte[(r13 * r14) * 4];     // Catch: Throwable -> L34
        this.r = new byte[(r13 * r14) * 4];     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        throw th;
    L16:
        if (this.o != r5) goto L18;
    }

    static /* synthetic */ Object a(a r0) {
        return r0.c;
    }

    static /* synthetic */ boolean b(a r0) {
        return r0.y;
    }

    static /* synthetic */ e c(a r0) {
        return r0.s();
    }

    static /* synthetic */ void d(a r0, Message r1) {
        r0.u(r1);
    }

    private void f() {
        Class.forName("com.sensetime.stmobile.STMobileHumanActionNative");     // Catch: ClassNotFoundException -> L4
        this.y = true;     // Catch: ClassNotFoundException -> L4
        return;
    L4:
        e = move-exception;
        com.ycloud.toolbox.log.c.v(z, "STMobile is invalid. " + e.toString());
        this.y = false;
    }

    public static void i() {
        C.set(true);
        com.ycloud.toolbox.log.c.l(z, "enableSTMobileCameraMode true.");
    }

    public static void j() {
        C.set(false);
        com.ycloud.toolbox.log.c.l(z, "enableSTMobilePlayerMode false.");
    }

    public static a m(Context r3) {
        if (A != null) goto L15;
        monitor-enter(a.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (A != null) goto L9;
        A = new a(r3, false);     // Catch: Throwable -> L11
        A.v();     // Catch: Throwable -> L11
    L9:
        monitor-exit(a.class);     // Catch: Throwable -> L11
    L15:
        return A;
    }

    public static a r(Context r3) {
        if (B != null) goto L16;
        monitor-enter(a.class);
    L12:
        th = move-exception;
        throw th;
    L7:
        if (B != null) goto L10;
        if (r3 == null) goto L10;
        B = new a(r3, true);     // Catch: Throwable -> L12
        B.v();     // Catch: Throwable -> L12
    L10:
        monitor-exit(a.class);     // Catch: Throwable -> L12
    L16:
        return B;
    }

    private e s() {
        if (this.y == true) goto L7;
        return null;
    L7:
        if (this.x == false) goto L11;
        return e.n(this.e);
    L11:
        return e.m(this.e);
    }

    private void u(Message r5) {
        boolean r0 = r5.getData().getBoolean("useDirection");
        B(r5.getData().getLong("pts"), r0, r5.getData().getFloat("rotateAngle"));
    }

    private void v() {
        this.h = com.ycloud.common.d.d().t();
        com.yy.base.taskexecutor.hook.b r0 = new com.yy.base.taskexecutor.hook.b("DetectThread", "\u200bcom.ycloud.facedetection.DataDetectionCenter", "com.ycloud.facedetection.DataDetectionCenter#init");
        this.l = r0;
        com.yy.base.taskexecutor.hook.f.h(r0, "\u200bcom.ycloud.facedetection.DataDetectionCenter").start();
        HandlerC0710a r1 = new HandlerC0710a(this, this.l.getLooper());
        this.m = r1;
        if (this.h == true) goto L5;
    L7:
        this.f.set(true);
        return;
    L5:
        if (this.y == false) goto L7;
        Message r2 = r1.obtainMessage(99);
        this.m.sendMessageAtFrontOfQueue(r2);
        goto L7
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void A() {
        Object r0 = this.c;
        monitor-enter(r0);
    L76:
        th = move-exception;
        throw th;
    L5:
        if (this.y == true) goto L7;
    L16:
        monitor-exit(r0);     // Catch: Throwable -> L76
        if (this.i == false) goto L20;
    L27:
        int r1 = 7;
        Object r2 = this.b;
        monitor-enter(r2);
        int r3 = this.o * this.p;     // Catch: Throwable -> L73
        CameraDataUtils.CameraDataFormat r4 = this.s;     // Catch: Throwable -> L73
        if (r4 != CameraDataUtils.CameraDataFormat.CameraDataNV21) goto L45;
        byte[] r5 = this.r;     // Catch: Throwable -> L73
        if (r5 != null) goto L34;
    L35:
        this.r = new byte[(r3 * 3) / 2];     // Catch: Throwable -> L73
    L36:
        byte[] r6 = this.q;     // Catch: Throwable -> L73
        if (r6 == null) goto L42;
        byte[] r7 = this.r;     // Catch: Throwable -> L73
        if (r7.length != r6.length) goto L42;
        System.arraycopy(r6, 0, r7, 0, r6.length);     // Catch: Throwable -> L73
    L59:
        monitor-exit(r2);     // Catch: Throwable -> L73
        if (this.g == false) goto L64;
        boolean r8 = this.x;
        int r9 = r8 ? 1 : 0;
        this.w.m(this.r, this.p, this.o, this.n, r9, r1, 0);
    L64:
        if (this.i == false) goto L67;
        int r10 = r1;
        this.w.p(this.r, this.p, this.o, r10, this.n);
    L67:
        if (this.j == false) goto L70;
        int r11 = r1;
        this.w.o(this.r, this.p, this.o, r11, this.n);
    L70:
        if (this.k == false) goto L83;
        int r12 = r1;
        this.w.n(this.r, this.p, this.o, r12, this.n);
        return;
    L83:
        return;
    L42:
        monitor-exit(r2);     // Catch: Throwable -> L73
        return;
    L34:
        if (r5.length == ((r3 * 3) / 2)) goto L36;
    L45:
        if (r4 != CameraDataUtils.CameraDataFormat.CameraDataGray8) goto L59;
        r1 = 9;
        byte[] r13 = this.r;     // Catch: Throwable -> L73
        if (r13 != null) goto L49;
    L50:
        this.r = new byte[r3 * 3];     // Catch: Throwable -> L73
    L51:
        byte[] r14 = this.q;     // Catch: Throwable -> L73
        if (r14 == null) goto L57;
        byte[] r15 = this.r;     // Catch: Throwable -> L73
        if (r15.length != (r14.length * 3)) goto L57;
        System.arraycopy(r14, 0, r15, 0, r14.length);     // Catch: Throwable -> L73
        byte[] r16 = this.q;     // Catch: Throwable -> L73
        System.arraycopy(r16, 0, this.r, r3, r16.length);     // Catch: Throwable -> L73
        byte[] r17 = this.q;     // Catch: Throwable -> L73
        System.arraycopy(r17, 0, this.r, r3 << 1, r17.length);     // Catch: Throwable -> L73
    L57:
        monitor-exit(r2);     // Catch: Throwable -> L73
        return;
    L49:
        if (r13.length == (r3 * 3)) goto L51;
    L73:
        th = move-exception;
        throw th;
    L20:
        if (this.j == true) goto L27;
        if (this.g == false) goto L26;
        if (this.h == false) goto L27;
    L26:
        if (this.k == true) goto L27;
        return;
    L7:
        if (this.h == true) goto L9;
    L10:
        boolean r18 = s().k();     // Catch: Throwable -> L76
        if (this.g == true) goto L13;
    L14:
        if (r18 == false) goto L16;
    L15:
        s().f(true, 0, this.n, this.q, this.p, this.o, this.s);     // Catch: Throwable -> L76
        goto L16
    L13:
        if (this.h == true) goto L15;
    L9:
        if (s().r() == false) goto L16;
        goto L10
    }

    public void C(com.ycloud.facedetection.model.a r3) {
        Object r0 = this.c;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.y == false) goto L7;
        s().t(r3);     // Catch: Throwable -> L12
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L12
        if (this.h == true) goto L17;
        this.w.a();
        return;
    }

    public void D() {
        Object r0 = this.b;
        monitor-enter(r0);
        this.q = null;     // Catch: Throwable -> L13
        this.r = null;     // Catch: Throwable -> L13
        Handler r1 = this.m;     // Catch: Throwable -> L13
        if (r1 == null) goto L8;
        r1.removeMessages(100);     // Catch: Throwable -> L13
        Handler r2 = this.m;     // Catch: Throwable -> L13
        r2.sendMessage(r2.obtainMessage(106));     // Catch: Throwable -> L13
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L13
        if (this.h == true) goto L18;
        this.w.a();
        return;
    L18:
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public void E(boolean r2) {
        this.u.set(r2);
    }

    public void F(com.ycloud.toolbox.camera.core.g r5) {
        Object r0 = this.a;
        monitor-enter(r0);
        this.n = new com.ycloud.toolbox.camera.core.g(r5);     // Catch: Throwable -> L7
        A.L(C.get(), 720, 1280);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void G(com.ycloud.api.videorecord.b r4) {
        com.ycloud.toolbox.log.c.l(z, "setExternalPreviewCallbackListener " + r4);
        this.v = r4;
    }

    public void H(boolean r1) {
        this.g = r1;
    }

    public void I(boolean r2) {
        if (this.k == false) goto L6;
        if (r2 == true) goto L6;
        this.w.b();
    L6:
        this.k = r2;
    }

    public void J(boolean r2) {
        if (this.j == false) goto L6;
        if (r2 == true) goto L6;
        this.w.c();
    L6:
        this.j = r2;
    }

    public void K(boolean r2) {
        if (this.i == false) goto L6;
        if (r2 == true) goto L6;
        this.w.d();
    L6:
        this.i = r2;
    }

    public void e(byte[] r4, CameraDataUtils.CameraDataFormat r5) {
        if (r4 != null) goto L4;
        com.ycloud.toolbox.log.c.e(z, "[face] onPreviewFrame data=null || camera= null");
        return;
    L4:
        this.s = r5;
        L(true, 0, 0);
        CameraDataUtils.CameraDataFormat r6 = this.s;
        if (r6 != CameraDataUtils.CameraDataFormat.CameraDataNV21) goto L11;
        int r7 = ((this.p * this.o) * 3) / 2;
        if (r4.length == r7) goto L20;
        String r8 = z;
        StringBuilder r0 = new StringBuilder();
    L9:
        r0.append("[face] onPreviewFrame data.length error! length: ");
        r0.append(r4.length);
        com.ycloud.toolbox.log.c.e(r8, r0.toString());
        return;
    L20:
        Object r1 = this.b;
        monitor-enter(r1);
        byte[] r2 = this.q;     // Catch: Throwable -> L32
        if (r2 != null) goto L25;
    L26:
        this.q = new byte[r7];     // Catch: Throwable -> L32
    L27:
        byte[] r9 = this.q;     // Catch: Throwable -> L32
        if (r9 == null) goto L30;
        System.arraycopy(r4, 0, r9, 0, r4.length);     // Catch: Throwable -> L32
    L30:
        monitor-exit(r1);     // Catch: Throwable -> L32
        return;
    L25:
        if (r2.length == r7) goto L27;
    L32:
        th = move-exception;
        throw th;
    L11:
        if (r6 != CameraDataUtils.CameraDataFormat.CameraDataGray8) goto L16;
        r7 = this.p * this.o;
        if (r4.length == r7) goto L20;
        r8 = z;
        r0 = new StringBuilder();
        goto L9
    L16:
        if (r6 != CameraDataUtils.CameraDataFormat.CameraDataYUV_888_Skip1) goto L39;
        r7 = (this.p * this.o) * 2;
        if (r4.length == r7) goto L20;
        r8 = z;
        r0 = new StringBuilder();
        goto L9
    }

    public void g(int r3, int r4, Canvas r5, Paint r6) {
        Object r0 = this.c;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.y == false) goto L7;
        s().g(r3, r4, r5, r6);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    public void h(int r9, int r10, com.ycloud.toolbox.gles.render.f r11) {
        Object r0 = this.b;
        monitor-enter(r0);
        byte[] r1 = this.q;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r11.u(r10, r9, r10, r9, ByteBuffer.wrap(r1));     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public com.ycloud.facedetection.model.a k() {
        Object r0 = this.c;
        monitor-enter(r0);
    L75:
        th = move-exception;
        throw th;
    L5:
        if (this.y == false) goto L7;
        com.ycloud.facedetection.model.a r1 = s().j();     // Catch: Throwable -> L75
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L75
        int r3 = 0;
        if (this.g == false) goto L52;
        if (this.h == true) goto L52;
        if (r1 != null) goto L16;
        r1 = new com.ycloud.facedetection.model.a();
    L16:
        if (r1.a != null) goto L18;
        r1.a = new OrangeFilter.OF_FrameData();
    L18:
        Venus.VN_FaceFrameDataArr r2 = this.w.i();
        if (r2 == null) goto L48;
        int r4 = r2.faceCount;
        if (r4 <= 0) goto L48;
        if (r4 == r1.d) goto L25;
    L26:
        r1.b = (float[][]) Array.newInstance(Float.TYPE, new int[]{r4, r2.faceItemArr[0].faceLandmarksNum * 2});
    L27:
        int r5 = r2.faceCount;
        if (r5 == r1.d) goto L30;
    L31:
        r1.c = (float[][]) Array.newInstance(Float.TYPE, new int[]{r5, 4});
    L32:
        int r6 = r2.faceCount;
        if (r6 == r1.d) goto L35;
    L36:
        r1.a.faceFrameDataArr = new OrangeFilter.OF_FaceFrameData[r6];
        int r7 = 0;
    L38:
        if (r7 >= r2.faceCount) goto L40;
        r1.a.faceFrameDataArr[r7] = new OrangeFilter.OF_FaceFrameData();
        r7 = r7 + 1;
    L40:
        r1.d = r2.faceCount;
        int r8 = 0;
    L42:
        if (r8 >= r2.faceCount) goto L44;
        float[] r9 = r2.faceItemArr[r8].facePoints;
        System.arraycopy(r9, 0, r1.b[r8], 0, r9.length);
        float[] r10 = r2.faceItemArr[r8].faceRect;
        float[] r11 = r1.c[r8];
        System.arraycopy(r10, 0, r11, 0, r11.length);
        r8 = r8 + 1;
        goto L42
    L44:
        int r12 = 0;
    L46:
        if (r12 >= r2.faceCount) goto L52;
        r1.a.faceFrameDataArr[r12].facePoints = (float[]) r2.faceItemArr[r12].facePoints.clone();
        r1.a.faceFrameDataArr[r12].score = r2.faceItemArr[r12].scores;
        r12 = r12 + 1;
        goto L46
    L35:
        if (r1.a.faceFrameDataArr != null) goto L40;
    L30:
        if (r1.c != null) goto L32;
    L25:
        if (r1.b != null) goto L27;
    L48:
        r1.d = 0;
        OrangeFilter.OF_FrameData r13 = r1.a;
        if (r13 == null) goto L52;
        r13.faceFrameDataArr = null;
    L52:
        if (this.k == false) goto L74;
        if (r1 != null) goto L56;
        r1 = new com.ycloud.facedetection.model.a();
    L56:
        if (r1.a != null) goto L58;
        r1.a = new OrangeFilter.OF_FrameData();
    L58:
        Venus.VN_GestureFrameDataArr r14 = this.w.l();
        if (r14 == null) goto L74;
        int r15 = r14.count;
        if (r15 <= 0) goto L74;
        if (r15 == r1.h) goto L65;
    L66:
        r1.a.gestureFrameDataArr = new OrangeFilter.OF_GestureFrameData[r15];
    L67:
        int r16 = r14.count;
        if (r3 >= r16) goto L73;
        OrangeFilter.OF_GestureFrameData[] r17 = r1.a.gestureFrameDataArr;
        if (r17[r3] != null) goto L72;
        r17[r3] = new OrangeFilter.OF_GestureFrameData();
    L72:
        OrangeFilter.OF_GestureFrameData r18 = r1.a.gestureFrameDataArr[r3];
        Venus.VN_GestureFrameData r19 = r14.arr[r3];
        r18.type = r19.type;
        r18.x = r19.x;
        r18.y = r19.y;
        r18.width = r19.width;
        r18.height = r19.height;
        com.ycloud.toolbox.log.c.l(z, "Gesture Rect: (" + r1.a.gestureFrameDataArr[r3].x + ", " + r1.a.gestureFrameDataArr[r3].y + ", " + r1.a.gestureFrameDataArr[r3].width + ", " + r1.a.gestureFrameDataArr[r3].height + ")");
        r3 = r3 + 1;
        goto L67
    L73:
        r1.h = r16;
        goto L74
    L65:
        if (r1.a.gestureFrameDataArr != null) goto L67;
    L74:
        return r1;
    L7:
        r1 = null;
        goto L8
    }

    public Venus.VN_ImageData l() {
        return this.w.j();
    }

    public boolean n() {
        return this.g;
    }

    public boolean o() {
        return this.k;
    }

    public boolean p() {
        return this.j;
    }

    public boolean q() {
        return this.i;
    }

    public Venus.VN_ImageData t() {
        return this.w.k();
    }

    public void w() {
        Handler r0 = this.m;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.removeMessages(100);
        Handler r1 = this.m;
        r1.sendMessage(r1.obtainMessage(103));
        if (this.h == true) goto L9;
        this.w.a();
        return;
    }

    public boolean x() {
        Object r0 = this.c;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.h == true) goto L7;
    L12:
        boolean r1 = true;
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r1;
    L7:
        if (this.y == true) goto L9;
    L11:
        r1 = false;
        goto L13
    L9:
        if (s().r() == false) goto L11;
        goto L11
    }

    public boolean y(byte[] r10, int r11, int r12, boolean r13, long r14, boolean r16) {
        return z(r10, r11, r12, r13, r14, r16, 0.0f);
    }

    public boolean z(byte[] r4, int r5, int r6, boolean r7, long r8, boolean r10, float r11) {
        if (this.f.get() == true) goto L6;
        com.ycloud.toolbox.log.c.e(z, "onVideoFrame before STMobile init, just return");
        return false;
    L6:
        if (r4 != null) goto L10;
        com.ycloud.toolbox.log.c.e(z, "[face] onVideoFrame data=null");
        return false;
    L10:
        if (r4.length == ((r5 * r6) * 4)) goto L13;
        com.ycloud.toolbox.log.c.e(z, "[face] onVideoFrame data.length error! length: " + r4.length);
        return false;
    L13:
        L(false, r5, r6);
        Object r9 = this.b;
        monitor-enter(r9);
        byte[] r12 = this.q;     // Catch: Throwable -> L40
        if (r12 != null) goto L18;
    L19:
        this.q = new byte[(this.p * this.o) * 4];     // Catch: Throwable -> L40
    L20:
        System.arraycopy(r4, 0, this.q, 0, r4.length);     // Catch: Throwable -> L40
        monitor-exit(r9);     // Catch: Throwable -> L40
        Handler r13 = this.m;
        if (r13 == null) goto L26;
        r13.removeMessages(100);
        Message r14 = Message.obtain();
        Bundle r15 = new Bundle();
        r14.what = 100;
        r15.putBoolean("bYUVData", false);
        r15.putLong("pts", r8);
        r15.putBoolean("useDirection", r10);
        r15.putFloat("rotateAngle", r11);
        r14.setData(r15);
        this.m.sendMessage(r14);
    L26:
        if (r7 == false) goto L39;
        Object r16 = this.d;
        monitor-enter(r16);
        String r17 = z;     // Catch: Throwable -> L31 InterruptedException -> L33
        com.ycloud.toolbox.log.c.l(r17, "onVideoFrame wait begin");     // Catch: Throwable -> L31 InterruptedException -> L33
        this.t.set(true);     // Catch: Throwable -> L31 InterruptedException -> L33
        this.d.wait(2000);     // Catch: Throwable -> L31 InterruptedException -> L33
        com.ycloud.toolbox.log.c.l(r17, "onVideoFrame wait end");     // Catch: Throwable -> L31 InterruptedException -> L33
    L35:
        monitor-exit(r16);     // Catch: Throwable -> L31
        goto L39
    L31:
        th = move-exception;
        throw th;
    L33:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(z, "onVideoFrame:" + e.getMessage());     // Catch: Throwable -> L31
    L39:
        return true;
    L18:
        if (r12.length == ((this.o * this.p) * 4)) goto L20;
    L40:
        th = move-exception;
        throw th;
    }
}
