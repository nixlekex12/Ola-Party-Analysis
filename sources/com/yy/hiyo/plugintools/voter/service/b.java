package com.yy.hiyo.plugintools.voter.service;

import com.yy.hiyo.plugintools.voter.data.VoterData;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface b {

    public static final class a {
        public static /* synthetic */ void a(b r0, String r1, boolean r2, int r3, Object r4) {
            if (r4 != null) goto L12;
            if ((r3 & 1) == 0) goto L7;
            r1 = "";
        L7:
            if ((r3 & 2) == 0) goto L9;
            r2 = false;
        L9:
            r0.M1(r1, r2);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reqVoteInfo");
        }
    }

    void M1(@NotNull String r1, boolean r2);

    void U4(@Nullable Function2<? super Integer, ? super String, Unit> r1);

    void d();

    @NotNull
    VoterData getData();

    void h7();

    void i();

    /* JADX INFO: renamed from: if */
    void mo789if(int r1, @NotNull List<Long> r2, long r3, @Nullable Function2<? super Integer, ? super String, Unit> r5);

    void m();

    void p0();

    void p4(boolean r1);

    void q(long r1, @NotNull Function1<? super com.yy.hiyo.plugintools.voter.data.a, Unit> r3);

    void t9(int r1, int r2, boolean r3, long r4, @NotNull String r6, @Nullable List<Long> r7, @Nullable List<String> r8, @Nullable Function2<? super Integer, ? super String, Unit> r9);

    void w4(@Nullable Function2<? super Integer, ? super String, Unit> r1);
}
