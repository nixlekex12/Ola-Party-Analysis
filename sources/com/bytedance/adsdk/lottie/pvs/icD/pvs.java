package com.bytedance.adsdk.lottie.pvs.icD;

import android.view.animation.Interpolator;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class pvs<K, A> {
    private boolean Jd;
    private final vG<K> NB;
    protected float icD;
    final List<InterfaceC0194pvs> pvs;
    private A sUS;
    private float so;
    protected com.bytedance.adsdk.lottie.yiw.icD<A> vG;
    private float yiw;

    /* JADX INFO: renamed from: com.bytedance.adsdk.lottie.pvs.icD.pvs$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class Jd<T> implements vG<T> {
        private float Jd;
        private com.bytedance.adsdk.lottie.yiw.pvs<T> icD;
        private final List<? extends com.bytedance.adsdk.lottie.yiw.pvs<T>> pvs;
        private com.bytedance.adsdk.lottie.yiw.pvs<T> vG;

        Jd(List<? extends com.bytedance.adsdk.lottie.yiw.pvs<T>> r2) {
            this.Jd = -1.0f;
            this.pvs = r2;
            this.icD = vG(0.0f);
        }

        private com.bytedance.adsdk.lottie.yiw.pvs<T> vG(float r4) {
            List<? extends com.bytedance.adsdk.lottie.yiw.pvs<T>> r0 = this.pvs;
            com.bytedance.adsdk.lottie.yiw.pvs<T> r1 = r0.get(r0.size() - 1);
            if (r4 < r1.vG()) goto L5;
            return r1;
        L5:
            int r2 = this.pvs.size() - 2;
        L6:
            if (r2 <= 0) goto L14;
            com.bytedance.adsdk.lottie.yiw.pvs<T> r3 = this.pvs.get(r2);
            if (this.icD == r3) goto L12;
            if (r3.pvs(r4) == false) goto L12;
            return r3;
        L12:
            r2 = r2 - 1;
            goto L6
        L14:
            return this.pvs.get(0);
        }

        @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.vG
        public float Jd() {
            List<? extends com.bytedance.adsdk.lottie.yiw.pvs<T>> r0 = this.pvs;
            return r0.get(r0.size() - 1).Jd();
        }

        @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.vG
        public com.bytedance.adsdk.lottie.yiw.pvs<T> icD() {
            return this.icD;
        }

        @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.vG
        public boolean icD(float r3) {
            com.bytedance.adsdk.lottie.yiw.pvs<T> r0 = this.vG;
            com.bytedance.adsdk.lottie.yiw.pvs<T> r1 = this.icD;
            if (r0 == r1) goto L5;
        L8:
            this.vG = r1;
            this.Jd = r3;
            return false;
        L5:
            if (this.Jd != r3) goto L8;
            return true;
        }

        @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.vG
        public boolean pvs() {
            return false;
        }

        @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.vG
        public boolean pvs(float r3) {
            if (this.icD.pvs(r3) == true) goto L5;
            this.icD = vG(r3);
            return true;
        L5:
            if (this.icD.NB() == true) goto L7;
            return true;
        L7:
            return false;
        }

        @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.vG
        public float vG() {
            return this.pvs.get(0).vG();
        }
    }

    private static final class NB<T> implements vG<T> {
        private float icD;
        private final com.bytedance.adsdk.lottie.yiw.pvs<T> pvs;

        NB(List<? extends com.bytedance.adsdk.lottie.yiw.pvs<T>> r2) {
            this.icD = -1.0f;
            this.pvs = r2.get(0);
        }

        @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.vG
        public float Jd() {
            return this.pvs.Jd();
        }

        @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.vG
        public com.bytedance.adsdk.lottie.yiw.pvs<T> icD() {
            return this.pvs;
        }

        @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.vG
        public boolean icD(float r2) {
            if (this.icD != r2) goto L6;
            return true;
        L6:
            this.icD = r2;
            return false;
        }

        @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.vG
        public boolean pvs() {
            return false;
        }

        @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.vG
        public boolean pvs(float r1) {
            if (this.pvs.NB() == true) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.vG
        public float vG() {
            return this.pvs.vG();
        }
    }

    private static final class icD<T> implements vG<T> {
        private icD() {
        }

        /* synthetic */ icD(AnonymousClass1 r1) {
            this();
        }

        @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.vG
        public float Jd() {
            return 1.0f;
        }

        @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.vG
        public com.bytedance.adsdk.lottie.yiw.pvs<T> icD() {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.vG
        public boolean icD(float r2) {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.vG
        public boolean pvs() {
            return true;
        }

        @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.vG
        public boolean pvs(float r1) {
            return false;
        }

        @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.vG
        public float vG() {
            return 0.0f;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.lottie.pvs.icD.pvs$pvs, reason: collision with other inner class name */
    public interface InterfaceC0194pvs {
        void pvs();
    }

    private interface vG<T> {
        @FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT)
        float Jd();

        com.bytedance.adsdk.lottie.yiw.pvs<T> icD();

        boolean icD(float r1);

        boolean pvs();

        boolean pvs(float r1);

        @FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT)
        float vG();
    }

    pvs(List<? extends com.bytedance.adsdk.lottie.yiw.pvs<K>> r3) {
        this.pvs = new ArrayList(1);
        this.Jd = false;
        this.icD = 0.0f;
        this.sUS = null;
        this.yiw = -1.0f;
        this.so = -1.0f;
        this.NB = pvs(r3);
    }

    @FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT)
    private float Mxy() {
        if (this.yiw != (-1.0f)) goto L6;
        this.yiw = this.NB.vG();
    L6:
        return this.yiw;
    }

    private static <T> vG<T> pvs(List<? extends com.bytedance.adsdk.lottie.yiw.pvs<T>> r2) {
        if (r2.isEmpty() == false) goto L7;
        return new icD(null);
    L7:
        if (r2.size() != 1) goto L11;
        return new NB(r2);
    L11:
        return new Jd(r2);
    }

    float Jd() {
        if (this.Jd == false) goto L5;
        return 0.0f;
    L5:
        com.bytedance.adsdk.lottie.yiw.pvs<K> r0 = vG();
        if (r0.NB() == false) goto L9;
        return 0.0f;
    L9:
        return (this.icD - r0.vG()) / (r0.Jd() - r0.vG());
    }

    protected float NB() {
        com.bytedance.adsdk.lottie.yiw.pvs<K> r0 = vG();
        if (r0 != null) goto L5;
        return 0.0f;
    L5:
        if (r0.NB() == false) goto L8;
        return 0.0f;
    L8:
        return r0.vG.getInterpolation(Jd());
    }

    public void icD() {
        int r0 = 0;
    L4:
        if (r0 >= this.pvs.size()) goto L6;
        this.pvs.get(r0).pvs();
        r0 = r0 + 1;
        goto L4
    }

    abstract A pvs(com.bytedance.adsdk.lottie.yiw.pvs<K> r1, float r2);

    protected A pvs(com.bytedance.adsdk.lottie.yiw.pvs<K> r1, float r2, float r3, float r4) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void pvs() {
        this.Jd = true;
    }

    public void pvs(@FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT) float r2) {
        if (this.NB.pvs() == false) goto L6;
        return;
    L6:
        if (r2 >= Mxy()) goto L9;
        r2 = Mxy();
    L12:
        if (r2 != this.icD) goto L14;
        return;
    L14:
        this.icD = r2;
        if (this.NB.pvs(r2) == false) goto L18;
        icD();
        return;
    L18:
        return;
    L9:
        if (r2 <= sUS()) goto L12;
        r2 = sUS();
        goto L12
    }

    public void pvs(InterfaceC0194pvs r2) {
        this.pvs.add(r2);
    }

    @FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT)
    float sUS() {
        if (this.so != (-1.0f)) goto L6;
        this.so = this.NB.Jd();
    L6:
        return this.so;
    }

    public float so() {
        return this.icD;
    }

    protected com.bytedance.adsdk.lottie.yiw.pvs<K> vG() {
        com.bytedance.adsdk.lottie.NB.pvs("BaseKeyframeAnimation#getCurrentKeyframe");
        com.bytedance.adsdk.lottie.yiw.pvs<K> r1 = this.NB.icD();
        com.bytedance.adsdk.lottie.NB.icD("BaseKeyframeAnimation#getCurrentKeyframe");
        return r1;
    }

    public A yiw() {
        float r0 = Jd();
        if (this.vG == null) goto L5;
    L8:
        com.bytedance.adsdk.lottie.yiw.pvs<K> r1 = vG();
        Interpolator r2 = r1.Jd;
        if (r2 != null) goto L11;
    L13:
        A r3 = pvs(r1, NB());
    L14:
        this.sUS = r3;
        return r3;
    L11:
        if (r1.NB == null) goto L13;
        r3 = pvs(r1, r0, r2.getInterpolation(r0), r1.NB.getInterpolation(r0));
        goto L14
    L5:
        if (this.NB.icD(r0) == false) goto L8;
        return this.sUS;
    }
}
