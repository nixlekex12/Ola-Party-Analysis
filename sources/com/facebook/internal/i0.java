package com.facebook.internal;

import android.net.Uri;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class i0 extends d {

    @NotNull
    public static final a c = null;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final Uri a(@NotNull String r4, @Nullable Bundle r5) {
            Intrinsics.checkNotNullParameter(r4, "action");
            if (Intrinsics.c(r4, "oauth") == false) goto L5;
            z0 r6 = z0.a;
            return z0.g(t0.k(), "oauth/authorize", r5);
        L5:
            z0 r0 = z0.a;
            return z0.g(t0.k(), com.facebook.w.x() + "/dialog/" + r4, r5);
        }
    }

    static {
        c = new a(null);
    }

    public i0(@NotNull String r2, @Nullable Bundle r3) {
        Intrinsics.checkNotNullParameter(r2, "action");
        super(r2, r3);
        if (r3 != null) goto L5;
        r3 = new Bundle();
    L5:
        b(c.a(r2, r3));
    }
}
