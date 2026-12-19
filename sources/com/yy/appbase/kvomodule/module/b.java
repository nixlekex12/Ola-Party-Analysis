package com.yy.appbase.kvomodule.module;

import android.app.Activity;
import com.yy.appbase.common.e;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.kvomodule.d;
import com.yy.appbase.service.model.NetCheckUpload;
import com.yy.socialplatformbase.callback.g;
import com.yy.socialplatformbase.data.f;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface b extends d {
    void D(Object r1);

    void I(int r1, e<Boolean> r2);

    List<f> U(g r1);

    void W(Object r1);

    int Y(int r1);

    void c0();

    void e(com.yy.appbase.service.callback.a r1);

    void g0(int r1, e<Boolean> r2);

    void i(Object r1);

    void k0();

    void n0(INetRespCallback<NetCheckUpload> r1);

    void o0(Activity r1, int r2);

    int q(Activity r1);

    void r();

    int s0(int r1);

    void v0(Activity r1, int r2, e<Boolean> r3);
}
