package androidx.core.view;

import android.graphics.Rect;
import android.view.Gravity;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    @RequiresApi
    static class a {
        @DoNotInline
        static void a(int r0, int r1, int r2, Rect r3, int r4, int r5, Rect r6, int r7) {
            Gravity.apply(r0, r1, r2, r3, r4, r5, r6, r7);
        }

        @DoNotInline
        static void b(int r0, int r1, int r2, Rect r3, Rect r4, int r5) {
            Gravity.apply(r0, r1, r2, r3, r4, r5);
        }

        @DoNotInline
        static void c(int r0, Rect r1, Rect r2, int r3) {
            Gravity.applyDisplay(r0, r1, r2, r3);
        }
    }

    public static void a(int r0, int r1, int r2, @NonNull Rect r3, @NonNull Rect r4, int r5) {
        a.b(r0, r1, r2, r3, r4, r5);
    }

    public static int b(int r0, int r1) {
        return Gravity.getAbsoluteGravity(r0, r1);
    }
}
