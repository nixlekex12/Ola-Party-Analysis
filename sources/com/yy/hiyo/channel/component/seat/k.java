package com.yy.hiyo.channel.component.seat;

import android.graphics.Point;
import android.view.View;
import androidx.annotation.Nullable;
import com.yy.hiyo.channel.base.bean.w1;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface k extends com.yy.hiyo.mvp.base.g<i> {

    public interface a extends com.yy.hiyo.channel.base.callback.b {
        void Sc(SeatItem r1, int r2, View r3);

        void a1(SeatItem r1);

        boolean a9(int r1, com.yy.base.callback.a<w1> r2);

        boolean uc(SeatItem r1);
    }

    Map<Long, Point> F2(boolean r1);

    void W7(int r1, SeatItem r2);

    int getSeatFaceSize();

    void la(List<SeatItem> r1);

    @Nullable
    View y(int r1);
}
