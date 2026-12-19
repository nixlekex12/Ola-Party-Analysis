package com.tradplus.ads.base.network;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class TTDResponse implements Serializable {
    private String advertising_token;
    private String email;
    private long identity_expires;
    private String phone;
    private long refresh_expires;
    private long refresh_from;
    private String refresh_response_key;
    private String refresh_token;

    public TTDResponse() {
    }

    public String getAdvertising_token() {
        return this.advertising_token;
    }

    public String getEmail() {
        return this.email;
    }

    public long getIdentity_expires() {
        return this.identity_expires;
    }

    public String getPhone() {
        return this.phone;
    }

    public long getRefresh_expires() {
        return this.refresh_expires;
    }

    public long getRefresh_from() {
        return this.refresh_from;
    }

    public String getRefresh_response_key() {
        return this.refresh_response_key;
    }

    public String getRefresh_token() {
        return this.refresh_token;
    }

    public void setAdvertising_token(String r1) {
        this.advertising_token = r1;
    }

    public void setEmail(String r1) {
        this.email = r1;
    }

    public void setIdentity_expires(long r1) {
        this.identity_expires = r1;
    }

    public void setPhone(String r1) {
        this.phone = r1;
    }

    public void setRefresh_expires(long r1) {
        this.refresh_expires = r1;
    }

    public void setRefresh_from(long r1) {
        this.refresh_from = r1;
    }

    public void setRefresh_response_key(String r1) {
        this.refresh_response_key = r1;
    }

    public void setRefresh_token(String r1) {
        this.refresh_token = r1;
    }
}
