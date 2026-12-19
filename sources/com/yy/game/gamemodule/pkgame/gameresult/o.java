package com.yy.game.gamemodule.pkgame.gameresult;

import android.text.TextUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.teamBattle.ExitGameResultPageReq;
import net.ihago.channel.srv.teamBattle.ExitGameResultPageRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class o {

    @NotNull
    public static final o a = null;

    public static final class a extends com.yy.hiyo.proto.callback.d<ExitGameResultPageRes> {
        a() {
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            com.yy.base.logger.m.l("RequestManager", "requestLeavePage, retryWhenError : canRetry=" + r3 + ", reason=" + r4 + ", code=" + r5, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.l("RequestManager", "requestLeavePage, retryWhenTimeout : canRetry=" + r4, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(ExitGameResultPageRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull ExitGameResultPageRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            com.yy.base.logger.m.l("RequestManager", "requestLeavePage, onResponse : code=" + r3 + ", msg=" + r5, new Object[0]);
        }
    }

    static {
        a = new o();
    }

    private o() {
    }

    public final void a(long r3, long r5, @Nullable String r7) {
        if (TextUtils.isEmpty(r7) == false) goto L5;
        return;
    L5:
        r.o().M(new ExitGameResultPageReq.Builder().exitUid(Long.valueOf(r3)).roomId(r7).uids(kotlin.collections.r.r(new Long[]{Long.valueOf(r3), Long.valueOf(r5)})).build(), new a());
    }
}
