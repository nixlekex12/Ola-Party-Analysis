package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service;

import com.yy.appbase.service.x;
import com.yy.hiyo.mvp.base.j;
import java.util.List;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import net.ihago.ymicro.api.interactivegamematch.MatchNotify;
import net.ihago.ymicro.api.interactivegamematch.UserInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends x<WorldFightingData> {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(b r7, long r8, String r10, String r11, String r12, Function1 r13, int r14, Object r15) {
            if (r15 != null) goto L9;
            if ((r14 & 16) == 0) goto L6;
            r13 = null;
        L6:
            r7.wF(r8, r10, r11, r12, r13);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestAcceptInvite");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void b(b r0, String r1, String r2, Function1 r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 4) == 0) goto L6;
            r3 = null;
        L6:
            r0.VD(r1, r2, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestPlayInfo");
        }
    }

    void Oe(long r1, @Nullable Function2<? super Boolean, ? super String, Unit> r3);

    void VD(@NotNull String r1, @NotNull String r2, @Nullable Function1<? super com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.a, Unit> r3);

    @NotNull
    j<MatchNotify> gL();

    void im(@NotNull String r1, @Nullable Function1<? super List<Triple<Long, Integer, Boolean>>, Unit> r2);

    void k7(@Nullable Function2<? super Boolean, ? super Integer, Unit> r1);

    void nw(@NotNull Function1<? super List<UserInfo>, Unit> r1);

    void oL(long r1, @NotNull String r3, @NotNull String r4, int r5);

    void vl(@Nullable Function1<? super Integer, Unit> r1);

    void wF(long r1, @NotNull String r3, @NotNull String r4, @NotNull String r5, @Nullable Function1<? super Boolean, Unit> r6);
}
