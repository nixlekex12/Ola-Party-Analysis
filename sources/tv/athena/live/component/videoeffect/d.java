package tv.athena.live.component.videoeffect;

import android.text.TextUtils;
import androidx.lifecycle.u;
import java.io.File;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.annotation.ServiceRegister;
import tv.athena.live.basesdk.config.BaseDataConfig;
import tv.athena.live.vsprotocol.ATHFaceDetectionResult;
import tv.athena.live.vsprotocol.e;
import tv.athena.util.g;

/* JADX INFO: loaded from: classes12.dex */
@ServiceRegister(serviceInterface = IVideoEffectService.class)
@Metadata
public final class d implements IVideoEffectService {

    @Nullable
    private static c b;
    private static boolean c;
    private static int d;
    public static final a e = null;
    private tv.athena.live.vsprotocol.b a;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final tv.athena.live.component.videoeffect.render.b a() {
            tv.athena.live.component.videoeffect.render.b r0 = new tv.athena.live.component.videoeffect.render.b.a().c("facemodel/facemodel.zip").d("v1.1").e(true).f(false).g(PerformanceLevel.Level_1).a();
            Intrinsics.d(r0, "VideoEffectConfig.Builde…\n                .build()");
            return r0;
        }
    }

    @Metadata
    public static final class b implements e {
        final /* synthetic */ String a;
        final /* synthetic */ tv.athena.live.component.videoeffect.a b;

        b(String r1, tv.athena.live.component.videoeffect.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // tv.athena.live.vsprotocol.e
        public void a(@Nullable String r2) {
            tv.athena.live.component.videoeffect.a r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(r2);
            return;
        }
    }

    static {
        e = new a(null);
        d = -1;
    }

    public d() {
    }

    private final void a() {
        BaseDataConfig.DynamicBeautyConfig r0 = BaseDataConfig.u();
        if (r0 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r0.storgePath) == false) goto L7;
        return;
    L7:
        if (new File(r0.storgePath).exists() == true) goto L9;
        return;
    L9:
        if (c == false) goto L19;
        c();
        tv.athena.live.vsprotocol.b r1 = this.a;
        if (r1 == null) goto L13;
        String r2 = r0.storgePath;
        Intrinsics.d(r2, "it.storgePath");
        int r3 = r1.a(r2);
    L14:
        d = r3;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VideoEffectServiceImpl", "createEffectFromDirectory sDynamicBeautyEffectId " + d);
        return;
    L13:
        r3 = -1;
        goto L14
    }

    private final void b(tv.athena.live.component.videoeffect.render.a r7) {
        tv.athena.live.vsprotocol.b r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r7.i == null) goto L8;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VideoEffectServiceImpl", "handleConsumeEffect effectRender.faceLiftValueOpt =" + r7.i);
        r0.c(r7.i);
    L11:
        if ((!Intrinsics.c("invalid", r7.b)) == false) goto L14;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VideoEffectServiceImpl", "handleConsumeEffect lookupTablePath =" + r7.b);
        String r1 = r7.b;
        Intrinsics.d(r1, "effectRender.lookupTablePath");
        r0.b(r1);
    L14:
        if (r7.c == (-1.0f)) goto L17;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VideoEffectServiceImpl", "handleConsumeEffect lookupTableParam =" + r7.c);
        r0.f(r7.c);
    L17:
        if ((!Intrinsics.c("invalid", r7.a)) == false) goto L20;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VideoEffectServiceImpl", "handleConsumeEffect stickerDirPath =" + r7.a);
        String r2 = r7.a;
        Intrinsics.d(r2, "effectRender.stickerDirPath");
        r0.d(r2);
    L20:
        if (r7.g == (-1.0f)) goto L29;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VideoEffectServiceImpl", "handleConsumeEffect thinFaceParam =" + r7.g);
        if (c == true) goto L24;
    L26:
        r0.e(r7.g);
        return;
    L24:
        if (d == (-1)) goto L26;
        LinkedHashMap r3 = new LinkedHashMap();
        r3.put("1:Intensity", Float.valueOf(r7.g));
        r0.h(d, r3);
        return;
    L29:
        return;
    L8:
        if (r7.h == null) goto L11;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VideoEffectServiceImpl", "handleConsumeEffect effectRender.faceLiftValue =" + r7.h);
        r0.g(r7.h);
        goto L11
    }

    private final void c() {
        tv.athena.live.utils.a.f("VideoEffectServiceImpl", "removeDynamicBeauty sDynamicBeautyEffectId = " + d);
        int r0 = d;
        if (r0 <= (-1)) goto L9;
        tv.athena.live.vsprotocol.b r2 = this.a;
        if (r2 == null) goto L7;
        r2.o0(r0);
    L7:
        d = -1;
        return;
    }

    @Override // tv.athena.live.component.videoeffect.IVideoEffectService
    public void consumeEffect(@NotNull tv.athena.live.component.videoeffect.render.a r3) {
        Intrinsics.g(r3, "effectRender");
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VideoEffectServiceImpl", "consumeEffect");
        if (this.a == null) goto L5;
        b(r3);
        return;
    L5:
        c r0 = b;
        if (r0 == null) goto L10;
        r0.e(r3);
        return;
    }

    @Override // tv.athena.live.component.videoeffect.IVideoEffectService
    public void deInit() {
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VideoEffectServiceImpl", "deInit");
        c r0 = b;
        if (r0 == null) goto L8;
        if (r0 != null) goto L6;
        Intrinsics.r();
    L6:
        r0.f();
        return;
    }

    @Override // tv.athena.live.component.videoeffect.IVideoEffectService
    public void enableDynamicBeauty(boolean r3) {
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VideoEffectServiceImpl", "enableDynamicBeauty " + r3);
        c = r3;
        if (r3 == false) goto L5;
        a();
        return;
    L5:
        c();
    }

    @Override // tv.athena.live.component.videoeffect.IVideoEffectService
    public void init() {
        init(e.a());
    }

    @Override // tv.athena.live.component.videoeffect.IVideoEffectService
    public void init(@NotNull tv.athena.live.component.videoeffect.render.b r3) {
        Intrinsics.g(r3, "config");
        deInit();
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VideoEffectServiceImpl", "init: " + r3);
        b = new c(g.b(), r3);
    }

    @Override // tv.athena.live.component.videoeffect.IVideoEffectService
    public void observeFaceFrameData(@NotNull u<ATHFaceDetectionResult> r3) {
        Intrinsics.g(r3, "observer");
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VideoEffectServiceImpl", "observeFaceFrameData");
        tv.athena.live.vsprotocol.b r0 = this.a;
        if (r0 == null) goto L5;
        r0.observeFaceFrameData(r3);
        return;
    L5:
        c r1 = b;
        if (r1 == null) goto L10;
        r1.h(r3);
        return;
    }

    @Override // tv.athena.live.component.videoeffect.IVideoEffectService
    public void playARGiftEffect(@NotNull String r3, @Nullable tv.athena.live.component.videoeffect.a r4) {
        Intrinsics.g(r3, "effectResDir");
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VideoEffectServiceImpl", "playARGiftEffect " + r3);
        tv.athena.live.vsprotocol.b r0 = this.a;
        if (r0 == null) goto L5;
        r0.j(r3, new b(r3, r4));
        return;
    L5:
        c r1 = b;
        if (r1 == null) goto L10;
        r1.i(r3, r4);
        return;
    }

    @Override // tv.athena.live.component.videoeffect.IVideoEffectService
    public void removeObserveFaceFrameData(@NotNull u<ATHFaceDetectionResult> r3) {
        Intrinsics.g(r3, "observer");
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VideoEffectServiceImpl", "removeObserveFaceFrameData");
        tv.athena.live.vsprotocol.b r0 = this.a;
        if (r0 == null) goto L5;
        r0.removeObserveFaceFrameData(r3);
        return;
    L5:
        c r1 = b;
        if (r1 == null) goto L10;
        r1.k(r3);
        return;
    }

    @Override // tv.athena.live.component.videoeffect.IVideoEffectService
    public void setCustomVideoEffectHandler(@Nullable tv.athena.live.vsprotocol.b r1) {
        this.a = r1;
        a();
    }

    @Override // tv.athena.live.component.videoeffect.IVideoEffectService
    public void setFacePoints(@NotNull float[] r3, @NotNull float[] r4) {
        Intrinsics.g(r3, "facePointsPortrait");
        Intrinsics.g(r4, "facePointsHorizontal");
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VideoEffectServiceImpl", "setFacePoints facePointsPortrait = " + r3 + "  facePointsHorizontal = " + r4);
        c r0 = b;
        if (r0 == null) goto L6;
        r0.l(r3, r4);
        return;
    }

    @Override // tv.athena.live.component.videoeffect.IVideoEffectService
    public void setFilterBeauty6Param(float r4) {
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VideoEffectServiceImpl", "setFilterBeauty6Param " + r4 + ' ' + c + ' ' + d);
        tv.athena.live.vsprotocol.b r0 = this.a;
        if (r0 != null) goto L5;
        c r1 = b;
        if (r1 == null) goto L16;
        r1.m(r4);
        return;
    L16:
        return;
    L5:
        if (c == true) goto L7;
    L9:
        r0.i(r4);
        return;
    L7:
        if (d == (-1)) goto L9;
        LinkedHashMap r2 = new LinkedHashMap();
        r2.put("0:Opacity", Float.valueOf(r4));
        r0.h(d, r2);
    }

    @Override // tv.athena.live.component.videoeffect.IVideoEffectService
    public void setNeedDefaultFace(boolean r3) {
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VideoEffectServiceImpl", "setNeedDefaultFace " + r3);
        c r0 = b;
        if (r0 == null) goto L6;
        r0.n(r3);
        return;
    }
}
