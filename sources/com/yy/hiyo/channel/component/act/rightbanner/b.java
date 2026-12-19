package com.yy.hiyo.channel.component.act.rightbanner;

import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import com.yy.hiyo.mvp.base.e;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.RoomActivityAction;
import com.yy.hiyo.wallet.base.action.RoomActivityActionList;

/* JADX INFO: loaded from: classes6.dex */
public interface b extends e {
    LiveData<RoomActivityActionList> Id();

    LiveData<Boolean> Lc();

    void U7(int[] r1);

    void Ub(ActivityAction r1);

    String getRoomId();

    void p2(int r1, @Nullable RoomActivityAction r2);

    boolean ve();

    com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a x9(ActivityAction.PictureType r1);
}
