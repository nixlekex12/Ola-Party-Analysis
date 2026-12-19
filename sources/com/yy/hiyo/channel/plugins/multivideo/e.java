package com.yy.hiyo.channel.plugins.multivideo;

import android.view.ViewGroup;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.IMultiVideoPresenter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements com.yy.hiyo.multivideo.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private IMultiVideoPresenter a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public e(@Nullable IMultiVideoPresenter r1) {
        this.a = r1;
    }

    @Override // com.yy.hiyo.multivideo.a
    public boolean N() {
        IMultiVideoPresenter r0 = this.a;
        if (r0 != null) goto L6;
        return false;
    L6:
        Intrinsics.e(r0);
        return r0.N();
    }

    @Override // com.yy.hiyo.multivideo.a
    @NotNull
    public String a() {
        IMultiVideoPresenter r0 = this.a;
        if (r0 != null) goto L6;
        return "";
    L6:
        Intrinsics.e(r0);
        return r0.xf();
    }

    @Override // com.yy.hiyo.multivideo.a
    public void b(long r2) {
        IMultiVideoPresenter r0 = this.a;
        if (r0 == null) goto L6;
        r0.Df(r2);
        return;
    }

    @Override // com.yy.hiyo.multivideo.a
    @Nullable
    public ViewGroup c() {
        IMultiVideoPresenter r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.vf();
    }

    @Override // com.yy.hiyo.multivideo.a
    public boolean d() {
        IMultiVideoPresenter r0 = this.a;
        if (r0 != null) goto L6;
        return false;
    L6:
        Intrinsics.e(r0);
        return r0.zf();
    }

    @Override // com.yy.hiyo.multivideo.a
    @NotNull
    public String e() {
        IMultiVideoPresenter r0 = this.a;
        if (r0 != null) goto L6;
        return "";
    L6:
        Intrinsics.e(r0);
        return r0.getRoomId();
    }

    @Override // com.yy.hiyo.multivideo.a
    public void f() {
        IMultiVideoPresenter r0 = this.a;
        if (r0 == null) goto L6;
        r0.Af();
        return;
    }

    @Override // com.yy.hiyo.multivideo.a
    @Nullable
    public ViewGroup g() {
        IMultiVideoPresenter r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.tf();
    }

    @Override // com.yy.hiyo.multivideo.a
    public long getOwnerUid() {
        IMultiVideoPresenter r0 = this.a;
        if (r0 != null) goto L6;
        return 0;
    L6:
        Intrinsics.e(r0);
        return r0.wf();
    }

    @Override // com.yy.hiyo.multivideo.a
    public void h() {
        IMultiVideoPresenter r0 = this.a;
        if (r0 == null) goto L6;
        r0.Bf();
        return;
    }

    @Override // com.yy.hiyo.multivideo.a
    @Nullable
    public ViewGroup i() {
        IMultiVideoPresenter r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.uf();
    }

    public void j() {
        this.a = null;
    }
}
