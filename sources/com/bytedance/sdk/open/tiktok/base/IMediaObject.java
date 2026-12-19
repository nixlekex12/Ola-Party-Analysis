package com.bytedance.sdk.open.tiktok.base;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public interface IMediaObject {
    boolean checkArgs();

    void serialize(Bundle r1);

    int type();

    void unserialize(Bundle r1);
}
