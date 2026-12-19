package com.yy.hiyo.channel.component.youtubeshare.model;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.ShareLinkBean;
import com.yy.hiyo.proto.callback.d;
import com.yy.hiyo.proto.r;
import kotlin.Unit;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.GetYoutuParamReq;
import net.ihago.channel.srv.mgr.GetYoutuParamRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final C1375a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.youtubeshare.model.a$a, reason: collision with other inner class name */
    public static final class C1375a {
        private C1375a() {
        }

        public /* synthetic */ C1375a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends d<GetYoutuParamRes> {
        final /* synthetic */ String d;
        final /* synthetic */ n<Long, String, ShareLinkBean, Unit> f;

        /* JADX WARN: Multi-variable type inference failed */
        b(String r1, n<? super Long, ? super String, ? super ShareLinkBean, Unit> r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            m.l("ShareLinkModel", "fetchLinkInfo retryWhenError canRetry: " + r3 + ", reason: " + r4 + ", code: " + r5, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.l("ShareLinkModel", "fetchLinkInfo retryWhenTimeout canRetry: " + r4, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetYoutuParamRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetYoutuParamRes r20, long r21, @Nullable String r23) {
            Intrinsics.checkNotNullParameter(r20, CrashHianalyticsData.MESSAGE);
            m.l("ShareLinkModel", "fetchLinkInfo result code: " + r21 + ", msg: " + r23 + ", url: " + this.d + ", message: " + r20, new Object[0]);
            if (r21 != 0) goto L10;
            Long r7 = r20.result.errcode;
            if (r7 == null) goto L10;
            if (r7.longValue() != 0) goto L10;
            String r11 = r20.youtu_param.desc;
            Intrinsics.checkNotNullExpressionValue(r11, "message.youtu_param.desc");
            String r12 = r20.youtu_param.open_link;
            Intrinsics.checkNotNullExpressionValue(r12, "message.youtu_param.open_link");
            String r13 = r20.youtu_param.thumb;
            Intrinsics.checkNotNullExpressionValue(r13, "message.youtu_param.thumb");
            Integer r5 = r20.youtu_param.thumb_h;
            Intrinsics.checkNotNullExpressionValue(r5, "message.youtu_param.thumb_h");
            int r14 = r5.intValue();
            Integer r6 = r20.youtu_param.thumb_w;
            Intrinsics.checkNotNullExpressionValue(r6, "message.youtu_param.thumb_w");
            int r15 = r6.intValue();
            String r8 = r20.youtu_param.title;
            Intrinsics.checkNotNullExpressionValue(r8, "message.youtu_param.title");
            Integer r1 = r20.youtu_param.type;
            Intrinsics.checkNotNullExpressionValue(r1, "message.youtu_param.type");
            this.f.invoke(Long.valueOf(r21), "", new ShareLinkBean(r11, r12, r13, r14, r15, r8, r1.intValue(), this.d));
            return;
        L10:
            this.f.invoke(Long.valueOf(r21), r23, null);
        }
    }

    static {
        a = new C1375a(null);
    }

    public a() {
    }

    public final void a(@NotNull String r4, @NotNull n<? super Long, ? super String, ? super ShareLinkBean, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r5, "block");
        GetYoutuParamReq r0 = new GetYoutuParamReq.Builder().share_url(r4).build();
        r.o().M(r0, new b(r4, r5));
    }
}
