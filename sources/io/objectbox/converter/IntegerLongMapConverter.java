package io.objectbox.converter;

import io.objectbox.flatbuffers.FlexBuffers;

/* JADX INFO: loaded from: classes10.dex */
public class IntegerLongMapConverter extends IntegerFlexMapConverter {
    public IntegerLongMapConverter() {
    }

    @Override // io.objectbox.converter.FlexObjectConverter
    protected boolean shouldRestoreAsLong(FlexBuffers.f r1) {
        return true;
    }
}
