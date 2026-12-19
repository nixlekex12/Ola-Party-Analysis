package com.google.android.material.internal;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.c1;
import androidx.appcompat.widget.d1;
import androidx.appcompat.widget.e1;
import androidx.appcompat.widget.u0;
import androidx.appcompat.widget.v0;
import androidx.appcompat.widget.x0;
import androidx.core.util.h;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
final class StaticLayoutBuilderCompat {

    @Nullable
    private static Constructor<StaticLayout> constructor;
    private static boolean initialized;

    @Nullable
    private static Object textDirection;
    private Layout.Alignment alignment;

    @Nullable
    private TextUtils.TruncateAt ellipsize;
    private int end;
    private boolean includePad;
    private boolean isRtl;
    private int maxLines;
    private final TextPaint paint;
    private CharSequence source;
    private int start;
    private final int width;

    static class StaticLayoutBuilderCompatException extends Exception {
        StaticLayoutBuilderCompatException(Throwable r3) {
            super("Error thrown initializing StaticLayout " + r3.getMessage(), r3);
        }
    }

    private StaticLayoutBuilderCompat(CharSequence r1, TextPaint r2, int r3) {
        this.source = r1;
        this.paint = r2;
        this.width = r3;
        this.end = r1.length();
        this.alignment = Layout.Alignment.ALIGN_NORMAL;
        this.maxLines = Integer.MAX_VALUE;
        this.includePad = true;
        this.ellipsize = null;
    }

    private void createConstructorWithReflection() throws StaticLayoutBuilderCompatException {
        if (initialized == false) goto L20;
        return;
    L20:
    L17:
        e = move-exception;
        throw new StaticLayoutBuilderCompatException(e);
    L6:
        if (this.isRtl == true) goto L8;
    L10:
        boolean r0 = false;
    L12:
        if (r0 == false) goto L14;
        TextDirectionHeuristic r1 = TextDirectionHeuristics.RTL;     // Catch: Exception -> L17
    L15:
        textDirection = r1;     // Catch: Exception -> L17
        Class r2 = Integer.TYPE;     // Catch: Exception -> L17
        Class r4 = Float.TYPE;     // Catch: Exception -> L17
        Constructor<StaticLayout> r3 = StaticLayout.class.getDeclaredConstructor(new Class[]{CharSequence.class, r2, r2, TextPaint.class, r2, Layout.Alignment.class, TextDirectionHeuristic.class, r4, r4, Boolean.TYPE, TextUtils.TruncateAt.class, r2, r2});     // Catch: Exception -> L17
        constructor = r3;     // Catch: Exception -> L17
        r3.setAccessible(true);     // Catch: Exception -> L17
        initialized = true;     // Catch: Exception -> L17
        return;
    L14:
        r1 = TextDirectionHeuristics.LTR;     // Catch: Exception -> L17
        goto L15
    L8:
        if (Build.VERSION.SDK_INT < 23) goto L10;
        r0 = true;
        goto L12
    }

    @NonNull
    public static StaticLayoutBuilderCompat obtain(@NonNull CharSequence r1, @NonNull TextPaint r2, @IntRange int r3) {
        return new StaticLayoutBuilderCompat(r1, r2, r3);
    }

    public StaticLayout build() throws StaticLayoutBuilderCompatException {
        if (this.source != null) goto L5;
        this.source = "";
    L5:
        int r0 = Math.max(0, this.width);
        CharSequence r2 = this.source;
        if (this.maxLines != 1) goto L8;
        r2 = TextUtils.ellipsize(r2, this.paint, r0, this.ellipsize);
    L8:
        int r3 = Math.min(r2.length(), this.end);
        this.end = r3;
        if (Build.VERSION.SDK_INT >= 23) goto L11;
        createConstructorWithReflection();
        return (StaticLayout) ((Constructor) h.g(constructor)).newInstance(new Object[]{r2, Integer.valueOf(this.start), Integer.valueOf(this.end), this.paint, Integer.valueOf(r0), this.alignment, h.g(textDirection), Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.valueOf(this.includePad), null, Integer.valueOf(r0), Integer.valueOf(this.maxLines)});
    L25:
        e = move-exception;
        throw new StaticLayoutBuilderCompatException(e);
    L11:
        if (this.isRtl == false) goto L13;
        this.alignment = Layout.Alignment.ALIGN_OPPOSITE;
    L13:
        StaticLayout.Builder r1 = u0.a(r2, this.start, r3, this.paint, r0);
        v0.a(r1, this.alignment);
        x0.a(r1, this.includePad);
        if (this.isRtl == false) goto L16;
        TextDirectionHeuristic r4 = TextDirectionHeuristics.RTL;
    L17:
        e1.a(r1, r4);
        TextUtils.TruncateAt r5 = this.ellipsize;
        if (r5 == null) goto L20;
        a.a(r1, r5);
    L20:
        c1.a(r1, this.maxLines);
        return d1.a(r1);
    L16:
        r4 = TextDirectionHeuristics.LTR;
        goto L17
    }

    @NonNull
    public StaticLayoutBuilderCompat setAlignment(@NonNull Layout.Alignment r1) {
        this.alignment = r1;
        return this;
    }

    @NonNull
    public StaticLayoutBuilderCompat setEllipsize(@Nullable TextUtils.TruncateAt r1) {
        this.ellipsize = r1;
        return this;
    }

    @NonNull
    public StaticLayoutBuilderCompat setEnd(@IntRange int r1) {
        this.end = r1;
        return this;
    }

    @NonNull
    public StaticLayoutBuilderCompat setIncludePad(boolean r1) {
        this.includePad = r1;
        return this;
    }

    public StaticLayoutBuilderCompat setIsRtl(boolean r1) {
        this.isRtl = r1;
        return this;
    }

    @NonNull
    public StaticLayoutBuilderCompat setMaxLines(@IntRange int r1) {
        this.maxLines = r1;
        return this;
    }

    @NonNull
    public StaticLayoutBuilderCompat setStart(@IntRange int r1) {
        this.start = r1;
        return this;
    }
}
