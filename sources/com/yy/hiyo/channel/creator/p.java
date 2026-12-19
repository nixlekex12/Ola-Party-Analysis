package com.yy.hiyo.channel.creator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.hiyo.channel.creator.bean.ChannelCoverData;
import com.yy.hiyo.channel.creator.bean.RoomPermissionData;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface p {
    String AG();

    int Ay();

    void CH();

    com.yy.appbase.safelivedata.a<Boolean> Gy();

    int L();

    String Mq();

    void Nq();

    @Nullable
    com.yy.hiyo.channel.base.bean.create.a O2();

    RoomPermissionData SF();

    List<GameInfo> V();

    com.yy.framework.core.ui.dialog.frame.h W();

    List<com.yy.hiyo.channel.creator.bean.f> X8();

    boolean XN();

    com.yy.appbase.safelivedata.a<Boolean> bF();

    void c4(@NonNull com.yy.hiyo.channel.creator.bean.i r1);

    void fb(com.yy.framework.core.ui.l r1);

    androidx.lifecycle.t<ChannelCoverData> h2();

    void onBack();

    ArrayList<com.yy.hiyo.channel.creator.bean.g> pC();

    int pI();

    void sC(com.yy.framework.core.ui.l r1);

    void showDialog(com.yy.framework.core.ui.dialog.frame.f r1);

    void w6();
}
