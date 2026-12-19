package tv.athena.live.component.videoeffect.thunderbolt.beauty;

import android.util.JsonReader;
import android.util.JsonWriter;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class e {
    private static String a = ".snapshot";
    private static String b = "FileSnapshotHelper";

    static /* synthetic */ class a {
    }

    public static class b {
        String a;
        int b;
        List<c> c;

        public b() {
        }

        public boolean a(File r8, boolean r9) {
            List<c> r0 = this.c;
            if (r0 == null) goto L15;
            Iterator<c> r1 = r0.iterator();
        L6:
            if (r1.hasNext() == false) goto L24;
            c r2 = r1.next();
            if (r2.a.equals(r8.getName()) == false) goto L6;
            if (r2.b != r8.lastModified()) goto L6;
            if (r9 == false) goto L23;
            this.c.remove(r2);
            return true;
        L23:
            return true;
        L24:
            return false;
        L15:
            return false;
        }

        public String toString() {
            return "DirSnapshot{\ndir=" + this.a + "\nfileCount=" + this.b + "\nfileSnapshots=" + this.c + '}';
        }
    }

    private static class c {
        String a;
        long b;

        private c() {
        }

        /* synthetic */ c(a r1) {
            this();
        }

        public String toString() {
            return "\n  FileSnapshot{name='" + this.a + "', lastModified=" + this.b + '}';
        }
    }

    static {
    }

    public static /* synthetic */ boolean a(File r0, String r1) {
        return f(r0, r1);
    }

    public static /* synthetic */ boolean b(File r0, String r1) {
        return g(r0, r1);
    }

    public static boolean c(String r6) {
        File r0 = new File(r6 + "/" + a);
        if (r0.exists() == false) goto L5;
        b r1 = e(r0.getAbsolutePath());
    L7:
        if (r1 == null) goto L21;
        File[] r7 = new File(r6).listFiles(new tv.athena.live.component.videoeffect.thunderbolt.beauty.c());
        if (r7 == null) goto L21;
        if (r7.length != r1.b) goto L21;
        int r2 = r7.length;
        int r3 = 0;
    L14:
        if (r3 >= r2) goto L20;
        File r5 = r7[r3];
        if (r1.a(r5, true) == false) goto L17;
        r3 = r3 + 1;
        goto L14
    L17:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c(b, "Check snapshot false: " + r5.getName());
        return false;
    L20:
        return true;
    L21:
        return false;
    L5:
        r1 = null;
        goto L7
    }

    public static b d(String r9) {
        File r0 = new File(r9);
        a r2 = null;
        if (r0.exists() == false) goto L13;
        File r1 = new File(r9 + "/" + a);
        File[] r3 = r0.listFiles(new d());
        if (r3 == null) goto L13;
        if (r3.length <= 0) goto L13;
        b r4 = new b();
        r4.a = r9;
        r4.b = r3.length;
        r4.c = new ArrayList();
        int r10 = r3.length;
        int r5 = 0;
    L9:
        if (r5 >= r10) goto L11;
        File r6 = r3[r5];
        c r7 = new c(r2);
        r7.a = r6.getName();
        r7.b = r6.lastModified();
        r4.c.add(r7);
        r5 = r5 + 1;
        goto L9
    L11:
        h(r1, r4);
        return r4;
    L13:
        return null;
    }

    private static b e(String r6) {
        a r0 = null;
        FileInputStream r1 = new FileInputStream(r6);     // Catch: Throwable -> L35
        JsonReader r7 = new JsonReader(new InputStreamReader(r1, "UTF-8"));     // Catch: Throwable -> L33
        r7.beginObject();     // Catch: Throwable -> L33
        b r2 = new b();     // Catch: Throwable -> L33
    L6:
        if (r7.hasNext() == false) goto L27;
        String r3 = r7.nextName();     // Catch: Throwable -> L33
        if ("fileCount".equals(r3) == true) goto L9;
        if ("fileSnapshots".equals(r3) == false) goto L6;
        r2.c = new ArrayList(r2.b);     // Catch: Throwable -> L33
        r7.beginArray();     // Catch: Throwable -> L33
    L14:
        if (r7.hasNext() == false) goto L26;
        r7.beginObject();     // Catch: Throwable -> L33
        c r4 = new c(r0);     // Catch: Throwable -> L33
    L17:
        if (r7.hasNext() == false) goto L25;
        String r5 = r7.nextName();     // Catch: Throwable -> L33
        if ("fileName".equals(r5) == true) goto L20;
        if ("fileLastModified".equals(r5) == true) goto L23;
        r7.skipValue();     // Catch: Throwable -> L33
        goto L17
    L23:
        r4.b = r7.nextLong();     // Catch: Throwable -> L33
        goto L17
    L20:
        r4.a = r7.nextString();     // Catch: Throwable -> L33
        goto L17
    L25:
        r7.endObject();     // Catch: Throwable -> L33
        r2.c.add(r4);     // Catch: Throwable -> L33
        goto L14
    L26:
        r7.endArray();     // Catch: Throwable -> L33
        goto L6
    L9:
        r2.b = r7.nextInt();     // Catch: Throwable -> L33
        goto L6
    L27:
        r7.endObject();     // Catch: Throwable -> L33
        r7.close();     // Catch: Throwable -> L33
        r1.close();     // Catch: Exception -> L30
    L32:
        return r2;
    L30:
        e = move-exception;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.d(b, Log.getStackTraceString(e));
    L33:
        th = th;
    L59:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.d(b, Log.getStackTraceString(th));     // Catch: Throwable -> L43
        r1.close();     // Catch: Exception -> L40
    L42:
        return null;
    L40:
        e = move-exception;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.d(b, Log.getStackTraceString(e));
    L43:
        th = move-exception;
        r1.close();     // Catch: Exception -> L46
    L48:
        throw th;
    L46:
        e = move-exception;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.d(b, Log.getStackTraceString(e));
    L35:
        th = th;
        r1 = null;
        goto L59
    }

    private static /* synthetic */ boolean f(File r0, String r1) {
        return !a.equals(r1);
    }

    private static /* synthetic */ boolean g(File r0, String r1) {
        return !a.equals(r1);
    }

    private static void h(File r4, b r5) {
        JsonWriter r0 = null;
        JsonWriter r1 = new JsonWriter(new OutputStreamWriter(new FileOutputStream(r4)));     // Catch: Throwable -> L15 Exception -> L17
        r1.beginObject();     // Catch: Throwable -> L11 Exception -> L13
        r1.name("fileCount").value(r5.b);     // Catch: Throwable -> L11 Exception -> L13
        r1.name("fileSnapshots");     // Catch: Throwable -> L11 Exception -> L13
        r1.beginArray();     // Catch: Throwable -> L11 Exception -> L13
        Iterator<c> r6 = r5.c.iterator();     // Catch: Throwable -> L11 Exception -> L13
    L6:
        if (r6.hasNext() == false) goto L8;
        c r7 = r6.next();     // Catch: Throwable -> L11 Exception -> L13
        r1.beginObject();     // Catch: Throwable -> L11 Exception -> L13
        r1.name("fileName").value(r7.a);     // Catch: Throwable -> L11 Exception -> L13
        r1.name("fileLastModified").value(r7.b);     // Catch: Throwable -> L11 Exception -> L13
        r1.endObject();     // Catch: Throwable -> L11 Exception -> L13
        goto L6
    L8:
        r1.endArray();     // Catch: Throwable -> L11 Exception -> L13
        r1.endObject();     // Catch: Throwable -> L11 Exception -> L13
        r1.flush();     // Catch: Throwable -> L11 Exception -> L13
        r1.close();     // Catch: IOException -> L22
    L34:
        return;
    L13:
        e = e;
        r0 = r1;
    L18:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c(b, Log.getStackTraceString(e));     // Catch: Throwable -> L15
        if (r0 == null) goto L43;
        r0.close();     // Catch: IOException -> L22
        goto L34
    L43:
        return;
    L11:
        th = th;
        r0 = r1;
    L25:
        if (r0 != null) goto L37;
    L30:
        throw th;
    L37:
        r0.close();     // Catch: IOException -> L28
    L28:
        e = move-exception;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.d(b, Log.getStackTraceString(e));
    L17:
        e = e;
    L15:
        th = th;
    L22:
        e = move-exception;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.d(b, Log.getStackTraceString(e));
    }
}
