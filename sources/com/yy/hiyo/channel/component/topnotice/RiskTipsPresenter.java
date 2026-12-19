package com.yy.hiyo.channel.component.topnotice;

import biz.IMSecType;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.ja;
import com.yy.appbase.unifyconfig.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import com.yy.base.utils.m;
import com.yy.base.utils.r;
import com.yy.base.utils.s1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.SysTextMsg;
import com.yy.hiyo.mvp.base.callback.n;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class RiskTipsPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements e<ja> {

    @NotNull
    private final j h;

    public RiskTipsPresenter() {
        this.h = k.b(RiskTipsPresenter$list$2.INSTANCE);
    }

    public static /* synthetic */ void jf(RiskTipsPresenter r0) {
        tf(r0);
    }

    public static /* synthetic */ void kf(RiskTipsPresenter r0) {
        qf(r0);
    }

    public static /* synthetic */ void lf(RiskTipsPresenter r0, CharSequence r1, boolean r2, int r3) {
        vf(r0, r1, r2, r3);
    }

    private final Map<String, Integer> mf() {
        return (Map) this.h.getValue();
    }

    private final String nf() {
        return e() + com.yy.appbase.account.b.n();
    }

    private final void pf() {
        u.q(new a(this));
    }

    private static final void qf(RiskTipsPresenter r9) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        if (m.s(Calendar.getInstance(), d1.n("risk_tips_time", 0)) == true) goto L5;
        return;
    L5:
        String r0 = com.yy.base.utils.filestorage.b.l().t(true, "risk_tips_file");
        HashMap r2 = new HashMap();     // Catch: Exception -> L18
        JSONObject r3 = new JSONObject(r0);     // Catch: Exception -> L12
        Iterator<String> r4 = r3.keys();     // Catch: Exception -> L12
        Intrinsics.checkNotNullExpressionValue(r4, "jsonObject.keys()");     // Catch: Exception -> L12
    L9:
        if (r4.hasNext() == false) goto L15;
        String r5 = r4.next();     // Catch: Exception -> L12
        r2.put(r5, Integer.valueOf(r3.optInt(r5)));     // Catch: Exception -> L12
    L15:
        r9.mf().putAll(r2);     // Catch: Exception -> L18
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("TopNoticePresenter", "parseConfig exception, msg:%s, configs:%s", new Object[]{e.getMessage(), r0});     // Catch: Exception -> L18
        if (g.e() == false) goto L15;
        throw new RuntimeException(e);     // Catch: Exception -> L18
    L18:
        e = move-exception;
        e.printStackTrace();
    }

    private final void requestConfig() {
        UnifyConfig.INSTANCE.getConfigData(BssCode.RISK_TIPS_CONFIG, this);
    }

    private final void sf() {
        u.q(new c(this));
    }

    private static final void tf(RiskTipsPresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        d1.x("risk_tips_time", System.currentTimeMillis());
        String r4 = com.yy.base.utils.json.a.o(r3.mf());
        com.yy.base.utils.filestorage.b.l().D(true, r4, "risk_tips_file");
    }

    private final void uf(final CharSequence r2, final int r3, final boolean r4) {
        u.X(n.f(this, new b(this, r2, r4, r3)), 1000);
    }

    private static final void vf(RiskTipsPresenter r5, CharSequence r6, boolean r7, int r8) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "$tips");
        if (r5.isDestroyed() == false) goto L5;
        return;
    L5:
        SysTextMsg r9 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().l(r6, IMSecType.IST_RISK_TIPS.getValue());
        r9.setMsgState(1);
        r9.setCid(r5.e());
        if (r5.getChannel().t3().d4() < 5) goto L16;
        if (r7 == false) goto L16;
        int r10 = 0;
        if (r5.mf().containsKey(r5.nf()) == false) goto L11;
        Integer r11 = r5.mf().get(r5.nf());
        Intrinsics.e(r11);
        r10 = r11.intValue();
    L11:
        if (r10 < r8) goto L13;
        return;
    L13:
        r5.mf().put(r5.nf(), Integer.valueOf(r10 + 1));
        r5.sf();
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r12 = ((IPublicScreenModulePresenter) r5.getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r12 == null) goto L16;
        r12.U3(r9);
    L16:
        long r1 = com.yy.appbase.account.a.a().getLong("key_group_is_show_risk_tip", 0);
        if (s1.r(System.currentTimeMillis(), r1) == true) goto L22;
        com.yy.appbase.account.a.a().putLong("key_group_is_show_risk_tip", System.currentTimeMillis());
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r13 = ((IPublicScreenModulePresenter) r5.getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r13 == null) goto L23;
        r13.b8(r9);
        return;
    L23:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        pf();
        requestConfig();
        return;
    }

    @Override // com.yy.appbase.unifyconfig.e
    public /* bridge */ /* synthetic */ void le(com.yy.appbase.unifyconfig.config.a r1) {
        rf((ja) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        UnifyConfig.INSTANCE.unregisterListener(BssCode.RISK_TIPS_CONFIG, this);
    }

    public void rf(@Nullable ja r5) {
        if (r5 == null) goto L7;
        CharSequence r0 = r5.a();
        com.yy.base.logger.m.l("TopNoticePresenter", "initFlipper riskTipsConfig switch:%s, content:%s", new Object[]{Boolean.valueOf(r5.d()), r0});
        if (r.e(r0) == true) goto L8;
        Intrinsics.checkNotNullExpressionValue(r0, "tips");
        uf(r0, r5.b(), r5.c());
        return;
    L8:
        return;
    }
}
