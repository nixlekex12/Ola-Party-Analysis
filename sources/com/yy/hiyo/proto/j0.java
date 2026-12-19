package com.yy.hiyo.proto;

import androidx.annotation.AnyThread;
import androidx.annotation.WorkerThread;
import com.squareup.wire.AndroidMessage;
import kotlin.Deprecated;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface j0<REQ extends AndroidMessage<?, ?>, RES extends AndroidMessage<?, ?>> {

    public static final class a {
        public static /* synthetic */ j0 a(j0 r3, boolean r4, d r5, long r6, int r8, Object r9) {
            if (r9 != null) goto L15;
            if ((r8 & 1) == 0) goto L7;
            r4 = true;
        L7:
            if ((r8 & 2) == 0) goto L10;
            r5 = d.c.a(d.c.c(0, 1, null));
        L10:
            if ((r8 & 4) == 0) goto L13;
            r6 = -1;
        L13:
            return r3.b(r4, r5, r6);
        L15:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: options");
        }
    }

    @AnyThread
    @NotNull
    f<RES> a();

    @NotNull
    j0<REQ, RES> b(boolean r1, @NotNull d r2, long r3);

    @Nullable
    Object c(@NotNull kotlin.coroutines.c<? super i0<? extends RES>> r1);

    @NotNull
    j0<REQ, RES> d(@Nullable String r1);

    @Deprecated
    @WorkerThread
    @NotNull
    i0<RES> e();
}
