package com.zing.zalo.zalosdk.oauth.model;

/* JADX INFO: loaded from: classes10.dex */
public class LoginResponse {
    int error;
    String errorDescription;
    String errorMsg;
    String errorReason;
    String extInfo;
    String fromSource;
    boolean isRegister;
    String name;
    String oauth;
    String state;
    long uid;
    String viewer;
    int zprotect;

    public LoginResponse() {
    }

    public int getError() {
        return this.error;
    }

    public String getErrorDescription() {
        return this.errorDescription;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getErrorReason() {
        return this.errorReason;
    }

    public String getExtInfo() {
        return this.extInfo;
    }

    public String getFromSource() {
        return this.fromSource;
    }

    public String getName() {
        return this.name;
    }

    public String getOauth() {
        return this.oauth;
    }

    public String getState() {
        return this.state;
    }

    public long getUid() {
        return this.uid;
    }

    public String getViewer() {
        return this.viewer;
    }

    public int getZprotect() {
        return this.zprotect;
    }

    public boolean isRegister() {
        return this.isRegister;
    }

    public LoginResponse setError(int r1) {
        this.error = r1;
        return this;
    }

    public LoginResponse setErrorDescription(String r1) {
        this.errorDescription = r1;
        return this;
    }

    public LoginResponse setErrorMsg(String r1) {
        this.errorMsg = r1;
        return this;
    }

    public LoginResponse setErrorReason(String r1) {
        this.errorReason = r1;
        return this;
    }

    public LoginResponse setExtInfo(String r1) {
        this.extInfo = r1;
        return this;
    }

    public LoginResponse setFromSource(String r1) {
        this.fromSource = r1;
        return this;
    }

    public LoginResponse setName(String r1) {
        this.name = r1;
        return this;
    }

    public LoginResponse setOauth(String r1) {
        this.oauth = r1;
        return this;
    }

    public LoginResponse setRegister(boolean r1) {
        this.isRegister = r1;
        return this;
    }

    public LoginResponse setState(String r1) {
        this.state = r1;
        return this;
    }

    public LoginResponse setUid(long r1) {
        this.uid = r1;
        return this;
    }

    public LoginResponse setViewer(String r1) {
        this.viewer = r1;
        return this;
    }

    public LoginResponse setZprotect(int r1) {
        this.zprotect = r1;
        return this;
    }
}
