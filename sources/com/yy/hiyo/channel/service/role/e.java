package com.yy.hiyo.channel.service.role;

import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.JoinApplyRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e {
    @NotNull
    public static final a a(@NotNull JoinApplyRes r11, @NotNull ChannelInfo r12) {
        Intrinsics.checkNotNullParameter(r11, "<this>");
        Intrinsics.checkNotNullParameter(r12, "info");
        m.l("JoinApplyRes", "getFailLimitString: res: " + r11.current_join_pay_level + ", " + r11.current_join_active_days + ", " + r11.current_join_active_time + ", " + r11.current_join_mic_average_time + ",info: " + r12.joinPayLevel + ", " + r12.joinActiveDays + ", " + r12.joinActiveTime + ", " + r12.joinActiveMic, new Object[0]);
        ArrayList r0 = new ArrayList();
        ArrayList r2 = new ArrayList();
        Long r3 = r11.current_join_pay_level;
        Intrinsics.checkNotNullExpressionValue(r3, "current_join_pay_level");
        long r4 = r3.longValue();
        long r5 = r12.joinPayLevel;
        Object[] r6 = new Object[1];
        Long r7 = Long.valueOf(r5);
        if (r4 >= r5) goto L5;
        r6[0] = r7;
        String r8 = x0.l(R.string.family_lv_not_enough_vip, r6);
        Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.famil…h_vip, info.joinPayLevel)");
        r0.add(r8);
    L6:
        Long r9 = r11.current_join_active_days;
        Intrinsics.checkNotNullExpressionValue(r9, "current_join_active_days");
        long r10 = r9.longValue();
        long r13 = r12.joinActiveDays;
        Object[] r14 = new Object[1];
        Long r15 = Long.valueOf(r13);
        if (r10 >= r13) goto L9;
        r14[0] = r15;
        String r16 = x0.l(R.string.family_lv_not_enough_active_day, r14);
        Intrinsics.checkNotNullExpressionValue(r16, "getString(R.string.famil…day, info.joinActiveDays)");
        r0.add(r16);
    L10:
        Long r17 = r11.current_join_active_time;
        Intrinsics.checkNotNullExpressionValue(r17, "current_join_active_time");
        long r18 = r17.longValue();
        long r19 = r12.joinActiveTime;
        Object[] r20 = new Object[1];
        Long r21 = Long.valueOf(r19);
        if (r18 >= r19) goto L13;
        r20[0] = r21;
        String r22 = x0.l(R.string.family_lv_not_enough_join_active_time, r20);
        Intrinsics.checkNotNullExpressionValue(r22, "getString(R.string.famil…ime, info.joinActiveTime)");
        r0.add(r22);
    L14:
        Long r110 = r11.current_join_mic_average_time;
        Intrinsics.checkNotNullExpressionValue(r110, "current_join_mic_average_time");
        long r23 = r110.longValue();
        long r24 = r12.joinActiveMic;
        Object[] r25 = new Object[1];
        Long r26 = Long.valueOf(r24);
        if (r23 >= r24) goto L17;
        r25[0] = r26;
        String r1 = x0.l(R.string.family_lv_not_enough_mic_duration, r25);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.famil…tion, info.joinActiveMic)");
        r0.add(r1);
    L18:
        Boolean r111 = r12.joinConditionOr;
        Intrinsics.checkNotNullExpressionValue(r111, "info.joinConditionOr");
        return new a(r111.booleanValue(), r2, r0);
    L17:
        r25[0] = r26;
        String r27 = x0.l(R.string.family_lv_not_enough_mic_duration, r25);
        Intrinsics.checkNotNullExpressionValue(r27, "getString(R.string.famil…tion, info.joinActiveMic)");
        r2.add(r27);
        goto L18
    L13:
        r20[0] = r21;
        String r28 = x0.l(R.string.family_lv_not_enough_join_active_time, r20);
        Intrinsics.checkNotNullExpressionValue(r28, "getString(R.string.famil…ime, info.joinActiveTime)");
        r2.add(r28);
        goto L14
    L9:
        r14[0] = r15;
        String r29 = x0.l(R.string.family_lv_not_enough_active_day, r14);
        Intrinsics.checkNotNullExpressionValue(r29, "getString(R.string.famil…day, info.joinActiveDays)");
        r2.add(r29);
        goto L10
    L5:
        r6[0] = r7;
        String r30 = x0.l(R.string.family_lv_not_enough_vip, r6);
        Intrinsics.checkNotNullExpressionValue(r30, "getString(R.string.famil…h_vip, info.joinPayLevel)");
        r2.add(r30);
        goto L6
    }
}
