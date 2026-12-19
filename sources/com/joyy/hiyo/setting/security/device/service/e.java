package com.joyy.hiyo.setting.security.device.service;

import com.google.gson.annotations.SerializedName;
import com.yy.hiyo.http.BaseRes;
import com.yy.hiyo.login.security.setting.AccountDevice;
import java.util.List;
import kotlin.collections.r;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends BaseRes {

    @SerializedName("devices")
    @NotNull
    private List<AccountDevice> d;

    public e() {
        this.d = r.m();
    }

    @NotNull
    public final List<AccountDevice> d() {
        return this.d;
    }
}
