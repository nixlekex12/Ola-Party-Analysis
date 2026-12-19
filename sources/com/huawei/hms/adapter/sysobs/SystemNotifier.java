package com.huawei.hms.adapter.sysobs;

import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
public interface SystemNotifier {
    void notifyNoticeObservers(int r1);

    void notifyObservers(int r1);

    void notifyObservers(Intent r1, String r2);

    void registerObserver(SystemObserver r1);

    void unRegisterObserver(SystemObserver r1);
}
