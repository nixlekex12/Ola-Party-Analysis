package com.yy.transvod.preference;

import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class CronetConfig {
    public boolean mEnableQuic;
    private String mExperimentalOptions;
    private ArrayList<QuicHint> mQuicHints;
    private String mStoragePath;

    public static class QuicHint {
        public int altPort;
        public String host;
        public int port;

        public QuicHint() {
        }
    }

    public CronetConfig() {
        this.mQuicHints = new ArrayList();
        this.mExperimentalOptions = null;
        this.mStoragePath = null;
        this.mEnableQuic = true;
    }

    private boolean isJsonString(String r2) {
        new JSONObject(r2);     // Catch: JSONException -> L5
        return true;
    L5:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    public void addQuicHint(String r2, int r3, int r4) {
        QuicHint r0 = new QuicHint();
        r0.host = r2;
        r0.port = r3;
        r0.altPort = r4;
        this.mQuicHints.add(r0);
    }

    public String getExperimentalOptions() {
        return this.mExperimentalOptions;
    }

    public ArrayList<QuicHint> getQuicHints() {
        return this.mQuicHints;
    }

    public String getStoragePath() {
        return this.mStoragePath;
    }

    public void setExperimentalOptions(String r2) {
        if (isJsonString(r2) == false) goto L6;
        this.mExperimentalOptions = r2;
        return;
    }

    public void setStoragePath(String r1) {
        this.mStoragePath = r1;
    }
}
