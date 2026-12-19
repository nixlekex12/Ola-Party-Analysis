package com.yy.appbase.common.event;

import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface d {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ boolean a(d r0, com.yy.appbase.common.event.a r1, Map r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L7;
            r2 = null;
        L7:
            return r0.interceptEvent(r1, r2);
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: interceptEvent");
        }
    }

    boolean interceptEvent(@NotNull com.yy.appbase.common.event.a r1, @Nullable Map<String, ? extends Object> r2);
}
