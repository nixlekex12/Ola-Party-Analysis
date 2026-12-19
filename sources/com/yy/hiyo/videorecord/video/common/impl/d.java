package com.yy.hiyo.videorecord.video.common.impl;

import android.util.SparseIntArray;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes9.dex */
public class d implements com.yy.hiyo.videorecord.video.common.c {
    private Queue<com.yy.hiyo.videorecord.video.common.a> a;
    private SparseIntArray b;

    static /* synthetic */ class a {
    }

    private static class b {
        private static final d a = null;

        static {
            a = new d(null);
        }

        static /* synthetic */ d a() {
            return a;
        }
    }

    static {
    }

    private d() {
        this.a = new LinkedList();
        this.b = new SparseIntArray();
        com.yy.hiyo.videorecord.utils.d.b();
    }

    /* synthetic */ d(a r1) {
        this();
    }

    public static d a() {
        return b.a();
    }
}
