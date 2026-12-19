package com.google.common.base;

import java.io.Serializable;
import java.lang.Enum;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
final class Enums$StringConverter<T extends Enum<T>> extends Converter<String, T> implements Serializable {
    private static final long serialVersionUID = 0;
    private final Class<T> enumClass;

    Enums$StringConverter(Class<T> r1) {
        this.enumClass = (Class) o.p(r1);
    }

    @Override // com.google.common.base.Converter
    protected /* bridge */ /* synthetic */ String doBackward(Object r1) {
        return doBackward((Enum) r1);
    }

    protected String doBackward(T r1) {
        return r1.name();
    }

    /* JADX INFO: renamed from: doForward, reason: avoid collision after fix types in other method */
    protected T doForward2(String r2) {
        return (T) Enum.valueOf(this.enumClass, r2);
    }

    @Override // com.google.common.base.Converter
    protected /* bridge */ /* synthetic */ Object doForward(String r1) {
        return doForward2(r1);
    }

    @Override // com.google.common.base.Converter, com.google.common.base.g
    public boolean equals(@CheckForNull Object r2) {
        if ((r2 instanceof Enums$StringConverter) == true) goto L5;
        return false;
    L5:
        return this.enumClass.equals(((Enums$StringConverter) r2).enumClass);
    }

    public int hashCode() {
        return this.enumClass.hashCode();
    }

    public String toString() {
        String r0 = this.enumClass.getName();
        StringBuilder r2 = new StringBuilder(r0.length() + 29);
        r2.append("Enums.stringConverter(");
        r2.append(r0);
        r2.append(".class)");
        return r2.toString();
    }
}
