package com.yy.appbase.kvo;

import com.yy.appbase.service.model.NetCheckUpload;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class CheckStatus extends e {
    public static int AUTH = 2;
    public static int EXPIRE = 3;
    public static int UNAUTH = 1;
    public static int UNCHECK;
    public NetCheckUpload checkNeedUpload;
    public boolean hasFastCheck;

    @KvoFieldAnnotation(name = "hasUpload")
    public boolean hasUpload;

    @KvoFieldAnnotation(name = "permissionState")
    public int permissionState;

    static {
    }

    public CheckStatus() {
        this.checkNeedUpload = new NetCheckUpload();
        this.permissionState = UNCHECK;
        this.hasUpload = false;
        this.hasFastCheck = false;
    }

    public static boolean hasPermission(int r1) {
        if (r1 != AUTH) goto L5;
        return true;
    L5:
        return false;
    }

    public void reset() {
        this.checkNeedUpload.reset();
        this.hasFastCheck = false;
        setValue("permissionState", Integer.valueOf(UNCHECK));
        setValue("hasUpload", Boolean.FALSE);
    }

    public String toString() {
        return "{hasCheckUpload:" + this.hasUpload + ",checkNeedUpload:" + this.checkNeedUpload + ",permissionState:" + this.permissionState + ",hasFastCheck:" + this.hasFastCheck + "}";
    }
}
