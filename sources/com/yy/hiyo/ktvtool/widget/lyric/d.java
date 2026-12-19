package com.yy.hiyo.ktvtool.widget.lyric;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes8.dex */
class d implements Comparable<d> {
    private long a;
    private String b;
    private StaticLayout c;
    private float d;

    private d(long r2, String r4) {
        this.d = Float.MIN_VALUE;
        this.a = r2;
        this.b = r4;
    }

    private static List<d> g(String r12) {
        if (TextUtils.isEmpty(r12) == false) goto L5;
        return null;
    L5:
        String r13 = r12.trim();
        String r14 = Pattern.compile("<\\s*\\d*\\s*,\\s*\\d*\\s*>").matcher(r13).replaceAll("");
        Matcher r15 = Pattern.compile("((\\[\\d\\d:\\d\\d\\.\\d{2,3}\\])+)(.+)").matcher(r14);
        if (r15.matches() == true) goto L8;
        return null;
    L8:
        String r1 = r15.group(1);
        String r16 = r15.group(3);
        ArrayList r3 = new ArrayList();
        Matcher r2 = Pattern.compile("\\[(\\d\\d):(\\d\\d)\\.(\\d){2,3}\\]").matcher(r1);
    L10:
        if (r2.find() == false) goto L16;
        long r4 = Long.parseLong(r2.group(1));
        long r6 = Long.parseLong(r2.group(2));
        long r8 = Long.parseLong(r2.group(3));
        long r5 = (r4 * 60000) + (r6 * 1000);
        if (r8 >= 100) goto L15;
        r8 = r8 * 10;
    L15:
        r3.add(new d(r5 + r8, r16));
        goto L10
    L16:
        return r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9 */
    static List<d> h(File r5) {
        ?? r0 = 0;
        boolean r1 = false;
        r0 = 0;
        r0 = 0;
        if (r5 != null) goto L5;
    L40:
        return null;
    L5:
        if (r5.exists() == false) goto L40;
        ArrayList r2 = new ArrayList();
        BufferedReader r3 = new BufferedReader(new InputStreamReader(new FileInputStream(r5), "utf-8"));     // Catch: Throwable -> L23 IOException -> L25
    L49:
        String r6 = r3.readLine();     // Catch: Throwable -> L19 IOException -> L21
        if (r6 == null) goto L17;
        List<d> r7 = g(r6);     // Catch: Throwable -> L19 IOException -> L21
        if (r7 == null) goto L49;
        r1 = r7.isEmpty();     // Catch: Throwable -> L19 IOException -> L21
        if (r1 == true) goto L49;
        r2.addAll(r7);     // Catch: Throwable -> L19 IOException -> L21
    L17:
        r3.close();     // Catch: IOException -> L30
        r0 = r1;
    L46:
    L32:
        Collections.sort(r2);
        return r2;
    L21:
        e = e;
        r0 = r3;
    L26:
        e.printStackTrace();     // Catch: Throwable -> L23
        if (r0 == 0) goto L32;
        r0.close();     // Catch: IOException -> L30
        r0 = r0;
    L19:
        th = th;
        r0 = r3;
    L34:
        if (r0 != 0) goto L43;
    L39:
        throw th;
    L43:
        r0.close();     // Catch: IOException -> L37
    L37:
        e = move-exception;
        e.printStackTrace();
    L23:
        th = th;
    L25:
        e = e;
    L30:
        e = move-exception;
        e.printStackTrace();
        goto L32
    }

    public int a(d r5) {
        if (r5 != null) goto L6;
        return -1;
    L6:
        return (int) (this.a - r5.e());
    }

    public float b() {
        return this.d;
    }

    StaticLayout c() {
        return this.c;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(d r1) {
        return a(r1);
    }

    public String d() {
        return this.b;
    }

    long e() {
        return this.a;
    }

    void f(TextPaint r9, int r10, int r11) {
        if (r11 != 1) goto L5;
        Layout.Alignment r12 = Layout.Alignment.ALIGN_NORMAL;
    L9:
        String r1 = this.b;
        this.c = new StaticLayout(r1, r9, r10, r12, 1.0f, 0.0f, false);
        return;
    L5:
        if (r11 == 3) goto L7;
        r12 = Layout.Alignment.ALIGN_CENTER;
        goto L9
    L7:
        r12 = Layout.Alignment.ALIGN_OPPOSITE;
        goto L9
    }

    public void i(float r1) {
        this.d = r1;
    }

    public void o(StaticLayout r1) {
        this.c = r1;
    }
}
