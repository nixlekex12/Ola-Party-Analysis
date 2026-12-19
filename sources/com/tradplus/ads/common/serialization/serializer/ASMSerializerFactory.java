package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.annotation.JSONField;
import com.tradplus.ads.common.serialization.annotation.JSONType;
import com.tradplus.ads.common.serialization.asm.ClassWriter;
import com.tradplus.ads.common.serialization.asm.FieldWriter;
import com.tradplus.ads.common.serialization.asm.Label;
import com.tradplus.ads.common.serialization.asm.MethodVisitor;
import com.tradplus.ads.common.serialization.asm.MethodWriter;
import com.tradplus.ads.common.serialization.asm.Opcodes;
import com.tradplus.ads.common.serialization.asm.Type;
import com.tradplus.ads.common.serialization.parser.ParserConfig;
import com.tradplus.ads.common.serialization.util.ASMClassLoader;
import com.tradplus.ads.common.serialization.util.ASMUtils;
import com.tradplus.ads.common.serialization.util.FieldInfo;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class ASMSerializerFactory implements Opcodes {
    static final String JSONSerializer = null;
    static final String JavaBeanSerializer = null;
    static final String JavaBeanSerializer_desc = null;
    static final String ObjectSerializer = null;
    static final String ObjectSerializer_desc = null;
    static final String SerialContext_desc = null;
    static final String SerializeFilterable_desc = null;
    static final String SerializeWriter = null;
    static final String SerializeWriter_desc = null;
    protected final ASMClassLoader classLoader;
    private final AtomicLong seed;

    static class Context {
        static int fieldName = 6;
        static int original = 7;
        static int processValue = 8;
        private final SerializeBeanInfo beanInfo;
        private final String className;
        private final FieldInfo[] getters;
        private final boolean nonContext;
        private int variantIndex;
        private Map<String, Integer> variants;
        private final boolean writeDirect;

        static {
        }

        public Context(FieldInfo[] r2, SerializeBeanInfo r3, String r4, boolean r5, boolean r6) {
            this.variants = new HashMap();
            this.variantIndex = 9;
            this.getters = r2;
            this.className = r4;
            this.beanInfo = r3;
            this.writeDirect = r5;
            if (r6 == false) goto L5;
        L8:
            boolean r7 = true;
        L9:
            this.nonContext = r7;
            return;
        L5:
            if (r3.beanType.isEnum() == true) goto L8;
            r7 = false;
            goto L9
        }

        static /* synthetic */ boolean access$000(Context r0) {
            return r0.writeDirect;
        }

        static /* synthetic */ int access$100(Context r0) {
            return r0.variantIndex;
        }

        static /* synthetic */ boolean access$200(Context r0) {
            return r0.nonContext;
        }

        static /* synthetic */ String access$300(Context r0) {
            return r0.className;
        }

        static /* synthetic */ SerializeBeanInfo access$400(Context r0) {
            return r0.beanInfo;
        }

        public int getFieldOrinal(String r4) {
            int r0 = this.getters.length;
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L8;
            if (this.getters[r1].name.equals(r4) == true) goto L12;
            r1 = r1 + 1;
            goto L3
        L12:
            return r1;
        L8:
            return -1;
        }

        public int var(String r4) {
            if (this.variants.get(r4) != null) goto L6;
            Map<String, Integer> r0 = this.variants;
            int r1 = this.variantIndex;
            this.variantIndex = r1 + 1;
            r0.put(r4, Integer.valueOf(r1));
        L6:
            return this.variants.get(r4).intValue();
        }

        public int var(String r3, int r4) {
            if (this.variants.get(r3) != null) goto L6;
            this.variants.put(r3, Integer.valueOf(this.variantIndex));
            this.variantIndex += r4;
        L6:
            return this.variants.get(r3).intValue();
        }
    }

    static {
        JSONSerializer = ASMUtils.type(JSONSerializer.class);
        String r1 = ASMUtils.type(ObjectSerializer.class);
        ObjectSerializer = r1;
        ObjectSerializer_desc = "L" + r1 + ";";
        String r2 = ASMUtils.type(SerializeWriter.class);
        SerializeWriter = r2;
        SerializeWriter_desc = "L" + r2 + ";";
        JavaBeanSerializer = ASMUtils.type(JavaBeanSerializer.class);
        JavaBeanSerializer_desc = "L" + ASMUtils.type(JavaBeanSerializer.class) + ";";
        SerialContext_desc = ASMUtils.desc(SerialContext.class);
        SerializeFilterable_desc = ASMUtils.desc(SerializeFilterable.class);
    }

    public ASMSerializerFactory() {
        this.classLoader = new ASMClassLoader();
        this.seed = new AtomicLong();
    }

    private void _after(MethodVisitor r6, Context r7) {
        r6.visitVarInsn(25, 0);
        r6.visitVarInsn(25, 1);
        r6.visitVarInsn(25, 2);
        r6.visitVarInsn(21, r7.var("seperator"));
        r6.visitMethodInsn(182, JavaBeanSerializer, "writeAfter", "(L" + JSONSerializer + ";Ljava/lang/Object;C)C");
        r6.visitVarInsn(54, r7.var("seperator"));
    }

    private void _apply(MethodVisitor r7, FieldInfo r8, Context r9) {
        Class<?> r10 = r8.fieldClass;
        r7.visitVarInsn(25, 0);
        r7.visitVarInsn(25, 1);
        r7.visitVarInsn(25, 2);
        r7.visitVarInsn(25, Context.fieldName);
        if (r10 != Byte.TYPE) goto L7;
        r7.visitVarInsn(21, r9.var("byte"));
        String r11 = "java/lang/Byte";
        String r12 = "(B)Ljava/lang/Byte;";
    L5:
        r7.visitMethodInsn(184, r11, "valueOf", r12);
    L41:
        r7.visitMethodInsn(182, JavaBeanSerializer, "apply", "(L" + JSONSerializer + ";Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Z");
        return;
    L7:
        if (r10 != Short.TYPE) goto L10;
        r7.visitVarInsn(21, r9.var("short"));
        r11 = "java/lang/Short";
        r12 = "(S)Ljava/lang/Short;";
        goto L5
    L10:
        if (r10 != Integer.TYPE) goto L13;
        r7.visitVarInsn(21, r9.var("int"));
        r11 = "java/lang/Integer";
        r12 = "(I)Ljava/lang/Integer;";
        goto L5
    L13:
        if (r10 != Character.TYPE) goto L16;
        r7.visitVarInsn(21, r9.var("char"));
        r11 = "java/lang/Character";
        r12 = "(C)Ljava/lang/Character;";
        goto L5
    L16:
        if (r10 != Long.TYPE) goto L19;
        r7.visitVarInsn(22, r9.var("long", 2));
        r11 = "java/lang/Long";
        r12 = "(J)Ljava/lang/Long;";
        goto L5
    L19:
        if (r10 != Float.TYPE) goto L22;
        r7.visitVarInsn(23, r9.var("float"));
        r11 = "java/lang/Float";
        r12 = "(F)Ljava/lang/Float;";
        goto L5
    L22:
        if (r10 != Double.TYPE) goto L25;
        r7.visitVarInsn(24, r9.var("double", 2));
        r11 = "java/lang/Double";
        r12 = "(D)Ljava/lang/Double;";
        goto L5
    L25:
        if (r10 != Boolean.TYPE) goto L28;
        r7.visitVarInsn(21, r9.var("boolean"));
        r11 = "java/lang/Boolean";
        r12 = "(Z)Ljava/lang/Boolean;";
        goto L5
    L28:
        if (r10 != BigDecimal.class) goto L32;
        String r13 = "decimal";
    L30:
        r7.visitVarInsn(25, r9.var(r13));
        goto L41
    L32:
        if (r10 != String.class) goto L35;
        r13 = "string";
        goto L30
    L35:
        if (r10.isEnum() == false) goto L38;
        r13 = "enum";
        goto L30
    L38:
        if (List.class.isAssignableFrom(r10) == false) goto L40;
        r13 = "list";
        goto L30
    L40:
        r13 = "object";
        goto L30
    }

    private void _before(MethodVisitor r6, Context r7) {
        r6.visitVarInsn(25, 0);
        r6.visitVarInsn(25, 1);
        r6.visitVarInsn(25, 2);
        r6.visitVarInsn(21, r7.var("seperator"));
        r6.visitMethodInsn(182, JavaBeanSerializer, "writeBefore", "(L" + JSONSerializer + ";Ljava/lang/Object;C)C");
        r6.visitVarInsn(54, r7.var("seperator"));
    }

    private void _decimal(Class<?> r6, MethodVisitor r7, FieldInfo r8, Context r9) {
        Label r10 = new Label();
        _nameApply(r7, r8, r9, r10);
        _get(r7, r9, r8);
        r7.visitVarInsn(58, r9.var("decimal"));
        _filters(r7, r8, r9, r10);
        Label r1 = new Label();
        Label r2 = new Label();
        Label r3 = new Label();
        r7.visitLabel(r1);
        r7.visitVarInsn(25, r9.var("decimal"));
        r7.visitJumpInsn(199, r2);
        _if_write_null(r7, r8, r9);
        r7.visitJumpInsn(167, r3);
        r7.visitLabel(r2);
        r7.visitVarInsn(25, r9.var("out"));
        r7.visitVarInsn(21, r9.var("seperator"));
        r7.visitVarInsn(25, Context.fieldName);
        r7.visitVarInsn(25, r9.var("decimal"));
        r7.visitMethodInsn(182, SerializeWriter, "writeFieldValue", "(CLjava/lang/String;Ljava/math/BigDecimal;)V");
        _seperator(r7, r9);
        r7.visitJumpInsn(167, r3);
        r7.visitLabel(r3);
        r7.visitLabel(r10);
    }

    private void _double(Class<?> r5, MethodVisitor r6, FieldInfo r7, Context r8) {
        Label r9 = new Label();
        _nameApply(r6, r7, r8, r9);
        _get(r6, r8, r7);
        r6.visitVarInsn(57, r8.var("double", 2));
        _filters(r6, r7, r8, r9);
        r6.visitVarInsn(25, r8.var("out"));
        r6.visitVarInsn(21, r8.var("seperator"));
        r6.visitVarInsn(25, Context.fieldName);
        r6.visitVarInsn(24, r8.var("double", 2));
        r6.visitMethodInsn(182, SerializeWriter, "writeFieldValue", "(CLjava/lang/String;D)V");
        _seperator(r6, r8);
        r6.visitLabel(r9);
    }

    private void _enum(Class<?> r10, MethodVisitor r11, FieldInfo r12, Context r13) {
        Label r14 = new Label();
        Label r0 = new Label();
        Label r1 = new Label();
        _nameApply(r11, r12, r13, r1);
        _get(r11, r13, r12);
        r11.visitTypeInsn(192, "java/lang/Enum");
        r11.visitVarInsn(58, r13.var("enum"));
        _filters(r11, r12, r13, r1);
        r11.visitVarInsn(25, r13.var("enum"));
        r11.visitJumpInsn(199, r14);
        _if_write_null(r11, r12, r13);
        r11.visitJumpInsn(167, r0);
        r11.visitLabel(r14);
        if (Context.access$000(r13) == false) goto L5;
        r11.visitVarInsn(25, r13.var("out"));
        r11.visitVarInsn(21, r13.var("seperator"));
        r11.visitVarInsn(25, Context.fieldName);
        r11.visitVarInsn(25, r13.var("enum"));
        r11.visitMethodInsn(182, "java/lang/Enum", "name", "()Ljava/lang/String;");
        String r15 = SerializeWriter;
        String r16 = "writeFieldValueStringWithDoubleQuote";
        String r2 = "(CLjava/lang/String;Ljava/lang/String;)V";
    L6:
        r11.visitMethodInsn(182, r15, r16, r2);
        _seperator(r11, r13);
        r11.visitLabel(r0);
        r11.visitLabel(r1);
        return;
    L5:
        r11.visitVarInsn(25, r13.var("out"));
        r11.visitVarInsn(21, r13.var("seperator"));
        String r17 = SerializeWriter;
        r11.visitMethodInsn(182, r17, "write", "(I)V");
        r11.visitVarInsn(25, r13.var("out"));
        r11.visitVarInsn(25, Context.fieldName);
        r11.visitInsn(3);
        r11.visitMethodInsn(182, r17, "writeFieldName", "(Ljava/lang/String;Z)V");
        r11.visitVarInsn(25, 1);
        r11.visitVarInsn(25, r13.var("enum"));
        r11.visitVarInsn(25, Context.fieldName);
        r11.visitLdcInsn(Type.getType(ASMUtils.desc(r12.fieldClass)));
        r11.visitLdcInsn(Integer.valueOf(r12.serialzeFeatures));
        r15 = JSONSerializer;
        r16 = "writeWithFieldName";
        r2 = "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V";
        goto L6
    }

    private void _filters(MethodVisitor r5, FieldInfo r6, Context r7, Label r8) {
        if (r6.fieldTransient == false) goto L5;
        r5.visitVarInsn(25, r7.var("out"));
        r5.visitLdcInsn(Integer.valueOf(SerializerFeature.SkipTransientField.mask));
        r5.visitMethodInsn(182, SerializeWriter, "isEnabled", "(I)Z");
        r5.visitJumpInsn(154, r8);
    L5:
        _notWriteDefault(r5, r6, r7, r8);
        if (Context.access$000(r7) == false) goto L8;
        return;
    L8:
        _apply(r5, r6, r7);
        r5.visitJumpInsn(153, r8);
        _processKey(r5, r6, r7);
        _processValue(r5, r6, r7, r8);
    }

    private void _float(Class<?> r4, MethodVisitor r5, FieldInfo r6, Context r7) {
        Label r8 = new Label();
        _nameApply(r5, r6, r7, r8);
        _get(r5, r7, r6);
        r5.visitVarInsn(56, r7.var("float"));
        _filters(r5, r6, r7, r8);
        r5.visitVarInsn(25, r7.var("out"));
        r5.visitVarInsn(21, r7.var("seperator"));
        r5.visitVarInsn(25, Context.fieldName);
        r5.visitVarInsn(23, r7.var("float"));
        r5.visitMethodInsn(182, SerializeWriter, "writeFieldValue", "(CLjava/lang/String;F)V");
        _seperator(r5, r7);
        r5.visitLabel(r8);
    }

    private void _get(MethodVisitor r5, Context r6, FieldInfo r7) {
        Method r0 = r7.method;
        r5.visitVarInsn(25, r6.var("entity"));
        if (r0 == null) goto L11;
        Class<?> r8 = r0.getDeclaringClass();
        if (r8.isInterface() == false) goto L7;
        int r1 = 185;
    L8:
        r5.visitMethodInsn(r1, ASMUtils.type(r8), r0.getName(), ASMUtils.desc(r0));
        if (r0.getReturnType().equals(r7.fieldClass) == true) goto L15;
    L13:
        r5.visitTypeInsn(192, ASMUtils.type(r7.fieldClass));
        return;
    L15:
        return;
    L7:
        r1 = 182;
        goto L8
    L11:
        Field r9 = r7.field;
        r5.visitFieldInsn(180, ASMUtils.type(r7.declaringClass), r9.getName(), ASMUtils.desc(r9.getType()));
        if (r9.getType().equals(r7.fieldClass) == false) goto L13;
    }

    private void _getFieldSer(Context r11, MethodVisitor r12, FieldInfo r13) {
        Label r0 = new Label();
        r12.visitVarInsn(25, 0);
        String r3 = Context.access$300(r11);
        String r4 = r13.name + "_asm_ser_";
        String r6 = ObjectSerializer_desc;
        r12.visitFieldInsn(180, r3, r4, r6);
        r12.visitJumpInsn(199, r0);
        r12.visitVarInsn(25, 0);
        r12.visitVarInsn(25, 1);
        r12.visitLdcInsn(Type.getType(ASMUtils.desc(r13.fieldClass)));
        r12.visitMethodInsn(182, JSONSerializer, "getObjectWriter", "(Ljava/lang/Class;)" + r6);
        r12.visitFieldInsn(181, Context.access$300(r11), r13.name + "_asm_ser_", r6);
        r12.visitLabel(r0);
        r12.visitVarInsn(25, 0);
        r12.visitFieldInsn(180, Context.access$300(r11), r13.name + "_asm_ser_", r6);
    }

    private void _getListFieldItemSer(Context r10, MethodVisitor r11, FieldInfo r12, Class<?> r13) {
        Label r0 = new Label();
        r11.visitVarInsn(25, 0);
        String r3 = Context.access$300(r10);
        String r4 = r12.name + "_asm_list_item_ser_";
        String r6 = ObjectSerializer_desc;
        r11.visitFieldInsn(180, r3, r4, r6);
        r11.visitJumpInsn(199, r0);
        r11.visitVarInsn(25, 0);
        r11.visitVarInsn(25, 1);
        r11.visitLdcInsn(Type.getType(ASMUtils.desc(r13)));
        r11.visitMethodInsn(182, JSONSerializer, "getObjectWriter", "(Ljava/lang/Class;)" + r6);
        r11.visitFieldInsn(181, Context.access$300(r10), r12.name + "_asm_list_item_ser_", r6);
        r11.visitLabel(r0);
        r11.visitVarInsn(25, 0);
        r11.visitFieldInsn(180, Context.access$300(r10), r12.name + "_asm_list_item_ser_", r6);
    }

    private void _if_write_null(MethodVisitor r17, FieldInfo r18, Context r19) {
        Class<?> r6 = r18.fieldClass;
        Label r7 = new Label();
        Label r8 = new Label();
        Label r9 = new Label();
        Label r10 = new Label();
        r17.visitLabel(r7);
        JSONField r5 = r18.getAnnotation();
        if (r5 == null) goto L5;
        int r11 = SerializerFeature.of(r5.serialzeFeatures());
    L6:
        JSONType r12 = Context.access$400(r19).jsonType;
        if (r12 == null) goto L9;
        r11 = r11 | SerializerFeature.of(r12.serialzeFeatures());
    L9:
        if (r6 != String.class) goto L13;
        int r13 = SerializerFeature.WriteMapNullValue.getMask();
        SerializerFeature r14 = SerializerFeature.WriteNullStringAsEmpty;
    L11:
        int r15 = r13 | r14.getMask();
    L22:
        if ((r11 & r15) != 0) goto L24;
        r17.visitVarInsn(25, r19.var("out"));
        r17.visitLdcInsn(Integer.valueOf(r15));
        r17.visitMethodInsn(182, SerializeWriter, "isEnabled", "(I)Z");
        r17.visitJumpInsn(153, r8);
    L24:
        r17.visitLabel(r9);
        r17.visitVarInsn(25, r19.var("out"));
        r17.visitVarInsn(21, r19.var("seperator"));
        String r16 = SerializeWriter;
        r17.visitMethodInsn(182, r16, "write", "(I)V");
        _writeFieldName(r17, r19);
        r17.visitVarInsn(25, r19.var("out"));
        r17.visitLdcInsn(Integer.valueOf(r11));
        if (r6 != String.class) goto L27;
    L41:
        SerializerFeature r3 = SerializerFeature.WriteNullStringAsEmpty;
    L42:
        int r4 = r3.mask;
    L43:
        r17.visitLdcInsn(Integer.valueOf(r4));
        r17.visitMethodInsn(182, r16, "writeNull", "(II)V");
        _seperator(r17, r19);
        r17.visitJumpInsn(167, r10);
        r17.visitLabel(r8);
        r17.visitLabel(r10);
        return;
    L27:
        if (r6 == Character.class) goto L41;
        if (Number.class.isAssignableFrom(r6) == false) goto L32;
        r3 = SerializerFeature.WriteNullNumberAsZero;
        goto L42
    L32:
        if (r6 != Boolean.class) goto L35;
        r3 = SerializerFeature.WriteNullBooleanAsFalse;
        goto L42
    L35:
        if (Collection.class.isAssignableFrom(r6) == false) goto L37;
    L40:
        r3 = SerializerFeature.WriteNullListAsEmpty;
        goto L42
    L37:
        if (r6.isArray() == true) goto L40;
        r4 = 0;
        goto L43
    L13:
        if (Number.class.isAssignableFrom(r6) == false) goto L16;
        r13 = SerializerFeature.WriteMapNullValue.getMask();
        r14 = SerializerFeature.WriteNullNumberAsZero;
        goto L11
    L16:
        if (Collection.class.isAssignableFrom(r6) == false) goto L18;
        r13 = SerializerFeature.WriteMapNullValue.getMask();
        r14 = SerializerFeature.WriteNullListAsEmpty;
        goto L11
    L18:
        if (Boolean.class != r6) goto L20;
        r13 = SerializerFeature.WriteMapNullValue.getMask();
        r14 = SerializerFeature.WriteNullBooleanAsFalse;
        goto L11
    L20:
        r15 = SerializerFeature.WRITE_MAP_NULL_FEATURES;
        goto L22
    L5:
        r11 = 0;
        goto L6
    }

    private void _int(Class<?> r3, MethodVisitor r4, FieldInfo r5, Context r6, int r7, char r8) {
        Label r9 = new Label();
        _nameApply(r4, r5, r6, r9);
        _get(r4, r6, r5);
        r4.visitVarInsn(54, r7);
        _filters(r4, r5, r6, r9);
        r4.visitVarInsn(25, r6.var("out"));
        r4.visitVarInsn(21, r6.var("seperator"));
        r4.visitVarInsn(25, Context.fieldName);
        r4.visitVarInsn(21, r7);
        r4.visitMethodInsn(182, SerializeWriter, "writeFieldValue", "(CLjava/lang/String;" + r8 + ")V");
        _seperator(r4, r6);
        r4.visitLabel(r9);
    }

    private void _labelApply(MethodVisitor r3, FieldInfo r4, Context r5, Label r6) {
        r3.visitVarInsn(25, 0);
        r3.visitVarInsn(25, 1);
        r3.visitLdcInsn(r4.label);
        r3.visitMethodInsn(182, JavaBeanSerializer, "applyLabel", "(L" + JSONSerializer + ";Ljava/lang/String;)Z");
        r3.visitJumpInsn(153, r6);
    }

    private void _list(Class<?> r30, MethodVisitor r31, FieldInfo r32, Context r33) {
        java.lang.reflect.Type r4 = TypeUtils.getCollectionItemType(r32.fieldType);
        Class<?> r6 = null;
        if ((r4 instanceof Class) == false) goto L5;
        Class<?> r5 = (Class) r4;
    L7:
        if (r5 != Object.class) goto L9;
    L12:
        Label r7 = new Label();
        Label r8 = new Label();
        Label r9 = new Label();
        _nameApply(r31, r32, r33, r7);
        _get(r31, r33, r32);
        r31.visitTypeInsn(192, "java/util/List");
        r31.visitVarInsn(58, r33.var("list"));
        _filters(r31, r32, r33, r7);
        r31.visitVarInsn(25, r33.var("list"));
        r31.visitJumpInsn(199, r8);
        _if_write_null(r31, r32, r33);
        r31.visitJumpInsn(167, r9);
        r31.visitLabel(r8);
        r31.visitVarInsn(25, r33.var("out"));
        r31.visitVarInsn(21, r33.var("seperator"));
        String r14 = SerializeWriter;
        r31.visitMethodInsn(182, r14, "write", "(I)V");
        _writeFieldName(r31, r33);
        r31.visitVarInsn(25, r33.var("list"));
        r31.visitMethodInsn(185, "java/util/List", "size", "()I");
        r31.visitVarInsn(54, r33.var("size"));
        Label r10 = new Label();
        Label r12 = new Label();
        r31.visitVarInsn(21, r33.var("size"));
        r31.visitInsn(3);
        r31.visitJumpInsn(160, r10);
        r31.visitVarInsn(25, r33.var("out"));
        r31.visitLdcInsn("[]");
        r31.visitMethodInsn(182, r14, "write", "(Ljava/lang/String;)V");
        r31.visitJumpInsn(167, r12);
        r31.visitLabel(r10);
        if (Context.access$200(r33) == true) goto L17;
        r31.visitVarInsn(25, 1);
        r31.visitVarInsn(25, r33.var("list"));
        r31.visitVarInsn(25, Context.fieldName);
        r31.visitMethodInsn(182, JSONSerializer, "setContext", "(Ljava/lang/Object;Ljava/lang/Object;)V");
    L17:
        if (r4 == String.class) goto L19;
    L21:
        r31.visitVarInsn(25, r33.var("out"));
        r31.visitVarInsn(16, 91);
        r31.visitMethodInsn(182, r14, "write", "(I)V");
        Label r0 = new Label();
        Label r11 = new Label();
        Label r13 = new Label();
        r31.visitInsn(3);
        r31.visitVarInsn(54, r33.var("i"));
        r31.visitLabel(r0);
        r31.visitVarInsn(21, r33.var("i"));
        r31.visitVarInsn(21, r33.var("size"));
        r31.visitJumpInsn(162, r13);
        r31.visitVarInsn(21, r33.var("i"));
        r31.visitJumpInsn(153, r11);
        r31.visitVarInsn(25, r33.var("out"));
        r31.visitVarInsn(16, 44);
        r31.visitMethodInsn(182, r14, "write", "(I)V");
        r31.visitLabel(r11);
        r31.visitVarInsn(25, r33.var("list"));
        r31.visitVarInsn(21, r33.var("i"));
        r31.visitMethodInsn(185, "java/util/List", "get", "(I)Ljava/lang/Object;");
        r31.visitVarInsn(58, r33.var("list_item"));
        Label r15 = new Label();
        Label r16 = new Label();
        r31.visitVarInsn(25, r33.var("list_item"));
        r31.visitJumpInsn(199, r16);
        r31.visitVarInsn(25, r33.var("out"));
        r31.visitMethodInsn(182, r14, "writeNull", "()V");
        r31.visitJumpInsn(167, r15);
        r31.visitLabel(r16);
        Label r17 = new Label();
        Label r18 = new Label();
        if (r6 != null) goto L24;
    L44:
        r15 = r15;
        Label r1 = r17;
        r18 = r18;
        String r19 = "write";
        FieldInfo r20 = r32;
    L45:
        r31.visitLabel(r18);
        r31.visitVarInsn(25, 1);
        r31.visitVarInsn(25, r33.var("list_item"));
        if (Context.access$200(r33) == false) goto L48;
        r31.visitInsn(1);
    L49:
        if (r6 != null) goto L51;
    L53:
        int r21 = 182;
        String r2 = JSONSerializer;
        String r22 = "writeWithFieldName";
        String r23 = "(Ljava/lang/Object;Ljava/lang/Object;)V";
    L54:
        r31.visitMethodInsn(r21, r2, r22, r23);
        r31.visitLabel(r1);
        r31.visitLabel(r15);
        int r3 = 1;
        r31.visitIincInsn(r33.var("i"), 1);
        r31.visitJumpInsn(167, r0);
        r31.visitLabel(r13);
        int r24 = 25;
        r31.visitVarInsn(25, r33.var("out"));
        r31.visitVarInsn(16, 93);
        int r25 = 182;
        r31.visitMethodInsn(182, r14, r19, "(I)V");
    L55:
        r31.visitVarInsn(r24, r3);
        r31.visitMethodInsn(r25, JSONSerializer, "popContext", "()V");
        r31.visitLabel(r12);
        _seperator(r31, r33);
        r31.visitLabel(r9);
        r31.visitLabel(r7);
        return;
    L51:
        if (Modifier.isPublic(r6.getModifiers()) == false) goto L53;
        r31.visitLdcInsn(Type.getType(ASMUtils.desc((Class) r4)));
        r31.visitLdcInsn(Integer.valueOf(r20.serialzeFeatures));
        r2 = JSONSerializer;
        r22 = "writeWithFieldName";
        r23 = "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V";
        r21 = 182;
        goto L54
    L48:
        r31.visitVarInsn(21, r33.var("i"));
        r31.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
        goto L49
    L24:
        if (Modifier.isPublic(r6.getModifiers()) == false) goto L44;
        r31.visitVarInsn(25, r33.var("list_item"));
        r31.visitMethodInsn(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
        r31.visitLdcInsn(Type.getType(ASMUtils.desc(r6)));
        r31.visitJumpInsn(166, r18);
        r20 = r32;
        _getListFieldItemSer(r33, r31, r20, r6);
        r31.visitVarInsn(58, r33.var("list_item_desc"));
        Label r26 = new Label();
        Label r110 = new Label();
        if (Context.access$000(r33) == true) goto L28;
        r15 = r15;
        r18 = r18;
    L39:
        r31.visitVarInsn(25, r33.var("list_item_desc"));
        r31.visitVarInsn(25, 1);
        r31.visitVarInsn(25, r33.var("list_item"));
        if (Context.access$200(r33) == false) goto L42;
        r31.visitInsn(1);
    L43:
        r31.visitLdcInsn(Type.getType(ASMUtils.desc(r6)));
        r31.visitLdcInsn(Integer.valueOf(r20.serialzeFeatures));
        r19 = "write";
        r31.visitMethodInsn(185, ObjectSerializer, r19, "(L" + JSONSerializer + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
        r31.visitLabel(r110);
        r1 = r17;
        r31.visitJumpInsn(167, r1);
        goto L45
    L42:
        r31.visitVarInsn(21, r33.var("i"));
        r31.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
        goto L43
    L28:
        if (Context.access$200(r33) == true) goto L30;
    L32:
        String r27 = "write";
    L33:
        r31.visitVarInsn(25, r33.var("list_item_desc"));
        String r28 = JavaBeanSerializer;
        r31.visitTypeInsn(193, r28);
        r31.visitJumpInsn(153, r26);
        r31.visitVarInsn(25, r33.var("list_item_desc"));
        r31.visitTypeInsn(192, r28);
        r31.visitVarInsn(25, 1);
        r31.visitVarInsn(25, r33.var("list_item"));
        if (Context.access$200(r33) == false) goto L36;
        r31.visitInsn(1);
    L37:
        r31.visitLdcInsn(Type.getType(ASMUtils.desc(r6)));
        r31.visitLdcInsn(Integer.valueOf(r20.serialzeFeatures));
        r31.visitMethodInsn(182, r28, r27, "(L" + JSONSerializer + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
        r31.visitJumpInsn(167, r110);
        r31.visitLabel(r26);
        goto L39
    L36:
        r31.visitVarInsn(21, r33.var("i"));
        r31.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
        goto L37
    L30:
        if (Context.access$000(r33) == false) goto L32;
        r27 = "writeDirectNonContext";
        goto L33
    L19:
        if (Context.access$000(r33) == false) goto L21;
        r31.visitVarInsn(25, r33.var("out"));
        r31.visitVarInsn(25, r33.var("list"));
        r31.visitMethodInsn(182, r14, "write", "(Ljava/util/List;)V");
        r3 = 1;
        r24 = 25;
        r25 = 182;
        goto L55
    L9:
        if (r5 == Serializable.class) goto L12;
        r6 = r5;
        goto L12
    L5:
        r5 = null;
        goto L7
    }

    private void _long(Class<?> r5, MethodVisitor r6, FieldInfo r7, Context r8) {
        Label r9 = new Label();
        _nameApply(r6, r7, r8, r9);
        _get(r6, r8, r7);
        r6.visitVarInsn(55, r8.var("long", 2));
        _filters(r6, r7, r8, r9);
        r6.visitVarInsn(25, r8.var("out"));
        r6.visitVarInsn(21, r8.var("seperator"));
        r6.visitVarInsn(25, Context.fieldName);
        r6.visitVarInsn(22, r8.var("long", 2));
        r6.visitMethodInsn(182, SerializeWriter, "writeFieldValue", "(CLjava/lang/String;J)V");
        _seperator(r6, r8);
        r6.visitLabel(r9);
    }

    private void _nameApply(MethodVisitor r6, FieldInfo r7, Context r8, Label r9) {
        if (Context.access$000(r8) == true) goto L6;
        r6.visitVarInsn(25, 0);
        r6.visitVarInsn(25, 1);
        r6.visitVarInsn(25, 2);
        r6.visitVarInsn(25, Context.fieldName);
        r6.visitMethodInsn(182, JavaBeanSerializer, "applyName", "(L" + JSONSerializer + ";Ljava/lang/Object;Ljava/lang/String;)Z");
        r6.visitJumpInsn(153, r9);
        _labelApply(r6, r7, r8, r9);
    L6:
        if (r7.field != null) goto L9;
        r6.visitVarInsn(25, r8.var("out"));
        r6.visitLdcInsn(Integer.valueOf(SerializerFeature.IgnoreNonFieldGetter.mask));
        r6.visitMethodInsn(182, SerializeWriter, "isEnabled", "(I)Z");
        r6.visitJumpInsn(154, r9);
        return;
    }

    private void _notWriteDefault(MethodVisitor r5, FieldInfo r6, Context r7, Label r8) {
        if (Context.access$000(r7) == false) goto L5;
        return;
    L5:
        Label r0 = new Label();
        r5.visitVarInsn(21, r7.var("notWriteDefaultValue"));
        r5.visitJumpInsn(153, r0);
        Class<?> r9 = r6.fieldClass;
        if (r9 != Boolean.TYPE) goto L11;
        String r10 = "boolean";
    L8:
        r5.visitVarInsn(21, r7.var(r10));
    L9:
        r5.visitJumpInsn(153, r8);
    L29:
        r5.visitLabel(r0);
        return;
    L11:
        if (r9 != Byte.TYPE) goto L14;
        r10 = "byte";
        goto L8
    L14:
        if (r9 != Short.TYPE) goto L17;
        r10 = "short";
        goto L8
    L17:
        if (r9 != Integer.TYPE) goto L20;
        r10 = "int";
        goto L8
    L20:
        if (r9 != Long.TYPE) goto L24;
        r5.visitVarInsn(22, r7.var("long"));
        r5.visitInsn(9);
        int r11 = 148;
    L22:
        r5.visitInsn(r11);
        goto L9
    L24:
        if (r9 != Float.TYPE) goto L27;
        r5.visitVarInsn(23, r7.var("float"));
        r5.visitInsn(11);
        r11 = 149;
        goto L22
    L27:
        if (r9 != Double.TYPE) goto L29;
        r5.visitVarInsn(24, r7.var("double"));
        r5.visitInsn(14);
        r11 = 151;
        goto L22
    }

    private void _object(Class<?> r3, MethodVisitor r4, FieldInfo r5, Context r6) {
        Label r7 = new Label();
        _nameApply(r4, r5, r6, r7);
        _get(r4, r6, r5);
        r4.visitVarInsn(58, r6.var("object"));
        _filters(r4, r5, r6, r7);
        _writeObject(r4, r5, r6, r7);
        r4.visitLabel(r7);
    }

    private void _processKey(MethodVisitor r8, FieldInfo r9, Context r10) {
        Label r0 = new Label();
        r8.visitVarInsn(21, r10.var("hasNameFilters"));
        r8.visitJumpInsn(153, r0);
        Class<?> r11 = r9.fieldClass;
        r8.visitVarInsn(25, 0);
        r8.visitVarInsn(25, 1);
        r8.visitVarInsn(25, 2);
        r8.visitVarInsn(25, Context.fieldName);
        if (r11 != Byte.TYPE) goto L7;
        r8.visitVarInsn(21, r10.var("byte"));
        String r12 = "java/lang/Byte";
        String r13 = "(B)Ljava/lang/Byte;";
    L5:
        r8.visitMethodInsn(184, r12, "valueOf", r13);
    L41:
        r8.visitMethodInsn(182, JavaBeanSerializer, "processKey", "(L" + JSONSerializer + ";Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;");
        r8.visitVarInsn(58, Context.fieldName);
        r8.visitLabel(r0);
        return;
    L7:
        if (r11 != Short.TYPE) goto L10;
        r8.visitVarInsn(21, r10.var("short"));
        r12 = "java/lang/Short";
        r13 = "(S)Ljava/lang/Short;";
        goto L5
    L10:
        if (r11 != Integer.TYPE) goto L13;
        r8.visitVarInsn(21, r10.var("int"));
        r12 = "java/lang/Integer";
        r13 = "(I)Ljava/lang/Integer;";
        goto L5
    L13:
        if (r11 != Character.TYPE) goto L16;
        r8.visitVarInsn(21, r10.var("char"));
        r12 = "java/lang/Character";
        r13 = "(C)Ljava/lang/Character;";
        goto L5
    L16:
        if (r11 != Long.TYPE) goto L19;
        r8.visitVarInsn(22, r10.var("long", 2));
        r12 = "java/lang/Long";
        r13 = "(J)Ljava/lang/Long;";
        goto L5
    L19:
        if (r11 != Float.TYPE) goto L22;
        r8.visitVarInsn(23, r10.var("float"));
        r12 = "java/lang/Float";
        r13 = "(F)Ljava/lang/Float;";
        goto L5
    L22:
        if (r11 != Double.TYPE) goto L25;
        r8.visitVarInsn(24, r10.var("double", 2));
        r12 = "java/lang/Double";
        r13 = "(D)Ljava/lang/Double;";
        goto L5
    L25:
        if (r11 != Boolean.TYPE) goto L28;
        r8.visitVarInsn(21, r10.var("boolean"));
        r12 = "java/lang/Boolean";
        r13 = "(Z)Ljava/lang/Boolean;";
        goto L5
    L28:
        if (r11 != BigDecimal.class) goto L32;
        String r14 = "decimal";
    L30:
        r8.visitVarInsn(25, r10.var(r14));
        goto L41
    L32:
        if (r11 != String.class) goto L35;
        r14 = "string";
        goto L30
    L35:
        if (r11.isEnum() == false) goto L38;
        r14 = "enum";
        goto L30
    L38:
        if (List.class.isAssignableFrom(r11) == false) goto L40;
        r14 = "list";
        goto L30
    L40:
        r14 = "object";
        goto L30
    }

    private void _processValue(MethodVisitor r16, FieldInfo r17, Context r18, Label r19) {
        Label r4 = new Label();
        Class<?> r5 = r17.fieldClass;
        if (r5.isPrimitive() == false) goto L5;
        Label r6 = new Label();
        r16.visitVarInsn(21, r18.var("checkValue"));
        r16.visitJumpInsn(154, r6);
        r16.visitInsn(1);
        r16.visitInsn(89);
        r16.visitVarInsn(58, Context.original);
        r16.visitVarInsn(58, Context.processValue);
        r16.visitJumpInsn(167, r4);
        r16.visitLabel(r6);
    L5:
        r16.visitVarInsn(25, 0);
        r16.visitVarInsn(25, 1);
        r16.visitVarInsn(25, 0);
        r16.visitLdcInsn(Integer.valueOf(r18.getFieldOrinal(r17.name)));
        String r9 = JavaBeanSerializer;
        r16.visitMethodInsn(182, r9, "getBeanContext", "(I)" + ASMUtils.desc(BeanContext.class));
        r16.visitVarInsn(25, 2);
        r16.visitVarInsn(25, Context.fieldName);
        if (r5 != Byte.TYPE) goto L9;
        r16.visitVarInsn(21, r18.var("byte"));
        String r7 = "java/lang/Byte";
        String r11 = "(B)Ljava/lang/Byte;";
    L29:
        r16.visitMethodInsn(184, r7, "valueOf", r11);
        r16.visitInsn(89);
        int r8 = Context.original;
        int r10 = 58;
    L44:
        r16.visitVarInsn(r10, r8);
        r16.visitMethodInsn(182, r9, "processValue", "(L" + JSONSerializer + ";" + ASMUtils.desc(BeanContext.class) + "Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;");
        r16.visitVarInsn(58, Context.processValue);
        r16.visitVarInsn(25, Context.original);
        r16.visitVarInsn(25, Context.processValue);
        r16.visitJumpInsn(165, r4);
        _writeObject(r16, r17, r18, r19);
        r16.visitJumpInsn(167, r19);
        r16.visitLabel(r4);
        return;
    L9:
        if (r5 != Short.TYPE) goto L12;
        r16.visitVarInsn(21, r18.var("short"));
        r7 = "java/lang/Short";
        r11 = "(S)Ljava/lang/Short;";
        goto L29
    L12:
        if (r5 != Integer.TYPE) goto L15;
        r16.visitVarInsn(21, r18.var("int"));
        r7 = "java/lang/Integer";
        r11 = "(I)Ljava/lang/Integer;";
        goto L29
    L15:
        if (r5 != Character.TYPE) goto L18;
        r16.visitVarInsn(21, r18.var("char"));
        r7 = "java/lang/Character";
        r11 = "(C)Ljava/lang/Character;";
        goto L29
    L18:
        if (r5 != Long.TYPE) goto L21;
        r16.visitVarInsn(22, r18.var("long", 2));
        r7 = "java/lang/Long";
        r11 = "(J)Ljava/lang/Long;";
        goto L29
    L21:
        if (r5 != Float.TYPE) goto L24;
        r16.visitVarInsn(23, r18.var("float"));
        r7 = "java/lang/Float";
        r11 = "(F)Ljava/lang/Float;";
        goto L29
    L24:
        if (r5 != Double.TYPE) goto L27;
        r16.visitVarInsn(24, r18.var("double", 2));
        r7 = "java/lang/Double";
        r11 = "(D)Ljava/lang/Double;";
        goto L29
    L27:
        if (r5 != Boolean.TYPE) goto L31;
        r16.visitVarInsn(21, r18.var("boolean"));
        r7 = "java/lang/Boolean";
        r11 = "(Z)Ljava/lang/Boolean;";
        goto L29
    L31:
        if (r5 != BigDecimal.class) goto L34;
        String r12 = "decimal";
    L43:
        r16.visitVarInsn(25, r18.var(r12));
        r16.visitVarInsn(58, Context.original);
        r8 = Context.original;
        r10 = 25;
        goto L44
    L34:
        if (r5 != String.class) goto L37;
        r12 = "string";
        goto L43
    L37:
        if (r5.isEnum() == false) goto L40;
        r12 = "enum";
        goto L43
    L40:
        if (List.class.isAssignableFrom(r5) == false) goto L42;
        r12 = "list";
        goto L43
    L42:
        r12 = "object";
        goto L43
    }

    private void _seperator(MethodVisitor r3, Context r4) {
        r3.visitVarInsn(16, 44);
        r3.visitVarInsn(54, r4.var("seperator"));
    }

    private void _string(Class<?> r9, MethodVisitor r10, FieldInfo r11, Context r12) {
        Label r13 = new Label();
        if (r11.name.equals(Context.access$400(r12).typeKey) == false) goto L5;
        r10.visitVarInsn(25, 1);
        r10.visitVarInsn(25, 4);
        r10.visitVarInsn(25, 2);
        r10.visitMethodInsn(182, JSONSerializer, "isWriteClassName", "(Ljava/lang/reflect/Type;Ljava/lang/Object;)Z");
        r10.visitJumpInsn(154, r13);
    L5:
        _nameApply(r10, r11, r12, r13);
        _get(r10, r12, r11);
        r10.visitVarInsn(58, r12.var("string"));
        _filters(r10, r11, r12, r13);
        Label r3 = new Label();
        Label r5 = new Label();
        r10.visitVarInsn(25, r12.var("string"));
        r10.visitJumpInsn(199, r3);
        _if_write_null(r10, r11, r12);
        r10.visitJumpInsn(167, r5);
        r10.visitLabel(r3);
        if ("trim".equals(r11.format) == false) goto L9;
        r10.visitVarInsn(25, r12.var("string"));
        r10.visitMethodInsn(182, "java/lang/String", "trim", "()Ljava/lang/String;");
        r10.visitVarInsn(58, r12.var("string"));
    L9:
        if (Context.access$000(r12) == false) goto L11;
        r10.visitVarInsn(25, r12.var("out"));
        r10.visitVarInsn(21, r12.var("seperator"));
        r10.visitVarInsn(25, Context.fieldName);
        r10.visitVarInsn(25, r12.var("string"));
        String r14 = SerializeWriter;
        String r0 = "writeFieldValueStringWithDoubleQuoteCheck";
    L12:
        r10.visitMethodInsn(182, r14, r0, "(CLjava/lang/String;Ljava/lang/String;)V");
        _seperator(r10, r12);
        r10.visitLabel(r5);
        r10.visitLabel(r13);
        return;
    L11:
        r10.visitVarInsn(25, r12.var("out"));
        r10.visitVarInsn(21, r12.var("seperator"));
        r10.visitVarInsn(25, Context.fieldName);
        r10.visitVarInsn(25, r12.var("string"));
        r14 = SerializeWriter;
        r0 = "writeFieldValue";
        goto L12
    }

    private void _writeFieldName(MethodVisitor r5, Context r6) {
        boolean r0 = Context.access$000(r6);
        r5.visitVarInsn(25, r6.var("out"));
        r5.visitVarInsn(25, Context.fieldName);
        if (r0 == false) goto L5;
        String r7 = SerializeWriter;
        String r1 = "writeFieldNameDirect";
        String r2 = "(Ljava/lang/String;)V";
    L6:
        r5.visitMethodInsn(182, r7, r1, r2);
        return;
    L5:
        r5.visitInsn(3);
        r7 = SerializeWriter;
        r1 = "writeFieldName";
        r2 = "(Ljava/lang/String;Z)V";
        goto L6
    }

    private void _writeObject(MethodVisitor r22, FieldInfo r23, Context r24, Label r25) {
        String r5 = r23.getFormat();
        Class<?> r6 = r23.fieldClass;
        Label r7 = new Label();
        if (Context.access$000(r24) == false) goto L5;
        int r8 = r24.var("object");
    L6:
        r22.visitVarInsn(25, r8);
        r22.visitInsn(89);
        r22.visitVarInsn(58, r24.var("object"));
        r22.visitJumpInsn(199, r7);
        _if_write_null(r22, r23, r24);
        r22.visitJumpInsn(167, r25);
        r22.visitLabel(r7);
        r22.visitVarInsn(25, r24.var("out"));
        r22.visitVarInsn(21, r24.var("seperator"));
        r22.visitMethodInsn(182, SerializeWriter, "write", "(I)V");
        _writeFieldName(r22, r24);
        Label r9 = new Label();
        Label r14 = new Label();
        if (Modifier.isPublic(r6.getModifiers()) == true) goto L9;
    L31:
        Label r0 = r9;
        Label r4 = r14;
    L32:
        r22.visitLabel(r4);
        r22.visitVarInsn(25, 1);
        if (Context.access$000(r24) == false) goto L35;
        int r10 = r24.var("object");
    L36:
        r22.visitVarInsn(25, r10);
        if (r5 == 0) goto L39;
        r22.visitLdcInsn(r5);
        r22.visitMethodInsn(182, JSONSerializer, "writeWithFormat", "(Ljava/lang/Object;Ljava/lang/String;)V");
    L50:
        r22.visitLabel(r0);
        _seperator(r22, r24);
        return;
    L39:
        r22.visitVarInsn(25, Context.fieldName);
        java.lang.reflect.Type r11 = r23.fieldType;
        if ((r11 instanceof Class) == false) goto L46;
        if (((Class) r11).isPrimitive() == false) goto L46;
        String r2 = JSONSerializer;
        String r12 = "(Ljava/lang/Object;Ljava/lang/Object;)V";
    L44:
        r22.visitMethodInsn(182, r2, "writeWithFieldName", r12);
    L46:
        if (r23.fieldClass != String.class) goto L48;
        r22.visitLdcInsn(Type.getType(ASMUtils.desc(String.class)));
    L49:
        r22.visitLdcInsn(Integer.valueOf(r23.serialzeFeatures));
        r2 = JSONSerializer;
        r12 = "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V";
        goto L44
    L48:
        r22.visitVarInsn(25, 0);
        r22.visitFieldInsn(180, Context.access$300(r24), r23.name + "_asm_fieldType", "Ljava/lang/reflect/Type;");
        goto L49
    L35:
        r10 = Context.processValue;
        goto L36
    L9:
        if (ParserConfig.isPrimitive2(r6) == true) goto L31;
        r22.visitVarInsn(25, r24.var("object"));
        r22.visitMethodInsn(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
        r22.visitLdcInsn(Type.getType(ASMUtils.desc(r6)));
        r22.visitJumpInsn(166, r14);
        _getFieldSer(r24, r22, r23);
        r22.visitVarInsn(58, r24.var("fied_ser"));
        Label r13 = new Label();
        Label r15 = new Label();
        r22.visitVarInsn(25, r24.var("fied_ser"));
        String r16 = JavaBeanSerializer;
        r22.visitTypeInsn(193, r16);
        r22.visitJumpInsn(153, r13);
        int r17 = r23.serialzeFeatures;
        if ((SerializerFeature.DisableCircularReferenceDetect.mask & r17) == 0) goto L13;
        boolean r1 = true;
    L15:
        if ((SerializerFeature.BeanToArray.mask & r17) == 0) goto L17;
        boolean r18 = true;
    L18:
        if (r1 == false) goto L20;
    L27:
        if (r18 == false) goto L29;
        String r3 = "writeAsArrayNonContext";
    L30:
        r22.visitVarInsn(25, r24.var("fied_ser"));
        r22.visitTypeInsn(192, r16);
        r22.visitVarInsn(25, 1);
        r22.visitVarInsn(25, r24.var("object"));
        r22.visitVarInsn(25, Context.fieldName);
        r22.visitVarInsn(25, 0);
        r22.visitFieldInsn(180, Context.access$300(r24), r23.name + "_asm_fieldType", "Ljava/lang/reflect/Type;");
        r22.visitLdcInsn(Integer.valueOf(r23.serialzeFeatures));
        StringBuilder r19 = new StringBuilder();
        r19.append("(L");
        String r110 = JSONSerializer;
        r19.append(r110);
        r19.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
        r22.visitMethodInsn(182, r16, r3, r19.toString());
        r22.visitJumpInsn(167, r15);
        r22.visitLabel(r13);
        r22.visitVarInsn(25, r24.var("fied_ser"));
        r22.visitVarInsn(25, 1);
        r22.visitVarInsn(25, r24.var("object"));
        r22.visitVarInsn(25, Context.fieldName);
        r22.visitVarInsn(25, 0);
        r22.visitFieldInsn(180, Context.access$300(r24), r23.name + "_asm_fieldType", "Ljava/lang/reflect/Type;");
        r22.visitLdcInsn(Integer.valueOf(r23.serialzeFeatures));
        r22.visitMethodInsn(185, ObjectSerializer, "write", "(L" + r110 + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
        r22.visitLabel(r15);
        r0 = r9;
        r22.visitJumpInsn(167, r0);
        r4 = r14;
        goto L32
    L29:
        r3 = "writeDirectNonContext";
        goto L30
    L20:
        if (Context.access$200(r24) == true) goto L22;
    L24:
        if (r18 == false) goto L26;
        r3 = "writeAsArray";
        goto L30
    L26:
        r3 = "write";
        goto L30
    L22:
        if (Context.access$000(r24) == false) goto L24;
    L17:
        r18 = false;
        goto L18
    L13:
        r1 = false;
        goto L15
    L5:
        r8 = Context.processValue;
        goto L6
    }

    private void generateWriteAsArray(Class<?> r34, MethodVisitor r35, FieldInfo[] r36, Context r37) {
        ASMSerializerFactory r0 = this;
        FieldInfo[] r2 = r36;
        Label r4 = new Label();
        r35.visitVarInsn(25, 1);
        r35.visitVarInsn(25, 0);
        String r8 = JSONSerializer;
        r35.visitMethodInsn(182, r8, "hasPropertyFilters", "(" + SerializeFilterable_desc + ")Z");
        r35.visitJumpInsn(154, r4);
        r35.visitVarInsn(25, 0);
        r35.visitVarInsn(25, 1);
        r35.visitVarInsn(25, 2);
        r35.visitVarInsn(25, 3);
        r35.visitVarInsn(25, 4);
        r35.visitVarInsn(21, 5);
        String r11 = JavaBeanSerializer;
        StringBuilder r12 = new StringBuilder();
        String r13 = "(L";
        r12.append("(L");
        r12.append(r8);
        String r9 = ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V";
        r12.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
        r35.visitMethodInsn(183, r11, "writeNoneASM", r12.toString());
        r35.visitInsn(177);
        r35.visitLabel(r4);
        String r5 = "out";
        r35.visitVarInsn(25, r37.var("out"));
        r35.visitVarInsn(16, 91);
        String r14 = SerializeWriter;
        String r15 = "(I)V";
        r35.visitMethodInsn(182, r14, "write", "(I)V");
        int r6 = r2.length;
        if (r6 != 0) goto L6;
        r35.visitVarInsn(25, r37.var("out"));
        r35.visitVarInsn(16, 93);
        r35.visitMethodInsn(182, r14, "write", "(I)V");
        return;
    L6:
        int r16 = 0;
    L7:
        if (r16 >= r6) goto L111;
        if (r16 != (r6 - 1)) goto L11;
        int r10 = 93;
    L12:
        FieldInfo r7 = r2[r16];
        Class<?> r17 = r7.fieldClass;
        r35.visitLdcInsn(r7.name);
        r35.visitVarInsn(58, Context.fieldName);
        if (r17 != Byte.TYPE) goto L15;
    L108:
        String r1 = r5;
        r6 = r6;
        r9 = r9;
        r16 = r16;
        r13 = r13;
        r15 = r15;
        r35.visitVarInsn(25, r37.var(r1));
        r35.visitInsn(89);
        ASMSerializerFactory this = this;
        this._get(r35, r37, r7);
        String r18 = SerializeWriter;
        r35.visitMethodInsn(182, r18, "writeInt", r15);
        r35.visitVarInsn(16, r10);
        r35.visitMethodInsn(182, r18, "write", r15);
    L109:
        r2 = r36;
        r13 = r13;
        r9 = r9;
        r15 = r15;
        r6 = r6;
        r5 = r1;
        r0 = this;
        r16 = r16 + 1;
        goto L7
    L15:
        if (r17 == Short.TYPE) goto L108;
        if (r17 == Integer.TYPE) goto L108;
        if (r17 != Long.TYPE) goto L26;
        r35.visitVarInsn(25, r37.var(r5));
        r35.visitInsn(89);
        r0._get(r35, r37, r7);
        String r19 = SerializeWriter;
        String r20 = "writeLong";
        String r110 = "(J)V";
    L22:
        r35.visitMethodInsn(182, r19, r20, r110);
        r35.visitVarInsn(16, r10);
        r35.visitMethodInsn(182, r19, "write", r15);
    L24:
        this = r0;
        r1 = r5;
        goto L109
    L26:
        if (r17 != Float.TYPE) goto L29;
        r35.visitVarInsn(25, r37.var(r5));
        r35.visitInsn(89);
        r0._get(r35, r37, r7);
        r35.visitInsn(4);
        r19 = SerializeWriter;
        r20 = "writeFloat";
        r110 = "(FZ)V";
        goto L22
    L29:
        if (r17 != Double.TYPE) goto L32;
        r35.visitVarInsn(25, r37.var(r5));
        r35.visitInsn(89);
        r0._get(r35, r37, r7);
        r35.visitInsn(4);
        r19 = SerializeWriter;
        r20 = "writeDouble";
        r110 = "(DZ)V";
        goto L22
    L32:
        if (r17 != Boolean.TYPE) goto L37;
        r35.visitVarInsn(25, r37.var(r5));
        r35.visitInsn(89);
        r0._get(r35, r37, r7);
        String r21 = SerializeWriter;
        int r111 = 182;
        r35.visitMethodInsn(182, r21, "write", "(Z)V");
    L34:
        r35.visitVarInsn(16, r10);
        r35.visitMethodInsn(r111, r21, "write", r15);
        goto L24
    L37:
        if (r17 != Character.TYPE) goto L40;
        r35.visitVarInsn(25, r37.var(r5));
        r0._get(r35, r37, r7);
        r35.visitMethodInsn(184, "java/lang/Character", "toString", "(C)Ljava/lang/String;");
        r35.visitVarInsn(16, r10);
        r35.visitMethodInsn(182, SerializeWriter, "writeString", "(Ljava/lang/String;C)V");
        goto L24
    L40:
        if (r17 != String.class) goto L42;
        r35.visitVarInsn(25, r37.var(r5));
        r0._get(r35, r37, r7);
        r35.visitVarInsn(16, r10);
        r35.visitMethodInsn(182, SerializeWriter, "writeString", "(Ljava/lang/String;C)V");
        goto L24
    L42:
        r111 = 182;
        if (r17.isEnum() == false) goto L46;
        r35.visitVarInsn(25, r37.var(r5));
        r35.visitInsn(89);
        r0._get(r35, r37, r7);
        r21 = SerializeWriter;
        r35.visitMethodInsn(182, r21, "writeEnum", "(Ljava/lang/Enum;)V");
        goto L34
    L46:
        if (List.class.isAssignableFrom(r17) == false) goto L90;
        java.lang.reflect.Type r22 = r7.fieldType;
        if ((r22 instanceof Class) == false) goto L50;
        java.lang.reflect.Type r23 = Object.class;
    L52:
        if ((r23 instanceof Class) == false) goto L55;
        Class<?> r112 = (Class) r23;
        if (r112 == Object.class) goto L55;
    L56:
        r0._get(r35, r37, r7);
        r35.visitTypeInsn(192, "java/util/List");
        r35.visitVarInsn(58, r37.var("list"));
        if (r112 == String.class) goto L59;
    L61:
        Label r24 = new Label();
        Label r113 = new Label();
        r35.visitVarInsn(25, r37.var("list"));
        r35.visitJumpInsn(199, r113);
        r35.visitVarInsn(25, r37.var(r5));
        String r25 = SerializeWriter;
        java.lang.reflect.Type r114 = r23;
        String r26 = r9;
        r35.visitMethodInsn(182, r25, "writeNull", "()V");
        r35.visitJumpInsn(167, r24);
        r35.visitLabel(r113);
        r35.visitVarInsn(25, r37.var("list"));
        r35.visitMethodInsn(185, "java/util/List", "size", "()I");
        r35.visitVarInsn(54, r37.var("size"));
        r35.visitVarInsn(25, r37.var(r5));
        r35.visitVarInsn(16, 91);
        r35.visitMethodInsn(182, r25, "write", r15);
        Label r27 = new Label();
        Label r28 = new Label();
        Label r115 = new Label();
        r35.visitInsn(3);
        String r29 = r13;
        r35.visitVarInsn(54, r37.var("i"));
        r35.visitLabel(r27);
        r35.visitVarInsn(21, r37.var("i"));
        r35.visitVarInsn(21, r37.var("size"));
        r35.visitJumpInsn(162, r115);
        r35.visitVarInsn(21, r37.var("i"));
        r35.visitJumpInsn(153, r28);
        r35.visitVarInsn(25, r37.var(r5));
        r35.visitVarInsn(16, 44);
        r35.visitMethodInsn(182, r25, "write", r15);
        r35.visitLabel(r28);
        r35.visitVarInsn(25, r37.var("list"));
        r35.visitVarInsn(21, r37.var("i"));
        r35.visitMethodInsn(185, "java/util/List", "get", "(I)Ljava/lang/Object;");
        r35.visitVarInsn(58, r37.var("list_item"));
        Label r30 = new Label();
        Label r31 = new Label();
        String r210 = r15;
        r35.visitVarInsn(25, r37.var("list_item"));
        r35.visitJumpInsn(199, r31);
        r35.visitVarInsn(25, r37.var(r5));
        String r211 = r5;
        r35.visitMethodInsn(182, r25, "writeNull", "()V");
        r35.visitJumpInsn(167, r30);
        r35.visitLabel(r31);
        Label r32 = new Label();
        Label r33 = new Label();
        if (r112 != null) goto L64;
    L78:
        r27 = r27;
        r30 = r30;
        r9 = r26;
        r13 = r29;
    L79:
        r35.visitLabel(r33);
        r35.visitVarInsn(25, 1);
        r35.visitVarInsn(25, r37.var("list_item"));
        if (Context.access$200(r37) == false) goto L82;
        r35.visitInsn(1);
    L83:
        if (r112 != null) goto L85;
    L87:
        int r38 = 182;
        String r3 = JSONSerializer;
        String r39 = "(Ljava/lang/Object;Ljava/lang/Object;)V";
    L88:
        r35.visitMethodInsn(r38, r3, "writeWithFieldName", r39);
        r35.visitLabel(r32);
        r35.visitLabel(r30);
        r35.visitIincInsn(r37.var("i"), 1);
        r35.visitJumpInsn(167, r27);
        r35.visitLabel(r115);
        r1 = r211;
        int r40 = 25;
        r35.visitVarInsn(25, r37.var(r1));
        int r41 = 16;
        r35.visitVarInsn(16, 93);
        String r42 = r210;
        int r116 = 182;
        r35.visitMethodInsn(182, r25, "write", r42);
        r35.visitLabel(r24);
    L89:
        r35.visitVarInsn(r40, r37.var(r1));
        r35.visitVarInsn(r41, r10);
        r35.visitMethodInsn(r116, SerializeWriter, "write", r42);
        r15 = r42;
        goto L109
    L85:
        if (Modifier.isPublic(r112.getModifiers()) == false) goto L87;
        r35.visitLdcInsn(Type.getType(ASMUtils.desc((Class) r114)));
        r35.visitLdcInsn(Integer.valueOf(r7.serialzeFeatures));
        r3 = JSONSerializer;
        r39 = "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V";
        r38 = 182;
        goto L88
    L82:
        r35.visitVarInsn(21, r37.var("i"));
        r35.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
        goto L83
    L64:
        if (Modifier.isPublic(r112.getModifiers()) == false) goto L78;
        r35.visitVarInsn(25, r37.var("list_item"));
        r35.visitMethodInsn(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
        r35.visitLdcInsn(Type.getType(ASMUtils.desc(r112)));
        r35.visitJumpInsn(166, r33);
        r0._getListFieldItemSer(r37, r35, r7, r112);
        r35.visitVarInsn(58, r37.var("list_item_desc"));
        Label r43 = new Label();
        Label r117 = new Label();
        if (Context.access$000(r37) == false) goto L72;
        r35.visitVarInsn(25, r37.var("list_item_desc"));
        String r118 = JavaBeanSerializer;
        r35.visitTypeInsn(193, r118);
        r35.visitJumpInsn(153, r43);
        r35.visitVarInsn(25, r37.var("list_item_desc"));
        r35.visitTypeInsn(192, r118);
        r35.visitVarInsn(25, 1);
        r35.visitVarInsn(25, r37.var("list_item"));
        if (Context.access$200(r37) == false) goto L70;
        r35.visitInsn(1);
    L71:
        r35.visitLdcInsn(Type.getType(ASMUtils.desc(r112)));
        r35.visitLdcInsn(Integer.valueOf(r7.serialzeFeatures));
        StringBuilder r44 = new StringBuilder();
        r13 = r29;
        r44.append(r13);
        r44.append(JSONSerializer);
        r9 = r26;
        r44.append(r9);
        r35.visitMethodInsn(182, r118, "writeAsArrayNonContext", r44.toString());
        r35.visitJumpInsn(167, r117);
        r35.visitLabel(r43);
    L73:
        r35.visitVarInsn(25, r37.var("list_item_desc"));
        r35.visitVarInsn(25, 1);
        r35.visitVarInsn(25, r37.var("list_item"));
        if (Context.access$200(r37) == false) goto L76;
        r35.visitInsn(1);
    L77:
        r35.visitLdcInsn(Type.getType(ASMUtils.desc(r112)));
        r35.visitLdcInsn(Integer.valueOf(r7.serialzeFeatures));
        r35.visitMethodInsn(185, ObjectSerializer, "write", r13 + JSONSerializer + r9);
        r35.visitLabel(r117);
        r35.visitJumpInsn(167, r32);
        goto L79
    L76:
        r35.visitVarInsn(21, r37.var("i"));
        r35.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
        goto L77
    L70:
        r35.visitVarInsn(21, r37.var("i"));
        r35.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
        goto L71
    L72:
        r27 = r27;
        r30 = r30;
        r9 = r26;
        r13 = r29;
        goto L73
    L59:
        if (Context.access$000(r37) == false) goto L61;
        r35.visitVarInsn(25, r37.var(r5));
        r35.visitVarInsn(25, r37.var("list"));
        r35.visitMethodInsn(182, SerializeWriter, "write", "(Ljava/util/List;)V");
        r1 = r5;
        r9 = r9;
        r13 = r13;
        r42 = r15;
        r40 = 25;
        r41 = 16;
        r116 = 182;
    L55:
        r112 = null;
        goto L56
    L50:
        r23 = ((ParameterizedType) r22).getActualTypeArguments()[0];
        goto L52
    L90:
        String r45 = r5;
        r9 = r9;
        int r46 = r10;
        r13 = r13;
        String r47 = r15;
        Label r119 = new Label();
        Label r120 = new Label();
        _get(r35, r37, r7);
        r35.visitInsn(89);
        r35.visitVarInsn(58, r37.var("field_" + r7.fieldClass.getName()));
        r35.visitJumpInsn(199, r120);
        r35.visitVarInsn(25, r37.var(r45));
        String r48 = SerializeWriter;
        r35.visitMethodInsn(182, r48, "writeNull", "()V");
        r35.visitJumpInsn(167, r119);
        r35.visitLabel(r120);
        Label r49 = new Label();
        Label r50 = new Label();
        r35.visitVarInsn(25, r37.var("field_" + r7.fieldClass.getName()));
        r35.visitMethodInsn(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
        r35.visitLdcInsn(Type.getType(ASMUtils.desc(r17)));
        r35.visitJumpInsn(166, r50);
        _getFieldSer(r37, r35, r7);
        r35.visitVarInsn(58, r37.var("fied_ser"));
        Label r121 = new Label();
        Label r122 = new Label();
        if (Context.access$000(r37) == false) goto L96;
        if (Modifier.isPublic(r17.getModifiers()) == false) goto L96;
        r35.visitVarInsn(25, r37.var("fied_ser"));
        String r123 = JavaBeanSerializer;
        r35.visitTypeInsn(193, r123);
        r35.visitJumpInsn(153, r121);
        r35.visitVarInsn(25, r37.var("fied_ser"));
        r35.visitTypeInsn(192, r123);
        r35.visitVarInsn(25, 1);
        r35.visitVarInsn(25, r37.var("field_" + r7.fieldClass.getName()));
        r35.visitVarInsn(25, Context.fieldName);
        r35.visitLdcInsn(Type.getType(ASMUtils.desc(r17)));
        r35.visitLdcInsn(Integer.valueOf(r7.serialzeFeatures));
        r35.visitMethodInsn(182, r123, "writeAsArrayNonContext", r13 + JSONSerializer + r9);
        r35.visitJumpInsn(167, r122);
        r35.visitLabel(r121);
    L96:
        r35.visitVarInsn(25, r37.var("fied_ser"));
        r35.visitVarInsn(25, 1);
        r35.visitVarInsn(25, r37.var("field_" + r7.fieldClass.getName()));
        r35.visitVarInsn(25, Context.fieldName);
        r35.visitLdcInsn(Type.getType(ASMUtils.desc(r17)));
        r35.visitLdcInsn(Integer.valueOf(r7.serialzeFeatures));
        String r51 = ObjectSerializer;
        StringBuilder r52 = new StringBuilder();
        r52.append(r13);
        String r53 = JSONSerializer;
        r52.append(r53);
        r52.append(r9);
        r35.visitMethodInsn(185, r51, "write", r52.toString());
        r35.visitLabel(r122);
        r35.visitJumpInsn(167, r49);
        r35.visitLabel(r50);
        String r54 = r7.getFormat();
        r35.visitVarInsn(25, 1);
        r35.visitVarInsn(25, r37.var("field_" + r7.fieldClass.getName()));
        if (r54 == null) goto L100;
        r35.visitLdcInsn(r54);
        r35.visitMethodInsn(182, r53, "writeWithFormat", "(Ljava/lang/Object;Ljava/lang/String;)V");
    L99:
        int r124 = 182;
    L106:
        r35.visitLabel(r49);
        r35.visitLabel(r119);
        r1 = r45;
        r35.visitVarInsn(25, r37.var(r1));
        r35.visitVarInsn(16, r46);
        r15 = r47;
        r35.visitMethodInsn(r124, r48, "write", r15);
        goto L109
    L100:
        r35.visitVarInsn(25, Context.fieldName);
        java.lang.reflect.Type r55 = r7.fieldType;
        if ((r55 instanceof Class) == true) goto L103;
    L105:
        r35.visitVarInsn(25, 0);
        r35.visitFieldInsn(180, Context.access$300(r37), r7.name + "_asm_fieldType", "Ljava/lang/reflect/Type;");
        r35.visitLdcInsn(Integer.valueOf(r7.serialzeFeatures));
        r124 = 182;
        r35.visitMethodInsn(182, r53, r8, "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
        goto L106
    L103:
        if (((Class) r55).isPrimitive() == false) goto L105;
        r35.visitMethodInsn(182, r53, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
        goto L99
    L11:
        r10 = 44;
        goto L12
    }

    private void generateWriteMethod(Class<?> r26, MethodVisitor r27, FieldInfo[] r28, Context r29) {
        Label r12 = new Label();
        int r13 = r28.length;
        String r5 = "out";
        if (Context.access$000(r29) == true) goto L16;
        Label r0 = new Label();
        Label r4 = new Label();
        r27.visitVarInsn(25, r29.var("out"));
        r27.visitLdcInsn(Integer.valueOf(SerializerFeature.PrettyFormat.mask));
        r27.visitMethodInsn(182, SerializeWriter, "isEnabled", "(I)Z");
        r27.visitJumpInsn(154, r4);
        int r6 = r28.length;
        int r14 = 0;
        boolean r22 = false;
    L5:
        if (r14 >= r6) goto L10;
        int r23 = r6;
        if (r28[r14].method == null) goto L9;
        r22 = true;
    L9:
        r14 = r14 + 1;
        r6 = r23;
        goto L5
    L10:
        if (r22 == false) goto L12;
        r27.visitVarInsn(25, r29.var("out"));
        r27.visitLdcInsn(Integer.valueOf(SerializerFeature.IgnoreErrorGetter.mask));
        r27.visitMethodInsn(182, SerializeWriter, "isEnabled", "(I)Z");
        int r7 = 153;
    L13:
        r27.visitJumpInsn(r7, r0);
        r27.visitLabel(r4);
        r27.visitVarInsn(25, 0);
        r27.visitVarInsn(25, 1);
        r27.visitVarInsn(25, 2);
        r27.visitVarInsn(25, 3);
        r27.visitVarInsn(25, 4);
        r27.visitVarInsn(21, 5);
        r27.visitMethodInsn(183, JavaBeanSerializer, "write", "(L" + JSONSerializer + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
        r27.visitInsn(177);
        r27.visitLabel(r0);
        goto L16
    L12:
        r7 = 167;
    L16:
        if (Context.access$200(r29) == true) goto L19;
        Label r1 = new Label();
        r27.visitVarInsn(25, 0);
        r27.visitVarInsn(25, 1);
        r27.visitVarInsn(25, 2);
        r27.visitVarInsn(21, 5);
        r27.visitMethodInsn(182, JavaBeanSerializer, "writeReference", "(L" + JSONSerializer + ";Ljava/lang/Object;I)Z");
        r27.visitJumpInsn(153, r1);
        r27.visitInsn(177);
        r27.visitLabel(r1);
    L19:
        if (Context.access$000(r29) == true) goto L21;
        String r2 = "writeAsArrayNormal";
    L25:
        int r8 = Context.access$400(r29).features;
        SerializerFeature r9 = SerializerFeature.BeanToArray;
        if ((r8 & r9.mask) != 0) goto L28;
        Label r10 = new Label();
        r27.visitVarInsn(25, r29.var("out"));
        r27.visitLdcInsn(Integer.valueOf(r9.mask));
        r27.visitMethodInsn(182, SerializeWriter, "isEnabled", "(I)Z");
        r27.visitJumpInsn(153, r10);
        r27.visitVarInsn(25, 0);
        r27.visitVarInsn(25, 1);
        r27.visitVarInsn(25, 2);
        r27.visitVarInsn(25, 3);
        r27.visitVarInsn(25, 4);
        r27.visitVarInsn(21, 5);
        r27.visitMethodInsn(182, Context.access$300(r29), r2, "(L" + JSONSerializer + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
        r27.visitInsn(177);
        r27.visitLabel(r10);
    L29:
        String r11 = "parent";
        if (Context.access$200(r29) == true) goto L33;
        r27.visitVarInsn(25, 1);
        String r3 = JSONSerializer;
        StringBuilder r15 = new StringBuilder();
        r15.append("()");
        String r16 = SerialContext_desc;
        r15.append(r16);
        r27.visitMethodInsn(182, r3, "getContext", r15.toString());
        r27.visitVarInsn(58, r29.var("parent"));
        r27.visitVarInsn(25, 1);
        r27.visitVarInsn(25, r29.var("parent"));
        r27.visitVarInsn(25, 2);
        r27.visitVarInsn(25, 3);
        r27.visitLdcInsn(Integer.valueOf(Context.access$400(r29).features));
        r27.visitMethodInsn(182, r3, "setContext", "(" + r16 + "Ljava/lang/Object;Ljava/lang/Object;I)V");
    L33:
        if ((Context.access$400(r29).features & SerializerFeature.WriteClassName.mask) == 0) goto L35;
        boolean r17 = true;
    L37:
        if (r17 == false) goto L39;
    L42:
        Label r18 = new Label();
        Label r19 = new Label();
        Label r20 = new Label();
        if (r17 == true) goto L45;
        r27.visitVarInsn(25, 1);
        r27.visitVarInsn(25, 4);
        r27.visitVarInsn(25, 2);
        int r21 = 182;
        r27.visitMethodInsn(182, JSONSerializer, "isWriteClassName", "(Ljava/lang/reflect/Type;Ljava/lang/Object;)Z");
        r27.visitJumpInsn(153, r19);
    L46:
        r27.visitVarInsn(25, 4);
        r27.visitVarInsn(25, 2);
        r27.visitMethodInsn(r21, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
        r27.visitJumpInsn(165, r19);
        r27.visitLabel(r20);
        r27.visitVarInsn(25, r29.var("out"));
        r27.visitVarInsn(16, 123);
        r27.visitMethodInsn(r21, SerializeWriter, "write", "(I)V");
        r27.visitVarInsn(25, 0);
        r27.visitVarInsn(25, 1);
        if (Context.access$400(r29).typeKey == null) goto L49;
        r27.visitLdcInsn(Context.access$400(r29).typeKey);
    L50:
        r27.visitVarInsn(25, 2);
        r27.visitMethodInsn(182, JavaBeanSerializer, "writeClassName", "(L" + JSONSerializer + ";Ljava/lang/String;Ljava/lang/Object;)V");
        r27.visitVarInsn(16, 44);
        r27.visitJumpInsn(167, r18);
        r27.visitLabel(r19);
        r27.visitVarInsn(16, 123);
        r27.visitLabel(r18);
    L51:
        r27.visitVarInsn(54, r29.var("seperator"));
        if (Context.access$000(r29) == true) goto L55;
        _before(r27, r29);
    L55:
        if (Context.access$000(r29) == true) goto L58;
        r27.visitVarInsn(25, r29.var("out"));
        r27.visitMethodInsn(182, SerializeWriter, "isNotWriteDefaultValue", "()Z");
        r27.visitVarInsn(54, r29.var("notWriteDefaultValue"));
        r27.visitVarInsn(25, 1);
        r27.visitVarInsn(25, 0);
        String r24 = JSONSerializer;
        StringBuilder r25 = new StringBuilder();
        r25.append("(");
        String r30 = SerializeFilterable_desc;
        r25.append(r30);
        r25.append(")Z");
        r27.visitMethodInsn(182, r24, "checkValue", r25.toString());
        r27.visitVarInsn(54, r29.var("checkValue"));
        r27.visitVarInsn(25, 1);
        r27.visitVarInsn(25, 0);
        r27.visitMethodInsn(182, r24, "hasNameFilters", "(" + r30 + ")Z");
        r27.visitVarInsn(54, r29.var("hasNameFilters"));
    L58:
        int r31 = 0;
    L59:
        if (r31 >= r13) goto L100;
        FieldInfo r32 = r28[r31];
        Class<?> r33 = r32.fieldClass;
        r27.visitLdcInsn(r32.name);
        r27.visitVarInsn(58, Context.fieldName);
        if (r33 != Byte.TYPE) goto L63;
    L96:
        FieldInfo r34 = r32;
        String r210 = r5;
        int r110 = r31;
        int r35 = r29.var(r33.getName());
        char r36 = 'I';
    L98:
        this._int(r26, r27, r34, r29, r35, r36);
    L99:
        r31 = r110 + 1;
        r5 = r210;
        goto L59
    L63:
        if (r33 == Short.TYPE) goto L96;
        if (r33 == Integer.TYPE) goto L96;
        if (r33 != Long.TYPE) goto L72;
        _long(r26, r27, r32, r29);
    L70:
        r210 = r5;
        r110 = r31;
        goto L99
    L72:
        if (r33 != Float.TYPE) goto L75;
        _float(r26, r27, r32, r29);
        goto L70
    L75:
        if (r33 != Double.TYPE) goto L78;
        _double(r26, r27, r32, r29);
        goto L70
    L78:
        if (r33 != Boolean.TYPE) goto L80;
        ASMSerializerFactory this = this;
        r26 = r26;
        r27 = r27;
        r34 = r32;
        r210 = r5;
        r35 = r29.var("boolean");
        r110 = r31;
        r36 = 'Z';
        goto L98
    L80:
        r210 = r5;
        r110 = r31;
        if (r33 != Character.TYPE) goto L84;
        r35 = r29.var("char");
        r36 = 'C';
        r34 = r32;
        goto L98
    L84:
        if (r33 != String.class) goto L87;
        _string(r26, r27, r32, r29);
        goto L99
    L87:
        if (r33 != BigDecimal.class) goto L90;
        _decimal(r26, r27, r32, r29);
        goto L99
    L90:
        if (List.class.isAssignableFrom(r33) == false) goto L93;
        _list(r26, r27, r32, r29);
        goto L99
    L93:
        if (r33.isEnum() == false) goto L95;
        _enum(r26, r27, r32, r29);
        goto L99
    L95:
        _object(r26, r27, r32, r29);
        goto L99
    L100:
        String r211 = r5;
        if (Context.access$000(r29) == true) goto L103;
        _after(r27, r29);
    L103:
        Label r37 = new Label();
        Label r38 = new Label();
        r27.visitVarInsn(21, r29.var("seperator"));
        r27.visitIntInsn(16, 123);
        r27.visitJumpInsn(160, r37);
        r27.visitVarInsn(25, r29.var(r211));
        r27.visitVarInsn(16, 123);
        String r39 = SerializeWriter;
        r27.visitMethodInsn(182, r39, "write", "(I)V");
        r27.visitLabel(r37);
        r27.visitVarInsn(25, r29.var(r211));
        r27.visitVarInsn(16, 125);
        r27.visitMethodInsn(182, r39, "write", "(I)V");
        r27.visitLabel(r38);
        r27.visitLabel(r12);
        if (Context.access$200(r29) == true) goto L118;
        r27.visitVarInsn(25, 1);
        r27.visitVarInsn(25, r29.var(r11));
        r27.visitMethodInsn(182, JSONSerializer, "setContext", "(" + SerialContext_desc + ")V");
        return;
    L118:
        return;
    L49:
        r27.visitInsn(1);
        goto L50
    L45:
        r21 = 182;
        goto L46
    L39:
        if (Context.access$000(r29) == false) goto L42;
        r27.visitVarInsn(16, 123);
        r11 = "parent";
        goto L51
    L35:
        r17 = false;
        goto L37
    L28:
        r27.visitVarInsn(25, 0);
        r27.visitVarInsn(25, 1);
        r27.visitVarInsn(25, 2);
        r27.visitVarInsn(25, 3);
        r27.visitVarInsn(25, 4);
        r27.visitVarInsn(21, 5);
        r27.visitMethodInsn(182, Context.access$300(r29), r2, "(L" + JSONSerializer + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
        r27.visitInsn(177);
        goto L29
    L21:
        if (Context.access$200(r29) == false) goto L23;
        r2 = "writeAsArrayNonContext";
        goto L25
    L23:
        r2 = "writeAsArray";
        goto L25
    }

    public JavaBeanSerializer createJavaBeanSerializer(SerializeBeanInfo r35) {
        Class<SerializeBeanInfo> r8 = SerializeBeanInfo.class;
        Class<?> r9 = r35.beanType;
        if (r9.isPrimitive() == true) goto L111;
        JSONType r10 = (JSONType) TypeUtils.getAnnotation(r9, JSONType.class);
        FieldInfo[] r11 = r35.fields;
        int r1 = r11.length;
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L15;
        FieldInfo r3 = r11[r2];
        if (r3.field != null) goto L14;
        Method r4 = r3.method;
        if (r4 == null) goto L14;
        if (r4.getDeclaringClass().isInterface() == false) goto L14;
        return new JavaBeanSerializer(r35);
    L14:
        r2 = r2 + 1;
        goto L5
    L15:
        FieldInfo[] r13 = r35.sortedFields;
        if (r13 != r35.fields) goto L18;
        boolean r15 = true;
    L20:
        if (r13.length > 256) goto L22;
        int r5 = r13.length;
        int r6 = 0;
    L24:
        if (r6 >= r5) goto L30;
        if (ASMUtils.checkName(r13[r6].getMember().getName()) == false) goto L28;
        r6 = r6 + 1;
        goto L24
    L28:
        return new JavaBeanSerializer(r35);
    L30:
        String r7 = "ASMSerializer_" + this.seed.incrementAndGet() + "_" + r9.getSimpleName();
        Package r12 = ASMSerializerFactory.class.getPackage();
        if (r12 == null) goto L33;
        String r14 = r12.getName();
        String r16 = r14 + "." + r7;
        String r17 = r14.replace('.', '/') + "/" + r7;
    L34:
        ClassWriter r18 = new ClassWriter();
        r18.visit(49, 33, r17, JavaBeanSerializer, new String[]{ObjectSerializer});
        int r19 = r13.length;
        int r20 = 0;
    L35:
        if (r20 >= r19) goto L47;
        FieldInfo r21 = r13[r20];
        if (r21.fieldClass.isPrimitive() == true) goto L46;
        if (r21.fieldClass == String.class) goto L46;
        new FieldWriter(r18, 1, r21.name + "_asm_fieldType", "Ljava/lang/reflect/Type;").visitEnd();
        if (List.class.isAssignableFrom(r21.fieldClass) == false) goto L44;
        new FieldWriter(r18, 1, r21.name + "_asm_list_item_ser_", ObjectSerializer_desc).visitEnd();
    L44:
        new FieldWriter(r18, 1, r21.name + "_asm_ser_", ObjectSerializer_desc).visitEnd();
    L46:
        r20 = r20 + 1;
        r19 = r19;
        r16 = r16;
        goto L35
    L47:
        String r23 = r16;
        MethodWriter r22 = new MethodWriter(r18, 1, "<init>", "(" + ASMUtils.desc(r8) + ")V", null, null);
        int r110 = 25;
        r22.visitVarInsn(25, 0);
        r22.visitVarInsn(25, 1);
        r22.visitMethodInsn(183, JavaBeanSerializer, "<init>", "(" + ASMUtils.desc(r8) + ")V");
        int r24 = 0;
    L49:
        if (r24 >= r13.length) goto L62;
        FieldInfo r25 = r13[r24];
        if (r25.fieldClass.isPrimitive() == false) goto L53;
    L60:
        r18 = r18;
    L61:
        r24 = r24 + 1;
        r18 = r18;
        r110 = 25;
        goto L49
    L53:
        if (r25.fieldClass == String.class) goto L60;
        r22.visitVarInsn(r110, 0);
        if (r25.method == null) goto L58;
        r22.visitLdcInsn(Type.getType(ASMUtils.desc(r25.declaringClass)));
        r22.visitLdcInsn(r25.method.getName());
        r22.visitMethodInsn(184, ASMUtils.type(ASMUtils.class), "getMethodType", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Type;");
    L59:
        r22.visitFieldInsn(181, r17, r25.name + "_asm_fieldType", "Ljava/lang/reflect/Type;");
        goto L61
    L58:
        r22.visitVarInsn(25, 0);
        r22.visitLdcInsn(Integer.valueOf(r24));
        r22.visitMethodInsn(183, JavaBeanSerializer, "getFieldType", "(I)Ljava/lang/reflect/Type;");
        goto L59
    L62:
        ClassWriter r111 = r18;
        r22.visitInsn(177);
        r22.visitMaxs(4, 4);
        r22.visitEnd();
        if (r10 == null) goto L70;
        SerializerFeature[] r26 = r10.serialzeFeatures();
        int r27 = r26.length;
        int r28 = 0;
    L65:
        if (r28 >= r27) goto L70;
        if (r26[r28] == SerializerFeature.DisableCircularReferenceDetect) goto L68;
        r28 = r28 + 1;
        goto L65
    L68:
        boolean r29 = true;
    L71:
        int r30 = 0;
    L72:
        Class<SerializeBeanInfo> r210 = r8;
        if (r30 >= 3) goto L95;
        if (r30 != 0) goto L77;
        String r112 = "write";
        boolean r211 = r29;
        boolean r113 = true;
    L80:
        ClassWriter r31 = r111;
        String r32 = r23;
        int r212 = r30;
        String r33 = r17;
        Context r34 = new Context(r13, r35, r17, r113, r211);
        StringBuilder r36 = new StringBuilder();
        r36.append("(L");
        String r37 = JSONSerializer;
        r36.append(r37);
        r36.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
        MethodWriter r38 = new MethodWriter(r31, 1, r112, r36.toString(), null, new String[]{"java/io/IOException"});
        Label r39 = new Label();
        r38.visitVarInsn(25, 2);
        r38.visitJumpInsn(199, r39);
        r38.visitVarInsn(25, 1);
        r38.visitMethodInsn(182, r37, "writeNull", "()V");
        r38.visitInsn(177);
        r38.visitLabel(r39);
        r38.visitVarInsn(25, 1);
        r38.visitFieldInsn(180, r37, "out", SerializeWriter_desc);
        r38.visitVarInsn(58, r34.var("out"));
        if (r15 == false) goto L83;
    L88:
        String r114 = r33;
    L90:
        if (Context.access$000(r34) == false) goto L93;
        if (r211 == true) goto L93;
        Label r40 = new Label();
        Label r41 = new Label();
        r38.visitVarInsn(25, 0);
        r38.visitVarInsn(25, 1);
        r38.visitMethodInsn(182, JavaBeanSerializer, "writeDirect", "(L" + r37 + ";)Z");
        r38.visitJumpInsn(154, r41);
        r38.visitVarInsn(25, 0);
        r38.visitVarInsn(25, 1);
        r38.visitVarInsn(25, 2);
        r38.visitVarInsn(25, 3);
        r38.visitVarInsn(25, 4);
        r38.visitVarInsn(21, 5);
        r38.visitMethodInsn(182, r114, "writeNormal", "(L" + r37 + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
        r38.visitInsn(177);
        r38.visitLabel(r41);
        r38.visitVarInsn(25, r34.var("out"));
        r38.visitLdcInsn(Integer.valueOf(SerializerFeature.DisableCircularReferenceDetect.mask));
        r38.visitMethodInsn(182, SerializeWriter, "isEnabled", "(I)Z");
        r38.visitJumpInsn(153, r40);
        r38.visitVarInsn(25, 0);
        r38.visitVarInsn(25, 1);
        r38.visitVarInsn(25, 2);
        r38.visitVarInsn(25, 3);
        r38.visitVarInsn(25, 4);
        r38.visitVarInsn(21, 5);
        r38.visitMethodInsn(182, r114, "writeDirectNonContext", "(L" + r37 + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
        int r42 = 177;
        r38.visitInsn(177);
        r38.visitLabel(r40);
    L94:
        r38.visitVarInsn(25, 2);
        r38.visitTypeInsn(192, ASMUtils.type(r9));
        r38.visitVarInsn(58, r34.var("entity"));
        generateWriteMethod(r9, r38, r13, r34);
        r38.visitInsn(r42);
        r38.visitMaxs(7, Context.access$100(r34) + 2);
        r38.visitEnd();
        r30 = r212 + 1;
        r17 = r114;
        r10 = r10;
        r15 = r15;
        r8 = r210;
        r11 = r11;
        r111 = r31;
        r23 = r32;
    L93:
        r42 = 177;
        goto L94
    L83:
        if (Context.access$000(r34) == true) goto L88;
        if (r10 != null) goto L86;
    L87:
        Label r43 = new Label();
        r38.visitVarInsn(25, r34.var("out"));
        r38.visitMethodInsn(182, SerializeWriter, "isSortField", "()Z");
        r38.visitJumpInsn(154, r43);
        r38.visitVarInsn(25, 0);
        r38.visitVarInsn(25, 1);
        r38.visitVarInsn(25, 2);
        r38.visitVarInsn(25, 3);
        r38.visitVarInsn(25, 4);
        r38.visitVarInsn(21, 5);
        r114 = r33;
        r38.visitMethodInsn(182, r114, "writeUnsorted", "(L" + r37 + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
        r38.visitInsn(177);
        r38.visitLabel(r43);
        goto L90
    L86:
        if (r10.alphabetic() == false) goto L88;
    L77:
        if (r30 != 1) goto L79;
        r112 = "writeNormal";
        r211 = r29;
        r113 = false;
        goto L80
    L79:
        r112 = "writeDirectNonContext";
        r113 = true;
        r211 = true;
        goto L80
    L95:
        String r115 = r17;
        FieldInfo[] r213 = r11;
        ClassWriter r310 = r111;
        String r311 = r23;
        if (r15 == true) goto L99;
        Context r44 = new Context(r13, r35, r115, false, r29);
        StringBuilder r45 = new StringBuilder();
        r45.append("(L");
        String r46 = JSONSerializer;
        r45.append(r46);
        r45.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
        MethodWriter r47 = new MethodWriter(r310, 1, "writeUnsorted", r45.toString(), null, new String[]{"java/io/IOException"});
        r47.visitVarInsn(25, 1);
        r47.visitFieldInsn(180, r46, "out", SerializeWriter_desc);
        r47.visitVarInsn(58, r44.var("out"));
        r47.visitVarInsn(25, 2);
        r47.visitTypeInsn(192, ASMUtils.type(r9));
        r47.visitVarInsn(58, r44.var("entity"));
        generateWriteMethod(r9, r47, r213, r44);
        r47.visitInsn(177);
        r47.visitMaxs(7, Context.access$100(r44) + 2);
        r47.visitEnd();
    L99:
        int r48 = 3;
        int r49 = 0;
    L100:
        if (r49 >= r48) goto L108;
        if (r49 != 0) goto L104;
        String r116 = "writeAsArray";
        boolean r117 = r29;
        boolean r118 = true;
    L107:
        Context r50 = new Context(r13, r35, r115, r118, r117);
        StringBuilder r51 = new StringBuilder();
        r51.append("(L");
        String r52 = JSONSerializer;
        r51.append(r52);
        r51.append(";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
        MethodWriter r53 = new MethodWriter(r310, 1, r116, r51.toString(), null, new String[]{"java/io/IOException"});
        r53.visitVarInsn(25, 1);
        r53.visitFieldInsn(180, r52, "out", SerializeWriter_desc);
        r53.visitVarInsn(58, r50.var("out"));
        r53.visitVarInsn(25, 2);
        r53.visitTypeInsn(192, ASMUtils.type(r9));
        r53.visitVarInsn(58, r50.var("entity"));
        generateWriteAsArray(r9, r53, r13, r50);
        r53.visitInsn(177);
        r53.visitMaxs(7, Context.access$100(r50) + 2);
        r53.visitEnd();
        r49 = r49 + 1;
        r48 = 3;
        goto L100
    L104:
        if (r49 != 1) goto L106;
        r116 = "writeAsArrayNormal";
        r117 = r29;
        r118 = false;
        goto L107
    L106:
        r116 = "writeAsArrayNonContext";
        r118 = true;
        r117 = true;
        goto L107
    L108:
        byte[] r54 = r310.toByteArray();
        return (JavaBeanSerializer) this.classLoader.defineClassPublic(r311, r54, 0, r54.length).getConstructor(new Class[]{r210}).newInstance(new Object[]{r35});
    L70:
        r29 = false;
        goto L71
    L33:
        r16 = r7;
        r17 = r16;
        goto L34
    L22:
        return new JavaBeanSerializer(r35);
    L18:
        r15 = false;
        goto L20
    L111:
        throw new JSONException("unsupportd class " + r9.getName());
    }
}
