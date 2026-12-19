package com.yy.hiyo.game.framework.growth;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.growth.AbsExperiment;
import com.yy.appbase.growth.d;
import com.yy.appbase.growth.l;
import com.yy.base.env.a;
import com.yy.base.logger.m;
import com.yy.base.utils.e0;
import com.yy.framework.core.y;
import com.yy.hiyo.annotations.GrowthExperimentCreator;
import com.yy.hiyo.game.base.PkMatchInteractionResult;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.game.service.bean.i;
import com.yy.hiyo.game.service.bean.j;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class PkGameInteractionExperiment extends AbsExperiment {
    private boolean l;
    private boolean m;

    @GrowthExperimentCreator
    public static final class PkGameResultExperimentCreator extends d {
        public PkGameResultExperimentCreator() {
        }

        @Override // com.yy.appbase.growth.d
        @NotNull
        protected AbsExperiment p() {
            return new PkGameInteractionExperiment();
        }

        @Override // com.yy.appbase.growth.d
        protected boolean s() {
            return a.c();
        }

        @Override // com.yy.appbase.growth.d
        public boolean t() {
            return true;
        }

        @Override // com.yy.appbase.growth.d
        protected boolean y() {
            return e0.h();
        }
    }

    public PkGameInteractionExperiment() {
        m("PkGameInteractionExperiment");
    }

    private final boolean S(j r5) {
        if (r5 != null) goto L6;
        m.w("PkGameInteractionExperiment", "check hit PkMatchTest fail, gamePlayContext is null", new Object[0]);
        return false;
    L6:
        i r6 = r5.getPkMatchContext();
        if (r6 != null) goto L9;
    L12:
        StringBuilder r2 = new StringBuilder();
        r2.append("check hit PkMatchTest fail, pkContext from: ");
        if (r6 == null) goto L15;
        GameContextDef$JoinFrom r7 = r6.getFrom();
    L16:
        r2.append(r7);
        m.w("PkGameInteractionExperiment", r2.toString(), new Object[0]);
        return false;
    L15:
        r7 = null;
        goto L16
    L9:
        if (r6.getFrom() != GameContextDef$JoinFrom.FROM_HOME) goto L12;
        return e0.h();
    }

    private final boolean T(Message r4) {
        Object r5 = r4.obj;
        j r1 = null;
        if ((r5 instanceof com.yy.game.bean.a) == false) goto L5;
        com.yy.game.bean.a r6 = (com.yy.game.bean.a) r5;
    L6:
        if (r6 == null) goto L8;
        r1 = r6.a();
    L8:
        boolean r0 = S(r1);
        boolean r2 = false;
        if (r0 == true) goto L11;
        return false;
    L11:
        if (r6 != null) goto L13;
    L15:
        boolean r3 = false;
    L16:
        if (r3 == false) goto L18;
        this.m = true;
    L27:
        return true;
    L18:
        if (r6 != null) goto L20;
    L22:
        if (r2 == false) goto L27;
        if (D() == false) goto L26;
        this.m = true;
    L26:
        this.l = true;
        goto L27
    L20:
        if (r6.b() == true) goto L22;
        r2 = true;
        goto L22
    L13:
        if (r6.b() != true) goto L15;
        r3 = true;
        goto L16
    L5:
        r6 = null;
        goto L6
    }

    private final boolean U(Message r2) {
        Object r3 = r2.obj;
        if ((r3 instanceof j) == false) goto L5;
        j r4 = (j) r3;
    L7:
        return S(r4);
    L5:
        r4 = null;
        goto L7
    }

    private final void V(Message r6) {
        Object r7 = r6.obj;
        GameContextDef$JoinFrom r1 = null;
        if ((r7 instanceof j) == false) goto L5;
        j r8 = (j) r7;
    L7:
        if (r8 != null) goto L10;
        m.w("PkGameInteractionExperiment", "handleInit fail, gamePlayContext is null", new Object[0]);
        return;
    L10:
        i r9 = r8.getPkMatchContext();
        if (r9 != null) goto L13;
    L14:
        StringBuilder r3 = new StringBuilder();
        r3.append("handleInit fail, context from: ");
        if (r9 == null) goto L17;
        r1 = r9.getFrom();
    L17:
        r3.append(r1);
        m.w("PkGameInteractionExperiment", r3.toString(), new Object[0]);
        return;
    L13:
        if (r9.getFrom() != GameContextDef$JoinFrom.FROM_HOME) goto L14;
        return;
    L5:
        r8 = null;
        goto L7
    }

    private final PkMatchInteractionResult W(Message r4) {
        PkMatchInteractionResult r0 = null;
        if (e0.h() == true) goto L5;
        m.m("PkGameInteractionExperiment", "handleReturnIm fail, not match PK_GAME_MATCH_TEST", new Object[0]);
        return null;
    L5:
        if (this.l == false) goto L8;
        this.l = false;
        r0 = new PkMatchInteractionResult();
        r0.setAction(1);
    L8:
        if (this.m == false) goto L13;
        this.m = false;
        if (r0 != null) goto L12;
        r0 = new PkMatchInteractionResult();
    L12:
        r0.setPanelOpenType(3);
    L13:
        return r0;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void E(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        if (r3.what != l.g0) goto L6;
        V(r3);
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    @Nullable
    public Object F(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        int r0 = r3.what;
        if (r0 != l.h0) goto L8;
        boolean r4 = U(r3);
    L6:
        return Boolean.valueOf(r4);
    L8:
        if (r0 != l.i0) goto L11;
        r4 = T(r3);
        goto L6
    L11:
        if (r0 == l.j0) goto L13;
        return null;
    L13:
        return W(r3);
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void G(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void I() {
    }
}
