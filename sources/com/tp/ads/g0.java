package com.tp.ads;

import android.text.TextUtils;
import com.tp.adx.sdk.bean.TPPayloadInfo;
import com.tp.adx.sdk.common.InnerTaskManager;
import com.tp.adx.sdk.event.InnerSendEventMessage;
import com.tp.adx.sdk.tracking.InnerTrackingManager;
import com.tp.adx.sdk.util.InnerLog;
import com.tp.adx.sdk.util.Utils;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class g0 {

    public class a implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        /* JADX INFO: renamed from: com.tp.ads.g0$a$a, reason: collision with other inner class name */
        public class C0635a implements InnerTrackingManager.InnerTrackingListener {
            public C0635a(a r1) {
            }

            @Override // com.tp.adx.sdk.tracking.InnerTrackingManager.InnerTrackingListener
            public void onFailed(int r1, String r2) {
            }

            @Override // com.tp.adx.sdk.tracking.InnerTrackingManager.InnerTrackingListener
            public void onSuccess(String r1) {
            }
        }

        public a(String r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            InnerTrackingManager.getInstance().innerTracking(g0.a(this.a, "", this.b), new C0635a(this));
        }
    }

    public class b implements h.a {
        public b() {
        }

        @Override // com.tp.ads.g0.h.a
        public void a(boolean r2, InnerSendEventMessage r3) {
            if (r2 == false) goto L4;
            int r4 = 1;
        L5:
            r3.sendThirdShowStart("6150", r4);
            return;
        L4:
            r4 = 2;
            goto L5
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ h c;

        public class a implements InnerTrackingManager.InnerTrackingListener {
            public final /* synthetic */ c a;

            public a(c r1) {
                this.a = r1;
            }

            @Override // com.tp.adx.sdk.tracking.InnerTrackingManager.InnerTrackingListener
            public void onFailed(int r1, String r2) {
                h r3 = this.a.c;
                monitor-enter(r3);
                r3.b++;     // Catch: Throwable -> L7
                r3.a();     // Catch: Throwable -> L7
                monitor-exit(r3);
                return;
            L7:
                th = move-exception;
                throw th;
            }

            @Override // com.tp.adx.sdk.tracking.InnerTrackingManager.InnerTrackingListener
            public void onSuccess(String r2) {
                h r3 = this.a.c;
                monitor-enter(r3);
                r3.a++;     // Catch: Throwable -> L7
                r3.b++;     // Catch: Throwable -> L7
                r3.a();     // Catch: Throwable -> L7
                monitor-exit(r3);
                return;
            L7:
                th = move-exception;
                throw th;
            }
        }

        public c(String r1, String r2, h r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            InnerTrackingManager.getInstance().innerTracking(g0.a(this.a, "", this.b), new a(this));
        }
    }

    public class d implements h.a {
        public d() {
        }

        @Override // com.tp.ads.g0.h.a
        public void a(boolean r2, InnerSendEventMessage r3) {
            if (r2 == false) goto L4;
            int r4 = 1;
        L5:
            r3.sendThirdClickStart("6250", r4);
            return;
        L4:
            r4 = 2;
            goto L5
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ h b;

        public class a implements InnerTrackingManager.InnerTrackingListener {
            public final /* synthetic */ e a;

            public a(e r1) {
                this.a = r1;
            }

            @Override // com.tp.adx.sdk.tracking.InnerTrackingManager.InnerTrackingListener
            public void onFailed(int r1, String r2) {
                h r3 = this.a.b;
                monitor-enter(r3);
                r3.b++;     // Catch: Throwable -> L7
                r3.a();     // Catch: Throwable -> L7
                monitor-exit(r3);
                return;
            L7:
                th = move-exception;
                throw th;
            }

            @Override // com.tp.adx.sdk.tracking.InnerTrackingManager.InnerTrackingListener
            public void onSuccess(String r2) {
                h r3 = this.a.b;
                monitor-enter(r3);
                r3.a++;     // Catch: Throwable -> L7
                r3.b++;     // Catch: Throwable -> L7
                r3.a();     // Catch: Throwable -> L7
                monitor-exit(r3);
                return;
            L7:
                th = move-exception;
                throw th;
            }
        }

        public e(String r1, h r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            InnerTrackingManager.getInstance().innerTracking(this.a, new a(this));
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public class a implements InnerTrackingManager.InnerTrackingListener {
            public a(f r1) {
            }

            @Override // com.tp.adx.sdk.tracking.InnerTrackingManager.InnerTrackingListener
            public void onFailed(int r1, String r2) {
            }

            @Override // com.tp.adx.sdk.tracking.InnerTrackingManager.InnerTrackingListener
            public void onSuccess(String r1) {
            }
        }

        public f(String r1, String r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            InnerTrackingManager.getInstance().innerTracking(g0.a(this.a, this.b, this.c), new a(this));
        }
    }

    public class g implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public class a implements InnerTrackingManager.InnerTrackingListener {
            public a(g r1) {
            }

            @Override // com.tp.adx.sdk.tracking.InnerTrackingManager.InnerTrackingListener
            public void onFailed(int r1, String r2) {
            }

            @Override // com.tp.adx.sdk.tracking.InnerTrackingManager.InnerTrackingListener
            public void onSuccess(String r1) {
            }
        }

        public g(String r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            InnerTrackingManager.getInstance().innerTracking(g0.a(this.a, "", this.b), new a(this));
        }
    }

    public static class h {
        public int a;
        public int b;
        public int c;
        public WeakReference<InnerSendEventMessage> d;
        public a e;

        public interface a {
            void a(boolean r1, InnerSendEventMessage r2);
        }

        public h(int r1, InnerSendEventMessage r2, a r3) {
            this.c = r1;
            this.d = new WeakReference(r2);
            this.e = r3;
        }

        public synchronized void a() {
            monitor-enter(this);
        L16:
            th = move-exception;
            throw th;
        L4:
            if (this.c != this.b) goto L14;
            WeakReference<InnerSendEventMessage> r0 = this.d;     // Catch: Throwable -> L16
            if (r0 == null) goto L14;
            if (r0.get() == null) goto L14;
            a r1 = this.e;     // Catch: Throwable -> L16
            if (this.a != this.b) goto L12;
            boolean r2 = true;
        L13:
            r1.a(r2, this.d.get());     // Catch: Throwable -> L16
            goto L14
        L12:
            r2 = false;
        L14:
            monitor-exit(this);
        }
    }

    public static String a(String r1, String r2, String r3) {
        if (TextUtils.isEmpty(r1) == false) goto L7;
        return "";
    L7:
        if (TextUtils.isEmpty(r2) == false) goto L10;
        r2 = "0";
    L10:
        return r1.replace("[ERRORCODE]", r2).replace("[CONTENTPLAYHEAD]", new SimpleDateFormat("HH:MM:SS.mmm").format(Calendar.getInstance().getTime())).replace("[CACHEBUSTING]", Utils.getRandomPwd(8)).replace("[ASSETURI]", r3);
    }

    public static void b(TPPayloadInfo.SeatBid.Bid r3, InnerSendEventMessage r4, String r5) {
        if (r3 != null) goto L4;
        return;
    L4:
        HashSet r0 = new HashSet();
        if (r3.getExt() != null) goto L7;
    L12:
        StringBuilder r6 = com.tp.ads.b.a("click list:");
        r6.append(r0.toString());
        InnerLog.v("InnerTrackNotification", r6.toString());
        r4.sendThirdClickStart("6245", -1);
        h r7 = new h(r0.size(), r4, new d());
        Iterator r8 = r0.iterator();
    L14:
        if (r8.hasNext() == false) goto L19;
        String r9 = (String) r8.next();
        if (TextUtils.isEmpty(r9) == true) goto L14;
        InnerTaskManager.getInstance().runNormalTask(new e(r9, r7));
        goto L14
    L19:
        return;
    L7:
        if (r3.getExt().getClkurl() == null) goto L12;
        Iterator<String> r10 = r3.getExt().getClkurl().iterator();
    L10:
        if (r10.hasNext() == false) goto L12;
        r0.add(a(r10.next(), "", r5));
        goto L10
    }

    public static void c(TPPayloadInfo.SeatBid.Bid r3, String r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        HashSet r0 = new HashSet();
        if (TextUtils.isEmpty(r3.getNurl()) == true) goto L8;
        r0.add(r3.getNurl());
    L8:
        if (r3.getExt() != null) goto L10;
    L12:
        StringBuilder r5 = com.tp.ads.b.a("win list:");
        r5.append(r0.toString());
        InnerLog.v("InnerTrackNotification", r5.toString());
        Iterator r6 = r0.iterator();
    L14:
        if (r6.hasNext() == false) goto L19;
        String r1 = (String) r6.next();
        if (TextUtils.isEmpty(r1) == true) goto L14;
        InnerTaskManager.getInstance().runNormalTask(new a(r1, r4));
        goto L14
    L19:
        return;
    L10:
        if (r3.getExt().getNurl() == null) goto L12;
        r0.addAll(r3.getExt().getNurl());
        goto L12
    }

    public static void d(String r2, String r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        InnerLog.v("InnerTrackNotification", "progress list:" + r2);
        InnerTaskManager.getInstance().runNormalTask(new g(r2, r3));
    }

    public static void e(HashSet<String> r3, String r4, String r5) {
        if (r3.size() > 0) goto L5;
        return;
    L5:
        StringBuilder r0 = com.tp.ads.b.a("error list:");
        r0.append(r3.toString());
        InnerLog.v("InnerTrackNotification", r0.toString());
        Iterator<String> r6 = r3.iterator();
    L7:
        if (r6.hasNext() == false) goto L9;
        String r1 = r6.next();
        InnerTaskManager.getInstance().runNormalTask(new f(r1, r4, r5));
        goto L7
    }

    public static void f(TPPayloadInfo.SeatBid.Bid r3, InnerSendEventMessage r4, String r5) {
        if (r3 != null) goto L4;
        return;
    L4:
        HashSet r0 = new HashSet();
        if (TextUtils.isEmpty(r3.getBurl()) == true) goto L8;
        r0.add(r3.getBurl());
    L8:
        if (r3.getExt() == null) goto L13;
        if (r3.getExt().getBurl() == null) goto L13;
        r0.addAll(r3.getExt().getBurl());
    L13:
        if (r3.getExt() == null) goto L18;
        if (r3.getExt().getImpurl() == null) goto L18;
        r0.addAll(r3.getExt().getImpurl());
    L18:
        if (r0.size() != 0) goto L20;
        return;
    L20:
        StringBuilder r6 = com.tp.ads.b.a("imp list:");
        r6.append(r0.toString());
        InnerLog.v("InnerTrackNotification", r6.toString());
        r4.sendThirdShowStart("6145", -1);
        h r7 = new h(r0.size(), r4, new b());
        Iterator r8 = r0.iterator();
    L22:
        if (r8.hasNext() == false) goto L27;
        String r1 = (String) r8.next();
        if (TextUtils.isEmpty(r1) == true) goto L22;
        InnerTaskManager.getInstance().runNormalTask(new c(r1, r5, r7));
        goto L22
    }
}
