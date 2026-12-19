package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class s extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {

    @NotNull
    public static final a e = null;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final void a(@NotNull com.yy.hiyo.mvp.base.h r4) {
            Intrinsics.checkNotNullParameter(r4, "mvpContext");
            com.yy.hiyo.im.d r0 = (com.yy.hiyo.im.d) ServiceManagerProxy.getService(com.yy.hiyo.im.d.class);
            com.yy.hiyo.im.s r1 = new com.yy.hiyo.im.s((com.yy.hiyo.channel.cbase.context.c) r4);
            r1.d("1");
            r0.Tx(r1);
            BottomPresenter r5 = (BottomPresenter) r4.getPresenter(BottomPresenter.class);
            com.yy.hiyo.channel.cbase.channelhiido.a.a.g2(r5.uh(), r5.eg(), "1");
        }

        public final boolean b() {
            return com.yy.appbase.abtest.newab.d.l.x().matchB();
        }

        public final boolean c() {
            ABConfig<com.yy.appbase.abtest.i> r0 = com.yy.appbase.abtest.newab.d.s0;
            if (r0.matchB() == false) goto L5;
        L8:
            return true;
        L5:
            if (r0.matchC() == true) goto L8;
            return false;
        }
    }

    static {
        e = new a(null);
    }

    public s() {
    }

    private final com.yy.hiyo.channel.base.bean.e s() {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r0 = com.yy.base.utils.x0.k(R.string.tips_im_chat_panel_entrance);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.tips_im_chat_panel_entrance)");
        r6.C(r0);
        r6.s(R.drawable.icon_im_panel_entrance);
        r6.w(((com.yy.hiyo.im.session.base.b) ServiceManagerProxy.getService(com.yy.hiyo.im.session.base.b.class)).M().getPanelRedPoint().getCount());
        return r6;
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.IM_PANEL;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r3, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r4) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super.e(r3, r4);
        a r0 = e;
        if (r0.b() == true) goto L5;
        return;
    L5:
        if (r0.c() == true) goto L12;
        r4.onSuccess(s());
        if (r3.isDestroy() == false) goto L9;
        return;
    L9:
        BottomPresenter r5 = (BottomPresenter) r3.getPresenter(BottomPresenter.class);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.h2(r5.uh(), r5.eg(), "2");
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r4) {
        Intrinsics.checkNotNullParameter(r4, "bottomItemBean");
        super.f(r4);
        l();
        com.yy.hiyo.im.d r5 = (com.yy.hiyo.im.d) ServiceManagerProxy.getService(com.yy.hiyo.im.d.class);
        com.yy.hiyo.channel.cbase.context.c<?> r1 = j();
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.context.IChannelPageContext<com.yy.hiyo.channel.cbase.AbsPage>");
        com.yy.hiyo.im.s r0 = new com.yy.hiyo.im.s(r1);
        r0.d("2");
        r5.Tx(r0);
        BottomPresenter r6 = (BottomPresenter) j().getPresenter(BottomPresenter.class);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.g2(r6.uh(), r6.eg(), "2");
    }
}
