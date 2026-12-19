package com.yy.hiyo.channel.plugins.party3d.virtualaction;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.engine.cocos.GameMetaBoltHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MateBoltPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a j = null;

    @Nullable
    private com.yy.hiyo.virtualmetaboltbase.c h;

    @NotNull
    private final j1 i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.virtualmetaboltbase.b {
        final /* synthetic */ MateBoltPresenter a;
        final /* synthetic */ com.yy.hiyo.virtualmetaboltbase.b b;

        public static final class a implements com.yy.appbase.common.c {
            final /* synthetic */ MateBoltPresenter a;

            a(MateBoltPresenter r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.common.c
            public void onFinish() {
                MateBoltPresenter.kf(this.a);
            }
        }

        b(MateBoltPresenter r1, com.yy.hiyo.virtualmetaboltbase.b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.virtualmetaboltbase.b
        public void a(@Nullable com.yy.hiyo.virtualmetaboltbase.c r4) {
            m.l("MateBoltPresenter", "initMetaBolt getMetaBoltManager", new Object[0]);
            this.a.yf(r4);
            com.yy.hiyo.virtualmetaboltbase.c r5 = this.a.pf();
            if (r5 == null) goto L5;
            r5.k(new a(this.a));
        L5:
            MateBoltPresenter.mf(this.a);
            this.b.a(this.a.pf());
            if (this.a.pf() == null) goto L9;
            MateBoltPresenter.lf(this.a);
            return;
        }
    }

    static {
        j = new a(null);
    }

    public MateBoltPresenter() {
        this.i = new com.yy.hiyo.channel.plugins.party3d.virtualaction.a(this);
    }

    private final boolean Af() {
        GameInfo r0 = ((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class)).em(cf());
        if (r0 != null) goto L5;
        return false;
    L5:
        if (com.yy.hiyo.game.framework.engine.d.h(r0.gid) != 1) goto L9;
        return true;
    L9:
        return false;
    }

    public static /* synthetic */ void jf(MateBoltPresenter r0, List r1) {
        xf(r0, r1);
    }

    public static final /* synthetic */ void kf(MateBoltPresenter r0) {
        r0.vf();
    }

    public static final /* synthetic */ void lf(MateBoltPresenter r0) {
        r0.wf();
    }

    public static final /* synthetic */ void mf(MateBoltPresenter r0) {
        r0.zf();
    }

    private final void tf() {
        if (Af() == false) goto L6;
        m.l("MateBoltPresenter", "initMetaBoltMsgHandler useSingle", new Object[0]);
        return;
    L6:
        m.l("MateBoltPresenter", "initMetaBoltMsgHandler", new Object[0]);
        GameMetaBoltHandler.a r1 = GameMetaBoltHandler.Companion;     // Catch: Exception -> L11
        Object r0 = GameMetaBoltHandler.class.newInstance();     // Catch: Exception -> L11
        if ((r0 instanceof com.yy.hiyo.game.utils.c.b) == false) goto L16;
        ((com.yy.hiyo.game.utils.c.b) r0).initHandler("GAME_TO_APP_HANDLER");     // Catch: Exception -> L11
        return;
    L16:
        return;
    L11:
        e = move-exception;
        e.printStackTrace();
    }

    private final void uf() {
        if (Af() == false) goto L6;
        m.l("MateBoltPresenter", "initMsgRegister useSingle", new Object[0]);
        return;
    L6:
        m.l("MateBoltPresenter", "initMsgRegister", new Object[0]);
        ((com.yy.hiyo.virtualmetaboltbase.d) ServiceManagerProxy.getService(com.yy.hiyo.virtualmetaboltbase.d.class)).initMsgRegister("APP_TO_GAME_HANDLER");
    }

    private final void vf() {
        zf();
    }

    private final void wf() {
        m.l("MateBoltPresenter", "registerSeatChange", new Object[0]);
        getChannel().T2().o2(this.i);
    }

    private static final void xf(MateBoltPresenter r0, List r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.zf();
    }

    private final void zf() {
        m.l("MateBoltPresenter", "seat update", new Object[0]);
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = getChannel().T2().Af().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.add(Long.valueOf(((m1) r1.next()).b));
        goto L4
    L6:
        com.yy.hiyo.virtualmetaboltbase.c r2 = this.h;
        if (r2 == null) goto L11;
        r2.a(r0);
        return;
    }

    public final void nf(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "sessionId");
        com.yy.hiyo.virtualmetaboltbase.c r0 = this.h;
        if (r0 == null) goto L5;
        r0.release();
    L5:
        this.h = null;
        ((com.yy.hiyo.virtualmetaboltbase.e) ServiceManagerProxy.getService(com.yy.hiyo.virtualmetaboltbase.e.class)).g7(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        getChannel().T2().Q6(this.i);
    }

    @Nullable
    public final com.yy.hiyo.virtualmetaboltbase.c pf() {
        return this.h;
    }

    public final void qf() {
        ((com.yy.hiyo.virtualmetaboltbase.e) ServiceManagerProxy.getService(com.yy.hiyo.virtualmetaboltbase.e.class)).Sv();
    }

    public final void rf(@NotNull com.yy.hiyo.virtualmetaboltbase.b r6) {
        Intrinsics.checkNotNullParameter(r6, "callback");
        m.l("MateBoltPresenter", "initMetaBolt", new Object[0]);
        if (this.h == null) goto L6;
        m.l("MateBoltPresenter", "initMetaBolt metaBoltManager not null", new Object[0]);
        r6.a(this.h);
        return;
    L6:
        byte[] r0 = getChannel().D3().E8().getTokenInfo().b();
        if (r0 == null) goto L17;
        String r1 = new String(r0, kotlin.text.b.b);
        GameInfo r2 = ((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class)).em(cf());
        com.yy.hiyo.virtualmetaboltbase.e r3 = (com.yy.hiyo.virtualmetaboltbase.e) ServiceManagerProxy.getService(com.yy.hiyo.virtualmetaboltbase.e.class);
        StringBuilder r4 = new StringBuilder();
        r4.append(e());
        if (r2 == null) goto L11;
        String r5 = r2.gid;
    L12:
        if (r5 != null) goto L14;
        r5 = "";
    L15:
        r4.append(r5);
        r3.ba(r4.toString(), r1, new b(this, r6));
        return;
    L14:
        Intrinsics.checkNotNullExpressionValue(r5, "gameInfo?.gid ?: \"\"");
        goto L15
    L11:
        r5 = null;
        goto L12
    }

    public final void sf() {
        tf();
        uf();
    }

    public final void yf(@Nullable com.yy.hiyo.virtualmetaboltbase.c r1) {
        this.h = r1;
    }
}
