package com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces;

import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public final class SerializableWrapper<T> implements Serializable {
    private final T data;

    public SerializableWrapper(T r1) {
        this.data = r1;
    }

    public final T getData() {
        return this.data;
    }
}
