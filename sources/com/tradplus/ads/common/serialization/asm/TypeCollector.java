package com.tradplus.ads.common.serialization.asm;

import com.tradplus.ads.common.serialization.annotation.JSONType;
import com.tradplus.ads.common.serialization.util.ASMUtils;
import java.lang.reflect.Modifier;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TypeCollector {
    private static String JSONType;
    private static final Map<String, String> primitives = null;
    protected MethodCollector collector;
    protected boolean jsonType;
    private final String methodName;
    private final Class<?>[] parameterTypes;

    static {
        JSONType = ASMUtils.desc(JSONType.class);
        primitives = new AnonymousClass1();
    }

    public TypeCollector(String r1, Class<?>[] r2) {
        this.methodName = r1;
        this.parameterTypes = r2;
        this.collector = null;
    }

    private boolean correctTypeName(Type r4, String r5) {
        String r6 = r4.getClassName();
        StringBuilder r0 = new StringBuilder();
    L4:
        if (r6.endsWith("[]") == false) goto L7;
        r0.append('[');
        r6 = r6.substring(0, r6.length() - 2);
        goto L4
    L7:
        if (r0.length() == 0) goto L14;
        Map<String, String> r1 = primitives;
        if (r1.containsKey(r6) == false) goto L11;
        r0.append(r1.get(r6));
    L12:
        r6 = r0.toString();
        goto L14
    L11:
        r0.append('L');
        r0.append(r6);
        r0.append(';');
    L14:
        return r6.equals(r5);
    }

    public String[] getParameterNamesForMethod() {
        MethodCollector r0 = this.collector;
        if (r0 == null) goto L10;
        if (r0.debugInfoPresent == false) goto L10;
        return r0.getResult().split(",");
    L10:
        return new String[0];
    }

    public boolean hasJsonType() {
        return this.jsonType;
    }

    public boolean matched() {
        if (this.collector == null) goto L5;
        return true;
    L5:
        return false;
    }

    public void visitAnnotation(String r2) {
        if (JSONType.equals(r2) == false) goto L6;
        this.jsonType = true;
        return;
    }

    protected MethodCollector visitMethod(int r7, String r8, String r9) {
        if (this.collector == null) goto L6;
        return null;
    L6:
        if (r8.equals(this.methodName) == true) goto L8;
        return null;
    L8:
        Type[] r10 = Type.getArgumentTypes(r9);
        int r11 = r10.length;
        int r0 = 0;
        int r2 = 0;
        int r3 = 0;
    L9:
        if (r2 >= r11) goto L17;
        String r4 = r10[r2].getClassName();
        if (r4.equals("long") == false) goto L13;
    L14:
        r3 = r3 + 1;
    L15:
        r2 = r2 + 1;
        goto L9
    L13:
        if (r4.equals("double") == false) goto L15;
    L17:
        if (r10.length == this.parameterTypes.length) goto L20;
        return null;
    L20:
        if (r0 >= r10.length) goto L25;
        if (correctTypeName(r10[r0], this.parameterTypes[r0].getName()) == false) goto L23;
        r0 = r0 + 1;
        goto L20
    L23:
        return null;
    L25:
        MethodCollector r12 = new MethodCollector(!Modifier.isStatic(r7) ? 1 : 0, r10.length + r3);
        this.collector = r12;
        return r12;
    }
}
