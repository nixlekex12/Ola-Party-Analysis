package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PunishReq extends AndroidMessage<PunishReq, Builder> {
    public static final ProtoAdapter<PunishReq> ADAPTER = null;
    public static final Parcelable.Creator<PunishReq> CREATOR = null;
    public static final String DEFAULT_EXTRA = "";
    public static final Integer DEFAULT_REPORT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.inform.srv.mgr.Basic#ADAPTER", tag = 10)
    public final Basic basic;

    @WireField(adapter = "net.ihago.inform.srv.mgr.BBSPunish#ADAPTER", tag = 20)
    public final BBSPunish bbs;

    @WireField(adapter = "net.ihago.inform.srv.mgr.ChannelPunish#ADAPTER", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final ChannelPunish channel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 23)
    public final String extra;

    @WireField(adapter = "net.ihago.inform.srv.mgr.IMPunish#ADAPTER", tag = 21)
    public final IMPunish im;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer report_type;

    public static final class Builder extends Message.Builder<PunishReq, Builder> {
        public Basic basic;
        public BBSPunish bbs;
        public ChannelPunish channel;
        public String extra;
        public IMPunish im;
        public int report_type;

        public Builder() {
        }

        public Builder basic(Basic r1) {
            this.basic = r1;
            return this;
        }

        public Builder bbs(BBSPunish r1) {
            this.bbs = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PunishReq build() {
            return new PunishReq(Integer.valueOf(this.report_type), this.basic, this.bbs, this.im, this.channel, this.extra, super.buildUnknownFields());
        }

        public Builder channel(ChannelPunish r1) {
            this.channel = r1;
            return this;
        }

        public Builder extra(String r1) {
            this.extra = r1;
            return this;
        }

        public Builder im(IMPunish r1) {
            this.im = r1;
            return this;
        }

        public Builder report_type(Integer r1) {
            this.report_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PunishReq> r0 = ProtoAdapter.newMessageAdapter(PunishReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_REPORT_TYPE = 0;
    }

    public PunishReq(Integer r9, Basic r10, BBSPunish r11, IMPunish r12, ChannelPunish r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public PunishReq(Integer r2, Basic r3, BBSPunish r4, IMPunish r5, ChannelPunish r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.report_type = r2;
        this.basic = r3;
        this.bbs = r4;
        this.im = r5;
        this.channel = r6;
        this.extra = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PunishReq) == true) goto L8;
        return false;
    L8:
        PunishReq r6 = (PunishReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.report_type, r6.report_type) == false) goto L23;
        if (Internal.equals(this.basic, r6.basic) == false) goto L23;
        if (Internal.equals(this.bbs, r6.bbs) == false) goto L23;
        if (Internal.equals(this.im, r6.im) == false) goto L23;
        if (Internal.equals(this.channel, r6.channel) == false) goto L23;
        if (Internal.equals(this.extra, r6.extra) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.report_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Basic r6 = this.basic;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        BBSPunish r9 = this.bbs;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        IMPunish r12 = this.im;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        ChannelPunish r15 = this.channel;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.extra;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.report_type = this.report_type.intValue();
        r0.basic = this.basic;
        r0.bbs = this.bbs;
        r0.im = this.im;
        r0.channel = this.channel;
        r0.extra = this.extra;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
