package com.yy.hiyo.channel.plugins.voiceroom.base.model;

import androidx.annotation.CallSuper;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.cbase.model.bean.RoomData;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements c {
    private RoomData a;

    public a() {
    }

    @CallSuper
    public void c(RoomData r1, com.yy.hiyo.mvp.base.b<q> r2) {
        this.a = r1;
    }

    public /* synthetic */ void onDestroy() {
        b.a(this);
    }
}
