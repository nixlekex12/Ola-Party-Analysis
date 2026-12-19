package com.yy.appbase.abtest;

import com.yy.appbase.abtest.i;

/* JADX INFO: loaded from: classes5.dex */
public interface j<T extends i> {
    String getTestId();

    boolean isValid();

    boolean matchA();

    boolean matchB();

    boolean matchC();

    void setTest(T r1);
}
