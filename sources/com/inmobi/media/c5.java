package com.inmobi.media;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class c5 {
    public static final /* synthetic */ int b = 0;

    @NotNull
    public final a a;

    public static final class a extends Handler {
        public boolean a;

        public a(@NotNull Looper r2) {
            Intrinsics.checkNotNullParameter(r2, "looper");
            super(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message r9) {
            Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.MessageBody.MSG);
            int r10 = r9.what;
            if (r10 != 1) goto L5;
            Intrinsics.checkNotNullExpressionValue("c5", "TAG");
            sendEmptyMessage(3);
            return;
        L5:
            if (r10 == 2) goto L41;
            if (r10 == 3) goto L8;
            Intrinsics.checkNotNullExpressionValue("c5", "TAG");
            return;
        L8:
            Intrinsics.checkNotNullExpressionValue("c5", "TAG");
            if (this.a == false) goto L12;
            sendEmptyMessage(2);
            return;
        L12:
            mf r11 = mf.a;
            mf.b = vc.d();
            Looper r2 = Looper.myLooper();
            monitor-enter(r11);
        L38:
            th = move-exception;
            throw th;
        L15:
            if (mf.c != null) goto L36;
            Context r3 = vc.d();     // Catch: Throwable -> L38
            if (r3 == null) goto L36;
            Object r4 = r3.getSystemService("wifi");     // Catch: Throwable -> L38
            if ((r4 instanceof WifiManager) == false) goto L23;
            WifiManager r5 = (WifiManager) r4;     // Catch: Throwable -> L38
        L24:
            if (r5 == null) goto L36;
            if (r5.isWifiEnabled() == false) goto L36;
            Intrinsics.e(r2);     // Catch: Throwable -> L38
            Handler r6 = new Handler(r2);     // Catch: Throwable -> L38
            mf.c = r6;     // Catch: Throwable -> L38
            r6.postDelayed(mf.g, 10000);     // Catch: Throwable -> L38
            if (mf.d == true) goto L35;
            mf.d = true;     // Catch: Throwable -> L38
            Context r0 = mf.b;     // Catch: Throwable -> L38
            if (r0 == null) goto L35;
            r0.registerReceiver(mf.h, mf.e, null, mf.c);     // Catch: Throwable -> L38
        L35:
            r5.startScan();     // Catch: Throwable -> L38
            goto L36
        L23:
            r5 = null;
        L36:
            monitor-exit(r11);
            sendEmptyMessageDelayed(3, yc.a.a().getSampleInterval() * 1000);
            return;
        L41:
            Intrinsics.checkNotNullExpressionValue("c5", "TAG");
            removeMessages(3);
        }
    }

    public c5() {
        com.yy.base.taskexecutor.hook.b r0 = new com.yy.base.taskexecutor.hook.b("DataCollectionHandler", "\u200bcom.inmobi.media.c5", "com.inmobi.media.c5#<init>");
        p4.a(r0, "DataCollectionHandler");
        Looper r1 = r0.getLooper();
        Intrinsics.checkNotNullExpressionValue(r1, "handlerThread.looper");
        this.a = new a(r1);
    }
}
