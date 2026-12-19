package androidx.emoji2.text;

import android.os.Build;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import androidx.annotation.AnyThread;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@AnyThread
@RequiresApi
@RestrictTo
final class e {

    @NonNull
    private final EmojiCompat.i a;

    @NonNull
    private final j b;

    @NonNull
    private EmojiCompat.d c;
    private final boolean d;

    @Nullable
    private final int[] e;

    @RequiresApi
    private static final class a {
        static int a(CharSequence r5, int r6, int r7) {
            int r0 = r5.length();
            if (r6 < 0) goto L30;
            if (r0 < r6) goto L30;
            if (r7 >= 0) goto L9;
            return -1;
        L9:
            boolean r2 = false;
        L10:
            if (r7 == 0) goto L11;
            r6 = r6 - 1;
            if (r6 < 0) goto L14;
            char r3 = r5.charAt(r6);
            if (r2 == true) goto L20;
            if (Character.isSurrogate(r3) == false) goto L25;
            if (Character.isHighSurrogate(r3) == true) goto L28;
            r2 = true;
            goto L10
        L28:
            return -1;
        L25:
            r7 = r7 - 1;
            goto L10
        L20:
            if (Character.isHighSurrogate(r3) == false) goto L21;
            r7 = r7 - 1;
            goto L9
        L21:
            return -1;
        L14:
            if (r2 == false) goto L16;
            return -1;
        L16:
            return 0;
        L11:
            return r6;
        L30:
            return -1;
        }

        static int b(CharSequence r6, int r7, int r8) {
            int r0 = r6.length();
            if (r7 < 0) goto L29;
            if (r0 < r7) goto L29;
            if (r8 >= 0) goto L9;
            return -1;
        L9:
            boolean r3 = false;
        L10:
            if (r8 == 0) goto L11;
            if (r7 >= r0) goto L13;
            char r4 = r6.charAt(r7);
            if (r3 == true) goto L19;
            if (Character.isSurrogate(r4) == false) goto L24;
            if (Character.isLowSurrogate(r4) == true) goto L27;
            r7 = r7 + 1;
            r3 = true;
            goto L10
        L27:
            return -1;
        L24:
            r8 = r8 - 1;
            r7 = r7 + 1;
            goto L10
        L19:
            if (Character.isLowSurrogate(r4) == false) goto L20;
            r8 = r8 - 1;
            r7 = r7 + 1;
            goto L9
        L20:
            return -1;
        L13:
            if (r3 == false) goto L15;
            return -1;
        L15:
            return r0;
        L11:
            return r7;
        L29:
            return -1;
        }
    }

    @AnyThread
    @RestrictTo
    public static class b implements EmojiCompat.d {
        private static final ThreadLocal<StringBuilder> b = null;
        private final TextPaint a;

        static {
            b = new ThreadLocal();
        }

        b() {
            TextPaint r0 = new TextPaint();
            this.a = r0;
            r0.setTextSize(10.0f);
        }

        private static StringBuilder b() {
            ThreadLocal<StringBuilder> r0 = b;
            if (r0.get() != null) goto L6;
            r0.set(new StringBuilder());
        L6:
            return r0.get();
        }

        @Override // androidx.emoji2.text.EmojiCompat.d
        public boolean a(@NonNull CharSequence r4, int r5, int r6, int r7) {
            int r0 = Build.VERSION.SDK_INT;
            if (r0 >= 23) goto L6;
            if (r7 <= r0) goto L6;
            return false;
        L6:
            StringBuilder r8 = b();
            r8.setLength(0);
        L7:
            if (r5 >= r6) goto L10;
            r8.append(r4.charAt(r5));
            r5 = r5 + 1;
            goto L7
        L10:
            return androidx.core.graphics.g.a(this.a, r8.toString());
        }
    }

    static final class c {
        private int a;
        private final j.a b;
        private j.a c;
        private j.a d;
        private int e;
        private int f;
        private final boolean g;
        private final int[] h;

        c(j.a r2, boolean r3, int[] r4) {
            this.a = 1;
            this.b = r2;
            this.c = r2;
            this.g = r3;
            this.h = r4;
        }

        private static boolean d(int r1) {
            if (r1 != 65039) goto L5;
            return true;
        L5:
            return false;
        }

        private static boolean f(int r1) {
            if (r1 != 65038) goto L5;
            return true;
        L5:
            return false;
        }

        private int g() {
            this.a = 1;
            this.c = this.b;
            this.f = 0;
            return 1;
        }

        private boolean h() {
            if (this.c.b().j() == false) goto L6;
            return true;
        L6:
            if (d(this.e) == false) goto L9;
            return true;
        L9:
            if (this.g == true) goto L11;
        L16:
            return false;
        L11:
            if (this.h != null) goto L13;
            return true;
        L13:
            int r0 = this.c.b().b(0);
            if (Arrays.binarySearch(this.h, r0) >= 0) goto L16;
            return true;
        }

