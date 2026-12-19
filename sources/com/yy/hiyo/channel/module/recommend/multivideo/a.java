package com.yy.hiyo.channel.module.recommend.multivideo;

import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.MultiVideoMatchReq;
import net.ihago.room.api.rrec.MultiVideoMatchRes;
import net.ihago.room.api.rrec.MultiVideoMatchType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a a = null;
    private static final int b = 0;
    private static final int c = 0;
    private static final int d = 0;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.multivideo.a$a, reason: collision with other inner class name */
    public static final class C1441a extends k<MultiVideoMatchRes> {
        final /* synthetic */ Function1<String, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        C1441a(Function1<? super String, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((MultiVideoMatchRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.d("MatchServer", "matchMultiVideoRoom onError, code=" + r4 + ", msg=" + r3, new Object[0]);
            Function1<String, Unit> r5 = this.g;
            if (r5 == null) goto L6;
            r5.invoke(null);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((MultiVideoMatchRes) r1, r2, r4);
        }

        public void x(@NotNull MultiVideoMatchRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            m.l("MatchServer", "matchMultiVideoRoom onResponse, code=" + r4 + ", msg=" + r6 + ", cid=" + r3.cid, new Object[0]);
            Function1<String, Unit> r5 = this.g;
            if (r5 == null) goto L6;
            r5.invoke(r3.cid);
            return;
        }
    }

    static {
        a = new a();
        b = MultiVideoMatchType.MULTI_VIDEO_MATCH_HOT.getValue();
        c = MultiVideoMatchType.MULTI_VIDEO_MATCH_GIRLS.getValue();
        d = MultiVideoMatchType.MULTI_VIDEO_MATCH_NEARBY.getValue();
    }

    private a() {
    }

    public final int a() {
        return c;
    }

    public final void b(int r3, @Nullable Function1<? super String, Unit> r4) {
        MultiVideoMatchReq.Builder r0 = new MultiVideoMatchReq.Builder();
        r0.match_type(Integer.valueOf(r3));
        r.o().H(r0.build(), new C1441a(r4));
    }
}
