package com.yy.hiyo.channel.plugins.pickme.business.dataprovider;

import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import com.yy.hiyo.channel.plugins.pickme.bean.PlayerUpdateData;
import com.yy.hiyo.channel.plugins.pickme.bean.g;
import java.util.List;
import net.ihago.room.srv.makefriend.CPData;

/* JADX INFO: loaded from: classes7.dex */
public interface c {
    LiveData<Boolean> A();

    LiveData<Boolean> b();

    @Nullable
    com.yy.hiyo.channel.plugins.pickme.bean.c getConfig();

    LiveData<g> j();

    LiveData<PlayerUpdateData> s();

    @Nullable
    com.yy.hiyo.channel.plugins.pickme.bean.d u(long r1);

    LiveData<List<CPData>> w();
}
