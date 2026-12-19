package com.yy.sdk.crashreport.anr;

import android.app.ActivityManager;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public class c {
    private final com.yy.sdk.crashreport.g<ANRInfo> a;

    @NonNull
    private final com.yy.sdk.crashreport.anr.b b;
    private com.yy.sdk.crashreport.anr.b.d c;

    @Nullable
    private final k d;

    class a implements com.yy.sdk.crashreport.anr.b.c {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.sdk.crashreport.anr.b.d
        public void a(ActivityManager.ProcessErrorStateInfo r3) {
            if (c.b(this.a) == null) goto L5;
            com.yy.sdk.crashreport.f.d("mANRListener", c.b(this.a).toString());
            c.b(this.a).a(r3);
        L5:
            c.c(this.a, r3);
        }

        @Override // com.yy.sdk.crashreport.anr.b.c
        public void b() {
            k r0 = c.a(this.a);     // Catch: Exception -> L6
            if (r0 == null) goto L11;
            r0.b();     // Catch: Exception -> L6
            return;
        L11:
            return;
        L6:
            e = move-exception;
            com.yy.sdk.crashreport.f.c("CrashReport.ANRReport", "onStartANRDetect: beginCollect fail", e);
        }
    }

    class b implements Runnable {
        final /* synthetic */ ANRInfo a;
        final /* synthetic */ c b;

        class a implements com.yy.sdk.crashreport.h.InterfaceC2694h {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // com.yy.sdk.crashreport.h.InterfaceC2694h
            public void a(String r3, boolean r4, int r5, String r6) {
                Object[] r7 = new Object[4];
                r7[0] = this.a.a.crashId;
                if (r4 == false) goto L5;
                String r0 = "success";
            L6:
                r7[1] = r0;
                r7[2] = Integer.valueOf(r5);
                r7[3] = r6;
                String r8 = String.format("upload anr[id = %s] %s [status code = %s, ret = %s]", r7);
                String r9 = com.yy.sdk.crashreport.h.j(this.a.a.crashId);
                if (TextUtils.isEmpty(r9) == true) goto L9;
                new File(r9).delete();
            L9:
                com.yy.sdk.crashreport.f.d("CrashReport.ANRReport", r8);
                if (r4 == true) goto L12;
                return;
            L12:
                if (r5 != 201) goto L14;
            L15:
                ANRInfo r10 = this.a.a;
                r10.clearFiles(r10.fileList);
                c.d(this.a.b).c(this.a.a.crashId);
                com.yy.sdk.crashreport.c.o();
                return;
            L14:
                if (r5 == 200) goto L15;
                return;
            L5:
                r0 = "failed";
                goto L6
            }
        }

        b(c r1, ANRInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.sdk.crashreport.h.w(this.a, new a(this));
        }
    }

    /* JADX INFO: renamed from: com.yy.sdk.crashreport.anr.c$c, reason: collision with other inner class name */
    class C2692c implements com.yy.sdk.crashreport.h.InterfaceC2694h {
        final /* synthetic */ ANRInfo a;
        final /* synthetic */ c b;

        C2692c(c r1, ANRInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.sdk.crashreport.h.InterfaceC2694h
        public void a(String r3, boolean r4, int r5, String r6) {
            Object[] r7 = new Object[4];
            r7[0] = this.a.crashId;
            if (r4 == false) goto L5;
            String r8 = "success";
        L6:
            r7[1] = r8;
            r7[2] = Integer.valueOf(r5);
            r7[3] = r6;
            com.yy.sdk.crashreport.f.d("CrashReport.ANRReport", String.format("anr report[id = %s] report %s [status code = %s, ret = %s]", r7));
            return;
        L5:
            r8 = "failed";
            goto L6
        }
    }

    public c(Context r9, long r10, @Nullable k r12, boolean r13) {
        this.a = new com.yy.sdk.crashreport.g(r9, "ANRDB_" + com.yy.sdk.crashreport.i.d());
        this.b = new com.yy.sdk.crashreport.anr.b(r9, new a(this), r10, r13);
        this.d = r12;
    }

    static /* synthetic */ k a(c r0) {
        return r0.d;
    }

    static /* synthetic */ com.yy.sdk.crashreport.anr.b.d b(c r0) {
        return r0.c;
    }

    static /* synthetic */ void c(c r0, ActivityManager.ProcessErrorStateInfo r1) {
        r0.e(r1);
    }

    static /* synthetic */ com.yy.sdk.crashreport.g d(c r0) {
        return r0.a;
    }

    private void e(ActivityManager.ProcessErrorStateInfo r7) {
        k r1 = this.d;     // Catch: Exception -> L7
        if (r1 == null) goto L9;
        long r2 = SystemClock.elapsedRealtime();     // Catch: Exception -> L7
        r1.a();     // Catch: Exception -> L7
        com.yy.sdk.crashreport.f.d("CrashReport.ANRReport", "finish evil methods collect: " + (SystemClock.elapsedRealtime() - r2) + "ms");     // Catch: Exception -> L7
    L9:
        ANRInfo r8 = ANRInfo.generateANRInfo(r7, null);
        this.a.a(r8);
        com.yy.sdk.crashreport.h.o(r8, new C2692c(this, r8));
        i(r8);
        return;
    L7:
        e = move-exception;
        com.yy.sdk.crashreport.f.c("CrashReport.ANRReport", "reportANR: endCollect fail", e);
        goto L9
    }

    private void i(ANRInfo r4) {
        com.yy.base.taskexecutor.hook.f.h(new com.yy.base.taskexecutor.hook.f(new b(this, r4), "\u200bcom.yy.sdk.crashreport.anr.ANRReport", "com.yy.sdk.crashreport.anr.ANRReport#uploadANR"), "\u200bcom.yy.sdk.crashreport.anr.ANRReport").start();
    }

    public void f(com.yy.sdk.crashreport.anr.b.d r1) {
        this.c = r1;
    }

    public void g(int r2) {
        this.b.c(r2);
    }

    public void h() {
        com.yy.sdk.crashreport.f.d("CrashReport.ANRReport", "upload all ANRs");
        Iterator r0 = this.a.d().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        i((ANRInfo) r0.next());
        goto L4
    }
}
