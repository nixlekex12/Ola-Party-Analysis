package com.ycloud.adapteriath;

import android.os.Handler;
import androidx.lifecycle.u;
import com.orangefilter.OrangeFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import tv.athena.live.vsprotocol.ATHFaceDetectionResult;

/* JADX INFO: loaded from: classes4.dex */
public class d implements com.ycloud.facedetection.c {
    private Handler a;
    private List<u<ATHFaceDetectionResult>> b;
    private ATHFaceDetectionResult c;
    private b d;

    static /* synthetic */ class a {
    }

    private static class b implements Runnable {
        private List<u<ATHFaceDetectionResult>> a;
        private ATHFaceDetectionResult b;

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        public void a(List<u<ATHFaceDetectionResult>> r3, ATHFaceDetectionResult r4) {
            this.a = new ArrayList(r3);
            ATHFaceDetectionResult r5 = new ATHFaceDetectionResult();
            this.b = r5;
            r5.e(r4.b());
            if (r4.a() == null) goto L5;
            this.b.d(new ArrayList(r4.a()));
        L5:
            this.b.f(r4.c());
        }

        @Override // java.lang.Runnable
        public void run() {
            List<u<ATHFaceDetectionResult>> r0 = this.a;
            if (r0 == null) goto L11;
            ATHFaceDetectionResult r1 = this.b;
            if (r1 == null) goto L13;
            Iterator<u<ATHFaceDetectionResult>> r2 = r0.iterator();
        L9:
            if (r2.hasNext() == false) goto L14;
            r2.next().onChanged(r1);
            goto L9
        L14:
            return;
        L13:
            return;
        }
    }

    public d(Handler r2) {
        this.b = new ArrayList();
        this.a = r2;
        ATHFaceDetectionResult r3 = new ATHFaceDetectionResult();
        this.c = r3;
        r3.d(new ArrayList());
    }

    private void c(com.ycloud.facedetection.model.a r5, ATHFaceDetectionResult r6) {
        ATHFaceDetectionResult.FaceType r0 = ATHFaceDetectionResult.FaceType.NONE;
        int r1 = r5.d;
        if (r1 != 1) goto L6;
        r0 = ATHFaceDetectionResult.FaceType.SINGLE;
    L8:
        r6.e(r0);
        OrangeFilter.OF_FrameData r2 = r5.a;
        if (r2 == null) goto L11;
        r6.f(r2.imageData);
    L11:
        ArrayList<ATHFaceDetectionResult.a> r7 = r6.a();
        if (r7 != null) goto L14;
        return;
    L14:
        r7.clear();
        if (r5.d > 0) goto L17;
        return;
    L17:
        int r3 = 0;
    L19:
        if (r3 >= r5.d) goto L24;
        OrangeFilter.OF_FaceFrameData r4 = r5.a.faceFrameDataArr[r3];
        ATHFaceDetectionResult.FaceDetection r8 = ATHFaceDetectionResult.FaceDetection.NONE;
        if (r4.isMouthOpen == false) goto L23;
        r8 = ATHFaceDetectionResult.FaceDetection.OPEN_MOUTH;
    L23:
        r7.add(new ATHFaceDetectionResult.a(r8, r5.c[r3]));
        r3 = r3 + 1;
        goto L19
    L24:
        return;
    L6:
        if (r1 < 2) goto L8;
        r0 = ATHFaceDetectionResult.FaceType.MULTI;
        goto L8
    }

    @Override // com.ycloud.facedetection.c
    public void a(com.ycloud.facedetection.model.a r3) {
        com.ycloud.toolbox.log.c.i("ATHFaceDetectionResultObserversWrapper", "onFacePointInfo face count:" + r3.d);
        if (this.b.isEmpty() == true) goto L8;
        c(r3, this.c);
        if (this.d != null) goto L7;
        this.d = new b(null);
    L7:
        this.d.a(this.b, this.c);
        this.a.post(this.d);
        return;
    L8:
        com.ycloud.toolbox.log.c.u("ATHFaceDetectionResultObserversWrapper", "onFacePointInfo, no observers.");
    }

    public void b(u<ATHFaceDetectionResult> r2) {
        this.b.add(r2);
    }

    public void d() {
        this.b.clear();
        b r0 = this.d;
        if (r0 == null) goto L5;
        this.a.removeCallbacks(r0);
    L5:
        this.d = null;
    }

    public boolean e() {
        return this.b.isEmpty();
    }

    public void f(u<ATHFaceDetectionResult> r2) {
        this.b.remove(r2);
    }
}
