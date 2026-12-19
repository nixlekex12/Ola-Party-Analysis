package com.yy.hiyo.mvp.base;

import com.squareup.wire.AndroidMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface k {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(k r7, AndroidMessage r8, String r9, Function2 r10, String r11, kotlin.jvm.functions.n r12, Function2 r13, int r14, Object r15) {
            if (r15 != null) goto L24;
            if ((r14 & 2) == 0) goto L6;
            r9 = "";
        L6:
            String r2 = r9;
            if ((r14 & 4) == 0) goto L9;
            Function2 r3 = null;
        L11:
            if ((r14 & 8) == 0) goto L13;
            r11 = r8.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(r11, "proto.javaClass.simpleName");
        L13:
            String r4 = r11;
            if ((r14 & 16) == 0) goto L16;
            kotlin.jvm.functions.n r5 = null;
        L18:
            if ((r14 & 32) == 0) goto L20;
            Function2 r6 = null;
        L21:
            r7.a(r8, r2, r3, r4, r5, r6);
            return;
        L20:
            r6 = r13;
            goto L21
        L16:
            r5 = r12;
            goto L18
        L9:
            r3 = r10;
            goto L11
        L24:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendHttp");
        }
    }

    <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> void a(@NotNull REQ r1, @NotNull String r2, @Nullable Function2<? super REQ, ? super REQ, Boolean> r3, @NotNull String r4, @Nullable kotlin.jvm.functions.n<? super RES, ? super Long, ? super String, Unit> r5, @Nullable Function2<? super Long, ? super String, Unit> r6);
}
