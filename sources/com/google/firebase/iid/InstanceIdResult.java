package com.google.firebase.iid;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface InstanceIdResult {
    @NonNull
    String getId();

    @NonNull
    String getToken();
}
