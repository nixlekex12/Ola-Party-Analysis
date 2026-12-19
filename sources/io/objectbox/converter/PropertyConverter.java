package io.objectbox.converter;

/* JADX INFO: loaded from: classes10.dex */
public interface PropertyConverter<P, D> {
    D convertToDatabaseValue(P r1);

    P convertToEntityProperty(D r1);
}
