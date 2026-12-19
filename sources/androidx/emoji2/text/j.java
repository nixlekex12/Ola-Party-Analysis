package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.os.o;
import java.io.IOException;
import java.nio.ByteBuffer;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
@AnyThread
@RequiresApi
public final class j {

    @NonNull
    private final androidx.emoji2.text.flatbuffer.b a;

    @NonNull
    private final char[] b;

    @NonNull
    private final a c;

    @NonNull
    private final Typeface d;

    @RestrictTo
    static class a {
        private final SparseArray<a> a;
        private EmojiMetadata b;

        private a() {
            this(1);
        }

        a(int r2) {
            this.a = new SparseArray(r2);
        }

        a a(int r2) {
            SparseArray<a> r0 = this.a;
            if (r0 != null) goto L6;
            return null;
        L6:
            return r0.get(r2);
        }

        final EmojiMetadata b() {
            return this.b;
        }

        void c(@NonNull EmojiMetadata r4, int r5, int r6) {
            a r0 = a(r4.b(r5));
            if (r0 != null) goto L5;
            r0 = new a();
            this.a.put(r4.b(r5), r0);
        L5:
            if (r6 <= r5) goto L7;
            r0.c(r4, r5 + 1, r6);
            return;
        L7:
            r0.b = r4;
        }
    }

    private j(@NonNull Typeface r2, @NonNull androidx.emoji2.text.flatbuffer.b r3) {
        this.d = r2;
        this.a = r3;
        this.c = new a(Segment.SHARE_MINIMUM);
        this.b = new char[r3.k() * 2];
        a(r3);
    }

    private void a(androidx.emoji2.text.flatbuffer.b r6) {
        int r7 = r6.k();
        int r0 = 0;
    L3:
        if (r0 >= r7) goto L5;
        EmojiMetadata r1 = new EmojiMetadata(this, r0);
        Character.toChars(r1.f(), this.b, r0 * 2);
        h(r1);
        r0 = r0 + 1;
        goto L3
    }

    @NonNull
    public static j b(@NonNull Typeface r1, @NonNull ByteBuffer r2) throws IOException {
        o.a("EmojiCompat.MetadataRepo.create");     // Catch: Throwable -> L5
        j r0 = new j(r1, i.b(r2));     // Catch: Throwable -> L5
        o.b();
        return r0;
    L5:
        th = move-exception;
        o.b();
        throw th;
    }

    @NonNull
    @RestrictTo
    public char[] c() {
        return this.b;
    }

    @NonNull
    @RestrictTo
    public androidx.emoji2.text.flatbuffer.b d() {
        return this.a;
    }

    @RestrictTo
    int e() {
        return this.a.l();
    }

    @NonNull
    @RestrictTo
    a f() {
        return this.c;
    }

    @NonNull
    @RestrictTo
    Typeface g() {
        return this.d;
    }

    @RestrictTo
    @VisibleForTesting
    void h(@NonNull EmojiMetadata r5) {
        androidx.core.util.h.h(r5, "emoji metadata cannot be null");
        if (r5.c() <= 0) goto L5;
        boolean r0 = true;
    L6:
        androidx.core.util.h.b(r0, "invalid metadata codepoint length");
        this.c.c(r5, 0, r5.c() - 1);
        return;
    L5:
        r0 = false;
        goto L6
    }
}
