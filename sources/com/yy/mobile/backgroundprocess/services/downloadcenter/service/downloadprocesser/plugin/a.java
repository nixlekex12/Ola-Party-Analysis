package com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadprocesser.plugin;

/* JADX INFO: loaded from: classes10.dex */
public abstract class a implements com.yy.mobile.backgroundprocess.services.downloadcenter.service.b {
    private com.yy.mobile.backgroundprocess.services.downloadcenter.service.a a;
    private com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadprocesser.a b;
    protected com.yy.mobile.backgroundprocess.services.downloadcenter.service.b c;

    public a(com.yy.mobile.backgroundprocess.services.downloadcenter.service.a r1, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadprocesser.a r2, com.yy.mobile.backgroundprocess.services.downloadcenter.service.b r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @Override // com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadprocesser.b
    public boolean a(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1, long r2) {
        return false;
    }

    @Override // com.yy.mobile.backgroundprocess.services.downloadcenter.service.b
    public boolean b() {
        return false;
    }
}
