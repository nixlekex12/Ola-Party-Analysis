package com.yy.hiyo.component.publicscreen.biz;

import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.component.contribution.ContributionDataManager;
import com.yy.hiyo.channel.component.profile.honor.HonorPresenter;
import com.yy.hiyo.component.publicscreen.bean.MsgExtInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.contribrank.RankConf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    @NotNull
    private final Map<Long, MsgExtInfo> a;

    public g() {
        this.a = new LinkedHashMap();
    }

    public final void a() {
    }

    @NotNull
    public final MsgExtInfo b(long r6, @Nullable List<Integer> r8, @NotNull HonorPresenter r9) {
        Intrinsics.checkNotNullParameter(r9, "honerPresenter");
        MsgExtInfo r0 = this.a.get(Long.valueOf(r6));
        if (r0 != null) goto L5;
        r0 = new MsgExtInfo();
    L5:
        String r1 = null;
        ContributionDataManager r2 = ContributionDataManager.Instance;
        RankConf r3 = r2.getWeekTopRankInfo(r6);
        int r4 = 0;
        if (r3 == null) goto L9;
        r1 = r3.icon;
        r4 = w0.d(r3.width.intValue() / 2);
        Integer r7 = r3.height;
    L8:
        int r10 = w0.d(r7.intValue() / 2);
    L13:
        r0.setRankImgWidth(r4);
        r0.setRankImgHeight(r10);
        r0.setRankImgUrl(r1);
        if (r.f(r8) == true) goto L16;
        r0.setHoners(r9.kf(r8));
    L16:
        return r0;
    L9:
        RankConf r11 = r2.getDayTopRankInfo(r6);
        if (r11 == null) goto L12;
        r1 = r11.icon;
        r4 = w0.d(r11.width.intValue() / 2);
        r7 = r11.height;
        goto L8
    L12:
        r10 = 0;
        goto L13
    }
}
