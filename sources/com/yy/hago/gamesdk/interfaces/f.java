package com.yy.hago.gamesdk.interfaces;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata
public interface f {

    @Metadata
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(f r6, String r7, long r8, String r10, Map r11, int r12, Object r13) {
            if (r13 != null) goto L9;
            if ((r12 & 8) == 0) goto L6;
            r11 = new LinkedHashMap();
        L6:
            r6.a(r7, r8, r10, r11);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportEvent");
        }
    }

    void a(@NotNull String r1, long r2, @NotNull String r4, @Nullable Map<String, ? extends Object> r5);
}
