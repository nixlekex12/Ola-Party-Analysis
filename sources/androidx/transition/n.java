package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
class n {
    private static boolean a = true;

    static {
    }

    static void a(@NonNull ImageView r3, @Nullable Matrix r4) {
        if (Build.VERSION.SDK_INT < 29) goto L5;
        m.a(r3, r4);
        return;
    L5:
        if (r4 != null) goto L9;
        Drawable r5 = r3.getDrawable();
        if (r5 == null) goto L12;
        r5.setBounds(0, 0, (r3.getWidth() - r3.getPaddingLeft()) - r3.getPaddingRight(), (r3.getHeight() - r3.getPaddingTop()) - r3.getPaddingBottom());
        r3.invalidate();
        return;
    L12:
        return;
    L9:
        b(r3, r4);
    }

    @RequiresApi
    @SuppressLint({"NewApi"})
    private static void b(@NonNull ImageView r1, @Nullable Matrix r2) {
        if (a == false) goto L10;
        m.a(r1, r2);     // Catch: NoSuchMethodError -> L6
        return;
    L6:
        a = false;
        return;
    }
}
