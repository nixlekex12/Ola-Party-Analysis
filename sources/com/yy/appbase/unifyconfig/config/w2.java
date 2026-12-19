package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class w2 {

    @SerializedName("allow_im_send_pic")
    private boolean a;

    @SerializedName("disable_plugin")
    @Nullable
    private List<i3> b;

    public w2() {
    }

    @Nullable
    public final List<i3> a() {
        return this.b;
    }
}
