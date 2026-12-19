package com.yy.hiyo.gamelist.home.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import net.ihago.rec.srv.home.GameAbInfo;
import net.ihago.rec.srv.home.GameItemStatic;
import net.ihago.rec.srv.home.HomeEntranceStatic;
import net.ihago.rec.srv.home.UserTag;
import net.ihago.rec.srv.home.VideoEntConf;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class t {

    @NotNull
    public static final a q = null;

    @NotNull
    private static final IntRange r = null;
    private final long a;
    private final long b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;

    @NotNull
    private final String f;

    @NotNull
    private final String g;

    @NotNull
    private final String h;

    @NotNull
    private final Map<String, String> i;
    private final boolean j;
    private final int k;

    @Nullable
    private UserTag l;

    @Nullable
    private final VideoEntConf m;

    @Nullable
    private String n;

    @Nullable
    private final VideoEntConf o;

    @Nullable
    private final String p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final t a(@NotNull GameItemStatic r24) {
            Intrinsics.checkNotNullParameter(r24, RemoteMessageConst.DATA);
            Long r2 = r24.ID;
            Intrinsics.checkNotNullExpressionValue(r2, "ID");
            long r3 = r2.longValue();
            Long r4 = r24.Ver;
            Intrinsics.checkNotNullExpressionValue(r4, "Ver");
            long r5 = r4.longValue();
            String r7 = r24.GID;
            Intrinsics.checkNotNullExpressionValue(r7, "GID");
            String r8 = r24.Name;
            Intrinsics.checkNotNullExpressionValue(r8, "Name");
            String r9 = r24.SURL;
            Intrinsics.checkNotNullExpressionValue(r9, "SURL");
            String r10 = r24.RURL;
            Intrinsics.checkNotNullExpressionValue(r10, "RURL");
            String r11 = r24.BColor;
            Intrinsics.checkNotNullExpressionValue(r11, "BColor");
            String r12 = r24.BDesc;
            Intrinsics.checkNotNullExpressionValue(r12, "BDesc");
            Map<String, String> r13 = r24.tagMaps;
            Intrinsics.checkNotNullExpressionValue(r13, "tagMaps");
            Boolean r6 = r24.KeyNoteDesc;
            Intrinsics.checkNotNullExpressionValue(r6, "KeyNoteDesc");
            boolean r14 = r6.booleanValue();
            VideoEntConf r15 = r24.VideoCoverEnt;
            GameAbInfo r0 = r24.gameAbInfo;
            if (r0 == null) goto L5;
            String r1 = r0.iconGroupId;
        L6:
            if (r1 != null) goto L8;
            r1 = "";
        L8:
            int r16 = 0;
            UserTag r17 = null;
            String r18 = null;
            VideoEntConf r19 = null;
            return new t(r3, r5, r7, r8, r9, r10, r11, r12, r13, r14, r16, r17, r15, r18, r19, r1, 27648, null);
        L5:
            r1 = null;
            goto L6
        }

        @JvmStatic
        @NotNull
        public final t b(@NotNull HomeEntranceStatic r24) {
            Intrinsics.checkNotNullParameter(r24, RemoteMessageConst.DATA);
            Long r2 = r24.ID;
            Intrinsics.checkNotNullExpressionValue(r2, "ID");
            long r3 = r2.longValue();
            Long r4 = r24.Ver;
            Intrinsics.checkNotNullExpressionValue(r4, "Ver");
            long r5 = r4.longValue();
            String r7 = r24.GID;
            Intrinsics.checkNotNullExpressionValue(r7, "GID");
            String r8 = r24.Name;
            Intrinsics.checkNotNullExpressionValue(r8, "Name");
            String r9 = r24.SURL;
            Intrinsics.checkNotNullExpressionValue(r9, "SURL");
            String r10 = r24.RURL;
            Intrinsics.checkNotNullExpressionValue(r10, "RURL");
            String r11 = r24.BColor;
            Intrinsics.checkNotNullExpressionValue(r11, "BColor");
            String r12 = r24.BDesc;
            Intrinsics.checkNotNullExpressionValue(r12, "BDesc");
            Map<String, String> r13 = r24.tagMaps;
            Intrinsics.checkNotNullExpressionValue(r13, "tagMaps");
            Boolean r6 = r24.KeyNoteDesc;
            Intrinsics.checkNotNullExpressionValue(r6, "KeyNoteDesc");
            boolean r14 = r6.booleanValue();
            VideoEntConf r15 = r24.videoEntConf;
            String r16 = r24.BiggerBgUrl;
            VideoEntConf r17 = r24.teachingVideo;
            GameAbInfo r0 = r24.gameAbInfo;
            if (r0 == null) goto L5;
            String r1 = r0.iconGroupId;
        L6:
            if (r1 != null) goto L8;
            r1 = "";
        L8:
            int r18 = 0;
            UserTag r19 = null;
            return new t(r3, r5, r7, r8, r9, r10, r11, r12, r13, r14, r18, r19, r15, r16, r17, r1, 3072, null);
        L5:
            r1 = null;
            goto L6
        }

        @JvmStatic
        public final void c(@NotNull AGameItemData r6, @NotNull t r7) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r7, "itemStatic");
            r6.squareCover = r7.m();
            r6.rectangleCover = r7.l();
            r6.bgColor = com.yy.base.utils.i.b(r7.d());
            r6.title = r7.j();
            r6.desc = r7.e();
            r6.itemId = r7.f();
            r6.keyNoteDesc = r7.i();
            r6.player = r7.k();
            r6.setUserTag(r7.p());
            String r0 = r7.g();
            if (r0 != null) goto L5;
            r0 = "";
        L5:
            r6.iconAbId = r0;
            if ((!r7.n().isEmpty()) == false) goto L20;
            HashMap r1 = new HashMap();
            Map<String, String> r8 = r7.n();
            Iterator<String> r2 = r8.keySet().iterator();
        L9:
            if (r2.hasNext() == false) goto L13;
            String r3 = r2.next();
            String r4 = r8.get(r3);
            if (com.yy.base.utils.r.e(r4) == true) goto L9;
            Intrinsics.e(r4);
            r1.put(r3, new com.yy.hiyo.gamelist.home.tag.m(r3, r4));
            goto L9
        L13:
            r6.tag = r1;
            return;
        }

        @JvmStatic
        public final int d() {
            return kotlin.ranges.l.l(t.a(), Random.Default);
        }
    }

    static {
        q = new a(null);
        r = new IntRange(16000, 21000);
    }

    public t(long r11, long r13, @NotNull String r15, @NotNull String r16, @NotNull String r17, @NotNull String r18, @NotNull String r19, @NotNull String r20, @NotNull Map<String, String> r21, boolean r22, int r23, @Nullable UserTag r24, @Nullable VideoEntConf r25, @Nullable String r26, @Nullable VideoEntConf r27, @Nullable String r28) {
        Intrinsics.checkNotNullParameter(r15, "gid");
        Intrinsics.checkNotNullParameter(r16, "name");
        Intrinsics.checkNotNullParameter(r17, "squareUrl");
        Intrinsics.checkNotNullParameter(r18, "rectangleUrl");
        Intrinsics.checkNotNullParameter(r19, "bottomColor");
        Intrinsics.checkNotNullParameter(r20, "bottomDesc");
        Intrinsics.checkNotNullParameter(r21, "tagMaps");
        this.a = r11;
        this.b = r13;
        this.c = r15;
        this.d = r16;
        this.e = r17;
        this.f = r18;
        this.g = r19;
        this.h = r20;
        this.i = r21;
        this.j = r22;
        this.k = r23;
        this.l = r24;
        this.m = r25;
        this.n = r26;
        this.o = r27;
        this.p = r28;
    }

    public /* synthetic */ t(long r23, long r25, String r27, String r28, String r29, String r30, String r31, String r32, Map r33, boolean r34, int r35, UserTag r36, VideoEntConf r37, String r38, VideoEntConf r39, String r40, int r41, DefaultConstructorMarker r42) {
        if ((r41 & 4) == 0) goto L5;
        String r8 = "";
    L7:
        if ((r41 & 8) == 0) goto L9;
        String r9 = "";
    L11:
        if ((r41 & 256) == 0) goto L13;
        Map r14 = j0.h();
    L15:
        if ((r41 & Segment.SHARE_MINIMUM) == 0) goto L17;
        int r16 = q.d();
    L19:
        if ((r41 & 2048) == 0) goto L21;
        UserTag r17 = null;
    L23:
        if ((r41 & 4096) == 0) goto L25;
        VideoEntConf r18 = null;
    L27:
        if ((r41 & Segment.SIZE) == 0) goto L29;
        String r19 = null;
    L31:
        if ((r41 & 16384) == 0) goto L33;
        VideoEntConf r20 = null;
    L35:
        if ((r41 & 32768) == 0) goto L37;
        String r21 = "";
    L38:
        this(r23, r25, r8, r9, r29, r30, r31, r32, r14, r34, r16, r17, r18, r19, r20, r21);
        return;
    L37:
        r21 = r40;
        goto L38
    L33:
        r20 = r39;
        goto L35
    L29:
        r19 = r38;
        goto L31
    L25:
        r18 = r37;
        goto L27
    L21:
        r17 = r36;
        goto L23
    L17:
        r16 = r35;
        goto L19
    L13:
        r14 = r33;
        goto L15
    L9:
        r9 = r28;
        goto L11
    L5:
        r8 = r27;
        goto L7
    }

    public static final /* synthetic */ IntRange a() {
        return r;
    }

    @JvmStatic
    @NotNull
    public static final t b(@NotNull HomeEntranceStatic r1) {
        return q.b(r1);
    }

    @JvmStatic
    public static final void s(@NotNull AGameItemData r1, @NotNull t r2) {
        q.c(r1, r2);
    }

    @Nullable
    public final String c() {
        return this.n;
    }

    @NotNull
    public final String d() {
        return this.g;
    }

    @NotNull
    public final String e() {
        return this.h;
    }

    @NotNull
    public final String f() {
        return this.c;
    }

    @Nullable
    public final String g() {
        return this.p;
    }

    public final long h() {
        return this.a;
    }

    public final boolean i() {
        return this.j;
    }

    @NotNull
    public final String j() {
        return this.d;
    }

    public final int k() {
        return this.k;
    }

    @NotNull
    public final String l() {
        return this.f;
    }

    @NotNull
    public final String m() {
        return this.e;
    }

    @NotNull
    public final Map<String, String> n() {
        return this.i;
    }

    @Nullable
    public final VideoEntConf o() {
        return this.o;
    }

    @Nullable
    public final UserTag p() {
        return this.l;
    }

    public final long q() {
        return this.b;
    }

    @Nullable
    public final VideoEntConf r() {
        return this.m;
    }

    public final void t(@Nullable UserTag r1) {
        this.l = r1;
    }
}
