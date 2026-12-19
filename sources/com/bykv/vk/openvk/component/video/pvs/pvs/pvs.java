package com.bykv.vk.openvk.component.video.pvs.pvs;

import android.content.Context;
import android.media.MediaDataSource;
import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.api.vG.vG;
import com.bykv.vk.openvk.component.video.pvs.pvs.pvs.icD;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class pvs extends MediaDataSource {
    public static final ConcurrentHashMap<String, pvs> pvs = null;
    private final Context Jd;
    private final vG NB;
    private final com.bykv.vk.openvk.component.video.pvs.pvs.pvs.vG icD;
    private long vG;

    static {
        pvs = new ConcurrentHashMap();
    }

    public pvs(Context r3, vG r4) {
        this.vG = -2147483648L;
        this.Jd = r3;
        this.NB = r4;
        this.icD = new icD(r3, r4);
    }

    public static pvs pvs(Context r1, vG r2) {
        pvs r0 = new pvs(r1, r2);
        pvs.put(r2.IP(), r0);
        return r0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.NB.Ju();
        com.bykv.vk.openvk.component.video.pvs.pvs.pvs.vG r0 = this.icD;
        if (r0 == null) goto L5;
        r0.icD();
    L5:
        pvs.remove(this.NB.IP());
    }

    public long getSize() throws IOException {
        if (this.vG != (-2147483648L)) goto L13;
        if (this.Jd != null) goto L7;
        return -1;
    L7:
        if (TextUtils.isEmpty(this.NB.Ju()) == true) goto L14;
        this.vG = this.icD.vG();
        goto L13
    L14:
        return -1;
    L13:
        return this.vG;
    }

    public vG pvs() {
        return this.NB;
    }

    public int readAt(long r7, byte[] r9, int r10, int r11) throws IOException {
        int r8 = this.icD.pvs(r7, r9, r10, r11);
        int r12 = r9.length;
        Objects.toString(Thread.currentThread());
        return r8;
    }
}
