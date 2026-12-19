package com.yy.hiyo.channel.plugins.ktv.upgrade;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.channel.plugins.ktv.KTVPresenter;
import com.yy.hiyo.ktvtool.base.bean.KTVPopularityData;
import com.yy.hiyo.ktvtool.base.bean.d;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.ktv.srv.popularity.PopLevelAwardConfig;
import net.ihago.ktv.srv.popularity.PopLevelInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class PopularityUpgradePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> {

    @NotNull
    public static final a k = null;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;
    private boolean i;

    @NotNull
    private final j j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements c.b {
        final /* synthetic */ PopularityUpgradePresenter a;

        b(PopularityUpgradePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.ktv.upgrade.c.b
        public void a() {
            PopularityUpgradePresenter.kf(this.a).r().getPanelLayer().jc(PopularityUpgradePresenter.jf(this.a), true);
        }
    }

    static {
        k = new a(null);
    }

    public PopularityUpgradePresenter() {
        this.h = new com.yy.base.event.kvo.helper.a(this);
        this.j = k.b(new PopularityUpgradePresenter$mUpgradePage$2(this));
    }

    public static final /* synthetic */ c jf(PopularityUpgradePresenter r0) {
        return r0.lf();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.cbase.c kf(PopularityUpgradePresenter r0) {
        return r0.bf();
    }

    private final c lf() {
        return (c) this.j.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void nf() {
        m.l("PopularityUpgradePresenter", "show Upgrade Page", new Object[0]);
        this.i = false;
        if (lf().getMCallback() != null) goto L5;
        lf().setMCallback(new b(this));
    L5:
        String r1 = ((ChannelPageContext) getMvpContext()).getChannel().e();
        if (r1 == null) goto L16;
        d r2 = ((com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.ktvtool.base.service.d.class)).Yg().a(r1, com.yy.appbase.account.b.n());
        if (r2 == null) goto L17;
        PopLevelInfo r3 = r2.b();
        if (r3 == null) goto L18;
        m.l("PopularityUpgradePresenter", "new level=" + r3.level, new Object[0]);
        Integer r0 = r3.level;
        Intrinsics.checkNotNullExpressionValue(r0, "config.level");
        if (r0.intValue() > 0) goto L14;
        return;
    L14:
        bf().r().getPanelLayer().xc(lf(), true);
        c r4 = lf();
        Integer r5 = r3.level;
        Intrinsics.checkNotNullExpressionValue(r5, "config.level");
        int r6 = r5.intValue();
        Long r7 = r3.uid;
        Intrinsics.checkNotNullExpressionValue(r7, "config.uid");
        r4.k0(r6, r7.longValue());
        com.yy.hiyo.ktvtool.base.report.b.a.k(e());
        return;
    L18:
        return;
    L17:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void mf() {
        String r1 = ((ChannelPageContext) getMvpContext()).getChannel().e();
        if (r1 == null) goto L11;
        this.h.d(((com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.ktvtool.base.service.d.class)).Yg().W2(r1));
        d r0 = ((com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.ktvtool.base.service.d.class)).Yg().a(r1, com.yy.appbase.account.b.n());
        if (r0 == null) goto L11;
        PopLevelAwardConfig r2 = r0.a();
        if (r2 == null) goto L11;
        Integer r3 = r2.level;
        if (r3 == null) goto L11;
        Intrinsics.checkNotNullExpressionValue(r3, "level");
        m.b("PopularityUpgradePresenter", "setContainer stage_level=" + r3.intValue(), new Object[0]);
    L11:
        this.h.d(((KTVPresenter) ((ChannelPageContext) getMvpContext()).getPresenter(KTVPresenter.class)).uf());
        nf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @KvoMethodAnnotation(name = "kvo_levelUp", sourceClass = KTVPopularityData.class, thread = 1)
    public final void onKTVPopularityLevelUp(@NotNull com.yy.base.event.kvo.b r7) {
        Intrinsics.checkNotNullParameter(r7, "event");
        if (r7.i() == false) goto L5;
        return;
    L5:
        e r8 = r7.t();
        Intrinsics.checkNotNullExpressionValue(r8, "event.source<KTVPopularityData>()");
        KTVPopularityData r9 = (KTVPopularityData) r8;
        if (r9.getLevelUpVersion().a() == com.yy.appbase.account.b.n()) goto L8;
        return;
    L8:
        KTVRoomSongInfo r0 = ((KTVPresenter) ((ChannelPageContext) getMvpContext()).getPresenter(KTVPresenter.class)).uf();
        if (r0 == null) goto L11;
        Integer r1 = Integer.valueOf(r0.getStatus());
    L13:
        if (r1 != null) goto L16;
    L18:
        boolean r3 = false;
    L19:
        m.l("PopularityUpgradePresenter", "LevelUp " + r9.getLevelUpVersion() + ", isSinging=" + r3 + " status=" + r1, new Object[0]);
        if (r3 == false) goto L22;
        this.i = true;
        return;
    L22:
        nf();
        return;
    L16:
        if (r1.intValue() != 1) goto L18;
        r3 = true;
        goto L19
    L11:
        r1 = null;
        goto L13
    }

    @KvoMethodAnnotation(name = "status", sourceClass = KTVRoomSongInfo.class, thread = 1)
    public final void onSongStatusChanged(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        if (r4.i() == false) goto L5;
        return;
    L5:
        Integer r0 = (Integer) r4.p();
        Integer r5 = (Integer) r4.o();
        boolean r1 = true;
        if (r5 == null) goto L12;
        if (r5.intValue() != (-1)) goto L12;
    L18:
        if (r1 == true) goto L20;
        return;
    L20:
        if (this.i == false) goto L24;
        nf();
        return;
    L24:
        return;
    L12:
        if (r5 != null) goto L15;
    L17:
        r1 = false;
        goto L18
    L15:
        if (r5.intValue() != 3) goto L17;
        goto L17
    }
}
