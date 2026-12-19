package com.yy.game.main.model.gameext;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.GetVoiceChatInviteMsgReq;
import net.ihago.room.api.rrec.GetVoiceChatInviteMsgResp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b {
    private final long a;
    private int b;
    private volatile int c;

    public static final class a extends k<GetVoiceChatInviteMsgResp> {
        a() {
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            m.o();
        }
    }

    public b() {
        this.a = 15000;
    }

    public static /* synthetic */ void a() {
        i();
    }

    private final boolean c(Integer r4) {
        if (r4 == null) goto L8;
        if (r4.intValue() != 1) goto L8;
        return true;
    L8:
        if (r4 == null) goto L13;
        if (r4.intValue() != 4) goto L13;
        return true;
    L13:
        if (r4 != null) goto L16;
    L18:
        return false;
    L16:
        if (r4.intValue() != 7) goto L18;
        return true;
    }

    private final void d() {
        m.o();
        if (this.b <= 4) goto L5;
        return;
    L5:
        if (this.c < 2) goto L9;
        h();
        return;
    }

    private static final void i() {
        GetVoiceChatInviteMsgReq r0 = new GetVoiceChatInviteMsgReq.Builder().build();
        r.o().M(r0, new a());
    }

    public final void b(int r1) {
        if (c(Integer.valueOf(r1)) == true) goto L5;
        return;
    L5:
        if (com.yy.appbase.account.b.u() == false) goto L9;
        this.c++;
        return;
    }

    public final void e(@NotNull GameInfo r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "gameInfo");
        int r3 = r1.getGameMode();
        m.o();
        if (c(Integer.valueOf(r3)) == true) goto L5;
        return;
    L5:
        if (com.yy.appbase.account.b.u() == false) goto L9;
        this.b++;
        d();
        return;
    }

    public final void f(@NotNull GameInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "gameInfo");
        b(r2.getGameMode());
    }

    public final void g(@NotNull GameInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "gameInfo");
        b(r2.getGameMode());
    }

    public final void h() {
        m.o();
        u.X(new com.yy.game.main.model.gameext.a(), this.a);
    }
}
