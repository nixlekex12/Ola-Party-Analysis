package com.yy.hiyo.channel.plugins.general.guide;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.plugins.family.base.e;
import com.yy.hiyo.channel.plugins.family.base.n;
import com.yy.hiyo.channel.plugins.general.c;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.family.GetFamilyInfoReq;
import net.ihago.money.api.family.GetFamilyInfoRes;
import net.ihago.money.api.family.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FamilyLevelFeatureGuidePresenter extends BaseChannelPresenter<c, ChannelPageContext<c>> {

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ FamilyLevelFeatureGuidePresenter a;
        final /* synthetic */ boolean b;
        final /* synthetic */ c c;

        public a(FamilyLevelFeatureGuidePresenter r1, boolean r2, c r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.isDestroyed() == false) goto L6;
            return;
        L6:
            if (this.b == false) goto L8;
            return;
        L8:
            if (FamilyLevelFeatureGuidePresenter.jf(this.a) == false) goto L12;
            FamilyLevelFeatureGuidePresenter.kf(this.a, this.c);
            return;
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ FamilyLevelFeatureGuidePresenter a;
        final /* synthetic */ c b;

        public b(FamilyLevelFeatureGuidePresenter r1, c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            p0.a r0 = p0.a;
            Object r1 = d.class.newInstance();
            Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
            GetFamilyInfoReq r2 = new GetFamilyInfoReq.Builder().fid(this.a.e()).build();
            Intrinsics.checkNotNullExpressionValue(r2, "Builder().fid(channelId).build()");
            GetFamilyInfoRes r3 = (GetFamilyInfoRes) ((d) ((l) r1)).b(r2).e().getRes();
            if (r3 == null) goto L5;
            Boolean r4 = r3.new_version;
        L6:
            boolean r5 = com.yy.appbase.extension.a.a(r4);
            m.l("FamilyLevelFeatureGuidePresenter", "isNewFamily " + r5, new Object[0]);
            if (r5 == false) goto L10;
            final e r6 = ((n) ServiceManagerProxy.getService(n.class)).eq().b();
            r6.e(false);
            final FamilyLevelFeatureGuidePresenter r7 = this.a;
            final c r8 = this.b;
            r6.d(new FamilyLevelFeatureGuidePresenter$showGuide$1$1(r7, r6, r8));
            return;
        L10:
            return;
        L5:
            r4 = null;
            goto L6
        }
    }

    public FamilyLevelFeatureGuidePresenter() {
    }

    public static final /* synthetic */ boolean jf(FamilyLevelFeatureGuidePresenter r0) {
        return r0.mf();
    }

    public static final /* synthetic */ void kf(FamilyLevelFeatureGuidePresenter r0, c r1) {
        r0.pf(r1);
    }

    private final void lf(boolean r2, c r3) {
        u.X(new a(this, r2, r3), 3000);
    }

    private final boolean mf() {
        return com.yy.hiyo.channel.plugins.general.b.a().e().getBoolean("family_task_entry_feature_guide", true);
    }

    private final void pf(c r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new b(this, r5), 0, r0.a());
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public /* bridge */ /* synthetic */ void Fc(com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        nf((c) r1, r2);
    }

    public void nf(@NotNull c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        lf(r3, r2);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ((n) ServiceManagerProxy.getService(n.class)).eq().b().d(null);
    }
}
