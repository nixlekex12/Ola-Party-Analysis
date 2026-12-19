package com.yy.appbase.service;

import com.yy.appbase.config.BossConfigService;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes5.dex */
public interface i extends com.hgrouter.service.b {
    <T> void Em(String r1, Type r2, BossConfigService.ConfigCallback<T> r3);
}
