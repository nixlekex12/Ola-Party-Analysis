package com.zing.zalo.zalosdk.core.servicemap;

import android.content.Context;
import com.zing.zalo.zalosdk.core.helper.Storage;

/* JADX INFO: loaded from: classes10.dex */
public class ServiceMapStorage extends Storage {
    private final String PREF_EXPIRE_TIME;
    private final String PREF_KEY_URL_CENTRALIZED;
    private final String PREF_KEY_URL_GRAPH;
    private final String PREF_KEY_URL_OAUTH;

    public ServiceMapStorage(Context r1) {
        super(r1);
        this.PREF_KEY_URL_OAUTH = "PREFERECE_KEY_URL_OAUTH";
        this.PREF_KEY_URL_CENTRALIZED = "PREFERECE_KEY_URL_CENTRALIZED";
        this.PREF_KEY_URL_GRAPH = "PREFERECE_KEY_URL_GRAPH";
        this.PREF_EXPIRE_TIME = "PREFERCE_EXPIRE_TIME";
    }

    public long getExpireTime() {
        return getLong("PREFERCE_EXPIRE_TIME");
    }

    public String getKeyUrlCentralized() {
        return getString("PREFERECE_KEY_URL_CENTRALIZED");
    }

    public String getKeyUrlGraph() {
        return getString("PREFERECE_KEY_URL_GRAPH");
    }

    public String getKeyUrlOauth() {
        return getString("PREFERECE_KEY_URL_OAUTH");
    }

    public void setExpireTime(long r2) {
        setLong("PREFERCE_EXPIRE_TIME", r2);
    }

    public void setKeyUrlCentralized(String r2) {
        setString("PREFERECE_KEY_URL_CENTRALIZED", r2);
    }

    public void setKeyUrlGraph(String r2) {
        setString("PREFERECE_KEY_URL_GRAPH", r2);
    }

    public void setKeyUrlOauth(String r2) {
        setString("PREFERECE_KEY_URL_OAUTH", r2);
    }
}
