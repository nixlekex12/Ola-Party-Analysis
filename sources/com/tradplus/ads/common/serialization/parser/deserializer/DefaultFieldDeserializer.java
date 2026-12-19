package com.tradplus.ads.common.serialization.parser.deserializer;

import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.annotation.JSONField;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.ParseContext;
import com.tradplus.ads.common.serialization.parser.ParserConfig;
import com.tradplus.ads.common.serialization.util.FieldInfo;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultFieldDeserializer extends FieldDeserializer {
    protected boolean customDeserilizer;
    protected ObjectDeserializer fieldValueDeserilizer;

    public DefaultFieldDeserializer(ParserConfig r1, Class<?> r2, FieldInfo r3) {
        super(r2, r3);
        boolean r4 = false;
        this.customDeserilizer = false;
        JSONField r5 = r3.getAnnotation();
        if (r5 == null) goto L11;
        Class<?> r6 = r5.deserializeUsing();
        if (r6 != null) goto L7;
    L9:
        this.customDeserilizer = r4;
        return;
    L7:
        if (r6 == Void.class) goto L9;
        r4 = true;
        goto L9
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.FieldDeserializer
    public int getFastMatchToken() {
        ObjectDeserializer r0 = this.fieldValueDeserilizer;
        if (r0 != null) goto L5;
        return 2;
    L5:
        return r0.getFastMatchToken();
    }

    public ObjectDeserializer getFieldValueDeserilizer(ParserConfig r4) {
        if (this.fieldValueDeserilizer != null) goto L16;
        JSONField r0 = this.fieldInfo.getAnnotation();
        if (r0 != null) goto L7;
    L14:
        FieldInfo r1 = this.fieldInfo;
        this.fieldValueDeserilizer = r4.getDeserializer(r1.fieldClass, r1.fieldType);
        goto L16
    L7:
        if (r0.deserializeUsing() == Void.class) goto L14;
        this.fieldValueDeserilizer = (ObjectDeserializer) r0.deserializeUsing().newInstance();     // Catch: Exception -> L11
    L11:
        e = move-exception;
        throw new JSONException("create deserializeUsing ObjectDeserializer error", e);
    L16:
        return this.fieldValueDeserilizer;
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.FieldDeserializer
    public void parseField(DefaultJSONParser r8, Object r9, Type r10, Map<String, Object> r11) {
        if (this.fieldValueDeserilizer != null) goto L5;
        getFieldValueDeserilizer(r8.getConfig());
    L5:
        ObjectDeserializer r0 = this.fieldValueDeserilizer;
        Type r1 = this.fieldInfo.fieldType;
        if ((r10 instanceof ParameterizedType) == false) goto L12;
        ParseContext r2 = r8.getContext();
        if (r2 == null) goto L10;
        r2.type = r10;
    L10:
        if (r1 == r10) goto L12;
        r1 = FieldInfo.getFieldType(this.clazz, r10, r1);
        r0 = r8.getConfig().getDeserializer(r1);
    L12:
        Type r3 = r1;
        if ((r0 instanceof JavaBeanDeserializer) == false) goto L17;
        FieldInfo r12 = this.fieldInfo;
        int r4 = r12.parserFeatures;
        if (r4 == 0) goto L17;
        Object r13 = ((JavaBeanDeserializer) r0).deserialze(r8, r3, r12.name, r4);
    L26:
        if ((r13 instanceof byte[]) == false) goto L43;
        if ("gzip".equals(this.fieldInfo.format) == true) goto L49;
        if ("gzip,base64".equals(this.fieldInfo.format) == false) goto L43;
    L49:
        GZIPInputStream r5 = new GZIPInputStream(new ByteArrayInputStream((byte[]) r13));     // Catch: IOException -> L39
        ByteArrayOutputStream r14 = new ByteArrayOutputStream();     // Catch: IOException -> L39
    L33:
        byte[] r6 = new byte[Segment.SHARE_MINIMUM];     // Catch: IOException -> L39
        int r7 = r5.read(r6);     // Catch: IOException -> L39
        if (r7 == (-1)) goto L35;
        if (r7 <= 0) goto L33;
        r14.write(r6, 0, r7);     // Catch: IOException -> L39
        goto L33
    L35:
        r13 = r14.toByteArray();     // Catch: IOException -> L39
    L39:
        e = move-exception;
        throw new JSONException("unzip bytes error.", e);
    L43:
        if (r8.getResolveStatus() != 1) goto L45;
        DefaultJSONParser.ResolveTask r15 = r8.getLastResolveTask();
        r15.fieldDeserializer = this;
        r15.ownerContext = r8.getContext();
        r8.setResolveStatus(0);
        return;
    L45:
        if (r9 != null) goto L47;
        r11.put(this.fieldInfo.name, r13);
        return;
    L47:
        setValue(r9, r13);
        return;
    L17:
        FieldInfo r16 = this.fieldInfo;
        String r17 = r16.format;
        if (r17 != null) goto L22;
        if (r16.parserFeatures != 0) goto L22;
    L24:
        r13 = r0.deserialze(r8, r3, r16.name);
    L22:
        if ((r0 instanceof ContextObjectDeserializer) == false) goto L24;
        r13 = ((ContextObjectDeserializer) r0).deserialze(r8, r3, r16.name, r17, r16.parserFeatures);
        goto L26
    }

    public void parseFieldUnwrapped(DefaultJSONParser r1, Object r2, Type r3, Map<String, Object> r4) {
        throw new JSONException("TODO");
    }
}
