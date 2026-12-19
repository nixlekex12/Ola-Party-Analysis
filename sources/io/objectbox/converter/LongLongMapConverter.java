package io.objectbox.converter;

import io.objectbox.flatbuffers.FlexBuffers;

/* JADX INFO: loaded from: classes10.dex */
public class LongLongMapConverter extends LongFlexMapConverter {
    public LongLongMapConverter() {
    }

    @Override // io.objectbox.converter.FlexObjectConverter
    protected boolean shouldRestoreAsLong(FlexBuffers.f r1) {
        return true;
    }
}
