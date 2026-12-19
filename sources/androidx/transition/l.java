package androidx.transition;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
class l {
    @Nullable
    static h a(@NonNull View r2, @NonNull ViewGroup r3, @Nullable Matrix r4) {
        if (Build.VERSION.SDK_INT != 28) goto L7;
        return j.b(r2, r3, r4);
    L7:
        return k.b(r2, r3, r4);
    }

    static void b(View r2) {
        if (Build.VERSION.SDK_INT != 28) goto L5;
        j.f(r2);
        return;
    L5:
        k.f(r2);
    }
}
