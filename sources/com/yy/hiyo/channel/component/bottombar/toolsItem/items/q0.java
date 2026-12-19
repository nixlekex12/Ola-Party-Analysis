package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.appbase.unifyconfig.config.ic;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.component.teamup.quicktool.TeamUpToolPresenter;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class q0 extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {

    @NotNull
    public static final a e = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
    }

    public q0() {
    }

    private final com.yy.hiyo.channel.base.bean.e s() {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r0 = com.yy.base.utils.x0.k(R.string.title_bottom_add_teamup_code);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.title_bottom_add_teamup_code)");
        r6.C(r0);
        r6.s(R.drawable.icon_bottom_add_pic_teamup_code);
        r6.D(com.yy.base.utils.i.e("#80ffffff"));
        return r6;
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.TEAMUP_CODE;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r3, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r4) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super.e(r3, r4);
        String r5 = i().R2().yf().getPluginId();
        ic.b r0 = ic.b.a();
        if (r0 == null) goto L18;
        ic.c r1 = r0.b();
        if (r1 != null) goto L7;
        return;
    L7:
        if (r1.b() == true) goto L9;
        return;
    L9:
        if (r1.c() == null) goto L16;
        List<String> r2 = r1.c();
        if (r2 == null) goto L13;
        Boolean r6 = Boolean.valueOf(r2.contains(r5));
    L15:
        if (com.yy.appbase.extension.a.a(r6) == true) goto L16;
        return;
    L13:
        r6 = null;
    L16:
        r4.onSuccess(s());
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r3) {
        Intrinsics.checkNotNullParameter(r3, "bottomItemBean");
        super.f(r3);
        com.yy.base.logger.m.l("ScreenshotEvent", "onClick", new Object[0]);
        ((TeamUpToolPresenter) k(TeamUpToolPresenter.class)).sf();
    }
}