        int a(int r6) {
            j.a r0 = this.c.a(r6);
            int r2 = 3;
            if (this.a == 2) goto L8;
            if (r0 != null) goto L6;
        L5:
            r2 = g();
        L23:
            this.e = r6;
            return r2;
        L6:
            this.a = 2;
            this.c = r0;
            this.f = 1;
        L7:
            r2 = 2;
            goto L23
        L8:
            if (r0 == null) goto L11;
            this.c = r0;
            this.f++;
            goto L7
        L11:
            if (f(r6) == true) goto L5;
            if (d(r6) == true) goto L7;
            if (this.c.b() == null) goto L5;
            if (this.f == 1) goto L21;
        L22:
            this.d = this.c;
            g();
            goto L23
        L21:
            if (h() == false) goto L5;
            goto L5
        }

        EmojiMetadata b() {
            return this.c.b();
        }

        EmojiMetadata c() {
            return this.d.b();
        }

        boolean e() {
            if (this.a == 2) goto L5;
        L11:
            return false;
        L5:
            if (this.c.b() == null) goto L11;
            if (this.f <= 1) goto L9;
            return true;
        L9:
            if (h() == false) goto L11;
            return true;
        }
    }

    e(@NonNull j r1, @NonNull EmojiCompat.i r2, @NonNull EmojiCompat.d r3, boolean r4, @Nullable int[] r5) {
        this.a = r2;
        this.b = r1;
        this.c = r3;
        this.d = r4;
        this.e = r5;
    }

    private void a(@NonNull Spannable r2, EmojiMetadata r3, int r4, int r5) {
        r2.setSpan(this.a.a(r3), r4, r5, 33);
    }

    private static boolean b(@NonNull Editable r6, @NonNull KeyEvent r7, boolean r8) {
        if (g(r7) == false) goto L5;
        return false;
    L5:
        int r9 = Selection.getSelectionStart(r6);
        int r1 = Selection.getSelectionEnd(r6);
        if (f(r9, r1) == false) goto L8;
        return false;
    L8:
        f[] r2 = (f[]) r6.getSpans(r9, r1, f.class);
        if (r2 != null) goto L11;
    L24:
        return false;
    L11:
        if (r2.length <= 0) goto L24;
        int r3 = r2.length;
        int r4 = 0;
    L13:
        if (r4 >= r3) goto L24;
        f r5 = r2[r4];
        int r10 = r6.getSpanStart(r5);
        int r11 = r6.getSpanEnd(r5);
        if (r8 == false) goto L17;
        if (r10 != r9) goto L17;
    L21:
        r6.delete(r10, r11);
        return true;
    L17:
        if (r8 == true) goto L19;
        if (r11 == r9) goto L21;
    L19:
        if (r9 <= r10) goto L23;
        if (r9 < r11) goto L21;
    L23:
        r4 = r4 + 1;
        goto L13
    }

    static boolean c(@NonNull InputConnection r5, @NonNull Editable r6, @IntRange int r7, @IntRange int r8, boolean r9) {
        if (r6 == null) goto L27;
        if (r5 == null) goto L27;
        if (r7 < 0) goto L27;
        if (r8 < 0) goto L27;
        int r1 = Selection.getSelectionStart(r6);
        int r2 = Selection.getSelectionEnd(r6);
        if (f(r1, r2) == false) goto L12;
        return false;
    L12:
        if (r9 == false) goto L17;
        int r10 = a.a(r6, r1, Math.max(r7, 0));
        int r11 = a.b(r6, r2, Math.max(r8, 0));
        if (r10 == (-1)) goto L16;
        if (r11 == (-1)) goto L16;
    L18:
        f[] r12 = (f[]) r6.getSpans(r10, r11, f.class);
        if (r12 == null) goto L27;
        if (r12.length <= 0) goto L27;
        int r3 = r12.length;
        int r4 = 0;
    L23:
        if (r4 >= r3) goto L25;
        f r13 = r12[r4];
        int r14 = r6.getSpanStart(r13);
        int r15 = r6.getSpanEnd(r13);
        r10 = Math.min(r14, r10);
        r11 = Math.max(r15, r11);
        r4 = r4 + 1;
        goto L23
    L25:
        int r16 = Math.max(r10, 0);
        int r17 = Math.min(r11, r6.length());
        r5.beginBatchEdit();
        r6.delete(r16, r17);
        r5.endBatchEdit();
        return true;
    L16:
        return false;
    L17:
        r10 = Math.max(r1 - r7, 0);
        r11 = Math.min(r2 + r8, r6.length());
    L27:
        return false;
    }

    static boolean d(@NonNull Editable r3, int r4, @NonNull KeyEvent r5) {
        if (r4 != 67) goto L5;
        boolean r6 = b(r3, r5, false);
    L9:
        if (r6 == false) goto L12;
        MetaKeyKeyListener.adjustMetaAfterKeypress(r3);
        return true;
    L12:
        return false;
    L5:
        if (r4 == 112) goto L7;
        r6 = false;
        goto L9
    L7:
        r6 = b(r3, r5, true);
        goto L9
    }

    private boolean e(CharSequence r3, int r4, int r5, EmojiMetadata r6) {
        if (r6.d() != 0) goto L6;
        r6.k(this.c.a(r3, r4, r5, r6.h()));
    L6:
        if (r6.d() != 2) goto L8;
        return true;
    L8:
        return false;
    }

