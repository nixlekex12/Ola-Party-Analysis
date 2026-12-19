package com.yy.hiyo.apm.basicPerf.cpu;

import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.yy.base.logger.m;
import com.yy.base.utils.v;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    public static final C1032a g = null;
    private float a;

    @Nullable
    private Long b;

    @Nullable
    private Long c;
    private boolean d;

    @Nullable
    private RandomAccessFile e;

    @Nullable
    private RandomAccessFile f;

    /* JADX INFO: renamed from: com.yy.hiyo.apm.basicPerf.cpu.a$a, reason: collision with other inner class name */
    public static final class C1032a {
        private C1032a() {
        }

        public /* synthetic */ C1032a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new C1032a(null);
    }

    public a() {
        if (Build.VERSION.SDK_INT < 26) goto L6;
        this.d = true;
        return;
    }

    private final float a() {
        RandomAccessFile r2 = this.e;     // Catch: Exception -> L50
        if (r2 != null) goto L6;
    L14:
        this.e = new RandomAccessFile("/proc/stat", "r");     // Catch: Exception -> L50
        this.f = new RandomAccessFile("/proc/" + Process.myPid() + "/stat", "r");     // Catch: Exception -> L50
    L15:
        RandomAccessFile r0 = this.e;     // Catch: Exception -> L50
        Long r3 = null;
        if (r0 == null) goto L18;
        String r1 = r0.readLine();     // Catch: Exception -> L50
    L19:
        RandomAccessFile r4 = this.f;     // Catch: Exception -> L50
        if (r4 == null) goto L23;
        String r5 = r4.readLine();     // Catch: Exception -> L50
    L25:
        if (r1 == null) goto L29;
        List<String> r6 = new Regex(" ").split(r1, 0);     // Catch: Exception -> L50
        if (r6 == null) goto L29;
        String[] r7 = (String[]) r6.toArray(new String[0]);     // Catch: Exception -> L50
    L30:
        if (r5 == null) goto L34;
        List<String> r8 = new Regex(" ").split(r5, 0);     // Catch: Exception -> L50
        if (r8 == null) goto L34;
        String[] r9 = (String[]) r8.toArray(new String[0]);     // Catch: Exception -> L50
    L35:
        if (r7 == null) goto L37;
        Long r10 = Long.valueOf((Long.parseLong(r7[2]) + Long.parseLong(r7[3])) + Long.parseLong(r7[4]));     // Catch: Exception -> L50
        Long.parseLong(r7[5]);     // Catch: Exception -> L50
        Long.parseLong(r7[6]);     // Catch: Exception -> L50
        Long.parseLong(r7[7]);     // Catch: Exception -> L50
        Long.parseLong(r7[8]);     // Catch: Exception -> L50
    L38:
        if (r9 == null) goto L41;
        r3 = Long.valueOf(Long.parseLong(r9[13]) + Long.parseLong(r9[14]));     // Catch: Exception -> L50
    L41:
        if (this.b == null) goto L43;
    L46:
        if (r3 == null) goto L54;
        if (r10 == null) goto L55;
        long r11 = r3.longValue();     // Catch: Exception -> L50
        Long r12 = this.c;     // Catch: Exception -> L50
        Intrinsics.e(r12);     // Catch: Exception -> L50
        float r13 = r11 - r12.longValue();     // Catch: Exception -> L50
        long r14 = r10.longValue();     // Catch: Exception -> L50
        Long r15 = this.b;     // Catch: Exception -> L50
        Intrinsics.e(r15);     // Catch: Exception -> L50
        float r16 = 100.0f * (r13 / (r14 - r15.longValue()));     // Catch: Exception -> L50
        this.b = r10;     // Catch: Exception -> L50
        this.c = r3;     // Catch: Exception -> L50
        return r16;
    L55:
        return 0.0f;
    L54:
        return 0.0f;
    L43:
        if (this.c != null) goto L46;
        this.b = r10;     // Catch: Exception -> L50
        this.c = r3;     // Catch: Exception -> L50
        return 0.0f;
    L37:
        r10 = null;
    L34:
        r9 = null;
    L29:
        r7 = null;
        goto L30
    L23:
        r5 = null;
        goto L25
    L18:
        r1 = null;
        goto L19
    L6:
        if (this.f == null) goto L14;
        if (r2 == null) goto L11;
        r2.seek(0);     // Catch: Exception -> L50
    L11:
        RandomAccessFile r17 = this.f;     // Catch: Exception -> L50
        if (r17 == null) goto L15;
        r17.seek(0);     // Catch: Exception -> L50
    L50:
        e = move-exception;
        m.e("CpuUsage", e);
        return 0.0f;
    }

    private final int b(String r8) {
        if (h.U(r8, "CPU", false, 2, null) == false) goto L10;
        String[] r9 = (String[]) new Regex("\\s+").split(r8, 0).toArray(new String[0]);
        int r4 = r9.length;
        int r5 = 0;
    L5:
        if (r5 >= r4) goto L14;
        if (h.U(r9[r5], "CPU", false, 2, null) == true) goto L8;
        r5 = r5 + 1;
        goto L5
    L8:
        return r5;
    L14:
        return -1;
    L10:
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [T, java.lang.CharSequence, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v2, types: [T, java.lang.String] */
    private final float c() {
        Process r1 = null;
        Process r2 = Runtime.getRuntime().exec("top -n 1");     // Catch: Throwable -> L55 Exception -> L57
        BufferedReader r0 = new BufferedReader(new InputStreamReader(r2.getInputStream()));     // Catch: Throwable -> L49 Exception -> L52
        Ref$ObjectRef r3 = new Ref$ObjectRef();     // Catch: Throwable -> L49 Exception -> L52
        int r5 = -1;
    L5:
        ?? r6 = r0.readLine();     // Catch: Throwable -> L49 Exception -> L52
        r3.element = r6;     // Catch: Throwable -> L49 Exception -> L52
        if (r6 == 0) goto L48;
        Intrinsics.e(r6);     // Catch: Throwable -> L49 Exception -> L52
        int r7 = r6.length() - 1;     // Catch: Throwable -> L49 Exception -> L52
        int r10 = 0;
        boolean r11 = false;
    L8:
        if (r10 > r7) goto L23;
        if (r11 == true) goto L11;
        int r12 = r10;
    L13:
        if (Intrinsics.h(r6.charAt(r12), 32) > 0) goto L15;
        boolean r13 = true;
    L16:
        if (r11 == false) goto L17;
        if (r13 == false) goto L23;
        r7 = r7 - 1;     // Catch: Throwable -> L49 Exception -> L52
        goto L8
    L17:
        if (r13 == false) goto L18;
        r10 = r10 + 1;     // Catch: Throwable -> L49 Exception -> L52
        goto L8
    L18:
        r11 = true;
        goto L8
    L15:
        r13 = false;
        goto L16
    L11:
        r12 = r7;
    L23:
        ?? r8 = r6.subSequence(r10, r7 + 1).toString();     // Catch: Throwable -> L49 Exception -> L52
        r3.element = r8;     // Catch: Throwable -> L49 Exception -> L52
        if (TextUtils.isEmpty((CharSequence) r8) == true) goto L5;
        T r9 = r3.element;     // Catch: Throwable -> L49 Exception -> L52
        Intrinsics.e(r9);     // Catch: Throwable -> L49 Exception -> L52
        int r14 = b((String) r9);     // Catch: Throwable -> L44 Exception -> L46
        if (r14 != (-1)) goto L30;
        T r15 = r3.element;     // Catch: Throwable -> L44 Exception -> L46
        Intrinsics.e(r15);     // Catch: Throwable -> L44 Exception -> L46
        if (h.P((String) r15, String.valueOf(Process.myPid()), false, 2, null) == false) goto L5;
        if (r5 == (-1)) goto L5;
        T r16 = r3.element;     // Catch: Throwable -> L44 Exception -> L46
        Intrinsics.e(r16);     // Catch: Throwable -> L44 Exception -> L46
        String[] r17 = (String[]) new Regex("\\s+").split((CharSequence) r16, 0).toArray(new String[0]);     // Catch: Throwable -> L44 Exception -> L46
        if (r17.length <= r5) goto L5;
        String r4 = r17[r5];     // Catch: Throwable -> L44 Exception -> L46
        if (h.y(r4, "%", false, 2, null) == false) goto L41;
        r4 = r4.substring(0, h.n0(r4, "%", 0, false, 6, null));     // Catch: Throwable -> L44 Exception -> L46
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String…ing(startIndex, endIndex)");     // Catch: Throwable -> L44 Exception -> L46
    L41:
        float r18 = Float.parseFloat(r4) / Runtime.getRuntime().availableProcessors();
        r2.destroy();
        return r18;
    L30:
        r5 = r14;
    L46:
        e = e;
    L54:
        r1 = r2;
    L68:
        m.e("CpuUsage", e);     // Catch: Throwable -> L64
        if (r1 == null) goto L102;
        r1.destroy();
        return 0.0f;
    L102:
        return 0.0f;
    L64:
        th = th;
    L65:
        if (r1 == null) goto L67;
        r1.destroy();
    L67:
        throw th;
    L44:
        th = th;
    L51:
        r1 = r2;
        goto L65
    L48:
        r2.destroy();
        return 0.0f;
    L52:
        e = e;
    L49:
        th = th;
        goto L51
    L57:
        e = e;
    L55:
        th = th;
        goto L65
    }

    public final float d() {
        if (this.d == false) goto L5;
        float r0 = c();
    L6:
        this.a = r0;
        return r0;
    L5:
        r0 = a();
        goto L6
    }

    public final void e() {
        v.b(this.e);
        v.b(this.f);
        this.b = 0L;
        this.c = 0L;
        this.e = null;
        this.f = null;
        this.a = 0.0f;
    }
}
