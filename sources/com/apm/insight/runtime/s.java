package com.apm.insight.runtime;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.apm.insight.entity.Header;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class s {
    private static s a;
    private File b;
    private File c;
    private File d;
    private Context e;
    private a f;

    private static class a {
        private long a;
        private long b;
        private File c;
        private JSONObject d;

        private a(File r5) {
            this.c = r5;
            String[] r0 = r5.getName().split("-|\\.");
            if (r0.length < 2) goto L6;
            this.a = Long.parseLong(r0[0]);
            long r1 = Long.parseLong(r0[1]);
        L5:
            this.b = r1;
            return;
        L6:
            String r6 = r5.getName();
            if (TextUtils.isEmpty(r6) == false) goto L9;
            return;
        L9:
            if (r6.length() < 13) goto L15;
            String r7 = r6.substring(0, 13);
            if (TextUtils.isDigitsOnly(r7) == false) goto L16;
            r1 = Long.parseLong(r7);
            this.a = r1;
            goto L5
        L16:
            return;
        }

        /* synthetic */ a(File r1, AnonymousClass1 r2) {
            this(r1);
        }

        private String a() {
            return this.a + "-" + this.b + ".ctx";
        }

        static /* synthetic */ JSONObject a(a r0) {
            return r0.b();
        }

        private void a(long r2) {
            this.b = r2;
            File r3 = new File(this.c.getParent(), a());
            this.c.renameTo(r3);
        }

        static /* synthetic */ void a(a r0, long r1) {
            r0.a(r1);
        }

        static /* synthetic */ long b(a r2) {
            return r2.a;
        }

        private JSONObject b() {
            if (this.d != null) goto L11;
            this.d = new JSONObject(com.apm.insight.l.i.c(this.c.getAbsolutePath()));     // Catch: Throwable -> L6
        L8:
            if (this.d != null) goto L11;
            this.d = new JSONObject();
        L11:
            return this.d;
        }

        private boolean b(long r6) {
            long r0 = this.a;
            if (r0 > r6) goto L5;
        L6:
            long r1 = this.b;
            if (r1 >= r6) goto L11;
            if ((r6 - r1) <= 604800000) goto L11;
            return true;
        L11:
            if (this.c.lastModified() < r6) goto L13;
            return false;
        L13:
            if ((r6 - this.c.lastModified()) <= 604800000) goto L20;
            return true;
        L20:
            return false;
        L5:
            if ((r0 - r6) <= 604800000) goto L6;
            return true;
        }

        static /* synthetic */ boolean b(a r0, long r1) {
            return r0.b(r1);
        }

        static /* synthetic */ File c(a r0) {
            return r0.c;
        }

        private void c() {
            this.c.delete();
        }

        static /* synthetic */ void d(a r0) {
            r0.c();
        }

        static /* synthetic */ long e(a r2) {
            return r2.b;
        }
    }

    static {
    }

    private s(Context r4) {
        File r0 = com.apm.insight.l.o.c(r4);
        if (r0.exists() == true) goto L5;
    L8:
        r0.mkdirs();
        com.apm.insight.runtime.a.b.a();
    L9:
        this.b = r0;
        this.c = new File(r0, "did");
        this.d = new File(r0, "device_uuid");
        this.e = r4;
        return;
    L5:
        if (r0.isDirectory() == true) goto L9;
        if (r0.delete() == false) goto L9;
        goto L8
    }

    public static int a(JSONObject r2, JSONObject r3) {
        if (Header.c(r2) == false) goto L6;
        return 2;
    L6:
        if (Header.c(r3) == false) goto L10;
        return 0;
    L10:
        if (String.valueOf(r3.opt("update_version_code")).equals(String.valueOf(r2.opt("update_version_code"))) == true) goto L12;
    L15:
        return 2;
    L12:
        if (Header.d(r2) == false) goto L15;
        return 1;
    }

    public static s a() {
        if (a != null) goto L6;
        a = new s(com.apm.insight.i.g());
    L6:
        return a;
    }

    private void a(long r7, long r9, JSONObject r11, JSONArray r12) {
        File r0 = new File(this.b, "" + r7 + "-" + r9 + ".ctx");
        File r1 = new File(this.b, "" + r7 + "-" + r9 + ".allData");
        com.apm.insight.l.i.a(r0, r11, false);     // Catch: IOException -> L5
        com.apm.insight.l.i.a(r1, r12, false);     // Catch: IOException -> L5
        this.f = new a(r0, null);     // Catch: IOException -> L5
        return;
    L5:
        e = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", e);
    }

    private a c() {
        if (this.f != null) goto L6;
        d(".ctx");
    L6:
        return this.f;
    }

    private void c(long r4) {
        ArrayList<a> r0 = d("");     // Catch: Throwable -> L12
        if (r0.size() > 6) goto L5;
        return;
    L5:
        Iterator<a> r1 = r0.iterator();     // Catch: Throwable -> L12
    L7:
        if (r1.hasNext() == false) goto L22;
        a r2 = r1.next();     // Catch: Throwable -> L12
        if (a.b(r2, r4) == false) goto L7;
        a.d(r2);     // Catch: Throwable -> L12
        goto L7
    L22:
        return;
    L12:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
    }

    private File d(long r6) {
        Iterator<a> r0 = d(".ctx").iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        a r1 = r0.next();
        if (r6 < a.b(r1)) goto L4;
        if (r6 > a.e(r1)) goto L4;
        return a.c(r1);
    L11:
        return null;
    }

    private ArrayList<a> d(final String r13) {
        File[] r0 = this.b.listFiles(new AnonymousClass1(this, r13));
        ArrayList<a> r1 = new ArrayList();
        if (r0 != null) goto L5;
        return r1;
    L5:
        com.apm.insight.l.q.a("foundRuntimeContextFiles " + r0.length);
        int r2 = r0.length;
        int r3 = 0;
        AnonymousClass1 r4 = null;
        a r5 = null;
    L6:
        if (r3 >= r2) goto L22;
        a r7 = new a(r0[r3], r4);     // Catch: Throwable -> L18
        r1.add(r7);     // Catch: Throwable -> L18
        if (this.f != null) goto L20;
        if (".ctx".equals(r13) == false) goto L20;
        if (r5 == null) goto L17;
        if (a.e(r7) < a.e(r5)) goto L20;
    L17:
        r5 = r7;
    L20:
        r3 = r3 + 1;
    L18:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        goto L20
    L22:
        if (this.f != null) goto L25;
        if (r5 == null) goto L25;
        this.f = r5;
    L25:
        return r1;
    }

    private File e(long r6) {
        Iterator<a> r0 = d(".allData").iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        a r1 = r0.next();
        if (r6 < a.b(r1)) goto L4;
        if (r6 > a.e(r1)) goto L4;
        return a.c(r1);
    L11:
        return null;
    }

    private File f(long r10) {
        Iterator<a> r0 = d(".ctx").iterator();
        a r2 = null;
    L4:
        if (r0.hasNext() == false) goto L10;
        a r3 = r0.next();
        if (r2 == null) goto L9;
        if (Math.abs(a.e(r2) - r10) <= Math.abs(a.e(r3) - r10)) goto L4;
    L9:
        r2 = r3;
        goto L4
    L10:
        if (r2 != null) goto L13;
        return null;
    L13:
        return a.c(r2);
    }

    private File g(long r10) {
        Iterator<a> r0 = d(".allData").iterator();
        a r2 = null;
    L4:
        if (r0.hasNext() == false) goto L10;
        a r3 = r0.next();
        if (r2 == null) goto L9;
        if (Math.abs(a.e(r2) - r10) <= Math.abs(a.e(r3) - r10)) goto L4;
    L9:
        r2 = r3;
        goto L4
    L10:
        if (r2 != null) goto L13;
        return null;
    L13:
        return a.c(r2);
    }

    public String a(String r2) {
        return com.apm.insight.l.i.c(this.d.getAbsolutePath());
    L7:
        return r2;
    }

    @Nullable
    public JSONObject a(long r9) {
        File r0 = d(r9);
        if (r0 != null) goto L5;
        r0 = f(r9);
        boolean r10 = true;
    L6:
        JSONObject r2 = null;
        if (r0 != null) goto L25;
    L16:
        if (r2 == null) goto L22;
        if (r10 == false) goto L22;
        r2.put("unauthentic_version", 1);     // Catch: JSONException -> L20
    L20:
        e = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", e);
    L22:
        return r2;
    L25:
        String r1 = com.apm.insight.l.i.c(r0.getAbsolutePath());     // Catch: Throwable -> L13
        r2 = new JSONObject(r1);     // Catch: Throwable -> L11
    L11:
        th = th;
    L15:
        com.apm.insight.c.a().a("NPTH_CATCH", new IOException("content :" + r1, th));
    L13:
        th = th;
        r1 = null;
        goto L15
    L5:
        r10 = false;
        goto L6
    }

    public void a(Map<String, Object> r11, JSONArray r12) {
        JSONObject r6 = Header.a(this.e).a(r11);
        if (Header.c(r6) == false) goto L5;
        return;
    L5:
        long r8 = System.currentTimeMillis();
        a r13 = c();
        if (r13 != null) goto L9;
        a(r8, r8, r6, r12);
        return;
    L9:
        int r0 = a(a.a(r13), r6);
        if (r0 != 1) goto L12;
        a(a.b(r13), r8, r6, r12);
        com.apm.insight.l.i.a(a.c(r13));
    L19:
        c(r8);
        return;
    L12:
        if (r0 != 2) goto L14;
        a(r8, r8, r6, r12);
        goto L19
    L14:
        if (r0 != 3) goto L19;
        a.a(r13, r8);
        goto L19
    }

    protected String b() {
        return com.apm.insight.l.i.c(this.c.getAbsolutePath());
    L4:
        return "0";
    }

    @Nullable
    public JSONArray b(long r6) {
        File r0 = e(r6);
        if (r0 != null) goto L6;
        r0 = g(r6);
    L6:
        if (r0 == null) goto L20;
        String r7 = com.apm.insight.l.i.c(r0.getAbsolutePath());     // Catch: Throwable -> L12
        return new JSONArray(r7);
    L10:
        th = th;
    L14:
        com.apm.insight.c.a().a("NPTH_CATCH", new IOException("content :" + r7, th));
        return null;
    L12:
        th = th;
        r7 = null;
        goto L14
    L20:
        return null;
    }

    protected void b(String r3) {
        com.apm.insight.l.i.a(this.c, r3, false);     // Catch: Throwable -> L4
        return;
    }

    public void c(String r3) {
        com.apm.insight.l.i.a(this.d, r3, false);     // Catch: Throwable -> L4
        return;
    }
}
