package com.yy.hiyo.channel.module.recommend.v3.ui;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.hiyo.channel.module.recommend.v;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final C1491a g = null;

    @NotNull
    private static final SparseArray<com.yy.hiyo.dyres.inner.d> h = null;

    @NotNull
    private static final SparseIntArray i = null;

    @NotNull
    private final com.yy.appbase.recommend.bean.p a;

    @Nullable
    private com.yy.hiyo.dyres.inner.d b;
    private int c;
    private float d;
    private float e;
    private int f;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v3.ui.a$a, reason: collision with other inner class name */
    public static final class C1491a {
        private C1491a() {
        }

        public /* synthetic */ C1491a(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ int b(C1491a r0, int r1, int r2, int r3, Object r4) {
            if ((r3 & 2) == 0) goto L6;
            r2 = R.drawable.bg_tab_chat;
        L6:
            return r0.a(r1, r2);
        }

        public final int a(int r2, int r3) {
            return a.a().get(r2, r3);
        }

        @Nullable
        public final com.yy.hiyo.dyres.inner.d c(int r3) {
            return (com.yy.hiyo.dyres.inner.d) a.b().get(r3, null);
        }
    }

    static {
        g = new C1491a(null);
        SparseArray<com.yy.hiyo.dyres.inner.d> r0 = new SparseArray();
        r0.append(1, com.yy.appbase.c.k);
        r0.append(8, v.I);
        r0.append(9, v.f949J);
        r0.append(10, v.N);
        r0.append(2, v.L);
        r0.append(11, v.M);
        r0.append(12, v.O);
        r0.append(13, com.yy.appbase.c.j);
        r0.append(14, v.K);
        h = r0;
        SparseIntArray r1 = new SparseIntArray();
        r1.append(1, R.drawable.bg_tab_recommend);
        r1.append(8, R.drawable.bg_tab_chat);
        r1.append(9, R.drawable.bg_tab_date);
        r1.append(10, R.drawable.bg_tab_ktv);
        r1.append(2, R.drawable.bg_tab_game);
        r1.append(11, R.drawable.bg_tab_gcc);
        r1.append(12, R.drawable.bg_tab_multi_video);
        r1.append(14, R.drawable.bg_tab_family);
        i = r1;
    }

    public a(@NotNull com.yy.appbase.recommend.bean.p r2, @Nullable com.yy.hiyo.dyres.inner.d r3, int r4, float r5, float r6, int r7) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
    }

    public /* synthetic */ a(com.yy.appbase.recommend.bean.p r8, com.yy.hiyo.dyres.inner.d r9, int r10, float r11, float r12, int r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 2) == 0) goto L5;
        r9 = null;
    L5:
        com.yy.hiyo.dyres.inner.d r2 = r9;
        if ((r14 & 4) == 0) goto L8;
        int r3 = R.drawable.bg_tab_default;
    L10:
        if ((r14 & 8) == 0) goto L12;
        r11 = CommonExtensionsKt.d(40).floatValue();
    L12:
        float r4 = r11;
        if ((r14 & 16) == 0) goto L15;
        float r5 = 12.0f;
    L17:
        if ((r14 & 32) == 0) goto L19;
        r13 = CommonExtensionsKt.d(5).intValue();
    L19:
        this(r8, r2, r3, r4, r5, r13);
        return;
    L15:
        r5 = r12;
        goto L17
    L8:
        r3 = r10;
        goto L10
    }

    public static final /* synthetic */ SparseIntArray a() {
        return i;
    }

    public static final /* synthetic */ SparseArray b() {
        return h;
    }

    public final int c() {
        return this.c;
    }

    public final int d() {
        return this.f;
    }

    @Nullable
    public final com.yy.hiyo.dyres.inner.d e() {
        return this.b;
    }

    public final float f() {
        return this.d;
    }

    @NotNull
    public final com.yy.appbase.recommend.bean.p g() {
        return this.a;
    }

    public final float h() {
        return this.e;
    }
}
