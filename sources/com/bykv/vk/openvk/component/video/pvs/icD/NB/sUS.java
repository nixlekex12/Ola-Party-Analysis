package com.bykv.vk.openvk.component.video.pvs.icD.NB;

import com.bykv.vk.openvk.component.video.pvs.icD.Mxy;
import com.bytedance.sdk.component.icD.pvs.bNS;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class sUS extends pvs {
    private bNS vG;

    public sUS(bNS r6, NB r7) {
        this.vG = r6;
        this.pvs = new ArrayList();
        if (r6 == null) goto L10;
        com.bytedance.sdk.component.icD.pvs.sUS r8 = r6.yiw();
        if (r8 == null) goto L10;
        int r0 = 0;
    L8:
        if (r0 >= r8.pvs()) goto L10;
        this.pvs.add(new Mxy.icD(r8.pvs(r0), r8.icD(r0)));
        r0 = r0 + 1;
    L10:
        this.icD = r7;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.icD.NB.pvs
    public InputStream Jd() {
        return this.vG.sUS().vG();
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.icD.NB.pvs
    public String NB() {
        bNS r0 = this.vG;
        if (r0 != null) goto L5;
        return "http/1.1";
    L5:
        if (r0.so() != null) goto L7;
        return "http/1.1";
    L7:
        return this.vG.so().toString();
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.icD.NB.pvs
    public boolean icD() {
        if (this.vG.vG() >= 200) goto L5;
        return false;
    L5:
        if (this.vG.vG() >= 300) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.icD.NB.pvs
    public int pvs() {
        return this.vG.vG();
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.icD.NB.pvs
    public String pvs(String r2, String r3) {
        if (pvs(r2) != null) goto L5;
        return r3;
    L5:
        return pvs(r2).icD;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.icD.NB.pvs
    public String sUS() {
        return pvs(this.vG.vG());
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.icD.NB.pvs
    public List<Mxy.icD> vG() {
        return this.pvs;
    }
}
