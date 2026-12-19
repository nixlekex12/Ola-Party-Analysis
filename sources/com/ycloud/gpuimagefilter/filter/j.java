package com.ycloud.gpuimagefilter.filter;

import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class j extends com.ycloud.gpuimagefilter.utils.h implements h.d {
    HashMap<Integer, a> a;
    int b;

    public interface a {
        void clear();

        com.ycloud.gpuimagefilter.utils.n getFilterInfo();

        void onAdd(com.ycloud.gpuimagefilter.utils.n r1);

        void onFilterConfUpdate(Integer r1, Object r2, com.ycloud.gpuimagefilter.param.c r3);

        void onModify(com.ycloud.gpuimagefilter.utils.n r1);

        void onRemove(Integer r1);
    }

    public j(Looper r3, Integer r4) {
        this.b = -1;
        h.r().e(this, r3, r4.intValue());
        h.r().d(r4.intValue(), this);
        this.b = r4.intValue();
    }

    private Integer m(Integer r5) {
        Iterator<Map.Entry<Integer, a>> r0 = this.a.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L12;
        Map.Entry<Integer, a> r1 = r0.next();
        r1.getKey();
        a r2 = r1.getValue();
        if (r2.getFilterInfo() == null) goto L4;
        if (r2.getFilterInfo().c != r5.intValue()) goto L4;
        int r6 = r2.getFilterInfo().c;
    L11:
        return Integer.valueOf(r6);
    L12:
        r6 = -1;
        goto L11
    }

    @Override // com.ycloud.gpuimagefilter.filter.h.d
    public void a(ArrayList<com.ycloud.gpuimagefilter.utils.n> r2, long r3) {
        if (this.a != null) goto L5;
        return;
    L5:
        Iterator<com.ycloud.gpuimagefilter.utils.n> r4 = r2.iterator();
    L7:
        if (r4.hasNext() == false) goto L11;
        com.ycloud.gpuimagefilter.utils.n r5 = r4.next();
        if (this.a.get(Integer.valueOf(r5.a)) == null) goto L7;
        this.a.get(Integer.valueOf(r5.a)).onAdd(r5);
        goto L7
    }

    @Override // com.ycloud.gpuimagefilter.filter.h.d
    public void b(Integer r2, long r3) {
        if (this.a != null) goto L5;
        return;
    L5:
        Integer r4 = m(r2);
        if (r4.intValue() != (-1)) goto L8;
        return;
    L8:
        if (this.a.get(r4) == null) goto L12;
        this.a.get(r4).onRemove(r2);
        this.a.remove(r4);
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.h.d
    public void c(long r1) {
    }

    @Override // com.ycloud.gpuimagefilter.utils.h
    public void d(int r3, Integer r4, Object r5, com.ycloud.gpuimagefilter.param.c r6) {
        HashMap<Integer, a> r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get(Integer.valueOf(r3)) == null) goto L10;
        this.a.get(Integer.valueOf(r3)).onFilterConfUpdate(r4, r5, r6);
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.h.d
    public void e(ArrayList<Integer> r2, long r3) {
        if (this.a != null) goto L5;
        return;
    L5:
        Iterator<Integer> r4 = r2.iterator();
    L7:
        if (r4.hasNext() == false) goto L13;
        Integer r5 = m(r4.next());
        if (r5.intValue() == (-1)) goto L7;
        if (this.a.get(r5) == null) goto L7;
        this.a.get(r5).onRemove(r5);
        goto L7
    }

    @Override // com.ycloud.gpuimagefilter.filter.h.d
    public void f(long r1) {
    }

    public void g(Integer r2, a r3) {
        if (this.a != null) goto L5;
        this.a = new HashMap();
    L5:
        this.a.put(r2, r3);
    }

    public void h() {
        if (this.b == (-1)) goto L14;
        HashMap<Integer, a> r0 = this.a;
        if (r0 == null) goto L11;
        Iterator<a> r1 = r0.values().iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        r1.next().clear();
        goto L8
    L10:
        this.a.clear();
    L11:
        h.r().H(this, this.b);
        h.r().G(this.b);
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.h.d
    public void i(Integer r1, long r2) {
    }

    @Override // com.ycloud.gpuimagefilter.filter.h.d
    public void j(com.ycloud.gpuimagefilter.utils.n r1, long r2) {
        HashMap<Integer, a> r3 = this.a;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.get(Integer.valueOf(r1.a)) == null) goto L10;
        this.a.get(Integer.valueOf(r1.a)).onAdd(r1);
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.h.d
    public void k() {
    }

    @Override // com.ycloud.gpuimagefilter.filter.h.d
    public void l(ArrayList<com.ycloud.gpuimagefilter.utils.n> r1, long r2) {
    }

    @Override // com.ycloud.gpuimagefilter.filter.h.d
    public void n(com.ycloud.gpuimagefilter.utils.n r1, long r2, boolean r4) {
        HashMap<Integer, a> r3 = this.a;
        if (r3 != null) goto L6;
        return;
    L6:
        if (r3.get(Integer.valueOf(r1.a)) == null) goto L9;
        this.a.get(Integer.valueOf(r1.a)).onModify(r1);
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.h.d
    public void o(com.ycloud.gpuimagefilter.utils.n r1, long r2, com.ycloud.gpuimagefilter.utils.v r4) {
    }
}
