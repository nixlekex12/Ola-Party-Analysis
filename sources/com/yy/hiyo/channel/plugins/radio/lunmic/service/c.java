package com.yy.hiyo.channel.plugins.radio.lunmic.service;

import biz.UserInfo;
import com.yy.hiyo.channel.plugins.radio.lunmic.data.LoopMicModuleData;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface c extends com.hgrouter.service.b {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(c r0, String r1, n r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = null;
        L6:
            r0.pN(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkWaitingCount");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void b(c r0, String r1, boolean r2, n r3, int r4, Object r5) {
            if (r5 != null) goto L12;
            if ((r4 & 2) == 0) goto L7;
            r2 = false;
        L7:
            if ((r4 & 4) == 0) goto L9;
            r3 = null;
        L9:
            r0.xF(r1, r2, r3);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reqWaitingList");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void c(c r0, String r1, Function2 r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = null;
        L6:
            r0.ww(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopLive");
        }
    }

    void Dx(@NotNull String r1, long r2);

    void J6(@NotNull String r1, @Nullable UserInfo r2);

    void Kt(@NotNull String r1, boolean r2);

    @NotNull
    b LI();

    int NN(@NotNull String r1);

    void Q0(@NotNull String r1);

    void Qu(@NotNull String r1, @Nullable Function2<? super Long, ? super String, Unit> r2);

    @NotNull
    LoopMicModuleData W2(@NotNull String r1);

    void Zg(long r1, @NotNull String r3, @Nullable Function2<? super Long, ? super String, Unit> r4);

    void eK(@NotNull String r1, @Nullable n<? super Long, ? super String, ? super Boolean, Unit> r2);

    void lE(@NotNull List<Long> r1, @NotNull String r2, @Nullable Function2<? super Long, ? super String, Unit> r3);

    void lk(@NotNull String r1, boolean r2, @Nullable Function2<? super Long, ? super String, Unit> r3);

    void pD(@NotNull String r1, @Nullable Function2<? super Long, ? super String, Unit> r2);

    void pN(@NotNull String r1, @Nullable n<? super Long, ? super String, ? super Long, Unit> r2);

    void ww(@NotNull String r1, @Nullable Function2<? super Long, ? super String, Unit> r2);

    void xF(@NotNull String r1, boolean r2, @Nullable n<? super Long, ? super String, ? super com.yy.hiyo.channel.plugins.radio.lunmic.data.b, Unit> r3);
}
