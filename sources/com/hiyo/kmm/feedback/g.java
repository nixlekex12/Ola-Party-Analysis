package com.hiyo.kmm.feedback;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public interface g {

    @Metadata
    public static final class a {
        public static /* synthetic */ void a(g r0, long r1, Function0 r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 1) == 0) goto L6;
            r1 = 0;
        L6:
            r0.a(r1, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: execute");
        }
    }

    void a(long r1, @NotNull Function0<Unit> r3);
}
