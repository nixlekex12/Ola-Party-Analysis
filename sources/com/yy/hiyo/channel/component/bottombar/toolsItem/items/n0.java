package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import android.content.Context;
import android.content.SharedPreferences;
import com.live.party.R;
import com.yy.base.utils.g1;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.cbase.module.lunmic.ILunMicPresenter;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import com.yy.hiyo.channel.v2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class n0 extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {

    @NotNull
    public static final a f = null;
    private static int g;
    private long e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
        g = com.yy.hiyo.channel.cbase.module.common.a.a.h();
    }

    public n0() {
    }

    private final com.yy.hiyo.channel.base.bean.e s(boolean r10) {
        com.yy.hiyo.channel.cbase.channelhiido.f.a.b0();
        int r0 = u(r10);
        String r1 = t(r10);
        com.yy.hiyo.channel.base.bean.e r8 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        r8.C(r1);
        r8.s(r0);
        r8.D(com.yy.base.utils.i.e("#80ffffff"));
        Boolean r11 = Boolean.valueOf(r10);
        r8.b().put("quality_key", r11);
        return r8;
    }

    private final String t(boolean r3) {
        if (r3 == false) goto L10;
        if (com.yy.hiyo.channel.base.bean.u0.j(g) == false) goto L7;
        String r4 = com.yy.base.utils.x0.k(R.string.tips_radio_sd);
    L8:
        String r0 = "{\n            if (isSdQu…)\n            }\n        }";
    L14:
        Intrinsics.checkNotNullExpressionValue(r4, r0);
        return r4;
    L7:
        r4 = com.yy.base.utils.x0.k(R.string.tips_radio_hd);
        goto L8
    L10:
        if (com.yy.hiyo.channel.base.bean.u0.h(g) == false) goto L12;
        r4 = com.yy.base.utils.x0.k(R.string.tips_radio_sd);
    L13:
        r0 = "{\n            if (isAudi….tips_radio_hd)\n        }";
        goto L14
    L12:
        r4 = com.yy.base.utils.x0.k(R.string.tips_radio_hd);
        goto L13
    }

    private final int u(boolean r3) {
        if (r3 == false) goto L8;
        if (com.yy.hiyo.channel.base.bean.u0.j(g) == false) goto L16;
    L9:
        return R.drawable.ic_radio_image_quality_sd;
    L16:
        return R.drawable.ic_radio_image_quality_hd;
    L8:
        if (com.yy.hiyo.channel.base.bean.u0.h(g) == true) goto L9;
        if (g == 3) goto L13;
        return R.drawable.ic_radio_image_quality_hd;
    L13:
        if (w() == false) goto L19;
        return R.drawable.ic_radio_image_quality_auto;
    L19:
        return R.drawable.ic_radio_image_quality_hd;
    }

    private final SharedPreferences v() {
        long r0 = com.yy.appbase.account.b.n();
        g1 r2 = g1.a;
        Context r3 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r3, "sApplicationContext");
        return r2.e(r3, "Live" + r0, 0);
    }

    private final boolean w() {
        return false;
    }

    private final boolean x() {
        return ((IRadioModulePresenter) k(IRadioModulePresenter.class)).vf();
    }

    private final boolean y() {
        if (j().Eb(ILunMicPresenter.class) == false) goto L5;
        boolean r0 = ((ILunMicPresenter) j().getPresenter(ILunMicPresenter.class)).jf();
    L7:
        if (x() == false) goto L9;
        return false;
    L9:
        if (m() == false) goto L13;
        if (r0 == false) goto L12;
        return false;
    L12:
        if (m() == true) goto L13;
        return false;
    L13:
        return true;
    L5:
        r0 = false;
        goto L7
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.VIDEO_QUALITY;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r3, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r4) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super.e(r3, r4);
        if (n(r3) == true) goto L23;
        if (y() == false) goto L12;
        if (i().t3().d4() != 15) goto L12;
        if (i().t().baseInfo.isGroupParty() == false) goto L23;
    L12:
        if (y() == true) goto L14;
        return;
    L14:
        if (i().R2().yf().isVideoMode() == false) goto L32;
        com.yy.hiyo.channel.cbase.module.radio.config.a r5 = com.yy.hiyo.channel.cbase.module.radio.config.a.a;
        if (r5.a() == true) goto L18;
        return;
    L18:
        if (w() == false) goto L20;
        SharedPreferences r0 = v();
        int r6 = r5.c();
        String r1 = "audience_trans_last_quality";
    L21:
        g = r0.getInt(r1, r6);
        boolean r7 = false;
    L29:
        r4.onSuccess(s(r7));
        return;
    L20:
        r0 = v();
        r6 = r5.c();
        r1 = "audience_last_quality";
        goto L21
    L32:
        return;
    L23:
        if (i().R2().yf().isVideoMode() == true) goto L25;
        return;
    L25:
        if (x() == true) goto L35;
        com.yy.hiyo.channel.cbase.module.common.a r8 = com.yy.hiyo.channel.cbase.module.common.a.a;
        if (r8.a() == false) goto L36;
        g = r8.g();
        r7 = true;
        goto L29
    L36:
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r8) {
        Intrinsics.checkNotNullParameter(r8, "bottomItemBean");
        super.f(r8);
        long r0 = System.currentTimeMillis();
        if ((r0 - this.e) >= 1000) goto L6;
        return;
    L6:
        if (x() == false) goto L9;
        return;
    L9:
        if ((r8.b().get("quality_key") instanceof Boolean) == false) goto L11;
        Object r9 = r8.b().get("quality_key");
        Intrinsics.f(r9, "null cannot be cast to non-null type kotlin.Boolean");
        boolean r10 = ((Boolean) r9).booleanValue();
    L12:
        this.e = r0;
        int r1 = g;
        if (r10 == false) goto L19;
        if (com.yy.hiyo.channel.base.bean.u0.j(r1) == false) goto L17;
        int r2 = com.yy.hiyo.channel.cbase.module.common.a.a.h();
    L30:
        g = r2;
        h().onSuccess(s(r10));
        int r3 = 1;
        if (r10 == false) goto L37;
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(v2.b, Integer.valueOf(g)));
        com.yy.hiyo.channel.cbase.channelhiido.f r11 = com.yy.hiyo.channel.cbase.channelhiido.f.a;
        if (com.yy.hiyo.channel.base.bean.u0.i(g) == true) goto L36;
        r3 = 2;
    L36:
        r11.a0(r3);
        SharedPreferences.Editor r12 = v().edit();
        Intrinsics.checkNotNullExpressionValue(r12, "editor");
        r12.putInt("anchor_last_quality", g);
        r12.apply();
        ((IRadioModulePresenter) k(IRadioModulePresenter.class)).jf(com.yy.hiyo.channel.base.bean.u0.j(g));
        return;
    L37:
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(v2.a, Integer.valueOf(g)));
        com.yy.hiyo.channel.cbase.channelhiido.f r13 = com.yy.hiyo.channel.cbase.channelhiido.f.a;
        if (com.yy.hiyo.channel.base.bean.u0.g(g) == true) goto L41;
        r3 = 2;
    L41:
        r13.a0(r3);
        SharedPreferences.Editor r14 = v().edit();
        Intrinsics.checkNotNullExpressionValue(r14, "editor");
        r14.putInt("audience_trans_last_quality", g);
        if (com.yy.hiyo.channel.base.bean.u0.h(g) == false) goto L44;
    L45:
        r14.putInt("audience_last_quality", g);
    L46:
        r14.apply();
        return;
    L44:
        if (com.yy.hiyo.channel.base.bean.u0.g(g) == false) goto L46;
    L17:
        r2 = com.yy.hiyo.channel.base.bean.u0.e();
        goto L30
    L19:
        if (com.yy.hiyo.channel.base.bean.u0.h(r1) == false) goto L24;
        if (w() == false) goto L24;
        r2 = com.yy.hiyo.channel.base.bean.u0.b();
    L24:
        if (com.yy.hiyo.channel.base.bean.u0.h(g) == false) goto L26;
    L29:
        r2 = com.yy.hiyo.channel.base.bean.u0.c();
        goto L30
    L26:
        if (com.yy.hiyo.channel.base.bean.u0.f(g) == true) goto L29;
        r2 = com.yy.hiyo.channel.base.bean.u0.d();
        goto L30
    L11:
        r10 = false;
        goto L12
    }
}
