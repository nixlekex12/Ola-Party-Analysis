package com.yy.hiyo.channel.service.tag;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelTagData;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.l1;
import com.yy.hiyo.channel.base.service.m0;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.newuserlabel.GetMicGiftReq;
import net.ihago.money.api.newuserlabel.InquireLabelReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class TagService extends com.yy.hiyo.channel.service.a implements l1 {

    @NotNull
    public static final a h = null;

    @NotNull
    private final ChannelTagData d;

    @NotNull
    private final net.ihago.money.api.newuserlabel.a f;
    private int g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements m0 {
        final /* synthetic */ TagService a;
        final /* synthetic */ m0 b;

        b(TagService r1, m0 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.m0
        public void onError(int r2, @Nullable String r3) {
            m0 r0 = this.b;
            if (r0 == null) goto L6;
            r0.onError(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.m0
        public void onSuccess(int r5) {
            TagService.Nh(this.a, r5);
            SharedPreferences.Editor r0 = com.yy.hiyo.channel.utils.b.a.a().edit();
            Intrinsics.checkNotNullExpressionValue(r0, "editor");
            r0.putInt("key_is_new_comer_user" + com.yy.appbase.account.b.n(), r5);
            r0.apply();
            m0 r1 = this.b;
            if (r1 == null) goto L6;
            r1.onSuccess(r5);
            return;
        }
    }

    static {
        h = new a(null);
    }

    public TagService(@Nullable j r4) {
        super(r4);
        p0.a r5 = p0.a;
        Object r6 = net.ihago.money.api.newuserlabel.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r6, "T::class.java.newInstance()");
        this.f = (net.ihago.money.api.newuserlabel.a) ((l) r6);
        this.d = new ChannelTagData();
        this.g = com.yy.hiyo.channel.utils.b.a.a().getInt("key_is_new_comer_user" + com.yy.appbase.account.b.n(), -1);
    }

    public static final /* synthetic */ void Nh(TagService r0, int r1) {
        r0.g = r1;
    }

    @Override // com.yy.hiyo.channel.base.service.l1
    public void Cd() {
        ChannelTagItem r0 = this.a.x().U5(null).baseInfo.tag.getFirstTag();
        if (TextUtils.isEmpty(r0.getTagId()) == false) goto L5;
        this.d.setValue("tagInfo", null);
        return;
    L5:
        this.d.setValue("tagInfo", r0);
    }

    @Override // com.yy.hiyo.channel.base.service.l1
    public void P0(long r3, @Nullable final com.yy.hiyo.channel.base.service.video.a r5) {
        GetMicGiftReq r4 = new GetMicGiftReq.Builder().cid(this.a.e()).uid(Long.valueOf(r3)).build();
        net.ihago.money.api.newuserlabel.a r6 = this.f;
        Intrinsics.checkNotNullExpressionValue(r4, HiAnalyticsConstant.Direction.REQUEST);
        r6.a(r4).a().a(new TagService$getInviteNewUserGift$1(this, r5)).a(new TagService$getInviteNewUserGift$2(this, r5));
    }

    @Override // com.yy.hiyo.channel.base.service.l1
    @NotNull
    public ChannelTagData a() {
        return this.d;
    }

    @Override // com.yy.hiyo.channel.base.service.l1
    public boolean d1() {
        if (this.g != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.channel.base.service.l1
    public boolean g5() {
        if (this.g == 1) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // com.yy.hiyo.channel.base.service.l1
    public void me(long r3, @Nullable final m0 r5) {
        InquireLabelReq r4 = new InquireLabelReq.Builder().uids(r.r(new Long[]{Long.valueOf(r3)})).build();
        net.ihago.money.api.newuserlabel.a r6 = this.f;
        Intrinsics.checkNotNullExpressionValue(r4, HiAnalyticsConstant.Direction.REQUEST);
        r6.b(r4).a().a(new TagService$getNewUserLabel$1(this, r5)).a(new TagService$getNewUserLabel$2(this, r5));
    }

    @Override // com.yy.hiyo.channel.base.service.l1
    public boolean oc() {
        if (this.g != 2) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.channel.base.service.l1
    public boolean p() {
        if (this.g <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.channel.service.a
    public void sh(boolean r2, @NotNull ChannelDetailInfo r3, @NotNull x r4) {
        Intrinsics.checkNotNullParameter(r3, "info");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.sh(r2, r3, r4);
        ChannelTagItem r5 = r3.baseInfo.tag.getFirstTag();
        if (TextUtils.isEmpty(r5.getTagId()) == false) goto L5;
        this.d.setValue("tagInfo", null);
        return;
    L5:
        this.d.setValue("tagInfo", r5);
    }

    @Override // com.yy.hiyo.channel.base.service.l1
    public void t2(@Nullable m0 r5) {
        m.l(com.yy.appbase.extensions.b.a(this), "getIsNewUser, cached newUserType=" + this.g, new Object[0]);
        if (this.g == 0) goto L5;
        me(com.yy.appbase.account.b.n(), new b(this, r5));
        return;
    L5:
        if (r5 == null) goto L9;
        r5.onSuccess(0);
        return;
    }

    @Override // com.yy.hiyo.channel.service.a
    public void xh() {
        super.xh();
        this.d.setValue("tagInfo", null);
    }
}
