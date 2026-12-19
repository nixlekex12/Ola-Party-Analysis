package com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.z;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.sectioninfo.KtvSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.bussiness.tag.bean.v;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.tag.Tag;
import net.ihago.bbs.srv.entity.PostSecType;
import net.ihago.bbs.srv.entity.PostSection;
import net.ihago.bbs.srv.mgr.AlbumInfo;
import net.ihago.bbs.srv.mgr.GetThemePageReq;
import net.ihago.bbs.srv.mgr.GetThemePageRes;
import net.ihago.bbs.srv.mgr.TagDynamic;
import net.ihago.bbs.srv.mgr.ThemeItem;
import net.ihago.bbs.srv.mgr.ThemeType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TagRankModel {

    @NotNull
    public static final TagRankModel a = null;

    @NotNull
    private static final Map<String, List<e>> b = null;

    @NotNull
    private static final Map<String, d> c = null;

    @SourceDebugExtension
    public static final class a extends com.yy.hiyo.proto.callback.k<GetThemePageRes> {
        final /* synthetic */ k g;
        final /* synthetic */ n<d, List<e>, v, Unit> h;
        final /* synthetic */ v i;

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank.TagRankModel$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1137a implements Runnable {
            final /* synthetic */ GetThemePageRes a;
            final /* synthetic */ k b;
            final /* synthetic */ n c;

            public RunnableC1137a(GetThemePageRes r1, k r2, n r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                m.l("Bbs.TagSquare.TagRank.Model", "fetchData onResponse " + this.a.tags.size() + ", " + this.a.dynamic.size() + ", " + this.a.theme.image, new Object[0]);
                List<Tag> r1 = this.a.tags;
                Intrinsics.checkNotNullExpressionValue(r1, "res.tags");
                int r4 = 10;
                ArrayList r3 = new ArrayList(r.w(r1, 10));
                Iterator<T> r2 = r1.iterator();
                int r7 = 0;
            L3:
                long r9 = 0;
                String r11 = "";
                if (r2.hasNext() == false) goto L29;
                Object r5 = r2.next();
                int r17 = r7 + 1;
                if (r7 >= 0) goto L8;
                r.v();
            L8:
                Tag r6 = (Tag) r5;
                Long r13 = r6.creator;
                if (r13 == null) goto L12;
                Intrinsics.checkNotNullExpressionValue(r13, "tag.creator ?: 0");
                r9 = r13.longValue();
            L12:
                long r14 = r9;
                String r10 = r6.tid;
                if (r10 != null) goto L15;
                r10 = "";
            L15:
                String r12 = r6.text;
                if (r12 != null) goto L18;
                r12 = "";
            L18:
                String r15 = x0.l(R.string.title_bbs_tag_square_item_post_follow, new Object[]{r6.total_post, r6.fans_num});
                Intrinsics.checkNotNullExpressionValue(r15, "getString(\n             …total_post, tag.fans_num)");
                TagDynamic r8 = this.a.dynamic.get(r7);
                if (r8 == null) goto L21;
                List<AlbumInfo> r16 = r8.hot_posts;
            L22:
                if (r16 != null) goto L24;
                r16 = r.m();
            L24:
                ArrayList r18 = new ArrayList(r.w(r16, r4));
                Iterator<T> r19 = r16.iterator();
            L26:
                if (r19.hasNext() == false) goto L28;
                AlbumInfo r20 = (AlbumInfo) r19.next();
                TagRankModel r21 = TagRankModel.a;
                PostSection r22 = r20.media;
                Intrinsics.checkNotNullExpressionValue(r22, "it.media");
                r18.add(TagRankModel.c(r21, r22));
                goto L26
            L28:
                r3.add(new e(r10, r7, r12, r15, r18, r14, null, null, 192, null));
                r7 = r17;
                r4 = 10;
                goto L3
            L21:
                r16 = null;
                goto L22
            L29:
                Integer r23 = this.a.theme.theme_type;
                int r24 = ThemeType.THEME_TOP_OF_WEEK.getValue();
                if (r23 != null) goto L33;
            L35:
                boolean r25 = false;
            L36:
                String r26 = this.a.theme.image;
                Intrinsics.checkNotNullExpressionValue(r26, "res.theme.image");
                String r27 = this.a.theme.name;
                Intrinsics.checkNotNullExpressionValue(r27, "res.theme.name");
                ThemeItem r110 = this.a.theme;
                String r28 = x0.l(R.string.title_bbs_tag_square_item_post_follow, new Object[]{r110.post_num, r110.fans_num});
                Intrinsics.checkNotNullExpressionValue(r28, "getString(\n             …_num, res.theme.fans_num)");
                if (r25 == false) goto L39;
                r11 = x0.k(R.string.short_tips_bbs_top_tag_of_week);
            L39:
                Intrinsics.checkNotNullExpressionValue(r11, "if (isTopOfWeek) {\n     …                        }");
                d r29 = new d(r26, r27, r28, r11);
                TagRankModel.b().put(this.b.a(), r3);
                TagRankModel.a().put(this.b.a(), r29);
                u.X(new b(this.a, this.c, r29, r3), 0);
                return;
            L33:
                if (r23.intValue() != r24) goto L35;
                r25 = true;
                goto L36
            }
        }

        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ GetThemePageRes a;
            final /* synthetic */ n b;
            final /* synthetic */ d c;
            final /* synthetic */ List d;

            public b(GetThemePageRes r1, n r2, d r3, List r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                v r0 = new v();
                Long r1 = this.a.page.snap;
                Intrinsics.checkNotNullExpressionValue(r1, "res.page.snap");
                r0.h(r1.longValue());
                Long r2 = this.a.page.offset;
                Intrinsics.checkNotNullExpressionValue(r2, "res.page.offset");
                r0.g(r2.longValue());
                Long r3 = this.a.page.total;
                Intrinsics.checkNotNullExpressionValue(r3, "res.page.total");
                r0.i(r3.longValue());
                this.b.invoke(this.c, this.d, r0);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(k r1, n<? super d, ? super List<e>, ? super v, Unit> r2, v r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            super("TagRank");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetThemePageRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r8, int r9) {
            super.u(r8, r9);
            this.h.invoke(new d("", "", "", null, 8, null), r.m(), this.i);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetThemePageRes) r1, r2, r4);
        }

        public void x(@NotNull GetThemePageRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            k r4 = this.g;
            n<d, List<e>, v, Unit> r6 = this.h;
            com.yy.weight.extensions.a.C2724a r7 = com.yy.weight.extensions.a.C2724a.b;
            u.T(new RunnableC1137a(r2, r4, r6), 0, r7.a());
        }
    }

    @SourceDebugExtension
    public static final class b implements a0 {
        final /* synthetic */ Function1<List<? extends UserInfoKS>, Unit> a;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.invoke(r.m());
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank.TagRankModel$b$b, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1138b implements Runnable {
            final /* synthetic */ Function1 a;
            final /* synthetic */ List b;

            public RunnableC1138b(Function1 r1, List r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Function1 r0 = this.a;
                List r1 = this.b;
                if (r1 != null) goto L5;
                r1 = r.m();
            L5:
                r0.invoke(r.U0(r1));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super List<? extends UserInfoKS>, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r3, @Nullable String r4, @Nullable String r5) {
            u.X(new a(this.a), 0);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r2, @Nullable List<UserInfoKS> r3) {
            u.X(new RunnableC1138b(this.a, r3), 0);
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return z.a(this);
        }
    }

    static {
        a = new TagRankModel();
        b = new LinkedHashMap();
        c = new LinkedHashMap();
    }

    private TagRankModel() {
    }

    public static final /* synthetic */ Map a() {
        return c;
    }

    public static final /* synthetic */ Map b() {
        return b;
    }

    public static final /* synthetic */ String c(TagRankModel r0, PostSection r1) {
        return r0.i(r1);
    }

    private final void e(List<Long> r3, Function1<? super List<? extends UserInfoKS>, Unit> r4) {
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r3, new b(r4));
    }

    private final <T> List<T> g(String r1, Class<T> r2) {
        return com.yy.base.utils.json.a.i(r1, r2);
    L4:
        return null;
    }

    private final <T> T h(String r3, Class<T> r4) {
        return (T) com.yy.base.utils.json.a.j(r3, r4);
    L4:
        e = move-exception;
        m.c("Bbs.TagSquare.TagRank.Model", "fromJson json: %s", e, new Object[]{r3});
        return null;
    }

    private final String i(PostSection r6) {
        Integer r0 = r6.type;
        int r1 = PostSecType.POST_SEC_TYPE_IMAGES.getValue();
        String r2 = null;
        if (r0 != null) goto L6;
    L15:
        int r3 = PostSecType.POST_SEC_TYPE_VEDIO.getValue();
        if (r0 != null) goto L19;
    L25:
        int r4 = PostSecType.POST_SEC_TYPE_SHARE.getValue();
        if (r0 != null) goto L29;
        return "";
    L29:
        if (r0.intValue() != r4) goto L35;
        KtvSectionInfo r7 = (KtvSectionInfo) h(r6.content, KtvSectionInfo.class);
        if (r7 == null) goto L33;
        r2 = r7.getMCoverUrl();
    L33:
        if (r2 != null) goto L34;
        return "";
    L34:
        return r2;
    L35:
        return "";
    L19:
        if (r0.intValue() != r3) goto L25;
        VideoSectionInfo r8 = (VideoSectionInfo) h(r6.content, VideoSectionInfo.class);
        if (r8 == null) goto L23;
        r2 = r8.getMSnap();
    L23:
        if (r2 != null) goto L34;
        return "";
    L6:
        if (r0.intValue() != r1) goto L15;
        List r9 = g(r6.content, PostImage.class);
        if (r9 == null) goto L12;
        PostImage r10 = (PostImage) r.k0(r9, 0);
        if (r10 == null) goto L12;
        r2 = r10.getMUrl();
    L12:
        if (r2 != null) goto L34;
        return "";
    }

    public void d(@NotNull v r5, @NotNull k r6, @NotNull n<? super d, ? super List<e>, ? super v, Unit> r7) {
        Intrinsics.checkNotNullParameter(r5, "pagingInfo");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r7, "next");
        m.l("Bbs.TagSquare.TagRank.Model", "fetchData " + r5 + ", " + r6, new Object[0]);
        com.yy.hiyo.proto.r.o().H(new GetThemePageReq.Builder().theme_id(r6.a()).page(new Page.Builder().offset(Long.valueOf(r5.b())).limit(10L).snap(Long.valueOf(r5.c())).build()).build(), new a(r6, r7, r5));
    }

    public final void f(@NotNull final List<e> r9, @NotNull final Function1<? super List<e>, Unit> r10) {
        Intrinsics.checkNotNullParameter(r9, "itemList");
        Intrinsics.checkNotNullParameter(r10, "next");
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = r9.iterator();
    L4:
        if (r1.hasNext() == false) goto L11;
        Object r2 = r1.next();
        if (((e) r2).d() <= 0) goto L8;
        boolean r3 = true;
    L9:
        if (r3 == false) goto L4;
        r0.add(r2);
        goto L4
    L8:
        r3 = false;
        goto L9
    L11:
        ArrayList r4 = new ArrayList(r.w(r0, 10));
        Iterator r5 = r0.iterator();
    L13:
        if (r5.hasNext() == false) goto L15;
        r4.add(Long.valueOf(((e) r5.next()).d()));
        goto L13
    L15:
        e(r4, new TagRankModel$inflateUserInfo$3(r9, r10));
    }
}
