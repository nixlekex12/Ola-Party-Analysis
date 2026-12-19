package com.yy.socialplatformbase.data;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.socialplatformbase.callback.m;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
public final class HagoShareData implements Parcelable {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<HagoShareData> CREATOR = null;

    @NotNull
    public static final c Companion = null;

    @SerializedName("btnText")
    @Nullable
    private String btnText;

    @SerializedName("cardType")
    private final int cardType;

    @SerializedName("channelMemberList")
    @NotNull
    private List<Long> channelMemberList;

    @SerializedName("channelMemberSize")
    private int channelMemberSize;

    @SerializedName("channelName")
    @NotNull
    private String channelName;

    @SerializedName("channelOwnerId")
    private long channelOwnerId;

    @SerializedName(RemoteMessageConst.Notification.CONTENT)
    @Nullable
    private final String content;

    @SerializedName("extra")
    @Nullable
    private String extra;

    @SerializedName("fromUid")
    private final long fromUid;

    @SerializedName("id")
    @Nullable
    private String id;

    @SerializedName("image")
    @Nullable
    private final String image;

    @SerializedName("invitationCode")
    @Nullable
    private String invitationCode;

    @SerializedName("isCircleIcon")
    private boolean isCircleIcon;

    @SerializedName("jumpUrl")
    @Nullable
    private String jumpUrl;

    @SerializedName("pluginId")
    @Nullable
    private String pluginId;

    @SerializedName("reverse")
    @Nullable
    private String reverse;

    @Nullable
    private transient m selectInterceptor;

    @SerializedName("sharePlatform")
    private int sharePlatform;

    @SerializedName("showBtn")
    private boolean showBtn;

    @SerializedName("showDialog")
    private boolean showingDialog;

    @SerializedName("smallUrl")
    @Nullable
    private String smallUrl;

    @SerializedName("source")
    private final int source;

    @SerializedName("subTitle")
    @Nullable
    private final String subTitle;

    @SerializedName("title")
    @Nullable
    private final String title;

    @SerializedName("toId")
    @Nullable
    private String toId;

    @SerializedName("type")
    @Nullable
    private final String type;

    @SerializedName("video")
    @Nullable
    private String video;

    public static final class a {
        private int A;
        private final int a;

        @NotNull
        private final String b;
        private final long c;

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
        private final String i;
        private int j;

        @NotNull
        private String k;

        @NotNull
        private String l;

        @NotNull
        private String m;

        @NotNull
        private String n;

        @NotNull
        private String o;

        @NotNull
        private List<Long> p;
        private int q;
        private long r;
        private boolean s;

        @NotNull
        private String t;

        @NotNull
        private String u;
        private boolean v;
        private boolean w;

        @Nullable
        private m x;

        @NotNull
        private String y;

        @Nullable
        private String z;

        public a(int r17, @NotNull String r18, long r19, @NotNull String r21, @NotNull String r22, @NotNull String r23, @NotNull String r24, @NotNull String r25, @NotNull String r26, int r27, @NotNull String r28, @NotNull String r29, @NotNull String r30, @NotNull String r31, @NotNull String r32, @NotNull List<Long> r33, int r34, long r35) {
            Intrinsics.checkNotNullParameter(r18, "type");
            Intrinsics.checkNotNullParameter(r21, "id");
            Intrinsics.checkNotNullParameter(r22, "title");
            Intrinsics.checkNotNullParameter(r23, "subTitle");
            Intrinsics.checkNotNullParameter(r24, RemoteMessageConst.Notification.CONTENT);
            Intrinsics.checkNotNullParameter(r25, "jumpUrl");
            Intrinsics.checkNotNullParameter(r26, "image");
            Intrinsics.checkNotNullParameter(r28, "extra");
            Intrinsics.checkNotNullParameter(r29, "reverse");
            Intrinsics.checkNotNullParameter(r30, "video");
            Intrinsics.checkNotNullParameter(r31, "invitationCode");
            Intrinsics.checkNotNullParameter(r32, "channelName");
            Intrinsics.checkNotNullParameter(r33, "channelMemberList");
            this.a = r17;
            this.b = r18;
            this.c = r19;
            this.d = r21;
            this.e = r22;
            this.f = r23;
            this.g = r24;
            this.h = r25;
            this.i = r26;
            this.j = r27;
            this.k = r28;
            this.l = r29;
            this.m = r30;
            this.n = r31;
            this.o = r32;
            this.p = r33;
            this.q = r34;
            this.r = r35;
            this.s = true;
            this.t = "";
            this.u = "";
            this.y = "";
            this.z = "";
            this.A = -1;
        }

