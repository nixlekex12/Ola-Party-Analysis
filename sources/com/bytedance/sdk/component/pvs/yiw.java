package com.bytedance.sdk.component.pvs;

import com.bytedance.component.sdk.annotation.MainThread;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
class yiw implements OT.pvs {
    private final Map<String, Jd.icD> Jd;
    private final boolean Mxy;
    private final List<mnm> NB;
    private final com.bytedance.sdk.component.pvs.pvs Wyp;
    private final uc icD;
    private final so pvs;
    private final Set<Jd> sUS;
    private final boolean so;
    private final Map<String, icD> vG;
    private final Ju yiw;

    static final class pvs {
        String icD;
        boolean pvs;

        private pvs(boolean r1, String r2) {
            this.pvs = r1;
            this.icD = r2;
        }

        /* synthetic */ pvs(boolean r1, String r2, AnonymousClass1 r3) {
            this(r1, r2);
        }
    }

    yiw(Wyp r3, com.bytedance.sdk.component.pvs.pvs r4, rCZ r5) {
        this.vG = new HashMap();
        this.Jd = new HashMap();
        this.NB = new ArrayList();
        this.sUS = new HashSet();
        this.Wyp = r4;
        this.pvs = r3.Jd;
        uc r6 = new uc(r5, r3.kj, r3.Ju);
        this.icD = r6;
        r6.pvs(this);
        r6.pvs(r3.mnm);
        this.yiw = r3.Mxy;
        this.so = r3.so;
        this.Mxy = r3.bNS;
    }

    private ny icD(String r3, icD r4) {
        if (this.Mxy == false) goto L7;
        return ny.vG;
    L7:
        return this.icD.pvs(this.so, r3, r4);
    }

    static /* synthetic */ so icD(yiw r0) {
        return r0.pvs;
    }

    static /* synthetic */ com.bytedance.sdk.component.pvs.pvs pvs(yiw r0) {
        return r0.Wyp;
    }

    @MainThread
    private pvs pvs(final mnm r3, final Jd r4, sUS r5) throws Exception {
        this.sUS.add(r4);
        r4.pvs(pvs(r3.NB, r4), r5, new AnonymousClass1(this, r3, r4));
        boolean r6 = false;
        return new pvs(r6, ZhG.pvs(), null);
    }

    @MainThread
    private pvs pvs(mnm r2, NB r3, sUS r4) throws Exception {
        Object r5 = r3.pvs(pvs(r2.NB, r3), r4);
        String r6 = ZhG.pvs(this.pvs.pvs(r5));
        return new pvs(true, r6, null);
    }

    @MainThread
    private pvs pvs(final mnm r3, vG r4, ny r5) throws Exception {
        new zM(r3.Jd, r5, new AnonymousClass2(this, r3));
        boolean r6 = false;
        return new pvs(r6, ZhG.pvs(), null);
    }

    private Object pvs(String r3, icD r4) throws JSONException {
        return this.pvs.pvs(r3, pvs(r4)[0]);
    }

    private static Type[] pvs(Object r1) {
        Type r2 = r1.getClass().getGenericSuperclass();
        if (r2 == null) goto L7;
        return ((ParameterizedType) r2).getActualTypeArguments();
    L7:
        throw new IllegalStateException("Method is not parameterized?!");
    }

    static /* synthetic */ Set vG(yiw r0) {
        return r0.sUS;
    }

    @MainThread
    pvs pvs(mnm r6, sUS r7) throws Exception {
        icD r0 = this.vG.get(r6.Jd);
        AnonymousClass1 r2 = null;
        if (r0 != null) goto L28;
    L16:
        Jd.icD r1 = this.Jd.get(r6.Jd);     // Catch: rCZ.pvs -> L26
        if (r1 == null) goto L24;
        Jd r3 = r1.pvs();     // Catch: rCZ.pvs -> L26
        r3.pvs(r6.Jd);     // Catch: rCZ.pvs -> L26
        ny r4 = icD(r7.icD, r3);     // Catch: rCZ.pvs -> L26
        r7.Jd = r4;     // Catch: rCZ.pvs -> L26
        if (r4 == null) goto L22;
        r6.toString();     // Catch: rCZ.pvs -> L26
        return pvs(r6, r3, r7);
    L22:
        r6.toString();     // Catch: rCZ.pvs -> L26
        r3.Jd();     // Catch: rCZ.pvs -> L26
        throw new cR(-1);     // Catch: rCZ.pvs -> L26
    L24:
        r6.toString();
        return null;
    L28:
        ny r5 = icD(r7.icD, r0);     // Catch: rCZ.pvs -> L26
        r7.Jd = r5;     // Catch: rCZ.pvs -> L26
        if (r5 != null) goto L7;
        r6.toString();     // Catch: rCZ.pvs -> L26
        throw new cR(-1);     // Catch: rCZ.pvs -> L26
    L7:
        if ((r0 instanceof NB) == false) goto L11;
        r6.toString();     // Catch: rCZ.pvs -> L26
        return pvs(r6, (NB) r0, r7);
    L11:
        if ((r0 instanceof vG) == false) goto L16;
        r6.toString();     // Catch: rCZ.pvs -> L26
        return pvs(r6, (vG) r0, r5);
    L26:
        r6.toString();
        this.NB.add(r6);
        return new pvs(false, ZhG.pvs(), r2);
    }

    void pvs() {
        Iterator<Jd> r0 = this.sUS.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().NB();
        goto L4
    L6:
        this.sUS.clear();
        this.vG.clear();
        this.Jd.clear();
        this.icD.icD(this);
    }

    void pvs(String r2, Jd.icD r3) {
        this.Jd.put(r2, r3);
    }

    void pvs(String r2, NB<?, ?> r3) {
        r3.pvs(r2);
        this.vG.put(r2, r3);
    }
}
