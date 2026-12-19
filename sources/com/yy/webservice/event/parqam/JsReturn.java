package com.yy.webservice.event.parqam;

/* JADX INFO: loaded from: classes10.dex */
public class JsReturn extends BaseJsParam {
    public static final BaseJsParam DEFAULT = null;
    public static final BaseJsParam DEFAULT_ERROR = null;
    public static final String DEFAULT_ERROR_JSON = null;
    public static final String DEFAULT_JSON = null;

    static {
        BaseJsParam r0 = BaseJsParam.errorParam(0, "can not found method");
        DEFAULT_ERROR = r0;
        DEFAULT_ERROR_JSON = r0.toJson();
        BaseJsParam r1 = BaseJsParam.codeParam(1, "");
        DEFAULT = r1;
        DEFAULT_JSON = r1.toJson();
    }

    public JsReturn() {
    }
}
