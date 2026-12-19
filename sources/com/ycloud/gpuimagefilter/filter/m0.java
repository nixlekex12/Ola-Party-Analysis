package com.ycloud.gpuimagefilter.filter;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.ycloud.svplayer.TimeRange;
import com.ycloud.ymrmodel.YYMediaSample;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class m0 extends c {
    public ArrayList<String> a;
    protected String b;
    protected int c;
    private Handler d;
    protected LinkedHashMap<String, TimeRange> f;
    protected Handler g;
    protected boolean h;

    class a implements Handler.Callback {
        final /* synthetic */ m0 a;

        a(m0 r1) {
            this.a = r1;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r2) {
            return this.a.s(r2);
        }
    }

    public m0() {
        this.c = -1;
    }

    private void v() {
        if (r() != null) goto L5;
        return;
    L5:
        if (this.a.isEmpty() == false) goto L7;
        return;
    L7:
        if (this.h == false) goto L12;
        Bundle r0 = new Bundle();
        q(r0);
        r().sendMessage(r().obtainMessage(1, r0));
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    @TargetApi(16)
    public void destroy() {
        com.ycloud.toolbox.gles.utils.d.a("destroy start");
        super.destroy();
        com.ycloud.toolbox.gles.utils.d.a("destroy end");
        Handler r0 = this.g;
        if (r0 == null) goto L5;
        r0.removeCallbacksAndMessages(null);
        this.g = null;
    L5:
        Handler r1 = this.d;
        if (r1 == null) goto L8;
        r1.removeCallbacksAndMessages(null);
        this.d = null;
    L8:
        this.c = -1;
        this.a.clear();
        this.a = null;
        LinkedHashMap<String, TimeRange> r2 = this.f;
        if (r2 == null) goto L12;
        r2.clear();
        this.f = null;
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void init(Context r1, int r2, int r3, boolean r4, int r5) {
        super.init(r1, r2, r3, r4, r5);
    }

    protected void p() {
        if (r() != null) goto L5;
    L6:
        com.ycloud.toolbox.log.c.l("SwitchSource", "SourceCompositorFilter processMediaSample mSourceHandler " + r() + " mCurVideoIndex " + this.c + " mCurVideoPath " + this.b);
        updateParams();
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r0 = this.mFilterInfo.i.entrySet().iterator();
    L8:
        if (r0.hasNext() == false) goto L18;
        com.ycloud.gpuimagefilter.param.s r1 = (com.ycloud.gpuimagefilter.param.s) r0.next().getValue();
        if (this.h == true) goto L8;
        LinkedHashMap<String, TimeRange> r2 = r1.g;
        if (r2 == null) goto L8;
        if (this.f != null) goto L8;
        t(r2);
        this.h = true;
        return;
    L18:
        if (this.g == null) goto L20;
        return;
    L20:
        if (r() == null) goto L32;
        this.g = new Handler(new a(this));
        r().sendMessage(r().obtainMessage(2, this.g));
        return;
    L32:
        return;
    L5:
        if (this.h == true) goto L18;
        goto L6
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r2, Object r3) {
        p();
        if (this.a != null) goto L5;
    L9:
        deliverToDownStream(r2);
        return true;
    L5:
        if (r() == null) goto L9;
        deliverToDownStream(r2);
        return true;
    }

    protected void q(Bundle r3) {
        r3.putStringArrayList("VIDEO_PATHS", this.a);
    }

    public Handler r() {
        return this.d;
    }

    protected boolean s(Message r2) {
        int r0 = r2.what;
        if (r0 != 0) goto L6;
        LinkedHashMap<String, TimeRange> r3 = (LinkedHashMap) r2.obj;
        t(r3);
        r3.clear();
        return false;
    L6:
        if (r0 != 3) goto L11;
        this.h = true;
        v();
        return false;
    L11:
        return false;
    }

    protected void t(LinkedHashMap<String, TimeRange> r1) {
        this.f = com.ycloud.gpuimagefilter.utils.b.j(r1);
        updateParams();
    }

    protected void u(com.ycloud.gpuimagefilter.param.s r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        this.mOPType = r4.mOPType;
        if (r4.b() == null) goto L8;
        this.d = r4.b();
        r4.e(null);
    L8:
        if (r4.a() == null) goto L10;
        this.b = r4.a();
    L10:
        ArrayList<String> r5 = r4.a;
        if (r5 == null) goto L14;
        this.a = r5;
    L14:
        if (this.a == null) goto L24;
        String r6 = this.b;
        if (r6 == null) goto L28;
        String r7 = r6.substring(r6.lastIndexOf("/"));
        int r0 = 0;
        Iterator<String> r1 = this.a.iterator();
    L19:
        if (r1.hasNext() == false) goto L29;
        if (r1.next().endsWith(r7) == false) goto L23;
        this.c = r0;
    L23:
        r0 = r0 + 1;
        goto L19
    L29:
        return;
    L28:
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    protected void updateParams() {
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r0 = this.mFilterInfo.i.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        u((com.ycloud.gpuimagefilter.param.s) r0.next().getValue());
        goto L4
    }
}
