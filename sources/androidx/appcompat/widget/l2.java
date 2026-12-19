package androidx.appcompat.widget;

import android.os.Build;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class l2 {
    public static void a(@NonNull View r2, @Nullable CharSequence r3) {
        if (Build.VERSION.SDK_INT < 26) goto L5;
        k2.a(r2, r3);
        return;
    L5:
        m2.f(r2, r3);
    }
}
