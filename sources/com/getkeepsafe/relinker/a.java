package com.getkeepsafe.relinker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes2.dex */
public class a implements b.a {

    /* JADX INFO: renamed from: com.getkeepsafe.relinker.a$a, reason: collision with other inner class name */
    private static class C0340a {
        public ZipFile a;
        public ZipEntry b;

        public C0340a(ZipFile r1, ZipEntry r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    public a() {
    }

    private void b(Closeable r1) {
        if (r1 == null) goto L8;
        r1.close();     // Catch: IOException -> L5
        return;
    L9:
        return;
    }

    private long c(InputStream r6, OutputStream r7) throws IOException {
        byte[] r0 = new byte[4096];
        long r1 = 0;
    L3:
        int r3 = r6.read(r0);
        if (r3 == (-1)) goto L5;
        r7.write(r0, 0, r3);
        r1 = r1 + ((long) r3);
        goto L3
    L5:
        r7.flush();
        return r1;
    }

    private C0340a d(Context r17, String[] r18, String r19, c r20) {
        String[] r1 = f(r17);
        int r2 = r1.length;
        char r3 = 0;
        int r4 = 0;
    L3:
        ZipFile r5 = null;
        if (r4 >= r2) goto L27;
        String r6 = r1[r4];
        int r7 = 0;
    L6:
        int r8 = r7 + 1;
        if (r7 >= 5) goto L11;
        r5 = new ZipFile(new File(r6), 1);     // Catch: IOException -> L10
    L10:
        r7 = r8;
    L11:
        if (r5 == null) goto L26;
        int r9 = 0;
    L14:
        int r10 = r9 + 1;
        if (r9 >= 5) goto L31;
        int r11 = r18.length;
        int r12 = 0;
    L17:
        if (r12 >= r11) goto L23;
        String r13 = "lib" + File.separatorChar + r18[r12] + File.separatorChar + r19;
        Object[] r14 = new Object[2];
        r14[r3] = r13;
        r14[1] = r6;
        r20.i("Looking for %s in APK %s...", r14);
        ZipEntry r15 = r5.getEntry(r13);
        if (r15 != null) goto L21;
        r12 = r12 + 1;
        r3 = 0;
        goto L17
    L21:
        return new C0340a(r5, r15);
    L23:
        r9 = r10;
        r3 = 0;
        goto L14
    L31:
        r5.close();     // Catch: IOException -> L28
    L26:
        r4 = r4 + 1;
        r3 = 0;
        goto L3
    L27:
        return null;
    }

    private String[] e(Context r8, String r9) {
        Pattern r10 = Pattern.compile("lib" + File.separatorChar + "([^\\" + File.separatorChar + "]*)" + File.separatorChar + r9);
        HashSet r0 = new HashSet();
        String[] r11 = f(r8);
        int r1 = r11.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L14;
        Enumeration<? extends ZipEntry> r4 = new ZipFile(new File(r11[r2]), 1).entries();
    L8:
        if (r4.hasMoreElements() == false) goto L12;
        Matcher r5 = r10.matcher(r4.nextElement().getName());
        if (r5.matches() == false) goto L8;
        r0.add(r5.group(1));
    L12:
        r2 = r2 + 1;
        goto L3
    L14:
        return (String[]) r0.toArray(new String[r0.size()]);
    }

    private String[] f(Context r5) {
        ApplicationInfo r6 = r5.getApplicationInfo();
        String[] r0 = r6.splitSourceDirs;
        if (r0 == null) goto L9;
        if (r0.length == 0) goto L9;
        String[] r3 = new String[r0.length + 1];
        r3[0] = r6.sourceDir;
        System.arraycopy(r0, 0, r3, 1, r0.length);
        return r3;
    L9:
        return new String[]{r6.sourceDir};
    }

    @Override // com.getkeepsafe.relinker.b.a
    @SuppressLint({"SetWorldReadable"})
    public void a(Context r11, String[] r12, String r13, File r14, c r15) {
        C0340a r0 = null;
        Closeable r1 = null;
        C0340a r2 = d(r11, r12, r13, r15);     // Catch: Throwable -> L57
        if (r2 == null) goto L74;
        int r16 = 0;
    L7:
        int r17 = r16 + 1;
        if (r16 >= 5) goto L44;
        r15.i("Found %s! Extracting...", new Object[]{r13});     // Catch: Throwable -> L51
        if (r14.exists() == true) goto L83;
        if (r14.createNewFile() == false) goto L43;
    L83:
        InputStream r18 = r2.a.getInputStream(r2.b);     // Catch: Throwable -> L34 IOException -> L38 FileNotFoundException -> L40
    L85:
        FileOutputStream r4 = new FileOutputStream(r14);     // Catch: Throwable -> L29 IOException -> L32 FileNotFoundException -> L33
        long r5 = c(r18, r4);     // Catch: Throwable -> L27 IOException -> L64 FileNotFoundException -> L65
        r4.getFD().sync();     // Catch: Throwable -> L27 IOException -> L64 FileNotFoundException -> L65
    L19:
        if (r5 == r14.length()) goto L22;
        b(r18);     // Catch: Throwable -> L51
    L21:
        b(r4);     // Catch: Throwable -> L51
        goto L43
    L22:
        b(r18);     // Catch: Throwable -> L51
        b(r4);     // Catch: Throwable -> L51
        r14.setReadable(true, false);     // Catch: Throwable -> L51
        r14.setExecutable(true, false);     // Catch: Throwable -> L51
        r14.setWritable(true);     // Catch: Throwable -> L51
        ZipFile r19 = r2.a;     // Catch: IOException -> L63
        if (r19 == null) goto L92;
        r19.close();     // Catch: IOException -> L63
        return;
    L92:
        return;
    L93:
        return;
    L27:
        th = th;
    L31:
        r1 = r18;
    L36:
        b(r1);     // Catch: Throwable -> L51
        b(r4);     // Catch: Throwable -> L51
        throw th;     // Catch: Throwable -> L51
    L41:
        b(r18);     // Catch: Throwable -> L51
    L39:
        b(r18);     // Catch: Throwable -> L51
        goto L21
    L33:
        r4 = null;
    L32:
        r4 = null;
    L29:
        th = th;
        r4 = null;
    L40:
        r18 = null;
        r4 = null;
    L38:
        r18 = null;
        r4 = null;
    L34:
        th = th;
        r4 = null;
    L43:
        r16 = r17;
        goto L7
    L44:
        r15.h("FATAL! Couldn't extract the library from the APK!");     // Catch: Throwable -> L51
        ZipFile r110 = r2.a;     // Catch: IOException -> L66
        if (r110 == null) goto L94;
        r110.close();     // Catch: IOException -> L66
        return;
    L94:
        return;
    L95:
        return;
    L74:
        String[] r111 = e(r11, r13);     // Catch: Throwable -> L51 Exception -> L53
    L56:
        throw new MissingLibraryException(r13, r12, r111);     // Catch: Throwable -> L51
    L53:
        e = move-exception;
        r111 = new String[]{e.toString()};     // Catch: Throwable -> L51
    L51:
        th = th;
        r0 = r2;
    L58:
        if (r0 != null) goto L68;
    L62:
        throw th;
    L68:
        ZipFile r112 = r0.a;     // Catch: IOException -> L67
        if (r112 == null) goto L62;
        r112.close();     // Catch: IOException -> L67
    L57:
        th = th;
        goto L58
    }
}
