package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.annotation.JSONField;
import com.tradplus.ads.common.serialization.annotation.JSONType;
import com.tradplus.ads.common.serialization.util.FieldInfo;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public class FieldSerializer implements Comparable<FieldSerializer> {
    protected boolean browserCompatible;
    protected boolean disableCircularReferenceDetect;
    private final String double_quoted_fieldPrefix;
    protected int features;
    protected BeanContext fieldContext;
    public final FieldInfo fieldInfo;
    private String format;
    protected boolean persistenceXToMany;
    private RuntimeSerializerInfo runtimeInfo;
    protected boolean serializeUsing;
    private String single_quoted_fieldPrefix;
    private String un_quoted_fieldPrefix;
    protected boolean writeEnumUsingName;
    protected boolean writeEnumUsingToString;
    protected final boolean writeNull;

    static class RuntimeSerializerInfo {
        final ObjectSerializer fieldSerializer;
        final Class<?> runtimeFieldClass;

        public RuntimeSerializerInfo(ObjectSerializer r1, Class<?> r2) {
            this.fieldSerializer = r1;
            this.runtimeFieldClass = r2;
        }
    }

    public FieldSerializer(Class<?> r9, FieldInfo r10) {
        boolean r0 = false;
        this.writeEnumUsingToString = false;
        this.writeEnumUsingName = false;
        this.disableCircularReferenceDetect = false;
        this.serializeUsing = false;
        this.persistenceXToMany = false;
        this.fieldInfo = r10;
        this.fieldContext = new BeanContext(r9, r10);
        if (r9 == null) goto L24;
        JSONType r11 = (JSONType) TypeUtils.getAnnotation(r9, JSONType.class);
        if (r11 == null) goto L24;
        SerializerFeature[] r12 = r11.serialzeFeatures();
        int r2 = r12.length;
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L24;
        SerializerFeature r4 = r12[r3];
        if (r4 != SerializerFeature.WriteEnumUsingToString) goto L12;
        this.writeEnumUsingToString = true;
    L23:
        r3 = r3 + 1;
        goto L7
    L12:
        if (r4 != SerializerFeature.WriteEnumUsingName) goto L15;
        this.writeEnumUsingName = true;
        goto L23
    L15:
        if (r4 != SerializerFeature.DisableCircularReferenceDetect) goto L17;
        this.disableCircularReferenceDetect = true;
        goto L23
    L17:
        SerializerFeature r5 = SerializerFeature.BrowserCompatible;
        if (r4 != r5) goto L20;
        this.features |= r5.mask;
        this.browserCompatible = true;
        goto L23
    L20:
        SerializerFeature r6 = SerializerFeature.WriteMapNullValue;
        if (r4 != r6) goto L23;
        this.features |= r6.mask;
    L24:
        r10.setAccessible();
        this.double_quoted_fieldPrefix = '\"' + r10.name + "\":";
        JSONField r13 = r10.getAnnotation();
        if (r13 == null) goto L52;
        SerializerFeature[] r7 = r13.serialzeFeatures();
        int r8 = r7.length;
        int r14 = 0;
    L27:
        if (r14 >= r8) goto L32;
        if ((r7[r14].getMask() & SerializerFeature.WRITE_MAP_NULL_FEATURES) != 0) goto L30;
        r14 = r14 + 1;
        goto L27
    L30:
        boolean r15 = true;
    L33:
        String r16 = r13.format();
        this.format = r16;
        if (r16.trim().length() != 0) goto L36;
        this.format = null;
    L36:
        SerializerFeature[] r17 = r13.serialzeFeatures();
        int r18 = r17.length;
        int r19 = 0;
    L37:
        if (r19 >= r18) goto L51;
        SerializerFeature r20 = r17[r19];
        if (r20 != SerializerFeature.WriteEnumUsingToString) goto L42;
        this.writeEnumUsingToString = true;
    L50:
        r19 = r19 + 1;
        goto L37
    L42:
        if (r20 != SerializerFeature.WriteEnumUsingName) goto L45;
        this.writeEnumUsingName = true;
        goto L50
    L45:
        if (r20 != SerializerFeature.DisableCircularReferenceDetect) goto L48;
        this.disableCircularReferenceDetect = true;
        goto L50
    L48:
        if (r20 != SerializerFeature.BrowserCompatible) goto L50;
        this.browserCompatible = true;
        goto L50
    L51:
        this.features = SerializerFeature.of(r13.serialzeFeatures()) | this.features;
    L53:
        this.writeNull = r15;
        if (TypeUtils.isAnnotationPresentOneToMany(r10.method) == false) goto L56;
    L57:
        r0 = true;
    L58:
        this.persistenceXToMany = r0;
        return;
    L56:
        if (TypeUtils.isAnnotationPresentManyToMany(r10.method) == false) goto L58;
    L32:
        r15 = false;
        goto L33
    L52:
        r15 = false;
        goto L53
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(FieldSerializer r2) {
        return this.fieldInfo.compareTo2(r2.fieldInfo);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(FieldSerializer r1) {
        return compareTo2(r1);
    }

    public Object getPropertyValue(Object r4) {
        Object r5 = this.fieldInfo.get(r4);
        if (this.format == null) goto L11;
        if (r5 == null) goto L12;
        Class<?> r0 = this.fieldInfo.fieldClass;
        if (r0 != Date.class) goto L8;
    L9:
        SimpleDateFormat r1 = new SimpleDateFormat(this.format, JSON.defaultLocale);
        r1.setTimeZone(JSON.defaultTimeZone);
        return r1.format(r5);
    L8:
        if (r0 == java.sql.Date.class) goto L9;
        return r5;
    L12:
        return r5;
    L11:
        return r5;
    }

    public Object getPropertyValueDirect(Object r2) {
        Object r3 = this.fieldInfo.get(r2);
        if (this.persistenceXToMany == true) goto L5;
        return r3;
    L5:
        if (TypeUtils.isHibernateInitialized(r3) == true) goto L9;
        return null;
    L9:
        return r3;
    }

    public void writePrefix(JSONSerializer r4) {
        SerializeWriter r5 = r4.out;
        if (r5.quoteFieldNames == false) goto L12;
        if (SerializerFeature.isEnabled(r5.features, this.fieldInfo.serialzeFeatures, SerializerFeature.UseSingleQuotes) == true) goto L7;
        String r0 = this.double_quoted_fieldPrefix;
    L15:
        r5.write(r0);
        return;
    L7:
        if (this.single_quoted_fieldPrefix != null) goto L9;
        this.single_quoted_fieldPrefix = '\'' + this.fieldInfo.name + "':";
    L9:
        r0 = this.single_quoted_fieldPrefix;
        goto L15
    L12:
        if (this.un_quoted_fieldPrefix != null) goto L14;
        this.un_quoted_fieldPrefix = this.fieldInfo.name + ":";
    L14:
        r0 = this.un_quoted_fieldPrefix;
        goto L15
    }

    public void writeValue(JSONSerializer r13, Object r14) {
        if (this.runtimeInfo != null) goto L47;
        if (r14 != null) goto L26;
        Class<?> r4 = this.fieldInfo.fieldClass;
        if (r4 != Byte.TYPE) goto L9;
        r4 = Byte.class;
    L27:
        ObjectSerializer r5 = null;
        JSONField r6 = this.fieldInfo.getAnnotation();
        if (r6 == null) goto L33;
        if (r6.serializeUsing() == Void.class) goto L33;
        ObjectSerializer r0 = (ObjectSerializer) r6.serializeUsing().newInstance();
        this.serializeUsing = true;
    L46:
        this.runtimeInfo = new RuntimeSerializerInfo(r0, r4);
    L33:
        if (this.format != null) goto L35;
    L43:
        if (r5 != null) goto L45;
        r0 = r13.getObjectWriter(r4);
        goto L46
    L45:
        r0 = r5;
        goto L46
    L35:
        if (r4 == Double.TYPE) goto L42;
        if (r4 == Double.class) goto L42;
        if (r4 == Float.TYPE) goto L41;
        if (r4 != Float.class) goto L43;
    L41:
        r5 = new FloatCodec(this.format);
    L42:
        r5 = new DoubleSerializer(this.format);
        goto L43
    L9:
        if (r4 != Short.TYPE) goto L12;
        r4 = Short.class;
        goto L27
    L12:
        if (r4 != Integer.TYPE) goto L15;
        r4 = Integer.class;
        goto L27
    L15:
        if (r4 != Long.TYPE) goto L18;
        r4 = Long.class;
        goto L27
    L18:
        if (r4 != Float.TYPE) goto L21;
        r4 = Float.class;
        goto L27
    L21:
        if (r4 != Double.TYPE) goto L24;
        r4 = Double.class;
        goto L27
    L24:
        if (r4 != Boolean.TYPE) goto L27;
        r4 = Boolean.class;
        goto L27
    L26:
        r4 = r14.getClass();
    L47:
        RuntimeSerializerInfo r1 = this.runtimeInfo;
        if (this.disableCircularReferenceDetect == false) goto L50;
        int r3 = this.fieldInfo.serialzeFeatures | SerializerFeature.DisableCircularReferenceDetect.mask;
    L51:
        int r10 = r3 | this.features;
        if (r14 != null) goto L86;
        SerializeWriter r15 = r13.out;
        if (this.fieldInfo.fieldClass == Object.class) goto L56;
    L59:
        Class<?> r2 = r1.runtimeFieldClass;
        if (Number.class.isAssignableFrom(r2) == false) goto L64;
        r15.writeNull(this.features, SerializerFeature.WriteNullNumberAsZero.mask);
        return;
    L64:
        if (String.class != r2) goto L67;
        r15.writeNull(this.features, SerializerFeature.WriteNullStringAsEmpty.mask);
        return;
    L67:
        if (Boolean.class != r2) goto L71;
        r15.writeNull(this.features, SerializerFeature.WriteNullBooleanAsFalse.mask);
        return;
    L71:
        if (Collection.class.isAssignableFrom(r2) == false) goto L73;
    L83:
        r15.writeNull(this.features, SerializerFeature.WriteNullListAsEmpty.mask);
        return;
    L73:
        if (r2.isArray() == true) goto L83;
        ObjectSerializer r7 = r1.fieldSerializer;
        if (r15.isEnabled(SerializerFeature.WRITE_MAP_NULL_FEATURES) == true) goto L78;
    L81:
        FieldInfo r16 = this.fieldInfo;
        r7.write(r13, null, r16.name, r16.fieldType, r10);
        return;
    L78:
        if ((r7 instanceof JavaBeanSerializer) == false) goto L81;
        r15.writeNull();
        return;
    L56:
        if (r15.isEnabled(SerializerFeature.WRITE_MAP_NULL_FEATURES) == false) goto L59;
        r15.writeNull();
        return;
    L86:
        if (this.fieldInfo.isEnum == true) goto L88;
    L95:
        Class<?> r8 = r14.getClass();
        if (r8 != r1.runtimeFieldClass) goto L98;
    L101:
        ObjectSerializer r9 = r1.fieldSerializer;
    L102:
        ObjectSerializer r11 = r9;
        String r12 = this.format;
        if (r12 != null) goto L105;
    L113:
        FieldInfo r17 = this.fieldInfo;
        if (r17.unwrapped == false) goto L124;
        if ((r11 instanceof JavaBeanSerializer) == false) goto L120;
        ((JavaBeanSerializer) r11).write(r13, r14, r17.name, r17.fieldType, r10, true);
        return;
    L120:
        if ((r11 instanceof MapSerializer) == false) goto L124;
        ((MapSerializer) r11).write(r13, r14, r17.name, r17.fieldType, r10, true);
        return;
    L124:
        if ((this.features & SerializerFeature.WriteClassName.mask) == 0) goto L132;
        if (r8 == r17.fieldClass) goto L132;
        if ((r11 instanceof JavaBeanSerializer) == false) goto L132;
        ((JavaBeanSerializer) r11).write(r13, r14, r17.name, r17.fieldType, r10, false);
        return;
    L132:
        if (this.browserCompatible == false) goto L142;
        Class<?> r18 = r17.fieldClass;
        if (r18 == Long.TYPE) goto L136;
        if (r18 != Long.class) goto L142;
    L136:
        long r19 = ((Long) r14).longValue();
        if (r19 <= 9007199254740991L) goto L139;
    L140:
        r13.getWriter().writeString(Long.toString(r19));
        return;
    L139:
        if (r19 < (-9007199254740991L)) goto L140;
    L142:
        FieldInfo r20 = this.fieldInfo;
        r11.write(r13, r14, r20.name, r20.fieldType, r10);
        return;
    L105:
        if ((r11 instanceof DoubleSerializer) == true) goto L113;
        if ((r11 instanceof FloatCodec) == true) goto L113;
        if ((r11 instanceof ContextObjectSerializer) == false) goto L111;
        ((ContextObjectSerializer) r11).write(r13, r14, this.fieldContext);
        return;
    L111:
        r13.writeWithFormat(r14, r12);
        return;
    L98:
        if (this.serializeUsing == true) goto L101;
        r9 = r13.getObjectWriter(r8);
        goto L102
    L88:
        if (this.writeEnumUsingName == false) goto L92;
        r13.out.writeString(((Enum) r14).name());
        return;
    L92:
        if (this.writeEnumUsingToString == false) goto L95;
        r13.out.writeString(((Enum) r14).toString());
        return;
    L50:
        r3 = this.fieldInfo.serialzeFeatures;
        goto L51
    }
}
