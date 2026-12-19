package com.yy.hiyo.channel.cbase.roomfollow;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.hiyo.proto.callback.d;
import com.yy.hiyo.proto.r;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.follow.EFollowPath;
import net.ihago.channel.srv.follow.FollowReq;
import net.ihago.channel.srv.follow.FollowRes;
import net.ihago.channel.srv.follow.FollowResult;
import net.ihago.channel.srv.follow.IsFollowReq;
import net.ihago.channel.srv.follow.IsFollowRes;
import net.ihago.channel.srv.follow.UnFollowReq;
import net.ihago.channel.srv.follow.UnFollowRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: com.yy.hiyo.channel.cbase.roomfollow.a$a, reason: collision with other inner class name */
    public static final class C1238a extends d<FollowRes> {
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> d;

        C1238a(com.yy.appbase.callback.b<Boolean> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            com.yy.appbase.callback.b<Boolean> r6 = this.d;
            if (r6 == null) goto L5;
            r6.W8(r5, r4, new Object[0]);
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.appbase.callback.b<Boolean> r6 = this.d;
            if (r6 == null) goto L5;
            r6.W8(-1, "", new Object[0]);
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(FollowRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull FollowRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            com.yy.appbase.callback.b<Boolean> r4 = this.d;
            if (r4 == null) goto L6;
            r4.O1(Boolean.TRUE, new Object[0]);
            return;
        }
    }

    public static final class b extends d<IsFollowRes> {
        final /* synthetic */ com.yy.appbase.callback.b<List<FollowResult>> d;

        b(com.yy.appbase.callback.b<List<FollowResult>> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            com.yy.appbase.callback.b<List<FollowResult>> r6 = this.d;
            if (r6 == null) goto L5;
            r6.W8(r5, r4, new Object[0]);
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.appbase.callback.b<List<FollowResult>> r6 = this.d;
            if (r6 == null) goto L5;
            r6.W8(-1, "", new Object[0]);
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(IsFollowRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull IsFollowRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            com.yy.appbase.callback.b<List<FollowResult>> r4 = this.d;
            if (r4 == null) goto L6;
            r4.O1(r2.results, new Object[0]);
            return;
        }
    }

    public static final class c extends d<UnFollowRes> {
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> d;

        c(com.yy.appbase.callback.b<Boolean> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            com.yy.appbase.callback.b<Boolean> r6 = this.d;
            if (r6 == null) goto L5;
            r6.W8(r5, r4, new Object[0]);
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.appbase.callback.b<Boolean> r6 = this.d;
            if (r6 == null) goto L5;
            r6.W8(-1, "", new Object[0]);
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(UnFollowRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull UnFollowRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            com.yy.appbase.callback.b<Boolean> r4 = this.d;
            if (r4 == null) goto L6;
            r4.O1(Boolean.TRUE, new Object[0]);
            return;
        }
    }

    public a() {
    }

    public final void a(@NotNull String r2, @NotNull EFollowPath r3, @Nullable com.yy.appbase.callback.b<Boolean> r4) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "path");
        FollowReq r5 = new FollowReq.Builder().cid(r2).path(Integer.valueOf(r3.getValue())).build();
        r.o().H(r5, new C1238a(r4));
    }

    public final void b(@NotNull List<String> r3, @Nullable com.yy.appbase.callback.b<List<FollowResult>> r4) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        IsFollowReq r5 = new IsFollowReq.Builder().cids(r3).build();
        r.o().H(r5, new b(r4));
    }

    public final void c(@NotNull String r3, @Nullable com.yy.appbase.callback.b<Boolean> r4) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        UnFollowReq r5 = new UnFollowReq.Builder().cid(r3).build();
        r.o().H(r5, new c(r4));
    }
}
