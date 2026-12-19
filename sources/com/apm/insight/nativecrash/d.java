package com.apm.insight.nativecrash;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.apm.insight.l.i;
import com.apm.insight.l.k;
import com.apm.insight.l.o;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class d {

    public static class a extends c {
        a(File r1) {
            super(r1);
            this.b = "Total FD Count:";
            this.c = ":";
            this.d = -2;
        }
    }

    public static class b extends c {
        b(File r1) {
            super(r1);
            this.b = "VmSize:";
            this.c = "\\s+";
            this.d = -1;
        }
    }

    public static class c {
        protected File a;
        protected String b;
        protected String c;
        protected int d;

        public c(File r1) {
            this.a = r1;
        }

        public int a() {
            if (this.a.exists() == true) goto L5;
        L29:
            return -1;
        L5:
            if (this.a.isFile() == false) goto L29;
            BufferedReader r0 = null;
            BufferedReader r3 = new BufferedReader(new FileReader(this.a));     // Catch: Throwable -> L18
            int r1 = -1;
        L30:
            String r2 = r3.readLine();     // Catch: Throwable -> L16
            if (r2 == null) goto L15;
            r1 = a(r2);     // Catch: Throwable -> L16
            if (r1 == (-1)) goto L30;
        L15:
            k.a(r3);
            return r1;
        L16:
            Throwable th = th;
            int r4 = r1;
            r0 = r3;
        L34:
            com.apm.insight.c.a().a("NPTH_CATCH", th);     // Catch: Throwable -> L25
            if (r0 == null) goto L24;
            k.a(r0);
        L24:
            return r4;
        L25:
            th = move-exception;
            if (r0 == null) goto L28;
            k.a(r0);
        L28:
            throw th;
        L18:
            th = move-exception;
            th = th;
            r4 = -1;
            goto L34
        }

        public int a(String r4) {
            int r0 = this.d;
            if (r4.startsWith(this.b) == true) goto L12;
            return r0;
        L12:
            r0 = Integer.parseInt(r4.split(this.c)[1].trim());     // Catch: NumberFormatException -> L7
        L9:
            if (r0 >= 0) goto L15;
            return -2;
        L15:
            return r0;
        L7:
            e = move-exception;
            com.apm.insight.c.a().a("NPTH_CATCH", e);
            goto L9
        }
    }

    /* JADX INFO: renamed from: com.apm.insight.nativecrash.d$d, reason: collision with other inner class name */
    public static class C0109d extends c {
        C0109d(File r1) {
            super(r1);
        }

        @NonNull
        public HashMap<String, List<String>> b() {
            HashMap<String, List<String>> r0 = new HashMap();
            JSONArray r1 = i.b(this.a.getAbsolutePath());     // Catch: Throwable -> L25 IOException -> L28
            if (r1 != null) goto L6;
            return r0;
        L6:
            int r2 = 0;
        L7:
            if (r2 >= r1.length()) goto L27;
            String r3 = r1.optString(r2);     // Catch: Throwable -> L25 IOException -> L28
            if (TextUtils.isEmpty(r3) == false) goto L13;
        L24:
            r2 = r2 + 1;
            goto L7
        L13:
            if (r3.startsWith("[tid:0") == false) goto L24;
            if (r3.endsWith("sigstack:0x0]") == false) goto L24;
            int r4 = r3.indexOf("[routine:0x");     // Catch: Throwable -> L25 IOException -> L28
            int r6 = r4 + 11;     // Catch: Throwable -> L25 IOException -> L28
            int r5 = r3.indexOf(93, r6);     // Catch: Throwable -> L25 IOException -> L28
            if (r4 <= 0) goto L19;
            String r7 = r3.substring(r6, r5);     // Catch: Throwable -> L25 IOException -> L28
        L20:
            List<String> r8 = r0.get(r7);     // Catch: Throwable -> L25 IOException -> L28
            if (r8 != null) goto L23;
            r8 = new ArrayList();     // Catch: Throwable -> L25 IOException -> L28
            r0.put(r7, r8);     // Catch: Throwable -> L25 IOException -> L28
        L23:
            r8.add(r3);     // Catch: Throwable -> L25 IOException -> L28
            goto L24
        L19:
            r7 = "unknown addr";
            goto L20
        L25:
            th = move-exception;
            com.apm.insight.c.a().a("NPTH_CATCH", th);
        L27:
            return r0;
        }
    }

    public static class e extends c {
        e(File r1) {
            super(r1);
        }

        @NonNull
        public JSONArray a(HashMap<String, List<String>> r9) {
            JSONArray r0 = new JSONArray();
            if (r9.isEmpty() == false) goto L39;
            return r0;
        L39:
            JSONArray r1 = i.b(this.a.getAbsolutePath());     // Catch: Throwable -> L35 IOException -> L38
            if (r1 != null) goto L8;
            return r0;
        L8:
            int r2 = 0;
        L10:
            if (r2 >= r1.length()) goto L27;
            String r3 = r1.optString(r2);     // Catch: Throwable -> L35 IOException -> L38
            if (TextUtils.isEmpty(r3) == true) goto L26;
            int r4 = r3.indexOf(":");     // Catch: Throwable -> L35 IOException -> L38
            if (r4 <= 2) goto L26;
            String r5 = r3.substring(2, r4);     // Catch: Throwable -> L35 IOException -> L38
            if (r9.containsKey(r5) == false) goto L26;
            List<String> r6 = r9.get(r5);     // Catch: Throwable -> L35 IOException -> L38
            if (r6 == null) goto L26;
            Iterator<String> r7 = r6.iterator();     // Catch: Throwable -> L35 IOException -> L38
        L23:
            if (r7.hasNext() == false) goto L25;
            r0.put(r7.next() + " " + r3);     // Catch: Throwable -> L35 IOException -> L38
            goto L23
        L25:
            r9.remove(r5);     // Catch: Throwable -> L35 IOException -> L38
        L26:
            r2 = r2 + 1;     // Catch: Throwable -> L35 IOException -> L38
            goto L10
        L27:
            Iterator<List<String>> r10 = r9.values().iterator();     // Catch: Throwable -> L35 IOException -> L38
        L28:
            if (r10.hasNext() == false) goto L37;
            Iterator<String> r8 = r10.next().iterator();     // Catch: Throwable -> L35 IOException -> L38
        L32:
            if (r8.hasNext() == false) goto L28;
            r0.put(r8.next() + "  0x000000:unknown");     // Catch: Throwable -> L35 IOException -> L38
            goto L32
        L35:
            th = move-exception;
            com.apm.insight.c.a().a("NPTH_CATCH", th);
        L37:
            return r0;
        }
    }

    public static class f extends c {
        f(File r1) {
            super(r1);
            this.b = "Total Threads Count:";
            this.c = ":";
            this.d = -2;
        }
    }

    public static int a(String r1) {
        return new a(o.b(r1)).a();
    }

    @NonNull
    public static JSONArray a(File r1, File r2) {
        HashMap<String, List<String>> r3 = new C0109d(r1).b();
        return new e(r2).a(r3);
    }

    public static int b(String r1) {
        return new f(o.c(r1)).a();
    }

    public static int c(String r1) {
        return new b(o.d(r1)).a();
    }
}
