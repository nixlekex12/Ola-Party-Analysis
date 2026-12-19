package com.yy.hiyo.relation.followlist;

import androidx.lifecycle.LiveData;
import com.yy.appbase.data.n;

/* JADX INFO: loaded from: classes9.dex */
public interface i extends com.yy.hiyo.mvp.base.e {
    void Pc();

    void W3(j r1, long r2, String r4);

    void c1(com.yy.hiyo.relation.base.fans.b r1);

    LiveData<Integer> g1();

    String getRoomId();

    void rc();

    LiveData<n<com.yy.hiyo.relation.base.fans.b>> s();
}
