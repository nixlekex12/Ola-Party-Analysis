package com.yy.hiyo.bbs.bussiness.discovery;

import android.content.Context;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.mvp.base.BasePresenter;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class DiscoverPeopleNearbySharePresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> implements i {

    @NotNull
    public static final a f = null;

    @Nullable
    private Context a;

    @Nullable
    private DiscoverPeopleNearbySharePage b;
    private int c;
    private int d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public b(Function1 r1) {
            this.a = r1;
        }

        public final void a(com.yy.appbase.service.c0 r4) {
            r4.d(com.yy.hiyo.channel.base.l.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((com.yy.appbase.service.c0) r1);
        }
    }

    static {
        f = new a(null);
    }

    public DiscoverPeopleNearbySharePresenter() {
    }

    public static final /* synthetic */ int Xe(DiscoverPeopleNearbySharePresenter r0) {
        return r0.c;
    }

    public static final /* synthetic */ DiscoverPeopleNearbySharePage Ye(DiscoverPeopleNearbySharePresenter r0) {
        return r0.b;
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.i
    public void C3(int r1) {
        this.d = r1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.i
    public void Z7() {
        ServiceManagerProxy.b(new b(DiscoverPeopleNearbySharePresenter$refreshGroupConfig$1.INSTANCE));
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.i
    public void j4(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        this.b = (DiscoverPeopleNearbySharePage) r2;
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.i
    public void ld() {
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.b = null;
        this.a = null;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onInit(@NotNull com.yy.hiyo.mvp.base.h r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.onInit(r2);
        this.a = r2.getContext();
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.i
    public void refreshData() {
        final int r0 = this.c + 1;
        this.c = r0;
        com.yy.hiyo.bbs.base.service.e r1 = (com.yy.hiyo.bbs.base.service.e) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.e.class);
        if (r1 == null) goto L6;
        r1.Rh(new AnonymousClass1(this, r0), new AnonymousClass2(this, r0));
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.i
    public void yc() {
    }
}
