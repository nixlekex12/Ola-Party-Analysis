package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.util.IOUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Type;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class JSONSerializer extends SerializeFilterable {
    protected final SerializeConfig config;
    protected SerialContext context;
    private DateFormat dateFormat;
    private String dateFormatPattern;
    private String fastJsonConfigDateFormatPattern;
    private String indent;
    private int indentCount;
    protected Locale locale;
    public final SerializeWriter out;
    protected IdentityHashMap<Object, SerialContext> references;
    protected TimeZone timeZone;

    public JSONSerializer() {
        this(new SerializeWriter(), SerializeConfig.getGlobalInstance());
    }

    public JSONSerializer(SerializeConfig r2) {
        this(new SerializeWriter(), r2);
    }

    public JSONSerializer(SerializeWriter r2) {
        this(r2, SerializeConfig.getGlobalInstance());
    }

    public JSONSerializer(SerializeWriter r2, SerializeConfig r3) {
        this.indentCount = 0;
        this.indent = "\t";
        this.references = null;
        this.timeZone = JSON.defaultTimeZone;
        this.locale = JSON.defaultLocale;
        this.out = r2;
        this.config = r3;
    }

    private DateFormat generateDateFormat(String r3) {
        SimpleDateFormat r0 = new SimpleDateFormat(r3, this.locale);
        r0.setTimeZone(this.timeZone);
        return r0;
    }

    public static void write(SerializeWriter r1, Object r2) {
        new JSONSerializer(r1).write(r2);
    }

    public static void write(Writer r2, Object r3) {
        SerializeWriter r0 = new SerializeWriter();
        new JSONSerializer(r0).write(r3);     // Catch: Throwable -> L6 IOException -> L8
        r0.writeTo(r2);     // Catch: Throwable -> L6 IOException -> L8
        r0.close();
        return;
    L6:
        th = move-exception;
        r0.close();
        throw th;
    L8:
        e = move-exception;
        throw new JSONException(e.getMessage(), e);     // Catch: Throwable -> L6
    }

    public boolean checkValue(SerializeFilterable r2) {
        List<ValueFilter> r0 = this.valueFilters;
        if (r0 != null) goto L5;
    L6:
        List<ContextValueFilter> r1 = this.contextValueFilters;
        if (r1 != null) goto L9;
    L10:
        List<ValueFilter> r3 = r2.valueFilters;
        if (r3 != null) goto L13;
    L14:
        List<ContextValueFilter> r4 = r2.contextValueFilters;
        if (r4 == null) goto L19;
        if (r4.size() <= 0) goto L19;
    L20:
        return true;
    L19:
        if (this.out.writeNonStringValueAsString == true) goto L20;
        return false;
    L13:
        if (r3.size() > 0) goto L20;
    L9:
        if (r1.size() > 0) goto L20;
    L5:
        if (r0.size() > 0) goto L20;
        goto L6
    }

    public void close() {
        this.out.close();
    }

    public boolean containsReference(Object r4) {
        IdentityHashMap<Object, SerialContext> r0 = this.references;
        if (r0 != null) goto L5;
        return false;
    L5:
        SerialContext r1 = r0.get(r4);
        if (r1 != null) goto L9;
        return false;
    L9:
        if (r4 != Collections.emptyMap()) goto L11;
        return false;
    L11:
        Object r5 = r1.fieldName;
        if (r5 != null) goto L14;
    L17:
        return true;
    L14:
        if ((r5 instanceof Integer) == true) goto L17;
        if ((r5 instanceof String) == true) goto L17;
        return false;
    }

    public void decrementIdent() {
        this.indentCount--;
    }

    public SerialContext getContext() {
        return this.context;
    }

    public DateFormat getDateFormat() {
        if (this.dateFormat != null) goto L8;
        String r0 = this.dateFormatPattern;
        if (r0 == null) goto L8;
        this.dateFormat = generateDateFormat(r0);
    L8:
        return this.dateFormat;
    }

    public String getDateFormatPattern() {
        DateFormat r0 = this.dateFormat;
        if ((r0 instanceof SimpleDateFormat) == false) goto L7;
        return ((SimpleDateFormat) r0).toPattern();
    L7:
        return this.dateFormatPattern;
    }

    public String getFastJsonConfigDateFormatPattern() {
        return this.fastJsonConfigDateFormatPattern;
    }

    public int getIndentCount() {
        return this.indentCount;
    }

    public SerializeConfig getMapping() {
        return this.config;
    }

    public ObjectSerializer getObjectWriter(Class<?> r2) {
        return this.config.getObjectWriter(r2);
    }

    public SerializeWriter getWriter() {
        return this.out;
    }

    public boolean hasNameFilters(SerializeFilterable r2) {
        List<NameFilter> r0 = this.nameFilters;
        if (r0 != null) goto L5;
    L6:
        List<NameFilter> r3 = r2.nameFilters;
        if (r3 != null) goto L9;
    L11:
        return false;
    L9:
        if (r3.size() <= 0) goto L11;
    L10:
        return true;
    L5:
        if (r0.size() > 0) goto L10;
        goto L6
    }

    public boolean hasPropertyFilters(SerializeFilterable r2) {
        List<PropertyFilter> r0 = this.propertyFilters;
        if (r0 != null) goto L5;
    L6:
        List<PropertyFilter> r3 = r2.propertyFilters;
        if (r3 != null) goto L9;
    L11:
        return false;
    L9:
        if (r3.size() <= 0) goto L11;
    L10:
        return true;
    L5:
        if (r0.size() > 0) goto L10;
        goto L6
    }

    public void incrementIndent() {
        this.indentCount++;
    }

    public boolean isEnabled(SerializerFeature r2) {
        return this.out.isEnabled(r2);
    }

    public final boolean isWriteClassName(Type r2, Object r3) {
        if (this.out.isEnabled(SerializerFeature.WriteClassName) == false) goto L12;
        if (r2 == null) goto L6;
    L11:
        return true;
    L6:
        if (this.out.isEnabled(SerializerFeature.NotWriteRootClassName) == false) goto L11;
        SerialContext r4 = this.context;
        if (r4 == null) goto L12;
        if (r4.parent != null) goto L11;
    L12:
        return false;
    }

    public void jsonCfg(SerializerFeature r2, boolean r3) {
        this.out.jsonCfg(r2, r3);
    }

    public void popContext() {
        SerialContext r0 = this.context;
        if (r0 == null) goto L6;
        this.context = r0.parent;
        return;
    }

    public void println() {
        this.out.write(10);
        int r0 = 0;
    L4:
        if (r0 >= this.indentCount) goto L6;
        this.out.write(this.indent);
        r0 = r0 + 1;
        goto L4
    }

    public void setContext(SerialContext r1) {
        this.context = r1;
    }

    public void setContext(SerialContext r7, Object r8, Object r9, int r10) {
        setContext(r7, r8, r9, r10, 0);
    }

    public void setContext(SerialContext r8, Object r9, Object r10, int r11, int r12) {
        if (this.out.disableCircularReferenceDetect == false) goto L5;
        return;
    L5:
        this.context = new SerialContext(r8, r9, r10, r11, r12);
        if (this.references != null) goto L8;
        this.references = new IdentityHashMap();
    L8:
        this.references.put(r9, this.context);
    }

    public void setContext(Object r3, Object r4) {
        setContext(this.context, r3, r4, 0);
    }

    public void setDateFormat(String r1) {
        this.dateFormatPattern = r1;
        if (this.dateFormat == null) goto L6;
        this.dateFormat = null;
        return;
    }

    public void setDateFormat(DateFormat r1) {
        this.dateFormat = r1;
        if (this.dateFormatPattern == null) goto L6;
        this.dateFormatPattern = null;
        return;
    }

    public void setFastJsonConfigDateFormatPattern(String r1) {
        this.fastJsonConfigDateFormatPattern = r1;
    }

    public String toString() {
        return this.out.toString();
    }

    public final void write(Object r8) {
        if (r8 != null) goto L11;
        this.out.writeNull();
        return;
    L11:
        getObjectWriter(r8.getClass()).write(this, r8, null, null, 0);     // Catch: IOException -> L8
        return;
    L8:
        e = move-exception;
        throw new JSONException(e.getMessage(), e);
    }

    public final void write(String r2) {
        StringCodec.instance.write(this, r2);
    }

    public final void writeAs(Object r7, Class r8) {
        if (r7 != null) goto L11;
        this.out.writeNull();
        return;
    L11:
        getObjectWriter(r8).write(this, r7, null, null, 0);     // Catch: IOException -> L8
        return;
    L8:
        e = move-exception;
        throw new JSONException(e.getMessage(), e);
    }

    protected final void writeKeyValue(char r2, String r3, Object r4) {
        if (r2 == 0) goto L4;
        this.out.write(r2);
    L4:
        this.out.writeFieldName(r3);
        write(r4);
    }

    public void writeNull() {
        this.out.writeNull();
    }

    public void writeReference(Object r3) {
        SerialContext r0 = this.context;
        if (r3 != r0.object) goto L7;
        SerializeWriter r4 = this.out;
        String r1 = "{\"$ref\":\"@\"}";
    L5:
        r4.write(r1);
        return;
    L7:
        SerialContext r2 = r0.parent;
        if (r2 == null) goto L12;
        if (r3 != r2.object) goto L12;
        r4 = this.out;
        r1 = "{\"$ref\":\"..\"}";
    L12:
        SerialContext r5 = r0.parent;
        if (r5 == null) goto L15;
        r0 = r5;
        goto L12
    L15:
        if (r3 != r0.object) goto L17;
        SerializeWriter r6 = this.out;
        String r7 = "{\"$ref\":\"$\"}";
    L18:
        r6.write(r7);
        return;
    L17:
        this.out.write("{\"$ref\":\"");
        String r8 = this.references.get(r3).toString();
        this.out.write(r8);
        r6 = this.out;
        r7 = "\"}";
        goto L18
    }

    public final void writeWithFieldName(Object r3, Object r4) {
        writeWithFieldName(r3, r4, null, 0);
    }

    public final void writeWithFieldName(Object r8, Object r9, Type r10, int r11) {
        if (r8 != null) goto L5;
        this.out.writeNull();     // Catch: IOException -> L7
        return;
    L5:
        getObjectWriter(r8.getClass()).write(this, r8, r9, r10, r11);     // Catch: IOException -> L7
        return;
    L7:
        e = move-exception;
        throw new JSONException(e.getMessage(), e);
    }

    public final void writeWithFormat(Object r6, String r7) {
        if ((r6 instanceof Date) == false) goto L26;
        if ("unixtime".equals(r7) == false) goto L9;
        long r8 = ((Date) r6).getTime() / 1000;
        this.out.writeInt((int) r8);
        return;
    L9:
        if ("millis".equals(r7) == false) goto L12;
        this.out.writeLong(((Date) r6).getTime());
        return;
    L12:
        DateFormat r0 = getDateFormat();
        if (r0 != null) goto L23;
        if (r7 != null) goto L66;
        String r9 = this.fastJsonConfigDateFormatPattern;
        if (r9 != null) goto L22;
        r9 = JSON.DEFFAULT_DATE_FORMAT;
    L22:
        r0 = generateDateFormat(r9);
        goto L23
    L66:
        r0 = generateDateFormat(r7);     // Catch: IllegalArgumentException -> L17
    L17:
        r9 = r7.replaceAll("T", "'T'");
    L23:
        String r10 = r0.format((Date) r6);
        this.out.writeString(r10);
        return;
    L26:
        if ((r6 instanceof byte[]) == false) goto L52;
        byte[] r11 = (byte[]) r6;
        if ("gzip".equals(r7) == false) goto L30;
    L36:
        GZIPOutputStream r12 = null;
        ByteArrayOutputStream r1 = new ByteArrayOutputStream();     // Catch: Throwable -> L44 IOException -> L46
        if (r11.length >= 512) goto L40;
        GZIPOutputStream r2 = new GZIPOutputStream(r1, r11.length);     // Catch: Throwable -> L44 IOException -> L46
    L41:
        r12 = r2;
        r12.write(r11);     // Catch: Throwable -> L44 IOException -> L46
        r12.finish();     // Catch: Throwable -> L44 IOException -> L46
        this.out.writeByteArray(r1.toByteArray());     // Catch: Throwable -> L44 IOException -> L46
        IOUtils.close(r12);
        return;
    L40:
        r2 = new GZIPOutputStream(r1);     // Catch: Throwable -> L44 IOException -> L46
    L44:
        th = move-exception;
        IOUtils.close(r12);
        throw th;
    L46:
        e = move-exception;
        throw new JSONException("write gzipBytes error", e);     // Catch: Throwable -> L44
    L30:
        if ("gzip,base64".equals(r7) == true) goto L36;
        if ("hex".equals(r7) == false) goto L35;
        this.out.writeHex(r11);
        return;
    L35:
        this.out.writeByteArray(r11);
        return;
    L52:
        if ((r6 instanceof Collection) == false) goto L62;
        Collection r13 = (Collection) r6;
        Iterator r3 = r13.iterator();
        this.out.write(91);
        int r4 = 0;
    L55:
        if (r4 >= r13.size()) goto L60;
        Object r5 = r3.next();
        if (r4 == 0) goto L59;
        this.out.write(44);
    L59:
        writeWithFormat(r5, r7);
        r4 = r4 + 1;
        goto L55
    L60:
        this.out.write(93);
        return;
    L62:
        write(r6);
    }
}
