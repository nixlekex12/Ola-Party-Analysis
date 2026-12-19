package com.yy.hiyo.channel.service.role;

import com.google.gson.annotations.Expose;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public class MemBerData {

    @Expose(deserialize = false, serialize = false)
    public boolean hasLoaded;

    @Expose(deserialize = false, serialize = false)
    public boolean hasPullAll;

    @Expose(deserialize = false, serialize = false)
    public boolean hasSynced;

    @Expose(deserialize = false, serialize = false)
    public boolean isLoadingFromServer;

    @Expose(deserialize = false, serialize = false)
    public long lastSyncTime;
    public ArrayList<ChannelUser> members;
    public long membersVer;

    public MemBerData() {
        this.members = new ArrayList();
        this.hasLoaded = false;
        this.isLoadingFromServer = false;
        this.hasPullAll = false;
    }
}
