package com.alibaba.sdk.android.oss;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ClientConfiguration {
    private boolean checkCRC64;
    private int connectionTimeout;
    private List<String> customCnameExcludeList;
    private boolean httpDnsEnable;
    private String mUserAgentMark;
    private int maxConcurrentRequest;
    private int maxErrorRetry;
    private long max_log_size;
    private String proxyHost;
    private int proxyPort;
    private int socketTimeout;

    public ClientConfiguration() {
        this.maxConcurrentRequest = 5;
        this.socketTimeout = 60000;
        this.connectionTimeout = 60000;
        this.max_log_size = 5242880;
        this.maxErrorRetry = 2;
        this.customCnameExcludeList = new ArrayList();
        this.httpDnsEnable = true;
        this.checkCRC64 = false;
    }

    public static ClientConfiguration getDefaultConf() {
        return new ClientConfiguration();
    }

    public int getConnectionTimeout() {
        return this.connectionTimeout;
    }

    public List<String> getCustomCnameExcludeList() {
        return Collections.unmodifiableList(this.customCnameExcludeList);
    }

    public String getCustomUserMark() {
        return this.mUserAgentMark;
    }

    public int getMaxConcurrentRequest() {
        return this.maxConcurrentRequest;
    }

    public int getMaxErrorRetry() {
        return this.maxErrorRetry;
    }

    public long getMaxLogSize() {
        return this.max_log_size;
    }

    public String getProxyHost() {
        return this.proxyHost;
    }

    public int getProxyPort() {
        return this.proxyPort;
    }

    public int getSocketTimeout() {
        return this.socketTimeout;
    }

    public boolean isCheckCRC64() {
        return this.checkCRC64;
    }

    public boolean isHttpDnsEnable() {
        return this.httpDnsEnable;
    }

    public void setCheckCRC64(boolean r1) {
        this.checkCRC64 = r1;
    }

    public void setConnectionTimeout(int r1) {
        this.connectionTimeout = r1;
    }

    public void setCustomCnameExcludeList(List<String> r4) {
        if (r4 == null) goto L14;
        if (r4.size() == 0) goto L14;
        this.customCnameExcludeList.clear();
        Iterator<String> r5 = r4.iterator();
    L7:
        if (r5.hasNext() == false) goto L12;
        String r0 = r5.next();
        if (r0.contains("://") == true) goto L10;
        this.customCnameExcludeList.add(r0);
        goto L7
    L10:
        this.customCnameExcludeList.add(r0.substring(r0.indexOf("://") + 3));
        goto L7
    L12:
        return;
    L14:
        throw new IllegalArgumentException("cname exclude list should not be null.");
    }

    public void setHttpDnsEnable(boolean r1) {
        this.httpDnsEnable = r1;
    }

    public void setMaxConcurrentRequest(int r1) {
        this.maxConcurrentRequest = r1;
    }

    public void setMaxErrorRetry(int r1) {
        this.maxErrorRetry = r1;
    }

    public void setMaxLogSize(long r1) {
        this.max_log_size = r1;
    }

    public void setProxyHost(String r1) {
        this.proxyHost = r1;
    }

    public void setProxyPort(int r1) {
        this.proxyPort = r1;
    }

    public void setSocketTimeout(int r1) {
        this.socketTimeout = r1;
    }

    public void setUserAgentMark(String r1) {
        this.mUserAgentMark = r1;
    }
}
