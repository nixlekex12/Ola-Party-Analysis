package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.util.l;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class e<T> {
    private static final b<Object> e = null;
    private final T a;
    private final b<T> b;
    private final String c;
    private volatile byte[] d;

    class a implements b<Object> {
        a() {
        }

        @Override // com.bumptech.glide.load.e.b
        public void a(@NonNull byte[] r1, @NonNull Object r2, @NonNull MessageDigest r3) {
        }
    }

    public interface b<T> {
        void a(@NonNull byte[] r1, @NonNull T r2, @NonNull MessageDigest r3);
    }

    static {
        e = new a();
    }

    private e(@NonNull String r1, @Nullable T r2, @NonNull b<T> r3) {
        this.c = l.b(r1);
        this.a = r2;
        this.b = (b) l.d(r3);
    }

    @NonNull
    public static <T> e<T> a(@NonNull String r1, @Nullable T r2, @NonNull b<T> r3) {
        return new e(r1, r2, r3);
    }

    @NonNull
    private static <T> b<T> b() {
        return (b<T>) e;
    }

    @NonNull
    private byte[] d() {
        if (this.d != null) goto L6;
        this.d = this.c.getBytes(c.a);
    L6:
        return this.d;
    }

    @NonNull
    public static <T> e<T> e(@NonNull String r3) {
        return new e(r3, null, b());
    }

    @NonNull
    public static <T> e<T> f(@NonNull String r2, @NonNull T r3) {
        return new e(r2, r3, b());
    }

    @Nullable
    public T c() {
        return this.a;
    }

    public boolean equals(Object r2) {
        if ((r2 instanceof e) == true) goto L5;
        return false;
    L5:
        return this.c.equals(((e) r2).c);
    }

    public void g(@NonNull T r3, @NonNull MessageDigest r4) {
        this.b.a(d(), r3, r4);
    }

    public int hashCode() {
        return this.c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.c + "'}";
    }
}
