package com.vk.sdk.api.httpClient;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c extends com.vk.sdk.api.httpClient.a<JSONObject> {
    private JSONObject i;

    public static abstract class a extends VKAbstractOperation.c<c, JSONObject> {
        public a() {
        }
    }

    public c(VKHttpClient.c r1) {
        super(r1);
    }

    @Override // com.vk.sdk.api.httpClient.a
    public /* bridge */ /* synthetic */ JSONObject l() {
        return q();
    }

    @Override // com.vk.sdk.api.httpClient.a
    protected boolean n() {
        if (super.n() == true) goto L6;
        return false;
    L6:
        this.i = p();
        return true;
    }

    public JSONObject p() {
        if (this.i != null) goto L13;
        String r0 = k();
        if (r0 != null) goto L14;
        return null;
    L14:
        this.i = new JSONObject(r0);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        this.f = e;
    L13:
        return this.i;
    }

    public JSONObject q() {
        return this.i;
    }
}
