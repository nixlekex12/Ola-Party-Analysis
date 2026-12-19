package androidx.core.view.inputmethod;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public final class b {
    private static final String[] a = null;

    @RequiresApi
    private static class a {
        static void a(@NonNull EditorInfo r0, CharSequence r1, int r2) {
            androidx.core.view.inputmethod.a.a(r0, r1, r2);
        }
    }

    static {
        a = new String[0];
    }

    @NonNull
    public static String[] a(@NonNull EditorInfo r2) {
        if (Build.VERSION.SDK_INT < 25) goto L9;
        String[] r3 = r2.contentMimeTypes;
        if (r3 == null) goto L8;
        return r3;
    L8:
        return a;
    L9:
        Bundle r0 = r2.extras;
        if (r0 == null) goto L12;
        String[] r1 = r0.getStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
        if (r1 != null) goto L16;
        r1 = r2.extras.getStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
    L16:
        if (r1 == null) goto L19;
        return r1;
    L19:
        return a;
    L12:
        return a;
    }

    private static boolean b(CharSequence r1, int r2, int r3) {
        if (r3 == 0) goto L10;
        if (r3 == 1) goto L8;
        return false;
    L8:
        return Character.isHighSurrogate(r1.charAt(r2));
    L10:
        return Character.isLowSurrogate(r1.charAt(r2));
    }

    private static boolean c(int r1) {
        int r2 = r1 & 4095;
        if (r2 != 129) goto L5;
    L10:
        return true;
    L5:
        if (r2 == 225) goto L10;
        if (r2 == 18) goto L10;
        return false;
    }

    public static void d(@NonNull EditorInfo r2, @Nullable String[] r3) {
        if (Build.VERSION.SDK_INT < 25) goto L6;
        r2.contentMimeTypes = r3;
        return;
    L6:
        if (r2.extras != null) goto L8;
        r2.extras = new Bundle();
    L8:
        r2.extras.putStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", r3);
        r2.extras.putStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", r3);
    }

    public static void e(@NonNull EditorInfo r5, @NonNull CharSequence r6, int r7) {
        androidx.core.util.h.g(r6);
        if (Build.VERSION.SDK_INT < 30) goto L6;
        a.a(r5, r6, r7);
        return;
    L6:
        int r0 = r5.initialSelStart;
        int r1 = r5.initialSelEnd;
        if (r0 <= r1) goto L9;
        int r2 = r1 - r7;
    L10:
        if (r0 <= r1) goto L12;
        int r3 = r0 - r7;
    L13:
        int r4 = r6.length();
        if (r7 < 0) goto L28;
        if (r2 < 0) goto L28;
        if (r3 > r4) goto L28;
        if (c(r5.inputType) == false) goto L23;
        g(r5, null, 0, 0);
        return;
    L23:
        if (r4 > 2048) goto L26;
        g(r5, r6, r2, r3);
        return;
    L26:
        h(r5, r6, r2, r3);
        return;
    L28:
        g(r5, null, 0, 0);
        return;
    L12:
        r3 = r1 - r7;
        goto L13
    L9:
        r2 = r0 - r7;
        goto L10
    }

    public static void f(@NonNull EditorInfo r3, @NonNull CharSequence r4) {
        if (Build.VERSION.SDK_INT < 30) goto L5;
        a.a(r3, r4, 0);
        return;
    L5:
        e(r3, r4, 0);
    }

    private static void g(EditorInfo r2, CharSequence r3, int r4, int r5) {
        if (r2.extras != null) goto L5;
        r2.extras = new Bundle();
    L5:
        if (r3 == null) goto L7;
        SpannableStringBuilder r0 = new SpannableStringBuilder(r3);
    L8:
        r2.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", r0);
        r2.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", r4);
        r2.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", r5);
        return;
    L7:
        r0 = null;
        goto L8
    }

    private static void h(EditorInfo r9, CharSequence r10, int r11, int r12) {
        int r0 = r12 - r11;
        if (r0 <= 1024) goto L5;
        int r2 = 0;
    L6:
        int r4 = 2048 - r2;
        int r3 = Math.min(r10.length() - r12, r4 - Math.min(r11, (int) (((double) r4) * 0.8d)));
        int r5 = Math.min(r11, r4 - r3);
        int r13 = r11 - r5;
        if (b(r10, r13, 0) == false) goto L10;
        r13 = r13 + 1;
        r5 = r5 - 1;
    L10:
        if (b(r10, (r12 + r3) - 1, 1) == false) goto L12;
        r3 = r3 - 1;
    L12:
        int r6 = (r5 + r2) + r3;
        if (r2 == r0) goto L15;
        CharSequence r14 = TextUtils.concat(new CharSequence[]{r10.subSequence(r13, r13 + r5), r10.subSequence(r12, r3 + r12)});
    L16:
        int r7 = r5 + 0;
        g(r9, r14, r7, r2 + r7);
        return;
    L15:
        r14 = r10.subSequence(r13, r6 + r13);
        goto L16
    L5:
        r2 = r0;
        goto L6
    }
}
