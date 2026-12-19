package com.yy.hiyo.channel.component.seat;

import android.graphics.Point;
import androidx.lifecycle.LiveData;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface i extends com.yy.hiyo.mvp.base.e, k.a {

    public interface a {
        boolean a();
    }

    LiveData<Boolean> D1();

    boolean O3();

    LiveData<List<SeatItem>> U8();

    LiveData<Integer> d5();

    LiveData<Boolean> f8();

    String getRoomId();

    void r3(Map<Long, Point> r1, Map<Long, Point> r2);
}
