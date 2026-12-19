package com.hiyo.grace;

import com.hiyo.grace.r0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public interface s0<T, F extends r0<?>> {

    @Metadata
    public interface a {

        /* JADX INFO: renamed from: com.hiyo.grace.s0$a$a, reason: collision with other inner class name */
        @Metadata
        public static final class C0498a {

            @NotNull
            private String a;

            @Nullable
            private Request.c b;

            @Nullable
            private String c;

            @JvmOverloads
            public C0498a(@NotNull String r8, @Nullable Request.c r9) {
                Intrinsics.checkNotNullParameter(r8, "host");
                this(r8, r9, null, 4, null);
            }

            @JvmOverloads
            public C0498a(@NotNull String r2, @Nullable Request.c r3, @Nullable String r4) {
                Intrinsics.checkNotNullParameter(r2, "host");
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            public /* synthetic */ C0498a(String r1, Request.c r2, String r3, int r4, DefaultConstructorMarker r5) {
                if ((r4 & 4) == 0) goto L5;
                r3 = null;
            L5:
                this(r1, r2, r3);
            }

            @Nullable
            public final String a() {
                return this.c;
            }

            @NotNull
            public final String b() {
                return this.a;
            }

            @Nullable
            public final Request.c c() {
                return this.b;
            }
        }

        @Nullable
        <T> s0<T, ? extends r0<?>> a(@NotNull u r1, @NotNull r0<?> r2);

        @NotNull
        List<r0<?>> b(@NotNull u r1);

        @Nullable
        r0<?> c(@NotNull u r1, @NotNull String r2);
    }

    void a(@NotNull u r1, @NotNull F r2, int r3, @Nullable List<String> r4);

    @NotNull
    m0<T> b(@NotNull u r1, @NotNull F r2, @Nullable Object r3);

    void c(@NotNull u r1, @NotNull F r2);

    void d(@NotNull u r1, @NotNull F r2, @Nullable Object r3);

    void e(@NotNull u r1, @NotNull F r2, @NotNull String r3);
}
