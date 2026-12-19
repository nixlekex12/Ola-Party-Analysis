package org.apache.commons.lang3.mutable;

import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
public class MutableObject<T> implements Serializable {
    private static final long serialVersionUID = 86241875189L;
    private T value;

    public MutableObject() {
    }

    public MutableObject(T r1) {
        this.value = r1;
    }

    public boolean equals(Object r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        if (this != r4) goto L9;
        return true;
    L9:
        if (getClass() == r4.getClass()) goto L11;
        return false;
    L11:
        return this.value.equals(((MutableObject) r4).value);
    }

    public T getValue() {
        return this.value;
    }

    public int hashCode() {
        T r0 = this.value;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.hashCode();
    }

    public void setValue(T r1) {
        this.value = r1;
    }

    public String toString() {
        T r0 = this.value;
        if (r0 != null) goto L6;
        return "null";
    L6:
        return r0.toString();
    }
}
