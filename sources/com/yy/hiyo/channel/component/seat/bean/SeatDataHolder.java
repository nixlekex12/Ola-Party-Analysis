package com.yy.hiyo.channel.component.seat.bean;

import androidx.annotation.Keep;
import com.yy.base.utils.r;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class SeatDataHolder {
    public boolean isOwnerOnline;
    public volatile List<Long> statusList;
    public volatile List<Long> uidList;

    public SeatDataHolder(boolean r1, List<Long> r2, List<Long> r3) {
        this.isOwnerOnline = r1;
        if (r.f(r2) == false) goto L5;
        r2 = Collections.emptyList();
    L5:
        this.uidList = r2;
        if (r.f(r3) == false) goto L8;
        r3 = Collections.emptyList();
    L8:
        this.statusList = r3;
    }

    public static boolean isEqual(@Nonnull SeatDataHolder r3, @Nonnull SeatDataHolder r4) {
        if (r3 != r4) goto L6;
        return true;
    L6:
        if (r3.isOwnerOnline == r4.isOwnerOnline) goto L8;
    L12:
        return false;
    L8:
        if (r3.uidList.equals(r4.uidList) == false) goto L12;
        if (r3.statusList.equals(r4.statusList) == false) goto L12;
        return true;
    }

    public String toString() {
        return "SeatDataHolder{, isOwnerOnline=" + this.isOwnerOnline + ", uidList=" + this.uidList + ", statusList=" + this.statusList + '}';
    }

    public void update(SeatDataHolder r2) {
        this.isOwnerOnline = r2.isOwnerOnline;
        this.uidList = r2.uidList;
        this.statusList = r2.statusList;
    }
}
