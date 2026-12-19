package com.yy.hiyo.channel.base.service.channelzone;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.hiyo.channel.base.service.channelzone.a$a, reason: collision with other inner class name */
    public static final class C1213a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(a r1, Function2 r2, Function2 r3, int r4, Object r5) {
            if (r5 != null) goto L12;
            if ((r4 & 1) == 0) goto L7;
            r2 = null;
        L7:
            if ((r4 & 2) == 0) goto L9;
            r3 = null;
        L9:
            r1.A(r2, r3);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestBbsRedPoints");
        }
    }

    void A(@Nullable Function2<? super Long, ? super Long, Unit> r1, @Nullable Function2<? super Long, ? super String, Unit> r2);

    void Ja(long r1);

    @NotNull
    ChannelZoneModuleData M();

    long Zc();
}
