package com.yy.hiyo.camera.base;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.service.callback.m;
import com.yy.appbase.service.callback.y;
import com.yy.hiyo.camera.base.ablum_select.AlbumConfig;

/* JADX INFO: loaded from: classes6.dex */
public interface a extends com.hgrouter.service.b {
    void Ep(String r1, @NonNull d r2, AlbumConfig r3, m r4);

    void HE(String r1, m r2, int r3, float r4);

    void NI(String r1, int r2, int r3, float r4, m r5);

    void OI(String r1, m r2, int r3, float r4);

    void Os(String r1, m r2, y r3, float r4);

    void YK(String r1, m r2);

    void Zq();

    void a7(String r1, d r2, AlbumConfig r3, com.yy.hiyo.camera.base.ablum_select.listener.a r4);

    void ga(@Nullable d r1, AlbumConfig r2, com.yy.hiyo.camera.base.ablum_select.listener.a r3);

    void iJ(String r1, int r2, AlbumConfig r3, m r4);

    void kw(com.yy.hiyo.camera.base.ablum_select.listener.a r1);

    void nj(String r1, int r2, int r3, m r4);

    void ok(String r1, m r2, int r3);

    void tp(String r1, String r2, String r3, String r4, com.yy.hiyo.camera.base.ablum_select.listener.a r5);

    void vu(String r1, m r2, int r3);

    void xx(String r1, m r2, int r3);

    void zt(String r1, m r2, d r3);
}
