package com.yy.hiyo.channel.plugins.general.crawler;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.t2;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.bean.v;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.k0;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.general.bg.BgPresenter;
import com.yy.hiyo.channel.plugins.general.bottombar.BasicBottomPresenter;
import com.yy.hiyo.channel.plugins.general.topbar.GeneralTopPresenter;
import com.yy.hiyo.mvp.base.h;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class CrawlerPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {
    public CrawlerPresenter() {
    }

    public static /* synthetic */ void jf(CrawlerPresenter r0, v r1) {
        kf(r0, r1);
    }

    private static final void kf(CrawlerPresenter r6, v r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        if (r6.isDestroyed() == false) goto L5;
        return;
    L5:
        GeneralTopPresenter r3 = (GeneralTopPresenter) r6.getPresenter(GeneralTopPresenter.class);
        String r4 = null;
        if (r7 == null) goto L8;
        String r5 = r7.c();
    L9:
        r3.ig(r5);
        BasicBottomPresenter r8 = (BasicBottomPresenter) r6.getPresenter(BasicBottomPresenter.class);
        if (r7 == null) goto L12;
        String r9 = r7.b();
    L13:
        r8.Th(r9);
        if (r7 == null) goto L16;
        String r10 = r7.a();
    L18:
        if (r.e(r10) == false) goto L22;
        com.yy.appbase.unifyconfig.config.a r11 = UnifyConfig.INSTANCE.getConfigData(BssCode.CRAWLER_GROUP_THEME_DEFAULT);
        if ((r11 instanceof t2) == false) goto L27;
        t2 r12 = (t2) r11;
        ((GeneralTopPresenter) r6.getPresenter(GeneralTopPresenter.class)).ig(r12.c());
        ((BasicBottomPresenter) r6.getPresenter(BasicBottomPresenter.class)).Th(r12.b());
        ((BgPresenter) r6.getPresenter(BgPresenter.class)).jf(r12.a());
        return;
    L27:
        return;
    L22:
        BgPresenter r13 = (BgPresenter) r6.getPresenter(BgPresenter.class);
        if (r7 == null) goto L25;
        r4 = r7.a();
    L25:
        r13.jf(r4);
        return;
    L16:
        r10 = null;
        goto L18
    L12:
        r9 = null;
        goto L13
    L8:
        r5 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<c> r4) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.mo751if(r4);
        e0 r5 = getChannel();
        if (r5 == null) goto L8;
        k0 r6 = r5.C3();
        if (r6 == null) goto L9;
        r6.R0(e(), new a(this), true);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
