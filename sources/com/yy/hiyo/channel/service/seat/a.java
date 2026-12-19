package com.yy.hiyo.channel.service.seat;

import com.yy.hiyo.channel.cbase.model.data.WaitingSeatKvoData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.seat.a$a, reason: collision with other inner class name */
    public static final class C1770a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(a r9, long r10, long r12, long r14, com.yy.appbase.callback.b r16, int r17, Object r18) {
            if (r18 != null) goto L10;
            if ((r17 & 8) == 0) goto L6;
            com.yy.appbase.callback.b r8 = null;
        L7:
            r9.Jd(r10, r12, r14, r8);
            return;
        L6:
            r8 = r16;
            goto L7
        L10:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sortQueue");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void b(a r0, com.yy.hiyo.channel.cbase.model.bean.c r1, com.yy.appbase.callback.b r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = null;
        L6:
            r0.qe(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sortQueueTop");
        }
    }

    void A1();

    boolean Jc();

    void Jd(long r1, long r3, long r5, @Nullable com.yy.appbase.callback.b<Boolean> r7);

    void R3(boolean r1);

    void S6(int r1, @Nullable com.yy.appbase.callback.b<Boolean> r2);

    void Tf(@Nullable com.yy.appbase.callback.b<Boolean> r1);

    void l4(long r1, int r3, @Nullable com.yy.appbase.callback.b<Boolean> r4);

    void p1(@Nullable com.yy.appbase.callback.b<Boolean> r1);

    void qe(@NotNull com.yy.hiyo.channel.cbase.model.bean.c r1, @Nullable com.yy.appbase.callback.b<Boolean> r2);

    void re(boolean r1, @NotNull Function1<? super Boolean, Unit> r2);

    @NotNull
    WaitingSeatKvoData t1();

    void y1(@Nullable com.yy.appbase.callback.b<Boolean> r1);
}
