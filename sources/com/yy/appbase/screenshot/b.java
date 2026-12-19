package com.yy.appbase.screenshot;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import com.facebook.ads.AdError;
import com.yy.base.env.l;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.ui.f;
import com.yy.yylite.commonbase.hiido.i;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public class b implements com.yy.appbase.screenshot.c.e {
    private static final String[] o = null;
    private static final String[] p = null;
    private static d q;
    private String a;
    private com.yy.appbase.screenshot.c b;
    private boolean c;
    private long d;
    private int e;
    private String f;
    private e g;
    private e h;
    private Handler i;
    private Context j;
    private f k;
    private c l;
    private int m;
    private Runnable n;

    class a implements Runnable {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.a(this.a) == null) goto L6;
            com.yy.base.featurelog.d.b("FTScreenShot", "hideNotify", new Object[0]);
            b.a(this.a).lc();
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.appbase.screenshot.b$b, reason: collision with other inner class name */
    class RunnableC0764b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ b b;

        RunnableC0764b(b r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.c(this.b) != null) goto L7;
            com.yy.base.featurelog.d.b("FTScreenShot", "show context null", new Object[0]);
            return;
        L7:
            if (TextUtils.isEmpty(this.a) == false) goto L11;
            com.yy.base.featurelog.d.b("FTScreenShot", "show data null", new Object[0]);
            return;
        L11:
            if (g.t == true) goto L13;
            com.yy.base.featurelog.d.b("FTScreenShot", " handleMediaRowData not foreground", new Object[0]);
            return;
        L13:
            if (b.g(this.b) == null) goto L30;
            com.yy.base.featurelog.d.b("FTScreenShot", "show", new Object[0]);
            if (b.h(this.b) != 1) goto L19;
            b r0 = this.b;
            String r1 = b.i(r0);
            String r3 = "2";
        L17:
            b.j(r0, r1, r3);
        L21:
            b.k(this.b);
            b.b(this.b, new com.yy.appbase.screenshot.c(b.c(this.b), this.a, b.l(this.b), b.h(this.b), this.b));
            b.a(this.b).setScreenShotListener(b.m(this.b));
            if (b.n(this.b) == false) goto L25;
            b.g(this.b).a(b.a(this.b));
        L27:
            u.Y(b.d(this.b));
            u.X(b.d(this.b), 5000);
            return;
        L25:
            if (b.m(this.b) == null) goto L27;
            b.m(this.b).S8(2, this.a);
            goto L27
        L19:
            if (b.h(this.b) != 2) goto L21;
            r0 = this.b;
            r1 = b.i(r0);
            r3 = "1";
            goto L17
        }
    }

    public interface c {
        void S8(int r1, String r2);

        void yd(int r1);
    }

    public interface d {
        String a(String r1);

        int b(String r1);
    }

    private static class e extends ContentObserver {
        private Context a;
        private Uri b;
        private b c;
        private WeakReference<b> d;
        private WeakReference<Context> e;
        private Runnable f;

        class a implements Runnable {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.featurelog.d.b("FTScreenShot", "onChange", new Object[0]);
                e r0 = this.a;
                e.b(r0, (b) e.c(r0).get());
                e r1 = this.a;
                e.e(r1, (Context) e.f(r1).get());
                if (e.a(this.a) != null) goto L5;
                return;
            L5:
                if (e.d(this.a) == null) goto L9;
                b.f(e.a(this.a), e.g(this.a), e.d(this.a));
                return;
            }
        }

        public e(b r1, Uri r2, Handler r3, Context r4) {
            super(r3);
            this.f = new a(this);
            this.b = r2;
            this.d = new WeakReference(r1);
            this.e = new WeakReference(r4);
        }

        static /* synthetic */ b a(e r0) {
            return r0.c;
        }

        static /* synthetic */ b b(e r0, b r1) {
            r0.c = r1;
            return r1;
        }

        static /* synthetic */ WeakReference c(e r0) {
            return r0.d;
        }

        static /* synthetic */ Context d(e r0) {
            return r0.a;
        }

        static /* synthetic */ Context e(e r0, Context r1) {
            r0.a = r1;
            return r1;
        }

        static /* synthetic */ WeakReference f(e r0) {
            return r0.e;
        }

        static /* synthetic */ Uri g(e r0) {
            return r0.b;
        }

        public void h() {
            u.Z(this.f);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean r4) {
            super.onChange(r4);
            if (g.t == true) goto L6;
            com.yy.base.featurelog.d.b("FTScreenShot", " onChange not foreground", new Object[0]);
            return;
        L6:
            u.Z(this.f);
            b r5 = this.d.get();
            this.c = r5;
            if (r5 == null) goto L10;
            com.yy.base.featurelog.d.b("FTScreenShot", "waitTime:%s", new Object[]{Integer.valueOf(b.e(r5))});
            u.r(this.f, b.e(this.c));
            return;
        }
    }

    static {
        o = new String[]{"screenshot", "screen_shot", "screen-shot", "screen shot", "screencapture", "screen_capture", "screen-capture", "screen capture", "screencap", "screen_cap", "screen-cap", "screen cap", "截屏"};
        p = new String[]{"_data", "datetaken"};
    }

    public b(Context r7, int r8, String r9) {
        this(r7, 0, r8, r9);
    }

    public b(Context r3, long r4, int r6, String r7) {
        this.a = "";
        this.c = true;
        this.e = 600;
        this.f = "";
        this.n = new a(this);
        this.j = r3;
        this.m = r6;
        this.d = r4;
        this.f = r7;
    }

    public static void A(d r0) {
        q = r0;
    }

    static /* synthetic */ com.yy.appbase.screenshot.c a(b r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.appbase.screenshot.c b(b r0, com.yy.appbase.screenshot.c r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ Context c(b r0) {
        return r0.j;
    }

    static /* synthetic */ Runnable d(b r0) {
        return r0.n;
    }

    static /* synthetic */ int e(b r0) {
        return r0.e;
    }

    static /* synthetic */ void f(b r0, Uri r1, Context r2) {
        r0.r(r1, r2);
    }

    static /* synthetic */ f g(b r0) {
        return r0.k;
    }

    static /* synthetic */ int h(b r0) {
        return r0.m;
    }

    static /* synthetic */ String i(b r0) {
        return r0.f;
    }

    static /* synthetic */ void j(b r0, String r1, String r2) {
        r0.y(r1, r2);
    }

    static /* synthetic */ void k(b r0) {
        r0.t();
    }

    static /* synthetic */ long l(b r2) {
        return r2.d;
    }

    static /* synthetic */ c m(b r0) {
        return r0.l;
    }

    static /* synthetic */ boolean n(b r0) {
        return r0.c;
    }

    private boolean o(String r9, long r10) {
        String r11 = r9.toLowerCase();
        if (this.a.equals(r11) == false) goto L6;
        com.yy.base.featurelog.d.b("FTScreenShot", "same file", new Object[0]);
        return false;
    L6:
        long r3 = System.currentTimeMillis();
        if (r3 <= r10) goto L14;
        long r4 = r3 - r10;
        if (r4 <= 10000) goto L14;
        if (r10 <= 0) goto L14;
        com.yy.base.featurelog.d.b("FTScreenShot", "time not right:%s, to large", new Object[]{Long.valueOf(r4)});
        return false;
    L14:
        String[] r12 = o;
        int r13 = r12.length;
        int r5 = 0;
    L15:
        if (r5 >= r13) goto L21;
        if (r11.contains(r12[r5]) == true) goto L18;
        r5 = r5 + 1;
        goto L15
    L18:
        com.yy.base.featurelog.d.b("FTScreenShot", "right file", new Object[0]);
        this.a = r11;
        return true;
    L21:
        return false;
    }

    private void r(Uri r1, Context r2) {
        w(r1, r2);
    }

    private void s(String r2, long r3) {
        if (this.j != null) goto L6;
        return;
    L6:
        if (o(r2, r3) == false) goto L8;
        u.W(new RunnableC0764b(this, r2));
        return;
    L8:
        com.yy.base.featurelog.d.b("FTScreenShot", "error file:%s", new Object[]{r2});
    }

    private void t() {
        if (this.b != null) goto L5;
        return;
    L5:
        if (this.k == null) goto L9;
        com.yy.base.featurelog.d.b("FTScreenShot", "removeView", new Object[0]);
        this.k.t(this.b);
        return;
    }

    private boolean u() {
        if (Build.VERSION.SDK_INT < 26) goto L5;
        return true;
    L5:
        return false;
    }

    private void w(Uri r11, Context r12) {
        Cursor r3 = null;
        com.yy.base.featurelog.d.b("FTScreenShot", "handleMediaContentChange", new Object[0]);     // Catch: Throwable -> L24 Exception -> L26
        if (u() == false) goto L6;
        Bundle r4 = new Bundle();     // Catch: Throwable -> L24 Exception -> L26
        r4.putInt("android:query-arg-limit", 1);     // Catch: Throwable -> L24 Exception -> L26
        r4.putString("android:query-arg-sql-sort-order", "date_added desc");     // Catch: Throwable -> L24 Exception -> L26
        Cursor r13 = com.yy.appbase.screenshot.a.a(r12.getContentResolver(), r11, p, r4, null);     // Catch: Throwable -> L24 Exception -> L26
    L7:
        r3 = r13;
        if (r3 != null) goto L15;
        if (r3 != null) goto L11;
        return;
    L11:
        if (r3.isClosed() == true) goto L42;
        r3.close();
        return;
    L42:
        return;
    L15:
        if (r3.moveToFirst() == false) goto L17;
        s(r3.getString(r3.getColumnIndex("_data")), r3.getLong(r3.getColumnIndex("datetaken")));     // Catch: Throwable -> L24 Exception -> L26
    L22:
        if (r3.isClosed() == true) goto L44;
    L31:
        r3.close();
        return;
    L44:
        return;
    L17:
        if (r3.isClosed() == true) goto L43;
        r3.close();
        return;
    L43:
        return;
    L6:
        r13 = r12.getContentResolver().query(r11, p, null, null, "date_added desc limit 1");     // Catch: Throwable -> L24 Exception -> L26
    L26:
        e = move-exception;
        com.yy.base.featurelog.d.b("FTScreenShot", "handleMediaContentChange error:%s", new Object[]{e.toString()});     // Catch: Throwable -> L24
        if (r3 != null) goto L30;
        return;
    L30:
        if (r3.isClosed() == false) goto L31;
        return;
    L24:
        th = move-exception;
        if (r3 != null) goto L35;
    L37:
        throw th;
    L35:
        if (r3.isClosed() == true) goto L37;
        r3.close();
        goto L37
    }

    private void x(String r6, String r7) {
        d r0 = q;
        if (r0 == null) goto L5;
        int r1 = r0.b(r6);
    L6:
        d r2 = q;
        if (r2 == null) goto L9;
        String r3 = r2.a(r6);
    L10:
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "report_float_but_click").p("room_id", r6).p("page_type", r7);
        if (l.v0() == false) goto L13;
        String r9 = "1";
    L14:
        i.O(r8.p("mode_key", r9).p("gid", r3).p("user_role", String.valueOf(r1)));
        return;
    L13:
        r9 = "2";
        goto L14
    L9:
        r3 = "";
        goto L10
    L5:
        r1 = -1;
        goto L6
    }

    private void y(String r6, String r7) {
        d r0 = q;
        if (r0 == null) goto L5;
        int r1 = r0.b(r6);
    L6:
        d r2 = q;
        if (r2 == null) goto L9;
        String r3 = r2.a(r6);
    L10:
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "report_float_show").p("room_id", r6).p("page_type", r7);
        if (l.v0() == false) goto L13;
        String r9 = "1";
    L14:
        i.O(r8.p("mode_key", r9).p("user_role", String.valueOf(r1)).p("gid", r3));
        return;
    L13:
        r9 = "2";
        goto L14
    L9:
        r3 = "";
        goto L10
    L5:
        r1 = -1;
        goto L6
    }

    public void B(f r6) {
        m.l("ScreenShotManager", "start", new Object[0]);
        this.k = r6;
        if (this.i != null) goto L6;
        this.i = u.D();
    L6:
        if (this.g != null) goto L13;
        if (this.i == null) goto L13;
        if (this.j == null) goto L13;
        this.g = new e(this, MediaStore.Images.Media.INTERNAL_CONTENT_URI, this.i, this.j);
    L13:
        if (this.h != null) goto L20;
        if (this.i == null) goto L20;
        if (this.j == null) goto L20;
        this.h = new e(this, MediaStore.Images.Media.EXTERNAL_CONTENT_URI, this.i, this.j);
    L20:
        if (this.j != null) goto L23;
        com.yy.base.featurelog.d.b("FTScreenShot", "context null", new Object[0]);
    L23:
        if (this.j == null) goto L31;
        m.l("ScreenShotManager", "add listener", new Object[0]);
        if (this.g == null) goto L28;
        this.j.getContentResolver().registerContentObserver(MediaStore.Images.Media.INTERNAL_CONTENT_URI, u(), this.g);
    L28:
        if (this.h == null) goto L31;
        this.j.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, u(), this.h);
    L31:
        if (l.I() == false) goto L34;
        com.yy.base.featurelog.d.b("FTScreenShot", "isPhoneSuperLow", new Object[0]);
        this.e = AdError.SERVER_ERROR_CODE;
        return;
    }

    public void C() {
        if (this.g != null) goto L5;
        return;
    L5:
        m.l("ScreenShotManager", "stop", new Object[0]);
        t();
        Context r1 = this.j;
        if (r1 != null) goto L8;
    L14:
        this.i = null;
        this.h = null;
        this.g = null;
        return;
    L8:
        if (r1.getContentResolver() == null) goto L14;
        e r2 = this.g;
        if (r2 == null) goto L14;
        if (this.h == null) goto L14;
        r2.h();
        this.h.h();
        m.l("ScreenShotManager", "remove listener", new Object[0]);
        this.j.getContentResolver().unregisterContentObserver(this.g);
        this.j.getContentResolver().unregisterContentObserver(this.h);
        goto L14
    }

    @Override // com.yy.appbase.screenshot.c.e
    public void p() {
        int r0 = this.m;
        if (r0 != 1) goto L7;
        String r1 = this.f;
        String r2 = "2";
    L5:
        x(r1, r2);
        return;
    L7:
        if (r0 != 2) goto L10;
        r1 = this.f;
        r2 = "1";
        goto L5
    }

    @Override // com.yy.appbase.screenshot.c.e
    public void q(View r3) {
        com.yy.base.featurelog.d.b("FTScreenShot", "onExit", new Object[0]);
        t();
        u.Y(this.n);
    }

    public void v(boolean r1) {
        this.c = r1;
    }

    public void z(c r1) {
        this.l = r1;
    }
}
