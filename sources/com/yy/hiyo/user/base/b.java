package com.yy.hiyo.user.base;

import android.os.Bundle;
import android.os.Message;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;

/* JADX INFO: loaded from: classes9.dex */
public final class b {
    public static void a(long r4, String r6) {
        m.l("NavigationUtils", "open profile window:%s", new Object[]{String.valueOf(r4)});
        Message r1 = Message.obtain();
        ProfileReportBean r2 = new ProfileReportBean();
        r2.setUid(Long.valueOf(r4));
        r2.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.h()));
        r2.setChannelId(r6);
        r2.setSource(22);
        if (((l) ServiceManagerProxy.getService(l.class)).T0() == null) goto L7;
        ChannelPluginData r5 = ((l) ServiceManagerProxy.getService(l.class)).T0().R2().yf();
        if (r5 == null) goto L7;
        r2.setGid(r5.getPluginId());
        r2.setVideoMode(r5.isVideoMode());
    L7:
        r1.what = com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW;
        r1.arg1 = 13;
        r1.arg2 = -1;
        r1.obj = r2;
        Bundle r7 = new Bundle();
        r7.putString("room_id", r6);
        r1.setData(r7);
        v.r().v(r1);
    }
}
