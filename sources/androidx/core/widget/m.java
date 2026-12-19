package androidx.core.widget;

import android.widget.ListView;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    @RequiresApi
    static class a {
        @DoNotInline
        static boolean a(ListView r0, int r1) {
            return r0.canScrollList(r1);
        }

        @DoNotInline
        static void b(ListView r0, int r1) {
            r0.scrollListBy(r1);
        }
    }

    public static boolean a(@NonNull ListView r0, int r1) {
        return a.a(r0, r1);
    }

    public static void b(@NonNull ListView r0, int r1) {
        a.b(r0, r1);
    }
}
