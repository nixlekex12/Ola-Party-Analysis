package com.yy.hiyo.user.interest;

import android.os.Message;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.abtest.newab.d;
import com.yy.appbase.deeplink.DeepLinkService;
import com.yy.base.logger.m;
import com.yy.framework.core.v;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.user.base.e;
import com.yy.hiyo.user.interest.callback.c;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import net.ihago.rec.srv.usertag.GetAllTagListReq;
import net.ihago.rec.srv.usertag.GetUserTagsReq;
import net.ihago.rec.srv.usertag.UpdateUserTagsReq;
import net.ihago.rec.srv.usertag.UpdateUserTagsRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class InterestLabelService implements com.yy.hiyo.user.interest.a {

    @NotNull
    private static final a c = null;

    @NotNull
    private final j a;

    @NotNull
    private final j b;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends k<UpdateUserTagsRes> {
        final /* synthetic */ c g;

        b(c r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((UpdateUserTagsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            c r0 = this.g;
            if (r0 == null) goto L6;
            r0.onError(r3, r2);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((UpdateUserTagsRes) r1, r2, r4);
        }

        public void x(@NotNull UpdateUserTagsRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            if (r.u(r3) == false) goto L7;
            c r4 = this.g;
            if (r4 == null) goto L11;
            r4.onSuccess();
            return;
        L11:
            return;
        L7:
            c r6 = this.g;
            if (r6 == null) goto L13;
            r6.onError((int) r3, r5);
            return;
        }
    }

    static {
        c = new a(null);
    }

    public InterestLabelService() {
        this.a = kotlin.k.a(LazyThreadSafetyMode.NONE, InterestLabelService$mData$2.INSTANCE);
        this.b = kotlin.k.b(InterestLabelService$rpcService$2.INSTANCE);
    }

    public static final /* synthetic */ InterestLabelModuleData b(InterestLabelService r0) {
        return r0.c();
    }

    private final InterestLabelModuleData c() {
        return (InterestLabelModuleData) this.a.getValue();
    }

    private final net.ihago.rec.srv.usertag.a d() {
        return (net.ihago.rec.srv.usertag.a) this.b.getValue();
    }

    @Override // com.yy.hiyo.user.interest.a
    public boolean Ek() {
        if (com.yy.base.env.a.e() == false) goto L6;
        return false;
    L6:
        if (InterestLabelSP.a.f() == true) goto L8;
        return false;
    L8:
        if (com.yy.appbase.account.b.u() == false) goto L15;
        if (Intrinsics.c(d.S.getTest(), com.yy.appbase.abtest.newab.a.f) == true) goto L12;
        return false;
    L12:
        if (e() == false) goto L18;
        return true;
    L18:
        return false;
    L15:
        return Intrinsics.c(d.T.getTest(), com.yy.appbase.abtest.newab.a.f);
    }

    @Override // com.yy.hiyo.user.interest.a
    public void Od(@Nullable List<String> r4, @Nullable c r5) {
        m.l("InterestLabelService", "updateUserInterest, labels=" + r4, new Object[0]);
        if (com.yy.base.utils.r.f(r4) == true) goto L6;
        r.o().H(new UpdateUserTagsReq.Builder().tag_ids(r4).build(), new b(r5));
        return;
    }

    @Override // com.yy.hiyo.user.interest.a
    @NotNull
    public InterestLabelModuleData a() {
        return c();
    }

    public boolean e() {
        DeepLinkService r0 = DeepLinkService.a;
        String r1 = r0.n();
        int r2 = r0.y(r0.o());
        if (r2 != com.yy.appbase.yyuri.a.l) goto L5;
    L8:
        boolean r3 = true;
    L10:
        if (r0.x() == true) goto L21;
        if (r3 == true) goto L22;
        if (r1 != null) goto L14;
    L16:
        boolean r4 = false;
    L17:
        if (r4 == true) goto L23;
        return false;
    L23:
        return true;
    L14:
        if (h.U(r1, "game", false, 2, null) != true) goto L16;
        r4 = true;
        goto L17
    L22:
        return true;
    L21:
        return true;
    L5:
        if (r2 == com.yy.appbase.yyuri.a.r) goto L8;
        r3 = false;
        goto L10
    }

    @Override // com.yy.hiyo.user.interest.a
    public void jb(int r2, @Nullable com.yy.hiyo.user.interest.callback.b r3) {
        Message r0 = new Message();
        r0.arg1 = r2;
        r0.what = e.G;
        r0.obj = r3;
        v.r().v(r0);
    }

    @Override // com.yy.hiyo.user.interest.a
    public void tf(@Nullable final com.yy.hiyo.user.interest.callback.a r4) {
        m.l("InterestLabelService", "fetchUserInterestLabel", new Object[0]);
        GetUserTagsReq r0 = new GetUserTagsReq.Builder().build();
        net.ihago.rec.srv.usertag.a r1 = d();
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.b(r0).a().a(new InterestLabelService$fetchUserInterestLabel$1(r4, this)).a(new InterestLabelService$fetchUserInterestLabel$2(r4));
    }

    @Override // com.yy.hiyo.user.interest.a
    public void wC(@Nullable final com.yy.hiyo.user.interest.callback.a r4) {
        m.l("InterestLabelService", "fetchAllInterestLabel", new Object[0]);
        GetAllTagListReq r0 = new GetAllTagListReq.Builder().build();
        net.ihago.rec.srv.usertag.a r1 = d();
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.a(r0).a().a(new InterestLabelService$fetchAllInterestLabel$1(r4, this)).a(new InterestLabelService$fetchAllInterestLabel$2(r4));
    }
}
