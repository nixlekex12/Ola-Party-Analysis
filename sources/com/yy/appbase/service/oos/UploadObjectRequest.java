package com.yy.appbase.service.oos;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.Serializable;
import net.ihago.oss.api.upload.AliTokenInfo;

/* JADX INFO: loaded from: classes5.dex */
public class UploadObjectRequest implements Serializable {
    public long mFileSize;
    private String mObjectKey;
    private byte[] mUploadData;
    private String mUploadFilePath;
    public String mUrl;
    public long statStartTime;

    @Nullable
    public AliTokenInfo token;

    public UploadObjectRequest(String r3, String r4) {
        this.mFileSize = -1;
        this.mObjectKey = r3;
        this.mUploadFilePath = r4;
        this.statStartTime = SystemClock.uptimeMillis();
        this.mFileSize = new File(r4).length();     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    public UploadObjectRequest(String r3, byte[] r4) {
        this.mFileSize = -1;
        this.mObjectKey = r3;
        this.mUploadData = r4;
        this.statStartTime = SystemClock.uptimeMillis();
    }

    public String getObjectKey() {
        return this.mObjectKey;
    }

    public byte[] getUploadData() {
        return this.mUploadData;
    }

    public String getUploadFilePath() {
        return this.mUploadFilePath;
    }

    @NonNull
    public String toString() {
        return "[\n key = " + this.mObjectKey + "\nfilepath = " + this.mUploadFilePath + "\ntoken = " + this.token + "\n]";
    }
}
