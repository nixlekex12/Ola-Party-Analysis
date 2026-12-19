package com.yy.hiyo.user.profile.sevice.request;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.hiyo.bbs.base.service.g;
import com.yy.hiyo.user.base.moduledata.UserProfileData;
import common.Page;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.GetUserPostInfoRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class b extends com.yy.hiyo.user.profile.sevice.request.a {

    @NotNull
    private final String h;

    public static final class a implements com.yy.appbase.callback.b<GetUserPostInfoRes> {

        @NotNull
        private final UserProfileData a;
        final /* synthetic */ b b;

        a(b r4) {
            this.b = r4;
            this.a = ((com.yy.hiyo.user.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.user.base.service.a.class)).YL(r4.f());
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetUserPostInfoRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            m.d(b.m(this.b), "getPost failed", new Object[0]);
            this.b.l(RequestStatus.FAILURE);
            this.a.setValue("postInfo", new com.yy.hiyo.user.base.moduledata.a(true, null));
        }

        public void a(@Nullable GetUserPostInfoRes r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            m.l(b.m(this.b), "get post success", new Object[0]);
            if (this.b.g() == false) goto L7;
            m.d(b.m(this.b), "get post request is canceled", new Object[0]);
            return;
        L7:
            if (r5 != null) goto L9;
            this.b.l(RequestStatus.FAILURE);
            this.a.setValue("postInfo", new com.yy.hiyo.user.base.moduledata.a(true, null));
            return;
        L9:
            this.b.l(RequestStatus.SUCCESS);
            this.b.j(System.currentTimeMillis());
            this.a.setValue("postInfo", new com.yy.hiyo.user.base.moduledata.a(false, r5));
        }
    }

    public b(long r2) {
        super(r2, RequestType.POST);
        this.h = "PostRequest";
    }

    public static final /* synthetic */ String m(b r0) {
        return r0.h;
    }

    private final void n(long r8, com.yy.appbase.callback.b<GetUserPostInfoRes> r10) {
        Page r5 = new Page.Builder().limit(4L).build();
        g r1 = (g) ServiceManagerProxy.getService(g.class);
        Intrinsics.checkNotNullExpressionValue(r5, "page");
        r1.HB(r8, null, r5, r10);
    }

    @Override // com.yy.hiyo.user.profile.sevice.request.a
    public void h() {
        l(RequestStatus.RUNNING);
        k(System.currentTimeMillis());
        n(f(), new a(this));
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(f(), null);
    }
}
