package com.bykv.vk.openvk.preload.geckox.a;

import com.bykv.vk.openvk.preload.geckox.utils.e;
import com.bykv.vk.openvk.preload.geckox.utils.i;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    private static List<File> a(File[] r14) {
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        int r2 = r14.length;
        File r6 = null;
        long r8 = -1;
        int r7 = 0;
    L4:
        if (r7 >= r2) goto L23;
        File r11 = r14[r7];
        String r12 = r11.getName();
        if (r12.endsWith("--updating") == false) goto L9;
        r0.add(r11);
    L22:
        r7 = r7 + 1;
        goto L4
    L9:
        if (r12.endsWith("--pending-delete") == false) goto L43;
    L21:
        a(r11);
        goto L22
    L43:
        long r13 = Long.parseLong(r12);     // Catch: Exception -> L38
        if (r13 <= r8) goto L19;
        if (r6 != null) goto L39;
    L18:
        r6 = r11;
        r8 = r13;
        goto L22
    L39:
        r1.add(r6);     // Catch: Exception -> L17
    L17:
        r8 = r13;
        goto L21
    L19:
        r1.add(r11);     // Catch: Exception -> L38
    L23:
        Iterator r15 = r0.iterator();
    L25:
        if (r15.hasNext() == false) goto L37;
        File r3 = (File) r15.next();
        String r4 = r3.getName();
        int r9 = r4.indexOf("--updating");
        if (r9 == (-1)) goto L28;
        long r10 = Long.parseLong(r4.substring(0, r9));     // Catch: NumberFormatException -> L32
    L35:
        if (r10 > r8) goto L25;
    L32:
        e = move-exception;
        e.printStackTrace();
        r10 = -1;
    L28:
        a(r3);
        goto L25
    L37:
        return r1;
    }

    private static void a(final File r2) {
        e.a().execute(new AnonymousClass3(r2));
    }

    public static void a(final String r2) {
        i.a().execute(new AnonymousClass1(r2));
    }

    public static boolean b(String r4) {
        StringBuilder r0 = new StringBuilder();     // Catch: Throwable -> L14
        r0.append(r4);     // Catch: Throwable -> L14
        String r1 = File.separator;     // Catch: Throwable -> L14
        r0.append(r1);     // Catch: Throwable -> L14
        r0.append("update.lock");     // Catch: Throwable -> L14
        com.bykv.vk.openvk.preload.geckox.g.a r2 = com.bykv.vk.openvk.preload.geckox.g.a.a(r0.toString());     // Catch: Throwable -> L14
        if (r2 != null) goto L17;
        return true;
    L17:
        com.bykv.vk.openvk.preload.geckox.g.b r3 = com.bykv.vk.openvk.preload.geckox.g.b.a(r4 + r1 + "select.lock");     // Catch: Throwable -> L11
        com.bykv.vk.openvk.preload.geckox.utils.c.c(new File(r4));     // Catch: Throwable -> L16
    L8:
        r3.a();     // Catch: Throwable -> L11
        r2.a();     // Catch: Throwable -> L14
        return true;
    L11:
        th = move-exception;
        r2.a();     // Catch: Throwable -> L14
        throw th;     // Catch: Throwable -> L14
    L14:
        return false;
    }

    static /* synthetic */ void c(String r4) throws Exception {
        StringBuilder r0 = new StringBuilder();
        r0.append(r4);
        String r1 = File.separator;
        r0.append(r1);
        r0.append("update.lock");
        com.bykv.vk.openvk.preload.geckox.g.a r2 = com.bykv.vk.openvk.preload.geckox.g.a.a(r0.toString());
        if (r2 != null) goto L38;
        return;
    L38:
        com.bykv.vk.openvk.preload.geckox.g.b r3 = com.bykv.vk.openvk.preload.geckox.g.b.a(r4 + r1 + "select.lock");     // Catch: Throwable -> L32
        File[] r5 = new File(r4).listFiles(new AnonymousClass2());     // Catch: Throwable -> L29
        if (r5 != null) goto L8;
    L13:
        List<File> r6 = null;
    L14:
        if (r6 != null) goto L16;
    L26:
        r3.a();     // Catch: Throwable -> L32
        r2.a();
        return;
    L16:
        if (r6.isEmpty() == true) goto L26;
        Iterator<File> r7 = r6.iterator();     // Catch: Throwable -> L29
    L19:
        if (r7.hasNext() == false) goto L23;
        com.bykv.vk.openvk.preload.geckox.g.c.c(r7.next().getAbsolutePath() + File.separator + "using.lock");     // Catch: Throwable -> L29
        goto L19
    L23:
        r3.a();     // Catch: Throwable -> L32
        r2.a();
        return;
    L8:
        if (r5.length == 0) goto L13;
        if (r5.length == 1) goto L13;
        r6 = a(r5);     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        r3.a();     // Catch: Throwable -> L32
        throw th;     // Catch: Throwable -> L32
    L32:
        th = move-exception;
        r2.a();
        throw th;
    }
}
