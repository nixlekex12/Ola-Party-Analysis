package com.yy.hiyo.channel.component.profile.honor;

import androidx.lifecycle.t;
import com.squareup.wire.AndroidMessage;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.d2;
import com.yy.hiyo.channel.base.bean.u1;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.usercard.CardConf;
import net.ihago.money.api.usercard.CardConfList;
import net.ihago.money.api.usercard.GetIdentifyCardConfigReq;
import net.ihago.money.api.usercard.GetIdentifyCardConfigRes;
import net.ihago.money.api.usercard.GetUserIdentifyCardReq;
import net.ihago.money.api.usercard.GetUserIdentifyCardRes;
import net.ihago.money.api.usercard.GetVipBrandAndAuthReq;
import net.ihago.money.api.usercard.GetVipBrandAndAuthRes;
import net.ihago.money.api.usercard.SimpleCardInfo;
import net.ihago.money.api.usercard.VipBrand;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class e {

    @NotNull
    public static final a b = null;

    @NotNull
    private final t<d2> a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b extends com.yy.hiyo.proto.callback.k<GetIdentifyCardConfigRes> {
        final /* synthetic */ String g;
        final /* synthetic */ e h;

        b(String r1, e r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetIdentifyCardConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetIdentifyCardConfigRes) r1, r2, r4);
        }

        public void x(@NotNull GetIdentifyCardConfigRes r17, long r18, @Nullable String r20) {
            Intrinsics.checkNotNullParameter(r17, "res");
            super.w(r17, r18, r20);
            com.yy.base.logger.m.l("HonorDataModel", "reqIdentifyCardConfig onResponse " + r17.same_version + ", " + this.g, new Object[0]);
            if (r17.same_version.booleanValue() == true) goto L18;
            ArrayList r11 = new ArrayList();
            LinkedHashMap r10 = new LinkedHashMap();
            List<Integer> r2 = r17.ignore_medal_ids;
            if (r2 == null) goto L10;
            Iterator<T> r3 = r2.iterator();
        L8:
            if (r3.hasNext() == false) goto L10;
            Integer r4 = (Integer) r3.next();
            Intrinsics.checkNotNullExpressionValue(r4, "it");
            r11.add(r4);
        L10:
            List<d2.a> r5 = this.h.f(r17.pay_level_conf);
            List<d2.a> r6 = this.h.f(r17.recharge_conf);
            List<d2.a> r7 = this.h.f(r17.family_conf);
            List<d2.a> r8 = this.h.f(r17.noble_conf);
            List<d2.a> r9 = this.h.f(r17.vid_conf);
            List<d2.a> r12 = this.h.f(r17.user_level_conf);
            List<d2.a> r15 = this.h.f(r17.custom_medal_conf);
            Set<Map.Entry<Integer, CardConfList>> r13 = r17.extra_card_conf.entrySet();
            e r14 = this.h;
            Iterator<T> r16 = r13.iterator();
        L12:
            if (r16.hasNext() == false) goto L14;
            Map.Entry r19 = (Map.Entry) r16.next();
            Object r110 = r19.getKey();
            Intrinsics.checkNotNullExpressionValue(r110, "it.key");
            r10.put(r110, r14.f(((CardConfList) r19.getValue()).conf));
            goto L12
        L14:
            List<d2.a> r111 = this.h.f(r17.family_member_conf);
            String r112 = r17.version;
            Intrinsics.checkNotNullExpressionValue(r112, "res.version");
            d2 r21 = new d2(r5, r6, r7, r8, r9, r12, r10, r11, r112, r111, this.h.f(r17.vip_shading_conf), r15);
            e.e(this.h, r21);
            e.d(this.h).q(r21);
            return;
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.k<GetVipBrandAndAuthRes> {
        final /* synthetic */ Function1<VipBrand, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super VipBrand, Unit> r1, String r2) {
            this.g = r1;
            super(r2);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetVipBrandAndAuthRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            this.g.invoke(null);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetVipBrandAndAuthRes) r1, r2, r4);
        }

        public void x(@NotNull GetVipBrandAndAuthRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            this.g.invoke(r2.info);
        }
    }

    @SourceDebugExtension
    public static final class d extends com.yy.hiyo.proto.callback.k<GetUserIdentifyCardRes> {
        final /* synthetic */ com.yy.appbase.callback.b<List<u1>> g;

        d(com.yy.appbase.callback.b<List<u1>> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetUserIdentifyCardRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.appbase.callback.b<List<u1>> r0 = this.g;
            if (r0 == null) goto L6;
            r0.W8(r4, r3, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetUserIdentifyCardRes) r1, r2, r4);
        }

        public void x(@NotNull GetUserIdentifyCardRes r7, long r8, @Nullable String r10) {
            Intrinsics.checkNotNullParameter(r7, "res");
            super.w(r7, r8, r10);
            if (r.u(r8) == false) goto L15;
            ArrayList r9 = new ArrayList();
            List<SimpleCardInfo> r11 = r7.cards;
            if (r11 == null) goto L10;
            Iterator<T> r12 = r11.iterator();
        L8:
            if (r12.hasNext() == false) goto L10;
            SimpleCardInfo r13 = (SimpleCardInfo) r12.next();
            Integer r0 = r13.card_type;
            Intrinsics.checkNotNullExpressionValue(r0, "it.card_type");
            int r1 = r0.intValue();
            Integer r2 = r13.level;
            Intrinsics.checkNotNullExpressionValue(r2, "it.level");
            r9.add(new u1(r1, r2.intValue(), r13.name, r13.fid, r13.sub_type));
        L10:
            com.yy.base.logger.m.l("HonorDataModel", "reqUserTags " + r9.size(), new Object[0]);
            com.yy.appbase.callback.b<List<u1>> r14 = this.g;
            if (r14 == null) goto L16;
            r14.O1(r9, new Object[0]);
            return;
        L16:
            return;
        }
    }

    static {
        b = new a(null);
    }

    public e(@NotNull t<d2> r2) {
        Intrinsics.checkNotNullParameter(r2, "userTagConfigs");
        this.a = r2;
        g();
    }

    public static /* synthetic */ void a(d2 r0) {
        n(r0);
    }

    public static /* synthetic */ void b(d2 r0, e r1) {
        i(r0, r1);
    }

    public static /* synthetic */ void c(e r0) {
        h(r0);
    }

    public static final /* synthetic */ t d(e r0) {
        return r0.a;
    }

    public static final /* synthetic */ void e(e r0, d2 r1) {
        r0.m(r1);
    }

    private final void g() {
        com.yy.base.logger.m.l("HonorDataModel", "loadFromLocal", new Object[0]);
        u.q(new com.yy.hiyo.channel.component.profile.honor.c(this));
    }

    private static final void h(final e r6) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        final d2 r2 = (d2) com.yy.base.utils.json.a.j(com.yy.base.utils.filestorage.b.l().t(true, "user_tag_config_file"), d2.class);     // Catch: Exception -> L10
        StringBuilder r4 = new StringBuilder();     // Catch: Exception -> L10
        r4.append("loadFromLocal ");     // Catch: Exception -> L10
        if (r2 == null) goto L7;
        String r5 = r2.j();     // Catch: Exception -> L10
        if (r5 == null) goto L7;
    L8:
        r4.append(r5);     // Catch: Exception -> L10
        com.yy.base.logger.m.l("HonorDataModel", r4.toString(), new Object[0]);     // Catch: Exception -> L10
        u.W(new com.yy.hiyo.channel.component.profile.honor.d(r2, r6));     // Catch: Exception -> L10
        return;
    L7:
        r5 = "";
    L10:
        e = move-exception;
        e.printStackTrace();
        r6.j();
        com.yy.base.logger.m.l("HonorDataModel", "loadFromLocal " + e, new Object[0]);
    }

    private static final void i(d2 r1, e r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r1 == null) goto L5;
        r2.a.q(r1);
    L5:
        r2.j();
    }

    private final void m(final d2 r4) {
        com.yy.base.logger.m.l("HonorDataModel", "saveToFile " + r4.j(), new Object[0]);
        u.q(new com.yy.hiyo.channel.component.profile.honor.b(r4));
    }

    private static final void n(d2 r3) {
        Intrinsics.checkNotNullParameter(r3, "$userTags");
        String r4 = com.yy.base.utils.json.a.o(r3);
        com.yy.base.utils.filestorage.b.l().D(true, r4, "user_tag_config_file");
    }

    @NotNull
    public final List<d2.a> f(@Nullable List<CardConf> r13) {
        if (r13 != null) goto L4;
        r13 = kotlin.collections.r.m();
    L4:
        ArrayList r0 = new ArrayList(kotlin.collections.r.w(r13, 10));
        Iterator<T> r14 = r13.iterator();
    L6:
        if (r14.hasNext() == false) goto L8;
        CardConf r1 = (CardConf) r14.next();
        Integer r2 = r1.level;
        Intrinsics.checkNotNullExpressionValue(r2, "it.level");
        int r3 = r2.intValue();
        Integer r4 = r1.tag_style;
        Intrinsics.checkNotNullExpressionValue(r4, "it.tag_style");
        int r5 = r4.intValue();
        String r6 = r1.icon_url;
        Intrinsics.checkNotNullExpressionValue(r6, "it.icon_url");
        String r7 = r1.bg_url;
        Intrinsics.checkNotNullExpressionValue(r7, "it.bg_url");
        String r8 = r1.jump_url;
        Intrinsics.checkNotNullExpressionValue(r8, "it.jump_url");
        String r9 = r1.sub_type;
        Intrinsics.checkNotNullExpressionValue(r9, "it.sub_type");
        String r10 = r1.name;
        Intrinsics.checkNotNullExpressionValue(r10, "it.name");
        String r11 = r1.color;
        Intrinsics.checkNotNullExpressionValue(r11, "it.color");
        r0.add(new d2.a(r3, r5, r6, r7, r8, r9, r10, r11));
        goto L6
    L8:
        return r0;
    }

    public final void j() {
        d2 r0 = this.a.f();
        if (r0 == null) goto L6;
        String r1 = r0.j();
        if (r1 == null) goto L6;
    L7:
        GetIdentifyCardConfigReq r2 = new GetIdentifyCardConfigReq(r1).newBuilder().build();
        com.yy.base.logger.m.l("HonorDataModel", "reqIdentifyCardConfig " + r1, new Object[0]);
        r.o().H(r2, new b(r1, this));
        return;
    L6:
        r1 = "";
        goto L7
    }

    public final void k(@NotNull Function1<? super VipBrand, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        r.o().H(new GetVipBrandAndAuthReq.Builder().fix_uid(Long.valueOf(com.yy.appbase.account.b.n())).build(), new c(r5, "HonorDataModel reqMyVipBrand"));
    }

    public final void l(long r2, int r4, @Nullable com.yy.appbase.callback.b<List<u1>> r5) {
        GetUserIdentifyCardReq r3 = new GetUserIdentifyCardReq(Long.valueOf(r2), Integer.valueOf(r4)).newBuilder().build();
        r.o().H(r3, new d(r5));
    }
}
