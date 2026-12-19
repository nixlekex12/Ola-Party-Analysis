package com.zing.zalo.zalosdk.oauth;

import android.content.Context;
import com.zing.zalo.zalosdk.core.helper.Storage;

/* JADX INFO: loaded from: classes10.dex */
public class OauthStorage extends Storage {
    private final String PREF_GUEST_DEVICE_ID;
    private final String PREF_IS_PROTECTED;
    private final String PREF_OAUTH_CODE;
    private final String PREF_OAUTH_CODE_CHANNEL;
    private final String PREF_SOCIAL_ID;
    private final String PREF_VIEWER;
    private final String PREF_ZALO_DISPLAY_NAME;

    public OauthStorage(Context r1) {
        super(r1);
        this.PREF_OAUTH_CODE = "PREFERECE_ZALO_SDK_OAUTH_CODE";
        this.PREF_OAUTH_CODE_CHANNEL = "PREFERECE_ZALO_SDK_OAUTH_CODE_CHANNEL";
        this.PREF_SOCIAL_ID = "PREFERECE_SOCIAL_ID";
        this.PREF_ZALO_DISPLAY_NAME = "PREFERECE_ZALO_SDK_ZALO_DISPLAY_NAME";
        this.PREF_IS_PROTECTED = "PREF_IS_PROTECTED";
        this.PREF_GUEST_DEVICE_ID = "PREF_GUEST_DEVICE_ID";
        this.PREF_VIEWER = "PREFERECE_VIEWER";
    }

    public void clearGuestSession() {
        setString("PREFERECE_ZALO_SDK_OAUTH_CODE", "");
    }

    public String getGuestDeviceId() {
        return getString("PREF_GUEST_DEVICE_ID");
    }

    public int getIsProtected() {
        return getInt("PREF_IS_PROTECTED");
    }

    public String getLatestLoginChannel() {
        return getString("PREFERECE_ZALO_SDK_OAUTH_CODE_CHANNEL");
    }

    public String getOAuthCode() {
        return getString("PREFERECE_ZALO_SDK_OAUTH_CODE");
    }

    public String getSocialId() {
        return getString("PREFERECE_SOCIAL_ID");
    }

    public String getViewer() {
        return getString("PREFERECE_VIEWER");
    }

    public String getZaloDisplayName() {
        return getString("PREFERECE_ZALO_SDK_ZALO_DISPLAY_NAME");
    }

    public void setGuestDeviceId(String r2) {
        setString("PREF_GUEST_DEVICE_ID", r2);
    }

    public void setIsProtected(int r2) {
        setInt("PREF_IS_PROTECTED", r2);
    }

    public void setLoginChannel(String r2) {
        setString("PREFERECE_ZALO_SDK_OAUTH_CODE_CHANNEL", r2);
    }

    public void setSocialId(String r2) {
        setString("PREFERECE_SOCIAL_ID", r2);
    }

    public void setViewer(String r2) {
        setString("PREFERECE_VIEWER", r2);
    }

    public void setZaloDisplayName(String r2) {
        setString("PREFERECE_ZALO_SDK_ZALO_DISPLAY_NAME", r2);
    }
}
