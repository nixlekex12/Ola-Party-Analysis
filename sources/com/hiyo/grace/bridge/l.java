package com.hiyo.grace.bridge;

import com.hiyo.grace.e0;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class l {

    @NotNull
    public static final a b = null;

    @Nullable
    private final Object a;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final l a(@NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r3, "any");
            Type r0 = e0.a.h(r3.getClass());
            if (r0 != null) goto L6;
            r0 = r3.getClass();
        L6:
            return new l(r0);
        }
    }

    static {
        b = new a(null);
    }

    public l(@Nullable Object r1) {
        this.a = r1;
    }

    @Nullable
    public final Object a() {
        return this.a;
    }
}
