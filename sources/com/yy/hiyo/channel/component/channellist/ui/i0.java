package com.yy.hiyo.channel.component.channellist.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import net.ihago.money.api.anchorlevel.StatInfo;
import net.ihago.money.api.anchorlevel.StatType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface i0 {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(i0 r0, StatType r1, String r2, Function2 r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 4) == 0) goto L6;
            r3 = null;
        L6:
            r0.a(r1, r2, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchTodayRoomData");
        }
    }

    void a(@NotNull StatType r1, @NotNull String r2, @Nullable Function2<? super String, ? super StatInfo, Unit> r3);
}
