package com.yy.appbase.kvo.moduledata;

import com.yy.appbase.kvo.DataStatus;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.kvo.UserRoomTheme;
import com.yy.appbase.kvomodule.BaseModuleData;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class UserInfoModuleData extends BaseModuleData {
    public DataStatus blackLoadState;
    public DataStatus friendListLoadState;
    public final HeadFrameType headFrameType;
    public final UserRoomTheme userRoomTheme;

    public UserInfoModuleData() {
        this.blackLoadState = new DataStatus();
        this.friendListLoadState = new DataStatus();
        this.headFrameType = new HeadFrameType();
        this.userRoomTheme = new UserRoomTheme();
    }

    @Override // com.yy.appbase.kvomodule.BaseModuleData
    public void resetData() {
        super.resetData();
        this.blackLoadState.reset();
        this.friendListLoadState.reset();
    }

    @Override // com.yy.appbase.kvomodule.BaseModuleData
    public void resetWhenLogout() {
        super.resetWhenLogout();
        resetData();
    }
}
