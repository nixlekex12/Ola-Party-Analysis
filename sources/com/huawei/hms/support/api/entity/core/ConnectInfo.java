package com.huawei.hms.support.api.entity.core;

import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.annotation.Packed;
import com.huawei.hms.support.api.entity.auth.Scope;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ConnectInfo implements IMessageEntity {

    @Packed
    private List<String> a;

    @Packed
    private List<Scope> b;

    @Packed
    private String c;

    @Packed
    private String d;

    public ConnectInfo() {
    }

    public ConnectInfo(List<String> r1, List<Scope> r2, String r3, String r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    public List<String> getApiNameList() {
        return this.a;
    }

    public String getFingerprint() {
        return this.c;
    }

    public List<Scope> getScopeList() {
        return this.b;
    }

    public String getSubAppID() {
        return this.d;
    }

    public void setApiNameList(List<String> r1) {
        this.a = r1;
    }

    public void setFingerprint(String r1) {
        this.c = r1;
    }

    public void setScopeList(List<Scope> r1) {
        this.b = r1;
    }

    public void setSubAppID(String r1) {
        this.d = r1;
    }
}
