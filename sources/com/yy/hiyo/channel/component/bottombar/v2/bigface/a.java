package com.yy.hiyo.channel.component.bottombar.v2.bigface;

import android.content.Context;
import com.yy.appbase.data.FaceDbBean;
import com.yy.hiyo.channel.component.bigface.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a extends h {
    private static final int A = 0;
    private static final int B = 0;

    @NotNull
    public static final C1272a z = null;
    private final int v;

    @Nullable
    private b w;

    @NotNull
    private ArrayList<FaceDbBean> x;

    @NotNull
    private ArrayList<FaceDbBean> y;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.bottombar.v2.bigface.a$a, reason: collision with other inner class name */
    public static final class C1272a {
        private C1272a() {
        }

        public /* synthetic */ C1272a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            return a.Sc();
        }

        public final int b() {
            return a.Tc();
        }
    }

    public interface b {
        void a(@NotNull List<? extends FaceDbBean> r1);
    }

    static {
        z = new C1272a(null);
        A = 1;
        B = 2;
    }

    public a(@NotNull Context r2, @NotNull com.yy.hiyo.channel.base.callback.bigface.d r3, int r4, @Nullable b r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "faceClickListener");
        super(r2, r3);
        this.v = r4;
        this.w = r5;
        this.x = new ArrayList();
        this.y = new ArrayList();
    }

    public /* synthetic */ a(Context r1, com.yy.hiyo.channel.base.callback.bigface.d r2, int r3, b r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = null;
    L5:
        this(r1, r2, r3, r4);
    }

    public static final /* synthetic */ int Sc() {
        return A;
    }

    public static final /* synthetic */ int Tc() {
        return B;
    }

    private final List<FaceDbBean> Uc(List<FaceDbBean> r4) {
        if (r4 == null) goto L16;
        Iterator<T> r5 = r4.iterator();
    L5:
        if (r5.hasNext() == false) goto L16;
        FaceDbBean r0 = (FaceDbBean) r5.next();
        if (r0.getType() == 0) goto L8;
        if (r0.getType() != 1) goto L5;
        if (r0.isAvailable() == false) goto L5;
        ArrayList<FaceDbBean> r1 = this.y;
    L9:
        r1.add(r0);
        goto L5
    L8:
        r1 = this.x;
    L16:
        if (this.v != A) goto L19;
        return this.x;
    L19:
        return this.y;
    }

    @Override // com.yy.hiyo.channel.component.bigface.h
    public boolean Ec() {
        return false;
    }

    @Override // com.yy.hiyo.channel.component.bigface.h
    public void Kc() {
        if (this.v == B) goto L6;
        super.Kc();
        return;
    }

    @Nullable
    public final b getFaceDbBeanUpdateListener() {
        return this.w;
    }

    public final int getType() {
        return this.v;
    }

    @Override // com.yy.hiyo.channel.component.bigface.h, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.bigface.h, com.yy.hiyo.channel.component.bigface.t
    public void setData(@Nullable List<FaceDbBean> r2) {
        super.setData(Uc(r2));
        b r3 = this.w;
        if (r3 == null) goto L6;
        r3.a(this.y);
        return;
    }

    public final void setFaceDbBeanUpdateListener(@Nullable b r1) {
        this.w = r1;
    }
}
