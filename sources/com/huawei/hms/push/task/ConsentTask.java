package com.huawei.hms.push.task;

/* JADX INFO: loaded from: classes4.dex */
public class ConsentTask extends BaseVoidTask {
    public ConsentTask(String r1, String r2, String r3) {
        super(r1, r2, r3);
    }

    @Override // com.huawei.hms.common.internal.TaskApiCall
    public int getApiLevel() {
        return 3;
    }

    @Override // com.huawei.hms.push.task.BaseVoidTask, com.huawei.hms.common.internal.TaskApiCall
    public int getMinApkVersion() {
        return 60300300;
    }
}
