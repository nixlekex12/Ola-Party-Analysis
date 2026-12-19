package org.apache.commons.lang3.mutable;

import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
public class MutableBoolean implements Serializable, Comparable<MutableBoolean> {
    private static final long serialVersionUID = -4830728138360036487L;
    private boolean value;

    public MutableBoolean() {
    }

    public MutableBoolean(Boolean r1) {
        this.value = r1.booleanValue();
    }

    public MutableBoolean(boolean r1) {
        this.value = r1;
    }

    public boolean booleanValue() {
        return this.value;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(MutableBoolean r1) {
        return compareTo2(r1);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(MutableBoolean r2) {
        boolean r3 = r2.value;
        boolean r0 = this.value;
        if (r0 != r3) goto L5;
        return 0;
    L5:
        if (r0 == false) goto L7;
        return 1;
    L7:
        return -1;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof MutableBoolean) == true) goto L5;
        return false;
    L5:
        if (this.value != ((MutableBoolean) r3).booleanValue()) goto L9;
        return true;
    L9:
        return false;
    }

    public Boolean getValue() {
        return Boolean.valueOf(this.value);
    }

    /* JADX INFO: renamed from: getValue, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m1001getValue() {
        return getValue();
    }

    public int hashCode() {
        if (this.value == false) goto L5;
        Boolean r0 = Boolean.TRUE;
    L7:
        return r0.hashCode();
    L5:
        r0 = Boolean.FALSE;
        goto L7
    }

    public boolean isFalse() {
        return !this.value;
    }

    public boolean isTrue() {
        if (this.value == true) goto L7;
        return false;
    L7:
        return true;
    }

    public void setFalse() {
        this.value = false;
    }

    public void setTrue() {
        this.value = true;
    }

    public void setValue(Boolean r1) {
        this.value = r1.booleanValue();
    }

    public /* bridge */ /* synthetic */ void setValue(Object r1) {
        setValue((Boolean) r1);
    }

    public void setValue(boolean r1) {
        this.value = r1;
    }

    public Boolean toBoolean() {
        return Boolean.valueOf(booleanValue());
    }

    public String toString() {
        return String.valueOf(this.value);
    }
}
