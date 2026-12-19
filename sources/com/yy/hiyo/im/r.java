package com.yy.hiyo.im;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.ui.panel.IPanelView;
import com.yy.hiyo.channel.base.bean.CInterregion;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;

/* JADX INFO: loaded from: classes8.dex */
public interface r extends com.hgrouter.service.b {
    t Gb(Object r1);

    com.yy.hiyo.im.base.b Gz(String r1);

    void J3();

    void Qv();

    void Rz(String r1, String r2, BaseImMsg r3, j r4);

    long Sh();

    void Wi(boolean r1);

    boolean Xn();

    void b2(String r1, CInterregion r2, v0.h r3, int r4, boolean r5, v0.d r6);

    void cJ(com.yy.appbase.im.b r1);

    String ek(com.yy.hiyo.im.base.a r1);

    @NonNull
    k kj();

    void kr(long r1);

    @Nullable
    IPanelView pj(long r1, com.yy.appbase.ui.panel.b r3);

    com.yy.hiyo.channel.base.bean.unreadmsg.b ve();

    void w();

    @NonNull
    l wx();

    <T> void xn(int r1, long r2, int r4, com.yy.appbase.data.j.l<T> r5);
}
