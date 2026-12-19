package com.yy.hago.gamesdk.bean;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata
public final class d {

    @NotNull
    private final String a;

    @NotNull
    private final String b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;
    private final int h;

    @NotNull
    private final String i;

    @NotNull
    private final String j;

    @NotNull
    private final String k;
    private final int l;

    public d(@NotNull Activity r4, @NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.g(r4, "context");
        Intrinsics.g(r5, "language");
        Intrinsics.g(r6, "countryCode");
        Intrinsics.g(r7, "env");
        WindowManager r0 = r4.getWindowManager();
        Intrinsics.d(r0, "context.windowManager");
        Display r1 = r0.getDefaultDisplay();
        Point r2 = new Point();
        r1.getSize(r2);
        int r3 = r2.x;
        this.d = r3;
        int r8 = r2.y;
        this.e = r8;
        this.f = r3;
        this.g = r8;
        Rect r9 = new Rect();
        Window r10 = r4.getWindow();
        Intrinsics.d(r10, "window");
        r10.getDecorView().getWindowVisibleDisplayFrame(r9);
        this.h = r9.top;
        this.i = r5;
        this.j = r6;
        String r11 = Build.MODEL;
        Intrinsics.d(r11, "Build.MODEL");
        this.b = r11;
        String r12 = Build.MANUFACTURER;
        Intrinsics.d(r12, "Build.MANUFACTURER");
        this.a = r12;
        this.k = r7;
        Resources r13 = r4.getResources();
        Intrinsics.d(r13, "context.resources");
        this.c = r13.getDisplayMetrics().densityDpi;
        this.l = g(r4);
    }

    private final int g(Activity r7) {
        ActivityManager.MemoryInfo r8 = new ActivityManager.MemoryInfo();
        int r0 = Build.VERSION.SDK_INT;
        long r1 = r8.totalMem;
        if (r1 > 1073741824) goto L6;
        return 1;
    L6:
        if (r1 > 1610612736) goto L9;
        return 2;
    L9:
        if (r1 > (1610612736 * 2.2f)) goto L11;
    L14:
        return 3;
    L11:
        if (r0 == 21) goto L14;
        return 4;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.j;
    }

    @NotNull
    public final String c() {
        return this.k;
    }

    @NotNull
    public final String d() {
        return this.i;
    }

    @NotNull
    public final String e() {
        return this.b;
    }

    public final int f() {
        return this.l;
    }

    public final int h() {
        return this.c;
    }

    public final int i() {
        return this.e;
    }

    public final int j() {
        return this.d;
    }

    public final int k() {
        return this.h;
    }

    public final int l() {
        return this.g;
    }

    public final int m() {
        return this.f;
    }

    @NotNull
    public String toString() {
        return "SystemInfo(brand='" + this.a + "', model='" + this.b + "', pixelRatio=" + this.c + ", screenWidth=" + this.d + ", screenHeight=" + this.e + ", windowWidth=" + this.f + ", windowHeight=" + this.g + ", statusBarHeight=" + this.h + ", language='" + this.i + "')";
    }
}
