package com.yy.game.main.moudle.rank;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.game.service.q;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.relationchainrrec.GroupInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements q {
    public a() {
    }

    @Override // com.yy.hiyo.game.service.q
    public void R7(@Nullable String r2, @Nullable com.yy.appbase.callback.b<Boolean> r3) {
        if (r3 == null) goto L5;
        r3.O1(Boolean.FALSE, new Object[0]);
        return;
    }

    @Override // com.yy.hiyo.game.service.q
    public void Sa(@NotNull String r2, @NotNull Function1<? super Integer, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        Intrinsics.checkNotNullParameter(r3, "callback");
        r3.invoke(0);
    }

    @Override // com.yy.hiyo.game.service.q
    public void ej(@NotNull String r1, @Nullable String r2, @Nullable com.yy.appbase.callback.b<Boolean> r3) {
        Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.Notification.CHANNEL_ID);
    }

    @Override // com.yy.hiyo.game.service.q
    public void ob(long r1, @NotNull String r3, @Nullable com.yy.appbase.callback.b<Integer> r4) {
        Intrinsics.checkNotNullParameter(r3, "gid");
        if (r4 == null) goto L6;
        r4.O1(0, new Object[0]);
        return;
    }

    @Override // com.yy.hiyo.game.service.q
    public void wG(@NotNull String r2, @Nullable com.yy.appbase.callback.b<List<GroupInfo>> r3) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        if (r3 == null) goto L6;
        r3.O1(new ArrayList(), new Object[0]);
        return;
    }

    @Override // com.yy.hiyo.game.service.q
    public void zi(long r1, @NotNull String r3, @Nullable com.yy.appbase.callback.b<Integer> r4) {
        Intrinsics.checkNotNullParameter(r3, "gid");
        if (r4 == null) goto L6;
        r4.O1(0, new Object[0]);
        return;
    }
}
