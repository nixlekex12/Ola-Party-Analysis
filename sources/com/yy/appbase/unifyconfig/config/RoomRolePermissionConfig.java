package com.yy.appbase.unifyconfig.config;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.DontProguardClass;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class RoomRolePermissionConfig extends a {

    @NonNull
    private final Data a;

    @DontProguardClass
    public static class Data {

        @SerializedName("disable_permission")
        public boolean isDisablePermission;

        public Data() {
        }
    }

    public RoomRolePermissionConfig() {
        this.a = new Data();
    }

    @NotNull
    public Data a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.ROOM_ROLE_PERMISSION;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r2) {
        Data r3 = (Data) com.yy.base.utils.json.a.j(r2, Data.class);
        if (r3 == null) goto L6;
        Data r0 = this.a;
        r0.isDisablePermission = r3.isDisablePermission;
        return;
    }
}
