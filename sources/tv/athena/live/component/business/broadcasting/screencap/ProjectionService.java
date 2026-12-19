package tv.athena.live.component.business.broadcasting.screencap;

import android.app.Service;
import android.content.Intent;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Binder;
import android.os.IBinder;
import androidx.annotation.RequiresApi;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class ProjectionService extends Service {

    @NotNull
    private static final String c = "ProjectionService";
    public static final a d = null;
    private int a;
    private Intent b;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public final class b extends Binder {
        final /* synthetic */ ProjectionService a;

        public b(ProjectionService r1) {
            this.a = r1;
        }

        @NotNull
        public final ProjectionService a() {
            return this.a;
        }
    }

    static {
        d = new a(null);
        c = "ProjectionService";
    }

    public ProjectionService() {
    }

    private final void b(Intent r3) {
        int r0 = -1;
        if (r3 == null) goto L5;
        r0 = r3.getIntExtra("code", -1);
    L5:
        this.a = r0;
        if (r3 == null) goto L8;
        Intent r4 = (Intent) r3.getParcelableExtra(RemoteMessageConst.DATA);
    L9:
        this.b = r4;
        tv.athena.live.utils.a.f(c, "handleIntent " + this.a + ' ' + this.b);
        return;
    L8:
        r4 = null;
        goto L9
    }

    @RequiresApi
    @Nullable
    public final MediaProjection a(@Nullable MediaProjectionManager r5) {
        Intent r1 = this.b;     // Catch: Exception -> L9
        if (r1 == null) goto L14;
        if (r5 == null) goto L15;
        return r5.getMediaProjection(this.a, r1);
    L15:
        return null;
    L14:
        return null;
    L9:
        e = move-exception;
        tv.athena.live.utils.a.f(c, "getMediaProjection failed " + e);
        return null;
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(@Nullable Intent r3) {
        tv.athena.live.utils.a.f(c, "onBind");
        b(r3);
        tv.athena.live.component.business.broadcasting.screencap.b.b(this);
        return new b(this);
    }

    @Override // android.app.Service
    public void onCreate() {
        tv.athena.live.utils.a.f(c, "[onCreate]");
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        tv.athena.live.utils.a.f(c, "[onDestroy]");
        tv.athena.live.component.business.broadcasting.screencap.b.a(this);
    }

    @Override // android.app.Service
    public void onStart(@Nullable Intent r1, int r2) {
        super.onStart(r1, r2);
        tv.athena.live.utils.a.f(c, "[onStart]");
        tv.athena.live.component.business.broadcasting.screencap.b.b(this);
    }

    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent r3, int r4, int r5) {
        tv.athena.live.utils.a.f(c, "[onStartCommand]");
        b(r3);
        tv.athena.live.component.business.broadcasting.screencap.b.b(this);
        return super.onStartCommand(r3, r4, r5);
    }

    @Override // android.app.Service
    public boolean onUnbind(@Nullable Intent r3) {
        tv.athena.live.utils.a.f(c, "onUnbind");
        tv.athena.live.component.business.broadcasting.screencap.b.a(this);
        return super.onUnbind(r3);
    }
}
