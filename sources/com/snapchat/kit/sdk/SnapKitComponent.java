package com.snapchat.kit.sdk;

import com.snapchat.kit.sdk.core.dagger.scope.SnapConnectScope;
import dagger.Component;

/* JADX INFO: loaded from: classes4.dex */
@Component
@SnapConnectScope
public interface SnapKitComponent extends SnapKitProvidingComponent {
    void inject(SnapCFSActivity r1);

    void inject(SnapKitActivity r1);
}
