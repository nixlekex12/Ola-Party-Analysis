package io.objectbox.relation;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.exception.DbDetachedException;
import io.objectbox.internal.e;
import java.io.PrintStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class ToOne<TARGET> implements Serializable {
    private static final long serialVersionUID = 5092547044335989281L;
    private transient BoxStore boxStore;
    private boolean checkIdOfTargetForPut;
    private boolean debugRelations;
    private final Object entity;
    private transient io.objectbox.a<Object> entityBox;
    private final RelationInfo<Object, TARGET> relationInfo;
    private volatile long resolvedTargetId;
    private TARGET target;
    private volatile transient io.objectbox.a<TARGET> targetBox;
    private long targetId;
    private transient Field targetIdField;
    private final boolean virtualProperty;

    public ToOne(Object r1, RelationInfo<?, TARGET> r2) {
        if (r1 == null) goto L10;
        if (r2 == null) goto L8;
        this.entity = r1;
        this.relationInfo = r2;
        this.virtualProperty = r2.targetIdProperty.isVirtual;
        return;
    L8:
        throw new IllegalArgumentException("No relation info given (null)");
    L10:
        throw new IllegalArgumentException("No source entity given (null)");
    }

    public static /* synthetic */ void a(ToOne r0, Object r1) {
        r0.lambda$setAndPutTargetAlways$0(r1);
    }

    private synchronized void clearResolved() {
        monitor-enter(this);
        this.resolvedTargetId = 0;     // Catch: Throwable -> L7
        this.target = null;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private void ensureBoxes(@Nullable TARGET r4) {
        if (this.targetBox != null) goto L19;
        Field r0 = e.b().a(this.entity.getClass(), "__boxStore");
        BoxStore r1 = (BoxStore) r0.get(this.entity);     // Catch: IllegalAccessException -> L16
        this.boxStore = r1;     // Catch: IllegalAccessException -> L16
        if (r1 != null) goto L14;
        if (r4 == null) goto L10;
        this.boxStore = (BoxStore) e.b().a(r4.getClass(), "__boxStore").get(r4);     // Catch: IllegalAccessException -> L16
    L10:
        if (this.boxStore != null) goto L14;
        throw new DbDetachedException("Cannot resolve relation for detached entities, call box.attach(entity) beforehand.");     // Catch: IllegalAccessException -> L16
    L14:
        this.debugRelations = this.boxStore.c0();     // Catch: IllegalAccessException -> L16
        this.entityBox = this.boxStore.d(this.relationInfo.sourceInfo.getEntityClass());
        this.targetBox = this.boxStore.d(this.relationInfo.targetInfo.getEntityClass());
        return;
    L16:
        e = move-exception;
        throw new RuntimeException(e);
    }

    private Field getTargetIdField() {
        if (this.targetIdField != null) goto L6;
        this.targetIdField = e.b().a(this.entity.getClass(), this.relationInfo.targetIdProperty.name);
    L6:
        return this.targetIdField;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void lambda$setAndPutTargetAlways$0(Object r3) {
        setResolvedTarget(r3, this.targetBox.o(r3));
        this.entityBox.o(this.entity);
    }

    private synchronized void setResolvedTarget(@Nullable TARGET r4, long r5) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.debugRelations == false) goto L10;
        PrintStream r0 = System.out;     // Catch: Throwable -> L13
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L13
        r1.append("Setting resolved ToOne target to ");     // Catch: Throwable -> L13
        if (r4 != null) goto L8;
        String r2 = "null";
    L9:
        r1.append(r2);     // Catch: Throwable -> L13
        r1.append(" for ID ");     // Catch: Throwable -> L13
        r1.append(r5);     // Catch: Throwable -> L13
        r0.println(r1.toString());     // Catch: Throwable -> L13
        goto L10
    L8:
        r2 = "non-null";
    L10:
        this.resolvedTargetId = r5;     // Catch: Throwable -> L13
        this.target = r4;     // Catch: Throwable -> L13
        monitor-exit(this);
    }

    public boolean equals(Object r7) {
        if ((r7 instanceof ToOne) == true) goto L5;
        return false;
    L5:
        ToOne r8 = (ToOne) r7;
        if (this.relationInfo == r8.relationInfo) goto L8;
        return false;
    L8:
        if (getTargetId() != r8.getTargetId()) goto L12;
        return true;
    L12:
        return false;
    }

    public TARGET getCachedTarget() {
        return this.target;
    }

    Object getEntity() {
        return this.entity;
    }

    public TARGET getTarget() {
        return getTarget(getTargetId());
    }

    @Internal
    public TARGET getTarget(long r4) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.resolvedTargetId != r4) goto L8;
        TARGET r5 = this.target;     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        return r5;
    L8:
        monitor-exit(this);     // Catch: Throwable -> L11
        ensureBoxes(null);
        TARGET r0 = this.targetBox.c(r4);
        setResolvedTarget(r0, r4);
        return r0;
    }

    public long getTargetId() {
        if (this.virtualProperty == true) goto L5;
        Field r0 = getTargetIdField();
        Long r1 = (Long) r0.get(this.entity);     // Catch: IllegalAccessException -> L13
        if (r1 == null) goto L11;
        return r1.longValue();
    L11:
        return 0;
    L14:
        throw new RuntimeException("Could not access field " + r0);
    L5:
        return this.targetId;
    }

    public int hashCode() {
        long r0 = getTargetId();
        return (int) (r0 ^ (r0 >>> 32));
    }

    @Internal
    public void internalPutTarget(Cursor<TARGET> r3) {
        this.checkIdOfTargetForPut = false;
        long r0 = r3.u(this.target);
        setTargetId(r0);
        setResolvedTarget(this.target, r0);
    }

    @Internal
    public boolean internalRequiresPutTarget() {
        if (this.checkIdOfTargetForPut == true) goto L5;
    L9:
        return false;
    L5:
        if (this.target == null) goto L9;
        if (getTargetId() != 0) goto L9;
        return true;
    }

    public boolean isNull() {
        if (getTargetId() == 0) goto L5;
    L7:
        return false;
    L5:
        if (this.target != null) goto L7;
        return true;
    }

    public boolean isResolved() {
        if (this.resolvedTargetId != getTargetId()) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isResolvedAndNotNull() {
        if (this.resolvedTargetId != 0) goto L5;
    L7:
        return false;
    L5:
        if (this.resolvedTargetId != getTargetId()) goto L7;
        return true;
    }

    public void setAndPutTarget(@Nullable TARGET r6) {
        ensureBoxes(r6);
        if (r6 == null) goto L8;
        long r2 = this.targetBox.h(r6);
        if (r2 != 0) goto L7;
        setAndPutTargetAlways(r6);
        return;
    L7:
        setTargetId(r2);
        setResolvedTarget(r6, r2);
    L9:
        this.entityBox.o(this.entity);
        return;
    L8:
        setTargetId(0);
        clearResolved();
        goto L9
    }

    public void setAndPutTargetAlways(@Nullable final TARGET r3) {
        ensureBoxes(r3);
        if (r3 == null) goto L5;
        this.boxStore.g0(new b(this, r3));
        return;
    L5:
        setTargetId(0);
        clearResolved();
        this.entityBox.o(this.entity);
    }

    void setAndUpdateTargetId(long r1) {
        setTargetId(r1);
        ensureBoxes(null);
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public void setTarget(@Nullable TARGET r6) {
        if (r6 == null) goto L9;
        long r2 = this.relationInfo.targetInfo.getIdGetter().a(r6);
        if (r2 != 0) goto L7;
        boolean r0 = true;
    L8:
        this.checkIdOfTargetForPut = r0;
        setTargetId(r2);
        setResolvedTarget(r6, r2);
        return;
    L7:
        r0 = false;
        goto L8
    L9:
        setTargetId(0);
        clearResolved();
    }

    public void setTargetId(long r4) {
        if (this.virtualProperty == false) goto L13;
        this.targetId = r4;
    L7:
        if (r4 == 0) goto L15;
        this.checkIdOfTargetForPut = false;
        return;
    L15:
        return;
    L13:
        getTargetIdField().set(this.entity, Long.valueOf(r4));     // Catch: IllegalAccessException -> L10
    L10:
        e = move-exception;
        throw new RuntimeException("Could not update to-one ID in entity", e);
    }
}
