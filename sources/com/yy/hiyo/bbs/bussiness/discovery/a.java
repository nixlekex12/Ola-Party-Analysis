package com.yy.hiyo.bbs.bussiness.discovery;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final C1072a g = null;

    @NotNull
    private static final SparseArray<com.yy.hiyo.dyres.inner.d> h = null;

    @NotNull
    private static final SparseIntArray i = null;
    private final int a;

    @Nullable
    private com.yy.hiyo.dyres.inner.d b;
    private int c;
    private float d;
    private float e;
    private int f;

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.discovery.a$a, reason: collision with other inner class name */
    public static final class C1072a {
        private C1072a() {
        }

        public /* synthetic */ C1072a(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ int b(C1072a r0, int r1, int r2, int r3, Object r4) {
            if ((r3 & 2) == 0) goto L6;
            r2 = R.drawable.bg_discover_new_tab_all;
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
        g = new C1072a(null);
        SparseArray<com.yy.hiyo.dyres.inner.d> r0 = new SparseArray();
        r0.append(0, com.yy.appbase.c.k);
        r0.append(1, com.yy.appbase.c.j);
        h = r0;
        SparseIntArray r1 = new SparseIntArray();
        r1.append(0, R.drawable.bg_discover_new_tab_all);
        r1.append(1, R.drawable.bg_discover_new_tab_nearby);
        i = r1;
    }

    public a(int r1, @Nullable com.yy.hiyo.dyres.inner.d r2, int r3, float r4, float r5, int r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r6;
    }

    public /* synthetic */ a(int r8, com.yy.hiyo.dyres.inner.d r9, int r10, float r11, float r12, int r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 2) == 0) goto L5;
        r9 = null;
    L5:
        com.yy.hiyo.dyres.inner.d r2 = r9;
        if ((r14 & 4) == 0) goto L8;
        int r3 = R.drawable.bg_discover_new_tab_default;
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
        return this.a;
    }

    public final int e() {
        return this.f;
    }

    @Nullable
    public final com.yy.hiyo.dyres.inner.d f() {
        return this.b;
    }

    public final float g() {
        return this.d;
    }

    public final float h() {
        return this.e;
    }
}
