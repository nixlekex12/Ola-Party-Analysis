package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class i3 {

    @RequiresApi
    static class a {
        @DoNotInline
        static void a(@NonNull Window r1, boolean r2) {
            View r3 = r1.getDecorView();
            int r0 = r3.getSystemUiVisibility();
            if (r2 == false) goto L5;
            int r4 = r0 & (-1793);
        L6:
            r3.setSystemUiVisibility(r4);
            return;
        L5:
            r4 = r0 | 1792;
            goto L6
        }
    }

    @RequiresApi
    static class b {
        @DoNotInline
        static void a(@NonNull Window r0, boolean r1) {
            j3.a(r0, r1);
        }
    }

    @NonNull
    public static e4 a(@NonNull Window r1, @NonNull View r2) {
        return new e4(r1, r2);
    }

    public static void b(@NonNull Window r2, boolean r3) {
        if (Build.VERSION.SDK_INT < 30) goto L5;
        b.a(r2, r3);
        return;
    L5:
        a.a(r2, r3);
    }
}