        public /* synthetic */ a(int r25, String r26, long r27, String r29, String r30, String r31, String r32, String r33, String r34, int r35, String r36, String r37, String r38, String r39, String r40, List r41, int r42, long r43, int r45, DefaultConstructorMarker r46) {
            if ((r45 & 512) == 0) goto L5;
            int r14 = 0;
        L7:
            if ((r45 & Segment.SHARE_MINIMUM) == 0) goto L9;
            String r15 = "";
        L11:
            if ((r45 & 2048) == 0) goto L13;
            String r16 = "";
        L15:
            if ((r45 & 4096) == 0) goto L17;
            String r17 = "";
        L19:
            if ((r45 & Segment.SIZE) == 0) goto L21;
            String r18 = "";
        L23:
            if ((r45 & 16384) == 0) goto L25;
            String r19 = "";
        L27:
            if ((32768 & r45) == 0) goto L29;
            List r20 = r.m();
        L31:
            if ((65536 & r45) == 0) goto L33;
            int r21 = 0;
        L35:
            if ((r45 & 131072) == 0) goto L37;
            long r22 = 0;
        L38:
            this(r25, r26, r27, r29, r30, r31, r32, r33, r34, r14, r15, r16, r17, r18, r19, r20, r21, r22);
            return;
        L37:
            r22 = r43;
            goto L38
        L33:
            r21 = r42;
            goto L35
        L29:
            r20 = r41;
            goto L31
        L25:
            r19 = r40;
            goto L27
        L21:
            r18 = r39;
            goto L23
        L17:
            r17 = r38;
            goto L19
        L13:
            r16 = r37;
            goto L15
        L9:
            r15 = r36;
            goto L11
        L5:
            r14 = r35;
            goto L7
        }

        @NotNull
        public final String A() {
            return this.m;
        }

        public final boolean B() {
            return this.w;
        }

        public final void C(int r1) {
            this.j = r1;
        }

        public final void D(@NotNull List<Long> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.p = r2;
        }

        public final void E(int r1) {
            this.q = r1;
        }

        public final void F(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.o = r2;
        }

        public final void G(long r1) {
            this.r = r1;
        }

        public final void H(boolean r1) {
            this.w = r1;
        }

        public final void I(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.u = r2;
        }

        public final void J(@Nullable m r1) {
            this.x = r1;
        }

        public final void K(int r1) {
            this.A = r1;
        }

        public final void L(boolean r1) {
            this.v = r1;
        }

        public final void M(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.y = r2;
        }

        public final void N(@Nullable String r1) {
            this.z = r1;
        }

        public final void O(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.m = r2;
        }

        @NotNull
        public final HagoShareData a() {
            return new HagoShareData(this, null);
        }

        @NotNull
        public final String b() {
            return this.t;
        }

        public final int c() {
            return this.j;
        }

        @NotNull
        public final List<Long> d() {
            return this.p;
        }

        public final int e() {
            return this.q;
        }

        @NotNull
        public final String f() {
            return this.o;
        }

        public final long g() {
            return this.r;
        }

        @NotNull
        public final String h() {
            return this.g;
        }

        @NotNull
        public final String i() {
            return this.k;
        }

        public final long j() {
            return this.c;
        }

        @NotNull
        public final String k() {
            return this.d;
        }

        @NotNull
        public final String l() {
            return this.i;
        }

        @NotNull
        public final String m() {
            return this.n;
        }

        @NotNull
        public final String n() {
            return this.h;
        }

        @NotNull
        public final String o() {
            return this.u;
        }

        @NotNull
        public final String p() {
            return this.l;
        }

        @Nullable
        public final m q() {
            return this.x;
        }

        public final int r() {
            return this.A;
        }

        public final boolean s() {
            return this.s;
        }

        public final boolean t() {
            return this.v;
        }

        @NotNull
        public final String u() {
            return this.y;
        }

        public final int v() {
            return this.a;
        }

        @NotNull
        public final String w() {
            return this.f;
        }

        @NotNull
        public final String x() {
            return this.e;
        }

        @Nullable
        public final String y() {
            return this.z;
        }

        @NotNull
        public final String z() {
            return this.b;
        }
    }

    public static final class b implements Parcelable.Creator<HagoShareData> {
        b() {
        }

