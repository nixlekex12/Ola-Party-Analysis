package com.yy.transvod.player.common;

import java.util.Comparator;
import java.util.concurrent.PriorityBlockingQueue;

/* JADX INFO: loaded from: classes10.dex */
public class PriorityBlockingQueueX<E> extends PriorityBlockingQueue<E> implements IQueue<E> {
    public PriorityBlockingQueueX(Comparator<E> r2) {
        super(11, r2);
    }

    @Override // com.yy.transvod.player.common.IQueue
    public int getElementCount() {
        return size();
    }
}
