package com.alibaba.sdk.android.oss.common.auth;

import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.utils.DateUtil;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public class OSSFederationToken {
    private long expiration;
    private String securityToken;
    private String tempAk;
    private String tempSk;

    public OSSFederationToken(String r1, String r2, String r3, long r4) {
        setTempAk(r1);
        setTempSk(r2);
        setSecurityToken(r3);
        setExpiration(r4);
    }

    public OSSFederationToken(String r1, String r2, String r3, String r4) {
        setTempAk(r1);
        setTempSk(r2);
        setSecurityToken(r3);
        setExpirationInGMTFormat(r4);
    }

    public long getExpiration() {
        return this.expiration;
    }

    public String getSecurityToken() {
        return this.securityToken;
    }

    public String getTempAK() {
        return this.tempAk;
    }

    public String getTempSK() {
        return this.tempSk;
    }

    public void setExpiration(long r1) {
        this.expiration = r1;
    }

    public void setExpirationInGMTFormat(String r5) {
        SimpleDateFormat r2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");     // Catch: ParseException -> L5
        r2.setTimeZone(TimeZone.getTimeZone("UTC"));     // Catch: ParseException -> L5
        this.expiration = r2.parse(r5).getTime() / 1000;     // Catch: ParseException -> L5
        return;
    L5:
        e = move-exception;
        if (OSSLog.isEnableLog() == false) goto L9;
        e.printStackTrace();
    L9:
        this.expiration = (DateUtil.getFixedSkewedTimeMillis() / 1000) + 30;
    }

    public void setSecurityToken(String r1) {
        this.securityToken = r1;
    }

    public void setTempAk(String r1) {
        this.tempAk = r1;
    }

    public void setTempSk(String r1) {
        this.tempSk = r1;
    }

    public String toString() {
        return "OSSFederationToken [tempAk=" + this.tempAk + ", tempSk=" + this.tempSk + ", securityToken=" + this.securityToken + ", expiration=" + this.expiration + "]";
    }
}
