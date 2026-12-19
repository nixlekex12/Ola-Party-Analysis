package androidx.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.EdgeEffect;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    private final EdgeEffect a;

    @RequiresApi
    static class a {
        @DoNotInline
        static void a(EdgeEffect r0, float r1, float r2) {
            r0.onPull(r1, r2);
        }
    }

    @RequiresApi
    private static class b {
        @DoNotInline
        public static EdgeEffect a(Context r1, AttributeSet r2) {
            return new EdgeEffect(r1, r2);
        L5:
            return new EdgeEffect(r1);
        }

        @DoNotInline
        public static float b(EdgeEffect r0) {
            return i.a(r0);
        L4:
            return 0.0f;
        }

        @DoNotInline
        public static float c(EdgeEffect r0, float r1, float r2) {
            return j.a(r0, r1, r2);
        L4:
            r0.onPull(r1, r2);
            return 0.0f;
        }
    }

    @Deprecated
    public h(Context r2) {
        this.a = new EdgeEffect(r2);
    }

    @NonNull
    public static EdgeEffect a(@NonNull Context r2, @Nullable AttributeSet r3) {
        if (Build.VERSION.SDK_INT < 31) goto L7;
        return b.a(r2, r3);
    L7:
        return new EdgeEffect(r2);
    }

    public static float d(@NonNull EdgeEffect r2) {
        if (Build.VERSION.SDK_INT >= 31) goto L5;
        return 0.0f;
    L5:
        return b.b(r2);
    }

    public static void g(@NonNull EdgeEffect r0, float r1, float r2) {
        a.a(r0, r1, r2);
    }

    public static float i(@NonNull EdgeEffect r2, float r3, float r4) {
        if (Build.VERSION.SDK_INT >= 31) goto L5;
        g(r2, r3, r4);
        return r3;
    L5:
        return b.c(r2, r3, r4);
    }

    @Deprecated
    public boolean b(Canvas r2) {
        return this.a.draw(r2);
    }

    @Deprecated
    public void c() {
        this.a.finish();
    }

    @Deprecated
    public boolean e() {
        return this.a.isFinished();
    }

    @Deprecated
    public boolean f(int r2) {
        this.a.onAbsorb(r2);
        return true;
    }

    @Deprecated
    public boolean h(float r2) {
        this.a.onPull(r2);
        return true;
    }

    @Deprecated
    public boolean j() {
        this.a.onRelease();
        return this.a.isFinished();
    }

    @Deprecated
    public void k(int r2, int r3) {
        this.a.setSize(r2, r3);
    }
}
