package tv.athena.live.component.videoeffect.thunderbolt.beauty;

import android.os.Handler;
import android.os.Looper;
import com.orangefilter.OrangeFilter;
import com.yy.mediaframework.gpuimage.custom.OrangeFilterWrapper;
import com.yy.mediaframework.gpuimage.util.GLTexture;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class b {
    private final String a;
    private int b;
    private Handler c;
    private float d;
    private int e;
    private final OrangeFilter.OF_Paramf f;
    private final OrangeFilter.OF_Texture[] g;
    private final OrangeFilter.OF_Texture[] h;
    private boolean i;

    public b() {
        this.a = "Beauty6EffectRender";
        this.f = new OrangeFilter.OF_Paramf();
        this.g = new OrangeFilter.OF_Texture[]{new OrangeFilter.OF_Texture()};
        this.h = new OrangeFilter.OF_Texture[]{new OrangeFilter.OF_Texture()};
    }

    public final void a(@NotNull GLTexture r4, @NotNull GLTexture r5, int r6, int r7, @Nullable OrangeFilter.OF_FrameData r8, boolean r9) {
        Intrinsics.g(r4, "inputTexture");
        Intrinsics.g(r5, "outputTexture");
        if (this.b != 0) goto L6;
        return;
    L6:
        if (this.e != 0) goto L9;
        return;
    L9:
        if (this.d != 0.0f) goto L12;
        return;
    L12:
        if (this.i == true) goto L14;
        return;
    L14:
        OrangeFilter.OF_Texture r10 = this.g[0];
        r10.textureID = r4.getTextureId();
        OrangeFilter.OF_Texture r11 = this.g[0];
        r11.format = 6408;
        r11.width = r6;
        r11.height = r7;
        r11.target = 3553;
        OrangeFilter.OF_Texture r12 = this.h[0];
        r12.textureID = r5.getTextureId();
        OrangeFilter.OF_Texture r13 = this.h[0];
        r13.format = 6408;
        r13.width = r6;
        r13.height = r7;
        r13.target = 3553;
        OrangeFilterWrapper.checkTextureId(r4, r5);
        OrangeFilter.applyFrame(this.b, this.e, this.g, this.h);
        OrangeFilterWrapper.swap(r4, r5);
    }

    public final void b() {
        int r0 = this.b;
        if (r0 == 0) goto L8;
        int r1 = this.e;
        if (r1 == 0) goto L9;
        OrangeFilter.destroyEffect(r0, r1);
        this.e = 0;
        this.b = 0;
        return;
    L9:
        return;
    }

    public final boolean c() {
        return this.i;
    }

    public final void d(float r5) {
        if (r5 <= 0.0f) goto L5;
        boolean r1 = true;
    L6:
        this.i = r1;
        if (this.b != 0) goto L11;
        tv.athena.live.utils.a.f(this.a, "setFilterBeauty6Param mOfContextId is INVALID");
        this.d = r5;
        return;
    L11:
        if (this.e != 0) goto L14;
        tv.athena.live.utils.a.f(this.a, "setFilterBeauty6Param mFilterBeauty6 is INVALID");
        this.d = r5;
        return;
    L14:
        Handler r2 = this.c;
        if (r2 != null) goto L18;
        tv.athena.live.utils.a.f(this.a, "setFilterBeauty6Param mHandler is INVALID");
        this.d = r5;
        return;
    L18:
        if (r2 == null) goto L24;
        Looper r3 = r2.getLooper();
        if (r3 == null) goto L24;
        Thread r4 = r3.getThread();
        if (r4 == null) goto L24;
        Boolean r6 = Boolean.valueOf(r4.isAlive());
    L25:
        if (r6 != null) goto L28;
        tv.athena.live.utils.a.f(this.a, "setFilterBeauty6Param mHandler looper thread isAlive == false");
        this.d = r5;
        return;
    L28:
        tv.athena.live.utils.a.f(this.a, "setFilterBeauty6Param [param : " + r5 + ']');
        this.d = r5;
        OrangeFilter.getFilterParamfData(this.b, this.e, 0, this.f);
        OrangeFilter.OF_Paramf r7 = this.f;
        float r8 = r7.minVal;
        OrangeFilter.setFilterParamf(this.b, this.e, 0, r8 + ((r7.maxVal - r8) * r5));
        return;
    L24:
        r6 = null;
        goto L25
    L5:
        r1 = false;
        goto L6
    }

    public final void e(int r3) {
        if (r3 == 0) goto L13;
        this.b = r3;
        this.c = new Handler(Looper.myLooper());
        this.e = OrangeFilter.createFilter(this.b, "BeautyFilter6");
        d(this.d);
        this.c = new Handler(Looper.myLooper());
        String r4 = this.a;
        StringBuilder r0 = new StringBuilder();
        r0.append("setOfContextId [mOfContextId : ");
        r0.append(this.b);
        r0.append(" ] ");
        r0.append("[ mFilterBeauty6 : ");
        r0.append(this.e);
        r0.append("] ");
        r0.append("[thread status : ");
        Handler r1 = this.c;
        if (r1 == null) goto L10;
        Looper r2 = r1.getLooper();
        if (r2 == null) goto L10;
        Thread r5 = r2.getThread();
        if (r5 == null) goto L10;
        Boolean r6 = Boolean.valueOf(r5.isAlive());
    L11:
        r0.append(r6);
        r0.append(']');
        tv.athena.live.utils.a.f(r4, r0.toString());
        return;
    L10:
        r6 = null;
        goto L11
    }
}
