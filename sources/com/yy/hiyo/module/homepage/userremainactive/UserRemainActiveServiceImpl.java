package com.yy.hiyo.module.homepage.userremainactive;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.a4;
import com.yy.appbase.unifyconfig.e;
import com.yy.base.utils.g1;
import com.yy.base.utils.s1;
import com.yy.framework.core.d;
import com.yy.framework.core.m;
import com.yy.framework.core.v;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.api.redpoint.PullFollowMostActiveRoomRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class UserRemainActiveServiceImpl implements com.yy.hiyo.mixmodule.base.a {

    @NotNull
    public static final a f = null;

    @NotNull
    private final m a;

    @NotNull
    private final SharedPreferences b;
    private final SharedPreferences.Editor c;

    @Nullable
    private a4.a d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements e<a4> {
        final /* synthetic */ UserRemainActiveServiceImpl a;
        final /* synthetic */ Function1<a4.a, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        b(UserRemainActiveServiceImpl r1, Function1<? super a4.a, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable a4 r5) {
            StringBuilder r0 = new StringBuilder();
            r0.append("getFollowMostActiveLiveNotifyConfigAsync:");
            a4.a r1 = null;
            if (r5 == null) goto L5;
            a4.a r2 = r5.a();
        L6:
            r0.append(r2);
            com.yy.base.logger.m.l("UserRemainActiveServiceImpl", r0.toString(), new Object[0]);
            if (r5 == null) goto L9;
            r1 = r5.a();
        L9:
            if (r1 != null) goto L11;
            return;
        L11:
            UserRemainActiveServiceImpl.b(this.a, r5.a());
            Function1<a4.a, Unit> r3 = this.b;
            a4.a r6 = r5.a();
            Intrinsics.e(r6);
            r3.invoke(r6);
            UnifyConfig.INSTANCE.unregisterListener(BssCode.USER_REMAIN_ACTIVE_NOTIFY, this);
            return;
        L5:
            r2 = null;
            goto L6
        }

        @Override // com.yy.appbase.unifyconfig.e
        public /* bridge */ /* synthetic */ void le(com.yy.appbase.unifyconfig.config.a r1) {
            a((a4) r1);
        }
    }

    static {
        f = new a(null);
    }

    public UserRemainActiveServiceImpl(@NotNull m r8) {
        Intrinsics.checkNotNullParameter(r8, "baseEnv");
        this.a = r8;
        SharedPreferences r9 = g1.g(g1.a, null, "user_remain_active_sp", 0, 5, null);
        this.b = r9;
        this.c = r9.edit();
    }

    public static final /* synthetic */ void b(UserRemainActiveServiceImpl r0, a4.a r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void c(UserRemainActiveServiceImpl r0, PullFollowMostActiveRoomRsp r1) {
        r0.u(r1);
    }

    private final void e(Function1<? super a4.a, Unit> r4) {
        UnifyConfig.INSTANCE.getConfigData(BssCode.USER_REMAIN_ACTIVE_NOTIFY, new b(this, r4));
    }

    private final a4.a f() {
        if (this.d == null) goto L7;
        com.yy.base.logger.m.l("UserRemainActiveServiceImpl", "followMostActiveLiveNotifyData:" + this.d, new Object[0]);
    L6:
        return this.d;
    L7:
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.USER_REMAIN_ACTIVE_NOTIFY);
        a4.a r4 = null;
        if ((r0 instanceof a4) == false) goto L10;
        a4 r1 = (a4) r0;
    L11:
        if (r1 == null) goto L13;
        r4 = r1.a();
    L13:
        this.d = r4;
        com.yy.base.logger.m.l("UserRemainActiveServiceImpl", "getFollowMostActiveLiveNotifyConfigSync:" + this.d, new Object[0]);
        goto L6
    L10:
        r1 = null;
        goto L11
    }

    private final boolean n() {
        long r0 = h();
        int r2 = i();
        int r3 = l();
        long r4 = System.currentTimeMillis();
        boolean r1 = s1.r(r4, r0);
        com.yy.base.logger.m.l("UserRemainActiveServiceImpl", "remindTimes:" + r2 + ", remindTimesLimit:" + r3 + ", sameDay:" + r1, new Object[0]);
        if (r1 == false) goto L8;
        if (r2 >= r3) goto L7;
        if (r3 <= 0) goto L7;
        s(r2 + 1);
    L11:
        return false;
    L7:
        return true;
    L8:
        q(r4);
        if (r3 <= 0) goto L12;
        s(1);
        goto L11
    L12:
        return true;
    }

    private final boolean p() {
        a4.a r0 = f();
        com.yy.base.logger.m.l("UserRemainActiveServiceImpl", "notEnterChannelInLongTime : " + r0, new Object[0]);
        if (r0 != null) goto L7;
        e(new UserRemainActiveServiceImpl$notEnterChannelInLongTime$1(this));
        return false;
    L7:
        if ((System.currentTimeMillis() - d()) <= r0.a()) goto L10;
        return true;
    L10:
        return false;
    }

    private final void u(PullFollowMostActiveRoomRsp r7) {
        com.yy.base.logger.m.l("UserRemainActiveServiceImpl", "showRemind:" + r7.room_info.nick, new Object[0]);
        Message r0 = Message.obtain();
        r0.what = d.MSG_SHOW_FOLLOW_MOST_ACTIVE_ROOM;
        Bundle r2 = new Bundle();
        Long r3 = r7.room_info.owner;
        Intrinsics.checkNotNullExpressionValue(r3, "room.room_info.owner");
        r2.putLong("uid", r3.longValue());
        r2.putString("avatar", r7.room_info.avatar);
        r2.putString("roomId", r7.room_info.room_id);
        r2.putString(RemoteMessageConst.Notification.CONTENT, this.a.getContext().getString(R.string.notify_content_follow_user_active_ing, new Object[]{r7.room_info.nick}));
        r2.putString("gid", r7.room_info.game_id);
        r2.putInt("channel_toast_from", 2);
        r2.putString("token", r7.room_info.token);
        r0.obj = r2;
        v.r().v(r0);
    }

    public long d() {
        return this.b.getLong("EnterChannelTime", Long.MAX_VALUE);
    }

    public long h() {
        return this.b.getLong("remindDay", Long.MAX_VALUE);
    }

    public int i() {
        return this.b.getInt("RemindTimesInOneDay", 0);
    }

    public int l() {
        a4.a r0 = f();
        com.yy.base.logger.m.l("UserRemainActiveServiceImpl", "getRemindTimesLimit : " + r0, new Object[0]);
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.b();
    }

    public void q(long r3) {
        this.c.putLong("remindDay", r3).apply();
    }

    @Override // com.yy.hiyo.mixmodule.base.a
    public void qB(long r3) {
        this.c.putLong("EnterChannelTime", r3).apply();
    }

    public void s(int r3) {
        this.c.putInt("RemindTimesInOneDay", r3).apply();
    }

    public void t() {
        if (n() == false) goto L6;
        return;
    L6:
        if (p() == true) goto L8;
        return;
    L8:
        new com.yy.hiyo.module.homepage.userremainactive.a().a(new UserRemainActiveServiceImpl$showRecommendLiveFloatView$1(this));
    }
}
