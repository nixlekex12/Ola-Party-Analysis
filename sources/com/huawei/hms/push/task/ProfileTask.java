package com.huawei.hms.push.task;

/* JADX INFO: loaded from: classes4.dex */
public class ProfileTask extends BaseVoidTask {
    public ProfileTask(String r1, String r2, String r3) {
        super(r1, r2, r3);
    }

    @Override // com.huawei.hms.common.internal.TaskApiCall
    public int getApiLevel() {
        return 2;
    }

    @Override // com.huawei.hms.push.task.BaseVoidTask, com.huawei.hms.common.internal.TaskApiCall
    public int getMinApkVersion() {
        return 50004300;
    }
}
