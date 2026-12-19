package tv.athena.live.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.inmobi.commons.core.configs.CrashConfig;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.basesdk.config.BaseDataConfig;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class k {
    private static final HandlerThread a = null;
    private static Handler b;
    private static long c;
    private static long d;
    private static long e;
    private static long f;
    private static long g;
    private static b h;
    private static c i;
    public static final k j = null;

    @Metadata
    public static final class a extends Handler {
        final /* synthetic */ k a;

        a(k r1, Looper r2) {
            this.a = r1;
            super(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(@Nullable Message r6) {
            Integer r0 = null;
            if (r6 == null) goto L5;
            Integer r1 = Integer.valueOf(r6.what);
        L7:
            if (r1 == null) goto L15;
            if (r1.intValue() != 1000) goto L15;
            b r2 = k.a(k.j);
            if (r2 == null) goto L58;
            r2.c();
        L58:
            StringBuilder r3 = new StringBuilder();
            r3.append(" what = ");
            if (r6 == null) goto L61;
            r0 = Integer.valueOf(r6.what);
        L61:
            r3.append(r0);
            tv.athena.live.utils.a.f("ServiceRetryUtil", r3.toString());
            return;
        L15:
            if (r1 == null) goto L23;
            if (r1.intValue() != 1001) goto L23;
            b r4 = k.a(k.j);
            if (r4 == null) goto L58;
            r4.a();
        L23:
            if (r1 == null) goto L34;
            if (r1.intValue() != 1002) goto L34;
            if (r6 == null) goto L58;
            Object r5 = r6.obj;
            if (r5 == null) goto L58;
            c r7 = k.b(k.j);
            if (r7 == null) goto L58;
            r7.a(((Long) r5).longValue());
        L34:
            if (r1 == null) goto L43;
            if (r1.intValue() != 1005) goto L43;
            if (r6 == null) goto L58;
            Object r8 = r6.obj;
            if (r8 == null) goto L58;
            tv.athena.live.basesdk.liveroom.b r9 = tv.athena.live.basesdk.liveroom.b.k();
            Intrinsics.d(r9, "LivePlatformSdk.getInstance()");
            BaseDataConfig.S(r9.h(), (String) r8);
        L43:
            if (r1 == null) goto L51;
            if (r1.intValue() != 1003) goto L51;
            tv.athena.live.ntp.e.e().m(BaseDataConfig.B()).g();
            if (tv.athena.live.ntp.e.i() == true) goto L58;
            k.k();
        L51:
            if (r1 == null) goto L58;
            if (r1.intValue() != 1004) goto L58;
            b r10 = k.a(k.j);
            if (r10 == null) goto L58;
            r10.b();
            goto L58
        L5:
            r1 = null;
            goto L7
        }
    }

    @Metadata
    public interface b {
        void a();

        void b();

        void c();
    }

    @Metadata
    public interface c {
        void a(long r1);
    }

    static {
        k r0 = new k();
        j = r0;
        com.yy.base.taskexecutor.hook.b r1 = new com.yy.base.taskexecutor.hook.b("ServiceRetryUtil", "\u200btv.athena.live.utils.ServiceRetryUtil", "tv.athena.live.utils.ServiceRetryUtil#<clinit>");
        a = r1;
        com.yy.base.taskexecutor.hook.f.h(r1, "\u200btv.athena.live.utils.ServiceRetryUtil").start();
        b = new a(r0, r1.getLooper());
    }

    private k() {
    }

    public static final /* synthetic */ b a(k r0) {
        return h;
    }

    public static final /* synthetic */ c b(k r0) {
        return i;
    }

    @JvmStatic
    public static final void c() {
        Handler r0 = b;
        if (r0 == null) goto L5;
        Message r1 = r0.obtainMessage(1003);
    L6:
        Handler r2 = b;
        if (r2 == null) goto L10;
        r2.sendMessage(r1);
        return;
    L10:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @JvmStatic
    public static final void d(@NotNull String r2) {
        Intrinsics.g(r2, "defaultRtcConfigPath");
        Handler r0 = b;
        if (r0 == null) goto L5;
        Message r1 = r0.obtainMessage(1005);
    L6:
        if (r1 == null) goto L8;
        r1.obj = r2;
    L8:
        Handler r3 = b;
        if (r3 == null) goto L12;
        r3.sendMessage(r1);
        return;
    L12:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @JvmStatic
    public static final void e() {
        d = 0;
        Handler r0 = b;
        if (r0 == null) goto L6;
        r0.removeMessages(1001);
        return;
    }

    @JvmStatic
    public static final void f() {
        c = 0;
        Handler r0 = b;
        if (r0 == null) goto L6;
        r0.removeMessages(1000);
        return;
    }

    @JvmStatic
    public static final void g() {
        d = 0;
        Handler r0 = b;
        if (r0 == null) goto L6;
        r0.removeMessages(1002);
        return;
    }

    @JvmStatic
    public static final void h() {
        f = 0;
        Handler r0 = b;
        if (r0 == null) goto L6;
        r0.removeMessages(1004);
        return;
    }

    @JvmStatic
    public static final void i() {
        tv.athena.live.utils.a.f("ServiceRetryUtil", "retryAudienceStreamConfig -------------");
        long r0 = d;
        long r2 = 10000;
        if (r0 >= 1000) goto L6;
        r2 = 1000;
    L15:
        d = r2;
        Handler r1 = b;
        if (r1 == null) goto L18;
        r1.removeMessages(1001);
    L18:
        Handler r3 = b;
        if (r3 == null) goto L21;
        Message r4 = r3.obtainMessage(1001);
    L22:
        Handler r5 = b;
        if (r5 == null) goto L26;
        r5.sendMessageDelayed(r4, d);
        return;
    L26:
        return;
    L21:
        r4 = null;
        goto L22
    L6:
        if (r0 >= 3000) goto L9;
        r2 = 3000;
        goto L15
    L9:
        if (r0 >= 5000) goto L12;
        r2 = 5000;
        goto L15
    L12:
        if (r0 < 10000) goto L15;
        r2 = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
        goto L15
    }

    @JvmStatic
    public static final void j() {
        tv.athena.live.utils.a.f("ServiceRetryUtil", "retryGetConfigBykeys -------------");
        long r0 = c;
        long r2 = 10000;
        if (r0 >= 1000) goto L6;
        r2 = 1000;
    L15:
        c = r2;
        Handler r1 = b;
        if (r1 == null) goto L18;
        r1.removeMessages(1000);
    L18:
        Handler r3 = b;
        if (r3 == null) goto L21;
        Message r4 = r3.obtainMessage(1000);
    L22:
        Handler r5 = b;
        if (r5 == null) goto L26;
        r5.sendMessageDelayed(r4, c);
        return;
    L26:
        return;
    L21:
        r4 = null;
        goto L22
    L6:
        if (r0 >= 3000) goto L9;
        r2 = 3000;
        goto L15
    L9:
        if (r0 >= 5000) goto L12;
        r2 = 5000;
        goto L15
    L12:
        if (r0 < 10000) goto L15;
        r2 = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
        goto L15
    }

    @JvmStatic
    public static final void k() {
        tv.athena.live.utils.a.f("ServiceRetryUtil", "retryNtpCofig -------------");
        long r0 = g;
        long r2 = 10000;
        if (r0 >= 1000) goto L6;
        r2 = 1000;
    L15:
        g = r2;
        Handler r1 = b;
        if (r1 == null) goto L18;
        Message r3 = r1.obtainMessage(1003);
    L19:
        Handler r4 = b;
        if (r4 == null) goto L23;
        r4.sendMessageDelayed(r3, g);
        return;
    L23:
        return;
    L18:
        r3 = null;
        goto L19
    L6:
        if (r0 >= 3000) goto L9;
        r2 = 3000;
        goto L15
    L9:
        if (r0 >= 5000) goto L12;
        r2 = 5000;
        goto L15
    L12:
        if (r0 < 10000) goto L15;
        r2 = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
        goto L15
    }

    @JvmStatic
    public static final void l(long r11) {
        tv.athena.live.utils.a.f("ServiceRetryUtil", "retryRegisterChannelBroadcast -------------");
        long r0 = e;
        long r2 = 10000;
        if (r0 >= 1000) goto L6;
        r2 = 1000;
    L15:
        e = r2;
        Handler r1 = b;
        if (r1 == null) goto L18;
        r1.removeMessages(1002);
    L18:
        Handler r3 = b;
        if (r3 == null) goto L21;
        Message r4 = r3.obtainMessage(1002);
    L22:
        if (r4 == null) goto L24;
        r4.obj = Long.valueOf(r11);
    L24:
        Handler r12 = b;
        if (r12 == null) goto L28;
        r12.sendMessageDelayed(r4, e);
        return;
    L28:
        return;
    L21:
        r4 = null;
        goto L22
    L6:
        if (r0 >= 3000) goto L9;
        r2 = 3000;
        goto L15
    L9:
        if (r0 >= 5000) goto L12;
        r2 = 5000;
        goto L15
    L12:
        if (r0 < 10000) goto L15;
        r2 = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
        goto L15
    }

    @JvmStatic
    public static final void m() {
        tv.athena.live.utils.a.f("ServiceRetryUtil", "retryRtcConfig -------------");
        long r0 = f;
        long r2 = 10000;
        if (r0 >= 1000) goto L6;
        r2 = 1000;
    L15:
        f = r2;
        Handler r1 = b;
        if (r1 == null) goto L18;
        r1.removeMessages(1004);
    L18:
        Handler r3 = b;
        if (r3 == null) goto L21;
        Message r4 = r3.obtainMessage(1004);
    L22:
        Handler r5 = b;
        if (r5 == null) goto L26;
        r5.sendMessageDelayed(r4, f);
        return;
    L26:
        return;
    L21:
        r4 = null;
        goto L22
    L6:
        if (r0 >= 3000) goto L9;
        r2 = 3000;
        goto L15
    L9:
        if (r0 >= 5000) goto L12;
        r2 = 5000;
        goto L15
    L12:
        if (r0 < 10000) goto L15;
        r2 = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
        goto L15
    }

    @JvmStatic
    public static final void n(@Nullable b r0) {
        h = r0;
    }

    @JvmStatic
    public static final void o(@Nullable c r0) {
        i = r0;
    }
}
