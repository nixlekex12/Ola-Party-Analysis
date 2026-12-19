package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class m3 {

    @SerializedName(RemoteMessageConst.Notification.CONTENT)
    @Nullable
    private List<n3> a;

    public m3() {
    }

    @Nullable
    public final List<n3> a() {
        return this.a;
    }
}