    private static boolean f(int r1, int r2) {
        if (r1 == (-1)) goto L8;
        if (r2 == (-1)) goto L8;
        if (r1 != r2) goto L8;
        return false;
    L8:
        return true;
    }

    private static boolean g(@NonNull KeyEvent r0) {
        return !KeyEvent.metaStateHasNoModifiers(r0.getMetaState());
    }

    CharSequence h(@NonNull CharSequence r10, @IntRange int r11, @IntRange int r12, @IntRange int r13, boolean r14) {
        boolean r0 = r10 instanceof k;
        if (r0 == false) goto L5;
        ((k) r10).a();
    L5:
        Spannable r1 = null;
        if (r0 == false) goto L81;
    L15:
        r1 = (Spannable) r10;     // Catch: Throwable -> L77
    L17:
        if (r1 == null) goto L28;
        f[] r3 = (f[]) r1.getSpans(r11, r12, f.class);     // Catch: Throwable -> L77
        if (r3 == null) goto L28;
        if (r3.length <= 0) goto L28;
        int r4 = r3.length;     // Catch: Throwable -> L77
        int r5 = 0;
    L23:
        if (r5 >= r4) goto L28;
        f r6 = r3[r5];     // Catch: Throwable -> L77
        int r7 = r1.getSpanStart(r6);     // Catch: Throwable -> L77
        int r8 = r1.getSpanEnd(r6);     // Catch: Throwable -> L77
        if (r7 == r12) goto L27;
        r1.removeSpan(r6);     // Catch: Throwable -> L77
    L27:
        r11 = Math.min(r7, r11);     // Catch: Throwable -> L77
        r12 = Math.max(r8, r12);     // Catch: Throwable -> L77
        r5 = r5 + 1;     // Catch: Throwable -> L77
    L28:
        if (r11 != r12) goto L30;
    L74:
        if (r0 == false) goto L76;
        ((k) r10).d();
    L76:
        return r10;
    L30:
        if (r11 >= r10.length()) goto L74;
        if (r13 == Integer.MAX_VALUE) goto L36;
        if (r1 == null) goto L36;
        r13 = r13 - ((f[]) r1.getSpans(0, r1.length(), f.class)).length;     // Catch: Throwable -> L77
    L36:
        c r9 = new c(this.b.f(), this.d, this.e);     // Catch: Throwable -> L77
        Spannable r2 = r1;
        int r15 = Character.codePointAt(r10, r11);     // Catch: Throwable -> L77
        int r16 = 0;
    L37:
        int r17 = r11;
    L38:
        if (r11 >= r12) goto L60;
        if (r16 >= r13) goto L60;
        int r18 = r9.a(r15);     // Catch: Throwable -> L77
        if (r18 != 1) goto L43;
        r17 = r17 + Character.charCount(Character.codePointAt(r10, r17));     // Catch: Throwable -> L77
        if (r17 >= r12) goto L59;
        r15 = Character.codePointAt(r10, r17);     // Catch: Throwable -> L77
    L59:
        r11 = r17;
        goto L38
    L43:
        if (r18 != 2) goto L45;
        r11 = r11 + Character.charCount(r15);     // Catch: Throwable -> L77
        if (r11 >= r12) goto L38;
        r15 = Character.codePointAt(r10, r11);     // Catch: Throwable -> L77
        goto L38
    L45:
        if (r18 != 3) goto L38;
        if (r14 == true) goto L50;
        if (e(r10, r17, r11, r9.c()) == true) goto L37;
    L50:
        if (r2 != null) goto L52;
        r2 = new SpannableString(r10);     // Catch: Throwable -> L77
    L52:
        a(r2, r9.c(), r17, r11);     // Catch: Throwable -> L77
        r16 = r16 + 1;     // Catch: Throwable -> L77
    L60:
        CharSequence r19 = r2;
        r19 = r2;
        if (r9.e() == false) goto L69;
        if (r16 >= r13) goto L69;
        if (r14 == true) goto L66;
        r19 = r2;
        if (e(r10, r17, r11, r9.b()) == true) goto L69;
    L66:
        if (r2 != null) goto L68;
        r2 = new SpannableString(r10);     // Catch: Throwable -> L77
    L68:
        a(r2, r9.b(), r17, r11);     // Catch: Throwable -> L77
        r19 = r2;
    L77:
        th = move-exception;
        if (r0 == false) goto L80;
        ((k) r10).d();
    L80:
        throw th;
    L69:
        if (r19 != null) goto L71;
        r19 = r10;
    L71:
        if (r0 == false) goto L73;
        ((k) r10).d();
    L73:
        return r19;
    L81:
        if ((r10 instanceof Spannable) == true) goto L15;
        if ((r10 instanceof Spanned) == false) goto L17;
        if (((Spanned) r10).nextSpanTransition(r11 - 1, r12 + 1, f.class) > r12) goto L17;
        r1 = new SpannableString(r10);     // Catch: Throwable -> L77
        goto L17
    }
}
