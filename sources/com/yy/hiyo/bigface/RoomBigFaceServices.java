package com.yy.hiyo.bigface;

import android.text.TextUtils;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.data.FaceDbBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.o;
import com.yy.base.cache.g;
import com.yy.base.cache.h;
import com.yy.base.cache.i;
import com.yy.base.logger.m;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.bigface.base.data.BigFaceModuleData;
import com.yy.hiyo.bigface.base.data.bean.BigFaceTabInfoBean;
import com.yy.hiyo.bigface.base.data.bean.BigFaceTabTipBean;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.themeroom.GetEmojiTaskStatusReq;
import net.ihago.channel.srv.themeroom.GetEmojiTaskStatusRes;
import net.ihago.money.api.privilegemall.BigEmojiGoodsInfo;
import net.ihago.money.api.privilegemall.BigEmojiTabGoodsList;
import net.ihago.money.api.privilegemall.BuyGoodsReq;
import net.ihago.money.api.privilegemall.BuyGoodsRes;
import net.ihago.money.api.privilegemall.GetBigEmojiGoodListReq;
import net.ihago.money.api.privilegemall.GetBigEmojiGoodListRes;
import net.ihago.money.api.privilegemall.PriceGear;
import net.ihago.money.api.privilegemall.SimpleReward;
import net.ihago.room.api.bigemoji.ETabType;
import net.ihago.room.api.bigemoji.EmojiCase;
import net.ihago.room.api.bigemoji.EmojiInfo;
import net.ihago.room.api.bigemoji.GetTabListReq;
import net.ihago.room.api.bigemoji.GetTabTipsReq;
import net.ihago.room.api.bigemoji.GetTabTipsRes;
import net.ihago.room.api.bigemoji.TabInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class RoomBigFaceServices implements com.yy.hiyo.bigface.b, t {

    @NotNull
    private final String a;

    @NotNull
    private final com.yy.base.cache.e<BigFaceTabTipBean> b;

    @NotNull
    private final j c;

    @Nullable
    private com.yy.hiyo.bigface.base.data.bean.c d;

    @Nullable
    private BigFaceTabTipBean f;

    public static final class a extends com.yy.base.cache.e.c<BigFaceTabTipBean> {
        a() {
        }

        @Override // com.yy.base.cache.e.c
        public /* bridge */ /* synthetic */ BigFaceTabTipBean b(h r1) {
            return d(r1);
        }

        @Override // com.yy.base.cache.e.c
        public void c(@NotNull h r2, @NotNull i<BigFaceTabTipBean> r3) {
            Intrinsics.checkNotNullParameter(r2, "cacheKey");
            Intrinsics.checkNotNullParameter(r3, "cacheObject");
        }

        @NotNull
        public BigFaceTabTipBean d(@NotNull h r3) {
            Intrinsics.checkNotNullParameter(r3, "cacheKey");
            BigFaceTabTipBean r0 = new BigFaceTabTipBean();
            Object r4 = r3.b(0);
            Intrinsics.checkNotNullExpressionValue(r4, "cacheKey.keyAt(0)");
            r0.setTabId(((Number) r4).intValue());
            return r0;
        }
    }

    public static final class b extends k<GetBigEmojiGoodListRes> {
        final /* synthetic */ RoomBigFaceServices g;
        final /* synthetic */ List<Long> h;

        b(RoomBigFaceServices r1, List<Long> r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetBigEmojiGoodListRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetBigEmojiGoodListRes) r1, r2, r4);
        }

        public void x(@NotNull GetBigEmojiGoodListRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            m.l(this.g.x(), "reqBigEmojiGoodList code " + r4 + " tab list " + r3.tab_list.size(), new Object[0]);
            if (r.u(r4) == false) goto L6;
            RoomBigFaceServices.f(this.g, r3, this.h);
            return;
        }
    }

    public static final class c extends k<BuyGoodsRes> {
        final /* synthetic */ RoomBigFaceServices g;
        final /* synthetic */ com.yy.appbase.callback.b<Long> h;

        c(RoomBigFaceServices r1, com.yy.appbase.callback.b<Long> r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((BuyGoodsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((BuyGoodsRes) r1, r2, r4);
        }

        public void x(@NotNull BuyGoodsRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, "res");
            super.w(r4, r5, r7);
            m.l(this.g.x(), "reqBuyGoods code " + r5 + " msgTip " + r7, new Object[0]);
            if (r.u(r5) == false) goto L5;
            this.h.O1(Long.valueOf(r5), new Object[0]);
            return;
        L5:
            this.h.W8((int) r5, r7, new Object[0]);
        }
    }

    public static final class d extends k<GetEmojiTaskStatusRes> {
        final /* synthetic */ Function1<Boolean, Unit> g;
        final /* synthetic */ RoomBigFaceServices h;

        /* JADX WARN: Multi-variable type inference failed */
        d(Function1<? super Boolean, Unit> r1, RoomBigFaceServices r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetEmojiTaskStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            this.g.invoke(Boolean.FALSE);
            m.d(this.h.x(), "reqEmojiTaskStatus onError code: %d, reason: %s", new Object[]{Integer.valueOf(r5), r4});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetEmojiTaskStatusRes) r1, r2, r4);
        }

        public void x(@NotNull GetEmojiTaskStatusRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            if (r.u(r4) == false) goto L5;
            Function1<Boolean, Unit> r5 = this.g;
            Boolean r7 = r3.status.is_finished;
            Intrinsics.checkNotNullExpressionValue(r7, "res.status.is_finished");
            r5.invoke(r7);
            return;
        L5:
            this.g.invoke(Boolean.FALSE);
            m.d(this.h.x(), "reqEmojiTaskStatus onError code: %d, reason: %s", new Object[]{Long.valueOf(r4), r6});
        }
    }

    public static final class e extends k<GetTabTipsRes> {
        final /* synthetic */ RoomBigFaceServices g;
        final /* synthetic */ long h;
        final /* synthetic */ int i;

        e(RoomBigFaceServices r1, long r2, int r4) {
            this.g = r1;
            this.h = r2;
            this.i = r4;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetTabTipsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetTabTipsRes) r1, r2, r4);
        }

        public void x(@NotNull GetTabTipsRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            if (r.u(r3) == false) goto L8;
            this.g.R8(this.h).setValue("button", r2.button);
            this.g.R8(this.h).setValue("jump_url", r2.jump_url);
            this.g.R8(this.h).setValue("text_color", r2.font_color);
            this.g.R8(this.h).setValue("bg_color", r2.bg_color);
            this.g.R8(this.h).setValue("icon_url", r2.icon_url);
            this.g.R8(this.h).setValue("kvo_btn_text_color", r2.button_word_color);
            this.g.R8(this.h).setValue("kvo_btn_bg_color", r2.button_bg_color);
            this.g.R8(this.h).setValue("kvo_progress_target", r2.target);
            this.g.R8(this.h).setValue("kvo_progress", r2.progress);
            this.g.R8(this.h).setValue("kvo_extend", r2.extend);
            this.g.R8(this.h).setValue("tabType", Integer.valueOf(this.i));
            this.g.R8(this.h).setValue("title", r2.title);
            this.g.R8(this.h).setValue("desc", r2.desc);
            if (this.i != ETabType.ETabAD.getValue()) goto L9;
            RoomBigFaceServices r4 = this.g;
            RoomBigFaceServices.i(r4, r4.R8(this.h));
            this.g.R8(this.h).setValue("kvo_countdown", r2.countdown);
            return;
        L9:
            return;
        }
    }

    public RoomBigFaceServices() {
        this.a = "RoomBigFaceServices";
        z.i().p(com.yy.framework.core.e.s, this);
        com.yy.base.cache.e<BigFaceTabTipBean> r0 = g.b(BigFaceTabTipBean.class, new a());
        Intrinsics.checkNotNullExpressionValue(r0, "buildCache(BigFaceTabTip…bTipBean?>) {}\n        })");
        this.b = r0;
        this.c = kotlin.k.b(RoomBigFaceServices$mData$2.INSTANCE);
    }

    private final void A() {
        m.l(this.a, " 大表情 requestDbFaceData", new Object[0]);
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        o r1 = (o) r0.U(o.class);
        if (r1 == null) goto L7;
        com.yy.appbase.data.j r2 = r1.uc(FaceDbBean.class);
    L8:
        if (r2 == null) goto L10;
        r2.F(new com.yy.hiyo.bigface.c(this));
        return;
    L10:
        m.l(this.a, " 大表情 box is null", new Object[0]);
        return;
    L7:
        r2 = null;
        goto L8
    }

    private static final void C(RoomBigFaceServices r9, ArrayList r10) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        int r0 = 0;
        if (r10 != null) goto L5;
    L25:
        m.l(r9.a, " 大表情 requestDbFaceData no data", new Object[0]);
        return;
    L5:
        if (r10.size() <= 0) goto L25;
        m.l(r9.a, " 大表情 requestDbFaceData have data", new Object[0]);
        if (r9.v().getMBigFaceTabInfo().isEmpty() == false) goto L32;
        LinkedHashMap r1 = new LinkedHashMap();
        int r2 = r10.size();
    L9:
        if (r0 >= r2) goto L24;
        FaceDbBean r3 = (FaceDbBean) r10.get(r0);
        String r4 = r3.getRandomResult();
        if (TextUtils.isEmpty(r4) == true) goto L14;
        com.yy.hiyo.bigface.base.a r5 = com.yy.hiyo.bigface.base.a.a;
        Intrinsics.checkNotNullExpressionValue(r4, "strJson");
        r3.setRandoms(r5.c(r4));
    L14:
        if (r3.getTabId() <= 0) goto L23;
        if (r1.get(Long.valueOf(r3.getTabId())) != null) goto L18;
        BigFaceTabInfoBean r6 = new BigFaceTabInfoBean();
        r6.setValue("bigface_tag_id", Long.valueOf(r3.getTabId()));
        r1.put(Long.valueOf(r3.getTabId()), r6);
    L18:
        BigFaceTabInfoBean r7 = (BigFaceTabInfoBean) r1.get(Long.valueOf(r3.getTabId()));
        if (r7 == null) goto L23;
        com.yy.base.event.kvo.list.a<FaceDbBean> r8 = r7.getEmojiList();
        if (r8 == null) goto L23;
        r8.add(r3);
    L23:
        r0 = r0 + 1;
        goto L9
    L24:
        r9.v().setMBigFaceTabInfo(kotlin.collections.r.U0(r1.values()));
        return;
    }

    private final boolean D(List<TabInfo> r17, List<FaceDbBean> r18) {
        if ((!r17.isEmpty()) == false) goto L68;
        LinkedHashMap r1 = new LinkedHashMap();
        Iterator<TabInfo> r3 = r17.iterator();
    L6:
        if (r3.hasNext() == false) goto L14;
        TabInfo r4 = r3.next();
        Long r6 = r4.tab_id;
        Intrinsics.checkNotNullExpressionValue(r6, "tabInfo.tab_id");
        BigFaceTabInfoBean r7 = uG(r6.longValue());
        if (r7 == null) goto L10;
        String r8 = r4.buy_link;
        Intrinsics.checkNotNullExpressionValue(r8, "tabInfo.buy_link");
        r7.setBuyLink(r8);
    L10:
        Iterator<EmojiInfo> r5 = r4.emojis.iterator();
    L12:
        if (r5.hasNext() == false) goto L6;
        EmojiInfo r9 = r5.next();
        String r10 = r9.id;
        Intrinsics.checkNotNullExpressionValue(r10, "emoji.id");
        Intrinsics.checkNotNullExpressionValue(r9, "emoji");
        r1.put(r10, r9);
        goto L12
    L14:
        ArrayList r11 = new ArrayList();
        Iterator<BigFaceTabInfoBean> r12 = v().getMBigFaceTabInfo().iterator();
    L16:
        if (r12.hasNext() == false) goto L66;
        BigFaceTabInfoBean r13 = r12.next();
        ArrayList r14 = new ArrayList();
        Iterator<FaceDbBean> r15 = r13.getEmojiList().iterator();
    L19:
        if (r15.hasNext() == false) goto L16;
        FaceDbBean r16 = r15.next();
        EmojiInfo r19 = (EmojiInfo) r1.get(r16.getFaceId());
        boolean r110 = false;
        if (r19 == null) goto L23;
        boolean r111 = Intrinsics.c(Boolean.valueOf(r16.isAvailable()), r19.available);
    L24:
        if (r111 == false) goto L44;
        EmojiInfo r112 = (EmojiInfo) r1.get(r16.getFaceId());
        if (r112 == null) goto L33;
        long r113 = r16.getEndTime();
        Long r114 = r112.end_time;
        if (r114 == null) goto L33;
        if (r113 != r114.longValue()) goto L33;
        boolean r115 = true;
    L34:
        if (r115 == false) goto L44;
        EmojiInfo r116 = (EmojiInfo) r1.get(r16.getFaceId());
        if (r116 == null) goto L43;
        long r117 = r16.getBanned();
        Long r118 = r116.banned;
        if (r118 == null) goto L43;
        if (r117 != r118.longValue()) goto L43;
        r110 = true;
    L43:
        if (r110 == false) goto L44;
    L59:
        Iterator r20 = r14.iterator();
    L61:
        if (r20.hasNext() == false) goto L19;
        FaceDbBean r119 = (FaceDbBean) r20.next();
        int r120 = r13.getEmojiList().indexOf(r119);
        if (r120 < 0) goto L61;
        r13.getEmojiList().set(r120, r119);
    L33:
        r115 = false;
    L44:
        EmojiInfo r121 = (EmojiInfo) r1.get(r16.getFaceId());
        if (r121 == null) goto L59;
        if (Intrinsics.c(Boolean.valueOf(r16.isAvailable()), r121.available) == false) goto L58;
        long r122 = r16.getEndTime();
        Long r123 = r121.end_time;
        if (r123 == null) goto L58;
        if (r122 != r123.longValue()) goto L58;
        long r124 = r16.getBanned();
        Long r125 = r121.banned;
        if (r125 == null) goto L58;
        if (r124 == r125.longValue()) goto L59;
    L58:
        Boolean r126 = r121.available;
        Intrinsics.checkNotNullExpressionValue(r126, "it.available");
        r16.setAvailable(r126.booleanValue());
        Long r127 = r121.end_time;
        Intrinsics.checkNotNullExpressionValue(r127, "it.end_time");
        r16.setEndTime(r127.longValue());
        Long r128 = r121.banned;
        Intrinsics.checkNotNullExpressionValue(r128, "it.banned");
        r16.setBanned(r128.longValue());
        Intrinsics.checkNotNullExpressionValue(r16, "emoji");
        r11.add(r16);
        r14.add(r16);
        goto L59
    L23:
        r111 = false;
        goto L24
    L66:
        if ((!r11.isEmpty()) == false) goto L68;
        r18.addAll(r11);
        E(r11);
    L68:
        return true;
    }

    private final void E(List<? extends FaceDbBean> r5) {
        m.l(this.a, "更新数据库 updateFaceDb", new Object[0]);
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        o r1 = (o) r0.U(o.class);
        if (r1 == null) goto L7;
        com.yy.appbase.data.j r2 = r1.uc(FaceDbBean.class);
    L8:
        if (r2 == null) goto L10;
        r2.V(r5, true);
        return;
    L10:
        m.l(this.a, "更新数据库 box is null", new Object[0]);
        return;
    L7:
        r2 = null;
        goto L8
    }

    public static /* synthetic */ void b(RoomBigFaceServices r0, ArrayList r1) {
        C(r0, r1);
    }

    public static final /* synthetic */ void c(RoomBigFaceServices r0, String r1) {
        r0.p(r1);
    }

    public static final /* synthetic */ void d(RoomBigFaceServices r0) {
        r0.q();
    }

    public static final /* synthetic */ void e(RoomBigFaceServices r0, Function0 r1) {
        r0.s(r1);
    }

    public static final /* synthetic */ void f(RoomBigFaceServices r0, GetBigEmojiGoodListRes r1, List r2) {
        r0.u(r1, r2);
    }

    public static final /* synthetic */ BigFaceModuleData h(RoomBigFaceServices r0) {
        return r0.v();
    }

    public static final /* synthetic */ void i(RoomBigFaceServices r0, BigFaceTabTipBean r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ boolean l(RoomBigFaceServices r0, List r1, List r2) {
        return r0.D(r1, r2);
    }

    public static final /* synthetic */ void n(RoomBigFaceServices r0, List r1) {
        r0.E(r1);
    }

    private final void p(String r5) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = v().getMBigFaceTabInfo().iterator();
    L4:
        if (r1.hasNext() == false) goto L13;
        BigFaceTabInfoBean r2 = (BigFaceTabInfoBean) r1.next();
        if (r2.getHasAvailable() == false) goto L7;
        BigFaceTabInfoBean r3 = uG(r2.getTabId());
        if (r3 == null) goto L4;
        com.yy.base.event.kvo.list.a<com.yy.hiyo.bigface.base.data.bean.b> r4 = r3.getEmojiGoodsList();
        if (r4 == null) goto L4;
        r4.clear();
        goto L4
    L7:
        r0.add(Long.valueOf(r2.getTabId()));
        goto L4
    L13:
        m.l(this.a, "bigEmojiGoodList  roomId " + r5 + " tabIds " + r0, new Object[0]);
        if ((!r0.isEmpty()) == false) goto L27;
        y(r0, r5);
        return;
    }

    private final void q() {
        Iterator<T> r0 = v().getMBigFaceTabInfo().iterator();
    L4:
        if (r0.hasNext() == false) goto L30;
        BigFaceTabInfoBean r1 = (BigFaceTabInfoBean) r0.next();
        Iterator<FaceDbBean> r2 = r1.getEmojiList().iterator();
    L6:
        FaceDbBean r4 = null;
        boolean r5 = true;
        if (r2.hasNext() == false) goto L16;
        FaceDbBean r3 = r2.next();
        FaceDbBean r7 = r3;
        if (r7.isAvailable() == false) goto L11;
    L13:
        boolean r8 = false;
    L14:
        if (r8 == false) goto L6;
    L17:
        if (r3 == null) goto L19;
        boolean r6 = true;
    L20:
        r1.setHasUnAvailable(r6);
        Iterator<FaceDbBean> r9 = r1.getEmojiList().iterator();
    L22:
        if (r9.hasNext() == false) goto L26;
        FaceDbBean r10 = r9.next();
        if (r10.isAvailable() == false) goto L22;
        r4 = r10;
    L26:
        if (r4 != null) goto L29;
        r5 = false;
    L29:
        r1.setHasAvailable(r5);
        goto L4
    L19:
        r6 = false;
        goto L20
    L11:
        if (r7.isOffline() == true) goto L13;
        r8 = true;
        goto L14
    L16:
        r3 = null;
        goto L17
    }

    private final void s(final Function0<Unit> r6) {
        if (this.d == null) goto L21;
        Iterator<T> r0 = v().getMBigFaceTabInfo().iterator();
    L6:
        if (r0.hasNext() == false) goto L17;
        Object r1 = r0.next();
        BigFaceTabInfoBean r2 = (BigFaceTabInfoBean) r1;
        if (r2.getTabType() == ETabType.ETabTheme.getValue()) goto L10;
    L14:
        boolean r3 = false;
    L15:
        if (r3 == false) goto L6;
    L18:
        final BigFaceTabInfoBean r4 = (BigFaceTabInfoBean) r1;
        if (r4 == null) goto L21;
        com.yy.hiyo.bigface.base.data.bean.c r5 = this.d;
        Intrinsics.e(r5);
        z(r5.a(), r4.getTabId(), new RoomBigFaceServices$checkTempAvailableEmoji$1(r4, r6));
        return;
    L10:
        if (r2.isOffline() == true) goto L14;
        int r7 = r2.getThemeId();
        com.yy.hiyo.bigface.base.data.bean.c r8 = this.d;
        Intrinsics.e(r8);
        if (r7 != r8.b()) goto L14;
        r3 = true;
        goto L15
    L17:
        r1 = null;
    L21:
        r6.invoke();
    }

    private final void u(GetBigEmojiGoodListRes r13, List<Long> r14) {
        Iterator<T> r15 = r14.iterator();
    L4:
        if (r15.hasNext() == false) goto L10;
        BigFaceTabInfoBean r0 = uG(((Number) r15.next()).longValue());
        if (r0 == null) goto L4;
        com.yy.base.event.kvo.list.a<com.yy.hiyo.bigface.base.data.bean.b> r1 = r0.getEmojiGoodsList();
        if (r1 == null) goto L4;
        r1.clear();
        goto L4
    L10:
        List<BigEmojiTabGoodsList> r16 = r13.tab_list;
        Intrinsics.checkNotNullExpressionValue(r16, "res.tab_list");
        Iterator<T> r17 = r16.iterator();
    L12:
        if (r17.hasNext() == false) goto L28;
        BigEmojiTabGoodsList r18 = (BigEmojiTabGoodsList) r17.next();
        ArrayList r2 = new ArrayList();
        List<BigEmojiGoodsInfo> r3 = r18.goods_list;
        if (r3 == null) goto L25;
        Intrinsics.checkNotNullExpressionValue(r3, "goods_list");
        Iterator<T> r4 = r3.iterator();
    L17:
        if (r4.hasNext() == false) goto L25;
        BigEmojiGoodsInfo r5 = (BigEmojiGoodsInfo) r4.next();
        ArrayList r8 = new ArrayList();
        List<SimpleReward> r6 = r5.rewards;
        Intrinsics.checkNotNullExpressionValue(r6, "goodsInfo.rewards");
        Iterator<T> r7 = r6.iterator();
    L20:
        if (r7.hasNext() == false) goto L24;
        String r9 = ((SimpleReward) r7.next()).emoji_id;
        Long r10 = r18.tab_id;
        Intrinsics.checkNotNullExpressionValue(r10, "it.tab_id");
        FaceDbBean r11 = t(r9, r10.longValue());
        if (r11 == null) goto L20;
        r8.add(r11);
        goto L20
    L24:
        String r12 = r5.goods_id;
        Intrinsics.checkNotNullExpressionValue(r12, "goodsInfo.goods_id");
        String r19 = r5.name;
        Intrinsics.checkNotNullExpressionValue(r19, "goodsInfo.name");
        List<PriceGear> r20 = r5.gears;
        Intrinsics.checkNotNullExpressionValue(r20, "goodsInfo.gears");
        String r21 = r5.version;
        Intrinsics.checkNotNullExpressionValue(r21, "goodsInfo.version");
        Integer r22 = r5.price_option;
        Intrinsics.checkNotNullExpressionValue(r22, "goodsInfo.price_option");
        r2.add(new com.yy.hiyo.bigface.base.data.bean.b(r12, r19, r20, r8, r21, r22.intValue()));
    L25:
        Long r110 = r18.tab_id;
        Intrinsics.checkNotNullExpressionValue(r110, "it.tab_id");
        BigFaceTabInfoBean r111 = uG(r110.longValue());
        if (r111 == null) goto L12;
        r111.getEmojiGoodsList().clear();
        r111.getEmojiGoodsList().addAll(r2);
        goto L12
    }

    private final BigFaceModuleData v() {
        return (BigFaceModuleData) this.c.getValue();
    }

    private final void y(List<Long> r4, String r5) {
        GetBigEmojiGoodListReq r0 = new GetBigEmojiGoodListReq.Builder().tab_ids(r4).sequence(String.valueOf(System.currentTimeMillis())).build();
        r.o().I(r5, r0, new b(this, r4));
    }

    @Override // com.yy.hiyo.bigface.b
    public void H8(@NotNull String r4, long r5, int r7) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        GetTabTipsReq.Builder r0 = new GetTabTipsReq.Builder();
        r0.tab_id = r5;
        GetTabTipsReq r1 = r0.build();
        r.o().N(r4, r1, new e(this, r5, r7));
    }

    @Override // com.yy.hiyo.bigface.b
    public void Hl(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "roomId");
        if (v().getMBigFaceTabInfo().isEmpty() == false) goto L5;
        A();
    L5:
        L8(r3, v().getMBigFaceTabInfo().isEmpty(), null);
    }

    @Override // com.yy.hiyo.bigface.b
    public void L8(@NotNull final String r11, final boolean r12, @Nullable final com.yy.appbase.callback.b<List<FaceDbBean>> r13) {
        Intrinsics.checkNotNullParameter(r11, "roomId");
        String r0 = com.yy.appbase.account.a.a().getString("key_big_face_req_version", "");
        GetTabListReq.Builder r1 = new GetTabListReq.Builder();
        if (r12 == true) goto L5;
        r1.version(r0);
    L5:
        ArrayList r2 = new ArrayList();
        r2.add(Integer.valueOf(EmojiCase.EMOJI_CASE_NONE.getValue()));
        r2.add(Integer.valueOf(EmojiCase.EMOJI_CASE_VIDEO_ROOM.getValue()));
        r1.cases = r2;
        GetTabListReq r3 = r1.build();
        r r4 = r.o();
        final String r9 = this.a + ".获取网络大表情tab数据";
        r4.N(r11, r3, new RoomBigFaceServices$requestDataService$1(this, r12, r11, r13, r9));
    }

    @Override // com.yy.hiyo.bigface.b
    public void PE(@NotNull String r2, int r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "roomId");
        if (r4 == false) goto L5;
        com.yy.hiyo.bigface.base.data.bean.c r5 = null;
    L6:
        this.d = r5;
        return;
    L5:
        r5 = new com.yy.hiyo.bigface.base.data.bean.c(r2, r3);
        goto L6
    }

    @Override // com.yy.hiyo.bigface.b
    @NotNull
    public BigFaceTabTipBean R8(long r3) {
        BigFaceTabTipBean r4 = this.b.m(h.a(new Object[]{Long.valueOf(r3)}));
        Intrinsics.checkNotNullExpressionValue(r4, "bigFaceTabTipCache.get(J…Key.buildCacheKey(tabId))");
        return r4;
    }

    @Override // com.yy.hiyo.bigface.b
    @Nullable
    public FaceDbBean Su(@Nullable String r6) {
        if (r6 != null) goto L4;
    L7:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L11;
        return null;
    L11:
        Iterator<T> r1 = v().getMBigFaceTabInfo().iterator();
    L13:
        if (r1.hasNext() == false) goto L20;
        Iterator<FaceDbBean> r2 = ((BigFaceTabInfoBean) r1.next()).getEmojiList().iterator();
    L16:
        if (r2.hasNext() == false) goto L13;
        FaceDbBean r3 = r2.next();
        if (Intrinsics.c(r3.getFaceId(), r6) == false) goto L16;
        return r3;
    L20:
        return null;
    L4:
        if (r6.length() == 0) goto L7;
        r0 = false;
        goto L9
    }

    @Override // com.yy.hiyo.bigface.b
    @NotNull
    public BigFaceModuleData a() {
        return v();
    }

    @Override // com.yy.hiyo.bigface.b
    public void hb(long r2) {
        BigFaceTabTipBean r0 = this.f;
        if (r0 == null) goto L6;
        r0.setValue("kvo_countdown", Long.valueOf(r2));
        return;
    }

    @Override // com.yy.hiyo.bigface.b
    public void kx(int r2, int r3, @NotNull String r4, @NotNull String r5, long r6, @NotNull com.yy.appbase.callback.b<Long> r8) {
        Intrinsics.checkNotNullParameter(r4, "goodsId");
        Intrinsics.checkNotNullParameter(r5, "version");
        Intrinsics.checkNotNullParameter(r8, "callback");
        m.l(this.a, "gearId " + r2 + ", version " + r5 + ", goodsId " + r4, new Object[0]);
        r.o().H(new BuyGoodsReq.Builder().gear_id(Integer.valueOf(r2)).currency_type(Integer.valueOf(r3)).goods_id(r4).version(r5).build(), new c(this, r8));
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r4) {
        if (r4 != null) goto L5;
    L7:
        boolean r5 = false;
    L8:
        if (r5 == false) goto L11;
        m.l(this.a, "账号切换，重新请求", new Object[0]);
        L8("", true, null);
        return;
    L11:
        return;
    L5:
        if (r4.a != com.yy.framework.core.e.s) goto L7;
        r5 = true;
        goto L8
    }

    @Nullable
    public final FaceDbBean t(@Nullable String r9, long r10) {
        if (r9 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        FaceDbBean r3 = null;
        if (r2 == false) goto L12;
        return null;
    L12:
        Iterator<T> r4 = v().getMBigFaceTabInfo().iterator();
    L14:
        if (r4.hasNext() == false) goto L21;
        Object r5 = r4.next();
        if (((BigFaceTabInfoBean) r5).getTabId() != r10) goto L18;
        boolean r6 = true;
    L19:
        if (r6 == false) goto L14;
    L22:
        BigFaceTabInfoBean r7 = (BigFaceTabInfoBean) r5;
        if (r7 == null) goto L40;
        Iterator<FaceDbBean> r11 = r7.getEmojiList().iterator();
    L26:
        if (r11.hasNext() == false) goto L31;
        FaceDbBean r12 = r11.next();
        if (Intrinsics.c(r12.getFaceId(), r9) == false) goto L26;
        r3 = r12;
    L31:
        return r3;
    L40:
        return null;
    L18:
        r6 = false;
        goto L19
    L21:
        r5 = null;
        goto L22
    L5:
        if (r9.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    @Override // com.yy.hiyo.bigface.b
    @Nullable
    public BigFaceTabInfoBean uG(long r6) {
        Iterator<T> r0 = v().getMBigFaceTabInfo().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        BigFaceTabInfoBean r1 = (BigFaceTabInfoBean) r0.next();
        if (r6 != r1.getTabId()) goto L4;
        return r1;
    L8:
        return null;
    }

    @NotNull
    public final String x() {
        return this.a;
    }

    public void z(@NotNull String r2, long r3, @NotNull Function1<? super Boolean, Unit> r5) {
        Intrinsics.checkNotNullParameter(r2, "roomId");
        Intrinsics.checkNotNullParameter(r5, "callback");
        GetEmojiTaskStatusReq r4 = new GetEmojiTaskStatusReq.Builder().tab_id(Long.valueOf(r3)).build();
        r.o().N(r2, r4, new d(r5, this));
    }
}
