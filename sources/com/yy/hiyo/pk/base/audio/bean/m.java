package com.yy.hiyo.pk.base.audio.bean;

import biz.CInfo;
import biz.UserInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.innerpk.RankItem;
import net.ihago.channel.srv.innerpk.Team;
import net.ihago.channel.srv.innerpk.TeamFlag;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    @NotNull
    public static final a f = null;

    @NotNull
    private final String a;
    private final int b;

    @Nullable
    private final CInfo c;

    @Nullable
    private final UserInfo d;
    private final int e;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final m a(@NotNull Team r7, @NotNull String r8, int r9, int r10) {
            Intrinsics.checkNotNullParameter(r7, "team");
            Intrinsics.checkNotNullParameter(r8, "cid");
            return new m(r8, r9, null, null, r10);
        }

        @NotNull
        public final m b(@NotNull net.ihago.channel.srv.roompk.Team r8) {
            Intrinsics.checkNotNullParameter(r8, "team");
            String r2 = r8.cid;
            Intrinsics.checkNotNullExpressionValue(r2, "team.cid");
            int r3 = TeamFlag.TF_NONE.getValue();
            CInfo r4 = r8.cinfo;
            UserInfo r5 = r8.owner;
            Integer r9 = r8.theme;
            Intrinsics.checkNotNullExpressionValue(r9, "team.theme");
            return new m(r2, r3, r4, r5, r9.intValue());
        }

        @NotNull
        public final List<com.yy.hiyo.pk.base.audio.bean.a> c(@NotNull Team r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "team");
            ArrayList r0 = new ArrayList();
            List<RankItem> r7 = r5.contri_ranks;
            Intrinsics.checkNotNullExpressionValue(r7, "team.contri_ranks");
            Iterator<T> r8 = r7.iterator();
        L4:
            if (r8.hasNext() == false) goto L6;
            RankItem r1 = (RankItem) r8.next();
            com.yy.hiyo.pk.base.audio.bean.a.C2210a r2 = com.yy.hiyo.pk.base.audio.bean.a.f;
            Intrinsics.checkNotNullExpressionValue(r1, "it");
            r0.add(r2.a(r1, r6));
            goto L4
        L6:
            return r0;
        }

        @NotNull
        public final List<com.yy.hiyo.pk.base.audio.bean.a> d(@NotNull net.ihago.channel.srv.roompk.Team r7) {
            Intrinsics.checkNotNullParameter(r7, "team");
            ArrayList r0 = new ArrayList();
            List<net.ihago.channel.srv.roompk.RankItem> r1 = r7.contri_ranks;
            Intrinsics.checkNotNullExpressionValue(r1, "team.contri_ranks");
            Iterator<T> r2 = r1.iterator();
        L4:
            if (r2.hasNext() == false) goto L6;
            net.ihago.channel.srv.roompk.RankItem r3 = (net.ihago.channel.srv.roompk.RankItem) r2.next();
            com.yy.hiyo.pk.base.audio.bean.a.C2210a r4 = com.yy.hiyo.pk.base.audio.bean.a.f;
            Intrinsics.checkNotNullExpressionValue(r3, "it");
            Integer r5 = r7.theme;
            Intrinsics.checkNotNullExpressionValue(r5, "team.theme");
            r0.add(r4.b(r3, r5.intValue()));
            goto L4
        L6:
            return r0;
        }

        @NotNull
        public final List<UserInfo> e(@NotNull Team r2) {
            Intrinsics.checkNotNullParameter(r2, "team");
            List<UserInfo> r3 = r2.joins;
            Intrinsics.checkNotNullExpressionValue(r3, "team.joins");
            return r3;
        }

        @NotNull
        public final List<UserInfo> f(@NotNull net.ihago.channel.srv.roompk.Team r2) {
            Intrinsics.checkNotNullParameter(r2, "team");
            List<UserInfo> r3 = r2.joins;
            Intrinsics.checkNotNullExpressionValue(r3, "team.joins");
            return r3;
        }

        @NotNull
        public final i g(@NotNull Team r6) {
            Intrinsics.checkNotNullParameter(r6, "team");
            Long r7 = r6.score;
            Intrinsics.checkNotNullExpressionValue(r7, "team.score");
            return new i(r7.longValue(), 0);
        }

        @NotNull
        public final i h(@NotNull net.ihago.channel.srv.roompk.Team r6) {
            Intrinsics.checkNotNullParameter(r6, "team");
            Long r1 = r6.score;
            Intrinsics.checkNotNullExpressionValue(r1, "team.score");
            long r2 = r1.longValue();
            Long r7 = r6.members;
            Intrinsics.checkNotNullExpressionValue(r7, "team.members");
            return new i(r2, r7.longValue());
        }
    }

    static {
        f = new a(null);
    }

    public m(@NotNull String r2, int r3, @Nullable CInfo r4, @Nullable UserInfo r5, int r6) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
    }

    @Nullable
    public final CInfo a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @Nullable
    public final UserInfo c() {
        return this.d;
    }

    public final int d() {
        return this.e;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof m) == true) goto L8;
        return false;
    L8:
        m r6 = (m) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L21;
        return false;
    L21:
        if (this.e == r6.e) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        int r0 = ((this.a.hashCode() * 31) + this.b) * 31;
        CInfo r1 = this.c;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (r0 + r3) * 31;
        UserInfo r5 = this.d;
        if (r5 == null) goto L11;
        r2 = r5.hashCode();
    L11:
        return ((r4 + r2) * 31) + this.e;
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "PkTeam(cid=" + this.a + ", teamFlag=" + this.b + ", cInfo=" + this.c + ", owner=" + this.d + ", theme=" + this.e + ')';
    }
}
