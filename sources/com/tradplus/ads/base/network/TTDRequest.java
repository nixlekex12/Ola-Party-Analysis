package com.tradplus.ads.base.network;

import android.text.TextUtils;
import com.tradplus.ads.base.db.StoreManager;
import com.tradplus.ads.common.serialization.JSON;

/* JADX INFO: loaded from: classes4.dex */
public class TTDRequest extends TTDResponse {
    private String email_hash;
    private String phone_hash;

    public TTDRequest() {
    }

    public String getEmail_hash() {
        return this.email_hash;
    }

    public String getPhone_hash() {
        return this.phone_hash;
    }

    public void resetTTDResponse() {
        String r0 = StoreManager.getLocalKeyEntity("TTDRESPONSE");     // Catch: Throwable -> L14
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return;
    L5:
        TTDResponse r1 = (TTDResponse) JSON.parseObject(r0, TTDResponse.class);     // Catch: Throwable -> L14
        if (r1 != null) goto L9;
        return;
    L9:
        if (TextUtils.equals(this.email_hash, r1.getEmail()) == true) goto L11;
        return;
    L11:
        if (TextUtils.equals(this.phone_hash, r1.getPhone()) == false) goto L20;
        setAdvertising_token(r1.getAdvertising_token());     // Catch: Throwable -> L14
        setRefresh_expires(r1.getRefresh_expires());     // Catch: Throwable -> L14
        setIdentity_expires(r1.getIdentity_expires());     // Catch: Throwable -> L14
        setRefresh_from(r1.getRefresh_from());     // Catch: Throwable -> L14
        setRefresh_response_key(r1.getRefresh_response_key());     // Catch: Throwable -> L14
        setRefresh_token(r1.getRefresh_token());     // Catch: Throwable -> L14
        return;
    L20:
        return;
    L14:
        th = move-exception;
        th.printStackTrace();
    }

    public void setEmail_hash(String r1) {
        this.email_hash = r1;
    }

    public void setPhone_hash(String r1) {
        this.phone_hash = r1;
    }
}
