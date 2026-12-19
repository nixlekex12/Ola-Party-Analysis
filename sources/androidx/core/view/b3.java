package androidx.core.view;

import android.view.ViewGroup;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class b3 {

    @RequiresApi
    static class a {
        @DoNotInline
        static int a(ViewGroup r0) {
            return r0.getNestedScrollAxes();
        }

        @DoNotInline
        static boolean b(ViewGroup r0) {
            return r0.isTransitionGroup();
        }

        @DoNotInline
        static void c(ViewGroup r0, boolean r1) {
            r0.setTransitionGroup(r1);
        }
    }

    public static boolean a(@NonNull ViewGroup r0) {
        return a.b(r0);
    }
}
