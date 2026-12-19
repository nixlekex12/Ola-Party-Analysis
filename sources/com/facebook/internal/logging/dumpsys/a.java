package com.facebook.internal.logging.dumpsys;

import java.io.PrintWriter;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public interface a {

    @NotNull
    public static final C0331a a = null;

    /* JADX INFO: renamed from: com.facebook.internal.logging.dumpsys.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C0331a {
        static final /* synthetic */ C0331a a = null;

        @Nullable
        private static a b;

        static {
            a = new C0331a();
        }

        private C0331a() {
        }

        @Nullable
        public final a a() {
            return b;
        }
    }

    static {
        a = C0331a.a;
    }

    boolean a(@NotNull String r1, @NotNull PrintWriter r2, @Nullable String[] r3);
}
