package com.yy.hiyo.channel.component.randomavator;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.proto.callback.d;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.ECode;
import net.ihago.room.api.rrec.GetRadioPostReq;
import net.ihago.room.api.rrec.GetRadioPostRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class RandomAvatarPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    @NotNull
    public static final a i = null;

    @NotNull
    private final List<String> h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends d<GetRadioPostRes> {
        final /* synthetic */ RandomAvatarPresenter d;
        final /* synthetic */ com.yy.base.callback.a<List<String>> f;

        b(RandomAvatarPresenter r1, com.yy.base.callback.a<List<String>> r2) {
            this.d = r1;
            this.f = r2;
        }

        public static /* synthetic */ void m(com.yy.base.callback.a r0, RandomAvatarPresenter r1) {
            p(r0, r1);
        }

        public static /* synthetic */ void n(com.yy.base.callback.a r0, RandomAvatarPresenter r1) {
            q(r0, r1);
        }

        private static final void p(com.yy.base.callback.a r1, RandomAvatarPresenter r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (r1 == null) goto L6;
            r1.onResponse(RandomAvatarPresenter.jf(r2));
            return;
        }

        private static final void q(com.yy.base.callback.a r1, RandomAvatarPresenter r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (r1 == null) goto L6;
            r1.onResponse(RandomAvatarPresenter.jf(r2));
            return;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            m.l("RandomAvatarPresenter", "getRandomAvatar 结果:%s", new Object[]{Integer.valueOf(r4)});
            final com.yy.base.callback.a<List<String>> r5 = this.f;
            final RandomAvatarPresenter r6 = this.d;
            u.W(new com.yy.hiyo.channel.component.randomavator.a(r5, r6));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.l("RandomAvatarPresenter", "getRandomAvatar 结果: timeout", new Object[0]);
            final com.yy.base.callback.a<List<String>> r0 = this.f;
            final RandomAvatarPresenter r1 = this.d;
            u.W(new com.yy.hiyo.channel.component.randomavator.b(r0, r1));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetRadioPostRes r1, long r2, String r4) {
            o(r1, r2, r4);
        }

        public void o(@NotNull GetRadioPostRes r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
            super.l(r6, r7, r9);
            m.l("RandomAvatarPresenter", "getRandomAvatar code:%s", new Object[]{Long.valueOf(r7)});
            if (r7 != ECode.EOK.getValue()) goto L7;
            m.l("RandomAvatarPresenter", "getRandomAvatar size:%s", new Object[]{Integer.valueOf(r6.img_urls.size())});
            if (r.f(r6.img_urls) == true) goto L7;
            List r8 = RandomAvatarPresenter.jf(this.d);
            List<String> r10 = r6.img_urls;
            Intrinsics.checkNotNullExpressionValue(r10, "message.img_urls");
            r8.addAll(r10);
        L7:
            com.yy.base.callback.a<List<String>> r11 = this.f;
            if (r11 == null) goto L11;
            r11.onResponse(RandomAvatarPresenter.jf(this.d));
            return;
        }
    }

    static {
        i = new a(null);
    }

    public RandomAvatarPresenter() {
        this.h = new ArrayList();
    }

    public static final /* synthetic */ List jf(RandomAvatarPresenter r0) {
        return r0.h;
    }

    @NotNull
    public final String kf() {
        if (r.f(this.h) == true) goto L6;
        Random r0 = new Random();
        List<String> r1 = this.h;
        return r1.get(r0.nextInt(r1.size()));
    L6:
        return "";
    }

    public final void lf(@Nullable com.yy.base.callback.a<List<String>> r4) {
        if (r.f(this.h) == true) goto L7;
        if (r4 == null) goto L9;
        r4.onResponse(this.h);
        return;
    L9:
        return;
    L7:
        GetRadioPostReq r0 = new GetRadioPostReq.Builder().build();
        com.yy.hiyo.proto.r.o().M(r0, new b(this, r4));
    }
}
