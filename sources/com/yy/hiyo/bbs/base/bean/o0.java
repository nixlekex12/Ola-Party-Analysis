package com.yy.hiyo.bbs.base.bean;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.hiyo.bbs.base.bean.sectioninfo.KtvSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.TextSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class o0 {

    @NotNull
    public static final b t = null;

    @NotNull
    private final String a;

    @Nullable
    private final TextSectionInfo b;

    @Nullable
    private final com.yy.hiyo.bbs.base.bean.sectioninfo.m c;

    @Nullable
    private final VideoSectionInfo d;

    @Nullable
    private final KtvSectionInfo e;

    @Nullable
    private final com.yy.hiyo.bbs.base.bean.sectioninfo.a f;

    @Nullable
    private final com.yy.hiyo.bbs.base.bean.sectioninfo.d g;

    @Nullable
    private final ArrayList<TagBean> h;

    @NotNull
    private final HashMap<Integer, com.yy.hiyo.bbs.base.bean.sectioninfo.b> i;
    private float j;
    private float k;

    @NotNull
    private String l;

    @NotNull
    private ArrayList<String> m;
    private int n;
    private int o;

    @NotNull
    private ArrayList<com.yy.hiyo.bbs.base.bean.a> p;
    private int q;
    private int r;

    @NotNull
    private final String s;

    @SourceDebugExtension
    public static final class a {

        @Nullable
        private TextSectionInfo a;

        @Nullable
        private com.yy.hiyo.bbs.base.bean.sectioninfo.m b;

        @Nullable
        private VideoSectionInfo c;

        @Nullable
        private KtvSectionInfo d;

        @Nullable
        private com.yy.hiyo.bbs.base.bean.sectioninfo.a e;

        @Nullable
        private com.yy.hiyo.bbs.base.bean.sectioninfo.d f;

        @NotNull
        private final HashMap<Integer, com.yy.hiyo.bbs.base.bean.sectioninfo.b> g;

        @NotNull
        private ArrayList<TagBean> h;
        private float i;
        private float j;

        @NotNull
        private String k;

        @NotNull
        private ArrayList<String> l;

        @NotNull
        private String m;
        private int n;

        @NotNull
        private ArrayList<com.yy.hiyo.bbs.base.bean.a> o;
        private int p;
        private int q;
        private int r;

        @NotNull
        private String s;

        public a() {
            this.g = new HashMap(4);
            this.h = new ArrayList(1);
            this.k = "";
            this.l = new ArrayList();
            this.m = "";
            this.o = new ArrayList();
            this.s = "";
        }

        @NotNull
        public final a A(float r1, float r2, @Nullable String r3) {
            this.i = r1;
            this.j = r2;
            if (r3 != null) goto L5;
            r3 = "";
        L5:
            this.k = r3;
            return this;
        }

        @NotNull
        public final a B(int r1) {
            this.q = r1;
            return this;
        }

        @NotNull
        public final a C(@NotNull ArrayList<com.yy.hiyo.bbs.base.bean.a> r2) {
            Intrinsics.checkNotNullParameter(r2, "mentionUserList");
            this.o = r2;
            return this;
        }

        @NotNull
        public final a D(int r1) {
            this.r = r1;
            return this;
        }

        public final void E(int r1) {
            this.p = r1;
        }

        @NotNull
        public final a F(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "cid");
            this.s = r2;
            return this;
        }

        @NotNull
        public final a G(int r1) {
            this.n = r1;
            return this;
        }

        @NotNull
        public final a H(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7, int r8, @NotNull String r9, @NotNull String r10, @NotNull String r11, boolean r12) {
            Intrinsics.checkNotNullParameter(r2, "id");
            Intrinsics.checkNotNullParameter(r3, "text");
            Intrinsics.checkNotNullParameter(r4, "desc");
            Intrinsics.checkNotNullParameter(r5, "aid");
            Intrinsics.checkNotNullParameter(r6, "jumpUrl");
            Intrinsics.checkNotNullParameter(r7, "gid");
            Intrinsics.checkNotNullParameter(r9, "activityId");
            Intrinsics.checkNotNullParameter(r10, "activityName");
            Intrinsics.checkNotNullParameter(r11, "activityUrl");
            TagBean r13 = TagBean.Companion.a().Y(r2).o0(r3).l(r4).e(r5).g0(r6).V(r7).t0(r8).b(r9).d(r10).c(r11).b0(r12).h();
            this.h.add(r13);
            return this;
        }

        @NotNull
        public final a I(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull String r8, @NotNull String r9, @NotNull String r10, boolean r11) {
            Intrinsics.checkNotNullParameter(r2, "id");
            Intrinsics.checkNotNullParameter(r3, "text");
            Intrinsics.checkNotNullParameter(r4, "desc");
            Intrinsics.checkNotNullParameter(r5, "aid");
            Intrinsics.checkNotNullParameter(r6, "jumpUrl");
            Intrinsics.checkNotNullParameter(r7, "gid");
            Intrinsics.checkNotNullParameter(r8, "activityId");
            Intrinsics.checkNotNullParameter(r9, "activityName");
            Intrinsics.checkNotNullParameter(r10, "activityUrl");
            TagBean r12 = TagBean.Companion.a().Y(r2).o0(r3).l(r4).e(r5).g0(r6).V(r7).b(r8).d(r9).c(r10).b0(r11).h();
            this.h.add(r12);
            return this;
        }

        @NotNull
        public final a J(@NotNull String r6, @Nullable List<com.yy.hiyo.bbs.base.bean.a> r7, int r8) {
            Intrinsics.checkNotNullParameter(r6, "text");
            TextSectionInfo r0 = new TextSectionInfo();
            r0.setMTxt(r6);
            r0.setMLength(Integer.valueOf(r6.length()));
            r0.setMAtType(Integer.valueOf(r8));
            this.a = r0;
            ArrayList<Long> r9 = new ArrayList();
            ArrayList<String> r1 = new ArrayList();
            ArrayList<Integer> r2 = new ArrayList();
            r0.setMAtType(Integer.valueOf(r8));
            if (r7 == null) goto L10;
            Iterator<T> r10 = r7.iterator();
        L6:
            if (r10.hasNext() == false) goto L10;
            com.yy.hiyo.bbs.base.bean.a r11 = (com.yy.hiyo.bbs.base.bean.a) r10.next();
            if (r11.a() == null) goto L6;
            r9.add(Long.valueOf(r11.c()));
            r1.add(r11.b());
            Integer r12 = r11.a();
            Intrinsics.e(r12);
            r2.add(r12);
        L10:
            r0.setMMentionedUidList(r9);
            r0.setMMentionedList(r1);
            r0.setMMentionedIndexList(r2);
            this.g.put(1, r0);
            return this;
        }

        @NotNull
        public final a K(@NotNull VideoSectionInfo r3) {
            Intrinsics.checkNotNullParameter(r3, "video");
            this.c = r3;
            this.g.put(3, r3);
            return this;
        }

        @NotNull
        public final a a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "activityId");
            this.m = r2;
            return this;
        }

        @NotNull
        public final a b(@Nullable String r2, @Nullable TagBean r3) {
            if (com.yy.base.utils.r.e(r2) == true) goto L10;
            if (r3 == null) goto L6;
            String r0 = r3.getMJumpUrl();
        L8:
            if (com.yy.base.utils.r.e(r0) == true) goto L10;
            com.yy.hiyo.bbs.base.bean.sectioninfo.a r1 = new com.yy.hiyo.bbs.base.bean.sectioninfo.a();
            Intrinsics.e(r2);
            r1.h(r2);
            r1.k(4);
            Intrinsics.e(r3);
            r1.i(r3.getMJumpUrl());
            this.e = r1;
            this.g.put(7, r1);
            goto L10
        L6:
            r0 = null;
        L10:
            return this;
        }

        @NotNull
        public final o0 c() {
            return new o0(this, null);
        }

        @NotNull
        public final a d(@NotNull ArrayList<String> r2) {
            Intrinsics.checkNotNullParameter(r2, "cidList");
            this.l = r2;
            return this;
        }

        @NotNull
        public final a e(@NotNull com.yy.hiyo.bbs.base.bean.sectioninfo.a r3) {
            Intrinsics.checkNotNullParameter(r3, "banner");
            this.e = r3;
            this.g.put(7, r3);
            return this;
        }

        @NotNull
        public final String f() {
            return this.m;
        }

        @Nullable
        public final com.yy.hiyo.bbs.base.bean.sectioninfo.a g() {
            return this.e;
        }

        @NotNull
        public final ArrayList<String> h() {
            return this.l;
        }

        @Nullable
        public final com.yy.hiyo.bbs.base.bean.sectioninfo.d i() {
            return this.f;
        }

        @Nullable
        public final com.yy.hiyo.bbs.base.bean.sectioninfo.m j() {
            return this.b;
        }

        @Nullable
        public final KtvSectionInfo k() {
            return this.d;
        }

        public final float l() {
            return this.j;
        }

        public final float m() {
            return this.i;
        }

        @NotNull
        public final String n() {
            return this.k;
        }

        public final int o() {
            return this.q;
        }

        @NotNull
        public final ArrayList<com.yy.hiyo.bbs.base.bean.a> p() {
            return this.o;
        }

        public final int q() {
            return this.r;
        }

        public final int r() {
            return this.p;
        }

        @NotNull
        public final HashMap<Integer, com.yy.hiyo.bbs.base.bean.sectioninfo.b> s() {
            return this.g;
        }

        @NotNull
        public final String t() {
            return this.s;
        }

        public final int u() {
            return this.n;
        }

        @NotNull
        public final ArrayList<TagBean> v() {
            return this.h;
        }

        @Nullable
        public final TextSectionInfo w() {
            return this.a;
        }

        @Nullable
        public final VideoSectionInfo x() {
            return this.c;
        }

        @NotNull
        public final a y(@NotNull List<PostImage> r3) {
            Intrinsics.checkNotNullParameter(r3, "imageList");
            com.yy.hiyo.bbs.base.bean.sectioninfo.m r0 = new com.yy.hiyo.bbs.base.bean.sectioninfo.m();
            r0.d(new ArrayList(r3));
            this.b = r0;
            this.g.put(2, r0);
            return this;
        }

        @NotNull
        public final a z(@NotNull KtvSectionInfo r3) {
            Intrinsics.checkNotNullParameter(r3, "ktv");
            this.d = r3;
            this.g.put(5, r3);
            return this;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final a a() {
            return new a();
        }
    }

    static {
        t = new b(null);
    }

    private o0(a r2) {
        this.l = "";
        this.m = new ArrayList();
        this.p = new ArrayList();
        this.q = 1;
        this.b = r2.w();
        this.c = r2.j();
        this.d = r2.x();
        this.e = r2.k();
        this.i = r2.s();
        this.h = r2.v();
        this.j = r2.m();
        this.k = r2.l();
        this.l = r2.n();
        this.n = r2.u();
        this.a = CommonExtensionsKt.A(r2.f());
        this.m = r2.h();
        this.p = r2.p();
        this.o = r2.o();
        this.q = r2.r();
        this.f = r2.g();
        this.r = r2.q();
        this.g = r2.i();
        this.s = r2.t();
    }

    public /* synthetic */ o0(a r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @JvmStatic
    @NotNull
    public static final a r() {
        return t.a();
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @Nullable
    public final com.yy.hiyo.bbs.base.bean.sectioninfo.a b() {
        return this.f;
    }

    @NotNull
    public final ArrayList<String> c() {
        return this.m;
    }

    @Nullable
    public final com.yy.hiyo.bbs.base.bean.sectioninfo.d d() {
        return this.g;
    }

    @Nullable
    public final com.yy.hiyo.bbs.base.bean.sectioninfo.m e() {
        return this.c;
    }

    @Nullable
    public final KtvSectionInfo f() {
        return this.e;
    }

    public final float g() {
        return this.k;
    }

    public final float h() {
        return this.j;
    }

    @NotNull
    public final String i() {
        return this.l;
    }

    public final int j() {
        return this.r;
    }

    public final int k() {
        return this.q;
    }

    @NotNull
    public final HashMap<Integer, com.yy.hiyo.bbs.base.bean.sectioninfo.b> l() {
        return this.i;
    }

    @NotNull
    public final String m() {
        return this.s;
    }

    public final int n() {
        return this.n;
    }

    @Nullable
    public final ArrayList<TagBean> o() {
        return this.h;
    }

    @Nullable
    public final TextSectionInfo p() {
        return this.b;
    }

    @Nullable
    public final VideoSectionInfo q() {
        return this.d;
    }
}
