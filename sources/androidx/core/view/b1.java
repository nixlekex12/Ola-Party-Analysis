package androidx.core.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.PointerIcon;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public final class b1 {
    private final PointerIcon a;

    @RequiresApi
    static class a {
        @DoNotInline
        static PointerIcon a(Bitmap r0, float r1, float r2) {
            return a1.a(r0, r1, r2);
        }

        @DoNotInline
        static PointerIcon b(Context r0, int r1) {
            return z0.a(r0, r1);
        }

        @DoNotInline
        static PointerIcon c(Resources r0, int r1) {
            return y0.a(r0, r1);
        }
    }

    private b1(PointerIcon r1) {
        this.a = r1;
    }

    @NonNull
    public static b1 b(@NonNull Context r2, int r3) {
        if (Build.VERSION.SDK_INT < 24) goto L7;
        return new b1(a.b(r2, r3));
    L7:
        return new b1(null);
    }

    @Nullable
    @RestrictTo
    public Object a() {
        return this.a;
    }
}
