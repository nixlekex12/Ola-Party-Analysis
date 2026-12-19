package com.snapchat.kit.sdk;

import android.content.Context;
import androidx.annotation.NonNull;
import com.snapchat.kit.sdk.creative.CreativeComponent;
import com.snapchat.kit.sdk.creative.api.SnapCreativeKitApi;
import com.snapchat.kit.sdk.creative.media.SnapMediaFactory;

/* JADX INFO: loaded from: classes4.dex */
public class SnapCreative {
    static CreativeComponent a;

    public SnapCreative() {
    }

    static synchronized CreativeComponent a(@NonNull Context r2) {
        monitor-enter(SnapCreative.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (a != null) goto L7;
        a = com.snapchat.kit.sdk.creative.a.a().a(SnapKit.getComponent(r2)).a();     // Catch: Throwable -> L10
    L7:
        CreativeComponent r3 = a;     // Catch: Throwable -> L10
        monitor-exit(SnapCreative.class);
        return r3;
    }

    public static SnapCreativeKitApi getApi(@NonNull Context r0) {
        return a(r0).getApi();
    }

    public static SnapMediaFactory getMediaFactory(@NonNull Context r0) {
        return a(r0).getMediaFactory();
    }
}
