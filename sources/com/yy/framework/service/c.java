package com.yy.framework.service;

import com.hgrouter.HgRouter;
import com.yy.framework.core.m;

/* JADX INFO: loaded from: classes5.dex */
public class c implements g {
    public c() {
    }

    @Override // com.yy.framework.service.g
    public /* synthetic */ m getBaseEnv() {
        return f.a(this);
    }

    @Override // com.yy.framework.service.g
    public m getEnv() {
        return ((e) HgRouter.g(e.class)).Cp();
    }
}
