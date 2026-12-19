package com.yy.appbase.appsflyer;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class AppsflyerLinkData extends e {
    private Map<String, String> linkData;

    @KvoFieldAnnotation(name = "linkDataChanged")
    private Object linkDataChanged;

    public AppsflyerLinkData() {
        this.linkData = new HashMap();
    }

    public Map<String, String> getLinkData() {
        return this.linkData;
    }

    public void notifyDataChanged(Map<String, String> r2) {
        this.linkData = r2;
        setValue("linkDataChanged", new Object());
    }
}
