package com.yy.hiyo.login.bean;

import com.yy.appbase.account.LoginTypeData;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class JLoginTypeInfo extends com.yy.base.event.kvo.e {

    @KvoFieldAnnotation(name = "exceptionList")
    public List<Integer> exceptionList;

    @KvoFieldAnnotation(name = "mainType")
    public LoginTypeData mainType;

    @KvoFieldAnnotation(name = "totalTypeList")
    public List<LoginTypeData> totalTypeList;

    @KvoFieldAnnotation(name = "updateTypeList")
    public List<LoginTypeData> updateTypeList;

    public JLoginTypeInfo() {
    }

    public void setExceptionList(List<Integer> r2) {
        setValue("exceptionList", r2);
    }

    public void setMainType(LoginTypeData r2) {
        setValue("mainType", r2);
    }

    public void setTotalTypeList(List<LoginTypeData> r2) {
        setValue("totalTypeList", r2);
    }

    public void setUpdateTypeList(List<LoginTypeData> r2) {
        setValue("updateTypeList", r2);
    }

    public String toString() {
        return "LoginTypeInfo{mainType=" + this.mainType + ", totalTypeList=" + this.totalTypeList + ", exceptionList=" + this.exceptionList + ", updateList=" + this.updateTypeList + '}';
    }
}
