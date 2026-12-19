package com.zing.zalo.zalosdk.oauth;

/* JADX INFO: loaded from: classes10.dex */
public class OauthResponse {
    private int a;
    private String b;
    private long c;
    private String d;
    private LoginChannel e;
    private String f;
    private long g;
    private String h;
    private String i;
    private long j;
    private int k;
    private boolean l;
    public String raw;

    public OauthResponse() {
        this.c = 0;
        this.a = 0;
        this.e = LoginChannel.ZALO;
    }

    public OauthResponse(long r1, String r3, LoginChannel r4) {
        this.c = r1;
        this.d = r3;
        this.e = r4;
    }

    public OauthResponse(long r1, String r3, LoginChannel r4, String r5, long r6) {
        this.c = r1;
        this.d = r3;
        this.e = r4;
        this.f = r5;
        this.g = r6;
    }

    public OauthResponse(String r1, long r2, LoginChannel r4, String r5, long r6) {
        this.c = r2;
        this.i = r1;
        this.e = r4;
        this.f = r5;
        this.g = r6;
    }

    public LoginChannel getChannel() {
        return this.e;
    }

    public int getErrorCode() {
        return this.a;
    }

    public String getErrorMessage() {
        return this.b;
    }

    public long getExpireTime() {
        return this.j;
    }

    public String getFacebookAccessToken() {
        return this.f;
    }

    public long getFacebookExpireTime() {
        return this.g;
    }

    public String getOauthCode() {
        return this.d;
    }

    public String getRefreshToken() {
        return this.i;
    }

    public String getSocialId() {
        return this.h;
    }

    public int getZcert() {
        return this.k;
    }

    public long getuId() {
        return this.c;
    }

    public boolean isRegister() {
        return this.l;
    }

    public OauthResponse setChannel(LoginChannel r1) {
        this.e = r1;
        return this;
    }

    public void setErrorCode(int r1) {
        this.a = r1;
    }

    public void setErrorMessage(String r1) {
        this.b = r1;
    }

    public OauthResponse setExpireTime(long r1) {
        this.j = r1;
        return this;
    }

    public void setFacebookAccessToken(String r1) {
        this.f = r1;
    }

    public void setFacebookExpireTime(long r1) {
        this.g = r1;
    }

    public OauthResponse setOauthCode(String r1) {
        this.d = r1;
        return this;
    }

    public OauthResponse setRefreshToken(String r1) {
        this.i = r1;
        return this;
    }

    public void setRegister(boolean r1) {
        this.l = r1;
    }

    public void setSocialId(String r1) {
        this.h = r1;
    }

    public OauthResponse setZcert(int r1) {
        this.k = r1;
        return this;
    }

    public void setuId(long r1) {
        this.c = r1;
    }
}
