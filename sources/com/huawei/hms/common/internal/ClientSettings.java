package com.huawei.hms.common.internal;

import android.app.Activity;
import com.huawei.hms.support.api.client.SubAppInfo;
import com.huawei.hms.support.api.entity.auth.Scope;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ClientSettings {
    private List<String> apiName;
    private String appId;
    private String clientClassName;
    private String clientPackageName;
    private WeakReference<Activity> cpActivity;
    private boolean hasActivity;
    private String innerHmsPkg;
    private boolean isUseInnerHms;
    private String mCpID;
    private List<Scope> scopes;
    private SubAppInfo subAppId;

    public ClientSettings(String r1, String r2, List<Scope> r3, String r4, List<String> r5) {
        this.clientPackageName = r1;
        this.clientClassName = r2;
        this.scopes = r3;
        this.appId = r4;
        this.apiName = r5;
    }

    public ClientSettings(String r1, String r2, List<Scope> r3, String r4, List<String> r5, SubAppInfo r6) {
        this(r1, r2, r3, r4, r5);
        setSubAppId(r6);
    }

    public List<String> getApiName() {
        return this.apiName;
    }

    public String getAppID() {
        return this.appId;
    }

    public String getClientClassName() {
        return this.clientClassName;
    }

    public String getClientPackageName() {
        return this.clientPackageName;
    }

    public Activity getCpActivity() {
        WeakReference<Activity> r0 = this.cpActivity;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.get();
    }

    public String getCpID() {
        return this.mCpID;
    }

    public String getInnerHmsPkg() {
        return this.innerHmsPkg;
    }

    public List<Scope> getScopes() {
        return this.scopes;
    }

    public SubAppInfo getSubAppID() {
        return this.subAppId;
    }

    public boolean isHasActivity() {
        return this.hasActivity;
    }

    public boolean isUseInnerHms() {
        return this.isUseInnerHms;
    }

    public void setApiName(List<String> r1) {
        this.apiName = r1;
    }

    public void setAppID(String r1) {
        this.appId = r1;
    }

    public void setClientClassName(String r1) {
        this.clientClassName = r1;
    }

    public void setClientPackageName(String r1) {
        this.clientPackageName = r1;
    }

    public void setCpActivity(Activity r2) {
        this.cpActivity = new WeakReference(r2);
        this.hasActivity = true;
    }

    public void setCpID(String r1) {
        this.mCpID = r1;
    }

    public void setInnerHmsPkg(String r1) {
        this.innerHmsPkg = r1;
    }

    public void setScopes(List<Scope> r1) {
        this.scopes = r1;
    }

    public void setSubAppId(SubAppInfo r1) {
        this.subAppId = r1;
    }

    public void setUseInnerHms(boolean r1) {
        this.isUseInnerHms = r1;
    }
}
