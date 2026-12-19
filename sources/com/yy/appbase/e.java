package com.yy.appbase;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import com.live.party.R;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.hiidostatis.api.StatisContent;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
public class e {
    private static boolean a = false;
    private static boolean b = false;
    private static t c = null;
    private static long d = -1;

    class a implements h0 {
        final /* synthetic */ c a;
        final /* synthetic */ Activity b;
        final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h c;

        /* JADX INFO: renamed from: com.yy.appbase.e$a$a, reason: collision with other inner class name */
        class C0746a implements t {
            final /* synthetic */ a a;

            C0746a(a r1) {
                this.a = r1;
            }

            @Override // com.yy.framework.core.t
            public void notify(y r4) {
                if (r4 != null) goto L4;
                return;
            L4:
                if (r4.a == com.yy.framework.core.e.e) goto L6;
                return;
            L6:
                if (com.yy.base.g.t == false) goto L15;
                boolean r5 = false;
                m.d("DiskCacheChecker", "到前台，重新检查！", new Object[0]);
                this.a.c.a();
                e.c(null);
                if (e.h() == true) goto L11;
                r5 = true;
            L11:
                e.d(r5);
                a r6 = this.a;
                e.j(r6.a, r6.b);
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ a a;

            b(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.c.a();
                e.b(this.a.a);
            }
        }

        a(c r1, Activity r2, com.yy.framework.core.ui.dialog.frame.h r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            m.d("DiskCacheChecker", "cancel clicked!", new Object[0]);
            e.a(false);
            e.b(this.a);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            m.d("DiskCacheChecker", "go clear clicked!", new Object[0]);
            e.a(true);
            Intent r0 = new Intent("android.settings.INTERNAL_STORAGE_SETTINGS");     // Catch: Throwable -> L5
            this.b.startActivity(r0);     // Catch: Throwable -> L5
            e.c(new C0746a(this));     // Catch: Throwable -> L5
            return;
        L5:
            th = move-exception;
            m.e("DiskCacheChecker", th);
            u.X(new b(this), 1000);
        }
    }

    class b implements DialogInterface.OnCancelListener {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r4) {
            m.d("DiskCacheChecker", "cancel clicked!", new Object[0]);
            e.a(false);
            e.b(this.a);
        }
    }

    public interface c {
        void onFinished();
    }

    static {
    }

    static /* synthetic */ void a(boolean r0) {
        l(r0);
    }

    static /* synthetic */ void b(c r0) {
        f(r0);
    }

    static /* synthetic */ t c(t r0) {
        c = r0;
        return r0;
    }

    static /* synthetic */ void d(boolean r0) {
        k(r0);
    }

    public static void e() {
        com.yy.base.imageloader.g.f();
    }

    private static void f(c r3) {
        m.d("DiskCacheChecker", "finish!", new Object[0]);
        c = null;
        b = true;
        r3.onFinished();
    }

    public static boolean g() {
        return b;
    }

    public static boolean h() {
        if (d1.g("checksasize", true) == true) goto L6;
        m.d("DiskCacheChecker", "switch off!", new Object[0]);
        return false;
    L6:
        int r0 = d1.l("storage_warning_value", 30) * Segment.SHARE_MINIMUM;
        if (r0 <= 102400) goto L10;
        r0 = 102400;
    L10:
        if (com.yy.base.g.f == false) goto L14;
        r0 = d1.l("checkstoragetestvalue", 30) * Segment.SHARE_MINIMUM;
        if (r0 > 0) goto L14;
        r0 = 30720;
    L14:
        long r4 = d;
        if (r4 > 0) goto L18;
        r4 = w1.F();
        d = r4;
    L18:
        if (r4 > 0) goto L20;
    L23:
        m.d("DiskCacheChecker", "AvailableInternalStorgeSize %d enough, check size %d!", new Object[]{Integer.valueOf((int) r4), Integer.valueOf(r0)});
        return false;
    L20:
        if (r4 >= r0) goto L23;
        m.d("DiskCacheChecker", "AvailableInternalStorgeSize %d not enough, check size %d!", new Object[]{Integer.valueOf((int) r4), Integer.valueOf(r0)});
        return true;
    }

    public static void i(boolean r1) {
        if (r1 == false) goto L7;
        t r2 = c;
        if (r2 == null) goto L8;
        r2.notify(y.a(com.yy.framework.core.e.e));
        return;
    L8:
        return;
    }

    public static void j(c r9, Activity r10) {
        m.d("DiskCacheChecker", "startCheck!", new Object[0]);
        if (h() == true) goto L5;
        f(r9);
        return;
    L5:
        if (a == true) goto L7;
        e();
    L7:
        d = 0;
        a = true;
        com.yy.framework.core.ui.dialog.frame.h r0 = new com.yy.framework.core.ui.dialog.frame.h(r10);
        f0 r8 = new f0(x0.k(R.string.storage_not_enough_title), x0.k(R.string.storage_not_enough_go_clear), x0.k(R.string.storage_not_enough_continue_use), true, false, new a(r9, r10, r0));
        r8.c(new b(r9));
        r0.x(r8);
    }

    private static void k(boolean r3) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("ifield", "2");
        if (r3 == false) goto L5;
        String r4 = "1";
    L6:
        r0.h("ifieldtwo", r4);
        r0.h("perftype", "checkinnerstorage");
        com.yy.yylite.commonbase.hiido.i.M(r0);
        return;
    L5:
        r4 = "0";
        goto L6
    }

    private static void l(boolean r3) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        String r2 = "1";
        r0.h("ifield", "1");
        if (r3 == true) goto L6;
        r2 = "0";
    L6:
        r0.h("ifieldtwo", r2);
        r0.h("perftype", "checkinnerstorage");
        com.yy.yylite.commonbase.hiido.i.M(r0);
    }
}
