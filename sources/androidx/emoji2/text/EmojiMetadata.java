package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.annotation.AnyThread;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
@AnyThread
@RequiresApi
@RestrictTo
public class EmojiMetadata {
    private static final ThreadLocal<androidx.emoji2.text.flatbuffer.a> d = null;
    private final int a;

    @NonNull
    private final j b;
    private volatile int c;

    @Retention(RetentionPolicy.SOURCE)
    public @interface HasGlyph {
    }

    static {
        d = new ThreadLocal();
    }

    EmojiMetadata(@NonNull j r1, @IntRange int r2) {
        this.b = r1;
        this.a = r2;
    }

    private androidx.emoji2.text.flatbuffer.a g() {
        ThreadLocal<androidx.emoji2.text.flatbuffer.a> r0 = d;
        androidx.emoji2.text.flatbuffer.a r1 = r0.get();
        if (r1 != null) goto L5;
        r1 = new androidx.emoji2.text.flatbuffer.a();
        r0.set(r1);
    L5:
        this.b.d().j(r1, this.a);
        return r1;
    }

    public void a(@NonNull Canvas r10, float r11, float r12, @NonNull Paint r13) {
        Typeface r0 = this.b.g();
        Typeface r1 = r13.getTypeface();
        r13.setTypeface(r0);
        int r4 = this.a * 2;
        r10.drawText(this.b.c(), r4, 2, r11, r12, r13);
        r13.setTypeface(r1);
    }

    public int b(int r2) {
        return g().h(r2);
    }

    public int c() {
        return g().i();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int d() {
        return this.c;
    }

    public short e() {
        return g().k();
    }

    public int f() {
        return g().l();
    }

    public short h() {
        return g().m();
    }

    public short i() {
        return g().n();
    }

    public boolean j() {
        return g().j();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void k(boolean r1) {
        if (r1 == false) goto L4;
        int r2 = 2;
    L5:
        this.c = r2;
        return;
    L4:
        r2 = 1;
        goto L5
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append(super.toString());
        r0.append(", id:");
        r0.append(Integer.toHexString(f()));
        r0.append(", codepoints:");
        int r1 = c();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L6;
        r0.append(Integer.toHexString(b(r2)));
        r0.append(" ");
        r2 = r2 + 1;
        goto L3
    L6:
        return r0.toString();
    }
}
