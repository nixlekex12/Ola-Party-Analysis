package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.annotation.JSONType;
import com.tradplus.ads.common.serialization.util.FieldInfo;

/* JADX INFO: loaded from: classes4.dex */
public class SerializeBeanInfo {
    protected final Class<?> beanType;
    protected int features;
    protected final FieldInfo[] fields;
    protected final JSONType jsonType;
    protected final FieldInfo[] sortedFields;
    protected final String typeKey;
    protected final String typeName;

    public SerializeBeanInfo(Class<?> r1, JSONType r2, String r3, String r4, int r5, FieldInfo[] r6, FieldInfo[] r7) {
        this.beanType = r1;
        this.jsonType = r2;
        this.typeName = r3;
        this.typeKey = r4;
        this.features = r5;
        this.fields = r6;
        this.sortedFields = r7;
    }
}
