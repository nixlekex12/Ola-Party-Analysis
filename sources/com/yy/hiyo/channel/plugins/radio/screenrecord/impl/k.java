package com.yy.hiyo.channel.plugins.radio.screenrecord.impl;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.RequiresApi;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.base.service.t0;
import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements g.b {

    @NotNull
    public static final a i = null;

    @Nullable
    private i a;

    @Nullable
    private f b;

    @Nullable
    private m c;

    @Nullable
    private HandlerThread d;

    @Nullable
    private Handler e;

    @Nullable
    private Handler f;

    @Nullable
    private h g;
    private boolean h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @RequiresApi
    public static final class b extends Handler {

        @NotNull
        private final k a;

        public b(@NotNull k r2, @NotNull Looper r3) {
            Intrinsics.checkNotNullParameter(r2, "recorder");
            Intrinsics.checkNotNullParameter(r3, "looper");
            super(r3);
            this.a = r2;
        }

        public static /* synthetic */ void a(b r0) {
            d(r0);
        }

        private final void b(Throwable r4) {
            i r0 = k.g(this.a);
            if (r0 == null) goto L5;
            r0.h();
        L5:
            f r1 = k.c(this.a);
            if (r1 == null) goto L8;
            r1.h();
        L8:
            Handler r2 = k.f(this.a);
            if (r2 == null) goto L13;
            Message r3 = r2.obtainMessage(14, r4);
            if (r3 == null) goto L13;
            r3.sendToTarget();
        L13:
            obtainMessage(5, Boolean.TRUE).sendToTarget();
            com.yy.base.logger.m.c("ScreenVideoRecorder", "onError", r4, new Object[0]);
        }

        private final void c() {
            if (k.d(this.a) == false) goto L5;
            return;
        L5:
            i r0 = k.g(this.a);
            Intrinsics.e(r0);
            r0.o(new l(this));
        }

        private static final void d(b r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Handler r2 = k.f(r1.a);
            if (r2 == null) goto L6;
            r2.sendEmptyMessage(11);
            return;
        }

        private final void e(boolean r4) {
            if (k.e(this.a) == null) goto L5;
            m r0 = k.e(this.a);
            Intrinsics.e(r0);
            boolean r1 = r0.f();
        L6:
            if (r4 == true) goto L16;
            Handler r5 = k.f(this.a);
            if (r1 == false) goto L11;
            if (r5 == null) goto L17;
            r5.sendEmptyMessage(13);
            return;
        L17:
            return;
        L11:
            if (r5 == null) goto L19;
            Message r6 = r5.obtainMessage(14, new IllegalStateException(" Release Muxer Failed!"));
            if (r6 == null) goto L20;
            r6.sendToTarget();
            return;
        L20:
            return;
        L19:
            return;
        L16:
            return;
        L5:
            r1 = false;
            goto L6
        }

        private final void f(File r3) {
            if (k.d(this.a) == false) goto L5;
            return;
        L5:
            m r0 = k.e(this.a);
            Intrinsics.e(r0);
            r0.e(r3);
            RuntimeException th = null;
            boolean r1 = false;
            i r2 = k.g(this.a);     // Catch: Throwable -> L13
            Intrinsics.e(r2);     // Catch: Throwable -> L13
            if (r2.q() == false) goto L14;
            m r4 = k.e(this.a);     // Catch: Throwable -> L13
            Intrinsics.e(r4);     // Catch: Throwable -> L13
            if (r4.c() == true) goto L12;
            f r5 = k.c(this.a);     // Catch: Throwable -> L13
            Intrinsics.e(r5);     // Catch: Throwable -> L13
            if (r5.t() == false) goto L14;
        L12:
            r1 = true;
        L14:
            if (r1 == false) goto L18;
            Handler r6 = k.f(this.a);
            if (r6 == null) goto L24;
            r6.sendEmptyMessage(12);
            return;
        L24:
            return;
        L18:
            if (th != null) goto L20;
            th = new RuntimeException("Start Failed");
        L20:
            b(th);
            return;
        L13:
            th = th;
            goto L14
        }

        private final void g() {
            i r0 = k.g(this.a);
            if (r0 == null) goto L5;
            r0.h();
        L5:
            f r1 = k.c(this.a);
            if (r1 == null) goto L8;
            r1.h();
        L8:
            obtainMessage(5, Boolean.FALSE).sendToTarget();
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            int r0 = r3.what;
            if (r0 != 1) goto L5;
            c();
            return;
        L5:
            if (r0 != 2) goto L7;
            Object r4 = r3.obj;
            Intrinsics.f(r4, "null cannot be cast to non-null type java.io.File");
            f((File) r4);
            return;
        L7:
            if (r0 != 3) goto L9;
            g();
            return;
        L9:
            if (r0 != 4) goto L11;
            b((Throwable) r3.obj);
            return;
        L11:
            if (r0 != 5) goto L23;
            Object r5 = r3.obj;
            Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Boolean");
            e(((Boolean) r5).booleanValue());
            return;
        }
    }

    static {
        i = new a(null);
    }

    public k() {
    }

    public static /* synthetic */ boolean b(k r0, Message r1) {
        return i(r0, r1);
    }

    public static final /* synthetic */ f c(k r0) {
        return r0.b;
    }

    public static final /* synthetic */ boolean d(k r0) {
        return r0.h;
    }

    public static final /* synthetic */ m e(k r0) {
        return r0.c;
    }

    public static final /* synthetic */ Handler f(k r0) {
        return r0.f;
    }

    public static final /* synthetic */ i g(k r0) {
        return r0.a;
    }

    private final void h() {
        if (this.d != null) goto L6;
        com.yy.base.taskexecutor.hook.b r0 = new com.yy.base.taskexecutor.hook.b("ScreenRecorder", "\u200bcom.yy.hiyo.channel.plugins.radio.screenrecord.impl.ScreenVideoRecorder", "com.yy.hiyo.channel.plugins.radio.screenrecord.impl.ScreenVideoRecorder#ensureHandler");
        this.d = r0;
        com.yy.base.taskexecutor.hook.f.h(r0, "\u200bcom.yy.hiyo.channel.plugins.radio.screenrecord.impl.ScreenVideoRecorder").start();
    L6:
        if (this.e != null) goto L8;
        HandlerThread r1 = this.d;
        Intrinsics.e(r1);
        Looper r2 = r1.getLooper();
        Intrinsics.checkNotNullExpressionValue(r2, "workHandlerThread!!.looper");
        this.e = new b(this, r2);
    L8:
        f r3 = this.b;
        if (r3 == null) goto L13;
        r3.s(this.e);
    L13:
        if (this.f != null) goto L16;
        this.f = new Handler(Looper.getMainLooper(), new j(this));
        return;
    }

    private static final boolean i(k r1, Message r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        switch(r2.what) {
            case 11: goto L14;
            case 12: goto L11;
            case 13: goto L8;
            case 14: goto L5;
            default: goto L4;
        };
    L4:
        com.yy.base.logger.m.d("ScreenVideoRecorder", " UNKNOWN CALLBACK Message " + r2, new Object[0]);
        return true;
    L5:
        h r3 = r1.g;
        if (r3 == null) goto L20;
        r3.gc();
        return true;
    L20:
        return true;
    L8:
        h r4 = r1.g;
        if (r4 == null) goto L22;
        r4.i8();
        return true;
    L22:
        return true;
    L11:
        h r5 = r1.g;
        if (r5 == null) goto L24;
        r5.jc();
        return true;
    L24:
        return true;
    L14:
        h r6 = r1.g;
        if (r6 == null) goto L26;
        r6.Od();
        return true;
    L26:
        return true;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.screenrecord.impl.g.b
    public void a(@NotNull MediaCodec r2, @NotNull Throwable r3) {
        Intrinsics.checkNotNullParameter(r2, "codec");
        Intrinsics.checkNotNullParameter(r3, "e");
        Handler r4 = this.e;
        if (r4 == null) goto L8;
        Message r5 = r4.obtainMessage(4, r3);
        if (r5 == null) goto L9;
        r5.sendToTarget();
        return;
    L9:
        return;
    }

    public final void j(@NotNull String r2, @NotNull t0 r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r3, "mediaService");
        this.a = new i(r4, r5);
        this.b = new f(r2, r3);
        this.c = new m();
        f r6 = this.b;
        Intrinsics.e(r6);
        r6.e(this);
        i r7 = this.a;
        Intrinsics.e(r7);
        r7.e(this);
        f r8 = this.b;
        Intrinsics.e(r8);
        r8.f(this.c);
        i r9 = this.a;
        Intrinsics.e(r9);
        r9.f(this.c);
        i r10 = this.a;
        Intrinsics.e(r10);
        r10.l();
    }

    public final void k() {
        h();
        Handler r0 = this.e;
        if (r0 == null) goto L8;
        Message r1 = r0.obtainMessage(1);
        if (r1 == null) goto L9;
        r1.sendToTarget();
        return;
    L9:
        return;
    }

    public final void l() {
        this.h = true;
        this.g = null;
        i r1 = this.a;
        if (r1 == null) goto L5;
        r1.d();
    L5:
        this.a = null;
        this.c = null;
        this.b = null;
        HandlerThread r2 = this.d;
        if (r2 == null) goto L8;
        r2.quitSafely();
    L8:
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public final void m(boolean r3) {
        m r0 = this.c;
        if (r0 == null) goto L6;
        r0.g(!r3);
    L6:
        com.yy.base.logger.m.l("ScreenVideoRecorder", "setEnableAudioTrace " + r3, new Object[0]);
    }

    public final void n(@NotNull h r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.g = r2;
    }

    public final void o(@NotNull File r3) {
        Intrinsics.checkNotNullParameter(r3, "file");
        h();
        Handler r0 = this.e;
        if (r0 == null) goto L8;
        Message r4 = r0.obtainMessage(2, r3);
        if (r4 == null) goto L9;
        r4.sendToTarget();
        return;
    L9:
        return;
    }

    public final void p() {
        h();
        Handler r0 = this.e;
        if (r0 == null) goto L8;
        Message r1 = r0.obtainMessage(3);
        if (r1 == null) goto L9;
        r1.sendToTarget();
        return;
    L9:
        return;
    }
}