        @NotNull
        public HagoShareData a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "parcel");
            return new HagoShareData(r2);
        }

        @NotNull
        public HagoShareData[] b(int r1) {
            return new HagoShareData[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ HagoShareData createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ HagoShareData[] newArray(int r1) {
            return b(r1);
        }
    }

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final HagoShareData a(int r26, int r27, @NotNull String r28, long r29, @NotNull String r31, @NotNull String r32, @NotNull String r33, @NotNull String r34, @NotNull String r35, @NotNull String r36, @NotNull String r37, @NotNull String r38, @NotNull Function1<? super a, Unit> r39) {
            Intrinsics.checkNotNullParameter(r28, "type");
            Intrinsics.checkNotNullParameter(r31, "id");
            Intrinsics.checkNotNullParameter(r32, "title");
            Intrinsics.checkNotNullParameter(r33, "subTitle");
            Intrinsics.checkNotNullParameter(r34, RemoteMessageConst.Notification.CONTENT);
            Intrinsics.checkNotNullParameter(r35, "jumpUrl");
            Intrinsics.checkNotNullParameter(r36, "image");
            Intrinsics.checkNotNullParameter(r37, "extra");
            Intrinsics.checkNotNullParameter(r38, "reverse");
            Intrinsics.checkNotNullParameter(r39, "block");
            String r16 = null;
            a r15 = new a(r27, r28, r29, r31, r32, r33, r34, r35, r36, r26, r37, r38, r16, r16, null, null, 0, 0, 258048, null);
            r39.invoke(r15);
            return r15.a();
        }

        @JvmStatic
        @NotNull
        public final HagoShareData b(int r26, @NotNull String r27, long r28, @NotNull String r30, @NotNull String r31, @NotNull String r32, @NotNull String r33, @NotNull String r34, @NotNull String r35, @NotNull Function1<? super a, Unit> r36) {
            Intrinsics.checkNotNullParameter(r27, "type");
            Intrinsics.checkNotNullParameter(r30, "id");
            Intrinsics.checkNotNullParameter(r31, "title");
            Intrinsics.checkNotNullParameter(r32, "subTitle");
            Intrinsics.checkNotNullParameter(r33, RemoteMessageConst.Notification.CONTENT);
            Intrinsics.checkNotNullParameter(r34, "jumpUrl");
            Intrinsics.checkNotNullParameter(r35, "image");
            Intrinsics.checkNotNullParameter(r36, "block");
            String r16 = null;
            a r15 = new a(r26, r27, r28, r30, r31, r32, r33, r34, r35, 0, null, null, r16, r16, null, null, 0, 0, 261632, null);
            r36.invoke(r15);
            return r15.a();
        }

        @JvmStatic
        @NotNull
        public final HagoShareData c(int r26, @NotNull String r27, long r28, @NotNull String r30, @NotNull String r31, @NotNull String r32, @NotNull String r33, @NotNull String r34, @NotNull String r35, @NotNull Function1<? super a, Unit> r36, int r37) {
            Intrinsics.checkNotNullParameter(r27, "type");
            Intrinsics.checkNotNullParameter(r30, "id");
            Intrinsics.checkNotNullParameter(r31, "title");
            Intrinsics.checkNotNullParameter(r32, "subTitle");
            Intrinsics.checkNotNullParameter(r33, RemoteMessageConst.Notification.CONTENT);
            Intrinsics.checkNotNullParameter(r34, "jumpUrl");
            Intrinsics.checkNotNullParameter(r35, "image");
            Intrinsics.checkNotNullParameter(r36, "block");
            String r16 = null;
            a r15 = new a(r26, r27, r28, r30, r31, r32, r33, r34, r35, 0, null, null, r16, r16, null, null, 0, 0, 261632, null);
            r15.K(r37);
            r36.invoke(r15);
            return r15.a();
        }
    }

    static {
        Companion = new c(null);
        CREATOR = new b();
    }

    public HagoShareData() {
        this(0, null, 0, 0, null, null, null, null, null, null, false, null, null, false, false, null, null, null, null, 0, null, null, null, null, 0, 0, null, 134217727, null);
    }

    public HagoShareData(@SuppressLint({"WrongConstant"}) int r6, @Nullable String r7, long r8, int r10, @Nullable String r11, @Nullable String r12, @Nullable String r13, @Nullable String r14, @Nullable String r15, @Nullable String r16, boolean r17, @Nullable String r18, @Nullable String r19, boolean r20, boolean r21, @Nullable String r22, @Nullable String r23, @Nullable String r24, @Nullable String r25, int r26, @Nullable String r27, @Nullable String r28, @NotNull String r29, @NotNull List<Long> r30, int r31, long r32, @Nullable m r34) {
        Intrinsics.checkNotNullParameter(r29, "channelName");
        Intrinsics.checkNotNullParameter(r30, "channelMemberList");
        this.source = r6;
        this.type = r7;
        this.fromUid = r8;
        this.cardType = r10;
        this.id = r11;
        this.title = r12;
        this.subTitle = r13;
        this.content = r14;
        this.jumpUrl = r15;
        this.image = r16;
        this.showBtn = r17;
        this.btnText = r18;
        this.pluginId = r19;
        this.showingDialog = r20;
        this.isCircleIcon = r21;
        this.smallUrl = r22;
        this.toId = r23;
        this.extra = r24;
        this.reverse = r25;
        this.sharePlatform = r26;
        this.video = r27;
        this.invitationCode = r28;
        this.channelName = r29;
        this.channelMemberList = r30;
        this.channelMemberSize = r31;
        this.channelOwnerId = r32;
        this.selectInterceptor = r34;
    }

    public /* synthetic */ HagoShareData(int r31, String r32, long r33, int r35, String r36, String r37, String r38, String r39, String r40, String r41, boolean r42, String r43, String r44, boolean r45, boolean r46, String r47, String r48, String r49, String r50, int r51, String r52, String r53, String r54, List r55, int r56, long r57, m r59, int r60, DefaultConstructorMarker r61) {
        if ((r60 & 1) == 0) goto L5;
        int r1 = -1;
    L7:
        if ((r60 & 2) == 0) goto L9;
        String r3 = "";
    L11:
        if ((r60 & 4) == 0) goto L13;
        long r5 = -1;
    L15:
        if ((r60 & 8) == 0) goto L17;
        int r7 = -1;
    L19:
        if ((r60 & 16) == 0) goto L21;
        String r8 = "";
    L23:
        if ((r60 & 32) == 0) goto L25;
        String r9 = "";
    L27:
        if ((r60 & 64) == 0) goto L29;
        String r10 = "";
    L31:
        if ((r60 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        String r11 = "";
    L35:
        if ((r60 & 256) == 0) goto L37;
        String r12 = "";
    L39:
        if ((r60 & 512) == 0) goto L41;
        String r13 = "";
    L43:
        if ((r60 & Segment.SHARE_MINIMUM) == 0) goto L45;
        boolean r14 = true;
    L47:
        if ((r60 & 2048) == 0) goto L49;
        String r15 = "";
    L51:
        if ((r60 & 4096) == 0) goto L53;
        String r2 = "";
    L54:
        int r16 = 0;
        if ((r60 & Segment.SIZE) == 0) goto L57;
        boolean r4 = false;
    L58:
        boolean r17 = r4;
        if ((r60 & 16384) == 0) goto L61;
        boolean r6 = false;
    L63:
        if ((r60 & 32768) == 0) goto L65;
        String r18 = "";
    L67:
        if ((r60 & 65536) == 0) goto L69;
        String r19 = "";
    L71:
        if ((r60 & 131072) == 0) goto L73;
        String r20 = "";
    L75:
        if ((r60 & 262144) == 0) goto L77;
        String r21 = "";
    L79:
        if ((r60 & 524288) == 0) goto L81;
        int r22 = -1;
    L83:
        if ((r60 & 1048576) == 0) goto L85;
        String r23 = "";
    L87:
        if ((r60 & 2097152) == 0) goto L89;
        String r24 = "";
    L91:
        if ((r60 & 4194304) == 0) goto L93;
        String r25 = "";
    L95:
        if ((r60 & 8388608) == 0) goto L97;
        List r26 = r.m();
    L99:
        if ((r60 & 16777216) != 0) goto L103;
        r16 = r56;
    L103:
        if ((r60 & 33554432) == 0) goto L105;
        long r27 = 0;
    L107:
        if ((r60 & 67108864) == 0) goto L109;
        m r0 = null;
    L110:
        this(r1, r3, r5, r7, r8, r9, r10, r11, r12, r13, r14, r15, r2, r17, r6, r18, r19, r20, r21, r22, r23, r24, r25, r26, r16, r27, r0);
        return;
    L109:
        r0 = r59;
        goto L110
    L105:
        r27 = r57;
        goto L107
    L97:
        r26 = r55;
        goto L99
    L93:
        r25 = r54;
        goto L95
    L89:
        r24 = r53;
        goto L91
    L85:
        r23 = r52;
        goto L87
    L81:
        r22 = r51;
        goto L83
    L77:
        r21 = r50;
        goto L79
    L73:
        r20 = r49;
        goto L75
    L69:
        r19 = r48;
        goto L71
    L65:
        r18 = r47;
        goto L67
    L61:
        r6 = r46;
        goto L63
    L57:
        r4 = r45;
        goto L58
    L53:
        r2 = r44;
        goto L54
    L49:
        r15 = r43;
        goto L51
    L45:
        r14 = r42;
        goto L47
    L41:
        r13 = r41;
        goto L43
    L37:
        r12 = r40;
        goto L39
    L33:
        r11 = r39;
        goto L35
    L29:
        r10 = r38;
        goto L31
    L25:
        r9 = r37;
        goto L27
    L21:
        r8 = r36;
        goto L23
    L17:
        r7 = r35;
        goto L19
    L13:
        r5 = r33;
        goto L15
    L9:
        r3 = r32;
        goto L11
    L5:
        r1 = r31;
        goto L7
    }

    public HagoShareData(@NotNull Parcel r35) {
        Intrinsics.checkNotNullParameter(r35, "parcel");
        int r3 = r35.readInt();
        String r4 = r35.readString();
        long r5 = r35.readLong();
        int r7 = r35.readInt();
        String r8 = r35.readString();
        String r9 = r35.readString();
        String r10 = r35.readString();
        String r11 = r35.readString();
        String r12 = r35.readString();
        String r13 = r35.readString();
        if (r35.readByte() == 0) goto L5;
        boolean r0 = true;
    L6:
        String r15 = r35.readString();
        String r16 = r35.readString();
        if (r35.readByte() == 0) goto L9;
        boolean r17 = true;
    L11:
        if (r35.readByte() == 0) goto L13;
        boolean r18 = true;
    L14:
        boolean r14 = r0;
        this(r3, r4, r5, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r35.readString(), r35.readString(), r35.readString(), r35.readString(), r35.readInt(), r35.readString(), r35.readString(), null, null, 0, 0, null, 130023424, null);
        return;
    L13:
        r18 = false;
        goto L14
    L9:
        r17 = false;
        goto L11
    L5:
        r0 = false;
        goto L6
    }

    private HagoShareData(a r31) {
        this(r31.v(), r31.z(), r31.j(), r31.c(), r31.k(), r31.x(), r31.w(), r31.h(), r31.n(), r31.l(), r31.s(), r31.b(), r31.o(), r31.t(), r31.B(), r31.u(), r31.y(), r31.i(), r31.p(), r31.r(), r31.A(), r31.m(), r31.f(), r31.d(), r31.e(), r31.g(), r31.q());
    }

    public /* synthetic */ HagoShareData(a r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @JvmStatic
    @NotNull
    public static final HagoShareData build(int r15, int r16, @NotNull String r17, long r18, @NotNull String r20, @NotNull String r21, @NotNull String r22, @NotNull String r23, @NotNull String r24, @NotNull String r25, @NotNull String r26, @NotNull String r27, @NotNull Function1<? super a, Unit> r28) {
        return Companion.a(r15, r16, r17, r18, r20, r21, r22, r23, r24, r25, r26, r27, r28);
    }

    @JvmStatic
    @NotNull
    public static final HagoShareData build(int r12, @NotNull String r13, long r14, @NotNull String r16, @NotNull String r17, @NotNull String r18, @NotNull String r19, @NotNull String r20, @NotNull String r21, @NotNull Function1<? super a, Unit> r22) {
        return Companion.b(r12, r13, r14, r16, r17, r18, r19, r20, r21, r22);
    }

    @JvmStatic
    @NotNull
    public static final HagoShareData build(int r13, @NotNull String r14, long r15, @NotNull String r17, @NotNull String r18, @NotNull String r19, @NotNull String r20, @NotNull String r21, @NotNull String r22, @NotNull Function1<? super a, Unit> r23, int r24) {
        return Companion.c(r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final String getBtnText() {
        return this.btnText;
    }

    public final int getCardType() {
        return this.cardType;
    }

    @NotNull
    public final List<Long> getChannelMemberList() {
        return this.channelMemberList;
    }

    public final int getChannelMemberSize() {
        return this.channelMemberSize;
    }

    @NotNull
    public final String getChannelName() {
        return this.channelName;
    }

    public final long getChannelOwnerId() {
        return this.channelOwnerId;
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    @Nullable
    public final String getExtra() {
        return this.extra;
    }

    public final long getFromUid() {
        return this.fromUid;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getImage() {
        return this.image;
    }

    @Nullable
    public final String getInvitationCode() {
        return this.invitationCode;
    }

    @Nullable
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @Nullable
    public final String getPluginId() {
        return this.pluginId;
    }

    @Nullable
    public final String getReverse() {
        return this.reverse;
    }

    @Nullable
    public final m getSelectInterceptor() {
        return this.selectInterceptor;
    }

    public final int getSharePlatform() {
        return this.sharePlatform;
    }

    public final boolean getShowBtn() {
        return this.showBtn;
    }

    public final boolean getShowingDialog() {
        return this.showingDialog;
    }

    @Nullable
    public final String getSmallUrl() {
        return this.smallUrl;
    }

    public final int getSource() {
        return this.source;
    }

    @Nullable
    public final String getSubTitle() {
        return this.subTitle;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getToId() {
        return this.toId;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final String getVideo() {
        return this.video;
    }

    public final boolean isCircleIcon() {
        return this.isCircleIcon;
    }

    public final void setBtnText(@Nullable String r1) {
        this.btnText = r1;
    }

    public final void setChannelMemberList(@NotNull List<Long> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.channelMemberList = r2;
    }

    public final void setChannelMemberSize(int r1) {
        this.channelMemberSize = r1;
    }

    public final void setChannelName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.channelName = r2;
    }

    public final void setChannelOwnerId(long r1) {
        this.channelOwnerId = r1;
    }

    public final void setCircleIcon(boolean r1) {
        this.isCircleIcon = r1;
    }

    public final void setExtra(@Nullable String r1) {
        this.extra = r1;
    }

    public final void setId(@Nullable String r1) {
        this.id = r1;
    }

    public final void setInvitationCode(@Nullable String r1) {
        this.invitationCode = r1;
    }

    public final void setJumpUrl(@Nullable String r1) {
        this.jumpUrl = r1;
    }

    public final void setPluginId(@Nullable String r1) {
        this.pluginId = r1;
    }

    public final void setReverse(@Nullable String r1) {
        this.reverse = r1;
    }

    public final void setSelectInterceptor(@Nullable m r1) {
        this.selectInterceptor = r1;
    }

    public final void setSharePlatform(int r1) {
        this.sharePlatform = r1;
    }

    public final void setShowBtn(boolean r1) {
        this.showBtn = r1;
    }

    public final void setShowingDialog(boolean r1) {
        this.showingDialog = r1;
    }

    public final void setSmallUrl(@Nullable String r1) {
        this.smallUrl = r1;
    }

    public final void setToId(@Nullable String r1) {
        this.toId = r1;
    }

    public final void setVideo(@Nullable String r1) {
        this.video = r1;
    }

    @NotNull
    public String toString() {
        return "HagoShareData(source=" + this.source + ", type=" + this.type + ", fromUid=" + this.fromUid + ", cardType=" + this.cardType + ", id=" + this.id + ", title=" + this.title + ", subTitle=" + this.subTitle + ", content=" + this.content + ", jumpUrl=" + this.jumpUrl + ", image=" + this.image + ", showBtn=" + this.showBtn + ", btnText=" + this.btnText + ", pluginId=" + this.pluginId + ", showingDialog=" + this.showingDialog + ", isCircleIcon=" + this.isCircleIcon + ", smallUrl='" + this.smallUrl + "', selectInterceptor=" + this.selectInterceptor + "), sharePlatform=" + this.sharePlatform;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parcel");
        r3.writeInt(this.source);
        r3.writeString(this.type);
        r3.writeLong(this.fromUid);
        r3.writeInt(this.cardType);
        r3.writeString(this.id);
        r3.writeString(this.title);
        r3.writeString(this.subTitle);
        r3.writeString(this.content);
        r3.writeString(this.jumpUrl);
        r3.writeString(this.image);
        r3.writeByte(this.showBtn ? 1 : 0);
        r3.writeString(this.btnText);
        r3.writeString(this.pluginId);
        r3.writeByte(this.showingDialog ? 1 : 0);
        r3.writeByte(this.isCircleIcon ? 1 : 0);
        r3.writeString(this.smallUrl);
        r3.writeString(this.toId);
        r3.writeString(this.extra);
        r3.writeString(this.reverse);
        r3.writeInt(this.sharePlatform);
        r3.writeString(this.video);
        r3.writeString(this.invitationCode);
    }
}
