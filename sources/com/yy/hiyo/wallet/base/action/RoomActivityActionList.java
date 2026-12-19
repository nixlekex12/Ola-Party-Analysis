package com.yy.hiyo.wallet.base.action;

import com.yy.base.utils.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.ihago.money.api.appconfigcenter.GetRoomRightBannerInfoRsp;
import net.ihago.money.api.appconfigcenter.RoomRightBannerInfo;

/* JADX INFO: loaded from: classes9.dex */
public class RoomActivityActionList extends ActivityAction {
    public CopyOnWriteArrayList<RoomActivityAction> list;
    public int miniRefreshMin;
    public long version;

    public RoomActivityActionList() {
        this.miniRefreshMin = Integer.MAX_VALUE;
    }

    private static RoomActivityActionList convertRoomActionList(ActivityActionList r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r.f(r3.list) == true) goto L15;
        List<ActivityAction> r0 = r3.list;
        ArrayList r1 = new ArrayList(r0.size());
        Iterator<ActivityAction> r2 = r0.iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        r1.add(RoomActivityAction.from(r2.next()));
        goto L8
    L10:
        RoomActivityActionList r4 = new RoomActivityActionList();
        r4.list = new CopyOnWriteArrayList(r1);
        r4.version = r3.version;
        return r4;
    L15:
        return null;
    }

    public static RoomActivityActionList from(ActivityActionList r1) {
        if (r1 != null) goto L4;
        return null;
    L4:
        if (r.f(r1.list) == false) goto L7;
        return null;
    L7:
        return convertRoomActionList(r1);
    }

    public static RoomActivityActionList from(GetRoomRightBannerInfoRsp r3) {
        if (r3 == null) goto L13;
        List<RoomRightBannerInfo> r0 = r3.infos;
        if (r.f(r0) == true) goto L20;
        ArrayList r1 = new ArrayList(r0.size());
        Iterator<RoomRightBannerInfo> r2 = r0.iterator();
    L7:
        if (r2.hasNext() == false) goto L11;
        RoomRightBannerInfo r4 = r2.next();
        if (r4 == null) goto L7;
        r1.add(RoomActivityAction.from(r4));
        goto L7
    L11:
        RoomActivityActionList r5 = new RoomActivityActionList();
        r5.list = new CopyOnWriteArrayList(r1);
        r5.version = r3.version.longValue();
        return r5;
    L20:
        return null;
    L13:
        return null;
    }

    public int getMiniRefreshMin() {
        CopyOnWriteArrayList<RoomActivityAction> r0 = this.list;
        if (r0 == null) goto L13;
        Iterator<RoomActivityAction> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L13;
        RoomActivityAction r2 = r1.next();
        if (r2 == null) goto L6;
        int r3 = r2.refreshMinutes;
        if (r3 >= this.miniRefreshMin) goto L6;
        this.miniRefreshMin = r3;
    L13:
        return this.miniRefreshMin;
    }

    @Override // com.yy.hiyo.wallet.base.action.ActivityAction
    public boolean isExpire() {
        CopyOnWriteArrayList<RoomActivityAction> r0 = this.list;
        if (r0 == null) goto L11;
        Iterator<RoomActivityAction> r1 = r0.iterator();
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
        return "RoomActivityActionList=list:" + this.list + ",version=" + this.version + ",miniRefreshMin=" + this.miniRefreshMin;
    }
}
