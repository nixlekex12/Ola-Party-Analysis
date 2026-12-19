package com.yy.hiyo.bbs.bussiness.tag.square;

import androidx.lifecycle.LiveData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.PostGuideInfoClient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class s0 {

    @NotNull
    public static final a b = null;

    @NotNull
    private final com.yy.appbase.safelivedata.a<PostGuideInfoClient> a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.common.f<PostGuideInfoClient> {
        final /* synthetic */ s0 a;
        final /* synthetic */ androidx.lifecycle.t<com.yy.appbase.common.m<PostGuideInfoClient>> b;

        b(s0 r1, androidx.lifecycle.t<com.yy.appbase.common.m<PostGuideInfoClient>> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            this.b.q(com.yy.appbase.common.m.a.a(r3, r5));
        }

        public void b(@Nullable PostGuideInfoClient r3) {
            if (r3 == null) goto L5;
            this.a.a().q(r3);
            this.b.q(com.yy.appbase.common.m.a.b(r3));
            return;
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(PostGuideInfoClient r1) {
            b(r1);
        }
    }

    static {
        b = new a(null);
    }

    public s0() {
        this.a = new com.yy.appbase.safelivedata.a();
    }

    private final LiveData<com.yy.appbase.common.m<PostGuideInfoClient>> c() {
        com.yy.base.logger.m.l("PostToolGuideRepository", "requestData", new Object[0]);
        androidx.lifecycle.t r0 = new androidx.lifecycle.t();
        r0.a.b(new b(this, r0));
        return r0;
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<PostGuideInfoClient> a() {
        return this.a;
    }

    @NotNull
    public final LiveData<com.yy.appbase.common.m<PostGuideInfoClient>> b() {
        com.yy.base.logger.m.l("PostToolGuideRepository", "refresh", new Object[0]);
        return c();
    }
}
