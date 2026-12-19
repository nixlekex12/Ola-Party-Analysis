package io.objectbox;

import io.objectbox.annotation.apihint.Internal;
import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
@Internal
public interface EntityInfo<T> extends Serializable {
    Property<T>[] getAllProperties();

    io.objectbox.internal.b<T> getCursorFactory();

    String getDbName();

    Class<T> getEntityClass();

    int getEntityId();

    String getEntityName();

    io.objectbox.internal.c<T> getIdGetter();

    Property<T> getIdProperty();
}
