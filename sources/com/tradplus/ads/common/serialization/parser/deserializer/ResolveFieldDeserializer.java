package com.tradplus.ads.common.serialization.parser.deserializer;

import com.tradplus.ads.common.serialization.JSONArray;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class ResolveFieldDeserializer extends FieldDeserializer {
    private final Collection collection;
    private final int index;
    private final Object key;
    private final List list;
    private final Map map;
    private final DefaultJSONParser parser;

    public ResolveFieldDeserializer(DefaultJSONParser r2, List r3, int r4) {
        super(null, null);
        this.parser = r2;
        this.index = r4;
        this.list = r3;
        this.key = null;
        this.map = null;
        this.collection = null;
    }

    public ResolveFieldDeserializer(Collection r3) {
        super(null, null);
        this.parser = null;
        this.index = -1;
        this.list = null;
        this.key = null;
        this.map = null;
        this.collection = r3;
    }

    public ResolveFieldDeserializer(Map r3, Object r4) {
        super(null, null);
        this.parser = null;
        this.index = -1;
        this.list = null;
        this.key = r4;
        this.map = r3;
        this.collection = null;
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.FieldDeserializer
    public void parseField(DefaultJSONParser r1, Object r2, Type r3, Map<String, Object> r4) {
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.FieldDeserializer
    public void setValue(Object r4, Object r5) {
        Map r6 = this.map;
        if (r6 == null) goto L6;
        r6.put(this.key, r5);
        return;
    L6:
        Collection r7 = this.collection;
        if (r7 == null) goto L10;
        r7.add(r5);
        return;
    L10:
        this.list.set(this.index, r5);
        List r8 = this.list;
        if ((r8 instanceof JSONArray) == false) goto L21;
        JSONArray r9 = (JSONArray) r8;
        Object r0 = r9.getRelatedArray();
        if (r0 != null) goto L15;
        return;
    L15:
        if (Array.getLength(r0) > this.index) goto L17;
        return;
    L17:
        if (r9.getComponentType() == null) goto L19;
        r5 = TypeUtils.cast(r5, r9.getComponentType(), this.parser.getConfig());
    L19:
        Array.set(r0, this.index, r5);
        return;
    }
}
