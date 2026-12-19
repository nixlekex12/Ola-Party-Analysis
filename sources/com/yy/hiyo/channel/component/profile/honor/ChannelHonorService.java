package com.yy.hiyo.channel.component.profile.honor;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.d2;
import com.yy.hiyo.channel.base.bean.e2;
import com.yy.hiyo.channel.base.bean.h0;
import com.yy.hiyo.channel.base.bean.u1;
import com.yy.hiyo.channel.base.service.b1;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.usercard.ECardType;
import net.ihago.money.api.usercard.UserCardNotify;
import net.ihago.money.api.usercard.VipBrand;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelHonorService implements com.yy.hiyo.channel.base.service.l {

    @NotNull
    public static final a j = null;
    private long a;

    @NotNull
    private t<d2> b;

    @NotNull
    private t<List<u1>> c;

    @NotNull
    private final kotlin.j d;
    private boolean f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final com.yy.appbase.safelivedata.a<VipBrand> h;

    @NotNull
    private final n i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<List<? extends u1>> {
        final /* synthetic */ ChannelHonorService a;
        final /* synthetic */ com.yy.appbase.callback.b<List<e2>> b;
        final /* synthetic */ long c;

        b(ChannelHonorService r1, com.yy.appbase.callback.b<List<e2>> r2, long r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends u1> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r4, @Nullable String r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            com.yy.appbase.callback.b<List<e2>> r0 = this.b;
            if (r0 == null) goto L5;
            r0.W8(r4, r5, new Object[]{r6});
        L5:
            com.yy.base.logger.m.l("ChannelHonorService", "getUserTags onFail " + r4 + ",msg " + r5 + ' ', new Object[0]);
        }

        public void a(@Nullable List<u1> r7, @NotNull Object... r8) {
            Intrinsics.checkNotNullParameter(r8, "ext");
            List<e2> r9 = this.a.OE(r7);
            com.yy.appbase.callback.b<List<e2>> r0 = this.b;
            if (r0 == null) goto L11;
            boolean r2 = true;
            Object[] r3 = new Object[1];
            if (r7 != null) goto L7;
        L9:
            r2 = false;
        L10:
            r3[0] = Boolean.valueOf(r2);
            r0.O1(r9, r3);
            goto L11
        L7:
            if (r7.size() != r9.size()) goto L9;
        L11:
            ChannelHonorService.d(this.a, this.c, r7);
            com.yy.base.logger.m.l("ChannelHonorService", "getUserTags onSuccess " + r9.size() + ", " + r9, new Object[0]);
        }
    }

    static {
        j = new a(null);
    }

    public ChannelHonorService() {
        this.b = new t();
        this.c = new t();
        this.d = kotlin.k.b(new ChannelHonorService$mDataModel$2(this));
        this.g = kotlin.k.b(new ChannelHonorService$mDataOldModel$2(this));
        this.h = new com.yy.appbase.safelivedata.a();
        n r0 = new n();
        this.i = r0;
        r.o().B(r0);
        r0.a(new com.yy.hiyo.channel.component.profile.honor.a(this));
    }

    public static /* synthetic */ void b(ChannelHonorService r0, UserCardNotify r1) {
        c(r0, r1);
    }

    private static final void c(ChannelHonorService r1, UserCardNotify r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.q(r2);
    }

    public static final /* synthetic */ void d(ChannelHonorService r0, long r1, List r3) {
        r0.h(r1, r3);
    }

    public static final /* synthetic */ t e(ChannelHonorService r0) {
        return r0.b;
    }

    public static final /* synthetic */ void f(ChannelHonorService r0, boolean r1) {
        r0.f = r1;
    }

    private final void h(long r4, List<u1> r6) {
        if (r4 == com.yy.appbase.account.b.n()) goto L5;
        return;
    L5:
        this.c.q(r6);
    }

    private final e i() {
        return (e) this.d.getValue();
    }

    private final HonorDataOldModel l() {
        return (HonorDataOldModel) this.g.getValue();
    }

    private final e2 n(u1 r7, List<d2.a> r8) {
        if (r8 == null) goto L13;
        Iterator<T> r9 = r8.iterator();
    L6:
        if (r9.hasNext() == false) goto L13;
        d2.a r1 = (d2.a) r9.next();
        if (r7.d() != r1.d()) goto L6;
        if (kotlin.text.h.A(r7.f(), r1.f(), false, 2, null) == false) goto L6;
        return new e2(r1, r7.e(), r7.c(), r7.b());
    L13:
        return null;
    }

    private final void q(UserCardNotify r5) {
        if (r5.uri != UserCardNotify.URI.VipChange) goto L6;
        VipBrand r2 = r5.vip_change;
        com.yy.base.logger.m.l("ChannelHonorService", "handleUserCardNotify level: %d, is_frozen: %b", new Object[]{r2.curr_level, r2.is_frozen});
        p().q(r5.vip_change);
        return;
    }

    private final void s() {
        if ((System.currentTimeMillis() - this.a) <= 180000) goto L6;
        i().j();
        this.a = System.currentTimeMillis();
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.l
    public void Be() {
        i().k(new ChannelHonorService$reqMyVipBrand$1(this));
    }

    @Override // com.yy.hiyo.channel.base.service.l
    public void Gm(long r2, @Nullable b1 r4) {
        l().q(r2, r4);
    }

    @Override // com.yy.hiyo.channel.base.service.l
    @NotNull
    public List<e2> OE(@Nullable List<u1> r8) {
        ArrayList r0 = new ArrayList();
        boolean r1 = false;
        if (r8 == null) goto L65;
        Iterator<T> r9 = r8.iterator();
        boolean r2 = false;
    L6:
        if (r9.hasNext() == false) goto L64;
        u1 r3 = (u1) r9.next();
        int r4 = r3.b();
        List<d2.a> r6 = null;
        if (r4 != ECardType.CARD_TYPE_PAY_LEVEL.getValue()) goto L13;
        d2 r5 = this.b.f();
        if (r5 == null) goto L58;
        r6 = r5.g();
    L58:
        if (r6 != null) goto L59;
        com.yy.base.logger.m.l("ChannelHonorService", "getUserTagsFromConfig  is null " + r3, new Object[0]);
        goto L6
    L59:
        e2 r7 = n(r3, r6);
        if (r7 != null) goto L61;
        com.yy.base.logger.m.l("ChannelHonorService", "getUserTagsFromConfig   not find config " + r3, new Object[0]);
        r2 = true;
        goto L6
    L61:
        r0.add(r7);
        goto L6
    L13:
        if (r4 != ECardType.CARD_TYPE_FAMILY_MEDAL.getValue()) goto L18;
        d2 r10 = this.b.f();
        if (r10 == null) goto L58;
        r6 = r10.c();
        goto L58
    L18:
        if (r4 != ECardType.CARD_TYPE_RECHARGE_AGENCY.getValue()) goto L23;
        d2 r11 = this.b.f();
        if (r11 == null) goto L58;
        r6 = r11.h();
        goto L58
    L23:
        if (r4 != ECardType.CARD_TYPE_NOBLE.getValue()) goto L28;
        d2 r12 = this.b.f();
        if (r12 == null) goto L58;
        r6 = r12.f();
        goto L58
    L28:
        if (r4 != ECardType.CARD_TYPE_VIP.getValue()) goto L33;
        d2 r13 = this.b.f();
        if (r13 == null) goto L58;
        r6 = r13.k();
        goto L58
    L33:
        if (r4 != ECardType.CARD_TYPE_USER_GROWTH.getValue()) goto L38;
        d2 r14 = this.b.f();
        if (r14 == null) goto L58;
        r6 = r14.i();
        goto L58
    L38:
        if (r4 != ECardType.CARD_TYPE_FAMILY_MEMBER.getValue()) goto L43;
        d2 r15 = this.b.f();
        if (r15 == null) goto L58;
        r6 = r15.d();
        goto L58
    L43:
        if (r4 != ECardType.CARD_TYPE_VIP_SHADING.getValue()) goto L48;
        d2 r16 = this.b.f();
        if (r16 == null) goto L58;
        r6 = r16.l();
        goto L58
    L48:
        if (r4 != ECardType.CARD_TYPE_CUSTOM_MEDAL.getValue()) goto L52;
        d2 r17 = this.b.f();
        if (r17 == null) goto L58;
        r6 = r17.a();
        goto L58
    L52:
        d2 r18 = this.b.f();
        if (r18 == null) goto L58;
        Map<Integer, List<d2.a>> r19 = r18.b();
        if (r19 == null) goto L58;
        r6 = r19.get(Integer.valueOf(r3.b()));
        goto L58
    L64:
        r1 = r2;
    L65:
        if (r1 == false) goto L67;
        s();
    L67:
        return r0;
    }

    @Override // com.yy.hiyo.channel.base.service.l
    @Nullable
    public h0 Si(int r2) {
        return l().k(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.l
    @NotNull
    public t<d2> Ww() {
        return this.b;
    }

    @Override // com.yy.hiyo.channel.base.service.l
    public /* bridge */ /* synthetic */ LiveData ZC() {
        return p();
    }

    @Override // com.yy.hiyo.channel.base.service.l
    public void Zy(long r4, int r6, @Nullable com.yy.appbase.callback.b<List<e2>> r7) {
        com.yy.base.logger.m.l("ChannelHonorService", "getUserTags uid " + r4 + ", location " + r6, new Object[0]);
        i().l(r4, r6, new b(this, r7, r4));
    }

    @Override // com.yy.hiyo.channel.base.service.l
    @NotNull
    public List<Integer> fp() {
        return l().m();
    }

    @Override // com.yy.hiyo.channel.base.service.l
    @NotNull
    public t<List<u1>> gt() {
        return this.c;
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<VipBrand> p() {
        return this.h;
    }

    @Override // com.yy.hiyo.channel.base.service.l
    @Nullable
    public List<h0> sD(@NotNull List<Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "honorIds");
        return l().l(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.l
    public void sJ(long r2) {
        l().s(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.l
    public boolean u6(int r3, long r4) {
        h0 r5 = Si(r3);
        if (r5 != null) goto L5;
    L8:
        return false;
    L5:
        if (TextUtils.isEmpty(r5.f()) == true) goto L8;
        String r6 = p1.o("%s?uid=%s&%s", new Object[]{r5.f(), String.valueOf(r4), UriProvider.e()});
        c0 r7 = ServiceManagerProxy.d();
        Intrinsics.e(r7);
        ((i0) r7.U(i0.class)).nO(r6);
        return true;
    }

    @Override // com.yy.hiyo.channel.base.service.l
    public void uH(@NotNull List<Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "honorIds");
        l().t(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.l
    public void xy(@Nullable List<u1> r2) {
        this.c.q(r2);
    }
}
