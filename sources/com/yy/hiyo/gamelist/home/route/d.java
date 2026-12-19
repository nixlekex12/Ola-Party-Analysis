package com.yy.hiyo.gamelist.home.route;

import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.v;

/* JADX INFO: loaded from: classes8.dex */
public class d extends a {
    public d() {
    }

    @Override // com.yy.hiyo.gamelist.home.route.a
    public boolean a(com.yy.hiyo.gamelist.base.bean.d r2) {
        if (r2.getItemType() != 10016) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.gamelist.home.route.a
    public void d(com.yy.hiyo.gamelist.base.bean.d r4) {
        Message r5 = Message.obtain();
        r5.what = com.yy.hiyo.channel.b.s;
        Bundle r0 = new Bundle();
        r0.putString(RemoteMessageConst.FROM, "main");
        r5.setData(r0);
        v.r().v(r5);
        com.yy.hiyo.channel.base.hiido.a.a.p(1);
    }
}
