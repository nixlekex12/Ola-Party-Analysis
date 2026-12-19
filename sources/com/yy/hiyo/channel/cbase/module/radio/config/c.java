package com.yy.hiyo.channel.cbase.module.radio.config;

import android.os.Build;
import androidx.lifecycle.d0;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.u;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.omega.api.socialmedia.BeautyLevelEnum;
import net.ihago.omega.api.socialmedia.GetVideoConfigReq;
import net.ihago.omega.api.socialmedia.GetVideoConfigRes;
import net.ihago.omega.api.socialmedia.MobileDeviceSpec;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends d0 {
    private int a;

    public static final class a extends com.yy.hiyo.proto.callback.d<GetVideoConfigRes> {
        final /* synthetic */ c d;
        final /* synthetic */ com.yy.base.callback.a<Integer> f;

        a(c r1, com.yy.base.callback.a<Integer> r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            m.l("LiveConfigPresenter", "retryWhenError", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.l("LiveConfigPresenter", "retryWhenTimeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetVideoConfigRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetVideoConfigRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            int r4 = 0;
            m.l("LiveConfigPresenter", "onResponse,beauty level:" + r2.beauty + ' ', new Object[0]);
            c r6 = this.d;
            BeautyLevelEnum r7 = r2.beauty;
            if (r7 != BeautyLevelEnum.BEAUTY_HIGH) goto L6;
        L9:
            c.Ze(r6, r4);
            if (g.f == false) goto L14;
            int r8 = d1.l("OF_DEVICE_LEVEL", -1);
            if (r8 <= (-1)) goto L14;
            c.Ze(this.d, r8);
        L14:
            this.f.onResponse(Integer.valueOf(c.Ye(this.d)));
            return;
        L6:
            if (r7 != BeautyLevelEnum.BEAUTY_NORMAL) goto L8;
            r4 = 1;
            goto L9
        L8:
            r4 = 2;
            goto L9
        }
    }

    public c() {
        this.a = -1;
    }

    public static /* synthetic */ void Xe(c r0, com.yy.base.callback.a r1) {
        bf(r0, r1);
    }

    public static final /* synthetic */ int Ye(c r0) {
        return r0.a;
    }

    public static final /* synthetic */ void Ze(c r0, int r1) {
        r0.a = r1;
    }

    private static final void bf(c r3, com.yy.base.callback.a r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$callback");
        MobileDeviceSpec.Builder r0 = new MobileDeviceSpec.Builder().cpu(u.e()).model(Build.MODEL).android_version(Build.VERSION.RELEASE).ram_size_mb(Integer.valueOf(com.yy.base.utils.xml.a.c()));
        GetVideoConfigReq r1 = new GetVideoConfigReq.Builder().spec(r0.build()).build();
        r.o().M(r1, new a(r3, r4));
    }

    public void af(@NotNull final com.yy.base.callback.a<Integer> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        int r0 = this.a;
        if (r0 == (-1)) goto L5;
        r3.onResponse(Integer.valueOf(r0));
        return;
    L5:
        com.yy.base.taskexecutor.u.q(new b(this, r3));
    }
}
