package com.yy.hiyo.bbs.bussiness.post.postitem.view;

import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.KtvSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.post.postitem.view.a$a, reason: collision with other inner class name */
    public static final class C1110a {
        public static void A(@NotNull a r0) {
        }

        public static boolean B(@NotNull a r0) {
            return false;
        }

        public static void a(@NotNull a r0, @NotNull BasePostInfo r1) {
            Intrinsics.checkNotNullParameter(r1, "info");
        }

        public static void b(@NotNull a r0, long r1) {
        }

        public static void c(@NotNull a r0) {
        }

        public static void d(@NotNull a r0, @NotNull com.yy.hiyo.bbs.base.bean.sectioninfo.a r1) {
            Intrinsics.checkNotNullParameter(r1, "info");
        }

        public static void e(@NotNull a r0, @Nullable String r1) {
        }

        public static void f(@NotNull a r0, @NotNull com.yy.hiyo.bbs.base.bean.sectioninfo.a r1) {
            Intrinsics.checkNotNullParameter(r1, "info");
        }

        public static void g(@NotNull a r0) {
        }

        public static void h(@NotNull a r0) {
        }

        public static void i(@NotNull a r0, @NotNull VideoSectionInfo r1) {
            Intrinsics.checkNotNullParameter(r1, "info");
        }

        public static void j(@NotNull a r0, int r1, @NotNull PostImage r2) {
            Intrinsics.checkNotNullParameter(r2, "postImage");
        }

        public static void k(@NotNull a r0) {
        }

        public static void l(@NotNull a r0) {
        }

        public static void m(@NotNull a r0) {
        }

        public static void n(@NotNull a r0, @NotNull String r1) {
            Intrinsics.checkNotNullParameter(r1, "activityId");
        }

        public static void o(@NotNull a r0) {
        }

        public static void p(@NotNull a r0, @NotNull com.yy.hiyo.bbs.base.bean.sectioninfo.a r1) {
            Intrinsics.checkNotNullParameter(r1, "info");
        }

        public static void q(@NotNull a r0) {
        }

        public static void r(@NotNull a r0) {
        }

        public static void s(@NotNull a r0) {
        }

        public static void t(@NotNull a r0) {
        }

        public static void u(@NotNull a r0) {
        }

        public static void v(@NotNull a r0) {
        }

        public static void w(@NotNull a r0) {
        }

        public static void x(@NotNull a r0, @NotNull VideoSectionInfo r1) {
            Intrinsics.checkNotNullParameter(r1, "info");
        }

        public static void y(@NotNull a r0) {
        }

        public static void z(@NotNull a r0) {
        }
    }

    void A2();

    void B8();

    void C5(@Nullable KtvSectionInfo r1);

    void F2();

    void Fe();

    void Gb();

    void I5();

    void J9();

    void Ja();

    void K7();

    void Kd();

    int Md();

    void O2();

    void O7(@NotNull com.yy.hiyo.bbs.base.bean.sectioninfo.a r1);

    void Pd();

    void Pe();

    void Re(long r1);

    void T1(@Nullable KtvSectionInfo r1);

    void Ua();

    void W5(@NotNull VideoSectionInfo r1);

    void Yc(@NotNull com.yy.hiyo.bbs.base.bean.sectioninfo.a r1);

    void c0();

    void da();

    @Nullable
    BasePostInfo g4();

    int getPostDetailFrom();

    void h6(@NotNull VideoSectionInfo r1);

    void h8();

    void hb();

    void l3();

    void m6(@NotNull String r1);

    void mb(@NotNull BasePostInfo r1);

    void n6();

    void ob();

    boolean pa();

    void pb(@Nullable String r1);

    void q6(int r1, @NotNull PostImage r2);

    void q9();

    void s9();

    void u4(@NotNull com.yy.hiyo.bbs.base.bean.sectioninfo.a r1);

    void u7();

    void y7(@Nullable KtvSectionInfo r1);
}
