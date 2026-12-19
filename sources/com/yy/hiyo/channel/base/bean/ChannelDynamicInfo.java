package com.yy.hiyo.channel.base.bean;

import biz.UserInfo;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.base.ChannelDefine;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public class ChannelDynamicInfo {
    public ArrayList<UserInfo> list;
    public boolean mBgmPlaying;
    public long mCurrentPlayBgUid;
    public boolean mIsAllSeatLock;
    public transient androidx.lifecycle.t<Integer> newPostCount;
    public long onlines;
    public long topOnlines;

    public ChannelDynamicInfo() {
        this.newPostCount = new androidx.lifecycle.t();
        this.list = new ArrayList();
    }

    public String toString() {
        if (ChannelDefine.a == false) goto L7;
        return "";
    L7:
        return "ChannelDynamicInfo{onlines='" + this.onlines + "'topOnlines='" + this.topOnlines + "'mCurrentPlayBgUid='" + this.mCurrentPlayBgUid + "'}";
    }
}
