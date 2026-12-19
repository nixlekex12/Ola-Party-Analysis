package com.tencent.component.utils;

import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static final f a = null;
    public static final f b = null;
    public static final e c = null;

    static class a implements f {
        a() {
        }
    }

    /* JADX INFO: renamed from: com.tencent.component.utils.b$b, reason: collision with other inner class name */
    static class C0615b implements f {
        C0615b() {
        }
    }

    static class c implements e {
        c() {
        }
    }

    static class d implements FileFilter {
        d() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File r1) {
            return r1.isFile();
        }
    }

    public interface e {
    }

    public interface f {
    }

    static {
        a = new a();
        b = new C0615b();
        c = new c();
    }

    private static boolean a(FileFilter r0, File r1) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.accept(r1) == true) goto L7;
        return false;
    }

    public static void b(File r1) {
        d(r1, false);
    }

    public static void c(File r4, FileFilter r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.exists() == true) goto L7;
        return;
    L7:
        if (r4.isFile() == true) goto L9;
        File[] r0 = r4.listFiles();
        if (r0 == null) goto L18;
        int r1 = r0.length;
        int r2 = 0;
    L15:
        if (r2 >= r1) goto L18;
        c(r0[r2], r5);
        r2 = r2 + 1;
    L18:
        if (a(r5, r4) == false) goto L24;
        r4.delete();
        return;
    L24:
        return;
    L9:
        if (a(r5, r4) == false) goto L22;
        r4.delete();
        return;
    }

    public static void d(File r0, boolean r1) {
        if (r1 == true) goto L4;
        d r2 = null;
    L5:
        c(r0, r2);
        return;
    L4:
        r2 = new d();
        goto L5
    }

    public static boolean e(File r1) {
        if (r1.exists() == false) goto L10;
        if (r1.isDirectory() == false) goto L8;
        return true;
    L8:
        b(r1);
    L10:
        return r1.mkdirs();
    }
}
