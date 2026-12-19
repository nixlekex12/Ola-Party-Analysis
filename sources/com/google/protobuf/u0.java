package com.google.protobuf;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
final class u0 {
    private final Field caseField;
    private final int id;
    private final Field valueField;

    public u0(int r1, Field r2, Field r3) {
        this.id = r1;
        this.caseField = r2;
        this.valueField = r3;
    }

    public Field getCaseField() {
        return this.caseField;
    }

    public int getId() {
        return this.id;
    }

    public Field getValueField() {
        return this.valueField;
    }
}
