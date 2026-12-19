package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.ad;
import com.yy.appbase.unifyconfig.config.p1;
import com.yy.appbase.unifyconfig.config.s7;
import com.yy.appbase.unifyconfig.config.t7;
import com.yy.base.utils.d1;
import com.yy.base.utils.g1;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.cbase.module.multivideo.IMultiVideoModulePresenter;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import com.yy.hiyo.channel.cbase.module.radio.mask.ChannelMode;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.JoinMicType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class z extends com.yy.hiyo.channel.component.bottombar.toolsItem.a implements com.yy.hiyo.channel.cbase.module.radio.mask.a {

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

    public z() {
    }

    private final boolean A() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.MULTIVIDEO_ENABLE_BUFFER_DEVICES_CONFIG);
        if ((r0 instanceof s7) == false) goto L28;
        s7 r1 = (s7) r0;
        t7 r2 = r1.b();
        if (r2 != null) goto L7;
    L9:
        boolean r3 = false;
    L10:
        if (r3 == false) goto L12;
        return false;
    L12:
        t7 r4 = r1.b();
        if (r4 == null) goto L22;
        List<String> r5 = r4.a();
        if (r5 == null) goto L22;
        Iterator<T> r6 = r5.iterator();
    L18:
        if (r6.hasNext() == false) goto L22;
        String r7 = ((String) r6.next()).toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String).toLowerCase()");
        String r8 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(r8, "MODEL");
        String r9 = r8.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).toLowerCase()");
        if (r7.equals(r9) == false) goto L18;
        return true;
    L22:
        Iterator<T> r10 = s7.b.a().iterator();
    L24:
        if (r10.hasNext() == false) goto L28;
        String r11 = ((String) r10.next()).toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r11, "this as java.lang.String).toLowerCase()");
        String r12 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(r12, "MODEL");
        String r13 = r12.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r13, "this as java.lang.String).toLowerCase()");
        if (r11.equals(r13) == false) goto L24;
        return true;
    L7:
        if (r2.b() == true) goto L9;
        r3 = true;
    L28:
        return false;
    }

    private final SharedPreferences B() {
        long r0 = com.yy.appbase.account.b.n();
        g1 r2 = g1.a;
        Context r3 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r3, "sApplicationContext");
        return r2.e(r3, "Live" + r0, 0);
    }

    private final boolean C() {
        return ((IRadioModulePresenter) k(IRadioModulePresenter.class)).vf();
    }

    public static /* synthetic */ void s(com.yy.appbase.push.pushhiido.a r0, z r1, Integer r2) {
        x(r0, r1, r2);
    }

    public static /* synthetic */ void t(com.yy.appbase.push.pushhiido.a r0, z r1, Integer r2) {
        w(r0, r1, r2);
    }

    public static /* synthetic */ void u(com.yy.appbase.push.pushhiido.a r0, z r1, Integer r2) {
        v(r0, r1, r2);
    }

    private static final void v(com.yy.appbase.push.pushhiido.a r3, z r4, Integer r5) {
        Intrinsics.checkNotNullParameter(r3, "$callback");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        if (r5.intValue() >= 2) goto L6;
        r3.onSuccess(r4.y(false, com.yy.hiyo.channel.base.e0.i(r4.i().T2().H(com.yy.appbase.account.b.n()))));
        ((IRadioModulePresenter) r4.k(IRadioModulePresenter.class)).rf(r4);
        return;
    }

    private static final void w(com.yy.appbase.push.pushhiido.a r2, z r3, Integer r4) {
        Intrinsics.checkNotNullParameter(r2, "$callback");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        if (r4.intValue() >= 2) goto L6;
        r2.onSuccess(z(r3, false, false, 2, null));
        ((IRadioModulePresenter) r3.k(IRadioModulePresenter.class)).rf(r3);
        return;
    }

    private static final void x(com.yy.appbase.push.pushhiido.a r3, z r4, Integer r5) {
        Intrinsics.checkNotNullParameter(r3, "$callback");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r3.onSuccess(z(r4, !d1.g("key_audience_mic_link_mask_guide_show", false), false, 2, null));
        ((IRadioModulePresenter) r4.k(IRadioModulePresenter.class)).rf(r4);
    }

    private final com.yy.hiyo.channel.base.bean.e y(boolean r8, boolean r9) {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r0 = com.yy.base.utils.x0.k(R.string.btn_bottom_add_mask);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.btn_bottom_add_mask)");
        r6.C(r0);
        if (r9 == false) goto L5;
        int r1 = R.drawable.icon_bottom_add_mask;
    L6:
        r6.s(r1);
        r6.D(com.yy.base.utils.i.e("#80ffffff"));
        r6.v(r8);
        r6.q(r9);
        Boolean r10 = Boolean.valueOf(r8);
        r6.b().put("mask_key", r10);
        Boolean r11 = Boolean.valueOf(r9);
        r6.b().put("mask_click_key", r11);
        return r6;
    L5:
        r1 = R.drawable.icon_bottom_add_mask_diable;
        goto L6
    }

    static /* synthetic */ com.yy.hiyo.channel.base.bean.e z(z r0, boolean r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = true;
    L6:
        return r0.y(r1, r2);
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.mask.a
    public void a() {
        SharedPreferences.Editor r0 = B().edit();
        Intrinsics.checkNotNullExpressionValue(r0, "editor");
        r0.putBoolean("mask_new", true);
        r0.apply();
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.mask.a
    public void b(int r3, @NotNull ChannelMode r4) {
        Intrinsics.checkNotNullParameter(r4, "mode");
        if (r4 != ChannelMode.MULTIVIDEO_MODE) goto L5;
        SharedPreferences.Editor r5 = com.yy.hiyo.voice.base.channelvoice.c.a.a().edit();
        Intrinsics.checkNotNullExpressionValue(r5, "editor");
        String r0 = "mask_id";
    L6:
        r5.putInt(r0, r3);
        r5.apply();
        return;
    L5:
        r5 = com.yy.hiyo.voice.base.channelvoice.c.a.b().edit();
        Intrinsics.checkNotNullExpressionValue(r5, "editor");
        r0 = "radio_mask_id";
        goto L6
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.MASK;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.mask.a
    public void d() {
        if (B().getBoolean("mask_new", false) == true) goto L5;
        return;
    L5:
        if (com.yy.hiyo.channel.base.e0.i(i().T2().H(com.yy.appbase.account.b.n())) == false) goto L7;
        com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r0 = h();
        com.yy.hiyo.channel.base.bean.e r1 = z(this, true, false, 2, null);
    L8:
        r0.onSuccess(r1);
        return;
    L7:
        r0 = h();
        r1 = y(false, false);
        goto L8
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r5, @NotNull final com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r6) {
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        Intrinsics.checkNotNullParameter(r6, "callback");
        super.e(r5, r6);
        if (i().R2().yf().mode != 15) goto L11;
        if (A() == false) goto L7;
        return;
    L7:
        if (p1.b.a() == true) goto L36;
        com.yy.hiyo.channel.cbase.module.radio.config.c r7 = (com.yy.hiyo.channel.cbase.module.radio.config.c) r5.getPresenter(com.yy.hiyo.channel.cbase.module.radio.config.c.class);
        com.yy.base.callback.a<Integer> r0 = new w(r6, this);
    L9:
        r7.af(r0);
        return;
    L36:
        return;
    L11:
        if (n(r5) == true) goto L31;
        if (m() == true) goto L20;
        if (i().t3().d4() != 15) goto L20;
        if (i().t().baseInfo.isGroupParty() == false) goto L31;
    L20:
        if (C() == true) goto L22;
        return;
    L22:
        if (ad.b.a() == false) goto L39;
        IRadioModulePresenter r1 = (IRadioModulePresenter) r5.getPresenter(IRadioModulePresenter.class);
        if (r1.vf() == true) goto L26;
        return;
    L26:
        if (r1.nf() == JoinMicType.JAT_VIDEO.getValue()) goto L28;
        return;
    L28:
        if (r1.wf() == false) goto L42;
        r7 = (com.yy.hiyo.channel.cbase.module.radio.config.c) r5.getPresenter(com.yy.hiyo.channel.cbase.module.radio.config.c.class);
        r0 = new y(r6, this);
        goto L9
    L42:
        return;
    L39:
        return;
    L31:
        if (i().R2().yf().isVideoMode() == true) goto L33;
        return;
    L33:
        if (p1.b.a() == true) goto L44;
        r7 = (com.yy.hiyo.channel.cbase.module.radio.config.c) r5.getPresenter(com.yy.hiyo.channel.cbase.module.radio.config.c.class);
        r0 = new x(r6, this);
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r4) {
        Intrinsics.checkNotNullParameter(r4, "bottomItemBean");
        super.f(r4);
        if (i().R2().yf().mode == 15) goto L5;
        l();
        ((IRadioModulePresenter) k(IRadioModulePresenter.class)).yf();
        if ((r4.b().get("mask_key") instanceof Boolean) == false) goto L18;
        Object r5 = r4.b().get("mask_key");
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) r5).booleanValue() == false) goto L19;
        d1.u("key_audience_mic_link_mask_guide_show", true);
        return;
    L19:
        return;
    L18:
        return;
    L5:
        if ((r4.b().get("mask_click_key") instanceof Boolean) == false) goto L15;
        Object r6 = r4.b().get("mask_click_key");
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) r6).booleanValue() == false) goto L16;
        l();
        ((IMultiVideoModulePresenter) k(IMultiVideoModulePresenter.class)).qf();
        com.yy.hiyo.channel.cbase.channelhiido.c.a.w();
        return;
    L16:
        return;
    }
}
