package com.snapchat.kit.sdk.creative;

import com.snapchat.kit.sdk.creative.api.SnapCreativeKitApi;
import com.snapchat.kit.sdk.creative.dagger.scope.CreativeScope;
import com.snapchat.kit.sdk.creative.media.SnapMediaFactory;
import dagger.Component;

/* JADX INFO: loaded from: classes4.dex */
@Component
@CreativeScope
public interface CreativeComponent {
    SnapCreativeKitApi getApi();

    SnapMediaFactory getMediaFactory();
}
