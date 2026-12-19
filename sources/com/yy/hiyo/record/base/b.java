package com.yy.hiyo.record.base;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface b extends com.hgrouter.service.b {
    int BI();

    void Er(@NonNull AudioPlayInfo r1);

    @NonNull
    AudioDownloadInfo N0(@NonNull String r1);

    void QH(@NonNull AudioRecordInfo r1);

    void VN(@NonNull AudioRecordInfo r1, boolean r2);

    void XM(@NonNull AudioPlayInfo r1);

    @NonNull
    AudioPlayInfo e0(String r1) throws IllegalArgumentException;

    AudioUploadInfo j2(String r1);

    void oh(@NonNull AudioPlayInfo r1);

    void ru(@NonNull AudioDownloadInfo r1);

    @Nullable
    AudioRecordInfo zG(String r1, String r2, int r3) throws IllegalArgumentException;
}
