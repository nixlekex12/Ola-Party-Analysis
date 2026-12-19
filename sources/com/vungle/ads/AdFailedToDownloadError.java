package com.vungle.ads;

import com.huawei.hms.common.internal.RequestManager;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class AdFailedToDownloadError extends VungleError {
    public AdFailedToDownloadError() {
        super(Integer.valueOf(RequestManager.NOTIFY_CONNECT_SUCCESS), null, null, null, null, null, 62, null);
    }
}
