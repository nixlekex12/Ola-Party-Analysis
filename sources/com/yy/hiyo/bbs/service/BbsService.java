package com.yy.hiyo.bbs.service;

import android.os.Message;
import androidx.lifecycle.LiveData;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.w0;
import com.yy.hiyo.bbs.base.bean.y0;
import com.yy.hiyo.bbs.bussiness.discovery.DiscoverPeopleNewAllPage;
import com.yy.hiyo.bbs.bussiness.discovery.DiscoverPeopleNewNearByPage;
import com.yy.hiyo.bbs.home.OlaDiscoverTabModule;
import com.yy.hiyo.newhome.v5.IHomeTabModule;
import com.yy.webservice.WebEnvSettings;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.GetSquareTagEnterReq;
import net.ihago.bbs.srv.mgr.GetSquareTagEnterRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class BbsService implements com.yy.hiyo.bbs.base.service.b, com.yy.framework.core.t {

    @NotNull
    private static final a d = null;

    @NotNull
    private final kotlin.j a;

    @Nullable
    private com.yy.hiyo.bbs.base.bean.a0 b;

    @Nullable
    private IHomeTabModule c;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.d<GetSquareTagEnterRes> {
        final /* synthetic */ com.yy.appbase.callback.b<GetSquareTagEnterRes> d;

        b(com.yy.appbase.callback.b<GetSquareTagEnterRes> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, @Nullable String r5, int r6) {
            com.yy.base.logger.m.l("BbsService", "retryWhenError code: " + r6 + " reason: " + r5, new Object[0]);
            this.d.W8(r6, r5, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.base.logger.m.l("BbsService", "retryWhenTimeout", new Object[0]);
            this.d.W8(-1, "retryWhenTimeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetSquareTagEnterRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetSquareTagEnterRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.l(r4, r5, r7);
            if (com.yy.hiyo.proto.r.u(r5) == false) goto L5;
            this.d.O1(r4, new Object[0]);
            return;
        L5:
            com.yy.base.logger.m.l("BbsService", "onResponse failed code: " + r5 + " msg: " + r7, new Object[0]);
            this.d.W8((int) r5, r7, new Object[0]);
        }
    }

    static {
        d = new a(null);
    }

    public BbsService() {
        com.yy.framework.core.z.i().p(com.yy.framework.core.a0.P, this);
        this.a = kotlin.k.b(BbsService$createTagPermission$2.INSTANCE);
    }

    private final LiveData<Boolean> b() {
        return (LiveData) this.a.getValue();
    }

    @Override // com.yy.hiyo.bbs.base.service.b
    public void Fe(@NotNull w0 r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.s.a;
        r0.obj = r3;
        com.yy.framework.core.v.r().v(r0);
    }

    @Override // com.yy.hiyo.bbs.base.service.b
    public void HL(@NotNull String r9, @Nullable Object r10) {
        Intrinsics.checkNotNullParameter(r9, "bannerId");
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.C0726a.i;
        if ((r10 instanceof com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank.d) == false) goto L5;
        com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank.d r11 = (com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank.d) r10;
    L6:
        r0.obj = new com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank.k(r9, null, r11, 2, null);
        com.yy.framework.core.v.r().v(r0);
        return;
    L5:
        r11 = null;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.base.service.b
    @NotNull
    public LiveData<Boolean> IE() {
        return b();
    }

    @Override // com.yy.hiyo.bbs.base.service.b
    public void Nf(@NotNull y0 r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        com.yy.framework.core.v.r().e(com.yy.appbase.a.s.k, r3);
    }

    @Override // com.yy.hiyo.bbs.base.service.b
    public void Rx(boolean r4, @NotNull Function1<? super TagBean, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.s.g;
        if (r4 == false) goto L5;
        com.yy.hiyo.bbs.bussiness.tag.tagcreate.h r6 = new com.yy.hiyo.bbs.bussiness.tag.tagcreate.h.b(r5);
    L6:
        r0.obj = new com.yy.hiyo.bbs.bussiness.tag.tagcreate.c(r6, null, 2, null);
        com.yy.framework.core.v.r().v(r0);
        return;
    L5:
        r6 = com.yy.hiyo.bbs.bussiness.tag.tagcreate.h.d.a;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.base.service.b
    @Nullable
    public com.yy.hiyo.bbs.base.bean.a0 Z7() {
        com.yy.base.logger.m.l("BbsService", "getInterProfilePost", new Object[0]);
        return this.b;
    }

    @Override // com.yy.hiyo.bbs.base.service.b
    @NotNull
    public com.yy.hiyo.bbs.base.m dM(@NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        return new DiscoverPeopleNewNearByPage(r3, 6);
    }

    @Override // com.yy.hiyo.bbs.base.service.b
    public void f3(@Nullable com.yy.hiyo.bbs.base.bean.a0 r4) {
        com.yy.base.logger.m.l("BbsService", "setInterProfilePost", new Object[0]);
        this.b = r4;
    }

    @Override // com.yy.hiyo.bbs.base.service.b
    @NotNull
    public IHomeTabModule k() {
        if (this.c != null) goto L5;
        this.c = new OlaDiscoverTabModule();
    L5:
        IHomeTabModule r0 = this.c;
        Intrinsics.e(r0);
        return r0;
    }

    @Override // com.yy.hiyo.bbs.base.service.b
    @NotNull
    public com.yy.hiyo.bbs.base.m ks(@NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        return new DiscoverPeopleNewAllPage(r3, 1);
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull com.yy.framework.core.y r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.NOTIFICATION);
        if (r3.a != com.yy.framework.core.a0.P) goto L10;
        Object r4 = r3.b;
        if ((r4 instanceof WebEnvSettings) == false) goto L11;
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.webservice.WebEnvSettings");
        if (((WebEnvSettings) r4).isBackToSquare == false) goto L12;
        com.yy.base.logger.m.l("TAG", "back to square", new Object[0]);
        com.yy.hiyo.newhome.v5.d.a.d((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class), null, 1, null);
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.hiyo.bbs.base.service.b
    public void un(@NotNull com.yy.appbase.callback.b<GetSquareTagEnterRes> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetSquareTagEnterReq r0 = new GetSquareTagEnterReq.Builder().build();
        com.yy.hiyo.proto.r.o().M(r0, new b(r4));
    }

    @Override // com.yy.hiyo.bbs.base.service.b
    @NotNull
    public LiveData<com.yy.hiyo.bbs.base.bean.b> w1() {
        return com.yy.hiyo.bbs.base.service.b.a.a(this);
    }
}
