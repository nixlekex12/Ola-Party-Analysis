package com.yy.hiyo.channel.plugins.micup.songrepo;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.srv.micup.GetSongLibTypeReq;
import net.ihago.room.srv.micup.GetSongLibTypeRes;
import net.ihago.room.srv.micup.SongLibTypeInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    @Nullable
    private List<g> a;

    @SourceDebugExtension
    public static final class a extends com.yy.hiyo.proto.callback.k<GetSongLibTypeRes> {
        final /* synthetic */ com.yy.appbase.common.f<g> g;
        final /* synthetic */ com.yy.appbase.common.f<List<g>> h;
        final /* synthetic */ f i;

        a(com.yy.appbase.common.f<g> r1, com.yy.appbase.common.f<List<g>> r2, f r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetSongLibTypeRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            com.yy.base.logger.m.d("SongRepoDataProvider", "request onError reason: " + r4 + " , code: " + r5, new Object[0]);
            com.yy.appbase.common.f<g> r0 = this.g;
            if (r0 == null) goto L5;
            Intrinsics.e(r4);
            r0.a(r5, r4);
        L5:
            com.yy.appbase.common.f<List<g>> r1 = this.h;
            if (r1 == null) goto L8;
            Intrinsics.e(r4);
            r1.a(r5, r4);
        L8:
            f.a(this.i, null);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetSongLibTypeRes) r1, r2, r4);
        }

        public void x(@NotNull GetSongLibTypeRes r10, long r11, @Nullable String r13) {
            Intrinsics.checkNotNullParameter(r10, CrashHianalyticsData.MESSAGE);
            super.w(r10, r11, r13);
            com.yy.base.logger.m.l("SongRepoDataProvider", "request onResponse code: " + r11 + " , msg: " + r13, new Object[0]);
            if (q(r11) == true) goto L5;
            com.yy.appbase.common.f<g> r12 = this.g;
            if (r12 == null) goto L33;
            Intrinsics.e(r13);
            r12.a(r11, r13);
        L33:
            com.yy.appbase.common.f<List<g>> r14 = this.h;
            if (r14 == null) goto L44;
            Intrinsics.e(r13);
            r14.a(r11, r13);
            return;
        L44:
            return;
        L5:
            if (r10.song_lib_ids.size() <= 0) goto L7;
            Long r15 = r10.song_lib_ids.get(0);
        L8:
            ArrayList r16 = new ArrayList();
            g r17 = null;
            List<SongLibTypeInfo> r18 = r10.list;
            Intrinsics.checkNotNullExpressionValue(r18, "message.list");
            Iterator<T> r19 = r18.iterator();
        L10:
            if (r19.hasNext() == false) goto L21;
            SongLibTypeInfo r0 = (SongLibTypeInfo) r19.next();
            Boolean r2 = r0.is_new;
            Intrinsics.checkNotNullExpressionValue(r2, "it.is_new");
            if (r2.booleanValue() == false) goto L14;
            SongRepoTag r3 = SongRepoTag.NEW;
        L18:
            Long r5 = r0.id;
            Intrinsics.checkNotNullExpressionValue(r5, "it.id");
            long r6 = r5.longValue();
            String r7 = r0.name;
            Intrinsics.checkNotNullExpressionValue(r7, "it.name");
            g r4 = new g(r6, r7, r3);
            r16.add(r4);
            if (Intrinsics.c(r15, r0.id) == false) goto L10;
            r17 = r4;
            goto L10
        L14:
            Boolean r8 = r0.is_hot;
            Intrinsics.checkNotNullExpressionValue(r8, "it.is_hot");
            if (r8.booleanValue() == false) goto L17;
            r3 = SongRepoTag.HOT;
            goto L18
        L17:
            r3 = SongRepoTag.NONE;
            goto L18
        L21:
            com.yy.base.logger.m.l("SongRepoDataProvider", "song list size: " + r16.size(), new Object[0]);
            com.yy.appbase.common.f<g> r110 = this.g;
            if (r110 == null) goto L24;
            r110.onSuccess(r17);
        L24:
            com.yy.appbase.common.f<List<g>> r111 = this.h;
            if (r111 == null) goto L28;
            r111.onSuccess(r16);
        L28:
            if ((!r16.isEmpty()) == false) goto L42;
            f.a(this.i, r16);
            return;
        L42:
            return;
        L7:
            r15 = 0L;
            goto L8
        }
    }

    public f() {
    }

    public static final /* synthetic */ void a(f r0, List r1) {
        r0.a = r1;
    }

    private final void d(String r4, com.yy.appbase.common.f<g> r5, com.yy.appbase.common.f<List<g>> r6) {
        GetSongLibTypeReq r0 = new GetSongLibTypeReq.Builder().build();
        r.o().I(r4, r0, new a(r5, r6, this));
    }

    public final void b(@NotNull String r2, @NotNull com.yy.appbase.common.f<g> r3) {
        Intrinsics.checkNotNullParameter(r2, "roomId");
        Intrinsics.checkNotNullParameter(r3, "callback");
        d(r2, r3, null);
    }

    public final void c(@NotNull com.yy.appbase.common.f<List<g>> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        List<g> r0 = this.a;
        if (r0 == null) goto L5;
        r2.onSuccess(r0);
    L5:
        d(null, null, r2);
    }
}
