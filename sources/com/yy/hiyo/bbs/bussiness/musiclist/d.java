package com.yy.hiyo.bbs.bussiness.musiclist;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.appbase.recommend.bean.k;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.q;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.Channel;
import net.ihago.bbs.srv.mgr.GetSongRankReq;
import net.ihago.bbs.srv.mgr.GetSongRankRes;
import net.ihago.bbs.srv.mgr.PostInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    @NotNull
    public static final d a = null;

    @SourceDebugExtension
    public static final class a extends com.yy.hiyo.proto.callback.d<GetSongRankRes> {
        final /* synthetic */ b d;

        a(b r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            b r6 = this.d;
            if (r6 == null) goto L7;
            r6.b(r5, r4);
            return false;
        L7:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            b r5 = this.d;
            if (r5 == null) goto L7;
            r5.b(-1, "time out");
            return false;
        L7:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetSongRankRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetSongRankRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.l(r4, r5, r7);
            if (r.u(r5) == false) goto L25;
            ArrayList r6 = new ArrayList();
            List<Channel> r8 = r4.channels;
            Intrinsics.checkNotNullExpressionValue(r8, "message.channels");
            if ((!r8.isEmpty()) == false) goto L10;
            List<Channel> r9 = r4.channels;
            Intrinsics.checkNotNullExpressionValue(r9, "message.channels");
            Iterator<T> r10 = r9.iterator();
        L8:
            if (r10.hasNext() == false) goto L10;
            Channel r11 = (Channel) r10.next();
            com.yy.hiyo.bbs.bussiness.musiclist.data.a r0 = new com.yy.hiyo.bbs.bussiness.musiclist.data.a();
            Long r1 = r11.onlines;
            Intrinsics.checkNotNullExpressionValue(r1, "it.onlines");
            r0.f(r1.longValue());
            String r2 = r11.cinfo.avatar;
            Intrinsics.checkNotNullExpressionValue(r2, "it.cinfo.avatar");
            r0.e(r2);
            String r12 = r11.cinfo.cid;
            Intrinsics.checkNotNullExpressionValue(r12, "it.cinfo.cid");
            r0.d(r12);
            r6.add(r0);
        L10:
            ArrayList r13 = new ArrayList();
            List<PostInfo> r14 = r4.posts;
            Intrinsics.checkNotNullExpressionValue(r14, "message.posts");
            if ((!r14.isEmpty()) == false) goto L21;
            List<PostInfo> r15 = r4.posts;
            Intrinsics.checkNotNullExpressionValue(r15, "message.posts");
            Iterator<T> r16 = r15.iterator();
        L14:
            if (r16.hasNext() == false) goto L21;
            PostInfo r17 = (PostInfo) r16.next();
            q r3 = q.a;
            Intrinsics.checkNotNullExpressionValue(r17, "it");
            BasePostInfo r18 = r3.e(r17);
            if (r18 == null) goto L14;
            com.yy.hiyo.bbs.bussiness.musiclist.data.c r19 = new com.yy.hiyo.bbs.bussiness.musiclist.data.c();
            r19.g(r18.getCreatorAvatar());
            r19.h(r18.getLikeCnt());
            r19.i(r18.getCreatorNick());
            k r20 = r18.getKtvData();
            if (r20 == null) goto L20;
            r19.k(r20.a());
        L20:
            r19.j(r18.getPostId());
            r19.l(r18.getCreatorSex());
            r13.add(r19);
        L21:
            b r21 = this.d;
            if (r21 == null) goto L35;
            r21.a(r6, r13);
            return;
        L35:
            return;
        L25:
            b r22 = this.d;
            if (r22 == null) goto L36;
            r22.b(r5, r7);
            return;
        }
    }

    static {
        a = new d();
    }

    private d() {
    }

    public final void a(@NotNull String r2, @Nullable b r3, @Nullable Boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "songId");
        GetSongRankReq.Builder r5 = new GetSongRankReq.Builder().song_id(r2).refresh_channel(r4);
        r.o().M(r5.build(), new a(r3));
    }
}
