package com.xiaomi.push;

import android.content.Context;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.xiaomi.channel.commonutils.logger.LoggerInterface;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ar implements LoggerInterface {
    private static volatile ar a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static String f102a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final SimpleDateFormat f103a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static List<Pair<String, Throwable>> f104a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f105a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Handler f106a;
    private String b;
    private String c;

    static {
        f103a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aaa");
        f102a = "/MiPushLog";
        f104a = Collections.synchronizedList(new ArrayList());
    }

    private ar(Context r4) {
        this.c = "";
        this.f105a = r4;
        if (r4.getApplicationContext() == null) goto L5;
        this.f105a = r4.getApplicationContext();
    L5:
        this.b = this.f105a.getPackageName() + "-" + Process.myPid();
        com.yy.base.taskexecutor.hook.b r5 = new com.yy.base.taskexecutor.hook.b("Log2FileHandlerThread", "\u200bcom.xiaomi.push.ar", "com.xiaomi.push.ar#<init>");
        com.yy.base.taskexecutor.hook.f.h(r5, "\u200bcom.xiaomi.push.ar").start();
        this.f106a = new Handler(r5.getLooper());
    }

    public static ar a(Context r2) {
        if (a != null) goto L15;
        monitor-enter(ar.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L9;
        a = new ar(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(ar.class);     // Catch: Throwable -> L11
    L15:
        return a;
    }

    static /* synthetic */ String a(ar r0) {
        return r0.b;
    }

    static /* synthetic */ SimpleDateFormat a() {
        return f103a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static /* synthetic */ List m274a() {
        return f104a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private void m275a() {
        BufferedWriter r2 = null;
    L79:
        e = move-exception;
        Log.e(this.b, "", e);
        return;
    L61:
        e = e;
        FileLock r4 = null;
        RandomAccessFile r5 = null;
    L63:
        Log.e(this.b, "", e);     // Catch: Throwable -> L82
        if (r2 != null) goto L103;
    L69:
        if (r4 != null) goto L71;
    L76:
        if (r5 == null) goto L127;
        r5.close();     // Catch: IOException -> L79
    L109:
        return;
    L127:
        return;
    L71:
        if (r4.isValid() == false) goto L76;
        r4.release();     // Catch: IOException -> L74
    L74:
        e = move-exception;
        Log.e(this.b, "", e);
        goto L76
    L103:
        r2.close();     // Catch: IOException -> L67
    L67:
        e = move-exception;
        Log.e(this.b, "", e);
    L82:
        th = th;
    L83:
        if (r2 != null) goto L117;
    L88:
        if (r4 != null) goto L90;
    L95:
        if (r5 == null) goto L128;
        r5.close();     // Catch: IOException -> L98
        throw th;
    L98:
        e = move-exception;
        Log.e(this.b, "", e);
        throw th;
    L128:
        throw th;
    L90:
        if (r4.isValid() == false) goto L95;
        r4.release();     // Catch: IOException -> L93
    L93:
        e = move-exception;
        Log.e(this.b, "", e);
        goto L95
    L117:
        r2.close();     // Catch: IOException -> L86
    L86:
        e = move-exception;
        Log.e(this.b, "", e);
    L59:
        th = th;
        r4 = null;
        r5 = null;
        goto L83
    L4:
        if (TextUtils.isEmpty(this.c) == false) goto L8;
        File r3 = this.f105a.getExternalFilesDir(null);     // Catch: Throwable -> L59 Exception -> L61
        if (r3 == null) goto L8;
        this.c = r3.getAbsolutePath() + "";     // Catch: Throwable -> L59 Exception -> L61
    L8:
        File r6 = new File(this.c + f102a);     // Catch: Throwable -> L59 Exception -> L61
        if (r6.exists() == false) goto L13;
        if (r6.isDirectory() == false) goto L13;
    L16:
        File r7 = new File(r6, "log.lock");     // Catch: Throwable -> L59 Exception -> L61
        if (r7.exists() == true) goto L19;
    L20:
        r7.createNewFile();     // Catch: Throwable -> L59 Exception -> L61
    L21:
        r5 = new RandomAccessFile(r7, "rw");     // Catch: Throwable -> L59 Exception -> L61
        r4 = r5.getChannel().lock();     // Catch: Throwable -> L55 Exception -> L57
        BufferedWriter r8 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(new File(r6, "log1.txt"), true)));     // Catch: Exception -> L53 Throwable -> L82
    L119:
    L51:
        e = e;
        r2 = r8;
    L49:
        th = th;
        r2 = r8;
        goto L83
    L25:
        if (f104a.isEmpty() == true) goto L31;
        Pair<String, Throwable> r9 = f104a.remove(0);     // Catch: Throwable -> L49 Exception -> L51
        String r10 = (String) r9.first;     // Catch: Throwable -> L49 Exception -> L51
        if (r9.second == null) goto L30;
        r10 = (r10 + "\n") + Log.getStackTraceString((Throwable) r9.second);     // Catch: Throwable -> L49 Exception -> L51
    L30:
        r8.write(r10 + "\n");     // Catch: Throwable -> L49 Exception -> L51
        goto L119
    L31:
        r8.flush();     // Catch: Throwable -> L49 Exception -> L51
        r8.close();     // Catch: Throwable -> L49 Exception -> L51
        File r11 = new File(r6, "log1.txt");     // Catch: Exception -> L53 Throwable -> L82
        if (r11.length() < 1048576) goto L40;
        File r0 = new File(r6, "log0.txt");     // Catch: Exception -> L53 Throwable -> L82
        if (r0.exists() == true) goto L37;
    L39:
        r11.renameTo(r0);     // Catch: Exception -> L53 Throwable -> L82
        goto L40
    L37:
        if (r0.isFile() == false) goto L39;
        r0.delete();     // Catch: Exception -> L53 Throwable -> L82
    L40:
        if (r4 != null) goto L42;
    L47:
        r5.close();     // Catch: IOException -> L79
        goto L109
    L42:
        if (r4.isValid() == false) goto L47;
        r4.release();     // Catch: IOException -> L45
    L45:
        e = move-exception;
        Log.e(this.b, "", e);
        goto L47
    L53:
        e = e;
        goto L63
    L57:
        e = e;
        r4 = null;
    L55:
        th = th;
        r4 = null;
        goto L83
    L19:
        if (r7.isDirectory() == false) goto L21;
    L13:
        if (r6.mkdirs() == true) goto L16;
        Log.w(this.b, "Create mipushlog directory fail.");     // Catch: Throwable -> L59 Exception -> L61
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static /* synthetic */ void m276a(ar r0) {
        r0.m275a();
    }

    @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
    public final void log(String r2) {
        log(r2, null);
    }

    @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
    public final void log(String r3, Throwable r4) {
        this.f106a.post(new as(this, r3, r4));
    }

    @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
    public final void setTag(String r1) {
        this.b = r1;
    }
}
