package com.bytedance.sdk.component.NB.vG;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.NB.Ju;
import com.bytedance.sdk.component.NB.Wyp;
import com.bytedance.sdk.component.NB.bNS;
import com.bytedance.sdk.component.NB.zM;
import com.bytedance.sdk.openadsdk.ats.ATS;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@ATS(single = true, value = {"img_service"})
public class icD implements bNS {
    private volatile sUS pvs;

    private icD() {
    }

    private void icD(Context r3, Ju r4) {
        if (this.pvs == null) goto L5;
        Log.w("ImageLoader", "already init!");
    L5:
        if (r4 != null) goto L7;
        r4 = NB.pvs(r3);
    L7:
        this.pvs = new sUS(r3, r4);
    }

    public static bNS pvs(Context r1, Ju r2) {
        icD r0 = new icD();
        r0.icD(r1, r2);
        return r0;
    }

    @Override // com.bytedance.sdk.component.NB.bNS
    public Wyp pvs(String r3) {
        return new vG.icD(this.pvs).vG(r3);
    }

    @Override // com.bytedance.sdk.component.NB.bNS
    public InputStream pvs(String r3, String r4) {
        if (this.pvs != null) goto L5;
    L27:
        return null;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L7;
    L10:
        Collection<zM> r5 = this.pvs.icD();
        if (r5 == null) goto L19;
        Iterator<zM> r6 = r5.iterator();
    L14:
        if (r6.hasNext() == false) goto L19;
        byte[] r0 = r6.next().pvs(r4);
        if (r0 == null) goto L14;
        return new ByteArrayInputStream(r0);
    L19:
        Collection<com.bytedance.sdk.component.NB.vG> r7 = this.pvs.vG();
        if (r7 == null) goto L27;
        Iterator<com.bytedance.sdk.component.NB.vG> r8 = r7.iterator();
    L23:
        if (r8.hasNext() == false) goto L27;
        InputStream r1 = r8.next().pvs(r4);
        if (r1 == null) goto L23;
        return r1;
    L7:
        if (TextUtils.isEmpty(r3) == false) goto L9;
        return null;
    L9:
        r4 = com.bytedance.sdk.component.NB.vG.vG.vG.pvs(r3);
        goto L10
    }

    @Override // com.bytedance.sdk.component.NB.bNS
    public boolean pvs(String r3, String r4, String r5) {
        if (this.pvs != null) goto L5;
    L17:
        return false;
    L5:
        if (TextUtils.isEmpty(r5) == false) goto L8;
        return false;
    L8:
        if (TextUtils.isEmpty(r4) == true) goto L10;
    L13:
        com.bytedance.sdk.component.NB.vG r6 = this.pvs.pvs(r5);
        if (r6 == null) goto L17;
        return r6.icD(r4);
    L10:
        if (TextUtils.isEmpty(r3) == false) goto L12;
        return false;
    L12:
        r4 = com.bytedance.sdk.component.NB.vG.vG.vG.pvs(r3);
        goto L13
    }
}
