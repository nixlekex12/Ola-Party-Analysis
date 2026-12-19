package tv.athena.live.component.business.broadcasting.screencap;

import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.IBinder;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
@TargetApi(21)
public final class c implements ServiceConnection {
    private MediaProjectionManager a;
    private b<e> b;
    private a c;

    @NotNull
    private final String d;
    private MediaProjection f;

    @NotNull
    private FragmentActivity g;

    @Metadata
    public interface a {
        void a(@Nullable MediaProjection r1);
    }

    @FunctionalInterface
    @Metadata
    public interface b<V> {
        @Nullable
        V get();
    }

    /* JADX INFO: renamed from: tv.athena.live.component.business.broadcasting.screencap.c$c, reason: collision with other inner class name */
    @Metadata
    public static final class C2859c implements b<e> {
        private e a;
        final /* synthetic */ c b;
        final /* synthetic */ FragmentManager c;

        C2859c(c r1, FragmentManager r2) {
            this.b = r1;
            this.c = r2;
        }

        @Nullable
        public synchronized e a() {
            monitor-enter(this);
        L9:
            th = move-exception;
            throw th;
        L4:
            if (this.a != null) goto L6;
            this.a = c.a(this.b, this.c);     // Catch: Throwable -> L9
        L6:
            e r0 = this.a;     // Catch: Throwable -> L9
            monitor-exit(this);
            return r0;
        }

        @Override // tv.athena.live.component.business.broadcasting.screencap.c.b
        public /* bridge */ /* synthetic */ e get() {
            return a();
        }
    }

    @Metadata
    static final class d implements tv.athena.live.component.business.broadcasting.screencap.d {
        final /* synthetic */ c a;

        d(c r1) {
            this.a = r1;
        }

        @Override // tv.athena.live.component.business.broadcasting.screencap.d
        public final void onResult(int r4, Intent r5) {
            Intent r0 = new Intent(this.a.c(), ProjectionService.class);
            r0.putExtra("code", r4);
            r0.putExtra(RemoteMessageConst.DATA, r5);
            this.a.c().bindService(r0, this.a, 1);
        }
    }

    public c(@NotNull FragmentActivity r2, @NotNull a r3) {
        Intrinsics.g(r2, "attchHost");
        Intrinsics.g(r3, "callback");
        this.g = r2;
        this.c = r3;
        this.d = "MediaProjectionDelegate";
        Object r4 = r2.getSystemService("media_projection");
        if ((r4 instanceof MediaProjectionManager) == true) goto L5;
        r4 = null;
    L5:
        this.a = (MediaProjectionManager) r4;
        FragmentManager r5 = this.g.getSupportFragmentManager();
        Intrinsics.d(r5, "attchHost.supportFragmentManager");
        this.b = d(r5);
    }

    public static final /* synthetic */ e a(c r0, FragmentManager r1) {
        return r0.f(r1);
    }

    private final e b(FragmentManager r2) {
        return (e) r2.findFragmentByTag(this.d);
    }

    private final b<e> d(FragmentManager r2) {
        return new C2859c(this, r2);
    }

    private final e f(FragmentManager r3) {
        e r0 = b(r3);
        if (r0 != null) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L9;
        e r2 = new e();
        r3.beginTransaction().e(r2, this.d).k();
        return r2;
    L9:
        return r0;
    L5:
        r1 = false;
        goto L6
    }

    private final boolean g() {
        MediaProjectionManager r0 = this.a;
        boolean r1 = false;
        if (r0 == null) goto L10;
        if (r0 != null) goto L8;
        Intrinsics.r();
    L8:
        if (this.g.getPackageManager().resolveActivity(r0.createScreenCaptureIntent(), 65536) == null) goto L10;
        r1 = true;
    L10:
        tv.athena.live.utils.a.f(this.d, "[hasRecordScreenFeature] " + r1);
        return r1;
    }

    @NotNull
    public final FragmentActivity c() {
        return this.g;
    }

    @Nullable
    public final MediaProjection e() {
        return this.f;
    }

    public final void h(@NotNull Function1<? super Integer, Unit> r3) {
        Intrinsics.g(r3, "callback");
        if (g() == false) goto L8;
        e r0 = this.b.get();
        if (r0 == null) goto L7;
        r0.a(this.a, new d(this));
        return;
    L7:
        Unit r4 = r3.invoke(2);
        return;
    L8:
        r3.invoke(2);
    }

    public final void i() {
        tv.athena.live.utils.a.f(this.d, "stopProjection " + this.f);
        MediaProjection r0 = this.f;     // Catch: Exception -> L8
        if (r0 == null) goto L6;
        r0.stop();     // Catch: Exception -> L8
    L6:
        this.f = null;     // Catch: Exception -> L8
        this.g.unbindService(this);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        tv.athena.live.utils.a.d(this.d, "stopProjection", e);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(@Nullable ComponentName r4, @Nullable IBinder r5) {
        tv.athena.live.utils.a.f(this.d, "onServiceConnected " + r4 + ' ' + r5 + ' ' + this.c);
        if (r5 == null) goto L10;
        MediaProjection r6 = ((ProjectionService.b) r5).a().a(this.a);
        this.f = r6;
        a r0 = this.c;
        if (r0 == null) goto L7;
        r0.a(r6);
        Unit r7 = Unit.a;
    L8:
        if (r7 == null) goto L10;
        return;
    L7:
        r7 = null;
    L10:
        a r8 = this.c;
        if (r8 == null) goto L14;
        r8.a(null);
        Unit r9 = Unit.a;
        return;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(@Nullable ComponentName r4) {
        tv.athena.live.utils.a.f(this.d, "onServiceDisconnected " + r4);
    }
}
