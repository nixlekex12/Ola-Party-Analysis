package com.snapchat.kit.sdk.core.metrics.business;

import com.snapchat.kit.sdk.core.metrics.model.LoginKitAuthComplete;
import com.snapchat.kit.sdk.core.metrics.model.LoginKitAuthStart;
import com.snapchat.kit.sdk.core.metrics.model.LoginKitEventBase;
import com.snapchat.kit.sdk.core.metrics.model.ServerEvent;
import com.snapchat.kit.sdk.core.metrics.model.ServerEventData;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    private final KitEventBaseFactory a;

    @Inject
    e(KitEventBaseFactory r1) {
        this.a = r1;
    }

    private ServerEvent a(ServerEventData r2) {
        return new ServerEvent.Builder().event_data(r2).build();
    }

    private LoginKitEventBase b() {
        return new LoginKitEventBase.Builder().kit_event_base(this.a.createLoginKitEventBase()).build();
    }

    public ServerEvent a() {
        return a(new ServerEventData.Builder().login_kit_auth_start(new LoginKitAuthStart.Builder().log_kit_event_base(b()).build()).build());
    }

    public ServerEvent a(boolean r3) {
        LoginKitAuthComplete r4 = new LoginKitAuthComplete.Builder().log_kit_event_base(b()).is_success(Boolean.valueOf(r3)).build();
        return a(new ServerEventData.Builder().login_kit_auth_complete(r4).build());
    }
}
