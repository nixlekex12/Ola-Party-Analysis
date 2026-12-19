package androidx.core.graphics;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    private static final ThreadLocal<androidx.core.util.d<Rect, Rect>> a = null;

    @RequiresApi
    static class a {
        @DoNotInline
        static boolean a(Paint r0, String r1) {
            return f.a(r0, r1);
        }
    }

    static {
        a = new ThreadLocal();
    }

    public static boolean a(@NonNull Paint r9, @NonNull String r10) {
        if (Build.VERSION.SDK_INT >= 23) goto L5;
        int r0 = r10.length();
        if (r0 == 1) goto L9;
    L11:
        float r4 = r9.measureText("\udfffd");
        float r5 = r9.measureText("m");
        float r6 = r9.measureText(r10);
        float r7 = 0.0f;
        if (r6 != 0.0f) goto L15;
        return false;
    L15:
        if (r10.codePointCount(0, r10.length()) <= 1) goto L26;
        if (r6 <= (r5 * 2.0f)) goto L19;
        return false;
    L19:
        int r8 = 0;
    L20:
        if (r8 >= r0) goto L23;
        int r11 = Character.charCount(r10.codePointAt(r8)) + r8;
        r7 = r7 + r9.measureText(r10, r8, r11);
        r8 = r11;
        goto L20
    L23:
        if (r6 < r7) goto L26;
        return false;
    L26:
        if (r6 == r4) goto L28;
        return true;
    L28:
        androidx.core.util.d<Rect, Rect> r12 = b();
        r9.getTextBounds("\udfffd", 0, 2, r12.a);
        r9.getTextBounds(r10, 0, r0, r12.b);
        return !r12.a.equals(r12.b);
    L9:
        if (Character.isWhitespace(r10.charAt(0)) == false) goto L11;
        return true;
    L5:
        return a.a(r9, r10);
    }

    private static androidx.core.util.d<Rect, Rect> b() {
        ThreadLocal<androidx.core.util.d<Rect, Rect>> r0 = a;
        androidx.core.util.d<Rect, Rect> r1 = r0.get();
        if (r1 != null) goto L5;
        androidx.core.util.d<Rect, Rect> r2 = new androidx.core.util.d(new Rect(), new Rect());
        r0.set(r2);
        return r2;
    L5:
        r1.a.setEmpty();
        r1.b.setEmpty();
        return r1;
    }
}
