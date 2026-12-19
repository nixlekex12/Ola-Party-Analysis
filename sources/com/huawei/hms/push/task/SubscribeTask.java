package com.huawei.hms.push.task;

/* JADX INFO: loaded from: classes4.dex */
public class SubscribeTask extends BaseVoidTask {
    public SubscribeTask(String r1, String r2, String r3) {
        super(r1, r2, r3);
    }

    @Override // com.huawei.hms.push.task.BaseVoidTask, com.huawei.hms.common.internal.TaskApiCall
    public int getMinApkVersion() {
        return 40003000;
    }
}
