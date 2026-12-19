package com.yy.hiyo.user.profile.edit;

import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.ab;
import com.yy.appbase.unifyconfig.config.x4;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class i {

    @NotNull
    public static final i a = null;

    static {
        a = new i();
    }

    private i() {
    }

    @NotNull
    public final Pair<String, String> a(@Nullable UserInfoKS r21) {
        String r1 = "getString(R.string.text_…odify_tips, intervalTime)";
        String r5 = null;
        int r6 = 30;
        if (r21 != null) goto L6;
        String r0 = x0.l(R.string.text_gender_modify_tips, new Object[]{30});
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.text_…odify_tips, intervalTime)");
        return new Pair(r0, null);
    L6:
        UnifyConfig r7 = UnifyConfig.INSTANCE;
        x4 r8 = (x4) r7.getConfigData(BssCode.GENDER_MODIFY_INTERVAL_CONFIG);
        if (r8 == null) goto L9;
        r6 = r8.a();
        com.yy.base.logger.m.l("GenderTipsHelper", "tips: 性别修改间隔时间 " + r6, new Object[0]);
    L9:
        long r10 = com.yy.hiyo.user.base.d.b(r21.lastModifyGenderTime);
        com.yy.base.logger.m.l("GenderTipsHelper", "tips: 距离上次修改性别的时间 " + r10 + " , lastModifyGenderTime = " + r21.lastModifyGenderTime, new Object[0]);
        if (r10 >= 30) goto L26;
        ab r9 = (ab) r7.getConfigData(BssCode.SEX_MODIFY_WHITELIST_CONFIG);
        if (r9 != null) goto L14;
    L25:
        com.yy.base.logger.m.l("GenderTipsHelper", "tips: 在白名单中，不受性别修改间隔限制", new Object[0]);
        String r2 = x0.k(R.string.text_gender_modify_tips_in_white);
        r1 = "getString(R.string.text_…der_modify_tips_in_white)";
    L32:
        Intrinsics.checkNotNullExpressionValue(r2, r1);
    L34:
        return new Pair(r2, r5);
    L14:
        if (r9.a() == true) goto L25;
        if (d1.g("key_is_first_modify_gender", true) == false) goto L24;
        d1.u("key_is_first_modify_gender", false);
        com.yy.base.logger.m.l("GenderTipsHelper", "tips: 第一次修改性别，不受性别修改间隔限制", new Object[0]);
        long r11 = r21.flatBit;
        if (r11 > 0) goto L21;
    L23:
        r2 = x0.l(R.string.text_gender_modify_tips, new Object[]{Integer.valueOf(r6)});
        goto L32
    L21:
        if ((r11 & 2) != 2) goto L23;
    L30:
        r2 = x0.k(R.string.gender_fill_tips);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.gender_fill_tips)");
        goto L34
    L24:
        r5 = com.yy.hiyo.user.base.d.a(r6 - ((int) r10));
        com.yy.base.logger.m.l("GenderTipsHelper", "tips: 距离上次修改性别的时间小于" + r6 + "天，受性别修改间隔限制，下次可修改时间为" + r5, new Object[0]);
        r2 = x0.l(R.string.text_gender_modify_forbid_tips, new Object[]{Integer.valueOf(r6)});
        r1 = "getString(R.string.text_…orbid_tips, intervalTime)";
        goto L32
    L26:
        com.yy.base.logger.m.l("GenderTipsHelper", "tips: 距离上次修改性别的时间大于" + r6 + "天，不受性别修改间隔限制", new Object[0]);
        long r12 = r21.flatBit;
        if (r12 > 0) goto L29;
    L31:
        r2 = x0.l(R.string.text_gender_modify_tips, new Object[]{Integer.valueOf(r6)});
        goto L32
    L29:
        if ((r12 & 2) != 2) goto L31;
        goto L30
    }
}
