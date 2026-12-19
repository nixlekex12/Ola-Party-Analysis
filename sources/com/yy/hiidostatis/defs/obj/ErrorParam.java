package com.yy.hiidostatis.defs.obj;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ErrorParam extends ParamableElem {
    private static final long serialVersionUID = -4313338615427788235L;

    public ErrorParam() {
    }

    @Override // com.yy.hiidostatis.defs.obj.ParamableElem
    public ErrorParam addParam(String r1) {
        super.addParam(r1);
        return this;
    }

    @Override // com.yy.hiidostatis.defs.obj.ParamableElem
    public /* bridge */ /* synthetic */ ParamableElem addParam(String r1) {
        return addParam(r1);
    }

    @Override // com.yy.hiidostatis.defs.obj.ParamableElem
    public ErrorParam addParams(List<String> r1) {
        super.addParams(r1);
        return this;
    }

    @Override // com.yy.hiidostatis.defs.obj.ParamableElem
    public /* bridge */ /* synthetic */ ParamableElem addParams(List r1) {
        return addParams(r1);
    }

    @Override // com.yy.hiidostatis.defs.obj.ParamableElem
    public ErrorParam clearParams() {
        super.clearParams();
        return this;
    }

    @Override // com.yy.hiidostatis.defs.obj.ParamableElem
    public /* bridge */ /* synthetic */ ParamableElem clearParams() {
        return clearParams();
    }

    public String toString() {
        return String.format("ErrorParam: %s" + super.toString(), new Object[0]);
    }
}
