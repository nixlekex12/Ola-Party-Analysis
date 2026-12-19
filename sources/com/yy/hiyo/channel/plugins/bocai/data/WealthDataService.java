package com.yy.hiyo.channel.plugins.bocai.data;

import com.yy.hiyo.channel.plugins.bocai.data.model.a;
import com.yy.hiyo.channel.plugins.bocai.data.proto.c;

/* JADX INFO: loaded from: classes7.dex */
public final enum WealthDataService extends Enum<WealthDataService> {
    private static final /* synthetic */ WealthDataService[] $VALUES = null;
    public static final WealthDataService INSTANCE = null;
    private a mDataModel;
    private c mServiceManager;

    static {
        WealthDataService r0 = new WealthDataService("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new WealthDataService[]{r0};
    }

    private WealthDataService(String r1, int r2) {
        super(r1, r2);
    }

    public static WealthDataService valueOf(String r1) {
        return (WealthDataService) Enum.valueOf(WealthDataService.class, r1);
    }

    public static WealthDataService[] values() {
        return (WealthDataService[]) $VALUES.clone();
    }

    public void clear() {
        this.mDataModel = null;
        this.mServiceManager = null;
    }

    public c getProtoServiceManager() {
        if (this.mServiceManager != null) goto L6;
        this.mServiceManager = new c();
    L6:
        return this.mServiceManager;
    }

    public a getWealthDataModel() {
        if (this.mDataModel != null) goto L6;
        this.mDataModel = new a();
    L6:
        return this.mDataModel;
    }
}
