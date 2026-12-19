package com.yy.appbase.roomfloat;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.floatingmsg.BgColorDirection;
import net.ihago.money.api.floatingmsg.EJumpType;
import net.ihago.money.api.floatingmsg.MsgItem;
import net.ihago.money.api.floatingmsg.ReplaceElement;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class a implements Comparable<a> {

    @NotNull
    public static final C0760a w = null;

    @Nullable
    private Integer a;

    @Nullable
    private String b;

    @Nullable
    private String c;

    @Nullable
    private String d;

    @Nullable
    private String f;

    @NotNull
    private BgColorDirection g;

    @NotNull
    private JumpType h;
    private long i;
    private int j;
    private long k;
    private long l;
    private long m;
    private long n;

    @Nullable
    private List<c> o;
    private int p;

    @Nullable
    private String q;

    @Nullable
    private List<String> r;

    @Nullable
    private String s;

    @Nullable
    private String t;

    @Nullable
    private String u;

    @Nullable
    private b v;

    /* JADX INFO: renamed from: com.yy.appbase.roomfloat.a$a, reason: collision with other inner class name */
    public static final class C0760a {
        private C0760a() {
        }

        public /* synthetic */ C0760a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final a a(@NotNull MsgItem r23) {
            Intrinsics.checkNotNullParameter(r23, "item");
            Integer r3 = r23.priority;
            String r4 = r23.title;
            String r5 = r23.highlight_keyword;
            String r6 = r23.body;
            String r7 = r23.icon_url;
            String r8 = r23.jump_url;
            String r9 = r23.msg_id;
            JumpType.a r10 = JumpType.Companion;
            EJumpType r11 = r23.jump_type;
            Intrinsics.checkNotNullExpressionValue(r11, "item.jump_type");
            JumpType r12 = r10.b(r11);
            String r13 = r23.btn_msg;
            List<String> r14 = r23.bg_color;
            BgColorDirection r15 = r23.bg_color_direction;
            Intrinsics.checkNotNullExpressionValue(r15, "item.bg_color_direction");
            Long r16 = r23.target_uid;
            Intrinsics.checkNotNullExpressionValue(r16, "item.target_uid");
            long r17 = r16.longValue();
            Long r1 = r23.gift_id;
            Intrinsics.checkNotNullExpressionValue(r1, "item.gift_id");
            long r18 = r1.longValue();
            Long r2 = r23.gift_amount;
            Intrinsics.checkNotNullExpressionValue(r2, "item.gift_amount");
            a r19 = new a(r3, r4, r5, r6, r7, r8, r9, r12, r13, r14, r15, r17, r18, r2.longValue());
            Integer r20 = r23.style;
            Intrinsics.checkNotNullExpressionValue(r20, "item.style");
            r19.a0(r20.intValue());
            List<ReplaceElement> r21 = r23.replace_element_list;
            if (r21 == null) goto L5;
            List<c> r22 = com.yy.appbase.roomfloat.b.b(r21);
        L6:
            r19.Z(r22);
            if (CommonExtensionsKt.o(r23.display_seconds) <= 0) goto L9;
            long r24 = ((long) 1000) * ((long) r23.display_seconds.intValue());
        L10:
            r19.E(r24);
            Integer r25 = r23.from_act_type;
            Intrinsics.checkNotNullExpressionValue(r25, "item.from_act_type");
            r19.H(r25.intValue());
            Long r26 = r23.from_uid;
            Intrinsics.checkNotNullExpressionValue(r26, "item.from_uid");
            r19.W(r26.longValue());
            r19.G(r23.expand);
            return r19;
        L9:
            r24 = 10000;
            goto L10
        L5:
            r22 = null;
            goto L6
        }
    }

    public interface b {

        /* JADX INFO: renamed from: com.yy.appbase.roomfloat.a$b$a, reason: collision with other inner class name */
        public static final class C0761a {
            public static void a(@NotNull b r0) {
            }

            public static void b(@NotNull b r0) {
            }

            public static void c(@NotNull b r0) {
            }
        }

        void c();

        void d();

        void onShow();
    }

    public static final class c {

        @NotNull
        public static final C0762a e = null;
        private final int a;

        @NotNull
        private final String b;

        @NotNull
        private final String c;

        @NotNull
        private final String d;

        /* JADX INFO: renamed from: com.yy.appbase.roomfloat.a$c$a, reason: collision with other inner class name */
        public static final class C0762a {
            private C0762a() {
            }

            public /* synthetic */ C0762a(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            e = new C0762a(null);
        }

        public c(int r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r3, "key");
            Intrinsics.checkNotNullParameter(r4, "value");
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.COLOR);
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @NotNull
        public final String a() {
            return this.d;
        }

        @NotNull
        public final String b() {
            return this.b;
        }

        public final int c() {
            return this.a;
        }

        @NotNull
        public final String d() {
            return this.c;
        }
    }

    static {
        w = new C0760a(null);
    }

    public a(@Nullable Integer r6, @Nullable String r7, @Nullable String r8, @Nullable String r9, @Nullable String r10, @Nullable String r11, @Nullable String r12, @NotNull JumpType r13, @Nullable String r14, @Nullable List<String> r15, @NotNull BgColorDirection r16, long r17, long r19, long r21) {
        Intrinsics.checkNotNullParameter(r13, "jumpType");
        Intrinsics.checkNotNullParameter(r16, "bgColorDirection");
        this.a = 0;
        this.b = "";
        this.c = "";
        this.d = "";
        this.f = "";
        BgColorDirection r3 = BgColorDirection.BgColorDirectionNone;
        this.i = 10000;
        this.p = -1;
        this.a = r6;
        this.b = r7;
        this.c = r8;
        this.q = r9;
        this.u = r10;
        this.s = r11;
        this.d = r12;
        this.h = r13;
        this.t = r14;
        this.r = r15;
        this.g = r16;
        this.l = r17;
        this.m = r19;
        this.n = r21;
    }

    public /* synthetic */ a(Integer r21, String r22, String r23, String r24, String r25, String r26, String r27, JumpType r28, String r29, List r30, BgColorDirection r31, long r32, long r34, long r36, int r38, DefaultConstructorMarker r39) {
        if ((r38 & 512) == 0) goto L5;
        List r12 = null;
    L7:
        if ((r38 & Segment.SHARE_MINIMUM) == 0) goto L9;
        BgColorDirection r13 = BgColorDirection.BgColorDirectionNone;
    L11:
        if ((r38 & 2048) == 0) goto L13;
        long r14 = 0;
    L15:
        if ((r38 & 4096) == 0) goto L17;
        long r16 = 0;
    L19:
        if ((r38 & Segment.SIZE) == 0) goto L21;
        long r18 = 0;
    L22:
        this(r21, r22, r23, r24, r25, r26, r27, r28, r29, r12, r13, r14, r16, r18);
        return;
    L21:
        r18 = r36;
        goto L22
    L17:
        r16 = r34;
        goto L19
    L13:
        r14 = r32;
        goto L15
    L9:
        r13 = r31;
        goto L11
    L5:
        r12 = r30;
        goto L7
    }

    public a(@Nullable String r4, @NotNull JumpType r5) {
        Intrinsics.checkNotNullParameter(r5, "jumpType");
        this.a = 0;
        this.b = "";
        this.c = "";
        this.d = "";
        this.f = "";
        this.g = BgColorDirection.BgColorDirectionNone;
        this.i = 10000;
        this.p = -1;
        this.q = "";
        this.s = "";
        this.t = "";
        this.u = "";
        this.d = r4;
        this.h = r5;
    }

    public final void A(@Nullable List<String> r1) {
        this.r = r1;
    }

    public final void B(@Nullable String r1) {
        this.q = r1;
    }

    public final void C(@Nullable String r1) {
        this.s = r1;
    }

    public final void D(@Nullable String r1) {
        this.t = r1;
    }

    public final void E(long r1) {
        this.i = r1;
    }

    public final void F(@Nullable b r1) {
        this.v = r1;
    }

    public final void G(@Nullable String r1) {
        this.f = r1;
    }

    public final void H(int r1) {
        this.j = r1;
    }

    public final void W(long r1) {
        this.k = r1;
    }

    public final void X(long r1) {
        this.m = r1;
    }

    public final void Y(@NotNull JumpType r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final void Z(@Nullable List<c> r1) {
        this.o = r1;
    }

    public int a(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "other");
        return r2.v() - v();
    }

    public final void a0(int r1) {
        this.p = r1;
    }

    @Nullable
    public final List<String> b() {
        return this.r;
    }

    public final void b0(long r1) {
        this.l = r1;
    }

    @NotNull
    public final BgColorDirection c() {
        return this.g;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(a r1) {
        return a(r1);
    }

    @Nullable
    public final String d() {
        return this.q;
    }

    @Nullable
    public final String e() {
        return this.t;
    }

    public final long f() {
        return this.i;
    }

    @Nullable
    public final b g() {
        return this.v;
    }

    @Nullable
    public final String h() {
        return this.f;
    }

    public final long i() {
        return this.k;
    }

    public final long o() {
        return this.n;
    }

    public final long p() {
        return this.m;
    }

    @Nullable
    public final String q() {
        return this.c;
    }

    @Nullable
    public final String r() {
        return this.u;
    }

    @NotNull
    public final JumpType s() {
        return this.h;
    }

    @Nullable
    public final String t() {
        return this.s;
    }

    @NotNull
    public String toString() {
        return "msgId=" + this.d + ", jumpType=" + this.h + ", jumpUrl=" + this.s;
    }

    @Nullable
    public final String u() {
        return this.d;
    }

    public final int v() {
        Integer r0 = this.a;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.intValue();
    }

    @Nullable
    public final List<c> w() {
        return this.o;
    }

    public final int x() {
        return this.p;
    }

    public final long y() {
        return this.l;
    }

    @Nullable
    public final String z() {
        return this.b;
    }
}
