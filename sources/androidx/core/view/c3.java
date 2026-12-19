package androidx.core.view;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class c3 {

    @RequiresApi
    static class a {
        @DoNotInline
        static boolean a(ViewParent r0, View r1, float r2, float r3, boolean r4) {
            return r0.onNestedFling(r1, r2, r3, r4);
        }

        @DoNotInline
        static boolean b(ViewParent r0, View r1, float r2, float r3) {
            return r0.onNestedPreFling(r1, r2, r3);
        }

        @DoNotInline
        static void c(ViewParent r0, View r1, int r2, int r3, int[] r4) {
            r0.onNestedPreScroll(r1, r2, r3, r4);
        }

        @DoNotInline
        static void d(ViewParent r0, View r1, int r2, int r3, int r4, int r5) {
            r0.onNestedScroll(r1, r2, r3, r4, r5);
        }

        @DoNotInline
        static void e(ViewParent r0, View r1, View r2, int r3) {
            r0.onNestedScrollAccepted(r1, r2, r3);
        }

        @DoNotInline
        static boolean f(ViewParent r0, View r1, View r2, int r3) {
            return r0.onStartNestedScroll(r1, r2, r3);
        }

        @DoNotInline
        static void g(ViewParent r0, View r1) {
            r0.onStopNestedScroll(r1);
        }
    }

    public static boolean a(@NonNull ViewParent r0, @NonNull View r1, float r2, float r3, boolean r4) {
        return a.a(r0, r1, r2, r3, r4);
    L4:
        e = move-exception;
        Log.e("ViewParentCompat", "ViewParent " + r0 + " does not implement interface method onNestedFling", e);
        return false;
    }

    public static boolean b(@NonNull ViewParent r0, @NonNull View r1, float r2, float r3) {
        return a.b(r0, r1, r2, r3);
    L4:
        e = move-exception;
        Log.e("ViewParentCompat", "ViewParent " + r0 + " does not implement interface method onNestedPreFling", e);
        return false;
    }

    public static void c(@NonNull ViewParent r7, @NonNull View r8, int r9, int r10, @NonNull int[] r11, int r12) {
        if ((r7 instanceof q0) == false) goto L5;
        ((q0) r7).onNestedPreScroll(r8, r9, r10, r11, r12);
        return;
    L5:
        if (r12 != 0) goto L14;
        a.c(r7, r8, r9, r10, r11);     // Catch: AbstractMethodError -> L8
        return;
    L8:
        e = move-exception;
        Log.e("ViewParentCompat", "ViewParent " + r7 + " does not implement interface method onNestedPreScroll", e);
        return;
    }

    public static void d(@NonNull ViewParent r10, @NonNull View r11, int r12, int r13, int r14, int r15, int r16, @NonNull int[] r17) {
        if ((r10 instanceof r0) == false) goto L5;
        ((r0) r10).onNestedScroll(r11, r12, r13, r14, r15, r16, r17);
        return;
    L5:
        r17[0] = r17[0] + r14;
        r17[1] = r17[1] + r15;
        if ((r10 instanceof q0) == false) goto L8;
        ((q0) r10).onNestedScroll(r11, r12, r13, r14, r15, r16);
        return;
    L8:
        if (r16 != 0) goto L18;
        a.d(r10, r11, r12, r13, r14, r15);     // Catch: AbstractMethodError -> L11
        return;
    L11:
        e = move-exception;
        Log.e("ViewParentCompat", "ViewParent " + r10 + " does not implement interface method onNestedScroll", e);
        return;
    }

    public static void e(@NonNull ViewParent r1, @NonNull View r2, @NonNull View r3, int r4, int r5) {
        if ((r1 instanceof q0) == false) goto L5;
        ((q0) r1).onNestedScrollAccepted(r2, r3, r4, r5);
        return;
    L5:
        if (r5 != 0) goto L14;
        a.e(r1, r2, r3, r4);     // Catch: AbstractMethodError -> L8
        return;
    L8:
        e = move-exception;
        Log.e("ViewParentCompat", "ViewParent " + r1 + " does not implement interface method onNestedScrollAccepted", e);
        return;
    }

    public static boolean f(@NonNull ViewParent r1, @NonNull View r2, @NonNull View r3, int r4, int r5) {
        if ((r1 instanceof q0) == true) goto L5;
        if (r5 != 0) goto L15;
        return a.f(r1, r2, r3, r4);
    L9:
        e = move-exception;
        Log.e("ViewParentCompat", "ViewParent " + r1 + " does not implement interface method onStartNestedScroll", e);
        return false;
    L15:
        return false;
    L5:
        return ((q0) r1).onStartNestedScroll(r2, r3, r4, r5);
    }

    public static void g(@NonNull ViewParent r1, @NonNull View r2, int r3) {
        if ((r1 instanceof q0) == false) goto L5;
        ((q0) r1).onStopNestedScroll(r2, r3);
        return;
    L5:
        if (r3 != 0) goto L14;
        a.g(r1, r2);     // Catch: AbstractMethodError -> L8
        return;
    L8:
        e = move-exception;
        Log.e("ViewParentCompat", "ViewParent " + r1 + " does not implement interface method onStopNestedScroll", e);
        return;
    }

    @Deprecated
    public static boolean h(ViewParent r0, View r1, AccessibilityEvent r2) {
        return r0.requestSendAccessibilityEvent(r1, r2);
    }
}
