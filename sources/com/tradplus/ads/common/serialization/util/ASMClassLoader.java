package com.tradplus.ads.common.serialization.util;

import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.JSONArray;
import com.tradplus.ads.common.serialization.JSONAware;
import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.JSONObject;
import com.tradplus.ads.common.serialization.JSONPath;
import com.tradplus.ads.common.serialization.JSONPathException;
import com.tradplus.ads.common.serialization.JSONReader;
import com.tradplus.ads.common.serialization.JSONStreamAware;
import com.tradplus.ads.common.serialization.JSONWriter;
import com.tradplus.ads.common.serialization.TypeReference;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.Feature;
import com.tradplus.ads.common.serialization.parser.JSONLexer;
import com.tradplus.ads.common.serialization.parser.JSONLexerBase;
import com.tradplus.ads.common.serialization.parser.JSONReaderScanner;
import com.tradplus.ads.common.serialization.parser.JSONScanner;
import com.tradplus.ads.common.serialization.parser.JSONToken;
import com.tradplus.ads.common.serialization.parser.ParseContext;
import com.tradplus.ads.common.serialization.parser.ParserConfig;
import com.tradplus.ads.common.serialization.parser.SymbolTable;
import com.tradplus.ads.common.serialization.parser.deserializer.AutowiredObjectDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.DefaultFieldDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.ExtraProcessable;
import com.tradplus.ads.common.serialization.parser.deserializer.ExtraProcessor;
import com.tradplus.ads.common.serialization.parser.deserializer.ExtraTypeProvider;
import com.tradplus.ads.common.serialization.parser.deserializer.FieldDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.JavaBeanDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer;
import com.tradplus.ads.common.serialization.serializer.AfterFilter;
import com.tradplus.ads.common.serialization.serializer.BeanContext;
import com.tradplus.ads.common.serialization.serializer.BeforeFilter;
import com.tradplus.ads.common.serialization.serializer.ContextObjectSerializer;
import com.tradplus.ads.common.serialization.serializer.ContextValueFilter;
import com.tradplus.ads.common.serialization.serializer.JSONSerializer;
import com.tradplus.ads.common.serialization.serializer.JavaBeanSerializer;
import com.tradplus.ads.common.serialization.serializer.LabelFilter;
import com.tradplus.ads.common.serialization.serializer.Labels;
import com.tradplus.ads.common.serialization.serializer.NameFilter;
import com.tradplus.ads.common.serialization.serializer.ObjectSerializer;
import com.tradplus.ads.common.serialization.serializer.PropertyFilter;
import com.tradplus.ads.common.serialization.serializer.PropertyPreFilter;
import com.tradplus.ads.common.serialization.serializer.SerialContext;
import com.tradplus.ads.common.serialization.serializer.SerializeBeanInfo;
import com.tradplus.ads.common.serialization.serializer.SerializeConfig;
import com.tradplus.ads.common.serialization.serializer.SerializeFilter;
import com.tradplus.ads.common.serialization.serializer.SerializeFilterable;
import com.tradplus.ads.common.serialization.serializer.SerializeWriter;
import com.tradplus.ads.common.serialization.serializer.SerializerFeature;
import com.tradplus.ads.common.serialization.serializer.ValueFilter;
import java.security.AccessController;
import java.security.ProtectionDomain;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ASMClassLoader extends ClassLoader {
    private static ProtectionDomain DOMAIN;
    private static Map<String, Class<?>> classMapping;

    static {
        classMapping = new HashMap();
        DOMAIN = (ProtectionDomain) AccessController.doPrivileged(new AnonymousClass1());
        int r3 = 0;
        Class<?>[] r1 = {JSON.class, JSONObject.class, JSONArray.class, JSONPath.class, JSONAware.class, JSONException.class, JSONPathException.class, JSONReader.class, JSONStreamAware.class, JSONWriter.class, TypeReference.class, FieldInfo.class, TypeUtils.class, IOUtils.class, IdentityHashMap.class, ParameterizedTypeImpl.class, JavaBeanInfo.class, ObjectSerializer.class, JavaBeanSerializer.class, SerializeFilterable.class, SerializeBeanInfo.class, JSONSerializer.class, SerializeWriter.class, SerializeFilter.class, Labels.class, LabelFilter.class, ContextValueFilter.class, AfterFilter.class, BeforeFilter.class, NameFilter.class, PropertyFilter.class, PropertyPreFilter.class, ValueFilter.class, SerializerFeature.class, ContextObjectSerializer.class, SerialContext.class, SerializeConfig.class, JavaBeanDeserializer.class, ParserConfig.class, DefaultJSONParser.class, JSONLexer.class, JSONLexerBase.class, ParseContext.class, JSONToken.class, SymbolTable.class, Feature.class, JSONScanner.class, JSONReaderScanner.class, AutowiredObjectDeserializer.class, ObjectDeserializer.class, ExtraProcessor.class, ExtraProcessable.class, ExtraTypeProvider.class, BeanContext.class, FieldDeserializer.class, DefaultFieldDeserializer.class};
    L3:
        if (r3 >= 56) goto L5;
        Class<?> r2 = r1[r3];
        classMapping.put(r2.getName(), r2);
        r3 = r3 + 1;
        goto L3
    }

    public ASMClassLoader() {
        super(getParentClassLoader());
    }

    public ASMClassLoader(ClassLoader r1) {
        super(r1);
    }

    static ClassLoader getParentClassLoader() {
        ClassLoader r1 = Thread.currentThread().getContextClassLoader();
        if (r1 == null) goto L7;
        r1.loadClass(JSON.class.getName());     // Catch: ClassNotFoundException -> L8
        return r1;
    L7:
        return JSON.class.getClassLoader();
    }

    public Class<?> defineClassPublic(String r7, byte[] r8, int r9, int r10) {
        return defineClass(r7, r8, r9, r10, DOMAIN);
    }

    public boolean isExternalClass(Class<?> r3) {
        ClassLoader r4 = r3.getClassLoader();
        if (r4 != null) goto L5;
        return false;
    L5:
        ClassLoader r1 = this;
    L6:
        if (r1 == null) goto L10;
        if (r1 == r4) goto L8;
        r1 = r1.getParent();
        goto L6
    L8:
        return false;
    L10:
        return true;
    }

    @Override // java.lang.ClassLoader
    protected Class<?> loadClass(String r2, boolean r3) {
        Class<?> r0 = classMapping.get(r2);
        if (r0 == null) goto L9;
        return r0;
    L9:
        return super.loadClass(r2, r3);
    L7:
        e = move-exception;
        throw e;
    }
}
