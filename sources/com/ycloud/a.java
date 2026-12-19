package com.ycloud;

import android.hardware.Camera;
import android.os.Build;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.ycloud.api.common.g;
import com.ycloud.toolbox.sys.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static a k;
    private String a;
    private int b;
    private String c;
    private int d;
    private String e;
    private int f;
    private ArrayList<String> g;
    private List<C0705a> h;
    private String i;
    private String j;

    /* JADX INFO: renamed from: com.ycloud.a$a, reason: collision with other inner class name */
    public static class C0705a {
        private int a;
        private int b;
        private String c;
        private int d;

        public C0705a(int r2, int r3) {
            this.c = "";
            this.a = r2;
            this.b = r3;
        }

        public void a(int r1) {
            this.d = r1;
        }

        public void b(String r1) {
            this.c = r1;
        }

        public String toString() {
            String r0 = "b";
            StringBuilder r1 = new StringBuilder();
            Camera.CameraInfo r2 = new Camera.CameraInfo();     // Catch: Exception -> L8
            Camera.getCameraInfo(this.a, r2);     // Catch: Exception -> L8
            if (r2.facing == 0) goto L10;
            r0 = "f";
        L10:
            r1.append("[" + r0 + "]");
            r1.append("[" + this.b + "]");
            r1.append("[" + this.c + "]");
            r1.append("[em:" + this.d + "]");
            return r1.toString();
        L8:
            e = move-exception;
            e.printStackTrace();
            goto L10
        }
    }

    private a() {
        this.h = new ArrayList();
        this.a = d.a().replaceAll("\\s+", "_");
        this.b = Build.VERSION.SDK_INT;
    }

    public static synchronized a c() {
        monitor-enter(a.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (k != null) goto L7;
        k = new a();     // Catch: Throwable -> L10
    L7:
        a r1 = k;     // Catch: Throwable -> L10
        monitor-exit(a.class);
        return r1;
    }

    public void a(C0705a r2) {
        this.h.add(r2);
    }

    public String b() {
        StringBuilder r0 = new StringBuilder();
        if (g.c() == false) goto L5;
        String r1 = "YOYI";
    L6:
        r0.append(r1);
        r0.append("[" + this.j + "]");
        r0.append("[" + this.a + "]");
        r0.append("[" + this.b + "]");
        r0.append("[" + this.c + "]");
        r0.append("[crf:" + this.d + "]");
        r0.append("[" + this.e + "]");
        r0.append("[f:" + this.f + "]");
        if (this.h.size() <= 0) goto L9;
        String r2 = "[r]";
    L10:
        r0.append(r2);
        r0.append("[encode:" + com.ycloud.common.d.d().e().n + "]");
        r0.append("[" + this.i + "]");
        Iterator<C0705a> r3 = this.h.iterator();
    L12:
        if (r3.hasNext() == false) goto L14;
        C0705a r4 = r3.next();
        r0.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        r0.append(r4.toString());
        goto L12
    L14:
        r0.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        return r0.toString();
    L9:
        r2 = "[d]";
        goto L10
    L5:
        r1 = "Soda";
        goto L6
    }

    public void d() {
        this.c = null;
        this.g = null;
        this.h.clear();
    }

    public void e(int r1) {
        this.d = r1;
    }

    public void f(String r1) {
        this.i = r1;
    }

    public void g(int r1) {
        this.f = r1;
    }

    public void h(String r1) {
        this.e = r1;
    }

    public void i(String r1) {
        this.c = r1;
    }

    public void j(String r1) {
        this.j = r1;
    }
}
