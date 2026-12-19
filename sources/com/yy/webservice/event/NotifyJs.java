package com.yy.webservice.event;

/* JADX INFO: loaded from: classes10.dex */
public class NotifyJs {
    private String notifyName;

    public NotifyJs() {
        this.notifyName = "";
    }

    public static NotifyJs notifyJs(String r1) {
        NotifyJs r0 = new NotifyJs();
        r0.notifyName = r1;
        return r0;
    }

    public String notifyName() {
        return this.notifyName;
    }
}
