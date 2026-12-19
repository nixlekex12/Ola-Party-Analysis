package com.bykv.vk.openvk.component.video.api.pvs;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    private int icD;
    private File[] pvs;

    public pvs(File[] r1, int r2) {
        this.pvs = r1;
        this.icD = r2;
    }

    public int icD() {
        return this.icD;
    }

    public File[] pvs() {
        return this.pvs;
    }
}
