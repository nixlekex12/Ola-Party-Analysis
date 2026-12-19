package com.yy.hiyo.game.framework.bean;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class ABTestBeanReq {

    @SerializedName("keys")
    @Nullable
    private List<String> keys;

    @SerializedName("report")
    private boolean report;

    public ABTestBeanReq() {
        this.report = true;
    }

    @Nullable
    public final List<String> getKeys() {
        return this.keys;
    }

    public final boolean getReport() {
        return this.report;
    }

    public final void setKeys(@Nullable List<String> r1) {
        this.keys = r1;
    }

    public final void setReport(boolean r1) {
        this.report = r1;
    }
}
