package com.yy.mobile.framework.revenuesdk.baseapi.reporter;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.j0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface b {

    @Metadata
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(b r7, int r8, String r9, long r10, String r12, Map r13, int r14, Object r15) {
            if (r15 != null) goto L9;
            if ((r14 & 16) == 0) goto L6;
            r13 = j0.h();
        L6:
            r7.a(r8, r9, r10, r12, r13);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportReturnCode");
        }
    }

    void a(int r1, @Nullable String r2, long r3, @Nullable String r5, @NotNull Map<String, String> r6);

    void b(@NotNull String r1, @NotNull Map<String, String> r2);

    void e(int r1, @Nullable String r2, @Nullable String r3, long r4);
}
