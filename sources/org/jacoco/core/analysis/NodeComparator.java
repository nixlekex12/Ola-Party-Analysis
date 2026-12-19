package org.jacoco.core.analysis;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class NodeComparator implements Comparator<ICoverageNode>, Serializable {
    private static final long serialVersionUID = 8550521643608826519L;
    private final Comparator<ICounter> counterComparator;
    private final ICoverageNode.CounterEntity entity;

    NodeComparator(Comparator<ICounter> r1, ICoverageNode.CounterEntity r2) {
        this.counterComparator = r1;
        this.entity = r2;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(ICoverageNode r1, ICoverageNode r2) {
        return compare2(r1, r2);
    }

    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(ICoverageNode r2, ICoverageNode r3) {
        ICounter r4 = r2.a(this.entity);
        ICounter r5 = r3.a(this.entity);
        return this.counterComparator.compare(r4, r5);
    }

    public NodeComparator second(final Comparator<ICoverageNode> r8) {
        final Comparator r2 = null;
        final ICoverageNode.CounterEntity r3 = null;
        return new AnonymousClass1(this, r2, r3, this, r8);
    }

    public <T extends ICoverageNode> List<T> sort(Collection<T> r2) {
        ArrayList r0 = new ArrayList(r2);
        Collections.sort(r0, this);
        return r0;
    }
}
