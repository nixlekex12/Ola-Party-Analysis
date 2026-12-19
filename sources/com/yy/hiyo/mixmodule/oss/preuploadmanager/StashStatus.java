package com.yy.hiyo.mixmodule.oss.preuploadmanager;

import androidx.annotation.NonNull;
import com.yy.appbase.service.oos.UploadObjectRequest;
import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public class StashStatus implements Serializable {
    public int mErrorCode;
    public Exception mException;
    public int mStatus;
    public UploadObjectRequest mUploadObjectRequest;

    public StashStatus() {
        this.mStatus = 1;
    }

    @NonNull
    public String toString() {
        return "[\n status = " + this.mStatus + "\nerror = " + this.mErrorCode + "\nexception = " + this.mException + "\nrequest = " + this.mUploadObjectRequest + "]";
    }
}
