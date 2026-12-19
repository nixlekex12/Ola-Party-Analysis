package com.tradplus.ads.common.serialization.parser.deserializer;

import com.inmobi.commons.core.configs.CrashConfig;
import com.tradplus.ads.common.serialization.asm.ClassWriter;
import com.tradplus.ads.common.serialization.asm.FieldWriter;
import com.tradplus.ads.common.serialization.asm.Label;
import com.tradplus.ads.common.serialization.asm.MethodVisitor;
import com.tradplus.ads.common.serialization.asm.MethodWriter;
import com.tradplus.ads.common.serialization.asm.Opcodes;
import com.tradplus.ads.common.serialization.asm.Type;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.Feature;
import com.tradplus.ads.common.serialization.parser.JSONLexer;
import com.tradplus.ads.common.serialization.parser.JSONLexerBase;
import com.tradplus.ads.common.serialization.parser.ParseContext;
import com.tradplus.ads.common.serialization.parser.ParserConfig;
import com.tradplus.ads.common.serialization.parser.SymbolTable;
import com.tradplus.ads.common.serialization.util.ASMClassLoader;
import com.tradplus.ads.common.serialization.util.ASMUtils;
import com.tradplus.ads.common.serialization.util.FieldInfo;
import com.tradplus.ads.common.serialization.util.JavaBeanInfo;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class ASMDeserializerFactory implements Opcodes {
    static final String DefaultJSONParser = null;
    static final String JSONLexerBase = null;
    public final ASMClassLoader classLoader;
    protected final AtomicLong seed;

    static class Context {
        private final JavaBeanInfo beanInfo;
        private final String className;
        private final Class<?> clazz;
        private FieldInfo[] fieldInfoList;
        private int variantIndex;
        private final Map<String, Integer> variants;

        public Context(String r1, ParserConfig r2, JavaBeanInfo r3, int r4) {
            this.variantIndex = -1;
            this.variants = new HashMap();
            this.className = r1;
            this.clazz = r3.clazz;
            this.variantIndex = r4;
            this.beanInfo = r3;
            this.fieldInfoList = r3.fields;
        }

        static /* synthetic */ JavaBeanInfo access$000(Context r0) {
            return r0.beanInfo;
        }

        static /* synthetic */ int access$100(Context r0) {
            return r0.variantIndex;
        }

        static /* synthetic */ FieldInfo[] access$200(Context r0) {
            return r0.fieldInfoList;
        }

        static /* synthetic */ FieldInfo[] access$202(Context r0, FieldInfo[] r1) {
            r0.fieldInfoList = r1;
            return r1;
        }

        static /* synthetic */ String access$300(Context r0) {
            return r0.className;
        }

        static /* synthetic */ Class access$400(Context r0) {
            return r0.clazz;
        }

        public Class<?> getInstClass() {
            Class<?> r0 = this.beanInfo.builderClass;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return this.clazz;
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
        DefaultJSONParser = ASMUtils.type(DefaultJSONParser.class);
        JSONLexerBase = ASMUtils.type(JSONLexerBase.class);
    }

    public ASMDeserializerFactory(ClassLoader r2) {
        this.seed = new AtomicLong();
        if ((r2 instanceof ASMClassLoader) == false) goto L5;
        ASMClassLoader r3 = (ASMClassLoader) r2;
    L6:
        this.classLoader = r3;
        return;
    L5:
        r3 = new ASMClassLoader(r2);
        goto L6
    }

    private void _batchSet(Context r2, MethodVisitor r3) {
        _batchSet(r2, r3, true);
    }

    private void _batchSet(Context r5, MethodVisitor r6, boolean r7) {
        int r0 = Context.access$200(r5).length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L11;
        Label r2 = new Label();
        if (r7 == false) goto L7;
        _isFlag(r6, r5, r1, r2);
    L7:
        _loadAndSet(r5, r6, Context.access$200(r5)[r1]);
        if (r7 == false) goto L10;
        r6.visitLabel(r2);
    L10:
        r1 = r1 + 1;
        goto L3
    }

    private void _createInstance(ClassWriter r9, Context r10) {
        if (Modifier.isPublic(Context.access$000(r10).defaultConstructor.getModifiers()) == true) goto L5;
        return;
    L5:
        MethodWriter r0 = new MethodWriter(r9, 1, "createInstance", "(L" + DefaultJSONParser + ";Ljava/lang/reflect/Type;)Ljava/lang/Object;", null, null);
        r0.visitTypeInsn(187, ASMUtils.type(r10.getInstClass()));
        r0.visitInsn(89);
        r0.visitMethodInsn(183, ASMUtils.type(r10.getInstClass()), "<init>", "()V");
        r0.visitInsn(176);
        r0.visitMaxs(3, 3);
        r0.visitEnd();
    }

    private void _createInstance(Context r9, MethodVisitor r10) {
        Constructor<?> r1 = Context.access$000(r9).defaultConstructor;
        if (Modifier.isPublic(r1.getModifiers()) == false) goto L5;
        r10.visitTypeInsn(187, ASMUtils.type(r9.getInstClass()));
        r10.visitInsn(89);
        r10.visitMethodInsn(183, ASMUtils.type(r1.getDeclaringClass()), "<init>", "()V");
    L6:
        r10.visitVarInsn(58, r9.var("instance"));
        return;
    L5:
        r10.visitVarInsn(25, 0);
        r10.visitVarInsn(25, 1);
        r10.visitVarInsn(25, 0);
        r10.visitFieldInsn(180, ASMUtils.type(JavaBeanDeserializer.class), "clazz", "Ljava/lang/Class;");
        r10.visitMethodInsn(183, ASMUtils.type(JavaBeanDeserializer.class), "createInstance", "(L" + DefaultJSONParser + ";Ljava/lang/reflect/Type;)Ljava/lang/Object;");
        r10.visitTypeInsn(192, ASMUtils.type(r9.getInstClass()));
        goto L6
    }

    private void _deserObject(Context r17, MethodVisitor r18, FieldInfo r19, Class<?> r20, int r21) {
        _getFieldDeser(r17, r18, r19);
        Label r4 = new Label();
        Label r5 = new Label();
        if ((r19.parserFeatures & Feature.SupportArrayToBean.mask) == 0) goto L9;
        r18.visitInsn(89);
        r18.visitTypeInsn(193, ASMUtils.type(JavaBeanDeserializer.class));
        r18.visitJumpInsn(153, r4);
        r18.visitTypeInsn(192, ASMUtils.type(JavaBeanDeserializer.class));
        r18.visitVarInsn(25, 1);
        if ((r19.fieldType instanceof Class) == false) goto L7;
        r18.visitLdcInsn(Type.getType(ASMUtils.desc(r19.fieldClass)));
    L8:
        r18.visitLdcInsn(r19.name);
        r18.visitLdcInsn(Integer.valueOf(r19.parserFeatures));
        r18.visitMethodInsn(182, ASMUtils.type(JavaBeanDeserializer.class), "deserialze", "(L" + DefaultJSONParser + ";Ljava/lang/reflect/Type;Ljava/lang/Object;I)Ljava/lang/Object;");
        r18.visitTypeInsn(192, ASMUtils.type(r20));
        r18.visitVarInsn(58, r17.var(r19.name + "_asm"));
        r18.visitJumpInsn(167, r5);
        r18.visitLabel(r4);
        goto L9
    L7:
        r18.visitVarInsn(25, 0);
        r18.visitLdcInsn(Integer.valueOf(r21));
        r18.visitMethodInsn(182, ASMUtils.type(JavaBeanDeserializer.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
    L9:
        r18.visitVarInsn(25, 1);
        if ((r19.fieldType instanceof Class) == false) goto L12;
        r18.visitLdcInsn(Type.getType(ASMUtils.desc(r19.fieldClass)));
    L13:
        r18.visitLdcInsn(r19.name);
        r18.visitMethodInsn(185, ASMUtils.type(ObjectDeserializer.class), "deserialze", "(L" + DefaultJSONParser + ";Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;");
        r18.visitTypeInsn(192, ASMUtils.type(r20));
        r18.visitVarInsn(58, r17.var(r19.name + "_asm"));
        r18.visitLabel(r5);
        return;
    L12:
        r18.visitVarInsn(25, 0);
        r18.visitLdcInsn(Integer.valueOf(r21));
        r18.visitMethodInsn(182, ASMUtils.type(JavaBeanDeserializer.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
        goto L13
    }

    private void _deserialize_endCheck(Context r5, MethodVisitor r6, Label r7) {
        r6.visitIntInsn(21, r5.var("matchedCount"));
        r6.visitJumpInsn(158, r7);
        r6.visitVarInsn(25, r5.var("lexer"));
        r6.visitMethodInsn(182, JSONLexerBase, "token", "()I");
        r6.visitLdcInsn(13);
        r6.visitJumpInsn(160, r7);
        _quickNextTokenComma(r5, r6);
    }

    private void _deserialze(ClassWriter r31, Context r32) {
        ASMDeserializerFactory r8 = this;
        if (Context.access$200(r32).length != 0) goto L5;
        return;
    L5:
        FieldInfo[] r0 = Context.access$200(r32);
        int r1 = r0.length;
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L19;
        FieldInfo r3 = r0[r2];
        Class<?> r4 = r3.fieldClass;
        java.lang.reflect.Type r5 = r3.fieldType;
        if (r4 == Character.TYPE) goto L9;
        if (Collection.class.isAssignableFrom(r4) == false) goto L18;
        if ((r5 instanceof ParameterizedType) == false) goto L17;
        if ((((ParameterizedType) r5).getActualTypeArguments()[0] instanceof Class) == true) goto L18;
        return;
    L17:
        return;
    L18:
        r2 = r2 + 1;
        goto L6
    L9:
        return;
    L19:
        JavaBeanInfo r6 = Context.access$000(r32);
        Context.access$202(r32, r6.sortedFields);
        StringBuilder r7 = new StringBuilder();
        r7.append("(L");
        String r9 = DefaultJSONParser;
        r7.append(r9);
        r7.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;I)Ljava/lang/Object;");
        MethodWriter r10 = new MethodWriter(r31, 1, "deserialze", r7.toString(), null, null);
        Label r11 = new Label();
        Label r12 = new Label();
        Label r13 = new Label();
        Label r14 = new Label();
        r8.defineVarLexer(r32, r10);
        Label r15 = new Label();
        r10.visitVarInsn(25, r32.var("lexer"));
        String r16 = JSONLexerBase;
        r10.visitMethodInsn(182, r16, "token", "()I");
        r10.visitLdcInsn(14);
        r10.visitJumpInsn(160, r15);
        int r17 = r6.parserFeatures;
        Feature r18 = Feature.SupportArrayToBean;
        if ((r17 & r18.mask) != 0) goto L22;
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitVarInsn(21, 4);
        r10.visitLdcInsn(Integer.valueOf(r18.mask));
        r10.visitMethodInsn(182, r16, "isEnabled", "(II)Z");
        r10.visitJumpInsn(153, r15);
    L22:
        r10.visitVarInsn(25, 0);
        r10.visitVarInsn(25, 1);
        r10.visitVarInsn(25, 2);
        r10.visitVarInsn(25, 3);
        r10.visitInsn(1);
        r10.visitMethodInsn(183, Context.access$300(r32), "deserialzeArrayMapping", "(L" + r9 + ";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;");
        r10.visitInsn(176);
        r10.visitLabel(r15);
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitLdcInsn(Integer.valueOf(Feature.SortFeidFastMatch.mask));
        r10.visitMethodInsn(182, r16, "isEnabled", "(I)Z");
        Label r19 = new Label();
        r10.visitJumpInsn(154, r19);
        r10.visitJumpInsn(CrashConfig.DEFAULT_MAX_NO_OF_LINES, r12);
        r10.visitLabel(r19);
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitLdcInsn(Context.access$400(r32).getName());
        r10.visitMethodInsn(182, r16, "scanType", "(Ljava/lang/String;)I");
        r10.visitLdcInsn(-1);
        Label r20 = new Label();
        r10.visitJumpInsn(160, r20);
        r10.visitJumpInsn(CrashConfig.DEFAULT_MAX_NO_OF_LINES, r12);
        r10.visitLabel(r20);
        r10.visitVarInsn(25, 1);
        r10.visitMethodInsn(182, r9, "getContext", "()" + ASMUtils.desc(ParseContext.class));
        r10.visitVarInsn(58, r32.var("mark_context"));
        r10.visitInsn(3);
        r10.visitVarInsn(54, r32.var("matchedCount"));
        r8._createInstance(r32, r10);
        r10.visitVarInsn(25, 1);
        r10.visitMethodInsn(182, r9, "getContext", "()" + ASMUtils.desc(ParseContext.class));
        r10.visitVarInsn(58, r32.var("context"));
        r10.visitVarInsn(25, 1);
        r10.visitVarInsn(25, r32.var("context"));
        r10.visitVarInsn(25, r32.var("instance"));
        r10.visitVarInsn(25, 3);
        r10.visitMethodInsn(182, r9, "setContext", "(" + ASMUtils.desc(ParseContext.class) + "Ljava/lang/Object;Ljava/lang/Object;)" + ASMUtils.desc(ParseContext.class));
        r10.visitVarInsn(58, r32.var("childContext"));
        r10.visitVarInsn(25, r32.var("lexer"));
        String r21 = "matchStat";
        String r22 = "I";
        r10.visitFieldInsn(180, r16, "matchStat", "I");
        r10.visitLdcInsn(4);
        r10.visitJumpInsn(159, r13);
        int r23 = 3;
        r10.visitInsn(3);
        r10.visitIntInsn(54, r32.var("matchStat"));
        int r24 = Context.access$200(r32).length;
        int r25 = 0;
    L23:
        if (r25 >= r24) goto L25;
        r10.visitInsn(r23);
        r10.visitVarInsn(54, r32.var("_asm_flag_" + (r25 / 32)));
        r25 = r25 + 32;
        r23 = 3;
        goto L23
    L25:
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitLdcInsn(Integer.valueOf(Feature.InitStringFieldAsEmpty.mask));
        r10.visitMethodInsn(182, JSONLexerBase, "isEnabled", "(I)Z");
        r10.visitIntInsn(54, r32.var("initStringFieldAsEmpty"));
        int r26 = 0;
    L27:
        if (r26 >= r24) goto L55;
        FieldInfo r27 = Context.access$200(r32)[r26];
        Class<?> r28 = r27.fieldClass;
        if (r28 != Boolean.TYPE) goto L31;
    L53:
        r11 = r11;
        r12 = r12;
        r13 = r13;
        r14 = r14;
        r10.visitInsn(3);
        r10.visitVarInsn(54, r32.var(r27.name + "_asm"));
    L54:
        r26 = r26 + 1;
        r8 = this;
        r12 = r12;
        r13 = r13;
        r14 = r14;
        r11 = r11;
        goto L27
    L31:
        if (r28 == Byte.TYPE) goto L53;
        if (r28 == Short.TYPE) goto L53;
        if (r28 == Integer.TYPE) goto L53;
        if (r28 != Long.TYPE) goto L43;
        r10.visitInsn(9);
        int r29 = r32.var(r27.name + "_asm", 2);
        int r30 = 55;
    L40:
        r10.visitVarInsn(r30, r29);
        r11 = r11;
        r12 = r12;
        r13 = r13;
        r14 = r14;
        goto L54
    L43:
        if (r28 != Float.TYPE) goto L46;
        r10.visitInsn(11);
        r29 = r32.var(r27.name + "_asm");
        r30 = 56;
        goto L40
    L46:
        if (r28 != Double.TYPE) goto L49;
        r10.visitInsn(14);
        r29 = r32.var(r27.name + "_asm", 2);
        r30 = 57;
        goto L40
    L49:
        if (r28 != String.class) goto L51;
        Label r33 = new Label();
        Label r110 = new Label();
        r10.visitVarInsn(21, r32.var("initStringFieldAsEmpty"));
        r10.visitJumpInsn(153, r110);
        r8._setFlag(r10, r32, r26);
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitMethodInsn(182, JSONLexerBase, "stringDefaultValue", "()Ljava/lang/String;");
        r10.visitJumpInsn(167, r33);
        r10.visitLabel(r110);
        r10.visitInsn(1);
        r10.visitLabel(r33);
    L52:
        r10.visitTypeInsn(192, ASMUtils.type(r28));
        r10.visitVarInsn(58, r32.var(r27.name + "_asm"));
        goto L54
    L51:
        r10.visitInsn(1);
        goto L52
    L55:
        Label r210 = r11;
        Label r211 = r12;
        Label r212 = r13;
        Label r213 = r14;
        int r34 = 0;
    L56:
        if (r34 >= r24) goto L149;
        FieldInfo r35 = Context.access$200(r32)[r34];
        Class<?> r36 = r35.fieldClass;
        java.lang.reflect.Type r37 = r35.fieldType;
        Label r111 = new Label();
        if (r36 != Boolean.TYPE) goto L61;
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitVarInsn(25, 0);
        r10.visitFieldInsn(180, Context.access$300(r32), r35.name + "_asm_prefix__", "[C");
        r10.visitMethodInsn(182, JSONLexerBase, "scanFieldBoolean", "([C)Z");
        int r38 = r32.var(r35.name + "_asm");
        int r214 = r24;
        int r39 = 54;
    L60:
        ASMDeserializerFactory r112 = this;
    L136:
        r10.visitVarInsn(r39, r38);
    L137:
        r10.visitVarInsn(25, r32.var("lexer"));
        String r40 = JSONLexerBase;
        r10.visitFieldInsn(180, r40, r21, r22);
        Label r41 = new Label();
        r10.visitJumpInsn(158, r41);
        int r113 = r34;
        r112._setFlag(r10, r32, r113);
        r10.visitLabel(r41);
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitFieldInsn(180, r40, r21, r22);
        r10.visitInsn(89);
        r10.visitVarInsn(54, r32.var(r21));
        r10.visitLdcInsn(-1);
        Label r42 = r210;
        r10.visitJumpInsn(159, r42);
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitFieldInsn(180, r40, r21, r22);
        Label r43 = r111;
        r10.visitJumpInsn(158, r43);
        r10.visitVarInsn(21, r32.var("matchedCount"));
        r10.visitInsn(4);
        r10.visitInsn(96);
        r10.visitVarInsn(54, r32.var("matchedCount"));
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitFieldInsn(180, r40, r21, r22);
        r10.visitLdcInsn(4);
        Label r114 = r213;
        r10.visitJumpInsn(159, r114);
        r10.visitLabel(r43);
        if (r113 != (r214 - 1)) goto L140;
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitFieldInsn(180, r40, r21, r22);
        r10.visitLdcInsn(4);
        r10.visitJumpInsn(160, r42);
    L140:
        String r215 = r22;
        String r216 = r21;
        Label r44 = r42;
        MethodWriter r115 = r10;
        int r217 = r214;
    L148:
        r34 = r113 + 1;
        r10 = r115;
        r22 = r215;
        r21 = r216;
        r24 = r217;
        r210 = r44;
        r213 = r114;
        goto L56
    L61:
        r214 = r24;
        if (r36 != Byte.TYPE) goto L64;
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitVarInsn(25, 0);
        r10.visitFieldInsn(180, Context.access$300(r32), r35.name + "_asm_prefix__", "[C");
        r10.visitMethodInsn(182, JSONLexerBase, "scanFieldInt", "([C)I");
        r38 = r32.var(r35.name + "_asm");
        r39 = 54;
        goto L60
    L64:
        r111 = r111;
        r34 = r34;
        if (r36 != Byte.class) goto L69;
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitVarInsn(25, 0);
        r10.visitFieldInsn(180, Context.access$300(r32), r35.name + "_asm_prefix__", "[C");
        String r45 = JSONLexerBase;
        r10.visitMethodInsn(182, r45, "scanFieldInt", "([C)I");
        r10.visitMethodInsn(184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
        r10.visitVarInsn(58, r32.var(r35.name + "_asm"));
        Label r46 = new Label();
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitFieldInsn(180, r45, r21, r22);
        r10.visitLdcInsn(5);
        r10.visitJumpInsn(160, r46);
        r10.visitInsn(1);
        StringBuilder r47 = new StringBuilder();
    L100:
        r47.append(r35.name);
        r47.append("_asm");
        r10.visitVarInsn(58, r32.var(r47.toString()));
        r10.visitLabel(r46);
        r112 = this;
        goto L137
    L69:
        if (r36 != Short.TYPE) goto L74;
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitVarInsn(25, 0);
        r10.visitFieldInsn(180, Context.access$300(r32), r35.name + "_asm_prefix__", "[C");
        r10.visitMethodInsn(182, JSONLexerBase, "scanFieldInt", "([C)I");
        StringBuilder r48 = new StringBuilder();
    L71:
        r48.append(r35.name);
        r48.append("_asm");
        r38 = r32.var(r48.toString());
        r39 = 54;
    L72:
        r112 = this;
        goto L136
    L74:
        if (r36 != Short.class) goto L77;
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitVarInsn(25, 0);
        r10.visitFieldInsn(180, Context.access$300(r32), r35.name + "_asm_prefix__", "[C");
        String r49 = JSONLexerBase;
        r10.visitMethodInsn(182, r49, "scanFieldInt", "([C)I");
        r10.visitMethodInsn(184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
        r10.visitVarInsn(58, r32.var(r35.name + "_asm"));
        r46 = new Label();
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitFieldInsn(180, r49, r21, r22);
        r10.visitLdcInsn(5);
        r10.visitJumpInsn(160, r46);
        r10.visitInsn(1);
        r47 = new StringBuilder();
        goto L100
    L77:
        if (r36 != Integer.TYPE) goto L80;
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitVarInsn(25, 0);
        r10.visitFieldInsn(180, Context.access$300(r32), r35.name + "_asm_prefix__", "[C");
        r10.visitMethodInsn(182, JSONLexerBase, "scanFieldInt", "([C)I");
        r48 = new StringBuilder();
        goto L71
    L80:
        if (r36 != Integer.class) goto L83;
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitVarInsn(25, 0);
        r10.visitFieldInsn(180, Context.access$300(r32), r35.name + "_asm_prefix__", "[C");
        String r50 = JSONLexerBase;
        r10.visitMethodInsn(182, r50, "scanFieldInt", "([C)I");
        r10.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
        r10.visitVarInsn(58, r32.var(r35.name + "_asm"));
        r46 = new Label();
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitFieldInsn(180, r50, r21, r22);
        r10.visitLdcInsn(5);
        r10.visitJumpInsn(160, r46);
        r10.visitInsn(1);
        r47 = new StringBuilder();
        goto L100
    L83:
        if (r36 != Long.TYPE) goto L86;
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitVarInsn(25, 0);
        r10.visitFieldInsn(180, Context.access$300(r32), r35.name + "_asm_prefix__", "[C");
        r10.visitMethodInsn(182, JSONLexerBase, "scanFieldLong", "([C)J");
        r38 = r32.var(r35.name + "_asm", 2);
        r39 = 55;
        goto L72
    L86:
        if (r36 != Long.class) goto L89;
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitVarInsn(25, 0);
        r10.visitFieldInsn(180, Context.access$300(r32), r35.name + "_asm_prefix__", "[C");
        String r51 = JSONLexerBase;
        r10.visitMethodInsn(182, r51, "scanFieldLong", "([C)J");
        r10.visitMethodInsn(184, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
        r10.visitVarInsn(58, r32.var(r35.name + "_asm"));
        r46 = new Label();
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitFieldInsn(180, r51, r21, r22);
        r10.visitLdcInsn(5);
        r10.visitJumpInsn(160, r46);
        r10.visitInsn(1);
        r47 = new StringBuilder();
        goto L100
    L89:
        if (r36 != Float.TYPE) goto L92;
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitVarInsn(25, 0);
        r10.visitFieldInsn(180, Context.access$300(r32), r35.name + "_asm_prefix__", "[C");
        r10.visitMethodInsn(182, JSONLexerBase, "scanFieldFloat", "([C)F");
        r38 = r32.var(r35.name + "_asm");
        r39 = 56;
        goto L72
    L92:
        if (r36 != Float.class) goto L95;
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitVarInsn(25, 0);
        r10.visitFieldInsn(180, Context.access$300(r32), r35.name + "_asm_prefix__", "[C");
        String r52 = JSONLexerBase;
        r10.visitMethodInsn(182, r52, "scanFieldFloat", "([C)F");
        r10.visitMethodInsn(184, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
        r10.visitVarInsn(58, r32.var(r35.name + "_asm"));
        r46 = new Label();
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitFieldInsn(180, r52, r21, r22);
        r10.visitLdcInsn(5);
        r10.visitJumpInsn(160, r46);
        r10.visitInsn(1);
        r47 = new StringBuilder();
        goto L100
    L95:
        if (r36 != Double.TYPE) goto L98;
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitVarInsn(25, 0);
        r10.visitFieldInsn(180, Context.access$300(r32), r35.name + "_asm_prefix__", "[C");
        r10.visitMethodInsn(182, JSONLexerBase, "scanFieldDouble", "([C)D");
        r38 = r32.var(r35.name + "_asm", 2);
        r39 = 57;
        goto L72
    L98:
        if (r36 != Double.class) goto L102;
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitVarInsn(25, 0);
        r10.visitFieldInsn(180, Context.access$300(r32), r35.name + "_asm_prefix__", "[C");
        String r53 = JSONLexerBase;
        r10.visitMethodInsn(182, r53, "scanFieldDouble", "([C)D");
        r10.visitMethodInsn(184, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
        r10.visitVarInsn(58, r32.var(r35.name + "_asm"));
        r46 = new Label();
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitFieldInsn(180, r53, r21, r22);
        r10.visitLdcInsn(5);
        r10.visitJumpInsn(160, r46);
        r10.visitInsn(1);
        r47 = new StringBuilder();
        goto L100
    L102:
        if (r36 != String.class) goto L107;
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitVarInsn(25, 0);
        r10.visitFieldInsn(180, Context.access$300(r32), r35.name + "_asm_prefix__", "[C");
        r10.visitMethodInsn(182, JSONLexerBase, "scanFieldString", "([C)Ljava/lang/String;");
        StringBuilder r54 = new StringBuilder();
    L104:
        r112 = this;
    L135:
        r54.append(r35.name);
        r54.append("_asm");
        r38 = r32.var(r54.toString());
        r39 = 58;
        goto L136
    L107:
        if (r36 != Date.class) goto L110;
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitVarInsn(25, 0);
        r10.visitFieldInsn(180, Context.access$300(r32), r35.name + "_asm_prefix__", "[C");
        r10.visitMethodInsn(182, JSONLexerBase, "scanFieldDate", "([C)Ljava/util/Date;");
        r54 = new StringBuilder();
        goto L104
    L110:
        if (r36 != UUID.class) goto L113;
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitVarInsn(25, 0);
        r10.visitFieldInsn(180, Context.access$300(r32), r35.name + "_asm_prefix__", "[C");
        r10.visitMethodInsn(182, JSONLexerBase, "scanFieldUUID", "([C)Ljava/util/UUID;");
        r54 = new StringBuilder();
        goto L104
    L113:
        if (r36 != BigDecimal.class) goto L116;
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitVarInsn(25, 0);
        r10.visitFieldInsn(180, Context.access$300(r32), r35.name + "_asm_prefix__", "[C");
        r10.visitMethodInsn(182, JSONLexerBase, "scanFieldDecimal", "([C)Ljava/math/BigDecimal;");
        r54 = new StringBuilder();
        goto L104
    L116:
        if (r36 != BigInteger.class) goto L119;
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitVarInsn(25, 0);
        r10.visitFieldInsn(180, Context.access$300(r32), r35.name + "_asm_prefix__", "[C");
        r10.visitMethodInsn(182, JSONLexerBase, "scanFieldBigInteger", "([C)Ljava/math/BigInteger;");
        r54 = new StringBuilder();
        goto L104
    L119:
        if (r36 != int[].class) goto L122;
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitVarInsn(25, 0);
        r10.visitFieldInsn(180, Context.access$300(r32), r35.name + "_asm_prefix__", "[C");
        r10.visitMethodInsn(182, JSONLexerBase, "scanFieldIntArray", "([C)[I");
        r54 = new StringBuilder();
        goto L104
    L122:
        if (r36 != float[].class) goto L125;
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitVarInsn(25, 0);
        r10.visitFieldInsn(180, Context.access$300(r32), r35.name + "_asm_prefix__", "[C");
        r10.visitMethodInsn(182, JSONLexerBase, "scanFieldFloatArray", "([C)[F");
        r54 = new StringBuilder();
        goto L104
    L125:
        if (r36 != float[][].class) goto L128;
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitVarInsn(25, 0);
        r10.visitFieldInsn(180, Context.access$300(r32), r35.name + "_asm_prefix__", "[C");
        r10.visitMethodInsn(182, JSONLexerBase, "scanFieldFloatArray2", "([C)[[F");
        r54 = new StringBuilder();
        goto L104
    L128:
        if (r36.isEnum() == false) goto L130;
        r10.visitVarInsn(25, 0);
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitVarInsn(25, 0);
        r10.visitFieldInsn(180, Context.access$300(r32), r35.name + "_asm_prefix__", "[C");
        r112 = this;
        r112._getFieldDeser(r32, r10, r35);
        r10.visitMethodInsn(182, ASMUtils.type(JavaBeanDeserializer.class), "scanEnum", "(L" + JSONLexerBase + ";[C" + ASMUtils.desc(ObjectDeserializer.class) + ")Ljava/lang/Enum;");
        r10.visitTypeInsn(192, ASMUtils.type(r36));
        r54 = new StringBuilder();
        goto L135
    L130:
        r112 = this;
        if (Collection.class.isAssignableFrom(r36) == false) goto L144;
        r10.visitVarInsn(25, r32.var("lexer"));
        r10.visitVarInsn(25, 0);
        r10.visitFieldInsn(180, Context.access$300(r32), r35.name + "_asm_prefix__", "[C");
        Class<?> r116 = TypeUtils.getCollectionItemClass(r37);
        if (r116 != String.class) goto L141;
        r10.visitLdcInsn(Type.getType(ASMUtils.desc(r36)));
        r10.visitMethodInsn(182, JSONLexerBase, "scanFieldStringArray", "([CLjava/lang/Class;)" + ASMUtils.desc(Collection.class));
        r54 = new StringBuilder();
        goto L135
    L141:
        r114 = r213;
        Label r55 = r210;
        r113 = r34;
        r215 = r22;
        r216 = r21;
        r217 = r214;
        Label r310 = r55;
        r115 = r10;
        _deserialze_list_obj(r32, r10, r55, r35, r36, r116, r113);
        if (r113 == (r217 - 1)) goto L146;
    L147:
        r44 = r310;
    L146:
        r44 = r310;
        r112._deserialize_endCheck(r32, r115, r44);
        goto L148
    L144:
        r215 = r22;
        r115 = r10;
        r114 = r213;
        r310 = r210;
        r217 = r214;
        r113 = r34;
        r216 = r21;
        _deserialze_obj(r32, r115, r310, r35, r36, r113);
        if (r113 != (r217 - 1)) goto L147;
    L149:
        MethodWriter r117 = r10;
        Label r56 = r210;
        int r218 = r24;
        r117.visitLabel(r213);
        if (Context.access$400(r32).isInterface() == false) goto L152;
    L154:
        r117.visitLabel(r212);
        _setContext(r32, r117);
        r117.visitVarInsn(25, r32.var("instance"));
        Method r57 = Context.access$000(r32).buildMethod;
        if (r57 == null) goto L157;
        r117.visitMethodInsn(182, ASMUtils.type(r32.getInstClass()), r57.getName(), "()" + ASMUtils.desc(r57.getReturnType()));
    L157:
        r117.visitInsn(176);
        r117.visitLabel(r56);
        _batchSet(r32, r117);
        r117.visitVarInsn(25, 0);
        r117.visitVarInsn(25, 1);
        r117.visitVarInsn(25, 2);
        r117.visitVarInsn(25, 3);
        r117.visitVarInsn(25, r32.var("instance"));
        r117.visitVarInsn(21, 4);
        int r58 = r218 / 32;
        if (r218 == 0) goto L163;
        if ((r218 % 32) == 0) goto L163;
        r58 = r58 + 1;
    L163:
        if (r58 != 1) goto L165;
        r117.visitInsn(4);
    L166:
        r117.visitIntInsn(188, 10);
        int r59 = 0;
    L167:
        if (r59 >= r58) goto L176;
        r117.visitInsn(89);
        if (r59 != 0) goto L172;
        r117.visitInsn(3);
    L175:
        r117.visitVarInsn(21, r32.var("_asm_flag_" + r59));
        r117.visitInsn(79);
        r59 = r59 + 1;
        goto L167
    L172:
        if (r59 != 1) goto L174;
        r117.visitInsn(4);
        goto L175
    L174:
        r117.visitIntInsn(16, r59);
        goto L175
    L176:
        String r60 = ASMUtils.type(JavaBeanDeserializer.class);
        StringBuilder r61 = new StringBuilder();
        r61.append("(L");
        String r62 = DefaultJSONParser;
        r61.append(r62);
        r61.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;I[I)Ljava/lang/Object;");
        r117.visitMethodInsn(182, r60, "parseRest", r61.toString());
        r117.visitTypeInsn(192, ASMUtils.type(Context.access$400(r32)));
        r117.visitInsn(176);
        r117.visitLabel(r211);
        r117.visitVarInsn(25, 0);
        r117.visitVarInsn(25, 1);
        r117.visitVarInsn(25, 2);
        r117.visitVarInsn(25, 3);
        r117.visitVarInsn(21, 4);
        r117.visitMethodInsn(183, ASMUtils.type(JavaBeanDeserializer.class), "deserialze", "(L" + r62 + ";Ljava/lang/reflect/Type;Ljava/lang/Object;I)Ljava/lang/Object;");
        r117.visitInsn(176);
        r117.visitMaxs(10, Context.access$100(r32));
        r117.visitEnd();
        return;
    L165:
        r117.visitIntInsn(16, r58);
        goto L166
    L152:
        if (Modifier.isAbstract(Context.access$400(r32).getModifiers()) == true) goto L154;
        _batchSet(r32, r117);
        goto L154
    }

    private void _deserialzeArrayMapping(ClassWriter r27, Context r28) {
        Class<JavaBeanDeserializer> r8 = JavaBeanDeserializer.class;
        StringBuilder r0 = new StringBuilder();
        r0.append("(L");
        String r1 = DefaultJSONParser;
        r0.append(r1);
        r0.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;");
        MethodWriter r5 = new MethodWriter(r27, 1, "deserialzeArrayMapping", r0.toString(), null, null);
        defineVarLexer(r28, r5);
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitVarInsn(25, 1);
        r5.visitMethodInsn(182, r1, "getSymbolTable", "()" + ASMUtils.desc(SymbolTable.class));
        r5.visitMethodInsn(182, JSONLexerBase, "scanTypeName", "(" + ASMUtils.desc(SymbolTable.class) + ")Ljava/lang/String;");
        r5.visitVarInsn(58, r28.var("typeName"));
        Label r2 = new Label();
        r5.visitVarInsn(25, r28.var("typeName"));
        r5.visitJumpInsn(198, r2);
        r5.visitVarInsn(25, 1);
        r5.visitMethodInsn(182, r1, "getConfig", "()" + ASMUtils.desc(ParserConfig.class));
        r5.visitVarInsn(25, 0);
        r5.visitFieldInsn(180, ASMUtils.type(r8), "beanInfo", ASMUtils.desc(JavaBeanInfo.class));
        r5.visitVarInsn(25, r28.var("typeName"));
        r5.visitMethodInsn(184, ASMUtils.type(r8), "getSeeAlso", "(" + ASMUtils.desc(ParserConfig.class) + ASMUtils.desc(JavaBeanInfo.class) + "Ljava/lang/String;)" + ASMUtils.desc(r8));
        r5.visitVarInsn(58, r28.var("userTypeDeser"));
        r5.visitVarInsn(25, r28.var("userTypeDeser"));
        r5.visitTypeInsn(193, ASMUtils.type(r8));
        r5.visitJumpInsn(153, r2);
        r5.visitVarInsn(25, r28.var("userTypeDeser"));
        r5.visitVarInsn(25, 1);
        r5.visitVarInsn(25, 2);
        r5.visitVarInsn(25, 3);
        r5.visitVarInsn(25, 4);
        r5.visitMethodInsn(182, ASMUtils.type(r8), "deserialzeArrayMapping", "(L" + r1 + ";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;");
        r5.visitInsn(176);
        r5.visitLabel(r2);
        _createInstance(r28, r5);
        FieldInfo[] r14 = Context.access$000(r28).sortedFields;
        int r3 = r14.length;
        int r4 = 0;
    L4:
        if (r4 >= r3) goto L111;
        if (r4 != (r3 - 1)) goto L8;
        boolean r13 = true;
    L9:
        if (r13 == false) goto L11;
        int r6 = 93;
    L12:
        FieldInfo r12 = r14[r4];
        Class<?> r15 = r12.fieldClass;
        java.lang.reflect.Type r10 = r12.fieldType;
        int r18 = r3;
        FieldInfo[] r19 = r14;
        if (r15 != Byte.TYPE) goto L15;
    L108:
        int r16 = r4;
        r5 = r5;
        r8 = r8;
        r18 = r18;
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitVarInsn(16, r6);
        r5.visitMethodInsn(182, JSONLexerBase, "scanInt", "(C)I");
        int r7 = r28.var(r12.name + "_asm");
        int r9 = 54;
    L109:
        r5.visitVarInsn(r9, r7);
    L110:
        r4 = r16 + 1;
        r3 = r18;
        r5 = r5;
        r14 = r19;
        r8 = r8;
        goto L4
    L15:
        if (r15 == Short.TYPE) goto L108;
        if (r15 == Integer.TYPE) goto L108;
        boolean r20 = r13;
        r16 = r4;
        if (r15 != Byte.class) goto L26;
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitVarInsn(16, r6);
        String r11 = JSONLexerBase;
        r5.visitMethodInsn(182, r11, "scanInt", "(C)I");
        r5.visitMethodInsn(184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
        r5.visitVarInsn(58, r28.var(r12.name + "_asm"));
        Label r17 = new Label();
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitFieldInsn(180, r11, "matchStat", "I");
        r5.visitLdcInsn(5);
        r5.visitJumpInsn(160, r17);
        r5.visitInsn(1);
        StringBuilder r21 = new StringBuilder();
    L22:
        r21.append(r12.name);
        r21.append("_asm");
        r5.visitVarInsn(58, r28.var(r21.toString()));
        r5.visitLabel(r17);
        r8 = r8;
    L23:
        r16 = r16;
        goto L110
    L26:
        if (r15 != Short.class) goto L29;
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitVarInsn(16, r6);
        String r22 = JSONLexerBase;
        r5.visitMethodInsn(182, r22, "scanInt", "(C)I");
        r5.visitMethodInsn(184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
        r5.visitVarInsn(58, r28.var(r12.name + "_asm"));
        r17 = new Label();
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitFieldInsn(180, r22, "matchStat", "I");
        r5.visitLdcInsn(5);
        r5.visitJumpInsn(160, r17);
        r5.visitInsn(1);
        r21 = new StringBuilder();
        goto L22
    L29:
        if (r15 != Integer.class) goto L32;
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitVarInsn(16, r6);
        String r23 = JSONLexerBase;
        r5.visitMethodInsn(182, r23, "scanInt", "(C)I");
        r5.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
        r5.visitVarInsn(58, r28.var(r12.name + "_asm"));
        r17 = new Label();
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitFieldInsn(180, r23, "matchStat", "I");
        r5.visitLdcInsn(5);
        r5.visitJumpInsn(160, r17);
        r5.visitInsn(1);
        r21 = new StringBuilder();
        goto L22
    L32:
        if (r15 != Long.TYPE) goto L38;
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitVarInsn(16, r6);
        r5.visitMethodInsn(182, JSONLexerBase, "scanLong", "(C)J");
        r7 = r28.var(r12.name + "_asm", 2);
        r9 = 55;
        goto L109
    L38:
        if (r15 != Long.class) goto L41;
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitVarInsn(16, r6);
        String r24 = JSONLexerBase;
        r5.visitMethodInsn(182, r24, "scanLong", "(C)J");
        r5.visitMethodInsn(184, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
        r5.visitVarInsn(58, r28.var(r12.name + "_asm"));
        r17 = new Label();
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitFieldInsn(180, r24, "matchStat", "I");
        r5.visitLdcInsn(5);
        r5.visitJumpInsn(160, r17);
        r5.visitInsn(1);
        r21 = new StringBuilder();
        goto L22
    L41:
        if (r15 != Boolean.TYPE) goto L45;
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitVarInsn(16, r6);
        r5.visitMethodInsn(182, JSONLexerBase, "scanBoolean", "(C)Z");
        StringBuilder r25 = new StringBuilder();
    L43:
        r25.append(r12.name);
        r25.append("_asm");
        r7 = r28.var(r25.toString());
        r9 = 54;
        goto L109
    L45:
        if (r15 != Float.TYPE) goto L48;
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitVarInsn(16, r6);
        r5.visitMethodInsn(182, JSONLexerBase, "scanFloat", "(C)F");
        r7 = r28.var(r12.name + "_asm");
        r9 = 56;
        goto L109
    L48:
        if (r15 != Float.class) goto L51;
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitVarInsn(16, r6);
        String r26 = JSONLexerBase;
        r5.visitMethodInsn(182, r26, "scanFloat", "(C)F");
        r5.visitMethodInsn(184, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
        r5.visitVarInsn(58, r28.var(r12.name + "_asm"));
        r17 = new Label();
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitFieldInsn(180, r26, "matchStat", "I");
        r5.visitLdcInsn(5);
        r5.visitJumpInsn(160, r17);
        r5.visitInsn(1);
        r21 = new StringBuilder();
        goto L22
    L51:
        if (r15 != Double.TYPE) goto L54;
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitVarInsn(16, r6);
        r5.visitMethodInsn(182, JSONLexerBase, "scanDouble", "(C)D");
        r7 = r28.var(r12.name + "_asm", 2);
        r9 = 57;
        goto L109
    L54:
        if (r15 != Double.class) goto L57;
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitVarInsn(16, r6);
        String r29 = JSONLexerBase;
        r5.visitMethodInsn(182, r29, "scanDouble", "(C)D");
        r5.visitMethodInsn(184, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
        r5.visitVarInsn(58, r28.var(r12.name + "_asm"));
        r17 = new Label();
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitFieldInsn(180, r29, "matchStat", "I");
        r5.visitLdcInsn(5);
        r5.visitJumpInsn(160, r17);
        r5.visitInsn(1);
        r21 = new StringBuilder();
        goto L22
    L57:
        if (r15 != Character.TYPE) goto L60;
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitVarInsn(16, r6);
        r5.visitMethodInsn(182, JSONLexerBase, "scanString", "(C)Ljava/lang/String;");
        r5.visitInsn(3);
        r5.visitMethodInsn(182, "java/lang/String", "charAt", "(I)C");
        r25 = new StringBuilder();
        goto L43
    L60:
        if (r15 != String.class) goto L65;
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitVarInsn(16, r6);
        r5.visitMethodInsn(182, JSONLexerBase, "scanString", "(C)Ljava/lang/String;");
        StringBuilder r30 = new StringBuilder();
    L62:
        r8 = r8;
        String r31 = "_asm";
    L98:
        r30.append(r12.name);
        r30.append(r31);
        r7 = r28.var(r30.toString());
        r16 = r16;
        r5 = r5;
        r18 = r18;
        r9 = 58;
        goto L109
    L65:
        if (r15 != BigDecimal.class) goto L68;
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitVarInsn(16, r6);
        r5.visitMethodInsn(182, JSONLexerBase, "scanDecimal", "(C)Ljava/math/BigDecimal;");
        r30 = new StringBuilder();
        goto L62
    L68:
        if (r15 != Date.class) goto L71;
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitVarInsn(16, r6);
        r5.visitMethodInsn(182, JSONLexerBase, "scanDate", "(C)Ljava/util/Date;");
        r30 = new StringBuilder();
        goto L62
    L71:
        if (r15 != UUID.class) goto L74;
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitVarInsn(16, r6);
        r5.visitMethodInsn(182, JSONLexerBase, "scanUUID", "(C)Ljava/util/UUID;");
        r30 = new StringBuilder();
        goto L62
    L74:
        if (r15.isEnum() == false) goto L76;
        Label r32 = new Label();
        Label r110 = new Label();
        Label r111 = new Label();
        Label r112 = new Label();
        r8 = r8;
        r5.visitVarInsn(25, r28.var("lexer"));
        String r33 = JSONLexerBase;
        r5.visitMethodInsn(182, r33, "getCurrent", "()C");
        r5.visitInsn(89);
        r5.visitVarInsn(54, r28.var("ch"));
        r5.visitLdcInsn(110);
        r5.visitJumpInsn(159, r112);
        r5.visitVarInsn(21, r28.var("ch"));
        r5.visitLdcInsn(34);
        r5.visitJumpInsn(160, r32);
        r5.visitLabel(r112);
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitLdcInsn(Type.getType(ASMUtils.desc(r15)));
        r5.visitVarInsn(25, 1);
        r5.visitMethodInsn(182, DefaultJSONParser, "getSymbolTable", "()" + ASMUtils.desc(SymbolTable.class));
        r5.visitVarInsn(16, r6);
        r5.visitMethodInsn(182, r33, "scanEnum", "(Ljava/lang/Class;" + ASMUtils.desc(SymbolTable.class) + "C)Ljava/lang/Enum;");
        r5.visitJumpInsn(167, r111);
        r5.visitLabel(r32);
        r5.visitVarInsn(21, r28.var("ch"));
        r5.visitLdcInsn(48);
        r5.visitJumpInsn(161, r110);
        r5.visitVarInsn(21, r28.var("ch"));
        r5.visitLdcInsn(57);
        r5.visitJumpInsn(163, r110);
        _getFieldDeser(r28, r5, r12);
        r5.visitTypeInsn(192, ASMUtils.type(EnumDeserializer.class));
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitVarInsn(16, r6);
        r5.visitMethodInsn(182, r33, "scanInt", "(C)I");
        r5.visitMethodInsn(182, ASMUtils.type(EnumDeserializer.class), "valueOf", "(I)Ljava/lang/Enum;");
        r5.visitJumpInsn(167, r111);
        r5.visitLabel(r110);
        r5.visitVarInsn(25, 0);
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitVarInsn(16, r6);
        r5.visitMethodInsn(182, ASMUtils.type(r8), "scanEnum", "(L" + r33 + ";C)Ljava/lang/Enum;");
        r5.visitLabel(r111);
        r5.visitTypeInsn(192, ASMUtils.type(r15));
        r30 = new StringBuilder();
        r31 = "_asm";
        goto L98
    L76:
        r8 = r8;
        if (Collection.class.isAssignableFrom(r15) == false) goto L95;
        Class<?> r34 = TypeUtils.getCollectionItemClass(r10);
        if (r34 == String.class) goto L81;
        Label r35 = new Label();
        r5.visitVarInsn(25, r28.var("lexer"));
        String r36 = JSONLexerBase;
        r5.visitMethodInsn(182, r36, "token", "()I");
        r5.visitVarInsn(54, r28.var("token"));
        r5.visitVarInsn(21, r28.var("token"));
        if (r16 != 0) goto L93;
        int r113 = 14;
    L94:
        r5.visitLdcInsn(Integer.valueOf(r113));
        r5.visitJumpInsn(159, r35);
        r5.visitVarInsn(25, 1);
        r5.visitLdcInsn(Integer.valueOf(r113));
        String r114 = DefaultJSONParser;
        r5.visitMethodInsn(182, r114, "throwException", "(I)V");
        r5.visitLabel(r35);
        Label r37 = new Label();
        Label r115 = new Label();
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitMethodInsn(182, r36, "getCurrent", "()C");
        r5.visitVarInsn(16, 91);
        r5.visitJumpInsn(160, r37);
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitMethodInsn(182, r36, "next", "()C");
        r5.visitInsn(87);
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitLdcInsn(14);
        r5.visitMethodInsn(182, r36, "setToken", "(I)V");
        r5.visitJumpInsn(167, r115);
        r5.visitLabel(r37);
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitLdcInsn(14);
        r5.visitMethodInsn(182, r36, "nextToken", "(I)V");
        r5.visitLabel(r115);
        _newCollection(r5, r15, r16, false);
        r5.visitInsn(89);
        r5.visitVarInsn(58, r28.var(r12.name + "_asm"));
        _getCollectionFieldItemDeser(r28, r5, r12, r34);
        r5.visitVarInsn(25, 1);
        r5.visitLdcInsn(Type.getType(ASMUtils.desc(r34)));
        r5.visitVarInsn(25, 3);
        r5.visitMethodInsn(184, ASMUtils.type(r8), "parseArray", "(Ljava/util/Collection;" + ASMUtils.desc(ObjectDeserializer.class) + "L" + r114 + ";Ljava/lang/reflect/Type;Ljava/lang/Object;)V");
        r16 = r16;
        r5 = r5;
        goto L110
    L93:
        r113 = 16;
        goto L94
    L81:
        if (r15 != List.class) goto L83;
    L88:
        r5.visitTypeInsn(187, ASMUtils.type(ArrayList.class));
        r5.visitInsn(89);
        r5.visitMethodInsn(183, ASMUtils.type(ArrayList.class), "<init>", "()V");
    L89:
        r5.visitVarInsn(58, r28.var(r12.name + "_asm"));
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitVarInsn(25, r28.var(r12.name + "_asm"));
        r5.visitVarInsn(16, r6);
        String r38 = JSONLexerBase;
        r5.visitMethodInsn(182, r38, "scanStringArray", "(Ljava/util/Collection;C)V");
        Label r39 = new Label();
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitFieldInsn(180, r38, "matchStat", "I");
        r5.visitLdcInsn(5);
        r5.visitJumpInsn(160, r39);
        r5.visitInsn(1);
        r5.visitVarInsn(58, r28.var(r12.name + "_asm"));
        r5.visitLabel(r39);
        goto L23
    L83:
        if (r15 == Collections.class) goto L88;
        if (r15 == ArrayList.class) goto L88;
        r5.visitLdcInsn(Type.getType(ASMUtils.desc(r15)));
        r5.visitMethodInsn(184, ASMUtils.type(TypeUtils.class), "createCollection", "(Ljava/lang/Class;)Ljava/util/Collection;");
        goto L89
    L95:
        r16 = r16;
        r31 = "_asm";
        if (r15.isArray() == false) goto L99;
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitLdcInsn(14);
        r5.visitMethodInsn(182, JSONLexerBase, "nextToken", "(I)V");
        r5.visitVarInsn(25, 1);
        r5.visitVarInsn(25, 0);
        r5.visitLdcInsn(Integer.valueOf(r16));
        r5.visitMethodInsn(182, ASMUtils.type(r8), "getFieldType", "(I)Ljava/lang/reflect/Type;");
        r5.visitMethodInsn(182, DefaultJSONParser, "parseObject", "(Ljava/lang/reflect/Type;)Ljava/lang/Object;");
        r5.visitTypeInsn(192, ASMUtils.type(r15));
        r30 = new StringBuilder();
        goto L98
    L99:
        Label r40 = new Label();
        Label r116 = new Label();
        if (r15 != Date.class) goto L103;
        r5.visitVarInsn(25, r28.var("lexer"));
        String r117 = JSONLexerBase;
        r5.visitMethodInsn(182, r117, "getCurrent", "()C");
        r5.visitLdcInsn(49);
        r5.visitJumpInsn(160, r40);
        r5.visitTypeInsn(187, ASMUtils.type(Date.class));
        r5.visitInsn(89);
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitVarInsn(16, r6);
        r5.visitMethodInsn(182, r117, "scanLong", "(C)J");
        r5.visitMethodInsn(183, ASMUtils.type(Date.class), "<init>", "(J)V");
        r5.visitVarInsn(58, r28.var(r12.name + r31));
        r5.visitJumpInsn(167, r116);
    L103:
        r5.visitLabel(r40);
        _quickNextToken(r28, r5, 14);
        r16 = r16;
        r18 = r18;
        r5 = r5;
        _deserObject(r28, r5, r12, r15, r16);
        r5.visitVarInsn(25, r28.var("lexer"));
        r5.visitMethodInsn(182, JSONLexerBase, "token", "()I");
        r5.visitLdcInsn(15);
        r5.visitJumpInsn(159, r116);
        r5.visitVarInsn(25, 0);
        r5.visitVarInsn(25, r28.var("lexer"));
        if (r20 == true) goto L106;
        int r41 = 16;
    L107:
        r5.visitLdcInsn(Integer.valueOf(r41));
        r5.visitMethodInsn(183, ASMUtils.type(r8), "check", "(" + ASMUtils.desc(JSONLexer.class) + "I)V");
        r5.visitLabel(r116);
        goto L110
    L106:
        r41 = 15;
        goto L107
    L11:
        r6 = 44;
        goto L12
    L8:
        r13 = false;
        goto L9
    L111:
        MethodWriter r118 = r5;
        _batchSet(r28, r118, false);
        Label r42 = new Label();
        Label r43 = new Label();
        Label r44 = new Label();
        Label r45 = new Label();
        r118.visitVarInsn(25, r28.var("lexer"));
        String r46 = JSONLexerBase;
        r118.visitMethodInsn(182, r46, "getCurrent", "()C");
        r118.visitInsn(89);
        r118.visitVarInsn(54, r28.var("ch"));
        r118.visitVarInsn(16, 44);
        r118.visitJumpInsn(160, r43);
        r118.visitVarInsn(25, r28.var("lexer"));
        r118.visitMethodInsn(182, r46, "next", "()C");
        r118.visitInsn(87);
        r118.visitVarInsn(25, r28.var("lexer"));
        r118.visitLdcInsn(16);
        r118.visitMethodInsn(182, r46, "setToken", "(I)V");
        r118.visitJumpInsn(167, r45);
        r118.visitLabel(r43);
        r118.visitVarInsn(21, r28.var("ch"));
        r118.visitVarInsn(16, 93);
        r118.visitJumpInsn(160, r44);
        r118.visitVarInsn(25, r28.var("lexer"));
        r118.visitMethodInsn(182, r46, "next", "()C");
        r118.visitInsn(87);
        r118.visitVarInsn(25, r28.var("lexer"));
        r118.visitLdcInsn(15);
        r118.visitMethodInsn(182, r46, "setToken", "(I)V");
        r118.visitJumpInsn(167, r45);
        r118.visitLabel(r44);
        r118.visitVarInsn(21, r28.var("ch"));
        r118.visitVarInsn(16, 26);
        r118.visitJumpInsn(160, r42);
        r118.visitVarInsn(25, r28.var("lexer"));
        r118.visitMethodInsn(182, r46, "next", "()C");
        r118.visitInsn(87);
        r118.visitVarInsn(25, r28.var("lexer"));
        r118.visitLdcInsn(20);
        r118.visitMethodInsn(182, r46, "setToken", "(I)V");
        r118.visitJumpInsn(167, r45);
        r118.visitLabel(r42);
        r118.visitVarInsn(25, r28.var("lexer"));
        r118.visitLdcInsn(16);
        r118.visitMethodInsn(182, r46, "nextToken", "(I)V");
        r118.visitLabel(r45);
        r118.visitVarInsn(25, r28.var("instance"));
        r118.visitInsn(176);
        r118.visitMaxs(5, Context.access$100(r28));
        r118.visitEnd();
    }

    private void _deserialze_list_obj(Context r28, MethodVisitor r29, Label r30, FieldInfo r31, Class<?> r32, Class<?> r33, int r34) {
        Label r9 = new Label();
        String r10 = JSONLexerBase;
        r29.visitMethodInsn(182, r10, "matchField", "([C)Z");
        r29.visitJumpInsn(153, r9);
        _setFlag(r29, r28, r34);
        Label r12 = new Label();
        r29.visitVarInsn(25, r28.var("lexer"));
        r29.visitMethodInsn(182, r10, "token", "()I");
        r29.visitLdcInsn(8);
        r29.visitJumpInsn(160, r12);
        r29.visitVarInsn(25, r28.var("lexer"));
        r29.visitLdcInsn(16);
        r29.visitMethodInsn(182, r10, "nextToken", "(I)V");
        r29.visitJumpInsn(167, r9);
        r29.visitLabel(r12);
        Label r13 = new Label();
        Label r6 = new Label();
        Label r11 = new Label();
        r29.visitVarInsn(25, r28.var("lexer"));
        r29.visitMethodInsn(182, r10, "token", "()I");
        r29.visitLdcInsn(21);
        r29.visitJumpInsn(160, r6);
        r29.visitVarInsn(25, r28.var("lexer"));
        r29.visitLdcInsn(14);
        r29.visitMethodInsn(182, r10, "nextToken", "(I)V");
        _newCollection(r29, r32, r34, true);
        r29.visitJumpInsn(167, r13);
        r29.visitLabel(r6);
        r29.visitVarInsn(25, r28.var("lexer"));
        r29.visitMethodInsn(182, r10, "token", "()I");
        r29.visitLdcInsn(14);
        r29.visitJumpInsn(159, r11);
        r29.visitVarInsn(25, r28.var("lexer"));
        r29.visitMethodInsn(182, r10, "token", "()I");
        r29.visitLdcInsn(12);
        r29.visitJumpInsn(160, r30);
        _newCollection(r29, r32, r34, false);
        r29.visitVarInsn(58, r28.var(r31.name + "_asm"));
        _getCollectionFieldItemDeser(r28, r29, r31, r33);
        r29.visitVarInsn(25, 1);
        r29.visitLdcInsn(Type.getType(ASMUtils.desc(r33)));
        r29.visitInsn(3);
        r29.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
        String r4 = ASMUtils.type(ObjectDeserializer.class);
        StringBuilder r8 = new StringBuilder();
        r8.append("(L");
        String r14 = DefaultJSONParser;
        r8.append(r14);
        r8.append(";Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;");
        r29.visitMethodInsn(185, r4, "deserialze", r8.toString());
        r29.visitVarInsn(58, r28.var("list_item_value"));
        r29.visitVarInsn(25, r28.var(r31.name + "_asm"));
        r29.visitVarInsn(25, r28.var("list_item_value"));
        if (r32.isInterface() == false) goto L5;
        r29.visitMethodInsn(185, ASMUtils.type(r32), "add", "(Ljava/lang/Object;)Z");
    L6:
        r29.visitInsn(87);
        r29.visitJumpInsn(167, r9);
        r29.visitLabel(r11);
        _newCollection(r29, r32, r34, false);
        r29.visitLabel(r13);
        r29.visitVarInsn(58, r28.var(r31.name + "_asm"));
        boolean r5 = ParserConfig.isPrimitive2(r31.fieldClass);
        _getCollectionFieldItemDeser(r28, r29, r31, r33);
        if (r5 == false) goto L9;
        r29.visitMethodInsn(185, ASMUtils.type(ObjectDeserializer.class), "getFastMatchToken", "()I");
        r29.visitVarInsn(54, r28.var("fastMatchToken"));
        r29.visitVarInsn(25, r28.var("lexer"));
        r29.visitVarInsn(21, r28.var("fastMatchToken"));
        String r15 = "nextToken";
        String r3 = r10;
        String r16 = "(I)V";
        r29.visitMethodInsn(182, r3, r15, r16);
    L10:
        r29.visitVarInsn(25, 1);
        String r24 = r16;
        r29.visitMethodInsn(182, r14, "getContext", "()" + ASMUtils.desc(ParseContext.class));
        r29.visitVarInsn(58, r28.var("listContext"));
        r29.visitVarInsn(25, 1);
        r29.visitVarInsn(25, r28.var(r31.name + "_asm"));
        r29.visitLdcInsn(r31.name);
        r29.visitMethodInsn(182, r14, "setContext", "(Ljava/lang/Object;Ljava/lang/Object;)" + ASMUtils.desc(ParseContext.class));
        r29.visitInsn(87);
        Label r7 = new Label();
        Label r17 = new Label();
        r29.visitInsn(3);
        String r22 = r15;
        r29.visitVarInsn(54, r28.var("i"));
        r29.visitLabel(r7);
        r29.visitVarInsn(25, r28.var("lexer"));
        r29.visitMethodInsn(182, r3, "token", "()I");
        r29.visitLdcInsn(15);
        r29.visitJumpInsn(159, r17);
        r29.visitVarInsn(25, 0);
        r29.visitFieldInsn(180, Context.access$300(r28), r31.name + "_asm_list_item_deser__", ASMUtils.desc(ObjectDeserializer.class));
        r29.visitVarInsn(25, 1);
        r29.visitLdcInsn(Type.getType(ASMUtils.desc(r33)));
        r29.visitVarInsn(21, r28.var("i"));
        r29.visitMethodInsn(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
        r29.visitMethodInsn(185, ASMUtils.type(ObjectDeserializer.class), "deserialze", "(L" + r14 + ";Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;");
        r29.visitVarInsn(58, r28.var("list_item_value"));
        r29.visitIincInsn(r28.var("i"), 1);
        r29.visitVarInsn(25, r28.var(r31.name + "_asm"));
        r29.visitVarInsn(25, r28.var("list_item_value"));
        if (r32.isInterface() == false) goto L13;
        String r18 = ASMUtils.type(r32);
        int r19 = 185;
    L14:
        r29.visitMethodInsn(r19, r18, "add", "(Ljava/lang/Object;)Z");
        r29.visitInsn(87);
        r29.visitVarInsn(25, 1);
        r29.visitVarInsn(25, r28.var(r31.name + "_asm"));
        r29.visitMethodInsn(182, r14, "checkListResolve", "(Ljava/util/Collection;)V");
        r29.visitVarInsn(25, r28.var("lexer"));
        r29.visitMethodInsn(182, r3, "token", "()I");
        r29.visitLdcInsn(16);
        r29.visitJumpInsn(160, r7);
        if (r5 == false) goto L17;
        r29.visitVarInsn(25, r28.var("lexer"));
        r29.visitVarInsn(21, r28.var("fastMatchToken"));
        r29.visitMethodInsn(182, r3, r22, r24);
        int r20 = 167;
    L18:
        r29.visitJumpInsn(r20, r7);
        r29.visitLabel(r17);
        r29.visitVarInsn(25, 1);
        r29.visitVarInsn(25, r28.var("listContext"));
        r29.visitMethodInsn(182, r14, "setContext", "(" + ASMUtils.desc(ParseContext.class) + ")V");
        r29.visitVarInsn(25, r28.var("lexer"));
        r29.visitMethodInsn(182, r3, "token", "()I");
        r29.visitLdcInsn(15);
        r29.visitJumpInsn(160, r30);
        _quickNextTokenComma(r28, r29);
        r29.visitLabel(r9);
        return;
    L17:
        _quickNextToken(r28, r29, 12);
        r20 = 167;
        goto L18
    L13:
        r18 = ASMUtils.type(r32);
        r19 = 182;
        goto L14
    L9:
        r15 = "nextToken";
        r3 = r10;
        r16 = "(I)V";
        r29.visitInsn(87);
        r29.visitLdcInsn(12);
        r29.visitVarInsn(54, r28.var("fastMatchToken"));
        _quickNextToken(r28, r29, 12);
        goto L10
    L5:
        r29.visitMethodInsn(182, ASMUtils.type(r32), "add", "(Ljava/lang/Object;)Z");
        goto L6
    }

    private void _deserialze_obj(Context r17, MethodVisitor r18, Label r19, FieldInfo r20, Class<?> r21, int r22) {
        Label r0 = new Label();
        Label r12 = new Label();
        r18.visitVarInsn(25, r17.var("lexer"));
        r18.visitVarInsn(25, 0);
        r18.visitFieldInsn(180, Context.access$300(r17), r20.name + "_asm_prefix__", "[C");
        r18.visitMethodInsn(182, JSONLexerBase, "matchField", "([C)Z");
        r18.visitJumpInsn(154, r0);
        r18.visitInsn(1);
        r18.visitVarInsn(58, r17.var(r20.name + "_asm"));
        r18.visitJumpInsn(167, r12);
        r18.visitLabel(r0);
        _setFlag(r18, r17, r22);
        r18.visitVarInsn(21, r17.var("matchedCount"));
        r18.visitInsn(4);
        r18.visitInsn(96);
        r18.visitVarInsn(54, r17.var("matchedCount"));
        _deserObject(r17, r18, r20, r21, r22);
        r18.visitVarInsn(25, 1);
        String r1 = DefaultJSONParser;
        r18.visitMethodInsn(182, r1, "getResolveStatus", "()I");
        r18.visitLdcInsn(1);
        r18.visitJumpInsn(160, r12);
        r18.visitVarInsn(25, 1);
        r18.visitMethodInsn(182, r1, "getLastResolveTask", "()" + ASMUtils.desc(DefaultJSONParser.ResolveTask.class));
        r18.visitVarInsn(58, r17.var("resolveTask"));
        r18.visitVarInsn(25, r17.var("resolveTask"));
        r18.visitVarInsn(25, 1);
        r18.visitMethodInsn(182, r1, "getContext", "()" + ASMUtils.desc(ParseContext.class));
        r18.visitFieldInsn(181, ASMUtils.type(DefaultJSONParser.ResolveTask.class), "ownerContext", ASMUtils.desc(ParseContext.class));
        r18.visitVarInsn(25, r17.var("resolveTask"));
        r18.visitVarInsn(25, 0);
        r18.visitLdcInsn(r20.name);
        r18.visitMethodInsn(182, ASMUtils.type(JavaBeanDeserializer.class), "getFieldDeserializer", "(Ljava/lang/String;)" + ASMUtils.desc(FieldDeserializer.class));
        r18.visitFieldInsn(181, ASMUtils.type(DefaultJSONParser.ResolveTask.class), "fieldDeserializer", ASMUtils.desc(FieldDeserializer.class));
        r18.visitVarInsn(25, 1);
        r18.visitLdcInsn(0);
        r18.visitMethodInsn(182, r1, "setResolveStatus", "(I)V");
        r18.visitLabel(r12);
    }

    private void _getCollectionFieldItemDeser(Context r12, MethodVisitor r13, FieldInfo r14, Class<?> r15) {
        Label r2 = new Label();
        r13.visitVarInsn(25, 0);
        r13.visitFieldInsn(180, Context.access$300(r12), r14.name + "_asm_list_item_deser__", ASMUtils.desc(ObjectDeserializer.class));
        r13.visitJumpInsn(199, r2);
        r13.visitVarInsn(25, 0);
        r13.visitVarInsn(25, 1);
        r13.visitMethodInsn(182, DefaultJSONParser, "getConfig", "()" + ASMUtils.desc(ParserConfig.class));
        r13.visitLdcInsn(Type.getType(ASMUtils.desc(r15)));
        r13.visitMethodInsn(182, ASMUtils.type(ParserConfig.class), "getDeserializer", "(Ljava/lang/reflect/Type;)" + ASMUtils.desc(ObjectDeserializer.class));
        r13.visitFieldInsn(181, Context.access$300(r12), r14.name + "_asm_list_item_deser__", ASMUtils.desc(ObjectDeserializer.class));
        r13.visitLabel(r2);
        r13.visitVarInsn(25, 0);
        r13.visitFieldInsn(180, Context.access$300(r12), r14.name + "_asm_list_item_deser__", ASMUtils.desc(ObjectDeserializer.class));
    }

    private void _getFieldDeser(Context r12, MethodVisitor r13, FieldInfo r14) {
        Label r2 = new Label();
        r13.visitVarInsn(25, 0);
        r13.visitFieldInsn(180, Context.access$300(r12), r14.name + "_asm_deser__", ASMUtils.desc(ObjectDeserializer.class));
        r13.visitJumpInsn(199, r2);
        r13.visitVarInsn(25, 0);
        r13.visitVarInsn(25, 1);
        r13.visitMethodInsn(182, DefaultJSONParser, "getConfig", "()" + ASMUtils.desc(ParserConfig.class));
        r13.visitLdcInsn(Type.getType(ASMUtils.desc(r14.fieldClass)));
        r13.visitMethodInsn(182, ASMUtils.type(ParserConfig.class), "getDeserializer", "(Ljava/lang/reflect/Type;)" + ASMUtils.desc(ObjectDeserializer.class));
        r13.visitFieldInsn(181, Context.access$300(r12), r14.name + "_asm_deser__", ASMUtils.desc(ObjectDeserializer.class));
        r13.visitLabel(r2);
        r13.visitVarInsn(25, 0);
        r13.visitFieldInsn(180, Context.access$300(r12), r14.name + "_asm_deser__", ASMUtils.desc(ObjectDeserializer.class));
    }

    private void _init(ClassWriter r17, Context r18) {
        int r2 = Context.access$200(r18).length;
        int r3 = 0;
    L4:
        if (r3 >= r2) goto L6;
        new FieldWriter(r17, 1, Context.access$200(r18)[r3].name + "_asm_prefix__", "[C").visitEnd();
        r3 = r3 + 1;
        goto L4
    L6:
        int r4 = Context.access$200(r18).length;
        int r5 = 0;
    L7:
        if (r5 >= r4) goto L17;
        FieldInfo r6 = Context.access$200(r18)[r5];
        Class<?> r7 = r6.fieldClass;
        if (r7.isPrimitive() == true) goto L16;
        if (Collection.class.isAssignableFrom(r7) == false) goto L14;
        FieldWriter r8 = new FieldWriter(r17, 1, r6.name + "_asm_list_item_deser__", ASMUtils.desc(ObjectDeserializer.class));
    L15:
        r8.visitEnd();
        goto L16
    L14:
        r8 = new FieldWriter(r17, 1, r6.name + "_asm_deser__", ASMUtils.desc(ObjectDeserializer.class));
    L16:
        r5 = r5 + 1;
        goto L7
    L17:
        MethodWriter r13 = new MethodWriter(r17, 1, "<init>", "(" + ASMUtils.desc(ParserConfig.class) + ASMUtils.desc(JavaBeanInfo.class) + ")V", null, null);
        r13.visitVarInsn(25, 0);
        r13.visitVarInsn(25, 1);
        r13.visitVarInsn(25, 2);
        r13.visitMethodInsn(183, ASMUtils.type(JavaBeanDeserializer.class), "<init>", "(" + ASMUtils.desc(ParserConfig.class) + ASMUtils.desc(JavaBeanInfo.class) + ")V");
        int r1 = Context.access$200(r18).length;
        int r9 = 0;
    L18:
        if (r9 >= r1) goto L20;
        FieldInfo r10 = Context.access$200(r18)[r9];
        r13.visitVarInsn(25, 0);
        r13.visitLdcInsn("\"" + r10.name + "\":");
        r13.visitMethodInsn(182, "java/lang/String", "toCharArray", "()[C");
        r13.visitFieldInsn(181, Context.access$300(r18), r10.name + "_asm_prefix__", "[C");
        r9 = r9 + 1;
        goto L18
    L20:
        r13.visitInsn(177);
        r13.visitMaxs(4, 4);
        r13.visitEnd();
    }

    private void _isFlag(MethodVisitor r3, Context r4, int r5, Label r6) {
        r3.visitVarInsn(21, r4.var("_asm_flag_" + (r5 / 32)));
        r3.visitLdcInsn(Integer.valueOf(1 << r5));
        r3.visitInsn(126);
        r3.visitJumpInsn(153, r6);
    }

    private void _loadAndSet(Context r9, MethodVisitor r10, FieldInfo r11) {
        Class<?> r1 = r11.fieldClass;
        java.lang.reflect.Type r2 = r11.fieldType;
        if (r1 != Boolean.TYPE) goto L8;
        r10.visitVarInsn(25, r9.var("instance"));
        StringBuilder r0 = new StringBuilder();
    L5:
        r0.append(r11.name);
        r0.append("_asm");
        r10.visitVarInsn(21, r9.var(r0.toString()));
    L6:
        _set(r9, r10, r11);
        return;
    L8:
        if (r1 != Byte.TYPE) goto L10;
    L44:
        r10.visitVarInsn(25, r9.var("instance"));
        r0 = new StringBuilder();
        goto L5
    L10:
        if (r1 == Short.TYPE) goto L44;
        if (r1 == Integer.TYPE) goto L44;
        if (r1 == Character.TYPE) goto L44;
        if (r1 != Long.TYPE) goto L25;
        r10.visitVarInsn(25, r9.var("instance"));
        r10.visitVarInsn(22, r9.var(r11.name + "_asm", 2));
        if (r11.method == null) goto L23;
        r10.visitMethodInsn(182, ASMUtils.type(r9.getInstClass()), r11.method.getName(), ASMUtils.desc(r11.method));
        if (r11.method.getReturnType().equals(Void.TYPE) == true) goto L46;
        r10.visitInsn(87);
        return;
    L46:
        return;
    L23:
        r10.visitFieldInsn(181, ASMUtils.type(r11.declaringClass), r11.field.getName(), ASMUtils.desc(r11.fieldClass));
        return;
    L25:
        if (r1 != Float.TYPE) goto L29;
        r10.visitVarInsn(25, r9.var("instance"));
        int r3 = r9.var(r11.name + "_asm");
        int r4 = 23;
    L27:
        r10.visitVarInsn(r4, r3);
        goto L6
    L29:
        if (r1 != Double.TYPE) goto L31;
        r10.visitVarInsn(25, r9.var("instance"));
        r3 = r9.var(r11.name + "_asm", 2);
        r4 = 24;
        goto L27
    L31:
        if (r1 != String.class) goto L35;
        r10.visitVarInsn(25, r9.var("instance"));
        StringBuilder r5 = new StringBuilder();
    L33:
        r5.append(r11.name);
        r5.append("_asm");
        r10.visitVarInsn(25, r9.var(r5.toString()));
        goto L6
    L35:
        if (r1.isEnum() == false) goto L38;
        r10.visitVarInsn(25, r9.var("instance"));
        r5 = new StringBuilder();
        goto L33
    L38:
        if (Collection.class.isAssignableFrom(r1) == false) goto L43;
        r10.visitVarInsn(25, r9.var("instance"));
        if (TypeUtils.getCollectionItemClass(r2) != String.class) goto L42;
        r10.visitVarInsn(25, r9.var(r11.name + "_asm"));
        r10.visitTypeInsn(192, ASMUtils.type(r1));
        goto L6
    L42:
        r5 = new StringBuilder();
        goto L33
    L43:
        r10.visitVarInsn(25, r9.var("instance"));
        r5 = new StringBuilder();
        goto L33
    }

    private void _newCollection(MethodVisitor r7, Class<?> r8, int r9, boolean r10) {
        if (r8.isAssignableFrom(ArrayList.class) == false) goto L8;
        if (r10 == true) goto L8;
        String r11 = "java/util/ArrayList";
        r7.visitTypeInsn(187, "java/util/ArrayList");
        r7.visitInsn(89);
    L6:
        r7.visitMethodInsn(183, r11, "<init>", "()V");
    L24:
        r7.visitTypeInsn(192, ASMUtils.type(r8));
        return;
    L8:
        if (r8.isAssignableFrom(LinkedList.class) == false) goto L12;
        if (r10 == true) goto L12;
        r7.visitTypeInsn(187, ASMUtils.type(LinkedList.class));
        r7.visitInsn(89);
        Class r12 = LinkedList.class;
    L22:
        r11 = ASMUtils.type(r12);
    L12:
        if (r8.isAssignableFrom(HashSet.class) == false) goto L15;
    L21:
        r7.visitTypeInsn(187, ASMUtils.type(HashSet.class));
        r7.visitInsn(89);
        r12 = HashSet.class;
        goto L22
    L15:
        if (r8.isAssignableFrom(TreeSet.class) == false) goto L18;
        r7.visitTypeInsn(187, ASMUtils.type(TreeSet.class));
        r7.visitInsn(89);
        r12 = TreeSet.class;
        goto L22
    L18:
        if (r8.isAssignableFrom(LinkedHashSet.class) == false) goto L20;
        r7.visitTypeInsn(187, ASMUtils.type(LinkedHashSet.class));
        r7.visitInsn(89);
        r12 = LinkedHashSet.class;
        goto L22
    L20:
        if (r10 == true) goto L21;
        r7.visitVarInsn(25, 0);
        r7.visitLdcInsn(Integer.valueOf(r9));
        r7.visitMethodInsn(182, ASMUtils.type(JavaBeanDeserializer.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
        r7.visitMethodInsn(184, ASMUtils.type(TypeUtils.class), "createCollection", "(Ljava/lang/reflect/Type;)Ljava/util/Collection;");
        goto L24
    }

    private void _quickNextToken(Context r10, MethodVisitor r11, int r12) {
        Label r0 = new Label();
        Label r1 = new Label();
        r11.visitVarInsn(25, r10.var("lexer"));
        String r3 = JSONLexerBase;
        r11.visitMethodInsn(182, r3, "getCurrent", "()C");
        if (r12 != 12) goto L7;
        int r8 = 123;
    L5:
        r11.visitVarInsn(16, r8);
        r11.visitJumpInsn(160, r0);
        r11.visitVarInsn(25, r10.var("lexer"));
        r11.visitMethodInsn(182, r3, "next", "()C");
        r11.visitInsn(87);
        r11.visitVarInsn(25, r10.var("lexer"));
        r11.visitLdcInsn(Integer.valueOf(r12));
        r11.visitMethodInsn(182, r3, "setToken", "(I)V");
        r11.visitJumpInsn(167, r1);
        r11.visitLabel(r0);
        r11.visitVarInsn(25, r10.var("lexer"));
        r11.visitLdcInsn(Integer.valueOf(r12));
        r11.visitMethodInsn(182, r3, "nextToken", "(I)V");
        r11.visitLabel(r1);
        return;
    L7:
        if (r12 != 14) goto L12;
        r8 = 91;
        goto L5
    L12:
        throw new IllegalStateException();
    }

    private void _quickNextTokenComma(Context r17, MethodVisitor r18) {
        Label r2 = new Label();
        Label r3 = new Label();
        Label r4 = new Label();
        Label r5 = new Label();
        Label r6 = new Label();
        r18.visitVarInsn(25, r17.var("lexer"));
        String r8 = JSONLexerBase;
        r18.visitMethodInsn(182, r8, "getCurrent", "()C");
        r18.visitInsn(89);
        r18.visitVarInsn(54, r17.var("ch"));
        r18.visitVarInsn(16, 44);
        r18.visitJumpInsn(160, r3);
        r18.visitVarInsn(25, r17.var("lexer"));
        r18.visitMethodInsn(182, r8, "next", "()C");
        r18.visitInsn(87);
        r18.visitVarInsn(25, r17.var("lexer"));
        r18.visitLdcInsn(16);
        r18.visitMethodInsn(182, r8, "setToken", "(I)V");
        r18.visitJumpInsn(167, r6);
        r18.visitLabel(r3);
        r18.visitVarInsn(21, r17.var("ch"));
        r18.visitVarInsn(16, 125);
        r18.visitJumpInsn(160, r4);
        r18.visitVarInsn(25, r17.var("lexer"));
        r18.visitMethodInsn(182, r8, "next", "()C");
        r18.visitInsn(87);
        r18.visitVarInsn(25, r17.var("lexer"));
        r18.visitLdcInsn(13);
        r18.visitMethodInsn(182, r8, "setToken", "(I)V");
        r18.visitJumpInsn(167, r6);
        r18.visitLabel(r4);
        r18.visitVarInsn(21, r17.var("ch"));
        r18.visitVarInsn(16, 93);
        r18.visitJumpInsn(160, r5);
        r18.visitVarInsn(25, r17.var("lexer"));
        r18.visitMethodInsn(182, r8, "next", "()C");
        r18.visitInsn(87);
        r18.visitVarInsn(25, r17.var("lexer"));
        r18.visitLdcInsn(15);
        r18.visitMethodInsn(182, r8, "setToken", "(I)V");
        r18.visitJumpInsn(167, r6);
        r18.visitLabel(r5);
        r18.visitVarInsn(21, r17.var("ch"));
        r18.visitVarInsn(16, 26);
        r18.visitJumpInsn(160, r2);
        r18.visitVarInsn(25, r17.var("lexer"));
        r18.visitLdcInsn(20);
        r18.visitMethodInsn(182, r8, "setToken", "(I)V");
        r18.visitJumpInsn(167, r6);
        r18.visitLabel(r2);
        r18.visitVarInsn(25, r17.var("lexer"));
        r18.visitMethodInsn(182, r8, "nextToken", "()V");
        r18.visitLabel(r6);
    }

    private void _set(Context r4, MethodVisitor r5, FieldInfo r6) {
        Method r7 = r6.method;
        if (r7 != null) goto L5;
        r5.visitFieldInsn(181, ASMUtils.type(r6.declaringClass), r6.field.getName(), ASMUtils.desc(r6.fieldClass));
        return;
    L5:
        if (r7.getDeclaringClass().isInterface() == false) goto L7;
        int r0 = 185;
    L8:
        r5.visitMethodInsn(r0, ASMUtils.type(r6.declaringClass), r7.getName(), ASMUtils.desc(r7));
        if (r6.method.getReturnType().equals(Void.TYPE) == true) goto L13;
        r5.visitInsn(87);
        return;
    L13:
        return;
    L7:
        r0 = 182;
        goto L8
    }

    private void _setContext(Context r7, MethodVisitor r8) {
        r8.visitVarInsn(25, 1);
        r8.visitVarInsn(25, r7.var("context"));
        r8.visitMethodInsn(182, DefaultJSONParser, "setContext", "(" + ASMUtils.desc(ParseContext.class) + ")V");
        Label r2 = new Label();
        r8.visitVarInsn(25, r7.var("childContext"));
        r8.visitJumpInsn(198, r2);
        r8.visitVarInsn(25, r7.var("childContext"));
        r8.visitVarInsn(25, r7.var("instance"));
        r8.visitFieldInsn(181, ASMUtils.type(ParseContext.class), "object", "Ljava/lang/Object;");
        r8.visitLabel(r2);
    }

    private void _setFlag(MethodVisitor r4, Context r5, int r6) {
        String r0 = "_asm_flag_" + (r6 / 32);
        r4.visitVarInsn(21, r5.var(r0));
        r4.visitLdcInsn(Integer.valueOf(1 << r6));
        r4.visitInsn(TJ.FLAG_FORCESSE3);
        r4.visitVarInsn(54, r5.var(r0));
    }

    private void defineVarLexer(Context r5, MethodVisitor r6) {
        r6.visitVarInsn(25, 1);
        r6.visitFieldInsn(180, DefaultJSONParser, "lexer", ASMUtils.desc(JSONLexer.class));
        r6.visitTypeInsn(192, JSONLexerBase);
        r6.visitVarInsn(58, r5.var("lexer"));
    }

    public ObjectDeserializer createJavaBeanDeserializer(ParserConfig r10, JavaBeanInfo r11) {
        Class<?> r0 = r11.clazz;
        if (r0.isPrimitive() == true) goto L11;
        String r1 = "FastjsonASMDeserializer_" + this.seed.incrementAndGet() + "_" + r0.getSimpleName();
        Package r2 = ASMDeserializerFactory.class.getPackage();
        if (r2 == null) goto L7;
        String r3 = r2.getName();
        String r4 = r3.replace('.', '/') + "/" + r1;
        String r5 = r3 + "." + r1;
        r1 = r4;
    L8:
        ClassWriter r6 = new ClassWriter();
        r6.visit(49, 33, r1, ASMUtils.type(JavaBeanDeserializer.class), null);
        _init(r6, new Context(r1, r10, r11, 3));
        _createInstance(r6, new Context(r1, r10, r11, 3));
        _deserialze(r6, new Context(r1, r10, r11, 5));
        _deserialzeArrayMapping(r6, new Context(r1, r10, r11, 4));
        byte[] r7 = r6.toByteArray();
        return (ObjectDeserializer) this.classLoader.defineClassPublic(r5, r7, 0, r7.length).getConstructor(new Class[]{ParserConfig.class, JavaBeanInfo.class}).newInstance(new Object[]{r10, r11});
    L7:
        r5 = r1;
        goto L8
    L11:
        throw new IllegalArgumentException("not support type :" + r0.getName());
    }
}
