package com.tradplus.ads.common.serialization.support.config;

import com.tradplus.ads.common.serialization.parser.Feature;
import com.tradplus.ads.common.serialization.parser.ParserConfig;
import com.tradplus.ads.common.serialization.parser.deserializer.ParseProcess;
import com.tradplus.ads.common.serialization.serializer.SerializeConfig;
import com.tradplus.ads.common.serialization.serializer.SerializeFilter;
import com.tradplus.ads.common.serialization.serializer.SerializerFeature;
import com.tradplus.ads.common.serialization.util.IOUtils;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class FastJsonConfig {
    private Charset charset;
    private Map<Class<?>, SerializeFilter> classSerializeFilters;
    private String dateFormat;
    private Feature[] features;
    private ParseProcess parseProcess;
    private ParserConfig parserConfig;
    private SerializeConfig serializeConfig;
    private SerializeFilter[] serializeFilters;
    private SerializerFeature[] serializerFeatures;
    private boolean writeContentLength;

    public FastJsonConfig() {
        this.charset = IOUtils.UTF8;
        this.serializeConfig = SerializeConfig.getGlobalInstance();
        this.parserConfig = ParserConfig.getGlobalInstance();
        this.serializerFeatures = new SerializerFeature[]{SerializerFeature.BrowserSecure};
        this.serializeFilters = new SerializeFilter[0];
        this.features = new Feature[0];
        this.writeContentLength = true;
    }

    public Charset getCharset() {
        return this.charset;
    }

    public Map<Class<?>, SerializeFilter> getClassSerializeFilters() {
        return this.classSerializeFilters;
    }

    public String getDateFormat() {
        return this.dateFormat;
    }

    public Feature[] getFeatures() {
        return this.features;
    }

    public ParseProcess getParseProcess() {
        return this.parseProcess;
    }

    public ParserConfig getParserConfig() {
        return this.parserConfig;
    }

    public SerializeConfig getSerializeConfig() {
        return this.serializeConfig;
    }

    public SerializeFilter[] getSerializeFilters() {
        return this.serializeFilters;
    }

    public SerializerFeature[] getSerializerFeatures() {
        return this.serializerFeatures;
    }

    public boolean isWriteContentLength() {
        return this.writeContentLength;
    }

    public void setCharset(Charset r1) {
        this.charset = r1;
    }

    public void setClassSerializeFilters(Map<Class<?>, SerializeFilter> r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        Iterator<Map.Entry<Class<?>, SerializeFilter>> r0 = r5.entrySet().iterator();
    L6:
        if (r0.hasNext() == false) goto L8;
        Map.Entry<Class<?>, SerializeFilter> r1 = r0.next();
        this.serializeConfig.addFilter(r1.getKey(), r1.getValue());
        goto L6
    L8:
        this.classSerializeFilters = r5;
    }

    public void setDateFormat(String r1) {
        this.dateFormat = r1;
    }

    public void setFeatures(Feature... r1) {
        this.features = r1;
    }

    public void setParseProcess(ParseProcess r1) {
        this.parseProcess = r1;
    }

    public void setParserConfig(ParserConfig r1) {
        this.parserConfig = r1;
    }

    public void setSerializeConfig(SerializeConfig r1) {
        this.serializeConfig = r1;
    }

    public void setSerializeFilters(SerializeFilter... r1) {
        this.serializeFilters = r1;
    }

    public void setSerializerFeatures(SerializerFeature... r1) {
        this.serializerFeatures = r1;
    }

    public void setWriteContentLength(boolean r1) {
        this.writeContentLength = r1;
    }
}
