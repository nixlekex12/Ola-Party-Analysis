package com.snapchat.kit.sdk.creative.b;

import com.snapchat.kit.sdk.core.metrics.business.KitEventBaseFactory;
import com.snapchat.kit.sdk.core.metrics.model.CreativeKitEventBase;
import com.snapchat.kit.sdk.core.metrics.model.CreativeKitShareStart;
import com.snapchat.kit.sdk.core.metrics.model.KitType;
import com.snapchat.kit.sdk.core.metrics.model.ServerEvent;
import com.snapchat.kit.sdk.core.metrics.model.ServerEventData;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private final KitEventBaseFactory a;

    @Inject
    a(KitEventBaseFactory r1) {
        this.a = r1;
    }

    private ServerEvent a(ServerEventData r2) {
        return new ServerEvent.Builder().event_data(r2).build();
    }

    private CreativeKitEventBase b() {
        return new CreativeKitEventBase.Builder().kit_event_base(this.a.createKitEventBase(KitType.CREATIVE_KIT, "1.6.1")).build();
    }

    public ServerEvent a() {
        return a(new ServerEventData.Builder().creative_kit_share_start(new CreativeKitShareStart.Builder().creative_kit_event_base(b()).build()).build());
    }
}
