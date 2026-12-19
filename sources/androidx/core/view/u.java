package androidx.core.view;

import android.view.ViewGroup;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    @RequiresApi
    static class a {
        @DoNotInline
        static int a(ViewGroup.MarginLayoutParams r0) {
            return r0.getLayoutDirection();
        }

        @DoNotInline
        static int b(ViewGroup.MarginLayoutParams r0) {
            return r0.getMarginEnd();
        }

        @DoNotInline
        static int c(ViewGroup.MarginLayoutParams r0) {
            return r0.getMarginStart();
        }

        @DoNotInline
        static boolean d(ViewGroup.MarginLayoutParams r0) {
            return r0.isMarginRelative();
        }

        @DoNotInline
        static void e(ViewGroup.MarginLayoutParams r0, int r1) {
            r0.resolveLayoutDirection(r1);
        }

        @DoNotInline
        static void f(ViewGroup.MarginLayoutParams r0, int r1) {
            r0.setLayoutDirection(r1);
        }

        @DoNotInline
        static void g(ViewGroup.MarginLayoutParams r0, int r1) {
            r0.setMarginEnd(r1);
        }

        @DoNotInline
        static void h(ViewGroup.MarginLayoutParams r0, int r1) {
            r0.setMarginStart(r1);
        }
    }

    public static int a(@NonNull ViewGroup.MarginLayoutParams r0) {
        return a.b(r0);
    }

    public static int b(@NonNull ViewGroup.MarginLayoutParams r0) {
        return a.c(r0);
    }

    public static void c(@NonNull ViewGroup.MarginLayoutParams r0, int r1) {
        a.g(r0, r1);
    }

    public static void d(@NonNull ViewGroup.MarginLayoutParams r0, int r1) {
        a.h(r0, r1);
    }
}
