package com.yy.hiyo.relation.base;

import com.yy.appbase.data.relation.BlacklistInfo;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.x;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.n;
import kotlin.jvm.functions.o;
import kotlin.jvm.functions.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface a extends x<RelationModuleData> {

    /* JADX INFO: renamed from: com.yy.hiyo.relation.base.a$a, reason: collision with other inner class name */
    public static final class C2277a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(a r1, Function1 r2, Function2 r3, int r4, Object r5) {
            if (r5 != null) goto L12;
            if ((r4 & 1) == 0) goto L7;
            r2 = null;
        L7:
            if ((r4 & 2) == 0) goto L9;
            r3 = null;
        L9:
            r1.TK(r2, r3);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestBlacklist");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void b(a r7, long r8, int r10, Function1 r11, Function2 r12, int r13, Object r14) {
            if (r14 != null) goto L14;
            if ((r13 & 4) == 0) goto L6;
            Function1 r5 = null;
        L8:
            if ((r13 & 8) == 0) goto L10;
            Function2 r6 = null;
        L11:
            r7.Bd(r8, r10, r5, r6);
            return;
        L10:
            r6 = r12;
            goto L11
        L6:
            r5 = r11;
            goto L8
        L14:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestFollow");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void c(a r1, long r2, Function1 r4, Function2 r5, int r6, Object r7) {
            if (r7 != null) goto L12;
            if ((r6 & 2) == 0) goto L7;
            r4 = null;
        L7:
            if ((r6 & 4) == 0) goto L9;
            r5 = null;
        L9:
            r1.ut(r2, r4, r5);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestRelation");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void d(a r1, long r2, Function1 r4, Function2 r5, int r6, Object r7) {
            if (r7 != null) goto L12;
            if ((r6 & 2) == 0) goto L7;
            r4 = null;
        L7:
            if ((r6 & 4) == 0) goto L9;
            r5 = null;
        L9:
            r1.lC(r2, r4, r5);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestRelationNumInfo");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void e(a r1, List r2, Function1 r3, Function2 r4, int r5, Object r6) {
            if (r6 != null) goto L12;
            if ((r5 & 2) == 0) goto L7;
            r3 = null;
        L7:
            if ((r5 & 4) == 0) goto L9;
            r4 = null;
        L9:
            r1.ic(r2, r3, r4);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestRelations");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void f(a r1, long r2, Function1 r4, Function2 r5, int r6, Object r7) {
            if (r7 != null) goto L12;
            if ((r6 & 2) == 0) goto L7;
            r4 = null;
        L7:
            if ((r6 & 4) == 0) goto L9;
            r5 = null;
        L9:
            r1.sO(r2, r4, r5);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestUnfollow");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void g(a r10, long r11, String r13, String r14, String r15, Function0 r16, Function0 r17, int r18, Object r19) {
            if (r19 != null) goto L22;
            if ((r18 & 2) == 0) goto L6;
            String r5 = "";
        L8:
            if ((r18 & 4) == 0) goto L10;
            String r6 = "";
        L12:
            if ((r18 & 8) == 0) goto L14;
            String r7 = "";
        L16:
            if ((r18 & 16) == 0) goto L18;
            Function0 r8 = null;
        L19:
            r10.yi(r11, r5, r6, r7, r8, r17);
            return;
        L18:
            r8 = r16;
            goto L19
        L14:
            r7 = r15;
            goto L16
        L10:
            r6 = r14;
            goto L12
        L6:
            r5 = r13;
            goto L8
        L22:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showUnfollowDialog");
        }
    }

    void Bd(long r1, int r3, @Nullable Function1<? super RelationInfo, Unit> r4, @Nullable Function2<? super Long, ? super String, Unit> r5);

    void By(@NotNull List<Long> r1, @Nullable Function0<Unit> r2, @Nullable Function2<? super Long, ? super String, Unit> r3);

    @NotNull
    RelationNumInfo Eq(long r1);

    void Gf(long r1, @Nullable Function1<? super BlacklistInfo, Unit> r3, @Nullable Function2<? super Long, ? super String, Unit> r4);

    void Jy(long r1, @Nullable n<? super List<com.yy.hiyo.relation.base.fans.a>, ? super Boolean, ? super Long, Unit> r3, @Nullable Function2<? super Long, ? super String, Unit> r4);

    void M9(long r1, long r3, @Nullable o<? super List<com.yy.hiyo.relation.base.fans.a>, ? super Boolean, ? super Long, ? super Long, Unit> r5, @Nullable Function2<? super Long, ? super String, Unit> r6);

    void PK(long r1, @Nullable n<? super List<com.yy.hiyo.relation.base.follow.b>, ? super Boolean, ? super Long, Unit> r3, @Nullable Function2<? super Long, ? super String, Unit> r4);

    void TK(@Nullable Function1<? super List<BlacklistInfo>, Unit> r1, @Nullable Function2<? super Long, ? super String, Unit> r2);

    @NotNull
    BlacklistInfo Wk(long r1);

    void h9(long r1, long r3, long r5, @Nullable p<? super List<Long>, ? super Long, ? super Boolean, ? super List<Long>, ? super Long, Unit> r7, @Nullable Function2<? super Long, ? super String, Unit> r8);

    void ic(@NotNull List<Long> r1, @Nullable Function1<? super List<RelationInfo>, Unit> r2, @Nullable Function2<? super Long, ? super String, Unit> r3);

    void ik(long r1, @Nullable n<? super List<com.yy.hiyo.relation.base.follow.b>, ? super Boolean, ? super Long, Unit> r3, @Nullable Function2<? super Long, ? super String, Unit> r4);

    void l3(long r1, @Nullable Function1<? super BlacklistInfo, Unit> r3, @Nullable Function2<? super Long, ? super String, Unit> r4);

    void lC(long r1, @Nullable Function1<? super RelationNumInfo, Unit> r3, @Nullable Function2<? super Long, ? super String, Unit> r4);

    void preload();

    void sO(long r1, @Nullable Function1<? super RelationInfo, Unit> r3, @Nullable Function2<? super Long, ? super String, Unit> r4);

    void ut(long r1, @Nullable Function1<? super RelationInfo, Unit> r3, @Nullable Function2<? super Long, ? super String, Unit> r4);

    void yi(long r1, @NotNull String r3, @NotNull String r4, @NotNull String r5, @Nullable Function0<Unit> r6, @NotNull Function0<Unit> r7);

    @NotNull
    RelationInfo zE(long r1);
}
