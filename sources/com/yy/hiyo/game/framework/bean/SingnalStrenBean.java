package com.yy.hiyo.game.framework.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;

/* JADX INFO: loaded from: classes8.dex */
public class SingnalStrenBean extends com.yy.base.event.kvo.e {

    @KvoFieldAnnotation(name = "dbm")
    private int dbm;

    @KvoFieldAnnotation(name = "netWorkType")
    private int netWorkType;

    public SingnalStrenBean() {
    }

    public void setDbm(int r2) {
        setValue("dbm", Integer.valueOf(r2));
    }

    public void setNetWorkType(int r2) {
        setValue("netWorkType", Integer.valueOf(r2));
    }
}
