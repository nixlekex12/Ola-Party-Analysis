package com.yy.hiyo.channel.module.recommend.videoguide;

import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.abtest.i;
import com.yy.appbase.recommend.bean.p;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.p9;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.m;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.module.recommend.base.bean.f1;
import com.yy.hiyo.channel.module.recommend.base.bean.y0;
import java.util.Calendar;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.room.api.rrec.ECategory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class GuideHandlerManager implements t, f {

    @NotNull
    public static final a l = null;

    @NotNull
    private final b a;

    @Nullable
    private e b;
    private boolean c;

    @NotNull
    private final j d;

    @NotNull
    private final j f;

    @Nullable
    private i g;
    private int h;
    private boolean i;

    @Nullable
    private y j;

    @NotNull
    private final Runnable k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a();
    }

    static {
        l = new a(null);
    }

    public GuideHandlerManager(@NotNull b r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        this.a = r5;
        this.d = k.b(GuideHandlerManager$videoGuidePresenter$2.INSTANCE);
        this.f = k.b(GuideHandlerManager$liveGuidePresenter$2.INSTANCE);
        this.g = com.yy.appbase.abtest.newab.d.R.getTest();
        this.h = 8;
        this.c = m.s(Calendar.getInstance(), d1.n("video_big_vh_key", 0));
        z.i().p(com.yy.appbase.notify.a.H, this);
        z.i().p(com.yy.appbase.notify.a.I, this);
        com.yy.appbase.unifyconfig.config.a r6 = UnifyConfig.INSTANCE.getConfigData(BssCode.RADIO_GUIDE_BLACK_DEVICES_CONFIG);
        boolean r1 = false;
        com.yy.base.logger.m.l("VideoGuideManager", "init isBlackDevice " + this.i + " isClickRadio " + this.c, new Object[0]);
        if ((r6 instanceof p9) == false) goto L14;
        p9 r7 = (p9) r6;
        if (Intrinsics.c(com.yy.appbase.abtest.newab.a.d, this.g) == false) goto L7;
    L10:
        boolean r0 = true;
    L12:
        if (r7.b(r0) == false) goto L14;
        r1 = true;
        goto L14
    L7:
        if (Intrinsics.c(com.yy.appbase.abtest.newab.a.g, this.g) == true) goto L10;
        r0 = false;
    L14:
        this.i = r1;
        this.k = new com.yy.hiyo.channel.module.recommend.videoguide.a(this);
    }

    public static /* synthetic */ void b(GuideHandlerManager r0) {
        c(r0);
    }

    private static final void c(GuideHandlerManager r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        y r0 = r5.j;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r3 = false;
    L8:
        if (r3 == false) goto L12;
        com.yy.hiyo.channel.module.recommend.videoguide.b r6 = r5.d();
        if (r6 == null) goto L22;
        r6.f();
        return;
    L22:
        return;
    L12:
        if (r0 != null) goto L14;
    L16:
        r1 = false;
    L17:
        if (r1 == false) goto L24;
        com.yy.hiyo.channel.module.recommend.videoguide.b r7 = r5.d();
        if (r7 == null) goto L25;
        r7.g();
        return;
    L25:
        return;
    L24:
        return;
    L14:
        if (r0.a != com.yy.appbase.notify.a.H) goto L16;
    L5:
        if (r0.a != com.yy.appbase.notify.a.I) goto L7;
        r3 = true;
        goto L8
    }

    private final com.yy.hiyo.channel.module.recommend.videoguide.b d() {
        if (Intrinsics.c(com.yy.appbase.abtest.newab.a.f, this.g) == true) goto L16;
        if (Intrinsics.c(com.yy.appbase.abtest.newab.a.h, this.g) == true) goto L16;
        if (Intrinsics.c(com.yy.appbase.abtest.newab.a.d, this.g) == true) goto L12;
        if (Intrinsics.c(com.yy.appbase.abtest.newab.a.g, this.g) == true) goto L12;
        return null;
    L12:
        if (this.i == false) goto L21;
        return null;
    L21:
        return g();
    L16:
        if (this.i == false) goto L19;
        return null;
    L19:
        return e();
    }

    private final d e() {
        return (d) this.f.getValue();
    }

    private final g g() {
        return (g) this.d.getValue();
    }

    @Override // com.yy.hiyo.channel.module.recommend.videoguide.f
    public boolean a(@NotNull f1 r4, @NotNull p r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r5, "tab");
        if (this.c == false) goto L5;
    L47:
        return false;
    L5:
        if (Intrinsics.c(com.yy.appbase.abtest.newab.a.g, this.g) == true) goto L47;
        if (Intrinsics.c(com.yy.appbase.abtest.newab.a.h, this.g) == true) goto L47;
        List<com.yy.appbase.recommend.bean.c> r0 = r4.a();
        if (r0 != null) goto L12;
    L15:
        boolean r1 = true;
    L16:
        if (r1 == true) goto L47;
        com.yy.appbase.recommend.bean.c r6 = r4.a().get(0);
        if ((r6 instanceof y0) == false) goto L47;
        int r7 = r5.d();
        if (r7 != ECategory.ERadio.getValue()) goto L23;
    L21:
        boolean r2 = true;
    L26:
        if (r2 == false) goto L29;
    L27:
        boolean r3 = true;
    L32:
        if (r3 == false) goto L35;
    L33:
        boolean r8 = true;
    L38:
        if (r8 == false) goto L41;
    L39:
        boolean r9 = true;
    L44:
        if (r9 == false) goto L47;
        ((y0) r6).k(true);
        return true;
    L41:
        if (r7 == ECategory.EGlobalChannel.getValue()) goto L39;
        r9 = false;
        goto L44
    L35:
        if (r7 == ECategory.EGlobalChannel.getValue()) goto L33;
        r8 = false;
        goto L38
    L29:
        if (r7 == ECategory.EShowGlobalLive.getValue()) goto L27;
        r3 = false;
        goto L32
    L23:
        if (r7 == ECategory.EShowRrecTag.getValue()) goto L21;
        r2 = false;
        goto L26
    L12:
        if (r0.isEmpty() == true) goto L15;
        r1 = false;
        goto L16
    }

    @Nullable
    public final e f(@NotNull com.yy.hiyo.channel.module.recommend.v2.base.a r4) {
        Intrinsics.checkNotNullParameter(r4, "tabPageCallback");
        if (this.b != null) goto L6;
        this.b = new e(d(), this.g, r4);
    L6:
        return this.b;
    }

    public final void h(@NotNull com.yy.appbase.recommend.bean.c r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        if (this.c == true) goto L5;
        d1.x("video_big_vh_key", System.currentTimeMillis());
        this.c = true;
    L5:
        com.yy.hiyo.channel.module.recommend.videoguide.b r0 = d();
        if (r0 == null) goto L9;
        r0.e(r4);
        return;
    }

    public final void i(@Nullable RecyclerView r2, int r3) {
        if (r2 == null) goto L7;
        e r0 = this.b;
        if (r0 == null) goto L8;
        r0.onScrollStateChanged(r2, r3);
        return;
    L8:
        return;
    }

    public final void j(int r2) {
        this.h = r2;
        com.yy.hiyo.channel.module.recommend.videoguide.b r0 = d();
        if (r0 == null) goto L6;
        r0.d(r2);
        return;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r4) {
        this.j = r4;
        boolean r0 = false;
        if (r4 != null) goto L5;
    L7:
        if (r0 == false) goto L9;
        this.a.a();
    L9:
        if (r4 != null) goto L11;
        return;
    L11:
        if (this.h != 0) goto L16;
        u.Z(this.k);
        u.X(this.k, 1000);
        return;
    L16:
        return;
    L5:
        if (r4.a != com.yy.appbase.notify.a.H) goto L7;
        r0 = true;
        goto L7
    }
}
