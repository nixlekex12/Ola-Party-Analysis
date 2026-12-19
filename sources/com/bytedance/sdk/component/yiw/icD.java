package com.bytedance.sdk.component.yiw;

import com.bytedance.sdk.component.icD.pvs.Wyp;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class icD {
    final String Jd;
    private final boolean Mxy;
    final long NB;
    private byte[] Wyp;
    final String icD;
    final int pvs;
    final long sUS;
    private File so;
    final Map<String, String> vG;
    Wyp yiw;

    public icD(boolean r1, int r2, String r3, Map<String, String> r4, String r5, long r6, long r8) {
        this.Mxy = r1;
        this.pvs = r2;
        this.icD = r3;
        this.vG = r4;
        this.Jd = r5;
        this.NB = r6;
        this.sUS = r8;
    }

    public String Jd() {
        return this.Jd;
    }

    public File NB() {
        return this.so;
    }

    public String icD() {
        return this.icD;
    }

    public int pvs() {
        return this.pvs;
    }

    public void pvs(Wyp r1) {
        this.yiw = r1;
    }

    public void pvs(File r1) {
        this.so = r1;
    }

    public void pvs(byte[] r1) {
        this.Wyp = r1;
    }

    public boolean sUS() {
        return this.Mxy;
    }

    public Wyp so() {
        return this.yiw;
    }

    public Map<String, String> vG() {
        return this.vG;
    }

    public long yiw() {
        return this.NB - this.sUS;
    }
}
