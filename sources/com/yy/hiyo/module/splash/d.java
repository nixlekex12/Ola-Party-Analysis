package com.yy.hiyo.module.splash;

import android.text.TextUtils;
import com.yy.base.utils.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.srv.splash.RedirectTargetType;
import net.ihago.base.srv.splash.SplashRankUserInfo;
import net.ihago.base.srv.splash.UserSplashConfig;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d {
    public static final boolean a(@NotNull UserSplashConfig r8) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        com.yy.base.logger.m.l("SplashManager", "checkSplashValid id: " + r8.splash_id + ", mId: " + r8.theme_id, new Object[0]);
        if (TextUtils.isEmpty(r8.splash_id) == false) goto L6;
        com.yy.base.logger.m.d("SplashManager", "splashId is null", new Object[0]);
        return false;
    L6:
        long r4 = System.currentTimeMillis();
        com.yy.base.logger.m.l("SplashManager", "checkSplashValid current: " + r4, new Object[0]);
        Long r0 = r8.start_time;
        Intrinsics.checkNotNullExpressionValue(r0, "start_time");
        if (r0.longValue() <= r4) goto L10;
        com.yy.base.logger.m.l("SplashManager", "checkSplashValid start time is large mStartTime: " + r8.start_time, new Object[0]);
        return false;
    L10:
        Long r1 = r8.end_time;
        Intrinsics.checkNotNullExpressionValue(r1, "end_time");
        if (r1.longValue() >= r4) goto L14;
        com.yy.base.logger.m.l("SplashManager", "checkSplashValid end time is small mEndTime: " + r8.end_time, new Object[0]);
        return false;
    L14:
        Integer r2 = r8.duration;
        Intrinsics.checkNotNullExpressionValue(r2, "duration");
        if (r2.intValue() > 0) goto L19;
        com.yy.base.logger.m.l("SplashManager", "checkSplashValid duration is invalid mDuration: " + r8.duration, new Object[0]);
        return false;
    L19:
        if (TextUtils.isEmpty(r8.resource_url) == false) goto L27;
        Integer r3 = r8.redirect_type;
        int r5 = RedirectTargetType.TargetAdvertise.getValue();
        if (r3 != null) goto L24;
    L25:
        com.yy.base.logger.m.l("SplashManager", "checkSplashValid mResourceUrl is null", new Object[0]);
        return false;
    L24:
        if (r3.intValue() != r5) goto L25;
    L27:
        Integer r6 = r8.redirect_type;
        int r7 = RedirectTargetType.TargetRank.getValue();
        if (r6 != null) goto L31;
        return true;
    L31:
        if (r6.intValue() != r7) goto L54;
        long r9 = r4 / ((long) 1000);
        Long r10 = r8.rank_info.effective_end;
        Intrinsics.checkNotNullExpressionValue(r10, "rank_info.effective_end");
        if (r9 > r10.longValue()) goto L52;
        Long r11 = r8.rank_info.effective_end;
        Intrinsics.checkNotNullExpressionValue(r11, "rank_info.effective_end");
        if (r11.longValue() <= 0) goto L52;
        if (r.t(r8.rank_info.users) >= 3) goto L41;
        com.yy.base.logger.m.l("SplashManager", "checkSplashValid users size is invalid: " + r.t(r8.rank_info.users), new Object[0]);
        return false;
    L41:
        int r12 = r8.rank_info.users.size();
        int r13 = 0;
    L42:
        if (r13 >= r12) goto L60;
        SplashRankUserInfo r14 = r8.rank_info.users.get(r13);
        Intrinsics.checkNotNullExpressionValue(r14, "rank_info.users.get(i)");
        SplashRankUserInfo r15 = r14;
        if (TextUtils.isEmpty(r15.nick_name) == true) goto L45;
        if (TextUtils.isEmpty(r15.image) == true) goto L49;
        r13 = r13 + 1;
        goto L42
    L49:
        com.yy.base.logger.m.l("SplashManager", "checkSplashValid rank user image is null: " + r13, new Object[0]);
        return false;
    L45:
        com.yy.base.logger.m.l("SplashManager", "checkSplashValid rank user nick is null: " + r13, new Object[0]);
        return false;
    L60:
        return true;
    L52:
        com.yy.base.logger.m.l("SplashManager", "checkSplashValid effectiveEnd is invalid: " + r8.rank_info.effective_end, new Object[0]);
        return false;
    L54:
        return true;
    }
}
