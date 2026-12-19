package com.hgrouter.yyuri.handler;

import com.hgrouter.yyuri.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface a {

    /* JADX INFO: renamed from: com.hgrouter.yyuri.handler.a$a, reason: collision with other inner class name */
    public static final class C0481a {
        public static /* synthetic */ void a(a r0, c r1, boolean r2, Object r3, int r4, Object r5) {
            if (r5 != null) goto L12;
            if ((r4 & 2) == 0) goto L7;
            r2 = false;
        L7:
            if ((r4 & 4) == 0) goto L9;
            r3 = null;
        L9:
            r0.a(r1, r2, r3);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handle");
        }
    }

    void a(@NotNull c r1, boolean r2, @Nullable Object r3);

    boolean b();
}
