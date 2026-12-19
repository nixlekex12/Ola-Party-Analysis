package com.yy.hiyo.channel.module.recommend.v2.main;

import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.u7;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.hiyo.mvp.base.BasePresenter;
import java.util.Calendar;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import net.ihago.rec.srv.home.GetFriendStatusReq;
import net.ihago.rec.srv.home.GetFriendStatusRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class MultiVideoToastPresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> {
    private int a;
    private int b;
    private int c;
    private long d;

    public static final class a extends com.yy.hiyo.proto.callback.k<GetFriendStatusRes> {
        final /* synthetic */ MultiVideoToastPresenter g;
        final /* synthetic */ Ref$IntRef h;

        a(MultiVideoToastPresenter r1, Ref$IntRef r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetFriendStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.base.logger.m.l("MultiVideoToastPresenter", "showToast requestData error:%s, code:%s", new Object[]{r3, Integer.valueOf(r4)});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetFriendStatusRes) r1, r2, r4);
        }

        public void x(@NotNull GetFriendStatusRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.w(r3, r4, r6);
            int r5 = r3.FriendStatuses.size();
            com.yy.base.logger.m.l("MultiVideoToastPresenter", "showToast requestData:%s", new Object[]{Integer.valueOf(r5)});
            if (r5 < MultiVideoToastPresenter.Xe(this.g)) goto L6;
            Ref$IntRef r7 = this.h;
            int r8 = r7.element + 1;
            r7.element = r8;
            d1.w("key_multi_video_toast_count", r8);
            d1.x("key_multi_video_toast_time", System.currentTimeMillis());
            Message r9 = Message.obtain();
            Bundle r10 = new Bundle();
            r10.putString("tips", x0.l(R.string.short_tips_multi_video_guide, new Object[]{Integer.valueOf(r5)}));
            r10.putLong("delay", MultiVideoToastPresenter.Ye(this.g));
            r9.setData(r10);
            r9.what = com.yy.framework.core.d.MSG_SHOW_MULTI_VIDEO_TOAST;
            com.yy.framework.core.v.r().v(r9);
            return;
        }
    }

    public MultiVideoToastPresenter() {
        this.a = -1;
        this.b = 2;
        this.c = 3;
        this.d = 5000;
    }

    public static final /* synthetic */ int Xe(MultiVideoToastPresenter r0) {
        return r0.c;
    }

    public static final /* synthetic */ long Ye(MultiVideoToastPresenter r2) {
        return r2.d;
    }

    public final void Ze(int r1) {
        this.a = r1;
    }

    public final void showToast(int r8) {
        if (Intrinsics.c(com.yy.appbase.abtest.newab.a.f, com.yy.appbase.abtest.newab.d.I.getTest()) == true) goto L6;
        com.yy.base.logger.m.l("MultiVideoToastPresenter", "showToast abValue not b", new Object[0]);
        return;
    L6:
        int r0 = this.a;
        if (r0 != r8) goto L10;
        com.yy.base.logger.m.l("MultiVideoToastPresenter", "showToast preType:%s is sameType:%s", new Object[]{Integer.valueOf(r0), Integer.valueOf(r8)});
        return;
    L10:
        this.a = r8;
        if (r8 == 12) goto L14;
        com.yy.base.logger.m.l("MultiVideoToastPresenter", "showToast is not radio type, type:%s", new Object[]{Integer.valueOf(r8)});
        return;
    L14:
        u7 r9 = (u7) UnifyConfig.INSTANCE.getConfigData(BssCode.MULTI_VIDEO_GUIDE);
        if (r9 == null) goto L19;
        u7.a r10 = r9.a();
        if (r10 == null) goto L19;
        this.b = r10.b();
        this.c = r10.a();
        this.d = r10.c();
    L19:
        com.yy.base.logger.m.l("MultiVideoToastPresenter", "showToast maxCount:%s, friendCount:%s, showDelay:%s", new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.c), Long.valueOf(this.d)});
        Ref$IntRef r11 = new Ref$IntRef();
        r11.element = d1.l("key_multi_video_toast_count", 0);
        if (com.yy.base.utils.m.s(Calendar.getInstance(), d1.n("key_multi_video_toast_time", 0)) == true) goto L22;
        com.yy.base.logger.m.l("MultiVideoToastPresenter", "showToast is not today", new Object[0]);
        r11.element = 0;
    L22:
        int r1 = r11.element;
        if (r1 < this.b) goto L26;
        com.yy.base.logger.m.l("MultiVideoToastPresenter", "showToast count is max, count:%s, maxsCount:%s", new Object[]{Integer.valueOf(r1), Integer.valueOf(this.b)});
        return;
    L26:
        com.yy.hiyo.proto.r.o().H(new GetFriendStatusReq.Builder().build(), new a(this, r11));
    }
}
