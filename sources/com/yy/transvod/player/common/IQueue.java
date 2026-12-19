package com.yy.transvod.player.common;

import java.util.Collection;
import java.util.Queue;

/* JADX INFO: loaded from: classes10.dex */
public interface IQueue<E> extends Queue<E> {
    boolean addAll(Collection<? extends E> r1);

    int getElementCount();

    boolean remove(Object r1);
}
