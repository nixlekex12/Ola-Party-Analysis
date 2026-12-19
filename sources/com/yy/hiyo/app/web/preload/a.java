package com.yy.hiyo.app.web.preload;

import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.hiyo.app.web.preload.config.PreloadConfig;
import com.yy.hiyo.app.web.preload.config.ProjectConfigItem;
import com.yy.hiyo.app.web.preload.webresource.FileList;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static HashMap<String, com.yy.hiyo.app.web.preload.webresource.a> a;
    private static File b;

    /* JADX INFO: renamed from: com.yy.hiyo.app.web.preload.a$a, reason: collision with other inner class name */
    class C1050a extends com.google.gson.reflect.a<FileList> {
        C1050a() {
        }
    }

    public static synchronized void a(ArrayList<ProjectConfigItem> r10) {
        monitor-enter(a.class);
        File r1 = h();     // Catch: Throwable -> L23
        if (r1.exists() == true) goto L7;
    L21:
        monitor-exit(a.class);
        return;
    L7:
        if (r1.isDirectory() == false) goto L21;
        File[] r2 = r1.listFiles();     // Catch: Throwable -> L23
        if (r2 == null) goto L21;
        if (r2.length <= 0) goto L21;
        int r3 = r2.length;     // Catch: Throwable -> L23
        int r4 = 0;
    L13:
        if (r4 >= r3) goto L21;
        File r5 = r2[r4];     // Catch: Throwable -> L23
        if (r5 != null) goto L18;
    L20:
        r4 = r4 + 1;
        goto L13
    L18:
        if (k(r10, r5) == true) goto L20;
        m.d("Web_PreloadFileCheck", "delete invalid file %s", new Object[]{r5.getAbsolutePath()});     // Catch: Throwable -> L23
        o(r5.getName());     // Catch: Throwable -> L23
        w1.C(r5);     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        throw th;
    }

    public static synchronized byte b() {
        monitor-enter(a.class);
        byte r1 = w1.C(h());     // Catch: Throwable -> L7
        b = null;     // Catch: Throwable -> L7
        monitor-exit(a.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    private static synchronized String c(File r3) {
        monitor-enter(a.class);
        File r1 = new File(r3, "manifest.json");     // Catch: Throwable -> L12
        String r4 = "";
        if (r1.exists() == true) goto L16;
    L10:
        monitor-exit(a.class);
        return r4;
    L16:
        r4 = new String(w1.G(r1));     // Catch: IOException -> L8 Throwable -> L12
        goto L10
    L8:
        e = move-exception;
        m.e("Web_Preload_MyFileUtilCheck", e);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    public static File d(ProjectConfigItem r4) {
        return new File(h().getAbsolutePath(), "webDownload__" + r4.name + "__" + r4.zipMd5 + ".zip");
    }

    public static File e(String r4, String r5) {
        return new File(h().getAbsolutePath(), "webDownload__" + r4 + "__" + r5 + ".zip");
    }

    private static ProjectConfigItem f(ProjectConfigItem r2, File r3) {
        if (r2 == null) goto L12;
        if (r3 == null) goto L12;
        String r4 = r3.getName();
        if (r4 != null) goto L10;
        return null;
    L10:
        if (r4.equals(r2.zipMd5) == false) goto L12;
        return r2;
    L12:
        return null;
    }

    private static ProjectConfigItem g(ArrayList<ProjectConfigItem> r3, File r4) {
        if (r3 != null) goto L5;
    L20:
        return null;
    L5:
        if (r3.size() <= 0) goto L20;
        if (r4 == null) goto L20;
        String r5 = r4.getName();
        if (r5 != null) goto L11;
        return null;
    L11:
        Iterator<ProjectConfigItem> r6 = r3.iterator();
    L13:
        if (r6.hasNext() == false) goto L20;
        ProjectConfigItem r1 = r6.next();
        if (r1 == null) goto L13;
        if (r5.equals(r1.zipMd5) == false) goto L13;
        return r1;
    }

    public static File h() {
        if (w1.k0() == false) goto L8;
        File r0 = b;
        if (r0 == null) goto L8;
        return r0;
    L8:
        if (g.f == false) goto L10;
        File r1 = new File(com.yy.base.utils.filestorage.b.l().c(false, "webview"), "projects");
    L11:
        b = r1;
        return b;
    L10:
        r1 = new File(com.yy.base.utils.filestorage.b.l().c(true, "webview"), "projects");
        goto L11
    }

    public static synchronized List<com.yy.hiyo.app.web.preload.config.download.c> i(PreloadConfig r12) {
        monitor-enter(a.class);
        ArrayList r1 = null;
        if (r12 != null) goto L63;
    L61:
        monitor-exit(a.class);
        return null;
    L63:
        List<ProjectConfigItem> r2 = r12.projects;     // Catch: Throwable -> L58
        if (r2 == null) goto L61;
        if (r2.size() <= 0) goto L61;
        File r3 = h();     // Catch: Throwable -> L58
        if (r3.exists() == true) goto L14;
    L56:
        monitor-exit(a.class);
        return null;
    L14:
        if (r3.isDirectory() == false) goto L56;
        File[] r4 = r3.listFiles();     // Catch: Throwable -> L58
        if (r4 != null) goto L19;
    L54:
        monitor-exit(a.class);
        return null;
    L19:
        if (r4.length <= 0) goto L54;
        int r5 = r4.length;     // Catch: Throwable -> L58
        int r6 = 0;
    L22:
        if (r6 >= r5) goto L52;
        File r7 = r4[r6];     // Catch: Throwable -> L58
        if (r7 == null) goto L51;
        String r8 = r7.getName();     // Catch: Throwable -> L58
        if (r8.startsWith("webDownload__") == false) goto L51;
        if (r8.endsWith(".zip") == false) goto L51;
        String[] r9 = r8.split("__");     // Catch: Throwable -> L58
        if (r9 == null) goto L51;
        if (r9.length != 3) goto L51;
        String r10 = r9[1];     // Catch: Throwable -> L58
        String r11 = r9[2];     // Catch: Throwable -> L58
        String r13 = r11.substring(0, r11.length() - 4);     // Catch: Throwable -> L58
        Iterator<ProjectConfigItem> r14 = r12.projects.iterator();     // Catch: Throwable -> L58
    L38:
        if (r14.hasNext() == false) goto L51;
        ProjectConfigItem r15 = r14.next();     // Catch: Throwable -> L58
        if (r15 == null) goto L38;
        if (p1.k(r10, r15.name) == false) goto L38;
        if (p1.k(r13, r15.zipMd5) == true) goto L38;
        if (r1 != null) goto L49;
        r1 = new ArrayList();     // Catch: Throwable -> L58
    L49:
        r1.add(new com.yy.hiyo.app.web.preload.config.download.c(r10, r13, r15.zipMd5));     // Catch: Throwable -> L58
    L51:
        r6 = r6 + 1;
        goto L22
    L52:
        monitor-exit(a.class);
        return r1;
    L58:
        th = move-exception;
        throw th;
    }

    public static synchronized boolean j(String r4, String r5) {
        monitor-enter(a.class);
        HashMap<String, com.yy.hiyo.app.web.preload.webresource.a> r1 = a;     // Catch: Throwable -> L16
        if (r1 == null) goto L7;
        com.yy.hiyo.app.web.preload.webresource.a r6 = r1.get(r4);     // Catch: Throwable -> L16
    L8:
        if (r6 == null) goto L15;
        if (r6.b(r5) > 0) goto L15;
        boolean r7 = true;
    L13:
        monitor-exit(a.class);
        return r7;
    L15:
        r7 = false;
        goto L13
    L7:
        r6 = null;
    L16:
        th = move-exception;
        throw th;
    }

    private static boolean k(ArrayList<ProjectConfigItem> r6, File r7) {
        if (r6 != null) goto L5;
    L37:
        return true;
    L5:
        if (r6.size() <= 0) goto L37;
        if (r7 == null) goto L37;
        if (r7.exists() == false) goto L37;
        String r1 = r7.getName();
        if (r1 != null) goto L13;
        return false;
    L13:
        boolean r3 = r7.isDirectory();
        if (r3 == true) goto L16;
    L18:
        if (r3 == false) goto L20;
    L22:
        String r8 = "";
    L23:
        Iterator<ProjectConfigItem> r9 = r6.iterator();
    L25:
        if (r9.hasNext() == false) goto L36;
        ProjectConfigItem r4 = r9.next();
        if (r4 == null) goto L25;
        if (r3 == true) goto L31;
        if (r8.startsWith(r4.name) == false) goto L25;
        return true;
    L31:
        if (p1.k(r1, r4.zipMd5) == false) goto L25;
        return true;
    L36:
        return false;
    L20:
        if (r1.startsWith("webDownload__") == false) goto L22;
        r8 = r1.substring(13);
        goto L23
    L16:
        if (new File(r7, "manifest.json").exists() == true) goto L18;
        return false;
    }

    public static synchronized boolean l(ProjectConfigItem r7) {
        monitor-enter(a.class);
        File r1 = h();     // Catch: Throwable -> L28
        if (r1.exists() == true) goto L7;
    L26:
        monitor-exit(a.class);
        return false;
    L7:
        if (r1.isDirectory() == false) goto L26;
        File[] r2 = r1.listFiles();     // Catch: Throwable -> L28
        if (r2 != null) goto L11;
    L24:
        monitor-exit(a.class);
        return false;
    L11:
        if (r2.length <= 0) goto L24;
        int r3 = r2.length;     // Catch: Throwable -> L28
        int r4 = 0;
    L13:
        if (r4 >= r3) goto L24;
        File r5 = r2[r4];     // Catch: Throwable -> L28
        if (r5.exists() == false) goto L23;
        if (r5.isDirectory() == false) goto L23;
        if (f(r7, r5) == null) goto L23;
        monitor-exit(a.class);
        return true;
    L23:
        r4 = r4 + 1;
    L28:
        th = move-exception;
        throw th;
    }

    public static synchronized boolean m(String r7, File r8, File r9, String r10) {
        monitor-enter(a.class);
        HashMap<String, com.yy.hiyo.app.web.preload.webresource.a> r1 = a;     // Catch: Throwable -> L32
        if (r1 == null) goto L7;
        com.yy.hiyo.app.web.preload.webresource.a r2 = r1.get(r7);     // Catch: Throwable -> L32
    L9:
        if (r2 != null) goto L21;
        String r11 = c(r8);     // Catch: Throwable -> L32
        if (p1.E(r11) == false) goto L15;
        m.l("Web_Preload_MyFileUtil", "manifest.jsonfile not exist or empty!", new Object[0]);     // Catch: Throwable -> L32
        monitor-exit(a.class);
        return false;
    L15:
        FileList r12 = (FileList) com.yy.base.utils.json.a.k(r11, new C1050a().getType());     // Catch: Throwable -> L32
        if (r12 == null) goto L21;
        if (a != null) goto L20;
        a = new HashMap();     // Catch: Throwable -> L32
    L20:
        r2 = com.yy.hiyo.app.web.preload.webresource.a.a(r12);     // Catch: Throwable -> L32
        a.put(r7, r2);     // Catch: Throwable -> L32
    L21:
        if (r2 == null) goto L30;
        long r13 = r2.b(r10);     // Catch: Throwable -> L32
        long r14 = r9.length();     // Catch: Throwable -> L32
        if (r14 != r13) goto L25;
        boolean r3 = true;
    L26:
        if (r3 == true) goto L28;
        m.d("Web_Preload_MyFileUtil", "fileSize %d realSize %d", new Object[]{Integer.valueOf((int) r14), Integer.valueOf((int) r13)});     // Catch: Throwable -> L32
    L28:
        monitor-exit(a.class);
        return r3;
    L25:
        r3 = false;
        goto L26
    L30:
        monitor-exit(a.class);
        return false;
    L7:
        r2 = null;
    L32:
        th = move-exception;
        throw th;
    }

    public static synchronized void n(ArrayList<ProjectConfigItem> r10) {
        monitor-enter(a.class);
        File r1 = h();     // Catch: Throwable -> L27
        if (r1.exists() == true) goto L7;
    L25:
        monitor-exit(a.class);
        return;
    L7:
        if (r1.isDirectory() == false) goto L25;
        File[] r2 = r1.listFiles();     // Catch: Throwable -> L27
        if (r2 == null) goto L25;
        if (r2.length <= 0) goto L25;
        int r3 = r2.length;     // Catch: Throwable -> L27
        int r4 = 0;
    L13:
        if (r4 >= r3) goto L25;
        File r5 = r2[r4];     // Catch: Throwable -> L27
        if (r5.exists() == false) goto L24;
        if (r5.isDirectory() == false) goto L24;
        ProjectConfigItem r6 = g(r10, r5);     // Catch: Throwable -> L27
        if (r6 == null) goto L24;
        if (c.a() == false) goto L23;
        m.l("Web_PreloadFileCheck", "project has preloaded %s", new Object[]{r6.name});     // Catch: Throwable -> L27
    L23:
        r10.remove(r6);     // Catch: Throwable -> L27
    L24:
        r4 = r4 + 1;
    L27:
        th = move-exception;
        throw th;
    }

    private static void o(String r1) {
        HashMap<String, com.yy.hiyo.app.web.preload.webresource.a> r0 = a;
        if (r0 == null) goto L6;
        r0.remove(r1);
        return;
    }

    public static synchronized void p(ProjectConfigItem r9, String r10) {
        monitor-enter(a.class);
        File r1 = h();     // Catch: Throwable -> L25
        if (r1.exists() == true) goto L7;
    L23:
        monitor-exit(a.class);
        return;
    L7:
        if (r1.isDirectory() == false) goto L23;
        String r11 = "webDownload__" + r9.name + "__";     // Catch: Throwable -> L25
        File[] r2 = r1.listFiles();     // Catch: Throwable -> L25
        if (r2 == null) goto L23;
        if (r2.length <= 0) goto L23;
        int r3 = r2.length;     // Catch: Throwable -> L25
        int r4 = 0;
    L13:
        if (r4 >= r3) goto L23;
        File r5 = r2[r4];     // Catch: Throwable -> L25
        if (r5 == null) goto L22;
        String r6 = r5.getName();     // Catch: Throwable -> L25
        if (r6.startsWith(r11) == false) goto L22;
        if (p1.k(r10, r6) == true) goto L22;
        w1.C(r5);     // Catch: Throwable -> L25
        m.l("Web_PreloadFileCheck", "delete old file %s, new file:%s", new Object[]{r5.getAbsolutePath(), r10});     // Catch: Throwable -> L25
    L22:
        r4 = r4 + 1;
    L25:
        th = move-exception;
        throw th;
    }

    public static synchronized boolean q(File r6, File r7, boolean r8) {
        monitor-enter(a.class);
        if (r6 == null) goto L33;
        if (r7 == null) goto L33;
    L27:
        e = move-exception;
        w1.C(r7);     // Catch: Throwable -> L17
        m.e("Web_Preload_MyFileUtilUnzip", e);     // Catch: Throwable -> L17
        return false;
    L10:
        if (r7.exists() == false) goto L12;
        w1.C(r7);     // Catch: Throwable -> L17 IOException -> L19
    L12:
        w1.L0(r6.getAbsolutePath(), r7.getAbsolutePath(), "");     // Catch: Throwable -> L17 IOException -> L19
        if (r8 == false) goto L15;
        w1.C(r6);     // Catch: Throwable -> L17 IOException -> L19
    L15:
        monitor-exit(a.class);
        return true;
    L20:
        if (r7.exists() == false) goto L22;
        w1.C(r7);     // Catch: Throwable -> L17 Exception -> L27
    L22:
        w1.L0(r6.getAbsolutePath(), r7.getAbsolutePath(), "");     // Catch: Throwable -> L17 Exception -> L27
        if (r8 == false) goto L26;
        w1.C(r6);     // Catch: Throwable -> L17 Exception -> L27
    L26:
        return true;
    L17:
        th = move-exception;
        throw th;
    L33:
        monitor-exit(a.class);
        return false;
    }
}
