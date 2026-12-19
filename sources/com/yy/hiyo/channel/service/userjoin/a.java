package com.yy.hiyo.channel.service.userjoin;

import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.l;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private com.yy.hiyo.channel.service.request.a a;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.userjoin.a$a, reason: collision with other inner class name */
    public static final class C1774a implements l.f {
        final /* synthetic */ l.f a;

        C1774a(l.f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r2, @Nullable Exception r3) {
            l.f r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(@Nullable ArrayList<MyJoinChannelItem> r2) {
            l.f r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(r2);
            return;
        }
    }

    public a(@NotNull com.yy.hiyo.channel.service.request.a r2) {
        Intrinsics.checkNotNullParameter(r2, "requestManager");
        this.a = r2;
    }

    @NotNull
    public final ArrayList<MyJoinChannelItem> a(long r3, @NotNull l.i r5, @Nullable l.f r6) {
        Intrinsics.checkNotNullParameter(r5, "config");
        this.a.T(r3, r5, new C1774a(r6));
        return new ArrayList();
    }
}
