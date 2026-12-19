package com.yy.im.module.room.utils;

import android.content.Context;
import android.util.LongSparseArray;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.k8;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.mixmodule.base.whatsappsticker.bean.Sticker;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class NoSocialGuideHandler {

    @NotNull
    public static final a e = null;

    @NotNull
    private static final LongSparseArray<Boolean> f = null;

    @Nullable
    private b a;
    private boolean b;
    private boolean c;
    private boolean d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a(long r1);

        void b(@NotNull String r1, long r2, @NotNull String r4);

        void c(long r1, @NotNull String r3);

        void d(long r1, @NotNull String r3);

        boolean q1();
    }

    public static final class c {

        @NotNull
        public static final a e = null;
        private int a;
        private long b;

        @Nullable
        private Integer c;

        @Nullable
        private String d;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            e = new a(null);
        }

        public c(int r1, long r2, @Nullable Integer r4, @Nullable String r5) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
            this.d = r5;
        }

        public final int a() {
            return this.a;
        }

        @Nullable
        public final Integer b() {
            return this.c;
        }

        @Nullable
        public final String c() {
            return this.d;
        }

        public final long d() {
            return this.b;
        }
    }

    static {
        e = new a(null);
        f = new LongSparseArray();
    }

    public NoSocialGuideHandler() {
    }

    private final void A(long r3) {
        b r0 = this.a;
        if (r0 == null) goto L6;
        r0.d(r3, y());
        return;
    }

    private final void B(long r2) {
        b r0 = this.a;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    private final void C(long r3) {
        b r0 = this.a;
        if (r0 == null) goto L6;
        r0.c(r3, y());
        return;
    }

    public static /* synthetic */ void a(Ref$ObjectRef r0) {
        z(r0);
    }

    public static /* synthetic */ void b(int r0, boolean r1, Ref$BooleanRef r2, Ref$BooleanRef r3, Ref$BooleanRef r4, kotlin.jvm.functions.n r5) {
        r(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void c(int r0, Ref$ObjectRef r1, Ref$IntRef r2, Function2 r3) {
        u(r0, r1, r2, r3);
    }

    public static /* synthetic */ void d(int r0, Ref$BooleanRef r1, Ref$BooleanRef r2, Ref$BooleanRef r3, List r4, boolean r5, Ref$BooleanRef r6, boolean r7) {
        q(r0, r1, r2, r3, r4, r5, r6, r7);
    }

    public static /* synthetic */ void e(int r0, UserInfoKS r1, UserInfoKS r2, Ref$IntRef r3, Ref$ObjectRef r4) {
        t(r0, r1, r2, r3, r4);
    }

    public static final /* synthetic */ b f(NoSocialGuideHandler r0) {
        return r0.a;
    }

    public static final /* synthetic */ boolean g(NoSocialGuideHandler r0) {
        return r0.b;
    }

    public static final /* synthetic */ LongSparseArray h() {
        return f;
    }

    public static final /* synthetic */ void i(NoSocialGuideHandler r0, long r1) {
        r0.A(r1);
    }

    public static final /* synthetic */ void j(NoSocialGuideHandler r0, long r1) {
        r0.B(r1);
    }

    public static final /* synthetic */ void k(NoSocialGuideHandler r0, long r1) {
        r0.C(r1);
    }

    public static final /* synthetic */ void l(NoSocialGuideHandler r0, boolean r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void m(NoSocialGuideHandler r0, boolean r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void n(NoSocialGuideHandler r0, boolean r1) {
        r0.d = r1;
    }

    private final void p(final int r14, final List<? extends com.yy.hiyo.im.base.data.c> r15, final boolean r16, final boolean r17, final kotlin.jvm.functions.n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r18) {
        final Ref$BooleanRef r2 = new Ref$BooleanRef();
        final Ref$BooleanRef r9 = new Ref$BooleanRef();
        r9.element = true;
        final Ref$BooleanRef r10 = new Ref$BooleanRef();
        r10.element = true;
        final Ref$BooleanRef r11 = new Ref$BooleanRef();
        u.t(new h(r14, r2, r11, r10, r15, r16, r9, r17), new i(r14, r16, r9, r10, r11, r18));
    }

    private static final void q(int r5, Ref$BooleanRef r6, Ref$BooleanRef r7, Ref$BooleanRef r8, List r9, boolean r10, Ref$BooleanRef r11, boolean r12) {
        Intrinsics.checkNotNullParameter(r6, "$needEmotion");
        Intrinsics.checkNotNullParameter(r7, "$gameRecommend");
        Intrinsics.checkNotNullParameter(r8, "$hiGuide");
        Intrinsics.checkNotNullParameter(r9, "$messageList");
        Intrinsics.checkNotNullParameter(r11, "$needGuide");
        if (r5 != 4) goto L5;
        r6.element = true;
    L5:
        if (r5 != 1) goto L8;
        r7.element = true;
    L8:
        if (r6.element == false) goto L10;
        r8.element = false;
    L10:
        Iterator r13 = r9.iterator();
    L12:
        if (r13.hasNext() == false) goto L98;
        com.yy.hiyo.im.base.data.c r14 = (com.yy.hiyo.im.base.data.c) r13.next();
        StringBuilder r2 = new StringBuilder();
        r2.append("checkNeedGuide message type: ");
        ImMessageDBBean r3 = r14.a();
        String r4 = null;
        if (r3 == null) goto L16;
        Integer r15 = Integer.valueOf(r3.getMsgType());
    L17:
        r2.append(r15);
        r2.append(", justCheckMySide: ");
        r2.append(r10);
        r2.append(", senByMe: ");
        ImMessageDBBean r16 = r14.a();
        if (r16 == null) goto L20;
        Boolean r17 = Boolean.valueOf(r16.isSendByMe());
    L21:
        r2.append(r17);
        r2.append(", needEmotion: ");
        r2.append(r6.element);
        r2.append(" content: ");
        ImMessageDBBean r18 = r14.a();
        if (r18 == null) goto L24;
        r4 = r18.getContent();
    L24:
        r2.append(r4);
        com.yy.base.logger.m.b("NoSocialGuideHandler", r2.toString(), new Object[0]);
        ImMessageDBBean r19 = r14.a();
        if (r19 != null) goto L27;
    L29:
        boolean r20 = false;
    L30:
        if (r20 == true) goto L80;
        ImMessageDBBean r21 = r14.a();
        if (r21 != null) goto L34;
    L36:
        boolean r22 = false;
    L37:
        if (r22 == true) goto L80;
        ImMessageDBBean r23 = r14.a();
        if (r23 != null) goto L41;
    L43:
        boolean r24 = false;
    L44:
        if (r24 == true) goto L80;
        ImMessageDBBean r25 = r14.a();
        if (r25 != null) goto L48;
    L50:
        boolean r26 = false;
    L51:
        if (r26 == true) goto L80;
        ImMessageDBBean r27 = r14.a();
        if (r27 != null) goto L55;
    L57:
        boolean r28 = false;
    L58:
        if (r28 == true) goto L80;
        ImMessageDBBean r29 = r14.a();
        if (r29 != null) goto L62;
    L64:
        boolean r30 = false;
    L65:
        if (r30 == true) goto L80;
        ImMessageDBBean r31 = r14.a();
        if (r31 != null) goto L69;
    L71:
        boolean r32 = false;
    L72:
        if (r32 == true) goto L80;
        ImMessageDBBean r33 = r14.a();
        if (r33 != null) goto L76;
    L78:
        boolean r34 = false;
    L79:
        if (r34 == true) goto L80;
    L90:
        ImMessageDBBean r35 = r14.a();
        if (r35 != null) goto L93;
    L95:
        boolean r36 = false;
    L96:
        if (r36 == false) goto L12;
        r7.element = false;
        goto L12
    L93:
        if (r35.getMsgType() != 59) goto L95;
        r36 = true;
        goto L96
    L76:
        if (r33.getMsgType() != 63) goto L78;
        r34 = true;
        goto L79
    L69:
        if (r31.getMsgType() != 54) goto L71;
        r32 = true;
        goto L72
    L62:
        if (r29.getMsgType() != 53) goto L64;
        r30 = true;
        goto L65
    L55:
        if (r27.getMsgType() != 41) goto L57;
        r28 = true;
        goto L58
    L48:
        if (r25.getMsgType() != 43) goto L50;
        r26 = true;
        goto L51
    L41:
        if (r23.getMsgType() != 14) goto L43;
        r24 = true;
        goto L44
    L34:
        if (r21.getMsgType() != 27) goto L36;
        r22 = true;
    L80:
        if (r10 == false) goto L81;
        ImMessageDBBean r37 = r14.a();
        if (r37 != null) goto L85;
    L87:
        boolean r38 = false;
    L88:
        if (r38 == false) goto L90;
    L85:
        if (r37.isSendByMe() != true) goto L87;
        r38 = true;
    L81:
        r11.element = false;
        goto L98
    L27:
        if (r19.getMsgType() != 0) goto L29;
        r20 = true;
        goto L30
    L20:
        r17 = null;
        goto L21
    L16:
        r15 = null;
    L98:
        if (r12 == false) goto L108;
        r6.element = false;
        r8.element = true;
        return;
    }

    private static final void r(int r0, boolean r1, Ref$BooleanRef r2, Ref$BooleanRef r3, Ref$BooleanRef r4, kotlin.jvm.functions.n r5) {
        Intrinsics.checkNotNullParameter(r2, "$needGuide");
        Intrinsics.checkNotNullParameter(r3, "$hiGuide");
        Intrinsics.checkNotNullParameter(r4, "$gameRecommend");
        Intrinsics.checkNotNullParameter(r5, "$callback");
        r5.invoke(Boolean.valueOf(r2.element), Boolean.valueOf(r3.element), Boolean.valueOf(r4.element));
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [T, java.lang.Object] */
    private static final void t(int r3, UserInfoKS r4, UserInfoKS r5, Ref$IntRef r6, Ref$ObjectRef r7) {
        Intrinsics.checkNotNullParameter(r6, "$index");
        Intrinsics.checkNotNullParameter(r7, "$content");
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.NOSOCIAL_GUIDE_CONFIG);
        if ((r0 instanceof k8) == true) goto L5;
        return;
    L5:
        if (r3 != 1) goto L7;
        List<String> r8 = ((k8) r0).e(r4, r5);
    L15:
        if ((!r8.isEmpty()) == false) goto L19;
        int r9 = Random.Default.nextInt(r8.size());
        r6.element = r9;
        r7.element = r8.get(r9);
        return;
    L19:
        return;
    L7:
        if (r3 == 2) goto L12;
        k8 r1 = (k8) r0;
        if (r3 == 3) goto L11;
        r8 = r1.f(r4, r5);
        goto L15
    L11:
        r8 = r1.c(r4, r5);
        goto L15
    L12:
        r8 = ((k8) r0).d(r4, r5);
        goto L15
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [T, java.lang.String] */
    private static final void u(int r2, Ref$ObjectRef r3, Ref$IntRef r4, Function2 r5) {
        Intrinsics.checkNotNullParameter(r3, "$content");
        Intrinsics.checkNotNullParameter(r4, "$index");
        Intrinsics.checkNotNullParameter(r5, "$callback");
        if (r3.element != 0) goto L15;
        r4.element = 0;
        if (r2 != 1) goto L7;
        Context r6 = com.yy.base.g.b;
        int r0 = R.string.no_social_guide_hi_content_from_game;
    L14:
        r3.element = r6.getString(r0);
        goto L15
    L7:
        if (r2 != 2) goto L9;
        r6 = com.yy.base.g.b;
        r0 = R.string.no_social_guide_hi_content_from_channel;
        goto L14
    L9:
        if (r2 == 3) goto L11;
        r6 = com.yy.base.g.b;
        r0 = R.string.no_social_guide_hi_content_from_normal;
        goto L14
    L11:
        r4.element = 1;
        r6 = com.yy.base.g.b;
        r0 = R.string.no_social_guide_hi_content_from_bbs;
    L15:
        String r7 = (String) r3.element;
        if (r7 != null) goto L18;
        r7 = "";
    L18:
        r5.invoke(r7, Integer.valueOf(r4.element));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [T, java.lang.String] */
    private final String y() {
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.NOSOCIAL_GUIDE_CONFIG);
        if ((r1 instanceof k8) == false) goto L5;
        r0.element = ((k8) r1).a();
    L5:
        CharSequence r2 = (CharSequence) r0.element;
        if (r2 != null) goto L8;
    L11:
        boolean r3 = true;
    L12:
        if (r3 == false) goto L14;
        r0.element = "[{\n      \"image_file\": \"day5.webp\",\n      \"download_url\": \"https://o-static.ihago.net/ikxd/82eda7ca1ca974a931c13c84add3f938/day5.webp\"\n    },\n    {\n      \"image_file\": \"2invite01.webp\",\n      \"download_url\": \"https://o-static.ihago.net/ikxd/d40d57c671e6ec5a9a8137fefff67a5f/2invite01.webp\"\n    },\n    {\n      \"image_file\": \"3invite02.webp\",\n      \"download_url\": \"https://o-static.ihago.net/ikxd/3b84b8fc707fa5cf69cbbaabf43e287a/3invite02.webp\"\n    },\n    {\n      \"image_file\": \"2invite04.webp\",\n      \"download_url\": \"https://o-static.ihago.net/ikxd/d29001854c8217160b096af692c020db/2invite04.webp\"\n    }]";
    L14:
        u.q(new l(r0));
        return (String) r0.element;
    L8:
        if (r2.length() == 0) goto L11;
        r3 = false;
        goto L12
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void z(Ref$ObjectRef r2) {
        Intrinsics.checkNotNullParameter(r2, "$stickerString");
        List r3 = com.yy.base.utils.json.a.i((String) r2.element, Sticker.class);     // Catch: Exception -> L8
        Intrinsics.checkNotNullExpressionValue(r3, "list");     // Catch: Exception -> L8
        Iterator r4 = r3.iterator();     // Catch: Exception -> L8
    L5:
        if (r4.hasNext() == false) goto L15;
        Sticker r0 = (Sticker) r4.next();     // Catch: Exception -> L8
        com.yy.base.imageloader.g.f0(com.yy.base.g.b, r0.downloadUrl);     // Catch: Exception -> L8
        goto L5
    L15:
        return;
    L8:
        e = move-exception;
        e.printStackTrace();
    }

    public final void D(@Nullable b r1) {
        this.a = r1;
    }

    public final void o(int r7, final long r8, @NotNull String r10, @NotNull List<? extends com.yy.hiyo.im.base.data.c> r11, boolean r12, @NotNull final Function1<? super Boolean, Unit> r13) {
        Intrinsics.checkNotNullParameter(r10, "gameIdFromResult");
        Intrinsics.checkNotNullParameter(r11, "messageHistories");
        Intrinsics.checkNotNullParameter(r13, "block");
        Boolean r14 = f.get(r8);
        if (r14 != null) goto L5;
        boolean r3 = false;
    L6:
        p(r7, r.U0(r11), r3, r12, new NoSocialGuideHandler$checkNeedGuide$1(this, r8, r13));
        return;
    L5:
        r3 = r14.booleanValue();
        goto L6
    }

    public final void s(final int r10, @Nullable final UserInfoKS r11, @Nullable final UserInfoKS r12, @NotNull final Function2<? super String, ? super Integer, Unit> r13) {
        Intrinsics.checkNotNullParameter(r13, "callback");
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        final Ref$IntRef r7 = new Ref$IntRef();
        u.t(new j(r10, r11, r12, r7, r0), new k(r10, r0, r7, r13));
    }

    public final void v() {
        this.d = false;
        this.c = false;
    }

    public final boolean w() {
        return this.c;
    }

    public final boolean x() {
        return this.d;
    }
}
