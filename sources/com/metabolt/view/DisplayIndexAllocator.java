package com.metabolt.view;

import com.metabolt.log.MetaBoltLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
public final class DisplayIndexAllocator {
    private static DisplayIndexAllocator mInstance;
    private final ArrayList<Float> mDisplayIndexInUseList;
    private final Queue<Integer> mDisplayIndexRecycleList;
    private final List<OnDisplayUpdatedNotify> mOnDisplayChangedNotifyList;

    public interface OnDisplayUpdatedNotify {
        void onDisplayChangeUpdated(int r1, int r2);
    }

    static {
    }

    private DisplayIndexAllocator() {
        this.mDisplayIndexInUseList = new ArrayList(12);
        this.mOnDisplayChangedNotifyList = new ArrayList(12);
        this.mDisplayIndexRecycleList = new LinkedList();
        int r0 = 1;
    L4:
        if (r0 > 6) goto L6;
        this.mDisplayIndexRecycleList.offer(Integer.valueOf(r0));
        r0 = r0 + 1;
        goto L4
    }

    public static DisplayIndexAllocator instance() {
        if (mInstance != null) goto L6;
        mInstance = new DisplayIndexAllocator();
    L6:
        return mInstance;
    }

    protected void addControlIndex() {
        ArrayList<Float> r0 = this.mDisplayIndexInUseList;
        Float r1 = Float.valueOf(7.0f);
        if (r0.contains(r1) == true) goto L6;
        this.mDisplayIndexInUseList.add(r1);
        return;
    }

    public void addOnDisplayUpdatedNotify(OnDisplayUpdatedNotify r2) {
        this.mOnDisplayChangedNotifyList.add(r2);
    }

    public synchronized int allocate() {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.mDisplayIndexRecycleList.isEmpty() == true) goto L8;
        Integer r0 = this.mDisplayIndexRecycleList.poll();     // Catch: Throwable -> L15
        if (r0 == null) goto L8;
        int r1 = r0.intValue();     // Catch: Throwable -> L15
    L9:
        MetaBoltLog.debug("DisplayIndexAllocator", "allocate index:" + r1);     // Catch: Throwable -> L15
        if (r1 != (-1)) goto L12;
        MetaBoltLog.error("DisplayIndexAllocator", "have no display index to use, findNextIndex -1");     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);
        return r1;
    L12:
        this.mDisplayIndexInUseList.add(Float.valueOf(r1));     // Catch: Throwable -> L15
    L8:
        r1 = -1;
        goto L9
    }

    public synchronized void notifyDisplayUpdated(int r5) {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.mDisplayIndexInUseList.size() != 0) goto L7;
        monitor-exit(this);
        return;
    L7:
        Float r0 = (Float) Collections.max(this.mDisplayIndexInUseList);     // Catch: Throwable -> L14
        Iterator<OnDisplayUpdatedNotify> r1 = this.mOnDisplayChangedNotifyList.iterator();     // Catch: Throwable -> L14
    L9:
        if (r1.hasNext() == false) goto L12;
        r1.next().onDisplayChangeUpdated(r5, r0.intValue());     // Catch: Throwable -> L14
        goto L9
    L12:
        monitor-exit(this);
    }

    public synchronized void recycle(int r4) {
        monitor-enter(this);
        MetaBoltLog.debug("DisplayIndexAllocator", "recycle index:" + r4);     // Catch: Throwable -> L8
        if (r4 <= 0) goto L6;
        this.mDisplayIndexRecycleList.offer(Integer.valueOf(r4));     // Catch: Throwable -> L8
        this.mDisplayIndexInUseList.remove(Float.valueOf(r4));     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    protected void removeControlIndex() {
        ArrayList<Float> r0 = this.mDisplayIndexInUseList;
        Float r1 = Float.valueOf(7.0f);
        if (r0.contains(r1) == false) goto L6;
        this.mDisplayIndexInUseList.remove(r1);
        return;
    }

    public void removeOnDisplayUpdatedNotify(OnDisplayUpdatedNotify r2) {
        this.mOnDisplayChangedNotifyList.remove(r2);
    }
}
