package tv.athena.live.component.business.broadcasting;

import android.content.Context;
import android.os.Handler;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import com.thunder.livesdk.ThunderVideoCanvas;
import com.thunder.livesdk.video.ThunderPreviewView;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.z;
import kotlin.k;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.utils.s;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class BroadcastView implements tv.athena.live.base.arch.c<d> {
    static final /* synthetic */ l[] i = null;
    public static final a j = null;
    private final String a;
    private tv.athena.live.base.manager.d b;
    private BroadcastComponent c;
    private d d;
    private ViewGroup e;
    private ThunderPreviewView f;
    private tv.athena.live.basesdk.thunderblotwrapper.d g;
    private final j h;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    static final class b implements Runnable {
        final /* synthetic */ BroadcastView a;

        b(BroadcastView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.g();
        }
    }

    @Metadata
    static final class c implements Runnable {
        final /* synthetic */ BroadcastView a;
        final /* synthetic */ ViewGroup b;

        c(BroadcastView r1, ViewGroup r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.j(this.b);
        }
    }

    static {
        i = new l[]{z.i(new PropertyReference1Impl(z.b(BroadcastView.class), "mHandler", "getMHandler()Landroid/os/Handler;"))};
        j = new a(null);
    }

    public BroadcastView() {
        this.a = "BroadcastView";
        this.h = k.b(BroadcastView$mHandler$2.INSTANCE);
    }

    private final Handler c() {
        j r0 = this.h;
        l r1 = i[0];
        return (Handler) r0.getValue();
    }

    private final boolean d(Integer r2) {
        if (r2 != null) goto L5;
        return false;
    L5:
        if (r2.intValue() <= 0) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // tv.athena.live.base.arch.c
    public void a(@Nullable androidx.collection.a<String, Integer> r2) {
        if (r2 == null) goto L4;
        Integer r3 = r2.get("broadcast_preview");
    L6:
        if (d(r3) == true) goto L9;
        tv.athena.live.utils.a.f(this.a, "onInitView previewContainerId not valid");
        return;
    L9:
        tv.athena.live.base.manager.d r0 = this.b;
        if (r0 != null) goto L12;
        Intrinsics.r();
    L12:
        FragmentActivity r1 = r0.a();
        if (r1 != null) goto L15;
        Intrinsics.r();
    L15:
        if (r3 != null) goto L17;
        Intrinsics.r();
    L17:
        this.e = (ViewGroup) r1.findViewById(r3.intValue());
        return;
    L4:
        r3 = null;
        goto L6
    }

    @Override // tv.athena.live.base.arch.c
    public /* bridge */ /* synthetic */ void b(tv.athena.live.base.arch.d r1) {
        e((d) r1);
    }

    public void e(@Nullable d r1) {
        this.d = r1;
    }

    public final void f() {
    }

    public final void g() {
        if (s.a() == true) goto L6;
        c().post(new b(this));
        return;
    L6:
        ViewGroup r0 = this.e;
        if (r0 == null) goto L10;
        r0.removeAllViews();
        return;
    }

    public final void h(@NotNull BroadcastComponent r2) {
        Intrinsics.g(r2, "component");
        this.c = r2;
        if (r2 != null) goto L5;
        Intrinsics.r();
    L5:
        tv.athena.live.base.manager.d r3 = r2.c();
        this.b = r3;
        if (r3 == null) goto L8;
        tv.athena.live.basesdk.thunderblotwrapper.d r4 = r3.e();
    L9:
        this.g = r4;
        return;
    L8:
        r4 = null;
        goto L9
    }

    public final void i(boolean r3) {
        ThunderPreviewView r0 = this.f;
        if (r0 == null) goto L11;
        SurfaceView r1 = r0.getSurfaceView();
        if (r1 == null) goto L7;
        r1.setZOrderOnTop(r3);
    L7:
        SurfaceView r2 = r0.getSurfaceView();
        if (r2 == null) goto L12;
        r2.setZOrderMediaOverlay(r3);
        return;
    L12:
        return;
    }

    public final void j(@Nullable ViewGroup r7) {
        if (s.a() == true) goto L6;
        c().post(new c(this, r7));
        return;
    L6:
        tv.athena.live.base.manager.d r0 = this.b;
        if (r0 == null) goto L11;
        tv.athena.live.base.manager.a r1 = r0.b();
        if (r1 == null) goto L11;
        Long r2 = r1.b();
    L12:
        String r3 = String.valueOf(r2);
        int[] r4 = new int[2];
        if (r7 == null) goto L15;
        r7.getLocationInWindow(r4);
    L15:
        tv.athena.live.utils.a.f(this.a, "startPreview uid = " + r3 + " [viewgroup : " + r7 + "] view.x=" + r4[0] + " view.y=" + r4[1]);
        if (this.f == null) goto L18;
    L21:
        ThunderVideoCanvas r5 = new ThunderVideoCanvas(this.f, 2, r3);
        k(r5);
        Object r6 = r5.mView;
        if (r6 == null) goto L33;
        ThunderPreviewView r8 = (ThunderPreviewView) r6;
        ViewGroup r9 = this.e;
        if (r9 == null) goto L26;
        r9.removeAllViews();
    L26:
        if (r7 == null) goto L28;
        r7.removeAllViews();
    L28:
        this.e = r7;
        if (r7 == null) goto L34;
        r7.addView(r8, -1, -1);
        return;
    L34:
        return;
    L33:
        throw new TypeCastException("null cannot be cast to non-null type com.thunder.livesdk.video.ThunderPreviewView");
    L18:
        if (r7 != null) goto L20;
        Intrinsics.r();
    L20:
        Context r10 = r7.getContext();
        Intrinsics.d(r10, "viewGroup!!.context");
        this.f = new ThunderPreviewView(r10.getApplicationContext());
    L11:
        r2 = null;
        goto L12
    }

    public final void k(@NotNull ThunderVideoCanvas r4) {
        Intrinsics.g(r4, "thunderVideoCanvas");
        tv.athena.live.basesdk.thunderblotwrapper.d r0 = this.g;
        if (r0 == null) goto L5;
        r0.p(true);
    L5:
        tv.athena.live.basesdk.thunderblotwrapper.d r1 = this.g;
        if (r1 == null) goto L8;
        r1.c0(r4);
    L8:
        tv.athena.live.basesdk.thunderblotwrapper.d r5 = this.g;
        if (r5 == null) goto L11;
        Integer r6 = r5.C0();
    L12:
        tv.athena.live.utils.a.f("BroadcastViewModel", "startVideoPreview [preiviewStatus : " + r6 + ']');
        tv.athena.live.basesdk.thunderblotwrapper.d r7 = this.g;
        if (r7 == null) goto L16;
        r7.d0(1);
        return;
    L16:
        return;
    L11:
        r6 = null;
        goto L12
    }

    public final void l(@Nullable ViewGroup r5) {
        tv.athena.live.base.manager.d r0 = this.b;
        if (r0 == null) goto L7;
        tv.athena.live.base.manager.a r1 = r0.b();
        if (r1 == null) goto L7;
        Long r2 = r1.b();
    L8:
        String r3 = String.valueOf(r2);
        tv.athena.live.utils.a.f(this.a, "switchLocalVideoContainer uid = " + r3 + " [viewgroup : " + r5 + ']');
        ThunderPreviewView r4 = this.f;
        if (r4 != null) goto L12;
        tv.athena.live.utils.a.f(this.a, "Invalid preview");
        return;
    L12:
        if (r4 == null) goto L16;
        ViewParent r6 = r4.getParent();
        if (r6 == null) goto L16;
        ((ViewGroup) r6).removeView(this.f);
    L16:
        ViewGroup r7 = this.e;
        if (r7 == null) goto L19;
        r7.removeAllViews();
    L19:
        if (r5 == null) goto L21;
        r5.removeAllViews();
    L21:
        this.e = r5;
        if (r5 == null) goto L25;
        r5.addView(this.f, -1, -1);
        return;
    L25:
        return;
    L7:
        r2 = null;
        goto L8
    }
}
