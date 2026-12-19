package com.yy.game.growth;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.growth.AbsExperiment;
import com.yy.appbase.im.GameMessageModel;
import com.yy.hiyo.annotations.GrowthExperimentCreator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class GamePkInviteExperiment extends AbsExperiment {

    @Nullable
    private j l;

    @Nullable
    private j m;

    @GrowthExperimentCreator
    public static final class GamePkInviteExperimentCreator extends com.yy.appbase.growth.d {
        public GamePkInviteExperimentCreator() {
        }

        @Override // com.yy.appbase.growth.d
        @NotNull
        protected AbsExperiment p() {
            return new GamePkInviteExperiment();
        }

        @Override // com.yy.appbase.growth.d
        protected boolean s() {
            return com.yy.base.env.a.c();
        }

        @Override // com.yy.appbase.growth.d
        public boolean t() {
            return true;
        }

        @Override // com.yy.appbase.growth.d
        protected boolean y() {
            return true;
        }
    }

    public GamePkInviteExperiment() {
    }

    private final void S() {
        if (h() == true) goto L7;
        if (j() == true) goto L7;
    L10:
        if (i() == true) goto L14;
        if (j() == true) goto L14;
        return;
    L14:
        if (this.m != null) goto L18;
        this.m = new b(this);
        return;
    L18:
        return;
    L7:
        if (this.l != null) goto L10;
        this.l = new x(this);
        goto L10
    }

    private final void T(GameMessageModel r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        U(Long.valueOf(r4.getFromUserId()), Long.valueOf(r4.getToUserId()), r4.getGameId());
    }

    private final void U(Long r4, Long r5, String r6) {
        if (r4 == null) goto L8;
        if (r5 == null) goto L9;
        if (r6 == null) goto L10;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60086763").p("function_id", "game_invite_banner_click").p("from_uid", r4.toString()).p("to_uid", r5.toString()).p("game_id", r6));
        return;
    L10:
        return;
    L9:
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void E(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        if (r3.what != com.yy.appbase.growth.l.o) goto L9;
        Object r0 = r3.obj;
        if ((r0 instanceof GameMessageModel) == false) goto L7;
        GameMessageModel r1 = (GameMessageModel) r0;
    L8:
        T(r1);
        goto L9
    L7:
        r1 = null;
    L9:
        S();
        j r2 = this.l;
        if (r2 == null) goto L12;
        r2.a(r3);
    L12:
        j r4 = this.m;
        if (r4 == null) goto L16;
        r4.a(r3);
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    @Nullable
    public Object F(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        return null;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void G(@NotNull com.yy.framework.core.y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void I() {
    }
}
