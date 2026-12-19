package com.yy.hiyo.cactivity.create;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.base.utils.t1;
import com.yy.base.utils.w1;
import com.yy.hiyo.proto.p0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.ActInfo;
import net.ihago.channel.srv.callact.AwardConfig;
import net.ihago.channel.srv.callact.CreateReq;
import net.ihago.channel.srv.callact.CreateRes;
import net.ihago.channel.srv.callact.ModifyReq;
import net.ihago.channel.srv.callact.ModifyRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class CreateService implements com.yy.hiyo.cactivity.base.service.f {

    @NotNull
    private com.yy.hiyo.cactivity.base.service.a a;

    public static final class a implements com.yy.appbase.service.oos.b {
        final /* synthetic */ com.yy.appbase.callback.b<String> a;

        a(com.yy.appbase.callback.b<String> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@Nullable UploadObjectRequest r2, int r3, @Nullable Exception r4) {
            com.yy.appbase.callback.b<String> r5 = this.a;
            if (r5 == null) goto L10;
            if (r4 == null) goto L7;
            String r6 = r4.getMessage();
            if (r6 == null) goto L7;
        L8:
            r5.W8(r3, r6, new Object[0]);
            return;
        L7:
            r6 = "";
            goto L8
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@Nullable UploadObjectRequest r3) {
            if (r3 == null) goto L4;
            String r4 = r3.mUrl;
        L5:
            String r5 = t1.p(r4);
            com.yy.appbase.callback.b<String> r0 = this.a;
            if (r0 == null) goto L9;
            r0.O1(r5, new Object[0]);
            return;
        L9:
            return;
        L4:
            r4 = null;
            goto L5
        }
    }

    public CreateService() {
        this.a = new com.yy.hiyo.cactivity.base.service.a(null, 1, null);
    }

    @Override // com.yy.hiyo.cactivity.base.service.f
    public void a(@NotNull com.yy.hiyo.cactivity.base.param.a r3) {
        Intrinsics.checkNotNullParameter(r3, "createParam");
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.b.a;
        r0.obj = r3;
        com.yy.framework.core.v.r().v(r0);
        g(new com.yy.hiyo.cactivity.base.service.a(r3.a()));
    }

    @Override // com.yy.hiyo.cactivity.base.service.f
    public void b(@NotNull ActInfo r2, @NotNull ActInfo r3, @Nullable final com.yy.appbase.callback.b<ModifyRes> r4) {
        Intrinsics.checkNotNullParameter(r2, "actInfo");
        Intrinsics.checkNotNullParameter(r3, "selector");
        ModifyReq r5 = new ModifyReq.Builder().act_info(r2).set_fields(r3).build();
        p0.a r6 = p0.a;
        Object r7 = net.ihago.channel.srv.callact.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r7, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r5, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.channel.srv.callact.a) ((com.yy.hiyo.proto.l) r7)).v(r5).a().a(new CreateService$requestModify$1(r4)).a(new CreateService$requestModify$2(r4));
    }

    @Override // com.yy.hiyo.cactivity.base.service.f
    public void c(@NotNull String r7, @Nullable com.yy.appbase.callback.b<String> r8) {
        Intrinsics.checkNotNullParameter(r7, "path");
        String r0 = w1.L(r7);
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        r0 = ".jpg";
    L11:
        ((com.yy.appbase.service.y) ServiceManagerProxy.c().U(com.yy.appbase.service.y.class)).bf("channelActivity/" + (System.currentTimeMillis() / ((long) 1000)) + com.yy.appbase.account.b.n() + r0, r7, new a(r8));
        return;
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    @Override // com.yy.hiyo.cactivity.base.service.f
    @NotNull
    public com.yy.hiyo.cactivity.base.service.a d() {
        return this.a;
    }

    @Override // com.yy.hiyo.cactivity.base.service.f
    public void e(@NotNull com.yy.hiyo.cactivity.base.param.b r3) {
        Intrinsics.checkNotNullParameter(r3, "editParam");
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.b.d;
        r0.obj = r3;
        com.yy.framework.core.v.r().v(r0);
    }

    @Override // com.yy.hiyo.cactivity.base.service.f
    public void f(@NotNull String r2, @NotNull String r3, @NotNull String r4, @Nullable String r5, long r6, long r8, boolean r10, @NotNull String r11, @NotNull List<AwardConfig> r12, @Nullable final com.yy.appbase.callback.b<CreateRes> r13) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r3, "activityTitle");
        Intrinsics.checkNotNullParameter(r4, "activityDesc");
        Intrinsics.checkNotNullParameter(r11, "themeId");
        Intrinsics.checkNotNullParameter(r12, "awards");
        CreateReq.Builder r0 = new CreateReq.Builder();
        r0.cid = r2;
        r0.name = r3;
        r0.desc = r4;
        String r7 = CommonExtensionsKt.h(r5);
        if (r7 == null) goto L5;
        r0.cover = r7;
    L5:
        r0.start_at = r6;
        r0.end_at = r8;
        r0.is_allow_guest = r10;
        r0.theme_id = r11;
        r0.award_config = r12;
        CreateReq r9 = r0.build();
        p0.a r14 = p0.a;
        Object r15 = net.ihago.channel.srv.callact.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r15, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r9, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.channel.srv.callact.a) ((com.yy.hiyo.proto.l) r15)).f(r9).a().a(new CreateService$requestCreate$1(r13)).a(new CreateService$requestCreate$2(r13));
    }

    public void g(@NotNull com.yy.hiyo.cactivity.base.service.a r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }
}
