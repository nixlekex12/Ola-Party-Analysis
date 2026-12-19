package com.yy.hiyo.channel.plugins.family.base;

import biz.CInfo;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.family.GetFamilyInfoRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {
    @NotNull
    public static final c a(@NotNull GetFamilyInfoRes r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        CInfo r1 = r3.cinfo;
        Intrinsics.checkNotNullExpressionValue(r1, "cinfo");
        c r0 = new c(r1);
        Boolean r2 = r3.new_version;
        Intrinsics.checkNotNullExpressionValue(r2, "res.new_version");
        r0.C(r2.booleanValue());
        Long r4 = r3.member_count;
        Intrinsics.checkNotNullExpressionValue(r4, "res.member_count");
        r0.B(r4.longValue());
        Long r5 = r3.rank;
        Intrinsics.checkNotNullExpressionValue(r5, "res.rank");
        r0.E(r5.longValue());
        String r6 = r3.rank_jump_url;
        Intrinsics.checkNotNullExpressionValue(r6, "res.rank_jump_url");
        r0.F(r6);
        Long r7 = r3.lv;
        Intrinsics.checkNotNullExpressionValue(r7, "res.lv");
        r0.u(r7.longValue());
        String r8 = r3.lv_name;
        Intrinsics.checkNotNullExpressionValue(r8, "res.lv_name");
        r0.v(r8);
        Long r9 = r3.score;
        Intrinsics.checkNotNullExpressionValue(r9, "res.score");
        r0.G(r9.longValue());
        Long r10 = r3.next_score;
        Intrinsics.checkNotNullExpressionValue(r10, "res.next_score");
        r0.D(r10.longValue());
        String r11 = r3.family_big_medal;
        Intrinsics.checkNotNullExpressionValue(r11, "res.family_big_medal");
        r0.y(r11);
        String r12 = r3.family_little_medal;
        Intrinsics.checkNotNullExpressionValue(r12, "res.family_little_medal");
        r0.A(r12);
        String r13 = r3.jump_url;
        Intrinsics.checkNotNullExpressionValue(r13, "res.jump_url");
        r0.z(r13);
        return r0;
    }
}
