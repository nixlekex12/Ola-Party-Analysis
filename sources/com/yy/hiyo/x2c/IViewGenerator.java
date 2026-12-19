package com.yy.hiyo.x2c;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes9.dex */
public interface IViewGenerator {
    View createView(Context r1, ViewGroup r2);

    boolean needAboveAPI21();
}
