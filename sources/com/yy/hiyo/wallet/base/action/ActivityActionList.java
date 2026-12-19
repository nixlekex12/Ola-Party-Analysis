package com.yy.hiyo.wallet.base.action;

import com.yy.base.env.l;
import com.yy.base.utils.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.money.api.appconfigcenter.ActivityBannerInfo;
import net.ihago.money.api.appconfigcenter.GetActivityBannerInfoRsp;
import net.ihago.money.api.appconfigcenter.GetActivityBannerInfoV2Rsp;
import net.ihago.money.api.appconfigcenter.GetSpinachListBannersRsp;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class ActivityActionList extends ActivityAction {
    public List<ActivityAction> list;
    public int miniRefreshMin;
    public long version;

    public ActivityActionList() {
        this.miniRefreshMin = Integer.MAX_VALUE;
    }

    @Nullable
    private static ActivityActionList convertActionList(List<ActivityBannerInfo> r2, Long r3) {
        if (r.f(r2) == true) goto L12;
        ArrayList r0 = new ArrayList(r2.size());
        Iterator<ActivityBannerInfo> r4 = r2.iterator();
    L6:
        if (r4.hasNext() == false) goto L10;
        ActivityBannerInfo r1 = r4.next();
        if (r1 == null) goto L6;
        r0.add(ActivityAction.from(r1));
        goto L6
    L10:
        ActivityActionList r5 = new ActivityActionList();
        r5.list = r0;
        r5.version = r3.longValue();
        return r5;
    L12:
        return null;
    }

    public static ActivityActionList from(GetActivityBannerInfoRsp r1) {
        if (r1 == null) goto L6;
        ActivityActionList r2 = convertActionList(r1.infos, r1.version);
        if (r2 == null) goto L8;
        return r2;
    L8:
        return null;
    L6:
        return null;
    }

    public static ActivityActionList from(GetActivityBannerInfoV2Rsp r1) {
        if (r1 == null) goto L6;
        ActivityActionList r2 = convertActionList(r1.infos, r1.version);
        if (r2 == null) goto L8;
        return r2;
    L8:
        return null;
    L6:
        return null;
    }

    public static ActivityActionList from(GetSpinachListBannersRsp r1) {
        if (r1 == null) goto L6;
        ActivityActionList r2 = convertActionList(r1.infos, r1.version);
        if (r2 == null) goto L8;
        return r2;
    L8:
        return null;
    L6:
        return null;
    }

    public int getMiniRefreshMin() {
        List<ActivityAction> r0 = this.list;
        if (r0 == null) goto L13;
        Iterator<ActivityAction> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L13;
        ActivityAction r2 = r1.next();
        if (r2 == null) goto L6;
        int r3 = r2.refreshMinutes;
        if (r3 >= this.miniRefreshMin) goto L6;
        this.miniRefreshMin = r3;
    L13:
        return this.miniRefreshMin;
    }

    @Override // com.yy.hiyo.wallet.base.action.ActivityAction
    public boolean isExpire() {
        List<ActivityAction> r0 = this.list;
        if (r0 == null) goto L11;
        Iterator<ActivityAction> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L16;
        if (r1.next().isExpire() == false) goto L6;
        return true;
    L16:
        return false;
    L11:
        return false;
    }

    @Override // com.yy.hiyo.wallet.base.action.ActivityAction
    public String toString() {
        if (l.E() == false) goto L7;
        StringBuilder r0 = new StringBuilder();
        r0.append("RoomActivityActionList=list:");
        r0.append(this.list);
        r0.append(",version=");
        r0.append(this.version);
        r0.append(",miniRefreshMin=");
        int r1 = this.miniRefreshMin;
    L5:
        r0.append(r1);
        return r0.toString();
    L7:
        r0 = new StringBuilder();
        r0.append("list:");
        List<ActivityAction> r2 = this.list;
        if (r2 == null) goto L10;
        r1 = r2.size();
        goto L5
    L10:
        r1 = 0;
        goto L5
    }
}
