package com.yy.hiyo.bbs.bussiness.videolist;

import com.squareup.wire.AndroidMessage;
import com.yy.hiyo.bbs.base.bean.TagBean;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.game.UserData;
import net.ihago.bbs.srv.game.VideoData;
import net.ihago.bbs.srv.mgr.GetGameVideoPageReq;
import net.ihago.bbs.srv.mgr.GetGameVideoPageRes;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class f {

    @NotNull
    public static final a c = null;

    @NotNull
    private Page a;

    @Nullable
    private g b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<GetGameVideoPageRes> {
        final /* synthetic */ long g;
        final /* synthetic */ f h;
        final /* synthetic */ boolean i;
        final /* synthetic */ com.yy.hiyo.bbs.bussiness.videolist.a j;

        b(long r1, f r3, boolean r4, com.yy.hiyo.bbs.bussiness.videolist.a r5) {
            this.g = r1;
            this.h = r3;
            this.i = r4;
            this.j = r5;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetGameVideoPageRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            com.yy.base.logger.m.l("VideoListModel", "requestVideoList, uid=" + this.g + ", onError, code=" + r5 + ", msg=" + r4, new Object[0]);
            com.yy.hiyo.bbs.bussiness.videolist.a r0 = this.j;
            if (r0 == null) goto L6;
            r0.onFailed(r5, r4);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetGameVideoPageRes) r1, r2, r4);
        }

        public void x(@NotNull GetGameVideoPageRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            super.w(r5, r6, r8);
            boolean r1 = false;
            com.yy.base.logger.m.l("VideoListModel", "requestVideoList, uid=" + this.g + ", onResponse, code=" + r6 + ", msg=" + r8 + ", rankCount=" + r5.rank.size() + ", videoCount=" + r5.list.size(), new Object[0]);
            if (com.yy.hiyo.proto.r.u(r6) == false) goto L18;
            g r7 = f.c(this.h, this.g, r5);
            if (this.i == false) goto L7;
            f.e(this.h, r7);
        L12:
            f r9 = this.h;
            Page r10 = r5.page;
            Intrinsics.checkNotNullExpressionValue(r10, "res.page");
            f.d(r9, r10);
            g r11 = f.b(this.h);
            Intrinsics.e(r11);
            Long r12 = f.a(this.h).offset;
            Intrinsics.checkNotNullExpressionValue(r12, "mPage.offset");
            long r13 = r12.longValue();
            Long r14 = f.a(this.h).total;
            Intrinsics.checkNotNullExpressionValue(r14, "mPage.total");
            if (r13 >= r14.longValue()) goto L15;
            r1 = true;
        L15:
            r11.k(r1);
            com.yy.hiyo.bbs.bussiness.videolist.a r15 = this.j;
            if (r15 == null) goto L22;
            g r16 = f.b(this.h);
            Intrinsics.e(r16);
            r15.a(r16);
            return;
        L22:
            return;
        L7:
            g r17 = f.b(this.h);
            if (r17 == null) goto L12;
            List<g.b> r18 = r17.i();
            if (r18 == null) goto L12;
            r18.addAll(r7.i());
            goto L12
        L18:
            com.yy.hiyo.bbs.bussiness.videolist.a r19 = this.j;
            if (r19 == null) goto L24;
            r19.onFailed((int) r6, r8);
            return;
        }
    }

    static {
        c = new a(null);
    }

    public f() {
        this.a = f();
    }

    public static final /* synthetic */ Page a(f r0) {
        return r0.a;
    }

    public static final /* synthetic */ g b(f r0) {
        return r0.b;
    }

    public static final /* synthetic */ g c(f r0, long r1, GetGameVideoPageRes r3) {
        return r0.h(r1, r3);
    }

    public static final /* synthetic */ void d(f r0, Page r1) {
        r0.a = r1;
    }

    public static final /* synthetic */ void e(f r0, g r1) {
        r0.b = r1;
    }

    private final Page f() {
        Page r0 = new Page.Builder().snap(0L).offset(0L).build();
        Intrinsics.checkNotNullExpressionValue(r0, "Builder().snap(0L).offset(0L).build()");
        return r0;
    }

    private final g h(long r7, GetGameVideoPageRes r9) {
        g r0 = new g(r7);
        String r8 = r9.user.avatar;
        Intrinsics.checkNotNullExpressionValue(r8, "res.user.avatar");
        r0.j(r8);
        String r10 = r9.user.nick;
        Intrinsics.checkNotNullExpressionValue(r10, "res.user.nick");
        r0.m(r10);
        TagBean.a r11 = TagBean.Companion.a();
        String r12 = r9.tag.gid;
        Intrinsics.checkNotNullExpressionValue(r12, "res.tag.gid");
        TagBean.a r13 = r11.V(r12);
        String r14 = r9.tag.tid;
        Intrinsics.checkNotNullExpressionValue(r14, "res.tag.tid");
        TagBean.a r15 = r13.Y(r14);
        ByteString r16 = r9.tag.blur_thumb;
        if (r16 == null) goto L5;
        byte[] r17 = r16.toByteArray();
    L6:
        r0.p(r15.g(r17).h());
        Long r18 = r9.user.pk_num;
        Intrinsics.checkNotNullExpressionValue(r18, "res.user.pk_num");
        r0.n(r18.longValue());
        String r19 = r9.user.jump_link;
        Intrinsics.checkNotNullExpressionValue(r19, "res.user.jump_link");
        r0.l(r19);
        ArrayList r20 = new ArrayList();
        ArrayList r21 = new ArrayList();
        List<VideoData> r1 = r9.list;
        Intrinsics.checkNotNullExpressionValue(r1, "res.list");
        Iterator<T> r2 = r1.iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        VideoData r3 = (VideoData) r2.next();
        g.b r4 = new g.b(r0);
        String r5 = r3.snapshot;
        Intrinsics.checkNotNullExpressionValue(r5, "it.snapshot");
        r4.f(r5);
        String r6 = r3.url;
        Intrinsics.checkNotNullExpressionValue(r6, "it.url");
        r4.j(r6);
        String r22 = r3.gid;
        Intrinsics.checkNotNullExpressionValue(r22, "it.gid");
        r4.g(r22);
        Integer r23 = r3.width;
        Intrinsics.checkNotNullExpressionValue(r23, "it.width");
        r4.k(r23.intValue());
        Integer r24 = r3.height;
        Intrinsics.checkNotNullExpressionValue(r24, "it.height");
        r4.h(r24.intValue());
        Long r25 = r3.uid;
        Intrinsics.checkNotNullExpressionValue(r25, "it.uid");
        r4.i(r25.longValue());
        r20.add(r4);
        goto L8
    L10:
        List<UserData> r26 = r9.rank;
        Intrinsics.checkNotNullExpressionValue(r26, "res.rank");
        Iterator<T> r27 = r26.iterator();
    L12:
        if (r27.hasNext() == false) goto L14;
        UserData r28 = (UserData) r27.next();
        g.a r29 = new g.a();
        String r30 = r28.avatar;
        Intrinsics.checkNotNullExpressionValue(r30, "it.avatar");
        r29.b(r30);
        r21.add(r29);
        goto L12
    L14:
        r0.o(r21);
        r0.q(r20);
        return r0;
    L5:
        r17 = null;
        goto L6
    }

    @Nullable
    public final g g(boolean r9, long r10, @NotNull String r12, @Nullable com.yy.hiyo.bbs.bussiness.videolist.a r13) {
        Intrinsics.checkNotNullParameter(r12, "gid");
        com.yy.base.logger.m.l("VideoListModel", "requestVideoList, uid=" + r10 + ", gid=" + r12, new Object[0]);
        if (r9 == false) goto L5;
        this.a = f();
    L5:
        com.yy.hiyo.proto.r.o().H(new GetGameVideoPageReq.Builder().uid(Long.valueOf(r10)).page(this.a).gid(r12).build(), new b(r10, this, r9, r13));
        return this.b;
    }
}
