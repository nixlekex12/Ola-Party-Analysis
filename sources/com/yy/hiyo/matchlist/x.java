package com.yy.hiyo.matchlist;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.unifyconfig.config.data.ProfileLabel;
import com.yy.appbase.unifyconfig.config.h9;
import com.yy.hiyo.matchlistbase.tag.MatchTagsData;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.api.hmtagmgr.GetTagConfReq;
import net.ihago.ymicro.api.hmtagmgr.GetTagConfRes;
import net.ihago.ymicro.api.hmtagmgr.TagInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class x implements com.yy.hiyo.matchlistbase.tag.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private final MatchTagsData a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b extends com.yy.hiyo.proto.callback.k<GetTagConfRes> {
        final /* synthetic */ x g;

        b(x r1) {
            this.g = r1;
            super("MatchUserTagService getTagConfReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetTagConfRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            com.yy.base.logger.m.l("MatchUserTagService", "getTagConfReq onError reason: " + r3 + " code:" + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetTagConfRes) r1, r2, r4);
        }

        public void x(@NotNull GetTagConfRes r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            super.w(r3, r4, r6);
            com.yy.base.logger.m.l("MatchUserTagService", "getTagConfReq message: " + r3 + " code:" + r4, new Object[0]);
            if (r.u(r4) == false) goto L11;
            ArrayList r5 = new ArrayList();
            List<TagInfo> r7 = r3.tags;
            Intrinsics.checkNotNullExpressionValue(r7, "message.tags");
            Iterator<T> r8 = r7.iterator();
        L6:
            if (r8.hasNext() == false) goto L8;
            TagInfo r9 = (TagInfo) r8.next();
            com.yy.hiyo.matchlistbase.tag.b r10 = new com.yy.hiyo.matchlistbase.tag.b();
            Integer r0 = r9.id;
            Intrinsics.checkNotNullExpressionValue(r0, "it.id");
            r10.f(r0.intValue());
            String r1 = r9.icon;
            Intrinsics.checkNotNullExpressionValue(r1, "it.icon");
            r10.e(r1);
            String r11 = r9.name;
            Intrinsics.checkNotNullExpressionValue(r11, "it.name");
            r10.g(r11);
            r5.add(r10);
            goto L6
        L8:
            x.b(this.g).getConfigTagList().d(r5);
            return;
        }
    }

    static {
        b = new a(null);
    }

    public x() {
        this.a = new MatchTagsData();
        c();
    }

    public static final /* synthetic */ MatchTagsData b(x r0) {
        return r0.a;
    }

    @Override // com.yy.hiyo.matchlistbase.tag.a
    @Nullable
    public com.yy.hiyo.matchlistbase.tag.b MK(int r5) {
        boolean r1 = false;
        com.yy.base.logger.m.l("MatchUserTagService", "getTagById tagId:" + r5, new Object[0]);
        if (1 <= r5) goto L5;
    L7:
        if (r1 == false) goto L12;
        ProfileLabel r0 = h9.b.a(r5);
        if (r0 == null) goto L12;
        com.yy.hiyo.matchlistbase.tag.b r6 = new com.yy.hiyo.matchlistbase.tag.b();
        r6.f(r0.getItemId());
        String r2 = r0.getName();
        Intrinsics.checkNotNullExpressionValue(r2, "this.name");
        r6.g(r2);
        String r3 = r0.getColor();
        Intrinsics.checkNotNullExpressionValue(r3, "this.color");
        r6.d(r3);
        return r6;
    L12:
        Iterator<com.yy.hiyo.matchlistbase.tag.b> r4 = this.a.getConfigTagList().iterator();
    L14:
        if (r4.hasNext() == false) goto L19;
        com.yy.hiyo.matchlistbase.tag.b r7 = r4.next();
        if (r7.b() != r5) goto L14;
        com.yy.hiyo.matchlistbase.tag.b r8 = new com.yy.hiyo.matchlistbase.tag.b();
        Intrinsics.checkNotNullExpressionValue(r7, "it");
        r8.a(r7);
        return r8;
    L19:
        return null;
    L5:
        if (r5 >= 100001) goto L7;
        r1 = true;
        goto L7
    }

    public void c() {
        com.yy.base.logger.m.l("MatchUserTagService", "getTagConfReq", new Object[0]);
        if (this.a.getConfigTagList().isEmpty() == true) goto L5;
        return;
    L5:
        GetTagConfReq r0 = new GetTagConfReq.Builder().build();
        r.o().M(r0, new b(this));
    }

    @Override // com.yy.hiyo.matchlistbase.tag.a
    @NotNull
    public MatchTagsData getData() {
        return this.a;
    }
}
