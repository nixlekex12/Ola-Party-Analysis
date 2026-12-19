package com.applovin.impl.sdk;

import android.content.Context;
import android.net.Uri;
import com.applovin.impl.aa;
import com.applovin.impl.kn;
import com.applovin.impl.oj;
import com.applovin.impl.s2;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sm;
import com.applovin.impl.zp;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public class p {
    private final String a;
    private final k b;
    private final t c;
    private final Object d;
    private final Set e;

    p(k r2) {
        this.a = "FileManager";
        this.d = new Object();
        this.e = new HashSet();
        this.b = r2;
        this.c = r2.L();
    }

    private long a() {
        long r0 = ((Long) this.b.a(oj.V0)).longValue();
        if (r0 < 0) goto L5;
        return r0;
    L5:
        return -1;
    }

    private long a(long r3) {
        return r3 / 1048576;
    }

    private long a(Context r13) {
        long r0 = a();
        if (r0 == (-1)) goto L5;
        boolean r2 = true;
    L6:
        long r3 = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        List r5 = this.b.c(oj.a1);
        Iterator r14 = c(r13).iterator();
        long r6 = 0;
    L8:
        if (r14.hasNext() == false) goto L24;
        File r8 = (File) r14.next();
        if (r2 == false) goto L23;
        if (r5.contains(r8.getName()) == true) goto L23;
        if (b(r8) == true) goto L23;
        if ((r3 - TimeUnit.MILLISECONDS.toSeconds(r8.lastModified())) <= r0) goto L23;
        if (t.a() == false) goto L21;
        this.c.a("FileManager", "File " + r8.getName() + " has expired, removing...");
    L21:
        if (f(r8) == false) goto L23;
        this.b.F().c(aa.j);
    L23:
        r6 = r6 + r8.length();
        goto L8
    L24:
        return r6;
    L5:
        r2 = false;
        goto L6
    }

    private File a(String r9, boolean r10, Context r11) {
        if (StringUtils.isValidString(r9) == true) goto L9;
        if (t.a() == false) goto L7;
        this.c.a("FileManager", "Nothing to look up, skipping...");
    L7:
        return null;
    L9:
        if (t.a() == false) goto L12;
        this.c.a("FileManager", "Looking up cached resource: " + r9);
    L12:
        if (r9.contains(RemoteMessageConst.Notification.ICON) == false) goto L14;
        String r0 = r9.replace("/", "_").replace(".", "_");
    L15:
        File r12 = d(r11);
        File r3 = new File(r12, r0);
        if (zp.a(oj.i1, this.b) == true) goto L18;
    L26:
        if (r10 == true) goto L36;
    L35:
        return r3;
    L36:
        r12.mkdirs();     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        if (t.a() == false) goto L33;
        this.c.a("FileManager", "Unable to make cache directory at " + r12, th);
    L33:
        this.b.B().a("FileManager", "createCacheDir", th);
        return null;
    L18:
        if (r3.length() != 0) goto L20;
        boolean r1 = true;
    L21:
        boolean r13 = r9.equals(".nomedia");
        if (r3.exists() == false) goto L26;
        if (r1 == false) goto L26;
        if (r13 == true) goto L26;
        this.b.B().a(o.b.j, "removeEmptyCachedResource", CollectionUtils.hashMap("path", r3.getAbsolutePath()));
        f(r3);
        goto L26
    L20:
        r1 = false;
        goto L21
    L14:
        r0 = r9;
        goto L15
    }

    private void a(long r7, Context r9) {
        long r0 = ((Integer) this.b.a(oj.W0)).intValue();
        if (r0 == (-1)) goto L5;
        long r8 = a(r7);
        boolean r10 = t.a();
        if (r8 <= r0) goto L17;
        if (r10 == false) goto L12;
        this.c.a("FileManager", "Cache has exceeded maximum size; dropping...");
    L12:
        Iterator r11 = c(r9).iterator();
    L14:
        if (r11.hasNext() == false) goto L16;
        f((File) r11.next());
        goto L14
    L16:
        this.b.F().c(aa.k);
        return;
    L17:
        if (r10 == false) goto L23;
        t r12 = this.c;
        String r13 = "Cache is present but under size limit; not dropping...";
    L7:
        r12.a("FileManager", r13);
        return;
    L23:
        return;
    L5:
        if (t.a() == false) goto L19;
        r12 = this.c;
        r13 = "Cache has no maximum size set; skipping drop...";
        goto L7
    }

    private /* synthetic */ void a(com.applovin.impl.sdk.ad.b r3, Context r4) {
        ArrayList r0 = new ArrayList(r3.i());
        r0.add(r3.s0());
        Iterator r5 = r0.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        f(a(((Uri) r5.next()).getLastPathSegment(), r4));
        goto L4
    }

    public static /* synthetic */ void a(p r0, com.applovin.impl.sdk.ad.b r1, Context r2) {
        r0.a(r1, r2);
    }

    private boolean a(File r4, String r5, List r6, boolean r7, s2 r8) {
        if (a(r4) == false) goto L12;
        if (t.a() == false) goto L7;
        this.c.a("FileManager", "File exists for " + r5);
    L7:
        if (r8 == null) goto L42;
        r8.a(r4.length());
        return true;
    L42:
        return true;
    L12:
        if (((Boolean) this.b.a(oj.M)).booleanValue() == true) goto L37;
        InputStream r0 = null;
        r0 = a(r5, r6, r7, r8);     // Catch: Throwable -> L32
        boolean r9 = a(r0, r4);     // Catch: Throwable -> L32
        zp.a(r0, this.b);
        return r9;
    L32:
        th = move-exception;
        zp.a(r0, this.b);
        throw th;
    L37:
        InputStream r10 = a(r5, r6, r7, r8);     // Catch: Throwable -> L25
        boolean r11 = a(r10, r4);     // Catch: Throwable -> L18
        if (r10 == null) goto L17;
        r10.close();     // Catch: Throwable -> L25
    L17:
        return r11;
    L18:
        th = move-exception;
        if (r10 != null) goto L35;
    L24:
        throw th;     // Catch: Throwable -> L25
    L35:
        r10.close();     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        this.c.a("FileManager", th);
        this.b.B().a("FileManager", "loadAndCacheResource", th);
        return false;
    }

    private /* synthetic */ void b(com.applovin.impl.sdk.ad.b r1, Context r2) {
        f(a(r1.s0().getLastPathSegment(), r2));
    }

    public static /* synthetic */ void b(p r0, com.applovin.impl.sdk.ad.b r1, Context r2) {
        r0.b(r1, r2);
    }

    private boolean b(File r3) {
        String r4 = r3.getAbsolutePath();
        Object r0 = this.d;
        monitor-enter(r0);
        boolean r5 = this.e.contains(r4);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    private List c(Context r2) {
        File r3 = d(r2);
        if (r3.isDirectory() == false) goto L9;
        File[] r4 = r3.listFiles();
        if (r4 == null) goto L9;
        return Arrays.asList(r4);
    L9:
        return Collections.emptyList();
    }

    private void c(File r7) {
        String r8 = r7.getAbsolutePath();
        Object r0 = this.d;
        monitor-enter(r0);
        boolean r1 = this.e.add(r8);     // Catch: Throwable -> L16
    L5:
        if (r1 == true) goto L14;
        this.d.wait();     // Catch: InterruptedException -> L8 Throwable -> L16
        r1 = this.e.add(r8);     // Catch: InterruptedException -> L8 Throwable -> L16
    L8:
        e = move-exception;
        if (t.a() == false) goto L13;
        this.c.a("FileManager", "Lock '" + r8 + "' interrupted", e);     // Catch: Throwable -> L16
    L13:
        throw new RuntimeException(e);     // Catch: Throwable -> L16
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }

    private File d(Context r3) {
        return new File(r3.getFilesDir(), "al");
    }

    private boolean d(File r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        String r1 = r5.getAbsolutePath();
        Object r2 = this.d;
        monitor-enter(r2);
    L14:
        th = move-exception;
        throw th;
    L8:
        if (this.e.contains(r1) == false) goto L11;
        monitor-exit(r2);     // Catch: Throwable -> L14
        return false;
    L11:
        c(r5);     // Catch: Throwable -> L14
        monitor-exit(r2);     // Catch: Throwable -> L14
        return true;
    }

    private boolean f(File r7) {
        if (t.a() == false) goto L20;
        this.c.a("FileManager", "Removing file " + r7.getName() + " from filesystem...");
    L20:
        c(r7);     // Catch: Throwable -> L10
        boolean r1 = r7.delete();     // Catch: Throwable -> L10
        if (r1 == true) goto L8;
        this.b.B().a(o.b.j, "removeFile", CollectionUtils.hashMap("path", r7.getAbsolutePath()));     // Catch: Throwable -> L10
    L8:
        g(r7);
        return r1;
    L10:
        th = move-exception;
    L17:
        th = move-exception;
        g(r7);
        throw th;
    L12:
        if (t.a() == false) goto L14;
        this.c.a("FileManager", "Failed to remove file " + r7.getName() + " from filesystem!", th);     // Catch: Throwable -> L17
    L14:
        this.b.B().a("FileManager", "removeFile", th);     // Catch: Throwable -> L17
        g(r7);
        return false;
    }

    private void g(File r5) {
        String r6 = r5.getAbsolutePath();
        Object r0 = this.d;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.e.remove(r6) == true) goto L7;
        HashMap<String, String> r7 = CollectionUtils.hashMap("path", r6);     // Catch: Throwable -> L10
        this.b.B().a(o.b.j, "unlockFile", r7);     // Catch: Throwable -> L10
    L7:
        this.d.notifyAll();     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
    }

    public File a(String r2, Context r3) {
        return a(r2, true, r3);
    }

    public InputStream a(String r7, List r8, boolean r9, s2 r10) {
        if (r9 == false) goto L11;
        if (zp.a(r7, r8) == true) goto L11;
        if (t.a() == false) goto L9;
        this.c.a("FileManager", "Domain is not whitelisted, skipping precache for url: " + r7);
    L9:
        return null;
    L11:
        if (((Boolean) this.b.a(oj.d3)).booleanValue() == false) goto L19;
        if (r7.contains("https://") == true) goto L19;
        if (t.a() == false) goto L17;
        this.c.k("FileManager", "Plaintext HTTP operation requested; upgrading to HTTPS due to universal SSL setting...");
    L17:
        r7 = r7.replace("http://", "https://");
    L19:
        if (t.a() == false) goto L58;
        this.c.a("FileManager", "Loading " + r7 + "...");
    L58:
        HttpURLConnection r11 = (HttpURLConnection) new URL(r7).openConnection();     // Catch: Throwable -> L41
        r11.setConnectTimeout(((Integer) this.b.a(oj.b3)).intValue());     // Catch: Throwable -> L39
        r11.setReadTimeout(((Integer) this.b.a(oj.c3)).intValue());     // Catch: Throwable -> L39
        r11.setDefaultUseCaches(true);     // Catch: Throwable -> L39
        r11.setUseCaches(true);     // Catch: Throwable -> L39
        r11.setAllowUserInteraction(false);     // Catch: Throwable -> L39
        r11.setInstanceFollowRedirects(true);     // Catch: Throwable -> L39
        int r12 = r11.getResponseCode();     // Catch: Throwable -> L39
        r10.a(r12);     // Catch: Throwable -> L39
        this.b.B().a("loadResource", r7, r12);     // Catch: Throwable -> L39
        if (r12 < 200) goto L36;
        if (r12 >= 300) goto L36;
        if (t.a() == false) goto L30;
        this.c.a("FileManager", "Opened stream to resource " + r7);     // Catch: Throwable -> L39
    L30:
        InputStream r13 = r11.getInputStream();     // Catch: Throwable -> L39
        if (((Boolean) this.b.a(oj.A3)).booleanValue() == false) goto L34;
        zp.a(r11, this.b);
    L34:
        return r13;
    L36:
        if (((Boolean) this.b.a(oj.A3)).booleanValue() == false) goto L38;
        zp.a(r11, this.b);
    L38:
        return null;
    L39:
        th = th;
    L60:
    L51:
        th = move-exception;
        if (((Boolean) this.b.a(oj.A3)).booleanValue() == false) goto L55;
        zp.a(r11, this.b);
    L55:
        throw th;
    L44:
        if (t.a() == false) goto L46;
        this.c.a("FileManager", "Error loading " + r7, th);     // Catch: Throwable -> L51
    L46:
        this.b.B().a("FileManager", "loadResource", th, CollectionUtils.hashMap(RemoteMessageConst.Notification.URL, r7));     // Catch: Throwable -> L51
        r10.a(th);     // Catch: Throwable -> L51
        if (((Boolean) this.b.a(oj.A3)).booleanValue() == false) goto L50;
        zp.a(r11, this.b);
    L50:
        return null;
    L41:
        th = th;
        r11 = null;
        goto L60
    }

    public String a(Context r9, String r10, String r11, List r12, boolean r13, s2 r14) {
        return a(r9, r10, r11, r12, r13, false, r14);
    }

    public String a(Context r12, String r13, String r14, List r15, boolean r16, boolean r17, s2 r18) {
        if (StringUtils.isValidString(r13) == false) goto L5;
        String r9 = zp.a(Uri.parse(r13), r14, this.b);
        File r10 = a(r9, r12);
        if (a(r10, r13, r15, r16, r18) == true) goto L12;
        return null;
    L12:
        if (t.a() == false) goto L14;
        this.c.a("FileManager", "Caching succeeded for file " + r9);
    L14:
        if (r17 == true) goto L16;
        return r9;
    L16:
        return Uri.fromFile(r10).toString();
    L5:
        if (t.a() == false) goto L7;
        this.c.a("FileManager", "Nothing to cache, skipping...");
    L7:
        this.b.B().a(o.b.j, "cacheResource");
        return null;
    }

    public String a(InputStream r10) {
        if (((Boolean) this.b.a(oj.M)).booleanValue() == true) goto L35;
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        byte[] r7 = new byte[Segment.SIZE];
    L23:
        int r8 = r10.read(r7, 0, Segment.SIZE);
        if (r8 < 0) goto L30;
        r0.write(r7, 0, r8);     // Catch: Throwable -> L27
    L27:
        th = th;
        zp.a(r0, this.b);
    L20:
        this.b.B().a("FileManager", "readInputStreamAsString", th);
        return null;
    L30:
        return r0.toString("UTF-8");
    L35:
        ByteArrayOutputStream r1 = new ByteArrayOutputStream();     // Catch: Throwable -> L18
        byte[] r9 = new byte[Segment.SIZE];     // Catch: Throwable -> L12
    L6:
        int r11 = r10.read(r9, 0, Segment.SIZE);     // Catch: Throwable -> L12
        if (r11 < 0) goto L9;
        r1.write(r9, 0, r11);     // Catch: Throwable -> L12
        goto L6
    L9:
        String r12 = r1.toString("UTF-8");     // Catch: Throwable -> L12
        r1.close();     // Catch: Throwable -> L18
        return r12;
    L12:
        th = move-exception;
        r1.close();     // Catch: Throwable -> L15
    L17:
        throw th;     // Catch: Throwable -> L18
    L15:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L18
    L18:
        th = th;
        this.c.a("FileManager", th);
        goto L20
    }

    public void a(File r6, String r7) {
        if (t.a() == false) goto L15;
        this.c.a("FileManager", "Removing file " + r6.getName() + " for source " + r7 + ".");
    L15:
    L9:
        th = move-exception;
        if (t.a() == false) goto L13;
        this.c.a("FileManager", "Failed to remove file " + r6.getName() + " from filesystem after failed operation.", th);
    L13:
        this.b.B().a("FileManager", r7, th);
        return;
    L6:
        if (r6.delete() == true) goto L17;
        this.b.B().a(o.b.j, r7, CollectionUtils.hashMap("path", r6.getAbsolutePath()));     // Catch: Throwable -> L9
        return;
    }

    public boolean a(File r4) {
        boolean r1 = true;
        if (zp.a(oj.l1, this.b) == false) goto L14;
        if (r4 != null) goto L6;
        return false;
    L6:
        zp.a();
        c(r4);
        if (r4.exists() == true) goto L9;
    L11:
        r1 = false;
    L12:
        g(r4);
        return r1;
    L9:
        if (r4.isDirectory() == true) goto L11;
    L14:
        if (r4 != null) goto L16;
    L20:
        return false;
    L16:
        if (r4.exists() == false) goto L20;
        if (r4.isDirectory() == true) goto L20;
        return true;
    }

    public boolean a(File r7, String r8, List r9, s2 r10) {
        return a(r7, r8, r9, true, r10);
    }

    public boolean a(InputStream r6, File r7) {
        if (r7 != null) goto L6;
        return false;
    L6:
        if (t.a() == false) goto L9;
        this.c.a("FileManager", "Caching " + r7.getAbsolutePath() + "...");
    L9:
        if (a(r6, r7, false) == true) goto L15;
        if (t.a() == false) goto L13;
        this.c.b("FileManager", "Unable to cache " + r7.getAbsolutePath());
    L13:
        return false;
    L15:
        if (t.a() == false) goto L19;
        this.c.a("FileManager", "Caching completed for " + r7);
        return true;
    L19:
        return true;
    }

    public boolean a(InputStream r17, File r18, boolean r19) {
        if (t.a() == false) goto L5;
        this.c.a("FileManager", "Writing resource to filesystem: " + r18.getName());
    L5:
        boolean r15 = true;
        if (((Boolean) this.b.a(oj.M)).booleanValue() == false) goto L75;
        c(r18);
        if (zp.a(oj.m1, this.b) == false) goto L151;
        if (r19 == true) goto L151;
        if (r18.exists() == false) goto L151;
        if (t.a() == false) goto L15;
        this.c.a("FileManager", "Overwrite not allowed for local resource: " + r18.getName() + " - aborting write.");
    L15:
        this.b.B().a(o.b.j, "cacheResourceOverwriteAttempted", CollectionUtils.hashMap("path", r18.getAbsolutePath()));
        return true;
    L151:
        FileOutputStream r3 = new FileOutputStream(r18);     // Catch: Throwable -> L53
        int r9 = Segment.SIZE;
        byte[] r10 = new byte[Segment.SIZE];     // Catch: Throwable -> L43
    L20:
        int r12 = r17.read(r10, 0, r9);     // Catch: Throwable -> L43
        if (r12 < 0) goto L40;
        r3.write(r10, 0, r12);     // Catch: Throwable -> L24
        r9 = Segment.SIZE;
        goto L20
    L24:
        th = move-exception;
        if (t.a() == false) goto L155;
        this.c.a("FileManager", "Failed to write next buffer to file", th);     // Catch: Throwable -> L43
    L155:
        this.b.B().a("FileManager", "writeResourceStream", th);     // Catch: Throwable -> L38
        r3.close();     // Catch: Throwable -> L36
        if (zp.a(oj.f1, this.b) == false) goto L34;
        a(r18, "removeFileAfterCacheFail");
    L34:
        g(r18);
        return false;
    L36:
        th = th;
        boolean r5 = true;
    L136:
    L67:
        th = th;
        r15 = r5;
    L69:
        if (r15 == true) goto L71;
    L73:
        g(r18);
        throw th;
    L71:
        if (zp.a(oj.f1, this.b) == false) goto L73;
        a(r18, "removeFileAfterCacheFail");
        goto L73
    L56:
        if (t.a() == false) goto L58;
        this.c.a("FileManager", "Unknown failure to write file.", th);     // Catch: Throwable -> L67
    L58:
        this.c.a("FileManager", th);     // Catch: Throwable -> L67
        this.b.B().a("FileManager", "writeResource", th);     // Catch: Throwable -> L65
        if (zp.a(oj.f1, this.b) == false) goto L63;
        a(r18, "removeFileAfterCacheFail");
    L63:
        g(r18);
        return false;
    L65:
        th = th;
    L38:
        th = move-exception;
        Throwable r6 = th;
        r5 = true;
    L140:
        r3.close();     // Catch: Throwable -> L47
    L165:
        throw r6;     // Catch: Throwable -> L51
    L47:
        th = move-exception;
        r6.addSuppressed(th);     // Catch: Throwable -> L51
        throw r6;     // Catch: Throwable -> L51
    L51:
        th = th;
        goto L136
    L40:
        r3.close();     // Catch: Throwable -> L53
        g(r18);
        return true;
    L43:
        th = move-exception;
        r6 = th;
        r5 = false;
    L53:
        th = th;
        r5 = false;
        goto L136
    L75:
        FileOutputStream r4 = null;
        c(r18);     // Catch: Throwable -> L112
        if (zp.a(oj.m1, this.b) == false) goto L87;
        if (r19 == true) goto L87;
        if (r18.exists() == false) goto L87;
        if (t.a() == false) goto L84;
        this.c.a("FileManager", "Overwrite not allowed for local resource: " + r18.getName() + " - aborting write.");     // Catch: Throwable -> L112
    L84:
        this.b.B().a(o.b.j, "cacheResourceOverwriteAttempted", CollectionUtils.hashMap("path", r18.getAbsolutePath()));     // Catch: Throwable -> L112
        zp.a(null, this.b);
        g(r18);
        return true;
    L87:
        FileOutputStream r11 = new FileOutputStream(r18);     // Catch: Throwable -> L112
        byte[] r13 = new byte[Segment.SIZE];     // Catch: Throwable -> L109
    L90:
        int r14 = r17.read(r13, 0, Segment.SIZE);     // Catch: Throwable -> L109
        if (r14 < 0) goto L107;
        r11.write(r13, 0, r14);     // Catch: Throwable -> L94
    L94:
        th = move-exception;
        if (t.a() == false) goto L144;
        this.c.a("FileManager", "Failed to write next buffer to file", th);     // Catch: Throwable -> L109
    L144:
        this.b.B().a("FileManager", "writeResourceStream", th);     // Catch: Throwable -> L105
        zp.a(r11, this.b);
        if (zp.a(oj.f1, this.b) == false) goto L103;
        a(r18, "removeFileAfterCacheFail");
    L103:
        g(r18);
        return false;
    L105:
        th = th;
        boolean r16 = true;
    L111:
        r4 = r11;
    L148:
    L125:
        th = th;
        boolean r110 = r16;
    L127:
        zp.a(r4, this.b);
        if (r110 == true) goto L130;
    L132:
        g(r18);
        throw th;
    L130:
        if (zp.a(oj.f1, this.b) == false) goto L132;
        a(r18, "removeFileAfterCacheFail");
        goto L132
    L115:
        if (t.a() == false) goto L146;
        this.c.a("FileManager", "Unknown failure to write file.", th);     // Catch: Throwable -> L125
    L146:
        this.b.B().a("FileManager", "writeResource", th);     // Catch: Throwable -> L123
        zp.a(r4, this.b);
        if (zp.a(oj.f1, this.b) == false) goto L121;
        a(r18, "removeFileAfterCacheFail");
    L121:
        g(r18);
        return false;
    L123:
        th = th;
        r110 = true;
        goto L127
    L107:
        zp.a(r11, this.b);
        g(r18);
        return true;
    L109:
        th = th;
        r16 = false;
    L112:
        th = th;
        r16 = false;
        goto L148
    }

    public void b(Context r4) {
        if (this.b.A0() == true) goto L5;
        return;
    L5:
        if (t.a() == false) goto L7;
        this.c.a("FileManager", "Compacting cache...");
    L7:
        a(a(r4), r4);
    }

    public boolean b(String r2, Context r3) {
        return a(a(r2, false, r3));
    }

    public void c(final com.applovin.impl.sdk.ad.b r5, final Context r6) {
        this.b.l0().a(new kn(this.b, false, "removeCachedResourcesForAd", new t1(this, r5, r6)), sm.b.b);
    }

    public boolean c(String r2, Context r3) {
        boolean r0 = false;
        File r4 = a(r2, false, r3);
        if (d(r4) == true) goto L6;
        return false;
    L6:
        if (r4.exists() == true) goto L8;
    L10:
        g(r4);
        return r0;
    L8:
        if (r4.isDirectory() == true) goto L10;
        r0 = true;
        goto L10
    }

    public void d(final com.applovin.impl.sdk.ad.b r5, final Context r6) {
        this.b.l0().a(new kn(this.b, false, "removeCachedVideoResourceForAd", new s1(this, r5, r6)), sm.b.b);
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, java.io.Closeable] */
    public String e(File r14) {
        if (r14 != null) goto L6;
        return null;
    L6:
        if (t.a() == false) goto L8;
        this.c.a("FileManager", "Reading resource from filesystem: " + r14.getName());
    L8:
        ?? r1 = ((Boolean) this.b.a(oj.M)).booleanValue();
        boolean r9 = false;
        boolean r10 = true;
        if (r1 == 0) goto L133;
        FileInputStream r2 = new FileInputStream(r14);     // Catch: Throwable -> L27 IOException -> L38 FileNotFoundException -> L51
        c(r14);     // Catch: Throwable -> L21
        String r12 = a(r2);     // Catch: Throwable -> L21
        if (r12 != null) goto L14;
        r9 = true;
    L14:
        r2.close();     // Catch: Throwable -> L27 IOException -> L38 FileNotFoundException -> L51
        if (r9 == true) goto L17;
    L19:
        g(r14);
        return r12;
    L17:
        if (((Boolean) this.b.a(oj.g1)).booleanValue() == false) goto L19;
        a(r14, "removeFileAfterReadFail");
    L21:
        th = move-exception;
        r2.close();     // Catch: Throwable -> L24
    L26:
        throw th;     // Catch: Throwable -> L27 IOException -> L38 FileNotFoundException -> L51
    L24:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L27 IOException -> L38 FileNotFoundException -> L51
    L27:
        th = move-exception;
        if (t.a() == false) goto L31;
        this.c.a("FileManager", "Unknown failure to read file.", th);     // Catch: Throwable -> L62
    L31:
        this.c.a("FileManager", th);     // Catch: Throwable -> L62
        this.b.B().a("FileManager", "readFile", th);     // Catch: Throwable -> L49
        if (((Boolean) this.b.a(oj.g1)).booleanValue() == false) goto L36;
        a(r14, "removeFileAfterReadFail");
    L36:
        g(r14);
        return null;
    L51:
        e = move-exception;
        if (t.a() == false) goto L55;
        this.c.d("FileManager", "File not found. " + e);     // Catch: Throwable -> L62
    L55:
        this.c.a("FileManager", e);     // Catch: Throwable -> L62
        this.b.B().a("FileManager", "readFileNotFound", e);     // Catch: Throwable -> L62
        if (0 != 0) goto L58;
    L60:
        g(r14);
        return null;
    L58:
        if (((Boolean) this.b.a(oj.g1)).booleanValue() == false) goto L60;
        a(r14, "removeFileAfterReadFail");
    L38:
        e = move-exception;
        if (t.a() == false) goto L42;
        this.c.a("FileManager", "Failed to read file: " + r14.getName() + e);     // Catch: Throwable -> L62
    L42:
        this.c.a("FileManager", e);     // Catch: Throwable -> L62
        this.b.B().a("FileManager", "readFileIO", e);     // Catch: Throwable -> L49
        if (((Boolean) this.b.a(oj.g1)).booleanValue() == false) goto L47;
        a(r14, "removeFileAfterReadFail");
    L47:
        g(r14);
        return null;
    L133:
        c(r14);     // Catch: Throwable -> L87 IOException -> L98 FileNotFoundException -> L111
        InputStream r3 = new FileInputStream(r14);     // Catch: Throwable -> L87 IOException -> L98 FileNotFoundException -> L111
    L135:
        String r0 = a(r3);     // Catch: Throwable -> L81 IOException -> L83 FileNotFoundException -> L85
        if (r0 != null) goto L74;
        r9 = true;
    L74:
        zp.a(r3, this.b);
        if (r9 == true) goto L77;
    L79:
        g(r14);
        return r0;
    L77:
        if (((Boolean) this.b.a(oj.g1)).booleanValue() == false) goto L79;
        a(r14, "removeFileAfterReadFail");
        goto L79
    L85:
        FileNotFoundException e = e;
    L114:
        if (t.a() == false) goto L116;
        this.c.d("FileManager", "File not found. " + e);     // Catch: Throwable -> L119
    L116:
        this.b.B().a("FileManager", "readFileNotFound", e);     // Catch: Throwable -> L119
        zp.a(r3, this.b);
        g(r14);
        return null;
    L83:
        IOException e2 = e;
    L101:
        if (t.a() == false) goto L103;
        this.c.a("FileManager", "Failed to read file: " + r14.getName() + e2);     // Catch: Throwable -> L119
    L103:
        this.b.B().a("FileManager", "readFileIO", e2);     // Catch: Throwable -> L109
        zp.a(r3, this.b);
        if (((Boolean) this.b.a(oj.g1)).booleanValue() == false) goto L107;
        a(r14, "removeFileAfterReadFail");
    L107:
        g(r14);
        return null;
    L81:
        Throwable th = th;
    L90:
        if (t.a() == false) goto L92;
        this.c.a("FileManager", "Unknown failure to read file.", th);     // Catch: Throwable -> L119
    L92:
        this.b.B().a("FileManager", "readFile", th);     // Catch: Throwable -> L109
        zp.a(r3, this.b);
        if (((Boolean) this.b.a(oj.g1)).booleanValue() == false) goto L96;
        a(r14, "removeFileAfterReadFail");
    L96:
        g(r14);
        return null;
    L111:
        e = move-exception;
        e = e;
        r3 = null;
    L98:
        e = move-exception;
        e2 = e;
        r3 = null;
    L87:
        th = move-exception;
        th = th;
        r3 = null;
    L109:
        th = th;
        r9 = true;
    L120:
        zp.a(r1, this.b);
        if (r9 == true) goto L123;
    L125:
        g(r14);
        throw th;
    L123:
        if (((Boolean) this.b.a(oj.g1)).booleanValue() == false) goto L125;
        a(r14, "removeFileAfterReadFail");
    L49:
        th = th;
    L64:
        if (r10 == true) goto L66;
    L68:
        g(r14);
        throw th;
    L66:
        if (((Boolean) this.b.a(oj.g1)).booleanValue() == false) goto L68;
        a(r14, "removeFileAfterReadFail");
    L119:
        th = th;
    L62:
        th = th;
        r10 = false;
        goto L64
    }

    public void e(Context r6) {
        a(".nomedia", r6);     // Catch: IOException -> L16
        File r3 = new File(d(r6), ".nomedia");     // Catch: IOException -> L16
        if (a(r3) == false) goto L6;
        return;
    L6:
        if (t.a() == false) goto L9;
        this.c.a("FileManager", "Creating .nomedia file at " + r3.getAbsolutePath());     // Catch: IOException -> L16
    L9:
        if (r3.createNewFile() == false) goto L12;
        return;
    L12:
        if (t.a() == false) goto L14;
        this.c.b("FileManager", "Failed to create .nomedia file");     // Catch: IOException -> L16
    L14:
        this.b.B().a(o.b.j, "createNoMediaFile");     // Catch: IOException -> L16
        return;
    L16:
        e = move-exception;
        if (t.a() == false) goto L24;
        this.c.a("FileManager", "Failed to create .nomedia file", e);
        return;
    }
}
