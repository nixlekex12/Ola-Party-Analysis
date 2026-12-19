package com.yy.hiyo.search;

import android.os.Message;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.search.base.data.SearchModuleData;
import com.yy.hiyo.search.base.data.bean.UserResultExtraInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class SearchService implements com.yy.hiyo.search.base.c {

    @NotNull
    public static final a d = null;

    @NotNull
    private final com.yy.base.cache.e<UserResultExtraInfo> a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.base.cache.e.c<UserResultExtraInfo> {
        b() {
        }

        @Override // com.yy.base.cache.e.c
        public /* bridge */ /* synthetic */ UserResultExtraInfo b(com.yy.base.cache.h r1) {
            return d(r1);
        }

        @Override // com.yy.base.cache.e.c
        public void c(@NotNull com.yy.base.cache.h r2, @NotNull com.yy.base.cache.i<UserResultExtraInfo> r3) {
            Intrinsics.checkNotNullParameter(r2, "cacheKey");
            Intrinsics.checkNotNullParameter(r3, "cacheObject");
        }

        @Nullable
        public UserResultExtraInfo d(@NotNull com.yy.base.cache.h r4) {
            Intrinsics.checkNotNullParameter(r4, "cacheKey");
            UserResultExtraInfo r0 = new UserResultExtraInfo();
            Object r5 = r4.b(0);
            Intrinsics.checkNotNullExpressionValue(r5, "cacheKey.keyAt(0)");
            r0.uid = ((Number) r5).longValue();
            return r0;
        }
    }

    static {
        d = new a(null);
    }

    public SearchService() {
        com.yy.base.cache.e<UserResultExtraInfo> r0 = com.yy.base.cache.g.b(UserResultExtraInfo.class, new b());
        Intrinsics.checkNotNullExpressionValue(r0, "buildCache(UserResultExt…xtraInfo?>) {}\n        })");
        this.a = r0;
        this.b = kotlin.k.b(SearchService$mData$2.INSTANCE);
        this.c = kotlin.k.b(SearchService$mLocationInfo$2.INSTANCE);
    }

    private final SearchModuleData b() {
        return (SearchModuleData) this.b.getValue();
    }

    @Override // com.yy.hiyo.search.base.c
    @NotNull
    public SearchModuleData a() {
        return b();
    }

    @Override // com.yy.hiyo.search.base.c
    public void a4(@NotNull EnterParam r3) {
        Intrinsics.checkNotNullParameter(r3, "enterParam");
        SearchModuleData r0 = b();
        r0.lastEnterChannelId = r3.roomId;
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.d.f;
        r1.obj = r3;
        v.r().v(r1);
    }
}
