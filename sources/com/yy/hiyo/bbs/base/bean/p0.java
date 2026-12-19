package com.yy.hiyo.bbs.base.bean;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.hiyo.bbs.base.bean.sectioninfo.TextSectionInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class p0 {

    @NotNull
    public static final b j = null;

    @NotNull
    private String a;

    @NotNull
    private String b;

    @NotNull
    private String c;
    private long d;

    @NotNull
    private String e;

    @Nullable
    private TextSectionInfo f;
    private int g;

    @NotNull
    private final String h;

    @Nullable
    private m0 i;

    @SourceDebugExtension
    public static final class a {

        @NotNull
        private String a;

        @NotNull
        private String b;

        @NotNull
        private String c;
        private long d;

        @NotNull
        private String e;

        @Nullable
        private TextSectionInfo f;
        private int g;

        @NotNull
        private String h;

        @Nullable
        private m0 i;

        public a() {
            this.a = "";
            this.b = "";
            this.c = "";
            this.e = "";
            this.h = "";
        }

        @NotNull
        public final a a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "id");
            this.h = r2;
            return this;
        }

        @NotNull
        public final p0 b() {
            return new p0(this, null);
        }

        @NotNull
        public final a c(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "id");
            this.c = r2;
            return this;
        }

        @NotNull
        public final a d(@Nullable m0 r1) {
            this.i = r1;
            return this;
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
        public final m0 g() {
            return this.i;
        }

        @NotNull
        public final String h() {
            return this.b;
        }

        public final int i() {
            return this.g;
        }

        @NotNull
        public final String j() {
            return this.a;
        }

        public final long k() {
            return this.d;
        }

        @Nullable
        public final TextSectionInfo l() {
            return this.f;
        }

        @NotNull
        public final a m(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "id");
            this.b = r2;
            return this;
        }

        @NotNull
        public final a n(int r1) {
            this.g = r1;
            return this;
        }

        @NotNull
        public final a o(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "id");
            this.a = r2;
            return this;
        }

        @NotNull
        public final a p(long r2, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "nick");
            this.d = r2;
            this.e = r4;
            return this;
        }

        @NotNull
        public final a q(@NotNull String r6, @NotNull List<com.yy.hiyo.bbs.base.bean.a> r7, int r8) {
            Intrinsics.checkNotNullParameter(r6, "text");
            Intrinsics.checkNotNullParameter(r7, "atUserInfoList");
            TextSectionInfo r0 = new TextSectionInfo();
            r0.setMTxt(r6);
            r0.setMLength(Integer.valueOf(r6.length()));
            ArrayList<Long> r9 = new ArrayList();
            ArrayList<String> r1 = new ArrayList();
            ArrayList<Integer> r2 = new ArrayList();
            r0.setMAtType(Integer.valueOf(r8));
            Iterator<T> r10 = r7.iterator();
        L4:
            if (r10.hasNext() == false) goto L8;
            com.yy.hiyo.bbs.base.bean.a r11 = (com.yy.hiyo.bbs.base.bean.a) r10.next();
            if (r11.a() == null) goto L4;
            r9.add(Long.valueOf(r11.c()));
            r1.add(r11.b());
            Integer r12 = r11.a();
            Intrinsics.e(r12);
            r2.add(r12);
            goto L4
        L8:
            r0.setMMentionedUidList(r9);
            r0.setMMentionedList(r1);
            r0.setMMentionedIndexList(r2);
            this.f = r0;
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
        j = new b(null);
    }

    private p0(a r3) {
        this.a = "";
        this.b = "";
        this.c = "";
        this.e = "";
        this.a = r3.j();
        this.b = r3.h();
        this.c = r3.f();
        this.d = r3.k();
        this.f = r3.l();
        this.g = r3.i();
        this.h = CommonExtensionsKt.A(r3.e());
        this.i = r3.g();
    }

    public /* synthetic */ p0(a r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    @Nullable
    public final m0 b() {
        return this.i;
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    public final int d() {
        return this.g;
    }

    @NotNull
    public final String e() {
        return this.a;
    }

    @NotNull
    public final String f() {
        return this.e;
    }

    public final long g() {
        return this.d;
    }

    @Nullable
    public final TextSectionInfo h() {
        return this.f;
    }

    @NotNull
    public String toString() {
        return "PostReplyData(mRootPostId='" + this.a + "', mParentPostId='" + this.b + "', mCommentPostId='" + this.c + "', mTargetUid=" + this.d + ", mTargetNick='" + this.e + "', mTextSection=" + this.f + ", mPostType=" + this.g + ')';
    }
}
