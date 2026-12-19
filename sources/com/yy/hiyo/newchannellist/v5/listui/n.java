package com.yy.hiyo.newchannellist.v5.listui;

import java.util.Map;
import kotlin.collections.j0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface n {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(n r0, com.yy.hiyo.newchannellist.l r1, int r2, Map r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 4) == 0) goto L6;
            r3 = j0.h();
        L6:
            r0.f2(r1, r2, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onItemClick");
        }
    }

    void f2(@NotNull com.yy.hiyo.newchannellist.l r1, int r2, @NotNull Map<String, String> r3);
}
