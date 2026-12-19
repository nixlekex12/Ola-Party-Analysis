package com.yy.hiyo.game.service;

import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.ihago.room.api.relationchainrrec.GroupInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public interface q extends com.hgrouter.service.b {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(q r1, String r2, String r3, com.yy.appbase.callback.b r4, int r5, Object r6) {
            if (r6 != null) goto L12;
            if ((r5 & 2) == 0) goto L7;
            r3 = null;
        L7:
            if ((r5 & 4) == 0) goto L9;
            r4 = null;
        L9:
            r1.ej(r2, r3, r4);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: jumpToRankH5");
        }
    }

    void R7(@Nullable String r1, @Nullable com.yy.appbase.callback.b<Boolean> r2);

    void Sa(@NotNull String r1, @NotNull Function1<? super Integer, Unit> r2);

    void ej(@NotNull String r1, @Nullable String r2, @Nullable com.yy.appbase.callback.b<Boolean> r3);

    void ob(long r1, @NotNull String r3, @Nullable com.yy.appbase.callback.b<Integer> r4);

    void wG(@NotNull String r1, @Nullable com.yy.appbase.callback.b<List<GroupInfo>> r2);

    void zi(long r1, @NotNull String r3, @Nullable com.yy.appbase.callback.b<Integer> r4);
}
