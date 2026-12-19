package com.ycloud.gpuimagefilter.filter;

import com.ycloud.ymrmodel.YYMediaSample;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public class p0 extends c {
    private static final Integer d = null;
    private Map<String, List<Integer>> a;
    private List<Integer> b;
    private com.ycloud.gpuimagefilter.utils.l<Integer, c> c;

    static {
        d = 0;
    }

    public p0(com.ycloud.gpuimagefilter.utils.l<Integer, c> r2) {
        this.a = new HashMap();
        this.b = new ArrayList();
        this.c = r2;
    }

    private boolean s(long r4, long r6, float r8) {
        if (r4 != (-1)) goto L7;
        if (r6 != (-1)) goto L7;
        return true;
    L7:
        if (r8 >= r4) goto L9;
        return false;
    L9:
        if (r8 > r6) goto L15;
        return true;
    L15:
        return false;
    }

    public void p(int r4) {
        c r0 = (c) this.c.n(Integer.valueOf(r4), d);
        if (r0 != null) goto L5;
    L16:
        com.ycloud.toolbox.log.c.l("VideoFilterSelector", "addFilterID is null");
        return;
    L5:
        if (r0.getFilterInfo() == null) goto L16;
        if (r0.getFilterInfo().b.equals("-1") == false) goto L12;
        List<Integer> r1 = this.b;
    L10:
        r1.add(Integer.valueOf(r4));
        return;
    L12:
        if (this.a.containsKey(r0.getFilterInfo().b) == false) goto L14;
        r1 = this.a.get(r0.getFilterInfo().b);
        goto L10
    L14:
        ArrayList r2 = new ArrayList();
        r2.add(Integer.valueOf(r4));
        this.a.put(r0.getFilterInfo().b, r2);
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r4, Object r5) {
        r4.mApplyFilterIDs = new ArrayList(r(r4.mTimestampMs, this.b));
        Iterator<List<Integer>> r6 = this.a.values().iterator();
    L4:
        if (r6.hasNext() == false) goto L8;
        List<Integer> r0 = r6.next();
        int r1 = q(r4.mTimestampMs, r0);
        if (r1 == (-1)) goto L4;
        r4.mApplyFilterIDs.add(Integer.valueOf(r1));
        goto L4
    L8:
        deliverToDownStream(r4);
        return true;
    }

    public int q(long r11, List<Integer> r13) {
        int r0 = r13.size() - 1;
    L3:
        if (r0 < 0) goto L23;
        int r1 = r13.get(r0).intValue();
        c r2 = (c) this.c.n(Integer.valueOf(r1), d);
        if (r2 == null) goto L22;
        com.ycloud.gpuimagefilter.utils.n r3 = r2.getFilterInfo();
        if (r3 == null) goto L22;
        TreeMap<Integer, com.ycloud.gpuimagefilter.param.c> r4 = r3.i;
        if (r4 == null) goto L22;
        if (r4.isEmpty() == true) goto L22;
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r5 = r3.i.entrySet().iterator();
    L16:
        if (r5.hasNext() == false) goto L22;
        com.ycloud.gpuimagefilter.param.c r6 = r5.next().getValue();
        long r7 = r6.mStartPtsMs;
        long r8 = r6.mEndPtsMs;
        if (r6.mVisible == false) goto L16;
        if (s(r7, r8, r11) == false) goto L16;
        return r1;
    L22:
        r0 = r0 - 1;
        goto L3
    L23:
        return -1;
    }

    public List<Integer> r(long r12, List<Integer> r14) {
        ArrayList r0 = new ArrayList();
        int r1 = r14.size() - 1;
    L3:
        if (r1 < 0) goto L23;
        int r2 = r14.get(r1).intValue();
        c r3 = (c) this.c.n(Integer.valueOf(r2), d);
        if (r3 == null) goto L22;
        com.ycloud.gpuimagefilter.utils.n r4 = r3.getFilterInfo();
        if (r4 == null) goto L22;
        TreeMap<Integer, com.ycloud.gpuimagefilter.param.c> r5 = r4.i;
        if (r5 == null) goto L22;
        if (r5.isEmpty() == true) goto L22;
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r6 = r4.i.entrySet().iterator();
    L16:
        if (r6.hasNext() == false) goto L22;
        com.ycloud.gpuimagefilter.param.c r7 = r6.next().getValue();
        long r8 = r7.mStartPtsMs;
        long r9 = r7.mEndPtsMs;
        if (r7.mVisible == false) goto L16;
        if (s(r8, r9, r12) == false) goto L16;
        r0.add(Integer.valueOf(r2));
    L22:
        r1 = r1 - 1;
        goto L3
    L23:
        return r0;
    }

    public void t(int r4) {
        c r0 = (c) this.c.n(Integer.valueOf(r4), d);
        if (r0 != null) goto L5;
    L14:
        com.ycloud.toolbox.log.c.l("VideoFilterSelector", "removeFilterID is null");
        return;
    L5:
        if (r0.getFilterInfo() == null) goto L14;
        if (this.a.containsKey(r0.getFilterInfo().b) == false) goto L11;
        this.a.get(r0.getFilterInfo().b).remove(Integer.valueOf(r4));
    L11:
        if (this.b.contains(Integer.valueOf(r4)) == false) goto L16;
        this.b.remove(Integer.valueOf(r4));
        return;
    }
}
