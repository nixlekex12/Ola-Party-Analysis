package com.hiyo.netlibbase.dns;

import com.hiyo.grace.common.RedirectHostManager;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public abstract class b {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final kotlinx.atomicfu.a b = null;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        public final boolean a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "host");
            return RedirectHostManager.d(r2);
        }
    }

    static {
        a = new a(null);
        b = kotlinx.atomicfu.b.a(false);
    }

    public b() {
    }
}
