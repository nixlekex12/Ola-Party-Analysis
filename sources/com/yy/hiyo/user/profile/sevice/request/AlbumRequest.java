package com.yy.hiyo.user.profile.sevice.request;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class AlbumRequest extends com.yy.hiyo.user.profile.sevice.request.a {

    @NotNull
    private final String h;

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.yy.hiyo.user.profile.sevice.request.AlbumRequest$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C2423a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C2423a(Function1 r1) {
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

        public a(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(g0.class, new C2423a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public AlbumRequest(long r2) {
        super(r2, RequestType.ALBUM);
        this.h = "AlbumRequest";
    }

    public static final /* synthetic */ String m(AlbumRequest r0) {
        return r0.h;
    }

    @Override // com.yy.hiyo.user.profile.sevice.request.a
    public void h() {
        l(RequestStatus.RUNNING);
        k(System.currentTimeMillis());
        ServiceManagerProxy.b(new a(new AlbumRequest$run$1(this)));
    }
}
