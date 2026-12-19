package com.yy.hiyo.channel.plugins.cp.room.panel;

import android.view.View;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class CpPanelPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e, e {

    @NotNull
    public static final a i = null;

    @Nullable
    private CpPanelView h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public CpPanelPresenter() {
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.yy.hiyo.mvp.base.h] */
    private final CpPanelView jf() {
        if (this.h != null) goto L5;
        this.h = new CpPanelView(getMvpContext(), this);
    L5:
        CpPanelView r0 = this.h;
        Intrinsics.e(r0);
        return r0;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r17, boolean r18) {
        Intrinsics.checkNotNullParameter(r17, "page");
        super.Fc(r17, r18);
        if (r18 == true) goto L13;
        List<Long> r1 = getChannel().T2().d6();
        long r4 = 0;
        if ((!r1.isEmpty()) == false) goto L7;
        long r9 = r1.get(0).longValue();
    L9:
        if (r1.size() <= 1) goto L11;
        r4 = r1.get(1).longValue();
    L11:
        com.yy.hiyo.cp.base.a.C1800a.c((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class), r9, r4, null, 4, null);
        ((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).Tp();
        return;
    L7:
        r9 = 0;
        goto L9
    }

    @Override // com.yy.hiyo.channel.plugins.cp.room.panel.e
    @NotNull
    public j getChannel() {
        return getChannel();
    }

    public final void kf() {
        StringBuilder r0 = new StringBuilder();
        r0.append("startHiddenAnim mLayer = null: ");
        if (this.h != null) goto L5;
        boolean r1 = true;
    L6:
        r0.append(r1);
        m.b("CpPanelPresenter", r0.toString(), new Object[0]);
        jf().z3();
        return;
    L5:
        r1 = false;
        goto L6
    }

    public final void lf() {
        StringBuilder r0 = new StringBuilder();
        r0.append("startShowAnim mLayer = null: ");
        if (this.h != null) goto L5;
        boolean r1 = true;
    L6:
        r0.append(r1);
        m.b("CpPanelPresenter", r0.toString(), new Object[0]);
        jf().B3();
        return;
    L5:
        r1 = false;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        CpPanelView r0 = this.h;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        ((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).Iq().setCpInfo(null);
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        if ((r2 instanceof YYPlaceHolderView) == false) goto L6;
        ((YYPlaceHolderView) r2).c(jf());
        return;
    L6:
        if (this.h == null) goto L8;
        return;
    L8:
        if ((r2 instanceof CpPanelView) == false) goto L13;
        this.h = (CpPanelView) r2;
        return;
    }
}
