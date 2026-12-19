package com.huawei.agconnect;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public interface AGConnectOptions {
    boolean getBoolean(String r1);

    boolean getBoolean(String r1, boolean r2);

    Context getContext();

    String getIdentifier();

    int getInt(String r1);

    int getInt(String r1, int r2);

    String getPackageName();

    AGCRoutePolicy getRoutePolicy();

    String getString(String r1);

    String getString(String r1, String r2);
}
