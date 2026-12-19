package com.yy.hiyo.channel.service.certification;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.hiyo.channel.base.service.certification.CertificationData;
import com.yy.hiyo.channel.base.service.certification.CertificationItem;
import com.yy.hiyo.channel.service.d;
import com.yy.hiyo.proto.callback.k;
import java.util.Iterator;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.srv.fmgrowup.FmOfficialAttestationTag;
import net.ihago.ymicro.srv.fmgrowup.FmOfficialAttestationType;
import net.ihago.ymicro.srv.fmgrowup.GetFmOfficialAttestationTagReq;
import net.ihago.ymicro.srv.fmgrowup.GetFmOfficialAttestationTagRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelCertificationService extends com.yy.hiyo.channel.service.a implements com.yy.hiyo.channel.base.service.certification.a {

    @NotNull
    private final j d;

    @SourceDebugExtension
    public static final class a implements com.yy.appbase.callback.b<CertificationData> {
        final /* synthetic */ com.yy.appbase.callback.b<CertificationItem> a;

        a(com.yy.appbase.callback.b<CertificationItem> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(CertificationData r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.appbase.callback.b<CertificationItem> r5 = this.a;
            if (r5 == null) goto L6;
            r5.W8(r2, r3, new Object[0]);
            return;
        }

        public void a(@NotNull CertificationData r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r4, "ext");
            Iterator<T> r5 = r3.getList().iterator();
        L4:
            if (r5.hasNext() == false) goto L8;
            Object r6 = r5.next();
            if (((CertificationItem) r6).isValid() == false) goto L4;
        L9:
            CertificationItem r7 = (CertificationItem) r6;
            if (r7 == null) goto L14;
            com.yy.appbase.callback.b<CertificationItem> r0 = this.a;
            if (r0 == null) goto L21;
            r0.O1(r7, new Object[0]);
            return;
        L21:
            return;
        L14:
            com.yy.appbase.callback.b<CertificationItem> r8 = this.a;
            if (r8 == null) goto L23;
            r8.W8(0, "CertificationData empty", new Object[0]);
            return;
        L23:
            return;
        L8:
            r6 = null;
            goto L9
        }
    }

    public static final class b extends k<GetFmOfficialAttestationTagRes> {
        final /* synthetic */ ChannelCertificationService g;
        final /* synthetic */ com.yy.appbase.callback.b<CertificationData> h;

        b(ChannelCertificationService r1, com.yy.appbase.callback.b<CertificationData> r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetFmOfficialAttestationTagRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            com.yy.appbase.callback.b<CertificationData> r0 = this.h;
            if (r0 == null) goto L6;
            r0.W8(r4, r3, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetFmOfficialAttestationTagRes) r1, r2, r4);
        }

        public void x(@NotNull GetFmOfficialAttestationTagRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            if (q(r3) == false) goto L7;
            ChannelCertificationService.Nh(this.g, r2);
            com.yy.appbase.callback.b<CertificationData> r4 = this.h;
            if (r4 == null) goto L11;
            r4.O1(ChannelCertificationService.Th(this.g), new Object[0]);
            return;
        L11:
            return;
        L7:
            com.yy.appbase.callback.b<CertificationData> r6 = this.h;
            if (r6 == null) goto L13;
            r6.W8((int) r3, "onResponse error code", new Object[0]);
            return;
        }
    }

    public ChannelCertificationService(@NotNull final d r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
        this.d = kotlin.k.b(new ChannelCertificationService$data$2(r2));
    }

    public static final /* synthetic */ void Nh(ChannelCertificationService r0, GetFmOfficialAttestationTagRes r1) {
        r0.Wh(r1);
    }

    public static final /* synthetic */ CertificationData Th(ChannelCertificationService r0) {
        return r0.bi();
    }

    private final void Wh(GetFmOfficialAttestationTagRes r5) {
        bi().setCached(true);
        bi().getList().clear();
        Iterator<FmOfficialAttestationTag> r6 = r5.fm_official_attestation_tags.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        FmOfficialAttestationTag r0 = r6.next();
        CertificationItem r1 = new CertificationItem();
        Boolean r2 = r0.is_offical_valid;
        Intrinsics.checkNotNullExpressionValue(r2, "tag.is_offical_valid");
        r1.setValid(r2.booleanValue());
        Integer r3 = r0.attestation_type;
        Intrinsics.checkNotNullExpressionValue(r3, "tag.attestation_type");
        r1.setType(r3.intValue());
        String r4 = r0.tag_for_avatar;
        Intrinsics.checkNotNullExpressionValue(r4, "tag.tag_for_avatar");
        r1.setTagIcon(r4);
        String r7 = r0.tag_icon;
        Intrinsics.checkNotNullExpressionValue(r7, "tag.tag_icon");
        r1.setPrefixIcon(r7);
        String r8 = r0.tag_tail;
        Intrinsics.checkNotNullExpressionValue(r8, "tag.tag_tail");
        r1.setMedalIcon(r8);
        bi().getList().add(r1);
        goto L4
    }

    private final CertificationData bi() {
        return (CertificationData) this.d.getValue();
    }

    @Override // com.yy.hiyo.channel.base.service.certification.a
    public void R2(@Nullable com.yy.appbase.callback.b<CertificationItem> r2) {
        Zh(new a(r2));
    }

    public void Zh(@Nullable com.yy.appbase.callback.b<CertificationData> r4) {
        if (bi().isCached() == false) goto L6;
        if (r4 == null) goto L8;
        r4.O1(bi(), new Object[0]);
        return;
    L8:
        return;
    L6:
        GetFmOfficialAttestationTagReq r0 = new GetFmOfficialAttestationTagReq.Builder().cid(this.a.e()).attestation_types(r.e(Integer.valueOf(FmOfficialAttestationType.OFFICIAL_ATTESTATION_ACTIVE.getValue()))).build();
        com.yy.hiyo.proto.r.o().H(r0, new b(this, r4));
    }

    @Override // com.yy.hiyo.channel.service.a, com.yy.hiyo.channel.base.service.pluginservice.a, com.yy.hiyo.channel.base.service.f
    public void onDestroy() {
        bi().setCached(false);
    }
}
