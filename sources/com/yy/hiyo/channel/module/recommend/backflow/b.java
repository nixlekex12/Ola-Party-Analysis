package com.yy.hiyo.channel.module.recommend.backflow;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.h0;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import net.ihago.user.api.recall.GetRedPointDataReq;
import net.ihago.user.api.recall.GetRedPointDataRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements com.yy.hiyo.channel.module.recommend.base.backflow.a {

    @NotNull
    private final t<GetRedPointDataRes> a;

    public static final class a extends k<GetRedPointDataRes> {
        final /* synthetic */ Ref$ObjectRef<WeakReference<t<GetRedPointDataRes>>> g;

        a(Ref$ObjectRef<WeakReference<t<GetRedPointDataRes>>> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetRedPointDataRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetRedPointDataRes) r1, r2, r4);
        }

        public void x(@NotNull GetRedPointDataRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            m.l("cpt", "get r point data " + r4, new Object[0]);
            r.u(r4);
            t<GetRedPointDataRes> r5 = this.g.element.get();
            if (r5 == null) goto L6;
            r5.n(r3);
            return;
        }
    }

    public b() {
        this.a = new t();
    }

    public static /* synthetic */ void c(Ref$ObjectRef r0, h0 r1) {
        e(r0, r1);
    }

    private static final void e(Ref$ObjectRef r2, h0 r3) {
        Intrinsics.checkNotNullParameter(r2, "$redPointLiveDataWeak");
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == false) goto L9;
        return;
    L9:
        GetRedPointDataReq r4 = new GetRedPointDataReq.Builder().build();
        r.o().M(r4, new a(r2));
        return;
    L5:
        if (r3.a() == true) goto L7;
        r0 = true;
        goto L7
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.ref.WeakReference] */
    @Override // com.yy.hiyo.channel.module.recommend.base.backflow.a
    public void a() {
        if (com.yy.base.env.a.e() == false) goto L5;
        return;
    L5:
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        r0.element = new WeakReference(d());
        UnifyConfig.INSTANCE.registerListener(BssCode.BACKFLOW_ENTRANCE_CONFIG, new com.yy.hiyo.channel.module.recommend.backflow.a(r0));
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.backflow.a
    public /* bridge */ /* synthetic */ LiveData b() {
        return d();
    }

    @NotNull
    public t<GetRedPointDataRes> d() {
        return this.a;
    }
}
