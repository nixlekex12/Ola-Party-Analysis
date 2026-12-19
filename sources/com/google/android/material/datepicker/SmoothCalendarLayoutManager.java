package com.google.android.material.datepicker;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;

/* JADX INFO: loaded from: classes3.dex */
class SmoothCalendarLayoutManager extends LinearLayoutManager {
    SmoothCalendarLayoutManager(Context r1, int r2, boolean r3) {
        super(r1, r2, r3);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public void smoothScrollToPosition(RecyclerView r1, RecyclerView.x r2, int r3) {
        final Context r4 = r1.getContext();
        p r5 = new AnonymousClass1(this, r4);
        r5.setTargetPosition(r3);
        startSmoothScroll(r5);
    }
}
