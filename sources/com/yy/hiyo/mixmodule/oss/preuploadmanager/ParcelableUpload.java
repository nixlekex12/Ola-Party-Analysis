package com.yy.hiyo.mixmodule.oss.preuploadmanager;

import androidx.annotation.NonNull;
import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes8.dex */
public class ParcelableUpload implements Serializable {
    public ConcurrentHashMap<String, StashStatus> mConcurrentHashMap;

    public ParcelableUpload() {
        this.mConcurrentHashMap = new ConcurrentHashMap();
    }

    public StashStatus getUrl(String r2) {
        return this.mConcurrentHashMap.get(r2);
    }

    public void put(String r2, StashStatus r3) {
        this.mConcurrentHashMap.remove(r2);
        this.mConcurrentHashMap.put(r2, r3);
    }

    public StashStatus remove(String r2) {
        return this.mConcurrentHashMap.remove(r2);
    }

    @NonNull
    public String toString() {
        ConcurrentHashMap<String, StashStatus> r0 = this.mConcurrentHashMap;
        if (r0 != null) goto L7;
        return "";
    L7:
        return r0.toString();
    }
}
