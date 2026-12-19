package org.cocos2dx.lib.common.sep.open;

import org.cocos2dx.lib.common.sep.service.BaseYYRtGameService;

/* JADX INFO: loaded from: classes12.dex */
public class ServiceInfoWrapper<T extends BaseYYRtGameService> {
    public Class<T> serviceClazz;
    public int serviceId;

    public ServiceInfoWrapper(Class<T> r1, int r2) {
        this.serviceClazz = r1;
        this.serviceId = r2;
    }
}
