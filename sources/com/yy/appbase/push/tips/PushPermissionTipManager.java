package com.yy.appbase.push.tips;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.live.party.R;
import com.yy.appbase.push.x;
import com.yy.base.utils.r0;
import com.yy.framework.core.a0;
import com.yy.framework.core.t;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class PushPermissionTipManager {

    @NotNull
    public static final PushPermissionTipManager a = null;

    @Nullable
    private static com.yy.framework.core.ui.dialog.frame.h b;
    private static boolean c;

    @Nullable
    private static t d;

    public static final enum Source extends Enum<Source> {
        private static final /* synthetic */ Source[] $VALUES = null;
        public static final Source ADD_FRIEND = null;
        public static final Source BBS = null;
        public static final Source BBS_FOLLOW = null;
        public static final Source BBS_TAG = null;
        public static final Source HOME_PAGE = null;
        public static final Source IM = null;
        public static final Source VOICE_ROOM_FOLLOW = null;
        private final int from;

        @Nullable
        private final Integer imgRes;

        @Nullable
        private final String imgUrl;

        private static final /* synthetic */ Source[] $values() {
            return new Source[]{VOICE_ROOM_FOLLOW, ADD_FRIEND, IM, HOME_PAGE, BBS, BBS_FOLLOW, BBS_TAG};
        }

        /* JADX WARN: Multi-variable type inference failed */
        static {
            VOICE_ROOM_FOLLOW = new Source("VOICE_ROOM_FOLLOW", 0, 1, null, null, 6, null);
            String r14 = null;
            DefaultConstructorMarker r16 = null;
            ADD_FRIEND = new Source("ADD_FRIEND", 1, 2, null, r14, 6, r16);
            String r6 = null;
            DefaultConstructorMarker r8 = null;
            Object[] r5 = 0 == true ? 1 : 0;
            IM = new Source("IM", 2, 3, r5, r6, 6, r8);
            String r10 = "HOME_PAGE";
            int r11 = 3;
            int r12 = 4;
            HOME_PAGE = new Source(r10, r11, r12, Integer.valueOf(R.drawable.icon_game_sheep), r14, 4, r16);
            String r2 = "BBS";
            int r3 = 4;
            int r4 = 6;
            BBS = new Source(r2, r3, r4, Integer.valueOf(R.drawable.icon_photo), r6, 4, r8);
            BBS_FOLLOW = new Source("BBS_FOLLOW", 5, 6, null, r14, 6, r16);
            BBS_TAG = new Source("BBS_TAG", 6, 7, null, r6, 6, r8);
            $VALUES = $values();
        }

        private Source(String r1, int r2, int r3, Integer r4, String r5) {
            super(r1, r2);
            this.from = r3;
            this.imgRes = r4;
            this.imgUrl = r5;
        }

        /* synthetic */ Source(String r8, int r9, int r10, Integer r11, String r12, int r13, DefaultConstructorMarker r14) {
            if ((r13 & 2) == 0) goto L5;
            Integer r5 = null;
        L7:
            if ((r13 & 4) == 0) goto L9;
            String r6 = null;
        L10:
            this(r8, r9, r10, r5, r6);
            return;
        L9:
            r6 = r12;
            goto L10
        L5:
            r5 = r11;
            goto L7
        }

        public static Source valueOf(String r1) {
            return (Source) Enum.valueOf(Source.class, r1);
        }

        public static Source[] values() {
            return (Source[]) $VALUES.clone();
        }

        public final int getFrom() {
            return this.from;
        }

        @Nullable
        public final Integer getImgRes() {
            return this.imgRes;
        }

        @Nullable
        public final String getImgUrl() {
            return this.imgUrl;
        }
    }

    public static final class a {

        @Nullable
        private final String a;

        @Nullable
        private final String b;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            Object[] r0 = 0 == true ? 1 : 0;
            this(null, r0, 3, 0 == true ? 1 : 0);
        }

        public a(@Nullable String r1, @Nullable String r2) {
            this.a = r1;
            this.b = r2;
        }

        public /* synthetic */ a(String r2, String r3, int r4, DefaultConstructorMarker r5) {
            if ((r4 & 1) == 0) goto L6;
            r2 = null;
        L6:
            if ((r4 & 2) == 0) goto L8;
            r3 = null;
        L8:
            this(r2, r3);
        }

        @Nullable
        public final String a() {
            return this.a;
        }

        @Nullable
        public final String b() {
            return this.b;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof a) == true) goto L8;
            return false;
        L8:
            a r6 = (a) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            String r0 = this.a;
            int r1 = 0;
            if (r0 != null) goto L5;
            int r2 = 0;
        L6:
            int r3 = r2 * 31;
            String r4 = this.b;
            if (r4 == null) goto L11;
            r1 = r4.hashCode();
        L11:
            return r3 + r1;
        L5:
            r2 = r0.hashCode();
            goto L6
        }

        @NotNull
        public String toString() {
            return "ShowData(imageUrl=" + this.a + ", name=" + this.b + ')';
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Source.values().length];
            r0[Source.HOME_PAGE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
        L21:
            r0[Source.BBS.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
        L31:
            r0[Source.BBS_FOLLOW.ordinal()] = 3;     // Catch: NoSuchFieldError -> L14
        L23:
            r0[Source.VOICE_ROOM_FOLLOW.ordinal()] = 4;     // Catch: NoSuchFieldError -> L15
        L25:
            r0[Source.ADD_FRIEND.ordinal()] = 5;     // Catch: NoSuchFieldError -> L16
        L19:
            r0[Source.IM.ordinal()] = 6;     // Catch: NoSuchFieldError -> L17
        L27:
            r0[Source.BBS_TAG.ordinal()] = 7;     // Catch: NoSuchFieldError -> L18
        L10:
            a = r0;
        }
    }

    public static final class c implements com.yy.appbase.push.tips.a {
        final /* synthetic */ Context a;
        final /* synthetic */ Source b;

        c(Context r1, Source r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.push.tips.a
        public void a() {
            PushPermissionTipManager.b(PushPermissionTipManager.a, this.a, this.b);
        }

        @Override // com.yy.appbase.push.tips.a
        public void onCanceled() {
            PushPermissionTipManager.c(PushPermissionTipManager.a, this.a, this.b);
        }
    }

    static {
        a = new PushPermissionTipManager();
    }

    private PushPermissionTipManager() {
    }

    public static /* synthetic */ void a(Context r0, Source r1, y r2) {
        s(r0, r1, r2);
    }

    public static final /* synthetic */ void b(PushPermissionTipManager r0, Context r1, Source r2) {
        r0.k(r1, r2);
    }

    public static final /* synthetic */ void c(PushPermissionTipManager r0, Context r1, Source r2) {
        r0.l(r1, r2);
    }

    @JvmStatic
    @JvmOverloads
    public static final void d(@NotNull Context r8, @NotNull Source r9, @Nullable a r10) {
        Intrinsics.checkNotNullParameter(r8, "context");
        Intrinsics.checkNotNullParameter(r9, "source");
        if (com.yy.appbase.account.b.r() == false) goto L5;
        return;
    L5:
        if (r0.a(r8) == true) goto L26;
        int r0 = b.a[r9.ordinal()];
        if (r0 != 1) goto L10;
        x r11 = x.a;
        if (r11.d() == true) goto L20;
    L17:
        q(a, r8, r9, null, 4, null);
        return;
    L20:
        r11.f();
        return;
    L10:
        if (r0 == 2) goto L17;
        if (r0 == 3) goto L17;
        if (r0 == 4) goto L16;
        q(a, r8, r9, null, 4, null);
        return;
    L16:
        a.p(r8, r9, r10);
        return;
    }

    @JvmStatic
    @JvmOverloads
    public static final void e(@NotNull Source r2) {
        Intrinsics.checkNotNullParameter(r2, "source");
        h(r2, null, 2, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void f(@NotNull Source r3, @Nullable a r4) {
        Intrinsics.checkNotNullParameter(r3, "source");
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.P;
        r0.obj = r3;
        if (r4 == null) goto L5;
        Bundle r5 = new Bundle();
        r5.putString("imageUrl", r4.a());
        r5.putString("name", r4.b());
        r0.setData(r5);
    L5:
        v.r().v(r0);
    }

    public static /* synthetic */ void g(Context r0, Source r1, a r2, int r3, Object r4) {
        if ((r3 & 4) == 0) goto L5;
        r2 = null;
    L5:
        d(r0, r1, r2);
    }

    public static /* synthetic */ void h(Source r0, a r1, int r2, Object r3) {
        if ((r2 & 2) == 0) goto L5;
        r1 = null;
    L5:
        f(r0, r1);
    }

    private final com.yy.framework.core.ui.dialog.frame.h i(Context r2) {
        if (b != null) goto L5;
        b = new com.yy.framework.core.ui.dialog.frame.h(r2);
    L5:
        com.yy.framework.core.ui.dialog.frame.h r3 = b;
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.framework.core.ui.dialog.frame.DialogLinkManager");
        return r3;
    }

    private final String j(Source r2) {
        switch(b.a[r2.ordinal()]) {
            case 1: goto L12;
            case 2: goto L17;
            case 3: goto L16;
            case 4: goto L15;
            case 5: goto L14;
            case 6: goto L14;
            case 7: goto L13;
            default: goto L5;
        };
    L5:
        throw new NoWhenBranchMatchedException();
    L13:
        return h.a.b();
    L14:
        return h.a.e();
    L15:
        return h.a.f();
    L16:
        return h.a.a();
    L17:
        return h.a.c();
    L12:
        return h.a.d();
    }

    private final void k(Context r3, Source r4) {
        i(r3).a();
        r0.b(r3);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025571").p("function_id", "notification_pr_dialog_click").p("location", String.valueOf(r4.getFrom())));
    }

    private final void l(Context r3, Source r4) {
        i(r3).a();
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025571").p("function_id", "notification_pr_dialog_close_click").p("location", String.valueOf(r4.getFrom())));
    }

    private final void m(Context r5, Source r6, a r7) {
        x.a.g(r6);
        c r0 = new c(r5, r6);
        String r1 = j(r6);
        if (b.a[r6.ordinal()] != 4) goto L5;
        com.yy.framework.core.ui.dialog.frame.f r2 = new f(r1, r7, r0);
    L6:
        i(r5).x(r2);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025571").p("function_id", "notification_pr_dialog_show").p("location", String.valueOf(r6.getFrom())));
        return;
    L5:
        r2 = new PushPermissionTipDialogNew(r1, r6.getImgRes(), r0);
        goto L6
    }

    static /* synthetic */ void n(PushPermissionTipManager r0, Context r1, Source r2, a r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        r0.m(r1, r2, r3);
    }

    @JvmStatic
    public static final void o(boolean r0) {
        c = r0;
    }

    private final void p(Context r2, Source r3, a r4) {
        if (x.a.e(r3) == true) goto L5;
        return;
    L5:
        if (c == true) goto L7;
        m(r2, r3, r4);
        return;
    L7:
        r(r2, r3);
    }

    static /* synthetic */ void q(PushPermissionTipManager r0, Context r1, Source r2, a r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        r0.p(r1, r2, r3);
    }

    private final void r(final Context r2, final Source r3) {
        if (d != null) goto L5;
        d = new g(r2, r3);
    L5:
        z.i().p(a0.w, d);
    }

    private static final void s(Context r7, Source r8, y r9) {
        Intrinsics.checkNotNullParameter(r7, "$context");
        Intrinsics.checkNotNullParameter(r8, "$source");
        if (r9 != null) goto L5;
    L7:
        z.i().t(a0.w, d);
        d = null;
        return;
    L5:
        if (r9.a != a0.w) goto L7;
        n(a, r7, r8, null, 4, null);
        goto L7
    }
}
