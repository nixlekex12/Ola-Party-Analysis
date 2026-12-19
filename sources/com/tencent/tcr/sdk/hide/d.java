package com.tencent.tcr.sdk.hide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    @SuppressLint({"SimpleDateFormat"})
    public static final SimpleDateFormat h = null;
    public String a;
    public String b;
    public Handler c;
    public Context d;

    @Nullable
    public volatile PrintWriter e;
    public File f;
    public String g;

    public class a implements FilenameFilter {
        public a(d r1) {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File r1, @NonNull String r2) {
            return r2.endsWith(".log");
        }
    }

    public class b implements FilenameFilter {
        public b(d r1) {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File r1, @NonNull String r2) {
            return r2.endsWith(".log");
        }
    }

    public static class c {

        @SuppressLint({"StaticFieldLeak"})
        public static final d a = null;

        static {
            a = new d();
        }
    }

    static {
        h = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
    }

    public d() {
    }

    public final void a() {
        File r0 = b();
        if (r0 != null) goto L7;
        Log.e("LogFileWriter", "parent dir is not exists.");
        return;
    L7:
        if (Log.isLoggable(this.g, 3) == false) goto L9;
        int r2 = 10;
    L10:
        a(r0, r2 - 1);
        String[] r3 = r0.list(new a(this));
        if (r3 != null) goto L13;
    L15:
        if (r3 != null) goto L17;
    L20:
        File r4 = new File(r0, new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.ENGLISH).format(new Date()) + "_" + this.a + ".log");
        this.f = r4;
        if (r4.createNewFile() == true) goto L24;
        Log.e("LogFileWriter", "create log file failed， cannot create writer.");
        return;
    L24:
        this.e = new PrintWriter(new BufferedWriter(new FileWriter(this.f, true)));
        PrintWriter r1 = this.e;
        StringBuilder r5 = new StringBuilder();
        Field[] r6 = Build.class.getDeclaredFields();
        int r7 = r6.length;
        int r8 = 0;
    L25:
        if (r8 >= r7) goto L34;
        Field r9 = r6[r8];
        r9.setAccessible(true);
        Object r10 = null;
        r10 = r9.get(null);     // Catch: IllegalAccessException -> L29
    L31:
        if (r10 == null) goto L33;
        r5.append(r9.getName());
        r5.append("\t");
        r5.append(r10);
        r5.append("\n");
    L33:
        r8 = r8 + 1;
    L29:
        e = move-exception;
        com.tencent.component.utils.d.l("SystemUtil", "sysInfo() e:" + e.getMessage());
        goto L31
    L34:
        r1.write(r5.toString());
        return;
    L17:
        if (r3.length < 1) goto L20;
        if (this.f.length() < 20971520) goto L24;
    L13:
        if (r3.length < 1) goto L15;
        this.f = new File(r0, r3[r3.length - 1]);
        goto L15
    L9:
        r2 = 2;
        goto L10
    }

    public final void a(File r6, int r7) {
        if (r6 != null) goto L5;
        Log.e("LogFileWriter", "failed to remote log files, parent dir is not exists.");
        return;
    L5:
        String[] r0 = r6.list(new b(this));
        if (r0 != null) goto L8;
        return;
    L8:
        if (r0.length <= r7) goto L15;
        Arrays.sort(r0);
        int r1 = 0;
    L11:
        if (r1 >= (r0.length - r7)) goto L16;
        new File(r6.getAbsolutePath() + File.separator + r0[r1]).delete();
        r1 = r1 + 1;
        goto L11
    L16:
        return;
    }

    @Nullable
    public final File b() {
        if (this.d != null) goto L8;
        String r0 = "Context is null!!";
    L5:
        Log.e("LogFileWriter", r0);
        return null;
    L8:
        if ("mounted".equals(Environment.getExternalStorageState()) == true) goto L10;
        r0 = "SDCard unavailable!!";
        goto L5
    L10:
        File r1 = new File(this.d.getExternalFilesDir(null).getAbsolutePath() + File.separator + this.b);
        if (r1.exists() == false) goto L13;
    L16:
        return r1;
    L13:
        if (r1.mkdir() == true) goto L16;
        return null;
    }
}
