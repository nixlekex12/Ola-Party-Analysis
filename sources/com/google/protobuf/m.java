package com.google.protobuf;

import com.google.protobuf.m0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m<ContainingType extends m0, Type> {
    public m() {
    }

    public abstract Type getDefaultValue();

    public abstract WireFormat.FieldType getLiteType();

    public abstract m0 getMessageDefaultInstance();

    public abstract int getNumber();

    boolean isLite() {
        return true;
    }

    public abstract boolean isRepeated();
}
