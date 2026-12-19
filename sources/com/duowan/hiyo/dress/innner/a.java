package com.duowan.hiyo.dress.innner;

import com.duowan.hiyo.dress.base.bean.DressUpInfo;
import com.duowan.hiyo.dress.base.bean.DressUpListInfo;
import com.yy.base.logger.m;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import net.ihago.money.api.dressup.EGender;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    @NotNull
    public static final C0267a a = null;

    /* JADX INFO: renamed from: com.duowan.hiyo.dress.innner.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C0267a {
        private C0267a() {
        }

        public /* synthetic */ C0267a(DefaultConstructorMarker r1) {
            this();
        }

        private final String a(int r4) {
            if (r4 != EGender.GENDER_MAN.getValue()) goto L6;
            return "2";
        L6:
            if (r4 != EGender.GENDER_WOMEN.getValue()) goto L8;
            return "1";
        L8:
            m.d("DressHiido", "gender illegal gender " + r4, new Object[0]);
            return String.valueOf(r4);
        }

        private final void k(String r3, Map<String, String> r4) {
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").e(r3).q(r4));
        }

        /* JADX WARN: Multi-variable type inference failed */
        static /* synthetic */ void l(C0267a r0, String r1, Map r2, int r3, Object r4) {
            if ((r3 & 2) == 0) goto L5;
            r2 = null;
        L5:
            r0.k(r1, r2);
        }

        private final String m(DressUpListInfo r5) {
            StringBuilder r0 = new StringBuilder();
            Iterator<T> r6 = r5.getDressList().iterator();
            int r1 = 0;
        L4:
            if (r6.hasNext() == false) goto L9;
            DressUpInfo r2 = (DressUpInfo) r6.next();
            if (r1 == 0) goto L8;
            r0.append(",");
        L8:
            r0.append(String.valueOf(r2.getDressItem().getId()));
            r1 = r1 + 1;
            goto L4
        L9:
            String r7 = r0.toString();
            Intrinsics.checkNotNullExpressionValue(r7, "str.toString()");
            return r7;
        }

        public final void b(int r2) {
            k("gender_choose_complete", j0.e(o.a("gender_type", a(r2))));
        }

        public final void c() {
            l(this, "gender_choose_expose", null, 2, null);
        }

        public final void d(int r2) {
            k("gender_revise_click", j0.e(o.a("gender_type", a(r2))));
        }

        public final void e(@NotNull String r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r3, "gid");
            Intrinsics.checkNotNullParameter(r4, "cid");
            k("no_set_click", j0.k(new Pair[]{o.a("game_id", r3), o.a("room_id", r4)}));
        }

        public final void f(@NotNull String r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r3, "gid");
            Intrinsics.checkNotNullParameter(r4, "cid");
            k("set_at_once_click", j0.k(new Pair[]{o.a("game_id", r3), o.a("room_id", r4)}));
        }

        public final void g() {
            l(this, "save_synchro_cancel", null, 2, null);
        }

        public final void h() {
            l(this, "save_synchro_ensure", null, 2, null);
        }

        public final void i() {
            l(this, "save_synchro_expose", null, 2, null);
        }

        public final void j() {
            l(this, "original_click", null, 2, null);
        }

        public final void n(@NotNull String r3, @NotNull String r4, @NotNull DressUpListInfo r5) {
            Intrinsics.checkNotNullParameter(r3, "gameId");
            Intrinsics.checkNotNullParameter(r4, "roomId");
            Intrinsics.checkNotNullParameter(r5, "info");
            k("save_look_click", j0.k(new Pair[]{o.a("game_id", r3), o.a("room_id", r4), o.a("gender_type", a(r5.getGender())), o.a("dress_id", m(r5))}));
        }

        public final void o(@NotNull String r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r3, "gid");
            Intrinsics.checkNotNullParameter(r4, "cid");
            k("avatar_ensure_expose", j0.k(new Pair[]{o.a("game_id", r3), o.a("room_id", r4)}));
        }
    }

    static {
        a = new C0267a(null);
    }
}
