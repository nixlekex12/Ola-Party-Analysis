package com.yy.hiyo.bbs.bussiness.common;

import android.content.Context;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.postinfo.CommonPostItemInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.KtvSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class PostListPreloadHelper {

    @NotNull
    private final List<com.yy.hiyo.bbs.base.bean.e0> a;

    @NotNull
    private final String b;
    private int c;

    @NotNull
    private final kotlin.j d;

    /* JADX WARN: Multi-variable type inference failed */
    public PostListPreloadHelper(@NotNull List<? extends com.yy.hiyo.bbs.base.bean.e0> r2) {
        Intrinsics.checkNotNullParameter(r2, "mDataList");
        this.a = r2;
        this.b = "PostListPreloadHelper";
        this.d = kotlin.k.b(new PostListPreloadHelper$mPreloadNum$2(this));
    }

    public static final /* synthetic */ String a(PostListPreloadHelper r0) {
        return r0.b;
    }

    private final int b() {
        return ((Number) this.d.getValue()).intValue();
    }

    private final void d(com.yy.hiyo.bbs.base.bean.sectioninfo.m r10) {
        ArrayList<PostImage> r0 = r10.a();
        if (r0 == null) goto L27;
        int r1 = r0.size();
        int r3 = 0;
    L5:
        if (r3 >= r1) goto L32;
        String r4 = r0.get(r3).getMThumbnail();
        if (r4 == null) goto L26;
        ArrayList<com.yy.weight.span.d> r5 = r10.c();
        if (r5 == null) goto L11;
        int r6 = r5.size();
    L12:
        if (r6 <= r3) goto L26;
        Context r7 = com.yy.base.g.b;
        ArrayList<com.yy.weight.span.d> r8 = r10.c();
        if (r8 == null) goto L18;
        com.yy.weight.span.d r9 = r8.get(r3);
        if (r9 == null) goto L18;
        int r11 = r9.a;
    L19:
        int r12 = com.yy.base.imageloader.o.s(r11, true);
        ArrayList<com.yy.weight.span.d> r13 = r10.c();
        if (r13 == null) goto L24;
        com.yy.weight.span.d r14 = r13.get(r3);
        if (r14 == null) goto L24;
        int r15 = r14.b;
    L25:
        com.yy.base.imageloader.g.g0(r7, r4, r12, com.yy.base.imageloader.o.s(r15, true));
        com.yy.base.logger.m.l(this.b, "preloadimageurl " + r4, new Object[0]);
    L24:
        r15 = 0;
    L18:
        r11 = 0;
        goto L19
    L11:
        r6 = 0;
    L26:
        r3 = r3 + 1;
        goto L5
    L32:
        return;
    }

    public final void c(int r1) {
        this.c = r1;
        e(r1);
    }

    public final void e(int r12) {
        int r0 = this.c;
        if (r0 <= r12) goto L5;
        r12 = r0 + 1;
    L5:
        int r1 = Math.min(this.a.size() - r12, b());
        if (r1 > 0) goto L8;
        return;
    L8:
        int r2 = this.a.size();
        int r4 = 0;
    L9:
        if (r12 >= r2) goto L54;
        if (r12 < 0) goto L53;
        if (r12 >= this.a.size()) goto L53;
        com.yy.hiyo.bbs.base.bean.e0 r5 = this.a.get(r12);
        if ((r5 instanceof CommonPostItemInfo) == false) goto L41;
        CommonPostItemInfo r6 = (CommonPostItemInfo) r5;
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r7 = r6.getImageSection();
        if (r7 == null) goto L18;
        d(r7);
        boolean r8 = true;
    L19:
        VideoSectionInfo r9 = r6.getVideoSection();
        if (r9 == null) goto L35;
        String r10 = r9.getMBlurSnapUrl();
        if (r10 == null) goto L24;
        com.yy.base.imageloader.g.f0(com.yy.base.g.b, r10);
        r8 = true;
    L24:
        String r11 = r9.getMSnapThumbnail();
        if (r11 == null) goto L35;
        Context r13 = com.yy.base.g.b;
        com.yy.weight.span.d r14 = r9.getMVideoSize();
        if (r14 == null) goto L29;
        int r15 = r14.a;
    L30:
        int r16 = com.yy.base.imageloader.o.s(r15, true);
        com.yy.weight.span.d r17 = r9.getMVideoSize();
        if (r17 == null) goto L33;
        int r18 = r17.b;
    L34:
        com.yy.base.imageloader.g.g0(r13, r11, r16, com.yy.base.imageloader.o.s(r18, true));
        r8 = true;
        goto L35
    L33:
        r18 = 0;
        goto L34
    L29:
        r15 = 0;
    L35:
        KtvSectionInfo r19 = r6.getKtvSection();
        if (r19 == null) goto L47;
        String r20 = r19.getMCoverThumbnail();
        if (r20 == null) goto L47;
        com.yy.base.imageloader.g.f0(com.yy.base.g.b, r20);
        r8 = true;
    L47:
        if (r8 == false) goto L53;
        r4 = r4 + 1;
        if (r4 < r1) goto L53;
        if (r12 <= this.c) goto L54;
        this.c = r12;
        goto L54
    L18:
        r8 = false;
        goto L19
    L41:
        if ((r5 instanceof com.yy.hiyo.bbs.bussiness.tag.bean.y) == false) goto L46;
        com.yy.hiyo.bbs.bussiness.tag.bean.y r21 = (com.yy.hiyo.bbs.bussiness.tag.bean.y) r5;
        r8 = !r21.b().isEmpty();
        Iterator<T> r22 = r21.b().iterator();
    L44:
        if (r22.hasNext() == false) goto L47;
        TagBean r23 = (TagBean) r22.next();
        com.yy.base.imageloader.g.f0(com.yy.base.g.b, r23.getMImage() + r21.a());
        goto L44
    L46:
        r8 = false;
    L53:
        r12 = r12 + 1;
    L54:
        if (r4 < r1) goto L56;
        return;
    L56:
        if (r2 <= this.c) goto L67;
        this.c = r2;
        return;
    }

    public final void f() {
        this.c = 0;
    }
}
