package com.yy.hiyo.channel.component.contribution;

import androidx.annotation.NonNull;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.ihago.money.api.contribrank.GetTopConfReq;
import net.ihago.money.api.contribrank.GetTopConfRes;
import net.ihago.money.api.contribrank.RankConf;

/* JADX INFO: loaded from: classes6.dex */
public final enum ContributionDataManager extends Enum<ContributionDataManager> {
    private static final /* synthetic */ ContributionDataManager[] $VALUES = null;
    public static final ContributionDataManager Instance = null;
    private List<RankConf> mDayRankConfList;
    private Map<Long, Integer> mDayTopUserMap;
    private List<RankConf> mWeekRankConfList;
    private Map<Long, Integer> mWeekTopUserMap;

    class a extends com.yy.hiyo.proto.callback.d<GetTopConfRes> {
        final /* synthetic */ ContributionDataManager d;

        a(ContributionDataManager r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            m.l("GiftContributionPresenter", "requestData fail:code" + r4 + ", reason:" + r3, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.l("GiftContributionPresenter", "requestData timeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetTopConfRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull GetTopConfRes r1, long r2, String r4) {
            super.l(r1, r2, r4);
            if (r.u(r2) == false) goto L15;
            List<RankConf> r3 = r1.day_confs;
            List<RankConf> r5 = r1.week_confs;
            if (r3 != null) goto L7;
        L9:
            if (r5 != null) goto L11;
        L13:
            m.l("GiftContributionPresenter", "requestData, dayRank:" + ContributionDataManager.access$000(this.d) + "weekRank:" + ContributionDataManager.access$100(this.d), new Object[0]);
            return;
        L11:
            if (r5.size() <= 0) goto L13;
            ContributionDataManager.access$100(this.d).clear();
            ContributionDataManager.access$100(this.d).addAll(r5);
            goto L13
        L7:
            if (r3.size() <= 0) goto L9;
            ContributionDataManager.access$000(this.d).clear();
            ContributionDataManager.access$000(this.d).addAll(r3);
            goto L9
        }
    }

    static {
        ContributionDataManager r0 = new ContributionDataManager("Instance", 0);
        Instance = r0;
        $VALUES = new ContributionDataManager[]{r0};
    }

    private ContributionDataManager(String r1, int r2) {
        super(r1, r2);
        this.mDayRankConfList = new ArrayList();
        this.mWeekRankConfList = new ArrayList();
        this.mDayTopUserMap = new HashMap();
        this.mWeekTopUserMap = new HashMap();
    }

    static /* synthetic */ List access$000(ContributionDataManager r0) {
        return r0.mDayRankConfList;
    }

    static /* synthetic */ List access$100(ContributionDataManager r0) {
        return r0.mWeekRankConfList;
    }

    public static ContributionDataManager valueOf(String r1) {
        return (ContributionDataManager) Enum.valueOf(ContributionDataManager.class, r1);
    }

    public static ContributionDataManager[] values() {
        return (ContributionDataManager[]) $VALUES.clone();
    }

    public void addDayTopUser(long r2, int r4) {
        this.mDayTopUserMap.put(Long.valueOf(r2), Integer.valueOf(r4));
    }

    public void addWeekTopUser(long r2, int r4) {
        this.mWeekTopUserMap.put(Long.valueOf(r2), Integer.valueOf(r4));
    }

    public void clear() {
        this.mDayTopUserMap.clear();
        this.mWeekTopUserMap.clear();
    }

    public RankConf getDayTopRankInfo(long r3) {
        if (this.mDayTopUserMap.containsKey(Long.valueOf(r3)) == false) goto L8;
        int r4 = this.mDayTopUserMap.get(Long.valueOf(r3)).intValue();
        if (this.mDayRankConfList.size() <= r4) goto L8;
        return this.mDayRankConfList.get(r4);
    L8:
        return null;
    }

    public RankConf getWeekTopRankInfo(long r3) {
        if (this.mWeekTopUserMap.containsKey(Long.valueOf(r3)) == false) goto L8;
        int r4 = this.mWeekTopUserMap.get(Long.valueOf(r3)).intValue();
        if (this.mWeekRankConfList.size() <= r4) goto L8;
        return this.mWeekRankConfList.get(r4);
    L8:
        return null;
    }

    public void requestData() {
        if (this.mDayRankConfList.size() > 0) goto L5;
    L8:
        GetTopConfReq r0 = new GetTopConfReq.Builder().build();
        r.o().M(r0, new a(this));
        return;
    L5:
        if (this.mWeekRankConfList.size() <= 0) goto L8;
        m.l("GiftContributionPresenter", "requestData hasCache", new Object[0]);
    }
}
