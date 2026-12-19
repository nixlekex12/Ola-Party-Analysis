package com.yy.hiyo.pk.video.data.model;

import biz.ActivityEntry;
import com.yy.hiyo.pk.video.data.entity.n;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import net.ihago.money.api.pksys.Explain;
import net.ihago.money.api.pksys.StageLv;
import net.ihago.show.api.pk.ConnectInfo;
import net.ihago.show.api.pk.ConnectNotify;
import net.ihago.show.api.pk.PKAnchorEntranceNotify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface i extends c, com.yy.hiyo.pk.video.data.model.a {

    public static final class a {
        public static /* synthetic */ void a(i r0, String r1, int r2, boolean r3, boolean r4, int r5, Object r6) {
            if (r6 != null) goto L9;
            if ((r5 & 8) == 0) goto L6;
            r4 = false;
        L6:
            r0.D(r1, r2, r3, r4);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: searchPkInfoRequest");
        }

        public static /* synthetic */ void b(i r0, int r1, boolean r2, boolean r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 4) == 0) goto L6;
            r3 = false;
        L6:
            r0.N(r1, r2, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendPkInfoRequest");
        }
    }

    void A(@NotNull String r1);

    void D(@NotNull String r1, int r2, boolean r3, boolean r4);

    void E(@NotNull String r1, @Nullable g r2);

    void F(@NotNull String r1, @NotNull String r2, @NotNull String r3, @NotNull com.yy.appbase.callback.b<Long> r4);

    void G(@NotNull String r1, @NotNull List<Long> r2, @NotNull Function1<? super List<StageLv>, Unit> r3);

    void M(long r1, @NotNull String r3, @NotNull String r4, long r5, @NotNull String r7, @NotNull e r8);

    void N(int r1, boolean r2, boolean r3);

    void Q(@NotNull String r1, @NotNull Function2<? super Boolean, ? super com.yy.hiyo.pk.video.data.entity.d, Unit> r2);

    void X(boolean r1);

    void b(@NotNull PKAnchorEntranceNotify r1);

    void d(@NotNull com.yy.hiyo.pk.video.data.entity.c r1);

    void e(@NotNull ConnectNotify r1);

    void g(@NotNull ActivityEntry r1);

    void k(@NotNull String r1, @NotNull Function2<? super com.yy.hiyo.pk.video.data.entity.i, ? super List<com.yy.hiyo.pk.video.data.entity.j>, Unit> r2);

    void n(@NotNull String r1, @NotNull ConnectInfo r2);

    void q(@NotNull String r1, @NotNull Function1<? super List<Explain>, Unit> r2);

    void s(@NotNull String r1);

    void u(@NotNull String r1, @NotNull Function1<? super List<n>, Unit> r2);

    void w(@NotNull String r1, @Nullable String r2, @Nullable com.yy.appbase.callback.b<Boolean> r3);
}
