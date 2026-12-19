package com.yy.hiyo.linkmic.data.model;

import com.yy.hiyo.linkmic.data.entity.e;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.n;
import kotlin.jvm.functions.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface b extends com.yy.hiyo.linkmic.data.model.a {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(b r0, String r1, Function2 r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = null;
        L6:
            r0.d(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getJoinMicStatus");
        }
    }

    void A(@NotNull String r1, @Nullable Function2<? super Integer, ? super String, Unit> r2);

    void B(@NotNull String r1, boolean r2, long r3, @NotNull Function2<? super Integer, ? super String, Unit> r5);

    void E(@NotNull String r1, int r2, @NotNull Function2<? super Integer, ? super String, Unit> r3);

    void F(long r1, @NotNull String r3, @NotNull Function2<? super Integer, ? super String, Unit> r4);

    void G(@NotNull String r1, @NotNull String r2, @NotNull Function2<? super Integer, ? super String, Unit> r3);

    void a();

    void d(@NotNull String r1, @Nullable Function2<? super Long, ? super e, Unit> r2);

    void g(@NotNull String r1, long r2, @NotNull o<? super Boolean, ? super List<Long>, ? super Long, ? super List<Long>, Unit> r4, boolean r5);

    void h(@NotNull String r1, int r2);

    void j(@NotNull String r1, long r2, long r4, int r6, @NotNull Function2<? super Integer, ? super String, Unit> r7);

    void o(@NotNull String r1, boolean r2);

    void s(@NotNull String r1, long r2, boolean r4, @NotNull Function2<? super Integer, ? super String, Unit> r5);

    void t(@NotNull String r1, @NotNull String r2, long r3, int r5, @NotNull n<? super Integer, ? super String, ? super Long, Unit> r6);

    void v(@NotNull String r1, long r2, @NotNull Function2<? super Integer, ? super String, Unit> r4);
}
