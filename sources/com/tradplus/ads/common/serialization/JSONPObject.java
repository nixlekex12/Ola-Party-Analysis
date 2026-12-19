package com.tradplus.ads.common.serialization;

import com.tradplus.ads.common.serialization.serializer.JSONSerializable;
import com.tradplus.ads.common.serialization.serializer.JSONSerializer;
import com.tradplus.ads.common.serialization.serializer.SerializeWriter;
import com.tradplus.ads.common.serialization.serializer.SerializerFeature;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class JSONPObject implements JSONSerializable {
    public static String SECURITY_PREFIX = "/**/";
    private String function;
    private final List<Object> parameters;

    static {
    }

    public JSONPObject() {
        this.parameters = new ArrayList();
    }

    public JSONPObject(String r2) {
        this.parameters = new ArrayList();
        this.function = r2;
    }

    public void addParameter(Object r2) {
        this.parameters.add(r2);
    }

    public String getFunction() {
        return this.function;
    }

    public List<Object> getParameters() {
        return this.parameters;
    }

    public void setFunction(String r1) {
        this.function = r1;
    }

    public String toJSONString() {
        return toString();
    }

    public String toString() {
        return JSON.toJSONString(this);
    }

    @Override // com.tradplus.ads.common.serialization.serializer.JSONSerializable
    public void write(JSONSerializer r1, Object r2, Type r3, int r4) {
        SerializeWriter r5 = r1.out;
        int r6 = SerializerFeature.BrowserSecure.mask;
        if ((r4 & r6) == 0) goto L5;
    L6:
        r5.write(SECURITY_PREFIX);
    L7:
        r5.write(this.function);
        r5.write(40);
        int r7 = 0;
    L9:
        if (r7 >= this.parameters.size()) goto L13;
        if (r7 == 0) goto L12;
        r5.write(44);
    L12:
        r1.write(this.parameters.get(r7));
        r7 = r7 + 1;
        goto L9
    L13:
        r5.write(41);
        return;
    L5:
        if (r5.isEnabled(r6) == false) goto L7;
        goto L6
    }
}
