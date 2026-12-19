package com.yy.hiidostatis.inner.implementation;

import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes5.dex */
public class TaskDataSet implements Serializable {
    private static final Comparator<TaskData> DATA_COMPARATOR = null;
    private static final long serialVersionUID = -8880276834197410994L;
    private Set<TaskData> dataSet;

    private static final class MyComparator implements Comparator<TaskData>, Serializable {
        private static final long serialVersionUID = 605434724079570979L;

        private MyComparator() {
        }

        /* synthetic */ MyComparator(a r1) {
            this();
        }

        /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(TaskData r6, TaskData r7) {
            if (r6.equals(r7) == false) goto L7;
            return 0;
        L7:
            if (r6.getOrder() <= r7.getOrder()) goto L11;
            return 1;
        L11:
            if (r6.getOrder() >= r7.getOrder()) goto L14;
            return -1;
        L14:
            int r1 = (int) (r6.getTime() - r7.getTime());
            if (r1 == 0) goto L17;
            return r1;
        L17:
            return r6.hashCode() - r7.hashCode();
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(TaskData r1, TaskData r2) {
            return compare2(r1, r2);
        }
    }

    static /* synthetic */ class a {
    }

    static {
        DATA_COMPARATOR = new MyComparator(null);
    }

    public TaskDataSet() {
        this.dataSet = new TreeSet(DATA_COMPARATOR);
    }

    public boolean add(TaskData r2) {
        return this.dataSet.add(r2);
    }

    public void addAll(Collection<TaskData> r2) {
        this.dataSet.addAll(r2);
    }

    public void clear() {
        this.dataSet.clear();
    }

    public TaskDataSet copy() {
        TaskDataSet r0 = new TaskDataSet();
        r0.dataSet.addAll(this.dataSet);
        return r0;
    }

    public TaskData getFirst() {
        if (this.dataSet.size() > 0) goto L7;
        return null;
    L7:
        return this.dataSet.iterator().next();
    }

    public TaskData getLast() {
        TaskData r1 = null;
        if (this.dataSet.size() <= 0) goto L8;
        Iterator<TaskData> r0 = this.dataSet.iterator();
    L6:
        if (r0.hasNext() == false) goto L8;
        r1 = r0.next();
    L8:
        return r1;
    }

    public TaskData getRandom() {
        TaskData r1 = null;
        if (this.dataSet.size() <= 0) goto L11;
        int r0 = new Random().nextInt(this.dataSet.size());
        Iterator<TaskData> r2 = this.dataSet.iterator();
    L6:
        if (r2.hasNext() == false) goto L11;
        r1 = r2.next();
        int r3 = r0 - 1;
        if (r0 <= 0) goto L11;
        r0 = r3;
    L11:
        return r1;
    }

    public boolean isEmpty() {
        return this.dataSet.isEmpty();
    }

    public Iterator<TaskData> iterator() {
        return this.dataSet.iterator();
    }

    public boolean remove(TaskData r4) {
        if (this.dataSet.size() <= 0) goto L14;
        Iterator<TaskData> r0 = this.dataSet.iterator();
    L6:
        if (r0.hasNext() == false) goto L15;
        if (r0.next().equals(r4) == false) goto L6;
        r0.remove();
        return true;
    L15:
        return false;
    L14:
        return false;
    }

    public TaskData removeFirst() {
        if (this.dataSet.size() <= 0) goto L5;
        Iterator<TaskData> r0 = this.dataSet.iterator();
        TaskData r1 = r0.next();
        r0.remove();
        return r1;
    L5:
        return null;
    }

    public TaskData removeLast() {
        TaskData r0 = getLast();
        if (r0 == null) goto L5;
        remove(r0);
    L5:
        return r0;
    }

    public boolean save(TaskData r2) {
        this.dataSet.remove(r2);
        return this.dataSet.add(r2);
    }

    public int size() {
        return this.dataSet.size();
    }

    public boolean update(TaskData r2) {
        remove(r2);
        return this.dataSet.add(r2);
    }
}
