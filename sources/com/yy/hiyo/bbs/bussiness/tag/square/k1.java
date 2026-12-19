package com.yy.hiyo.bbs.bussiness.tag.square;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class k1 implements com.yy.appbase.common.f<com.yy.hiyo.bbs.bussiness.tag.bean.b0> {

    @NotNull
    private final androidx.lifecycle.t<Boolean> a;

    @NotNull
    private final List<com.yy.hiyo.bbs.base.bean.a1> b;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.tag.bean.o c;

    public static final class a implements com.yy.appbase.common.f<com.yy.hiyo.bbs.bussiness.tag.bean.b0> {

        @Nullable
        private WeakReference<k1> a;

        @Nullable
        private androidx.lifecycle.t<com.yy.appbase.common.m<com.yy.hiyo.bbs.bussiness.tag.bean.b0>> b;

        public a() {
        }

        @Override // com.yy.appbase.common.f
        public void a(long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            WeakReference<k1> r0 = this.a;
            if (r0 == null) goto L7;
            k1 r1 = r0.get();
            if (r1 == null) goto L7;
            r1.a(r3, r5);
        L7:
            androidx.lifecycle.t<com.yy.appbase.common.m<com.yy.hiyo.bbs.bussiness.tag.bean.b0>> r2 = this.b;
            if (r2 == null) goto L12;
            r2.q(com.yy.appbase.common.m.a.a(r3, r5));
            return;
        }

        public void b(@Nullable com.yy.hiyo.bbs.bussiness.tag.bean.b0 r3) {
            WeakReference<k1> r0 = this.a;
            if (r0 == null) goto L7;
            k1 r1 = r0.get();
            if (r1 == null) goto L7;
            r1.c(r3);
        L7:
            androidx.lifecycle.t<com.yy.appbase.common.m<com.yy.hiyo.bbs.bussiness.tag.bean.b0>> r2 = this.b;
            if (r2 == null) goto L15;
            com.yy.appbase.common.m.a r4 = com.yy.appbase.common.m.a;
            if (r3 != null) goto L13;
            r3 = com.yy.hiyo.bbs.bussiness.tag.bean.b0.c.a();
        L13:
            r2.q(r4.b(r3));
            return;
        }

        public final void c(@NotNull k1 r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            this.a = new WeakReference(r2);
        }

        public final void d(@Nullable androidx.lifecycle.t<com.yy.appbase.common.m<com.yy.hiyo.bbs.bussiness.tag.bean.b0>> r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.hiyo.bbs.bussiness.tag.bean.b0 r1) {
            b(r1);
        }
    }

    public k1() {
        androidx.lifecycle.t<Boolean> r0 = new androidx.lifecycle.t();
        this.a = r0;
        this.b = new ArrayList();
        r0.q(Boolean.FALSE);
    }

    @Override // com.yy.appbase.common.f
    public void a(long r1, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        this.a.q(Boolean.FALSE);
    }

    @NotNull
    public final com.yy.hiyo.bbs.bussiness.tag.bean.o b() {
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        ArrayList r2 = new ArrayList();
        com.yy.hiyo.bbs.bussiness.tag.bean.o r3 = this.c;
        if (r3 == null) goto L8;
        if (r3.c().isEmpty() == true) goto L8;
        r0.addAll(r3.c());
        r1.addAll(r3.a());
        r2.addAll(r3.b());
    L8:
        return new com.yy.hiyo.bbs.bussiness.tag.bean.o(r0, r1, r2);
    }

    public void c(@Nullable com.yy.hiyo.bbs.bussiness.tag.bean.b0 r3) {
        this.a.q(Boolean.FALSE);
        this.b.clear();
        if (r3 == null) goto L6;
        this.b.addAll(r3.b());
        this.c = r3.a();
        return;
    }

    @NotNull
    public final LiveData<com.yy.appbase.common.m<com.yy.hiyo.bbs.bussiness.tag.bean.b0>> d(boolean r4, @NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        this.a.q(Boolean.TRUE);
        androidx.lifecycle.t<com.yy.appbase.common.m<com.yy.hiyo.bbs.bussiness.tag.bean.b0>> r0 = new androidx.lifecycle.t();
        a r1 = new a();
        r1.c(this);
        r1.d(r0);
        w0.a.j(r1, r4, r5);
        return r0;
    }

    @Override // com.yy.appbase.common.f
    public /* bridge */ /* synthetic */ void onSuccess(com.yy.hiyo.bbs.bussiness.tag.bean.b0 r1) {
        c(r1);
    }
}
