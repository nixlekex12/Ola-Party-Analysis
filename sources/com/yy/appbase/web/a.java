package com.yy.appbase.web;

import android.os.Message;
import com.yy.appbase.service.c0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends com.yy.framework.core.k implements b {
    public a(com.yy.framework.core.m r1) {
        super(r1);
    }

    @Override // com.yy.appbase.web.b
    public c0 getService() {
        return getServiceManager();
    }

    @Override // com.yy.appbase.web.b
    public boolean yl(Message r1) {
        return sendMessage(r1);
    }
}
