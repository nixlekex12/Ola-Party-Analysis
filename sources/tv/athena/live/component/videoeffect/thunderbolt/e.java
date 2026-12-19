package tv.athena.live.component.videoeffect.thunderbolt;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.u;
import com.thunder.livesdk.ThunderEngine;
import java.io.File;
import kotlin.Unit;
import kotlinx.coroutines.g0;
import tv.athena.live.utils.w;
import tv.athena.live.vsprotocol.ATHFaceDetectionResult;
import tv.athena.util.g;
import tv.athena.util.taskexecutor.CoroutinesTask;

/* JADX INFO: loaded from: classes12.dex */
public class e {
    private Context a;
    private tv.athena.live.component.videoeffect.render.b b;
    private tv.athena.live.component.videoeffect.thunderbolt.face.c c;

    public e(Context r2, tv.athena.live.component.videoeffect.render.b r3) {
        Context r4 = r2.getApplicationContext();
        this.a = r4;
        this.b = r3;
        this.c = new tv.athena.live.component.videoeffect.thunderbolt.face.c(r4);
        if (r3.g() == null) goto L6;
        h(r3.g());
        return;
    L6:
        if (TextUtils.isEmpty(this.b.h()) == true) goto L10;
        g();
        return;
    }

    public static /* synthetic */ File[] a(e r0, String r1, g0 r2) {
        return r0.i(r1, r2);
    }

    public static /* synthetic */ Unit b(e r0, String r1, File[] r2) {
        return r0.j(r1, r2);
    }

    public static /* synthetic */ boolean c(File r0, String r1) {
        return k(r0, r1);
    }

    private static void d(File r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.exists() == false) goto L24;
        File[] r0 = r5.listFiles();
        if (r0 == null) goto L17;
        int r1 = r0.length;
        int r2 = 0;
    L9:
        if (r2 >= r1) goto L17;
        File r3 = r0[r2];
        if (r3.isDirectory() == false) goto L14;
        d(r3);
    L16:
        r2 = r2 + 1;
        goto L9
    L14:
        if (r3.exists() == false) goto L16;
        r3.delete();
    L17:
        r5.delete();
        return;
    }

    private void g() {
        final String r0 = g.c.getCacheDir().getPath() + "/venusFaceData_" + this.b.i();
        new CoroutinesTask(new b(this, r0)).j(CoroutinesTask.h).g(CoroutinesTask.g).f(new c(this, r0)).i(1000);
    }

    private void h(String[] r7) {
        int r0 = r7.length;
        int r1 = 0;
    L4:
        if (r1 >= r0) goto L6;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("FaceDetectionConsumer", "->" + r7[r1]);
        r1 = r1 + 1;
        goto L4
    L6:
        this.c.q(r7);
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("FaceDetectionConsumer", "setFaceModelSize: " + r7.length + ", FaceDetection.init()");
        this.c.j();
    }

    private /* synthetic */ File[] i(String r5, g0 r6) {
        if (tv.athena.live.component.videoeffect.thunderbolt.beauty.e.c(r5) == false) goto L20;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("FaceDetectionConsumer", "faceModeData {" + r5 + "} is exist, ignore copy");
    L16:
        return new File(r5).listFiles(new d());
    L20:
        d(new File(r5));     // Catch: Exception -> L17
        String r2 = this.b.h();     // Catch: Exception -> L17
        tv.athena.live.utils.c.a(this.a, r2, r5);     // Catch: Exception -> L17
        String r7 = r5 + "/" + r2.substring(r2.lastIndexOf("/") + 1);     // Catch: Exception -> L17
        if (new File(r7).exists() == true) goto L11;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.a("FaceDetectionConsumer", "FaceMode zip not exist: " + r7);     // Catch: Exception -> L17
        return null;
    L11:
        if (w.b(r7, r5) == true) goto L14;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.a("FaceDetectionConsumer", "FaceMode unzip failed: " + r7);     // Catch: Exception -> L17
        return null;
    L14:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("FaceDetectionConsumer", "faceModeData copy end\n" + tv.athena.live.component.videoeffect.thunderbolt.beauty.e.d(r5));     // Catch: Exception -> L17
    L17:
        e = move-exception;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("FaceDetectionConsumer", "faceModeData copy error\n" + Log.getStackTraceString(e));
        return null;
    }

    private /* synthetic */ Unit j(String r7, File[] r8) {
        if (this.c == null) goto L14;
        if (r8 == null) goto L14;
        if (r8.length <= 0) goto L14;
        if (r8.length != 7) goto L13;
        int r3 = 0;
        String[] r9 = {r7 + "/model0.vnmodel", r7 + "/model1.vnmodel", r7 + "/model2.vnmodel", r7 + "/model3.vnmodel", r7 + "/model4.vnmodel", r7 + "/model5.vnmodel", r7 + "/model6.vnmodel"};
    L10:
        if (r3 >= 7) goto L12;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("FaceDetectionConsumer", "->" + r9[r3]);
        r3 = r3 + 1;
        goto L10
    L12:
        this.c.q(r9);
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("FaceDetectionConsumer", "setFaceModelSize: 7, FaceDetection.init()");
        this.c.j();
        return null;
    L13:
        String r10 = "Face model count < 7, Ignore initVenus";
    L15:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("FaceDetectionConsumer", r10);
        return null;
    L14:
        r10 = "Face model copy failed, Ignore initVenus";
        goto L15
    }

    private static /* synthetic */ boolean k(File r0, String r1) {
        if (r1 != null) goto L4;
    L6:
        return false;
    L4:
        if (r1.endsWith(".vnmodel") == false) goto L6;
        return true;
    }

    public void e() {
        if (this.c == null) goto L6;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("FaceDetectionConsumer", "FaceDetection release");
        o();
        this.c.f();
        this.c = null;
        return;
    }

    public tv.athena.live.component.videoeffect.thunderbolt.face.a f() {
        return this.c;
    }

    public void l(u<ATHFaceDetectionResult> r2) {
        tv.athena.live.component.videoeffect.thunderbolt.face.c r0 = this.c;
        if (r0 == null) goto L6;
        r0.l(r2);
        return;
    }

    public void m(u<ATHFaceDetectionResult> r2) {
        tv.athena.live.component.videoeffect.thunderbolt.face.c r0 = this.c;
        if (r0 == null) goto L6;
        r0.o(r2);
        return;
    }

    public void n() {
        if (this.c == null) goto L8;
        ThunderEngine r0 = tv.athena.live.basesdk.thunderblotwrapper.e.h.e();
        if (r0 == null) goto L7;
        r0.registerVideoCaptureFrameObserver(this.c);
    L7:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("FaceDetectionConsumer", "*** FaceDetection.start() ***");
        return;
    L8:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.d("FaceDetectionConsumer", "Ignore start, mFaceDetection is released");
    }

    public void o() {
        if (this.c == null) goto L9;
        ThunderEngine r0 = tv.athena.live.basesdk.thunderblotwrapper.e.h.e();
        if (r0 == null) goto L7;
        r0.registerVideoCaptureFrameObserver(null);
    L7:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("FaceDetectionConsumer", "*** FaceDetection.stop() ***");
        return;
    }
}
