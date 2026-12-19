package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.component.familyparty.panel.FamilyPartyActivityCreatePresenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.familyparty.FamilyPartyConfigRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {

    public static final class a implements Function1<FamilyPartyConfigRes, Unit> {
        final /* synthetic */ com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> a;
        final /* synthetic */ n b;

        a(com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r1, n r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@NotNull FamilyPartyConfigRes r5) {
            Intrinsics.checkNotNullParameter(r5, "p1");
            com.yy.hiyo.channel.base.service.j r1 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
            String r2 = null;
            if (r1 == null) goto L7;
            d1 r3 = r1.t3();
            if (r3 == null) goto L7;
            Integer r4 = Integer.valueOf(r3.d4());
        L8:
            com.yy.hiyo.channel.base.service.j r6 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
            if (r6 == null) goto L11;
            String r7 = r6.e();
        L12:
            com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
            if (r0 == null) goto L20;
            com.yy.hiyo.channel.base.service.g0 r8 = r0.E3();
            if (r8 == null) goto L20;
            com.yy.hiyo.channel.base.bean.z r9 = r8.y6();
            if (r9 == null) goto L20;
            r2 = r9.d();
        L20:
            if (Intrinsics.c(r7, r2) == true) goto L22;
        L32:
            boolean r10 = false;
        L33:
            Boolean r11 = r5.is_visible;
            Intrinsics.checkNotNullExpressionValue(r11, "p1.is_visible");
            if (r11.booleanValue() == false) goto L38;
            if (r10 == false) goto L39;
            this.a.onSuccess(n.s(this.b));
            return;
        L39:
            return;
        L38:
            return;
        L22:
            if (r4 == null) goto L27;
            if (r4.intValue() != 15) goto L27;
        L31:
            r10 = true;
        L27:
            if (r4 == null) goto L32;
            if (r4.intValue() != 10) goto L32;
        L11:
            r7 = null;
        L7:
            r4 = null;
            goto L8
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FamilyPartyConfigRes r1) {
            a(r1);
            return Unit.a;
        }
    }

    public n() {
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.bean.e s(n r0) {
        return r0.t();
    }

    private final com.yy.hiyo.channel.base.bean.e t() {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r0 = com.yy.base.utils.x0.k(R.string.channel_bottom_tool_family_party);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.chann…bottom_tool_family_party)");
        r6.C(r0);
        r6.s(R.drawable.family_party_activity_entrance_icon);
        return r6;
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.FAMILY_PARTY_NOTIFY;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super.e(r2, r3);
        ((FamilyPartyActivityCreatePresenter) k(FamilyPartyActivityCreatePresenter.class)).vf(new a(r3, this));
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r2) {
        Intrinsics.checkNotNullParameter(r2, "bottomItemBean");
        super.f(r2);
        l();
        ((FamilyPartyActivityCreatePresenter) k(FamilyPartyActivityCreatePresenter.class)).xf();
        com.yy.hiyo.channel.base.service.j r3 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        if (r3 == null) goto L7;
        d1 r4 = r3.t3();
        if (r4 == null) goto L7;
        Integer r5 = Integer.valueOf(r4.d4());
    L8:
        com.yy.hiyo.channel.base.service.familypartyactivity.b r0 = com.yy.hiyo.channel.base.service.familypartyactivity.b.a;
        Intrinsics.e(r5);
        r0.e(r5.intValue());
        return;
    L7:
        r5 = null;
        goto L8
    }
}
