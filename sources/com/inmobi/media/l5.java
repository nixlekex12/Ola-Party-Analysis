package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public interface l5 {

    public static final class a {

        @NotNull
        public final i7 a;
        public final double b;

        public a(@NotNull i7 r2, double r3) {
            Intrinsics.checkNotNullParameter(r2, "logLevel");
            this.a = r2;
            this.b = r3;
        }

        public boolean equals(@Nullable Object r6) {
            if (this != r6) goto L6;
            return true;
        L6:
            if ((r6 instanceof a) == true) goto L8;
            return false;
        L8:
            a r7 = (a) r6;
            if (this.a == r7.a) goto L12;
            return false;
        L12:
            if (Intrinsics.c(Double.valueOf(this.b), Double.valueOf(r7.b)) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + cg.a(this.b);
        }

        @NotNull
        public String toString() {
            return "LoggerConfiguration(logLevel=" + this.a + ", samplingFactor=" + this.b + ')';
        }
    }

    void a();

    void a(@NotNull a r1);

    void a(@NotNull String r1, @NotNull String r2);

    void a(@NotNull String r1, @NotNull String r2, @NotNull Exception r3);

    void a(boolean r1);

    void b();

    void b(@NotNull String r1, @NotNull String r2);

    void c(@NotNull String r1, @NotNull String r2);

    void d(@NotNull String r1, @NotNull String r2);

    void e(@NotNull String r1, @NotNull String r2);
}
