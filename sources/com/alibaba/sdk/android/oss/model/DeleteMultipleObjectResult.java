package com.alibaba.sdk.android.oss.model;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DeleteMultipleObjectResult extends OSSResult {
    private List<String> deletedObjects;
    private List<String> failedObjects;
    private boolean isQuiet;

    public DeleteMultipleObjectResult() {
    }

    public void addDeletedObject(String r2) {
        if (this.deletedObjects != null) goto L5;
        this.deletedObjects = new ArrayList();
    L5:
        this.deletedObjects.add(r2);
    }

    public void addFailedObjects(String r2) {
        if (this.failedObjects != null) goto L5;
        this.failedObjects = new ArrayList();
    L5:
        this.failedObjects.add(r2);
    }

    public void clear() {
        List<String> r0 = this.deletedObjects;
        if (r0 == null) goto L5;
        r0.clear();
    L5:
        List<String> r1 = this.failedObjects;
        if (r1 == null) goto L9;
        r1.clear();
        return;
    }

    public List<String> getDeletedObjects() {
        return this.deletedObjects;
    }

    public List<String> getFailedObjects() {
        return this.failedObjects;
    }

    public boolean getQuiet() {
        return this.isQuiet;
    }

    public void setQuiet(boolean r1) {
        this.isQuiet = r1;
    }
}
