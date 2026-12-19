package com.hiyo.grace.bridge;

import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class a {

    @NotNull
    public static final C0483a b = null;

    @NotNull
    private final String a;

    /* JADX INFO: renamed from: com.hiyo.grace.bridge.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C0483a {
        private C0483a() {
        }

        public /* synthetic */ C0483a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final a a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "name");
            return new a(r2);
        }
    }

    static {
        b = new C0483a(null);
    }

    public a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        this.a = r2;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final Charset b() {
        Charset r0 = Charset.forName(this.a);
        Intrinsics.checkNotNullExpressionValue(r0, "forName(innerName)");
        return r0;
    }
}
