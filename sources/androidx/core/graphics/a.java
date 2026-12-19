package androidx.core.graphics;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: androidx.core.graphics.a$a, reason: collision with other inner class name */
    @RequiresApi
    static class C0039a {
        @DoNotInline
        static ColorFilter a(int r1, Object r2) {
            return new BlendModeColorFilter(r1, (BlendMode) r2);
        }
    }

    @Nullable
    public static ColorFilter a(int r3, @NonNull BlendModeCompat r4) {
        if (Build.VERSION.SDK_INT < 29) goto L8;
        Object r5 = b.C0040b.a(r4);
        if (r5 != null) goto L7;
        return null;
    L7:
        return C0039a.a(r3, r5);
    L8:
        PorterDuff.Mode r6 = b.a(r4);
        if (r6 != null) goto L11;
        return null;
    L11:
        return new PorterDuffColorFilter(r3, r6);
    }
}
