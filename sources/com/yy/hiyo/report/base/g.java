package com.yy.hiyo.report.base;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class g {

    @SerializedName("serial")
    @NotNull
    private final List<String> a;

    @SerializedName("punish")
    @NotNull
    private final List<f> b;

    public g() {
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    @NotNull
    public final List<f> a() {
        return this.b;
    }

    @NotNull
    public final List<String> b() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return "PushUnSealImBean(serial=" + this.a + ", punish=" + this.b + ')';
    }
}
