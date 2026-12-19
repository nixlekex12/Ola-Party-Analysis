package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGiftPanelBannerInfoRsp extends AndroidMessage<GetGiftPanelBannerInfoRsp, Builder> {
    public static final ProtoAdapter<GetGiftPanelBannerInfoRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetGiftPanelBannerInfoRsp> CREATOR = null;
    public static final Integer DEFAULT_INFO_CODE = null;
    public static final Integer DEFAULT_RET_CODE = null;
    public static final Long DEFAULT_SEQUENCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.GiftPanelBannerInfo#ADAPTER", tag = 11)
    public final GiftPanelBannerInfo info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer info_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer ret_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sequence;

    public static final class Builder extends Message.Builder<GetGiftPanelBannerInfoRsp, Builder> {
        public GiftPanelBannerInfo info;
        public int info_code;
        public int ret_code;
        public long sequence;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGiftPanelBannerInfoRsp build() {
            return new GetGiftPanelBannerInfoRsp(Long.valueOf(this.sequence), Integer.valueOf(this.ret_code), Integer.valueOf(this.info_code), this.info, super.buildUnknownFields());
        }

        public Builder info(GiftPanelBannerInfo r1) {
            this.info = r1;
            return this;
        }

        public Builder info_code(Integer r1) {
            this.info_code = r1.intValue();
            return this;
        }

        public Builder ret_code(Integer r1) {
            this.ret_code = r1.intValue();
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetGiftPanelBannerInfoRsp> r0 = ProtoAdapter.newMessageAdapter(GetGiftPanelBannerInfoRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_RET_CODE = 0;
        DEFAULT_INFO_CODE = 0;
    }

    public GetGiftPanelBannerInfoRsp(Long r7, Integer r8, Integer r9, GiftPanelBannerInfo r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetGiftPanelBannerInfoRsp(Long r2, Integer r3, Integer r4, GiftPanelBannerInfo r5, ByteString r6) {
        super(ADAPTER, r6);
        this.sequence = r2;
        this.ret_code = r3;
        this.info_code = r4;
        this.info = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGiftPanelBannerInfoRsp) == true) goto L8;
        return false;
    L8:
        GetGiftPanelBannerInfoRsp r6 = (GetGiftPanelBannerInfoRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L19;
        if (Internal.equals(this.ret_code, r6.ret_code) == false) goto L19;
        if (Internal.equals(this.info_code, r6.info_code) == false) goto L19;
        if (Internal.equals(this.info, r6.info) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sequence;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.ret_code;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.info_code;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        GiftPanelBannerInfo r12 = this.info;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.sequence = this.sequence.longValue();
        r0.ret_code = this.ret_code.intValue();
        r0.info_code = this.info_code.intValue();
        r0.info = this.info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
