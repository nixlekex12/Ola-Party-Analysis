package com.yy.appbase.permission.checker;

import android.media.AudioRecord;
import android.os.Build;
import com.yy.appbase.unifyconfig.config.jc;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class m implements k {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final String b = null;

    @NotNull
    private static final b c = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    private static final class b implements k, com.yy.framework.core.t {
        private boolean a;
        private boolean b;

        public b() {
            if (com.yy.base.taskexecutor.u.O() == false) goto L5;
            z.i().p(com.yy.framework.core.e.e, this);
            return;
        L5:
            com.yy.base.taskexecutor.u.W(new o(this));
        }

        public static /* synthetic */ void b(AudioRecord r0) {
            h(r0);
        }

        public static /* synthetic */ void c(b r0) {
            d(r0);
        }

        private static final void d(b r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            z.i().p(com.yy.framework.core.e.e, r2);
        }

        private final void g(final AudioRecord r2) {
            com.yy.base.taskexecutor.u.q(new n(r2));
        }

        private static final void h(AudioRecord r3) {
            com.yy.base.logger.m.l(m.b(), "stop", new Object[0]);
            if (r3 == null) goto L19;
        L8:
            e = move-exception;
            com.yy.base.logger.m.e(m.b(), e);
        L17:
            r3.release();     // Catch: Exception -> L12
            return;
        L12:
            e = move-exception;
            com.yy.base.logger.m.e(m.b(), e);
            return;
        L5:
            if (r3.getState() != 1) goto L17;
            r3.stop();     // Catch: Exception -> L8
            goto L17
        }

        @Override // com.yy.appbase.permission.checker.k
        public synchronized boolean a() throws Throwable {
            monitor-enter(this);
        L20:
            th = move-exception;
            throw th;
        L4:
            if (this.a == false) goto L8;
            boolean r0 = this.b;     // Catch: Throwable -> L20
            monitor-exit(this);
            return r0;
        L8:
            com.yy.base.logger.m.l(m.b(), "开始判断是否有录音权限！", new Object[0]);     // Catch: Throwable -> L20
            if (jc.b.b() == false) goto L12;
            boolean r1 = e();     // Catch: Throwable -> L20
        L11:
            this.b = r1;     // Catch: Throwable -> L20
            this.a = true;     // Catch: Throwable -> L20
            String r2 = m.b();     // Catch: Throwable -> L20
            StringBuilder r3 = new StringBuilder();     // Catch: Throwable -> L20
            if (this.b == false) goto L16;
            String r4 = "有";
        L17:
            r3.append(r4);     // Catch: Throwable -> L20
            r3.append("录音权限！");     // Catch: Throwable -> L20
            com.yy.base.logger.m.l(r2, r3.toString(), new Object[0]);     // Catch: Throwable -> L20
            boolean r5 = this.b;     // Catch: Throwable -> L20
            monitor-exit(this);
            return r5;
        L16:
            r4 = "没有";
            goto L17
        L12:
            r1 = f();     // Catch: Throwable -> L20
            goto L11
        }

        public final boolean e() {
            com.yy.base.logger.m.l(m.b(), "checkRecordAudioPermission！", new Object[0]);
            if (com.yy.base.g.b.getPackageManager().checkPermission("android.permission.RECORD_AUDIO", com.yy.base.g.b.getPackageName()) != 0) goto L6;
            return true;
        L6:
            return false;
        }

        public final boolean f() {
            com.yy.base.logger.m.l(m.b(), "checkRecordAudioPermissionLessThanM！", new Object[0]);
            int r0 = AudioRecord.getMinBufferSize(44100, 16, 2);
            short[] r2 = new short[r0];
            AudioRecord r4 = null;
            AudioRecord r11 = new AudioRecord(0, 44100, 16, 2, r0 * 100);     // Catch: Exception -> L20
            r11.startRecording();     // Catch: Exception -> L19
            if (r11.getRecordingState() != 1) goto L30;
            com.yy.base.logger.m.l(m.b(), "录音机state stop", new Object[0]);
            return true;
        L30:
            int r1 = r11.read(r2, 0, r0);     // Catch: Exception -> L11
        L13:
            g(r11);
            if (r1 > 0) goto L17;
            com.yy.base.logger.m.l(m.b(), "录音的结果为空", new Object[0]);
            return false;
        L17:
            com.yy.base.logger.m.l(m.b(), "录音机可以用", new Object[0]);
            return true;
        L11:
            e = move-exception;
            com.yy.base.logger.m.e(m.b(), e);
            r1 = 0;
        L19:
            r4 = r11;
        L21:
            g(r4);
            if (Intrinsics.c("MI 3", Build.MODEL) == false) goto L24;
            return true;
        L24:
            com.yy.base.logger.m.l(m.b(), "无法进入录音初始状态", new Object[0]);
            return false;
        }

        @Override // com.yy.framework.core.t
        public void notify(@Nullable y r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            if (r3.a == com.yy.framework.core.e.e) goto L7;
            return;
        L7:
            if (this.b == false) goto L9;
            return;
        L9:
            if ((r3.b instanceof Boolean) == false) goto L14;
            this.a = false;
            return;
        }
    }

    static {
        a = new a(null);
        b = "RecordAudioTest";
        c = new b();
    }

    public m() {
    }

    public static final /* synthetic */ String b() {
        return b;
    }

    @Override // com.yy.appbase.permission.checker.k
    public boolean a() throws Throwable {
        return c.a();
    }
}
