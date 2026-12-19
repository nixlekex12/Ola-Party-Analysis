package io.objectbox.relation;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.annotation.apihint.Beta;
import io.objectbox.annotation.apihint.Experimental;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.exception.DbDetachedException;
import io.objectbox.internal.ToManyGetter;
import io.objectbox.internal.ToOneGetter;
import io.objectbox.internal.c;
import io.objectbox.internal.e;
import io.objectbox.query.i;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class ToMany<TARGET> implements List<TARGET>, Serializable {
    private static final Integer ONE = null;
    private static final long serialVersionUID = 2367317778240689006L;
    private transient BoxStore boxStore;
    private transient Comparator<TARGET> comparator;
    private List<TARGET> entities;
    private volatile Map<TARGET, Boolean> entitiesAdded;
    private Map<TARGET, Boolean> entitiesRemoved;
    List<TARGET> entitiesToPut;
    List<TARGET> entitiesToRemoveFromDb;
    private final Object entity;
    private transient io.objectbox.a<Object> entityBox;
    private Map<TARGET, Integer> entityCounts;
    private volatile ListFactory listFactory;
    private final RelationInfo<Object, TARGET> relationInfo;
    private transient boolean removeFromTargetBox;
    private volatile transient io.objectbox.a<TARGET> targetBox;

    class a implements Comparator<TARGET> {
        c<TARGET> a;
        final /* synthetic */ ToMany b;

        a(ToMany r1) {
            this.b = r1;
            this.a = ToMany.access$000(r1).targetInfo.getIdGetter();
        }

        @Override // java.util.Comparator
        public int compare(TARGET r8, TARGET r9) {
            long r0 = this.a.a(r8);
            long r10 = this.a.a(r9);
            if (r0 != 0) goto L6;
            r0 = Long.MAX_VALUE;
        L6:
            if (r10 != 0) goto L8;
            r10 = Long.MAX_VALUE;
        L8:
            long r1 = r0 - r10;
            if (r1 >= 0) goto L12;
            return -1;
        L12:
            if (r1 <= 0) goto L15;
            return 1;
        L15:
            return 0;
        }
    }

    static {
        ONE = 1;
    }

    public ToMany(Object r1, RelationInfo<?, TARGET> r2) {
        if (r1 == null) goto L10;
        if (r2 == null) goto L8;
        this.entity = r1;
        this.relationInfo = r2;
        return;
    L8:
        throw new IllegalArgumentException("No relation info given (null)");
    L10:
        throw new IllegalArgumentException("No source entity given (null)");
    }

    public static /* synthetic */ void a(ToMany r0) {
        r0.lambda$applyChangesToDb$0();
    }

    static /* synthetic */ RelationInfo access$000(ToMany r0) {
        return r0.relationInfo;
    }

    private void addStandaloneRelations(Cursor<?> r9, long r10, TARGET[] r12, c<TARGET> r13) {
        int r0 = r12.length;
        long[] r5 = new long[r0];
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L9;
        long r2 = r13.a(r12[r1]);
        if (r2 == 0) goto L8;
        r5[r1] = r2;
        r1 = r1 + 1;
        goto L3
    L8:
        throw new IllegalStateException("Target entity has no ID (should have been put before)");
    L9:
        r9.p(this.relationInfo.relationId, r10, r5, false);
    }

    private void ensureBoxes() {
        if (this.targetBox != null) goto L13;
        Field r0 = e.b().a(this.entity.getClass(), "__boxStore");
        BoxStore r1 = (BoxStore) r0.get(this.entity);     // Catch: IllegalAccessException -> L10
        this.boxStore = r1;     // Catch: IllegalAccessException -> L10
        if (r1 == null) goto L9;
        this.entityBox = r1.d(this.relationInfo.sourceInfo.getEntityClass());
        this.targetBox = this.boxStore.d(this.relationInfo.targetInfo.getEntityClass());
        return;
    L9:
        throw new DbDetachedException("Cannot resolve relation for detached entities, call box.attach(entity) beforehand.");     // Catch: IllegalAccessException -> L10
    L10:
        e = move-exception;
        throw new RuntimeException(e);
    }

    private void ensureEntities() {
        if (this.entities != null) goto L35;
        long r5 = this.relationInfo.sourceInfo.getIdGetter().a(this.entity);
        if (r5 != 0) goto L15;
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L8:
        if (this.entities != null) goto L10;
        this.entities = getListFactory().createList();     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);     // Catch: Throwable -> L12
        return;
    L15:
        ensureBoxes();
        RelationInfo<Object, TARGET> r0 = this.relationInfo;
        int r4 = r0.relationId;
        if (r4 == 0) goto L20;
        int r3 = r0.sourceInfo.getEntityId();
        io.objectbox.a<TARGET> r2 = this.targetBox;
        boolean r7 = false;
    L18:
        List<TARGET> r1 = r2.n(r3, r4, r5, r7);
    L23:
        Comparator<TARGET> r6 = this.comparator;
        if (r6 == null) goto L26;
        Collections.sort(r1, r6);
    L26:
        monitor-enter(this);
    L32:
        th = move-exception;
        throw th;
    L28:
        if (this.entities != null) goto L30;
        this.entities = r1;     // Catch: Throwable -> L32
    L30:
        monitor-exit(this);     // Catch: Throwable -> L32
        return;
    L20:
        if (r0.targetIdProperty == null) goto L22;
        r1 = this.targetBox.m(this.relationInfo.targetInfo.getEntityId(), this.relationInfo.targetIdProperty, r5);
        goto L23
    L22:
        r2 = this.targetBox;
        r3 = this.relationInfo.targetInfo.getEntityId();
        r4 = this.relationInfo.targetRelationId;
        r7 = true;
        goto L18
    }

    private void ensureEntitiesWithTrackingLists() {
        ensureEntities();
        if (this.entitiesAdded != null) goto L18;
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L6:
        if (this.entitiesAdded != null) goto L13;
        this.entitiesAdded = new LinkedHashMap();     // Catch: Throwable -> L15
        this.entitiesRemoved = new LinkedHashMap();     // Catch: Throwable -> L15
        this.entityCounts = new HashMap();     // Catch: Throwable -> L15
        Iterator<TARGET> r0 = this.entities.iterator();     // Catch: Throwable -> L15
    L9:
        if (r0.hasNext() == false) goto L13;
        TARGET r1 = r0.next();     // Catch: Throwable -> L15
        Integer r2 = this.entityCounts.put(r1, ONE);     // Catch: Throwable -> L15
        if (r2 == null) goto L9;
        this.entityCounts.put(r1, Integer.valueOf(r2.intValue() + 1));     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);     // Catch: Throwable -> L15
        return;
    }

    private /* synthetic */ void lambda$applyChangesToDb$0() {
        internalApplyToDb(io.objectbox.e.a(this.entityBox), io.objectbox.e.a(this.targetBox));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean prepareToManyBacklinkEntitiesForDb(long r9, c<TARGET> r11, @Nullable Map<TARGET, Boolean> r12, @Nullable Map<TARGET, Boolean> r13) {
        ToManyGetter<TARGET, Object> r0 = this.relationInfo.backlinkToManyGetter;
        monitor-enter(this);
        if (r12 != null) goto L50;
    L25:
        if (r13 == null) goto L40;
        Iterator<TARGET> r14 = r13.keySet().iterator();     // Catch: Throwable -> L23
    L28:
        if (r14.hasNext() == false) goto L38;
        TARGET r3 = r14.next();     // Catch: Throwable -> L23
        ToMany r4 = (ToMany) r0.getToMany(r3);     // Catch: Throwable -> L23
        if (r4.getById(r9) == null) goto L28;
        r4.removeById(r9);     // Catch: Throwable -> L23
        if (r11.a(r3) == 0) goto L28;
        if (this.removeFromTargetBox == false) goto L37;
        List<TARGET> r5 = this.entitiesToRemoveFromDb;     // Catch: Throwable -> L23
    L36:
        r5.add(r3);     // Catch: Throwable -> L23
        goto L28
    L37:
        r5 = this.entitiesToPut;     // Catch: Throwable -> L23
        goto L36
    L38:
        r13.clear();     // Catch: Throwable -> L23
    L40:
        if (this.entitiesToPut.isEmpty() == true) goto L42;
    L45:
        boolean r10 = true;
    L46:
        monitor-exit(this);     // Catch: Throwable -> L23
        return r10;
    L42:
        if (this.entitiesToRemoveFromDb.isEmpty() == false) goto L45;
        r10 = false;
        goto L46
    L50:
    L23:
        th = move-exception;
        throw th;
    L7:
        if (r12.isEmpty() == true) goto L25;
        Iterator<TARGET> r6 = r12.keySet().iterator();     // Catch: Throwable -> L23
    L10:
        if (r6.hasNext() == false) goto L22;
        TARGET r7 = r6.next();     // Catch: Throwable -> L23
        ToMany r8 = (ToMany) r0.getToMany(r7);     // Catch: Throwable -> L23
        if (r8 == 0) goto L21;
        if (r8.getById(r9) == null) goto L15;
        if (r11.a(r7) != 0) goto L10;
        List<TARGET> r15 = this.entitiesToPut;     // Catch: Throwable -> L23
    L16:
        r15.add(r7);     // Catch: Throwable -> L23
        goto L10
    L15:
        r8.add(this.entity);     // Catch: Throwable -> L23
        r15 = this.entitiesToPut;     // Catch: Throwable -> L23
        goto L16
    L21:
        throw new IllegalStateException("The ToMany property for " + this.relationInfo.targetInfo.getEntityName() + " is null");     // Catch: Throwable -> L23
    L22:
        r12.clear();     // Catch: Throwable -> L23
        goto L25
    }

    private boolean prepareToOneBacklinkEntitiesForDb(long r10, c<TARGET> r12, @Nullable Map<TARGET, Boolean> r13, @Nullable Map<TARGET, Boolean> r14) {
        ToOneGetter<TARGET, Object> r0 = this.relationInfo.backlinkToOneGetter;
        monitor-enter(this);
        if (r13 != null) goto L50;
    L25:
        if (r14 == null) goto L40;
        Iterator<TARGET> r15 = r14.keySet().iterator();     // Catch: Throwable -> L23
    L28:
        if (r15.hasNext() == false) goto L38;
        TARGET r3 = r15.next();     // Catch: Throwable -> L23
        ToOne<Object> r4 = r0.getToOne(r3);     // Catch: Throwable -> L23
        if (r4.getTargetId() != r10) goto L28;
        r4.setTarget(null);     // Catch: Throwable -> L23
        if (r12.a(r3) == 0) goto L28;
        if (this.removeFromTargetBox == false) goto L37;
        List<TARGET> r5 = this.entitiesToRemoveFromDb;     // Catch: Throwable -> L23
    L36:
        r5.add(r3);     // Catch: Throwable -> L23
        goto L28
    L37:
        r5 = this.entitiesToPut;     // Catch: Throwable -> L23
        goto L36
    L38:
        r14.clear();     // Catch: Throwable -> L23
    L40:
        if (this.entitiesToPut.isEmpty() == true) goto L42;
    L45:
        boolean r11 = true;
    L46:
        monitor-exit(this);     // Catch: Throwable -> L23
        return r11;
    L42:
        if (this.entitiesToRemoveFromDb.isEmpty() == false) goto L45;
        r11 = false;
        goto L46
    L50:
    L23:
        th = move-exception;
        throw th;
    L7:
        if (r13.isEmpty() == true) goto L25;
        Iterator<TARGET> r6 = r13.keySet().iterator();     // Catch: Throwable -> L23
    L10:
        if (r6.hasNext() == false) goto L22;
        TARGET r7 = r6.next();     // Catch: Throwable -> L23
        ToOne<Object> r8 = r0.getToOne(r7);     // Catch: Throwable -> L23
        if (r8 == null) goto L21;
        if (r8.getTargetId() != r10) goto L15;
        if (r12.a(r7) != 0) goto L10;
        List<TARGET> r9 = this.entitiesToPut;     // Catch: Throwable -> L23
    L16:
        r9.add(r7);     // Catch: Throwable -> L23
        goto L10
    L15:
        r8.setTarget(this.entity);     // Catch: Throwable -> L23
        r9 = this.entitiesToPut;     // Catch: Throwable -> L23
        goto L16
    L21:
        throw new IllegalStateException("The ToOne property for " + this.relationInfo.targetInfo.getEntityName() + "." + this.relationInfo.targetIdProperty.name + " is null");     // Catch: Throwable -> L23
    L22:
        r13.clear();     // Catch: Throwable -> L23
        goto L25
    }

    private void removeStandaloneRelations(Cursor<?> r8, long r9, List<TARGET> r11, c<TARGET> r12) {
        Iterator<TARGET> r0 = r11.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        if (r12.a(r0.next()) != 0) goto L4;
        r0.remove();
        goto L4
    L8:
        int r1 = r11.size();
        if (r1 <= 0) goto L21;
        long[] r5 = new long[r1];
        int r2 = 0;
    L11:
        if (r2 >= r1) goto L13;
        r5[r2] = r12.a(r11.get(r2));
        r2 = r2 + 1;
        goto L11
    L13:
        r8.p(this.relationInfo.relationId, r9, r5, true);
        return;
    }

    private void trackAdd(TARGET r3) {
        ensureEntitiesWithTrackingLists();
        Integer r0 = this.entityCounts.put(r3, ONE);
        if (r0 == null) goto L5;
        this.entityCounts.put(r3, Integer.valueOf(r0.intValue() + 1));
    L5:
        this.entitiesAdded.put(r3, Boolean.TRUE);
        this.entitiesRemoved.remove(r3);
    }

    private void trackAdd(Collection<? extends TARGET> r2) {
        ensureEntitiesWithTrackingLists();
        Iterator<? extends TARGET> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        trackAdd(r3.next());
        goto L4
    }

    private void trackRemove(TARGET r4) {
        ensureEntitiesWithTrackingLists();
        Integer r0 = this.entityCounts.remove(r4);
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.intValue() != 1) goto L8;
        this.entityCounts.remove(r4);
        this.entitiesAdded.remove(r4);
        this.entitiesRemoved.put(r4, Boolean.TRUE);
        return;
    L8:
        if (r0.intValue() <= 1) goto L11;
        this.entityCounts.put(r4, Integer.valueOf(r0.intValue() - 1));
        return;
    L11:
        throw new IllegalStateException("Illegal count: " + r0);
    }

    @Override // java.util.List
    public synchronized void add(int r2, TARGET r3) {
        monitor-enter(this);
        trackAdd(r3);     // Catch: Throwable -> L6
        this.entities.add(r2, r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List, java.util.Collection
    public synchronized boolean add(TARGET r2) {
        monitor-enter(this);
        trackAdd(r2);     // Catch: Throwable -> L6
        boolean r3 = this.entities.add(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List
    public synchronized boolean addAll(int r2, Collection<? extends TARGET> r3) {
        monitor-enter(this);
        trackAdd(r3);     // Catch: Throwable -> L6
        boolean r4 = this.entities.addAll(r2, r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List, java.util.Collection
    public synchronized boolean addAll(Collection<? extends TARGET> r2) {
        monitor-enter(this);
        trackAdd(r2);     // Catch: Throwable -> L6
        boolean r3 = this.entities.addAll(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public void applyChangesToDb() {
        if (this.relationInfo.sourceInfo.getIdGetter().a(this.entity) == 0) goto L12;
        ensureBoxes();     // Catch: DbDetachedException -> L9
        if (internalCheckApplyToDbRequired() == false) goto L15;
        this.boxStore.g0(new io.objectbox.relation.a(this));
        return;
    L15:
        return;
    L10:
        throw new IllegalStateException("The source entity was not yet persisted, use box.put() on it instead");
    L12:
        throw new IllegalStateException("The source entity was not yet persisted (no ID), use box.put() on it instead");
    }

    @Override // java.util.List, java.util.Collection
    public synchronized void clear() {
        monitor-enter(this);
        ensureEntitiesWithTrackingLists();     // Catch: Throwable -> L18
        List<TARGET> r0 = this.entities;     // Catch: Throwable -> L18
        if (r0 == null) goto L10;
        Iterator<TARGET> r1 = r0.iterator();     // Catch: Throwable -> L18
    L7:
        if (r1.hasNext() == false) goto L9;
        TARGET r2 = r1.next();     // Catch: Throwable -> L18
        this.entitiesRemoved.put(r2, Boolean.TRUE);     // Catch: Throwable -> L18
        goto L7
    L9:
        r0.clear();     // Catch: Throwable -> L18
    L10:
        Map<TARGET, Boolean> r3 = this.entitiesAdded;     // Catch: Throwable -> L18
        if (r3 == null) goto L13;
        r3.clear();     // Catch: Throwable -> L18
    L13:
        Map<TARGET, Integer> r4 = this.entityCounts;     // Catch: Throwable -> L18
        if (r4 == null) goto L16;
        r4.clear();     // Catch: Throwable -> L18
    L16:
        monitor-exit(this);
        return;
    L18:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object r2) {
        ensureEntities();
        return this.entities.contains(r2);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<?> r2) {
        ensureEntities();
        return this.entities.containsAll(r2);
    }

    @Override // java.util.List
    public TARGET get(int r2) {
        ensureEntities();
        return this.entities.get(r2);
    }

    public int getAddCount() {
        Map<TARGET, Boolean> r0 = this.entitiesAdded;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.size();
    }

    @Beta
    public TARGET getById(long r9) {
        ensureEntities();
        Object[] r0 = this.entities.toArray();
        c<TARGET> r1 = this.relationInfo.targetInfo.getIdGetter();
        int r2 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L8;
        TARGET r4 = (TARGET) r0[r3];
        if (r1.a(r4) == r9) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return r4;
    L8:
        return null;
    }

    Object getEntity() {
        return this.entity;
    }

    public ListFactory getListFactory() {
        ListFactory r0 = this.listFactory;
        if (r0 != null) goto L13;
        monitor-enter(this);
        r0 = this.listFactory;     // Catch: Throwable -> L10
        if (r0 != null) goto L8;
        r0 = new ListFactory.CopyOnWriteArrayListFactory();     // Catch: Throwable -> L10
        this.listFactory = r0;     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    L13:
        return r0;
    }

    public int getRemoveCount() {
        Map<TARGET, Boolean> r0 = this.entitiesRemoved;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Beta
    public boolean hasA(i<TARGET> r6) {
        Object[] r0 = toArray();
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        if (r6.a(r0[r3]) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Beta
    public boolean hasAll(i<TARGET> r6) {
        Object[] r0 = toArray();
        if (r0.length != 0) goto L5;
        return false;
    L5:
        int r1 = r0.length;
        int r3 = 0;
    L6:
        if (r3 >= r1) goto L11;
        if (r6.a(r0[r3]) == false) goto L9;
        r3 = r3 + 1;
        goto L6
    L9:
        return false;
    L11:
        return true;
    }

    public boolean hasPendingDbChanges() {
        Map<TARGET, Boolean> r0 = this.entitiesAdded;
        if (r0 != null) goto L5;
    L7:
        Map<TARGET, Boolean> r1 = this.entitiesRemoved;
        if (r1 != null) goto L10;
    L12:
        return false;
    L10:
        if (r1.isEmpty() == true) goto L12;
        return true;
    L5:
        if (r0.isEmpty() == true) goto L7;
        return true;
    }

    @Override // java.util.List
    public int indexOf(Object r2) {
        ensureEntities();
        return this.entities.indexOf(r2);
    }

    @Beta
    public int indexOfId(long r9) {
        ensureEntities();
        Object[] r0 = this.entities.toArray();
        c<TARGET> r1 = this.relationInfo.targetInfo.getIdGetter();
        int r2 = r0.length;
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r3 >= r2) goto L8;
        if (r1.a(r0[r3]) == r9) goto L6;
        r4 = r4 + 1;
        r3 = r3 + 1;
        goto L3
    L6:
        return r4;
    L8:
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Internal
    public void internalApplyToDb(Cursor<?> r17, Cursor<TARGET> r18) {
        RelationInfo<Object, TARGET> r1 = this.relationInfo;
        int r3 = 0;
        if (r1.relationId == 0) goto L5;
        boolean r2 = true;
    L6:
        c<TARGET> r8 = r1.targetInfo.getIdGetter();
        monitor-enter(this);
        Object[] r4 = null;
        if (r2 == true) goto L63;
        ArrayList r9 = null;
        Object[] r10 = null;
    L30:
        if (this.entitiesToRemoveFromDb.isEmpty() == false) goto L32;
        Object[] r6 = null;
    L33:
        this.entitiesToRemoveFromDb.clear();     // Catch: Throwable -> L60
        if (this.entitiesToPut.isEmpty() == true) goto L37;
        r4 = this.entitiesToPut.toArray();     // Catch: Throwable -> L60
    L37:
        this.entitiesToPut.clear();     // Catch: Throwable -> L60
        monitor-exit(this);     // Catch: Throwable -> L60
        if (r6 == null) goto L46;
        int r11 = r6.length;
        int r12 = 0;
    L41:
        if (r12 >= r11) goto L46;
        long r13 = r8.a(r6[r12]);
        if (r13 == 0) goto L45;
        r18.c(r13);
    L45:
        r12 = r12 + 1;
    L46:
        if (r4 == null) goto L50;
        int r7 = r4.length;
    L48:
        if (r3 >= r7) goto L50;
        r18.u(r4[r3]);
        r3 = r3 + 1;
    L50:
        if (r2 == false) goto L59;
        long r14 = this.relationInfo.sourceInfo.getIdGetter().a(this.entity);
        if (r14 == 0) goto L58;
        if (r9 == null) goto L55;
        removeStandaloneRelations(r17, r14, r9, r8);
    L55:
        if (r10 == null) goto L74;
        addStandaloneRelations(r17, r14, r10, r8);
        return;
    L74:
        return;
    L58:
        throw new IllegalStateException("Source entity has no ID (should have been put before)");
    L59:
        return;
    L60:
        th = move-exception;
        throw th;
    L32:
        r6 = this.entitiesToRemoveFromDb.toArray();     // Catch: Throwable -> L60
        goto L33
    L63:
        Iterator<TARGET> r15 = this.entitiesAdded.keySet().iterator();     // Catch: Throwable -> L60
    L12:
        if (r15.hasNext() == false) goto L17;
        TARGET r16 = r15.next();     // Catch: Throwable -> L60
        if (r8.a(r16) != 0) goto L12;
        this.entitiesToPut.add(r16);     // Catch: Throwable -> L60
        goto L12
    L17:
        if (this.removeFromTargetBox == false) goto L20;
        this.entitiesToRemoveFromDb.addAll(this.entitiesRemoved.keySet());     // Catch: Throwable -> L60
    L20:
        if (this.entitiesAdded.isEmpty() == true) goto L22;
        Object[] r19 = this.entitiesAdded.keySet().toArray();     // Catch: Throwable -> L60
        this.entitiesAdded.clear();     // Catch: Throwable -> L60
    L24:
        if (this.entitiesRemoved.isEmpty() == true) goto L26;
        r9 = new ArrayList(this.entitiesRemoved.keySet());     // Catch: Throwable -> L60
        this.entitiesRemoved.clear();     // Catch: Throwable -> L60
    L27:
        r10 = r19;
        goto L30
    L26:
        r9 = null;
        goto L27
    L22:
        r19 = null;
        goto L24
    L5:
        r2 = false;
        goto L6
    }

    @Internal
    public boolean internalCheckApplyToDbRequired() {
        if (hasPendingDbChanges() == true) goto L6;
        return false;
    L6:
        monitor-enter(this);
    L25:
        th = move-exception;
        throw th;
    L8:
        if (this.entitiesToPut != null) goto L10;
        this.entitiesToPut = new ArrayList();     // Catch: Throwable -> L25
        this.entitiesToRemoveFromDb = new ArrayList();     // Catch: Throwable -> L25
    L10:
        monitor-exit(this);     // Catch: Throwable -> L25
        RelationInfo<Object, TARGET> r0 = this.relationInfo;
        if (r0.relationId == 0) goto L15;
        return true;
    L15:
        long r3 = r0.sourceInfo.getIdGetter().a(this.entity);
        if (r3 == 0) goto L24;
        c<TARGET> r5 = this.relationInfo.targetInfo.getIdGetter();
        Map<TARGET, Boolean> r6 = this.entitiesAdded;
        Map<TARGET, Boolean> r7 = this.entitiesRemoved;
        if (this.relationInfo.targetRelationId == 0) goto L22;
        return prepareToManyBacklinkEntitiesForDb(r3, r5, r6, r7);
    L22:
        return prepareToOneBacklinkEntitiesForDb(r3, r5, r6, r7);
    L24:
        throw new IllegalStateException("Source entity has no ID (should have been put before)");
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        ensureEntities();
        return this.entities.isEmpty();
    }

    public boolean isResolved() {
        if (this.entities == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    @Nonnull
    public Iterator<TARGET> iterator() {
        ensureEntities();
        return this.entities.iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object r2) {
        ensureEntities();
        return this.entities.lastIndexOf(r2);
    }

    @Override // java.util.List
    @Nonnull
    public ListIterator<TARGET> listIterator() {
        ensureEntities();
        return this.entities.listIterator();
    }

    @Override // java.util.List
    @Nonnull
    public ListIterator<TARGET> listIterator(int r2) {
        ensureEntities();
        return this.entities.listIterator(r2);
    }

    @Override // java.util.List
    public synchronized TARGET remove(int r2) {
        monitor-enter(this);
        ensureEntitiesWithTrackingLists();     // Catch: Throwable -> L6
        TARGET r3 = this.entities.remove(r2);     // Catch: Throwable -> L6
        trackRemove(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.List, java.util.Collection
    public synchronized boolean remove(Object r2) {
        monitor-enter(this);
        ensureEntitiesWithTrackingLists();     // Catch: Throwable -> L8
        boolean r0 = this.entities.remove(r2);     // Catch: Throwable -> L8
        if (r0 == false) goto L6;
        trackRemove(r2);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return r0;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List, java.util.Collection
    public synchronized boolean removeAll(Collection<?> r3) {
        monitor-enter(this);
        boolean r0 = false;
        Iterator<?> r4 = r3.iterator();     // Catch: Throwable -> L11
    L6:
        if (r4.hasNext() == false) goto L9;
        r0 = r0 | remove(r4.next());
        goto L6
    L9:
        monitor-exit(this);
        return r0;
    L11:
        th = move-exception;
        throw th;
    }

    public synchronized TARGET removeById(long r8) {
        monitor-enter(this);
        ensureEntities();     // Catch: Throwable -> L17
        int r0 = this.entities.size();     // Catch: Throwable -> L17
        c<TARGET> r1 = this.relationInfo.targetInfo.getIdGetter();     // Catch: Throwable -> L17
        int r2 = 0;
    L4:
        if (r2 >= r0) goto L15;
        TARGET r3 = this.entities.get(r2);     // Catch: Throwable -> L17
        if (r1.a(r3) == r8) goto L7;
        r2 = r2 + 1;
        goto L4
    L7:
        TARGET r9 = remove(r2);     // Catch: Throwable -> L17
        if (r9 != r3) goto L12;
        monitor-exit(this);
        return r3;
    L12:
        throw new IllegalStateException("Mismatch: " + r9 + " vs. " + r3);     // Catch: Throwable -> L17
    L15:
        monitor-exit(this);
        return null;
    L17:
        th = move-exception;
        throw th;
    }

    public synchronized void reset() {
        monitor-enter(this);
        this.entities = null;     // Catch: Throwable -> L7
        this.entitiesAdded = null;     // Catch: Throwable -> L7
        this.entitiesRemoved = null;     // Catch: Throwable -> L7
        this.entitiesToRemoveFromDb = null;     // Catch: Throwable -> L7
        this.entitiesToPut = null;     // Catch: Throwable -> L7
        this.entityCounts = null;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List, java.util.Collection
    public synchronized boolean retainAll(Collection<?> r6) {
        monitor-enter(this);
        ensureEntitiesWithTrackingLists();     // Catch: Throwable -> L15
        boolean r0 = false;
        ArrayList r1 = null;
        Iterator<TARGET> r2 = this.entities.iterator();     // Catch: Throwable -> L15
    L5:
        if (r2.hasNext() == false) goto L11;
        TARGET r3 = r2.next();     // Catch: Throwable -> L15
        if (r6.contains(r3) == true) goto L5;
        if (r1 != null) goto L10;
        r1 = new ArrayList();     // Catch: Throwable -> L15
    L10:
        r1.add(r3);     // Catch: Throwable -> L15
        r0 = true;
        goto L5
    L11:
        if (r1 == null) goto L13;
        removeAll(r1);     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);
        return r0;
    L15:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List
    public synchronized TARGET set(int r2, TARGET r3) {
        monitor-enter(this);
        ensureEntitiesWithTrackingLists();     // Catch: Throwable -> L6
        TARGET r4 = this.entities.set(r2, r3);     // Catch: Throwable -> L6
        trackRemove(r4);     // Catch: Throwable -> L6
        trackAdd(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    @Experimental
    public void setComparator(Comparator<TARGET> r1) {
        this.comparator = r1;
    }

    @Experimental
    public void setListFactory(ListFactory r2) {
        if (r2 == null) goto L6;
        this.listFactory = r2;
        return;
    L6:
        throw new IllegalArgumentException("ListFactory is null");
    }

    @Experimental
    public synchronized void setRemoveFromTargetBox(boolean r1) {
        monitor-enter(this);
        this.removeFromTargetBox = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        ensureEntities();
        return this.entities.size();
    }

    public void sortById() {
        ensureEntities();
        Collections.sort(this.entities, new a(this));
    }

    @Override // java.util.List
    @Nonnull
    public List<TARGET> subList(int r2, int r3) {
        ensureEntities();
        return this.entities.subList(r2, r3);
    }

    @Override // java.util.List, java.util.Collection
    @Nonnull
    public Object[] toArray() {
        ensureEntities();
        return this.entities.toArray();
    }

    @Override // java.util.List, java.util.Collection
    @Nonnull
    public <T> T[] toArray(T[] r2) {
        ensureEntities();
        return (T[]) this.entities.toArray(r2);
    }
}
