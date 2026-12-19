package com.bytedance.sdk.component.icD.pvs;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class NB extends IP {
    List<String> icD;
    List<String> pvs;

    public static final class pvs {
        private final List<String> icD;
        private final List<String> pvs;

        public pvs() {
            this.pvs = new ArrayList();
            this.icD = new ArrayList();
        }

        public pvs pvs(String r2, String r3) {
            this.pvs.add(r2);
            this.icD.add(r3);
            return this;
        }

        public NB pvs() {
            return new NB(this.pvs, this.icD);
        }
    }

    NB(List<String> r1, List<String> r2) {
        this.pvs = r1;
        this.icD = r2;
    }
}
