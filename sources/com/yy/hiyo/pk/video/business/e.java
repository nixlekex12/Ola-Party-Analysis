package com.yy.hiyo.pk.video.business;

import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.base.g;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.pushsvc.BuildConfig;
import com.yy.webservice.WebEnvSettings;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import net.ihago.money.api.pksys.Stage;
import net.ihago.money.api.pksys.StageLv;
import net.ihago.show.api.pk.RetCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    @NotNull
    public static final e a = null;

    static {
        a = new e();
    }

    private e() {
    }

    private final void i(int r3) {
        ToastUtils.m(g.b, r3, 0);
    }

    @Nullable
    public final String a(long r17) {
        if (r17 >= 1) goto L6;
        return "0d 00h:00m:00";
    L6:
        long r0 = 86400;
        long r2 = r17 / r0;
        long r1 = r17 % r0;
        long r4 = BuildConfig.VERSION_CODE;
        long r6 = r1 / r4;
        long r3 = r1 % r4;
        long r5 = 60;
        long r8 = r3 / r5;
        long r7 = r3 % r5;
        if (r2 <= 0) goto L11;
        d0 r9 = d0.a;
        String r10 = String.format("%02dd %02dh:%02dm:%02d", Arrays.copyOf(new Object[]{Long.valueOf(r2), Long.valueOf(r6), Long.valueOf(r8), Long.valueOf(r7)}, 4));
    L9:
        Intrinsics.checkNotNullExpressionValue(r10, "format(format, *args)");
        return r10;
    L11:
        d0 r11 = d0.a;
        r10 = String.format("0d %02dh:%02dm:%02d", Arrays.copyOf(new Object[]{Long.valueOf(r6), Long.valueOf(r8), Long.valueOf(r7)}, 3));
        goto L9
    }

    @NotNull
    public final String b(int r2) {
        if (r2 != Stage.Bronze.getValue()) goto L7;
        String r3 = x0.k(R.string.videopk_level_name_bronze);
        String r0 = "{ //青铜\n                R…ame_bronze)\n            }";
    L5:
        Intrinsics.checkNotNullExpressionValue(r3, r0);
        return r3;
    L7:
        if (r2 != Stage.Silver.getValue()) goto L10;
        r3 = x0.k(R.string.videopk_level_name_silver);
        r0 = "{ //白银\n                R…ame_silver)\n            }";
        goto L5
    L10:
        if (r2 != Stage.Gold.getValue()) goto L13;
        r3 = x0.k(R.string.videopk_level_name_gold);
        r0 = "{ //黄金\n                R…_name_gold)\n            }";
        goto L5
    L13:
        if (r2 != Stage.Diamond.getValue()) goto L16;
        r3 = x0.k(R.string.videopk_level_name_diamond);
        r0 = "{ //钻石\n                R…me_diamond)\n            }";
        goto L5
    L16:
        if (r2 != Stage.StarShine.getValue()) goto L19;
        r3 = x0.k(R.string.videopk_level_name_starShine);
        r0 = "{ //星耀\n                R…_starShine)\n            }";
        goto L5
    L19:
        if (r2 != Stage.King.getValue()) goto L21;
        r3 = x0.k(R.string.videopk_level_name_king);
        r0 = "{ //王者\n                R…_name_king)\n            }";
        goto L5
    L21:
        return "";
    }

    @NotNull
    public final String c(long r1, long r3) {
        return b((int) r1) + r3;
    }

    @NotNull
    public final String d(@NotNull StageLv r3) {
        Intrinsics.checkNotNullParameter(r3, "stageLv");
        return b((int) r3.stage.longValue()) + r3.lv;
    }

    @NotNull
    public final String e(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "avatar");
        return r3 + x1.t(75, true);
    }

    public final void f(int r3) {
        if (r3 != RetCode.ERR_USER_PK_INVITING.getValue()) goto L6;
        int r4 = R.string.tip_inviting;
    L5:
        i(r4);
        return;
    L6:
        int r0 = RetCode.ERR_USER_PK_INVITED.getValue();
        int r1 = R.string.tips_tittle_other_pking;
        if (r3 != r0) goto L10;
    L8:
        i(r1);
        return;
    L10:
        if (r3 == RetCode.ERR_USER_PK_PKING.getValue()) goto L8;
        if (r3 != RetCode.ERR_USER_NOT_IN_PK_CHANNEL.getValue()) goto L16;
        r4 = R.string.tips_tittle_other_close;
        goto L5
    L16:
        if (r3 != RetCode.ERR_SENSITIVE_WORD.getValue()) goto L19;
        r4 = R.string.tip_punish_sensitive;
        goto L5
    L19:
        if (r3 != RetCode.ERR_INVITE_FREQ_LIMIT.getValue()) goto L22;
        r4 = R.string.tip_invit_frequently;
        goto L5
    L22:
        if (r3 != RetCode.ERR_USER_NOT_WILLING_TO_PK.getValue()) goto L25;
        r4 = R.string.tip_invit_no_want;
        goto L5
    L25:
        if (r3 != RetCode.ERR_NO_ARROW_WHEN_JOIN_MIC.getValue()) goto L27;
        r4 = R.string.tips_radio_link_mic_can_not_use;
        goto L5
    L27:
        int r2 = RetCode.ERR_MATCH_JOIN_POOL_FAILED.getValue();
        r1 = R.string.tips_gift_service_error;
        if (r3 == r2) goto L8;
        if (r3 != RetCode.ERR_MATCH_MATCH_TIMEOUT.getValue()) goto L34;
        r4 = R.string.tip_video_pk_match_timeout;
        goto L5
    L34:
        if (r3 != RetCode.ERR_MATCH_CANCEL_FAILED.getValue()) goto L37;
        r4 = R.string.tips_match_fail_try;
        goto L5
    L37:
        if (r3 != RetCode.ERR_IN_OFFICIAL_COMPETITION.getValue()) goto L40;
        r4 = R.string.short_tips_office_pk;
        goto L5
    L40:
        if (r3 != RetCode.ERR_USER_MATCHING.getValue()) goto L43;
        r4 = R.string.short_tips_is_matching;
        goto L5
    L43:
        if (r3 != RetCode.ERR_UPDATE_MEDIA_STATUS_FAILED.getValue()) goto L8;
        r4 = R.string.tips_set_failed;
        goto L5
    }

    public final void g(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        String r4 = UriProvider.u1(r2, r3);
        WebEnvSettings r5 = new WebEnvSettings();
        r5.url = r4;
        r5.isShowBackBtn = false;
        r5.isFullScreen = true;
        r5.disablePullRefresh = true;
        r5.usePageTitle = false;
        r5.webViewBackgroundColor = 0;
        r5.webWindowAnimator = false;
        r5.hideLastWindow = false;
        ((h0) ServiceManagerProxy.c().U(h0.class)).loadUrl(r5);
    }

    public final void h() {
        String r0 = UriProvider.v1();
        WebEnvSettings r1 = new WebEnvSettings();
        r1.url = r0;
        r1.isShowBackBtn = false;
        r1.isFullScreen = true;
        r1.disablePullRefresh = true;
        r1.usePageTitle = false;
        r1.webViewBackgroundColor = 0;
        r1.webWindowAnimator = false;
        r1.hideLastWindow = false;
        ((h0) ServiceManagerProxy.c().U(h0.class)).loadUrl(r1);
    }
}
