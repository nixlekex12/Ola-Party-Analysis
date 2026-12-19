package com.google.android.play.core.splitinstall;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;
import com.google.android.play.core.splitinstall.model.SplitInstallSessionStatus;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SplitInstallSessionState {
    public SplitInstallSessionState() {
    }

    public static SplitInstallSessionState create(int r13, @SplitInstallSessionStatus int r14, @SplitInstallErrorCode int r15, long r16, long r18, List<String> r20, List<String> r21) {
        if (r14 == 8) goto L7;
        return new zza(r13, r14, r15, r16, r18, r20, r21, null, null);
    L7:
        throw new IllegalArgumentException("REQUIRES_USER_CONFIRMATION state not supported.");
    }

    public static SplitInstallSessionState zzd(Bundle r13) {
        return new zza(r13.getInt("session_id"), r13.getInt("status"), r13.getInt("error_code"), r13.getLong("bytes_downloaded"), r13.getLong("total_bytes_to_download"), r13.getStringArrayList("module_names"), r13.getStringArrayList("languages"), (PendingIntent) r13.getParcelable("user_confirmation_intent"), r13.getParcelableArrayList("split_file_intents"));
    }

    public abstract long bytesDownloaded();

    @SplitInstallErrorCode
    public abstract int errorCode();

    public boolean hasTerminalStatus() {
        int r0 = status();
        if (r0 != 0) goto L5;
        return true;
    L5:
        if (r0 != 5) goto L7;
        return true;
    L7:
        if (r0 != 6) goto L9;
        return true;
    L9:
        if (r0 == 7) goto L17;
        return false;
    L17:
        return true;
    }

    @NonNull
    public List<String> languages() {
        if (zza() == null) goto L6;
        return new ArrayList(zza());
    L6:
        return new ArrayList();
    }

    @NonNull
    public List<String> moduleNames() {
        if (zzb() == null) goto L6;
        return new ArrayList(zzb());
    L6:
        return new ArrayList();
    }

    @Nullable
    @Deprecated
    public abstract PendingIntent resolutionIntent();

    public abstract int sessionId();

    @SplitInstallSessionStatus
    public abstract int status();

    public abstract long totalBytesToDownload();

    @Nullable
    abstract List zza();

    @Nullable
    abstract List zzb();

    @Nullable
    abstract List zzc();
}
