package com.yy.hiyo.im;

import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.KtvSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.TextSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    @NotNull
    public static final i a = null;

    static {
        a = new i();
    }

    private i() {
    }

    @Nullable
    public final h a(@Nullable BasePostInfo r8) {
        h r0 = new h();
        String r1 = null;
        String r2 = null;
        r2 = null;
        String r3 = null;
        r3 = null;
        String r4 = null;
        r4 = null;
        String r5 = null;
        r5 = null;
        Long r6 = null;
        r1 = null;
        if (r8 == null) goto L5;
        String r7 = r8.getCreatorAvatar();
    L6:
        r0.j(r7);
        int r9 = com.yy.hiyo.bbs.base.s.a.a(r8);
        if (r9 == 1) goto L147;
        String r10 = "";
        boolean r11 = false;
        if (r9 != 2) goto L11;
        r0.o(2);
        if (r8 == null) goto L124;
        String r12 = r8.getPostId();
    L125:
        r0.n(r12);
        if (r8 == null) goto L128;
        r6 = r8.getCreateTime();
    L128:
        r0.p(r6);
        if (r8 == null) goto L131;
        boolean r13 = r8.getLiked();
    L132:
        r0.m(r13);
        if (r8 == null) goto L138;
        String r14 = r8.getToken();
        if (r14 == null) goto L138;
        r10 = r14;
    L138:
        r0.q(r10);
        if (r8 == null) goto L161;
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r15 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.d(r8);
        if (r15 == null) goto L161;
        ArrayList<PostImage> r16 = r15.a();
        if (r16 == null) goto L161;
        if (r16.size() <= 0) goto L161;
    L120:
        r0.k(r16.get(0).getMUrl());
        r0.l(r16.size());
    L161:
        return r0;
    L131:
        r13 = false;
        goto L132
    L124:
        r12 = null;
        goto L125
    L11:
        if (r9 != 3) goto L13;
        r0.o(2);
        if (r8 == null) goto L92;
        String r17 = r8.getPostId();
    L93:
        r0.n(r17);
        if (r8 == null) goto L96;
        Long r18 = r8.getCreateTime();
    L97:
        r0.p(r18);
        if (r8 == null) goto L102;
        TextSectionInfo r19 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.h(r8);
        if (r19 == null) goto L102;
        r5 = r19.getMTxt();
    L102:
        r0.i(r5);
        if (r8 == null) goto L105;
        boolean r20 = r8.getLiked();
    L106:
        r0.m(r20);
        if (r8 == null) goto L112;
        String r21 = r8.getToken();
        if (r21 == null) goto L112;
        r10 = r21;
    L112:
        r0.q(r10);
        if (r8 == null) goto L161;
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r22 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.d(r8);
        if (r22 == null) goto L161;
        r16 = r22.a();
        if (r16 == null) goto L161;
        if (r16.size() <= 0) goto L161;
    L105:
        r20 = false;
        goto L106
    L96:
        r18 = null;
        goto L97
    L92:
        r17 = null;
        goto L93
    L13:
        if (r9 != 4) goto L15;
        r0.o(3);
        if (r8 == null) goto L69;
        String r23 = r8.getPostId();
    L70:
        r0.n(r23);
        if (r8 == null) goto L73;
        Long r24 = r8.getCreateTime();
    L74:
        r0.p(r24);
        if (r8 == null) goto L79;
        VideoSectionInfo r25 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.i(r8);
        if (r25 == null) goto L79;
        r4 = r25.getMSnap();
    L79:
        r0.k(r4);
        if (r8 == null) goto L82;
        r11 = r8.getLiked();
    L82:
        r0.m(r11);
        if (r8 == null) goto L88;
        String r26 = r8.getToken();
        if (r26 == null) goto L88;
    L87:
        r10 = r26;
    L88:
        r0.q(r10);
        goto L161
    L73:
        r24 = null;
        goto L74
    L69:
        r23 = null;
        goto L70
    L15:
        if (r9 != 5) goto L17;
        r0.o(3);
        if (r8 == null) goto L42;
        String r27 = r8.getPostId();
    L43:
        r0.n(r27);
        if (r8 == null) goto L46;
        Long r28 = r8.getCreateTime();
    L47:
        r0.p(r28);
        if (r8 == null) goto L52;
        TextSectionInfo r29 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.h(r8);
        if (r29 == null) goto L52;
        String r30 = r29.getMTxt();
    L53:
        r0.i(r30);
        if (r8 == null) goto L58;
        VideoSectionInfo r31 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.i(r8);
        if (r31 == null) goto L58;
        r3 = r31.getMSnap();
    L58:
        r0.k(r3);
        if (r8 == null) goto L61;
        r11 = r8.getLiked();
    L61:
        r0.m(r11);
        if (r8 == null) goto L88;
        r26 = r8.getToken();
        if (r26 != null) goto L87;
    L52:
        r30 = null;
        goto L53
    L46:
        r28 = null;
        goto L47
    L42:
        r27 = null;
        goto L43
    L17:
        if (r9 == 17) goto L19;
        return null;
    L19:
        r0.o(3);
        if (r8 == null) goto L22;
        String r32 = r8.getPostId();
    L23:
        r0.n(r32);
        if (r8 == null) goto L26;
        Long r33 = r8.getCreateTime();
    L27:
        r0.p(r33);
        if (r8 == null) goto L32;
        TextSectionInfo r34 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.h(r8);
        if (r34 == null) goto L32;
        String r35 = r34.getMTxt();
    L33:
        r0.i(r35);
        if (r8 == null) goto L38;
        KtvSectionInfo r36 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.e(r8);
        if (r36 == null) goto L38;
        r2 = r36.getMCoverUrl();
    L38:
        r0.k(r2);
    L32:
        r35 = null;
        goto L33
    L26:
        r33 = null;
        goto L27
    L22:
        r32 = null;
        goto L23
    L147:
        r0.o(1);
        if (r8 == null) goto L150;
        String r37 = r8.getPostId();
    L151:
        r0.n(r37);
        if (r8 == null) goto L154;
        Long r38 = r8.getCreateTime();
    L155:
        r0.p(r38);
        if (r8 == null) goto L160;
        TextSectionInfo r39 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.h(r8);
        if (r39 == null) goto L160;
        r1 = r39.getMTxt();
    L160:
        r0.i(r1);
        goto L161
    L154:
        r38 = null;
        goto L155
    L150:
        r37 = null;
        goto L151
    L5:
        r7 = null;
        goto L6
    }
}
