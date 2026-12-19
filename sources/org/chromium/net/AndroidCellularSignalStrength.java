package org.chromium.net;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.Handler;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import org.chromium.base.ApplicationStatus;
import org.chromium.base.ThreadUtils;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.JNINamespace;

/* JADX INFO: loaded from: classes10.dex */
@JNINamespace
public class AndroidCellularSignalStrength {
    private static final AndroidCellularSignalStrength b = null;
    private volatile int a;

    class a implements Runnable {
        final /* synthetic */ AndroidCellularSignalStrength a;

        a(AndroidCellularSignalStrength r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            new b(this.a);
        }
    }

    private class b extends PhoneStateListener implements ApplicationStatus.b {
        private final TelephonyManager a;
        final /* synthetic */ AndroidCellularSignalStrength b;

        static {
        }

        b(AndroidCellularSignalStrength r2) {
            this.b = r2;
            ThreadUtils.a();
            TelephonyManager r3 = (TelephonyManager) org.chromium.base.c.d().getSystemService("phone");
            this.a = r3;
            if (r3.getSimState() == 5) goto L5;
            return;
        L5:
            ApplicationStatus.d(this);
            a(ApplicationStatus.getStateForApplication());
        }

        private void b() {
            this.a.listen(this, 256);
        }

        private void c() {
            AndroidCellularSignalStrength.a(this.b, Integer.MIN_VALUE);
            this.a.listen(this, 0);
        }

        public void a(int r2) {
            if (r2 != 1) goto L6;
            b();
            return;
        L6:
            if (r2 != 2) goto L10;
            c();
            return;
        }

        @Override // android.telephony.PhoneStateListener
        @TargetApi(23)
        public void onSignalStrengthsChanged(SignalStrength r3) {
            if (ApplicationStatus.getStateForApplication() == 1) goto L9;
            return;
        L9:
            AndroidCellularSignalStrength.a(this.b, org.chromium.base.m.a(r3));     // Catch: SecurityException -> L7
            return;
        L7:
            AndroidCellularSignalStrength.a(this.b, Integer.MIN_VALUE);
        }
    }

    static {
        b = new AndroidCellularSignalStrength();
    }

    private AndroidCellularSignalStrength() {
        this.a = Integer.MIN_VALUE;
        if (Build.VERSION.SDK_INT >= 23) goto L5;
        return;
    L5:
        com.yy.base.taskexecutor.hook.b r0 = new com.yy.base.taskexecutor.hook.b("AndroidCellularSignalStrength", "\u200borg.chromium.net.AndroidCellularSignalStrength", "org.chromium.net.AndroidCellularSignalStrength#<init>");
        com.yy.base.taskexecutor.hook.f.h(r0, "\u200borg.chromium.net.AndroidCellularSignalStrength").start();
        new Handler(r0.getLooper()).post(new a(this));
    }

    static /* synthetic */ int a(AndroidCellularSignalStrength r0, int r1) {
        r0.a = r1;
        return r1;
    }

    @TargetApi(23)
    @CalledByNative
    private static int getSignalStrengthLevel() {
        return b.a;
    }
}
