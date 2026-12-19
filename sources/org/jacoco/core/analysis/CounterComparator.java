package org.jacoco.core.analysis;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes12.dex */
public class CounterComparator implements Comparator<ICounter>, Serializable {
    public static final CounterComparator COVEREDITEMS = null;
    public static final CounterComparator COVEREDRATIO = null;
    public static final CounterComparator MISSEDITEMS = null;
    public static final CounterComparator MISSEDRATIO = null;
    public static final CounterComparator TOTALITEMS = null;
    private static final long serialVersionUID = -3777463066252746748L;
    private final boolean reverse;
    private final ICounter.CounterValue value;

    static {
        TOTALITEMS = new CounterComparator(ICounter.CounterValue.TOTALCOUNT);
        COVEREDITEMS = new CounterComparator(ICounter.CounterValue.COVEREDCOUNT);
        MISSEDITEMS = new CounterComparator(ICounter.CounterValue.MISSEDCOUNT);
        COVEREDRATIO = new CounterComparator(ICounter.CounterValue.COVEREDRATIO);
        MISSEDRATIO = new CounterComparator(ICounter.CounterValue.MISSEDRATIO);
    }

    private CounterComparator(ICounter.CounterValue r2) {
        this(r2, false);
    }

    private CounterComparator(ICounter.CounterValue r1, boolean r2) {
        this.value = r1;
        this.reverse = r2;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(ICounter r1, ICounter r2) {
        return compare2(r1, r2);
    }

    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(ICounter r3, ICounter r4) {
        int r5 = Double.compare(r3.a(this.value), r4.a(this.value));
        if (this.reverse == true) goto L5;
        return r5;
    L5:
        return -r5;
    }

    public NodeComparator on(ICoverageNode.CounterEntity r2) {
        return new NodeComparator(this, r2);
    }

    public CounterComparator reverse() {
        return new CounterComparator(this.value, !this.reverse);
    }
}
