package com.yy.hiyo.channel.plugins.party3d.upgrade;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.j;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.download.version.GameVersion;
import com.yy.hiyo.game.framework.download.version.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class Party3dGameVerUpDatePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a h = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public Party3dGameVerUpDatePresenter() {
    }

    public static /* synthetic */ void jf(Party3dGameVerUpDatePresenter r0) {
        lf(r0);
    }

    private static final void lf(Party3dGameVerUpDatePresenter r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        BaseImMsg r0 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().n0(r4.cf(), r4.e());
        if (r4.isDestroyed() == false) goto L5;
        return;
    L5:
        d1.x("key_party_3d_ver_upgrade_tip" + com.yy.appbase.account.b.n(), System.currentTimeMillis());
        j r5 = ((IPublicScreenModulePresenter) r4.getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r5 == null) goto L9;
        r5.b8(r0);
        return;
    }

    public final void kf() {
        GameInfo r0 = ((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class)).em(cf());
        if (r0 == null) goto L13;
        g r1 = GameVersion.a.E(cf());
        long r5 = d1.n("key_party_3d_ver_upgrade_tip" + com.yy.appbase.account.b.n(), 0);
        long r7 = System.currentTimeMillis();
        long r9 = r7 - r5;
        m.l("Party3dGameVerUpDatePresenter", "lastShow:" + r5 + " curTime:" + r7 + " durTIme:" + r9, new Object[0]);
        if (r5 > 0) goto L7;
    L8:
        if (r1 != null) goto L10;
    L11:
        u.W(new d(this));
        return;
    L10:
        if (Intrinsics.c(r1.o(), r0.getModulerVer()) == false) goto L11;
        return;
    L7:
        if (r9 > 86400000) goto L8;
        return;
    }
}
