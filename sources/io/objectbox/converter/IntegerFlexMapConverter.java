package io.objectbox.converter;

/* JADX INFO: loaded from: classes10.dex */
public class IntegerFlexMapConverter extends FlexObjectConverter {
    public IntegerFlexMapConverter() {
    }

    @Override // io.objectbox.converter.FlexObjectConverter
    protected void checkMapKeyType(Object r2) {
        if ((r2 instanceof Integer) == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Map keys must be Integer");
    }

    @Override // io.objectbox.converter.FlexObjectConverter
    Integer convertToKey(String r1) {
        return Integer.valueOf(r1);
    }

    @Override // io.objectbox.converter.FlexObjectConverter
    /* bridge */ /* synthetic */ Object convertToKey(String r1) {
        return convertToKey(r1);
    }
}
