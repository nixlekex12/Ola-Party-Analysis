package com.bytedance.sdk.openadsdk.core.video.vG;

import com.bykv.vk.openvk.component.video.pvs.Jd.Jd;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class vG extends Jd {
    private final pvs Jd;
    private int icD;
    private final List<icD> pvs;
    private int vG;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.vG.vG$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public interface icD extends com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs {
        void pvs(int r1, int r2);
    }

    private class pvs implements com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs {
        final /* synthetic */ vG pvs;

        private pvs(vG r1) {
            this.pvs = r1;
        }

        /* synthetic */ pvs(vG r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs
        public void Jd(com.bykv.vk.openvk.component.video.api.pvs r3) {
            Iterator r0 = vG.Jd(this.pvs).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((icD) r0.next()).Jd(r3);
            goto L4
        }

        @Override // com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs
        public void NB(com.bykv.vk.openvk.component.video.api.pvs r3) {
            Iterator r0 = vG.Jd(this.pvs).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((icD) r0.next()).NB(r3);
            goto L4
        }

        @Override // com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs
        public void icD(com.bykv.vk.openvk.component.video.api.pvs r3) {
            Iterator r0 = vG.Jd(this.pvs).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((icD) r0.next()).icD(r3);
            goto L4
        }

        @Override // com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs
        public void icD(com.bykv.vk.openvk.component.video.api.pvs r3, int r4) {
            Iterator r0 = vG.Jd(this.pvs).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((icD) r0.next()).icD(r3, r4);
            goto L4
        }

        @Override // com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs
        public void pvs(com.bykv.vk.openvk.component.video.api.pvs r4) {
            vG.pvs(this.pvs);
            if (vG.icD(this.pvs) > vG.vG(this.pvs)) goto L10;
            Iterator r5 = vG.Jd(this.pvs).iterator();
        L6:
            if (r5.hasNext() == false) goto L8;
            ((icD) r5.next()).pvs(vG.icD(this.pvs), vG.vG(this.pvs));
            goto L6
        L8:
            this.pvs.Mxy();
            return;
        L10:
            Iterator r0 = vG.Jd(this.pvs).iterator();
        L12:
            if (r0.hasNext() == false) goto L14;
            ((icD) r0.next()).pvs(r4);
            goto L12
        }

        @Override // com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs
        public void pvs(com.bykv.vk.openvk.component.video.api.pvs r3, int r4) {
            Iterator r0 = vG.Jd(this.pvs).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((icD) r0.next()).pvs(r3, r4);
            goto L4
        }

        @Override // com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs
        public void pvs(com.bykv.vk.openvk.component.video.api.pvs r3, int r4, int r5) {
            Iterator r0 = vG.Jd(this.pvs).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((icD) r0.next()).pvs(r3, r4, r5);
            goto L4
        }

        @Override // com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs
        public void pvs(com.bykv.vk.openvk.component.video.api.pvs r3, int r4, int r5, int r6) {
            Iterator r0 = vG.Jd(this.pvs).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((icD) r0.next()).pvs(r3, r4, r5, r6);
            goto L4
        }

        @Override // com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs
        public void pvs(com.bykv.vk.openvk.component.video.api.pvs r3, long r4) {
            Iterator r0 = vG.Jd(this.pvs).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((icD) r0.next()).pvs(r3, r4);
            goto L4
        }

        @Override // com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs
        public void pvs(com.bykv.vk.openvk.component.video.api.pvs r9, long r10, long r12) {
            Iterator r0 = vG.Jd(this.pvs).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((icD) r0.next()).pvs(r9, r10, r12);
            goto L4
        }

        @Override // com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs
        public void pvs(com.bykv.vk.openvk.component.video.api.pvs r3, com.bykv.vk.openvk.component.video.api.vG.pvs r4) {
            Iterator r0 = vG.Jd(this.pvs).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((icD) r0.next()).pvs(r3, r4);
            goto L4
        }

        @Override // com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs
        public void pvs(com.bykv.vk.openvk.component.video.api.pvs r3, boolean r4) {
            Iterator r0 = vG.Jd(this.pvs).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((icD) r0.next()).pvs(r3, r4);
            goto L4
        }

        @Override // com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs
        public void vG(com.bykv.vk.openvk.component.video.api.pvs r3) {
            Iterator r0 = vG.Jd(this.pvs).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((icD) r0.next()).vG(r3);
            goto L4
        }
    }

    public vG() {
        this.pvs = Collections.synchronizedList(new ArrayList());
        this.icD = 1;
        this.vG = 1;
        pvs r0 = new pvs(this, null);
        this.Jd = r0;
        super.pvs(r0);
        pvs(500);
    }

    static /* synthetic */ List Jd(vG r0) {
        return r0.pvs;
    }

    static /* synthetic */ int icD(vG r0) {
        return r0.vG;
    }

    static /* synthetic */ int pvs(vG r2) {
        int r0 = r2.vG;
        r2.vG = r0 + 1;
        return r0;
    }

    static /* synthetic */ int vG(vG r0) {
        return r0.icD;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.Jd
    public long mnm() {
        return super.mnm() * ((long) this.icD);
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.Jd
    public void pvs(com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs r2) {
        if ((r2 instanceof icD) == true) goto L5;
        super.pvs(r2);
        return;
    L5:
        if (this.pvs.contains(r2) == false) goto L7;
        return;
    L7:
        this.pvs.add((icD) r2);
    }

    public int uc() {
        return this.vG;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.Jd
    public long vA() {
        return super.vA() + (((long) (this.vG - 1)) * super.mnm());
    }

    public void vG(int r2) {
        this.icD = Math.max(1, r2);
    }
}
