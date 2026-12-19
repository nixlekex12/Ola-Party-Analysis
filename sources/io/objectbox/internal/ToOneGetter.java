package io.objectbox.internal;

import io.objectbox.annotation.apihint.Internal;
import io.objectbox.relation.ToOne;
import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
@Internal
public interface ToOneGetter<SOURCE, TARGET> extends Serializable {
    ToOne<TARGET> getToOne(SOURCE r1);
}
