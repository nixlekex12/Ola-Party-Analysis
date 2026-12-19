package com.yy.hiyo.channel.component.seat;

import android.graphics.Point;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.yy.appbase.common.FacePoint;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.bigface.FaceGamePresenter;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class SeatLocationPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.tools.h {
    private t<Map<Long, FacePoint>> h;
    private t<Map<Long, FacePoint>> i;
    u<Map<Long, FacePoint>> j;

    public SeatLocationPresenter() {
        this.h = new t();
        this.j = new g(this);
    }

    public static /* synthetic */ void jf(SeatLocationPresenter r0, Map r1) {
        r0.kf(r1);
    }

    private /* synthetic */ void kf(Map r2) {
        this.h.q(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        super.Fc(r1, r2);
        if (r2 == true) goto L6;
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).Hf(this);
        ((FaceGamePresenter) getPresenter(FaceGamePresenter.class)).pf(this);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.tools.h
    public LiveData<Map<Long, Point>> K1(boolean r2) {
        return ((SeatPresenter) getPresenter(SeatPresenter.class)).Pf(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.h
    public LiveData<Map<Long, FacePoint>> e5() {
        return this.h;
    }

    public void lf(t<Map<Long, FacePoint>> r3) {
        t<Map<Long, FacePoint>> r0 = this.i;
        if (r0 == null) goto L5;
        r0.o(this.j);
    L5:
        if (r3 == null) goto L8;
        r3.j(mo770getLifeCycleOwner(), this.j);
        this.i = r3;
        return;
    }
}
