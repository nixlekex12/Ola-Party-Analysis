package com.yy.hiyo.cactivity.base.bean;

import biz.UserInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import java.util.List;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import net.ihago.channel.srv.callact.ActDetail;
import net.ihago.channel.srv.callact.ActInfo;
import net.ihago.channel.srv.callact.AwardConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class b {
    @NotNull
    public static final a a(@NotNull ActDetail r32) {
        Intrinsics.checkNotNullParameter(r32, "<this>");
        ActInfo r1 = r32.act_info;
        com.yy.hiyo.cactivity.base.service.d r2 = (com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class);
        if (r2 == null) goto L7;
        com.yy.hiyo.cactivity.base.service.c r3 = r2.O9();
        if (r3 == null) goto L7;
        ActInfo r4 = r32.act_info;
        Intrinsics.checkNotNullExpressionValue(r4, "act_info");
        r3.b(r4);
    L7:
        ActInfo r5 = r32.act_info;
        Intrinsics.checkNotNullExpressionValue(r5, "act_info");
        String r6 = r1.act_id;
        Intrinsics.checkNotNullExpressionValue(r6, "actInfo.act_id");
        String r7 = r1.cid;
        Intrinsics.checkNotNullExpressionValue(r7, "actInfo.cid");
        Long r8 = r32.book_total;
        Intrinsics.checkNotNullExpressionValue(r8, "book_total");
        long r9 = r8.longValue();
        Boolean r10 = r32.is_uid_booked;
        Intrinsics.checkNotNullExpressionValue(r10, "is_uid_booked");
        boolean r11 = r10.booleanValue();
        List<UserInfo> r12 = r32.book_users;
        Intrinsics.checkNotNullExpressionValue(r12, "book_users");
        Long r13 = r1.uid;
        Intrinsics.checkNotNullExpressionValue(r13, "actInfo.uid");
        long r14 = r13.longValue();
        String r15 = r1.name;
        Intrinsics.checkNotNullExpressionValue(r15, "actInfo.name");
        String r16 = r1.desc;
        Intrinsics.checkNotNullExpressionValue(r16, "actInfo.desc");
        String r17 = r1.cover;
        Intrinsics.checkNotNullExpressionValue(r17, "actInfo.cover");
        Integer r18 = r1.status;
        Intrinsics.checkNotNullExpressionValue(r18, "actInfo.status");
        int r19 = r18.intValue();
        Long r20 = r1.start_at;
        Intrinsics.checkNotNullExpressionValue(r20, "actInfo.start_at");
        long r110 = r20.longValue();
        Long r21 = r1.end_at;
        Intrinsics.checkNotNullExpressionValue(r21, "actInfo.end_at");
        long r22 = r21.longValue();
        Boolean r23 = r1.is_allow_guest;
        Intrinsics.checkNotNullExpressionValue(r23, "actInfo.is_allow_guest");
        boolean r24 = r23.booleanValue();
        String r25 = r1.theme_id;
        Intrinsics.checkNotNullExpressionValue(r25, "actInfo.theme_id");
        String r26 = r1.jump_url;
        Intrinsics.checkNotNullExpressionValue(r26, "actInfo.jump_url");
        Boolean r27 = r1.is_illegal;
        Intrinsics.checkNotNullExpressionValue(r27, "actInfo.is_illegal");
        boolean r28 = r27.booleanValue();
        String r29 = r32.cinfo.room_avatar;
        Intrinsics.checkNotNullExpressionValue(r29, "cinfo.room_avatar");
        String r30 = r32.cinfo.name;
        Intrinsics.checkNotNullExpressionValue(r30, "cinfo.name");
        f r31 = new f(r29, r30, (int) r32.onlines.longValue());
        Boolean r0 = r1.is_official;
        Intrinsics.checkNotNullExpressionValue(r0, "actInfo.is_official");
        return new a(r5, r6, r7, r9, r11, r12, r14, r15, r16, r17, r19, r110, r22, r24, r25, r26, r28, r31, r0.booleanValue());
    }

    @NotNull
    public static final Map<String, String> b(@NotNull a r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return c(r1.i());
    }

    @NotNull
    public static final Map<String, String> c(@Nullable ActInfo r1) {
        if (r1 == null) goto L6;
        List<AwardConfig> r2 = r1.award_config;
        Intrinsics.checkNotNullExpressionValue(r2, "award_config");
        if ((!r2.isEmpty()) == false) goto L6;
        String r3 = "2";
    L8:
        return j0.e(o.a("if_award", r3));
    L6:
        r3 = "1";
        goto L8
    }
}
