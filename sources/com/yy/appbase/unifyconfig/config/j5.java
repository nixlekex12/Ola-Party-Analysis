package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class j5 extends a {

    @NotNull
    private volatile GuidingUserToOtherTeamRoomConfigData a;

    public j5() {
        this.a = new GuidingUserToOtherTeamRoomConfigData();
    }

    @NotNull
    public final GuidingUserToOtherTeamRoomConfigData a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.GUIDING_USER_TO_OTHER_TEAM_ROOM_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        if (r2 != null) goto L4;
    L7:
        boolean r0 = true;
    L8:
        if (r0 == false) goto L10;
        return;
    L10:
        GuidingUserToOtherTeamRoomConfigData r3 = (GuidingUserToOtherTeamRoomConfigData) com.yy.base.utils.json.a.j(r2, GuidingUserToOtherTeamRoomConfigData.class);
        if (r3 != null) goto L13;
        r3 = new GuidingUserToOtherTeamRoomConfigData();
    L13:
        this.a = r3;
        return;
    L4:
        if (kotlin.text.h.C(r2) == true) goto L7;
        r0 = false;
        goto L8
    }
}
