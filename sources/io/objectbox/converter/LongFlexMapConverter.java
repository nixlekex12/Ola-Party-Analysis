package io.objectbox.converter;

/* JADX INFO: loaded from: classes10.dex */
public class LongFlexMapConverter extends FlexObjectConverter {
    public LongFlexMapConverter() {
    }

    @Override // io.objectbox.converter.FlexObjectConverter
    protected void checkMapKeyType(Object r2) {
        if ((r2 instanceof Long) == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Map keys must be Long");
    }

    @Override // io.objectbox.converter.FlexObjectConverter
    Object convertToKey(String r1) {
        return Long.valueOf(r1);
    }
}
