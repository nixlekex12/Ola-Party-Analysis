package com.yy.hiyo.bbs.bussiness.discovery;

import android.content.Context;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.bbs.base.bean.discoverpeople.DiscoverPeopleSource;
import com.yy.hiyo.mvp.base.BasePresenter;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class DiscoverPeoplePresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> implements i {

    @NotNull
    public static final a g = null;

    @Nullable
    private j a;

    @NotNull
    private final ArrayList<Object> b;
    private int c;
    private int d;
    private Context f;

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
        g = new a(null);
    }

    public DiscoverPeoplePresenter() {
        this.b = new ArrayList();
    }

    public static final /* synthetic */ int Xe(DiscoverPeoplePresenter r0) {
        return r0.c;
    }

    public static final /* synthetic */ int Ye(DiscoverPeoplePresenter r0) {
        return r0.d;
    }

    public static final /* synthetic */ ArrayList Ze(DiscoverPeoplePresenter r0) {
        return r0.b;
    }

    public static final /* synthetic */ j af(DiscoverPeoplePresenter r0) {
        return r0.a;
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.i
    public void C3(int r1) {
        this.d = r1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.i
    public void Z7() {
        ServiceManagerProxy.b(new b(DiscoverPeoplePresenter$refreshGroupConfig$1.INSTANCE));
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.i
    public void j4(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        this.a = r2;
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.i
    public void ld() {
        final int r0 = this.c + 1;
        this.c = r0;
        com.yy.hiyo.bbs.base.service.f r1 = (com.yy.hiyo.bbs.base.service.f) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.f.class);
        if (r1 == null) goto L6;
        r1.R5(DiscoverPeopleSource.DISCOVER_TAB, new DiscoverPeoplePresenter$loadMoreData$1(r0, this), new DiscoverPeoplePresenter$loadMoreData$2(r0, this));
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onInit(@NotNull com.yy.hiyo.mvp.base.h r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.onInit(r2);
        this.f = r2.getContext();
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.i
    public void refreshData() {
        this.b.clear();
        final int r0 = this.c + 1;
        this.c = r0;
        com.yy.hiyo.bbs.base.service.f r1 = (com.yy.hiyo.bbs.base.service.f) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.f.class);
        if (r1 == null) goto L6;
        r1.ya(DiscoverPeopleSource.DISCOVER_TAB, new AnonymousClass1(r0, this), new AnonymousClass2(r0, this));
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.i
    public void yc() {
        com.yy.hiyo.bbs.base.service.f r0 = (com.yy.hiyo.bbs.base.service.f) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.f.class);
        if (r0 == null) goto L6;
        com.yy.hiyo.bbs.base.service.f.a.b(r0, new DiscoverPeoplePresenter$loadHotChannelAvator$1(this), null, 2, null);
        return;
    }
}
