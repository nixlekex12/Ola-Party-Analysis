package com.huawei.hms.aaid.plugin;

import android.content.Context;
import com.huawei.hmf.tasks.Task;
import com.huawei.hms.common.ApiException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public interface PushProxy {
    void deleteAllToken(Context r1) throws ApiException;

    void deleteToken(Context r1, String r2, String r3) throws ApiException;

    JSONObject getPlatform();

    String getProxyType();

    void getToken(Context r1, String r2, String r3) throws ApiException;

    Task<Void> subscribe(Context r1, String r2, String r3);

    Task<Void> turnOff(Context r1, String r2);

    Task<Void> turnOn(Context r1, String r2);

    Task<Void> unsubscribe(Context r1, String r2, String r3);
}
