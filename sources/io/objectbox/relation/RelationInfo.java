package io.objectbox.relation;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.internal.ToManyGetter;
import io.objectbox.internal.ToOneGetter;
import io.objectbox.query.g;
import io.objectbox.query.l;
import java.io.Serializable;
import javax.annotation.concurrent.Immutable;

/* JADX INFO: loaded from: classes10.dex */
@Internal
@Immutable
public class RelationInfo<SOURCE, TARGET> implements Serializable {
    private static final long serialVersionUID = 7412962174183812632L;
    public final ToManyGetter<TARGET, SOURCE> backlinkToManyGetter;
    public final ToOneGetter<TARGET, SOURCE> backlinkToOneGetter;
    public final int relationId;
    public final EntityInfo<SOURCE> sourceInfo;
    public final Property<?> targetIdProperty;
    public final EntityInfo<TARGET> targetInfo;
    public final int targetRelationId;
    public final ToManyGetter<SOURCE, TARGET> toManyGetter;
    public final ToOneGetter<SOURCE, TARGET> toOneGetter;

    /* JADX WARN: Multi-variable type inference failed */
    public RelationInfo(EntityInfo<SOURCE> r1, EntityInfo<TARGET> r2, Property<SOURCE> r3, ToOneGetter<SOURCE, TARGET> r4) {
        this.sourceInfo = r1;
        this.targetInfo = r2;
        this.targetIdProperty = r3;
        this.toOneGetter = r4;
    }

    public RelationInfo(EntityInfo<SOURCE> r1, EntityInfo<TARGET> r2, ToManyGetter<SOURCE, TARGET> r3, int r4) {
        this.sourceInfo = r1;
        this.targetInfo = r2;
        this.toManyGetter = r3;
        this.relationId = r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RelationInfo(EntityInfo<SOURCE> r1, EntityInfo<TARGET> r2, ToManyGetter<SOURCE, TARGET> r3, Property<TARGET> r4, ToOneGetter<TARGET, SOURCE> r5) {
        this.sourceInfo = r1;
        this.targetInfo = r2;
        this.targetIdProperty = r4;
        this.toManyGetter = r3;
        this.backlinkToOneGetter = r5;
    }

    public RelationInfo(EntityInfo<SOURCE> r1, EntityInfo<TARGET> r2, ToManyGetter<SOURCE, TARGET> r3, ToManyGetter<TARGET, SOURCE> r4, int r5) {
        this.sourceInfo = r1;
        this.targetInfo = r2;
        this.toManyGetter = r3;
        this.targetRelationId = r5;
        this.backlinkToManyGetter = r4;
    }

    public boolean isBacklink() {
        if (this.backlinkToManyGetter == null) goto L5;
    L8:
        return true;
    L5:
        if (this.backlinkToOneGetter != null) goto L8;
        return false;
    }

    public g<SOURCE> relationCount(int r2) {
        if (this.targetIdProperty == null) goto L7;
        return new l(this, r2);
    L7:
        throw new IllegalStateException("The relation count condition is only supported for 1:N (ToMany using @Backlink) relations.");
    }

    public String toString() {
        return "RelationInfo from " + this.sourceInfo.getEntityClass() + " to " + this.targetInfo.getEntityClass();
    }
}
