package com.apm.insight.d;

import androidx.annotation.Nullable;
import com.apm.insight.g;
import com.apm.insight.runtime.p;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static void a(String r1) {
        a(r1, null, null, null);
    }

    public static void a(String r1, @Nullable Map<? extends String, ? extends String> r2, @Nullable Map<String, String> r3, @Nullable g r4) {
        a(r1, r2, r3, null, r4);
    }

    public static void a(final String r10, @Nullable final Map<? extends String, ? extends String> r11, @Nullable final Map<String, String> r12, @Nullable final Map<String, String> r13, @Nullable final g r14) {
        final long r1 = System.currentTimeMillis();
        p.b().a(new AnonymousClass1(r1, r10, r11, r12, r13, r14));     // Catch: Throwable -> L5
        return;
    }
}
