package com.yy.game.module.gameroom.barrageview;

import androidx.fragment.app.FragmentActivity;
import com.google.gson.annotations.SerializedName;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a0;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.helper.GameModeHelper;
import com.yy.hiyo.game.service.bean.j;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class e extends com.yy.game.gamemodule.base.ui.a implements com.yy.game.module.gameroom.barrageview.b {
    private com.yy.game.module.gameroom.barrageview.d b;
    private com.yy.game.module.gameroom.barrageview.c c;
    private GameInfo d;
    private List<String> f;
    private com.yy.game.module.gameroom.barrageview.a g;

    class a implements com.yy.game.module.gameroom.barrageview.d.b {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // com.yy.game.module.gameroom.barrageview.d.b
        public void a() {
            e.tO(this.a, false);
        }
    }

    class b implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ e b;

        b(e r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.uO(this.b) != null) goto L5;
            e r0 = this.b;
            FragmentActivity r2 = r0.getActivity();
            e r3 = this.b;
            e.vO(r0, new com.yy.game.module.gameroom.barrageview.c(r2, r3, e.wO(r3)));
            e.uO(this.b).p(e.wO(this.b));
        L5:
            e.uO(this.b).q(this.a);
            com.yy.game.module.gameroom.barrageview.c r1 = e.uO(this.b);
            if (e.xO(this.b) == null) goto L8;
            String r4 = e.xO(this.b).getGid();
        L9:
            r1.o(r4);
            e.yO(this.b).A(e.uO(this.b));
            return;
        L8:
            r4 = "";
            goto L9
        }
    }

    class c implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ e b;

        class a implements Runnable {
            final /* synthetic */ d a;
            final /* synthetic */ c b;

            a(c r1, d r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                e.zO(this.b.b).V((int) this.a.a);
            }
        }

        c(e r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.l("MessageBarrageViewController", "updateBarrageViewPosition json:%s", new Object[]{this.a});
            if (p1.G(this.a) == false) goto L8;
            d r0 = (d) com.yy.base.utils.json.a.j(this.a, d.class);
            if (r0 == null) goto L9;
            u.W(new a(this, r0));
            return;
        L9:
            return;
        }
    }

    public static class d {

        @SerializedName("barrageMarginTop")
        public double a;

        public d() {
        }
    }

    public e(com.yy.game.module.gameroom.barrageview.a r1, com.yy.framework.core.m r2) {
        super(r1, r2);
        this.g = r1;
    }

    private void AO() {
        com.yy.game.module.gameroom.barrageview.c r0 = this.c;
        if (r0 == null) goto L6;
        r0.k();
        return;
    }

    private void EO(boolean r2) {
        u.W(new b(this, r2));
    }

    static /* synthetic */ void tO(e r0, boolean r1) {
        r0.EO(r1);
    }

    static /* synthetic */ com.yy.game.module.gameroom.barrageview.c uO(e r0) {
        return r0.c;
    }

    static /* synthetic */ com.yy.game.module.gameroom.barrageview.c vO(e r0, com.yy.game.module.gameroom.barrageview.c r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ List wO(e r0) {
        return r0.f;
    }

    static /* synthetic */ GameInfo xO(e r0) {
        return r0.d;
    }

    static /* synthetic */ h yO(e r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ com.yy.game.module.gameroom.barrageview.d zO(e r0) {
        return r0.b;
    }

    public com.yy.game.module.gameroom.barrageview.d BO(GameInfo r3) {
        if (r3 != null) goto L5;
        m.w("MessageBarrageViewController", "create MessageBarrageView with gameInfo is null", new Object[0]);
        return null;
    L5:
        this.d = r3;
        if (this.b != null) goto L8;
        this.b = new com.yy.game.module.gameroom.barrageview.d(this.mContext);
    L8:
        this.b.W(r3.isQuickNews());
        this.b.setCallback(new a(this));
        return this.b;
    }

    public void CO(List<String> r4) {
        ArrayList r0 = new ArrayList();
        if (r4 != null) goto L5;
    L8:
        this.f = r0;
        com.yy.game.module.gameroom.barrageview.c r5 = this.c;
        if (r5 == null) goto L12;
        r5.p(r0);
        return;
    L12:
        return;
    L5:
        if (r4.size() <= 5) goto L7;
        r4 = r4.subList(0, 5);
    L7:
        r0.addAll(r4);
        goto L8
    }

    public void DO() {
        EO(true);
    }

    public void FO(String r2) {
        u.q(new c(this, r2));
    }

    @Override // com.yy.game.module.gameroom.barrageview.b
    public void S2(String r7) {
        if (this.d != null) goto L5;
        return;
    L5:
        com.yy.game.module.gameroom.barrageview.a r0 = this.g;
        if (r0 == null) goto L21;
        r0.t(r7);
        GameInfo r1 = this.d;
        if (r1 != null) goto L10;
        return;
    L10:
        if (GameModeHelper.isTeamMode(r1) == false) goto L12;
        return;
    L12:
        if (GameModeHelper.is2V2Mode(this.d) == true) goto L24;
        UserInfoKS r2 = ((g0) getServiceManager().U(g0.class)).u3(com.yy.appbase.account.b.n());
        if (r2 != null) goto L16;
        return;
    L16:
        if (r2.ver <= 0) goto L26;
        com.yy.game.module.gameroom.barrageview.d r3 = this.b;
        if (r3 == null) goto L27;
        r3.U(r2.avatar, r7, -1);
        return;
    L27:
        return;
    L26:
        return;
    L24:
        return;
    }

    @Override // com.yy.game.module.gameroom.barrageview.b
    public void ci() {
        this.c = null;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r1) {
        super.onWindowDetach(r1);
        if (this.mDialogLinkManager == null) goto L6;
        a0.a(getActivity());
        this.mDialogLinkManager.a();
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(AbstractWindow r1) {
        super.onWindowHidden(r1);
        AO();
    }

    @Override // com.yy.game.module.gameroom.barrageview.b
    public j s() {
        com.yy.game.module.gameroom.barrageview.a r0 = this.g;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.s();
    }
}
