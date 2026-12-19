package com.duowan.hiyo.dress.innner.business.diy.service;

import com.duowan.hiyo.dress.base.diy.c;
import com.duowan.hiyo.dress.base.diy.d;
import com.duowan.hiyo.dress.innner.business.diy.DiyPagePresenter;
import com.duowan.hiyo.dress.innner.service.o;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.download.pause.DownloadPauseManager;
import com.yy.base.download.pause.strategy.PauseStrategy;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.framework.core.v;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DiyService implements d {

    @NotNull
    public static final a b = null;

    @Nullable
    private DiyPagePresenter a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public DiyService() {
    }

    public static final /* synthetic */ void b(DiyService r0, DiyPagePresenter r1) {
        r0.c(r1);
    }

    private final void c(DiyPagePresenter r4) {
        m.l("DiyService", "destroyPageHandle page finish " + r4.C(), new Object[0]);
        if (Intrinsics.c(r4, this.a) == false) goto L5;
        DownloadPauseManager.a.g(PauseStrategy.DRESS_MALL);
        this.a = null;
    L5:
        v.r().a(com.yy.appbase.a.d.W0);
    }

    @Override // com.duowan.hiyo.dress.base.diy.d
    @NotNull
    public c Ms(@NotNull com.duowan.hiyo.dress.base.dresspage.a r7, @NotNull com.duowan.hiyo.dress.base.diy.a r8) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r8, "appHandle");
        Object[] r0 = new Object[2];
        r0[0] = r7;
        DiyPagePresenter r2 = this.a;
        if (r2 == null) goto L5;
        Integer r3 = Integer.valueOf(r2.hashCode());
    L6:
        r0[1] = r3;
        m.l("DiyService", "createDressPageHandle %s, dressPageHandle: %d", r0);
        DiyPagePresenter r1 = this.a;
        if (r1 == null) goto L20;
        if (r1 == null) goto L12;
        com.duowan.hiyo.dress.base.dresspage.a r4 = r1.C();
        if (r4 == null) goto L12;
        String r5 = r4.b();
    L14:
        if (Intrinsics.c(r5, r7.b()) == false) goto L20;
        String r6 = "why last no finish and create again, " + r7;
        m.d("DiyService", r6, new Object[0]);
        if (g.f == false) goto L20;
        throw new IllegalStateException(r6);
    L12:
        r5 = null;
    L20:
        DiyPagePresenter r9 = this.a;
        if (r9 == null) goto L23;
        m.l("DiyService", "createDressPageHandle close last " + r9.C(), new Object[0]);
        r9.onDestroy();
        c(r9);
    L23:
        DownloadPauseManager.a.b(PauseStrategy.DRESS_MALL);
        this.a = new DiyPagePresenter(r7, r8, new DiyService$createDressPageHandle$2(this));
        ((o) ServiceManagerProxy.getService(o.class)).cm(null);
        DiyPagePresenter r10 = this.a;
        Intrinsics.e(r10);
        return r10;
    L5:
        r3 = null;
        goto L6
    }
}
