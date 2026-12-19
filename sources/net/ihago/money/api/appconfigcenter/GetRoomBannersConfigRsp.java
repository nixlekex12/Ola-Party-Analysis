package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRoomBannersConfigRsp extends AndroidMessage<GetRoomBannersConfigRsp, Builder> {
    public static final ProtoAdapter<GetRoomBannersConfigRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomBannersConfigRsp> CREATOR = null;
    public static final String DEFAULT_PROMPT = "";
    public static final AdvertiseRetCode DEFAULT_RESULT = null;
    public static final Long DEFAULT_SEQUENCE = null;
    public static final Long DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _result_value;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.RoomBanner#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public final List<RoomBanner> banners;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String prompt;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.AdvertiseRetCode#ADAPTER", tag = 1)
    public final AdvertiseRetCode result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 3)
    public final Long sequence;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 4)
    public final Long version;

    public static final class Builder extends Message.Builder<GetRoomBannersConfigRsp, Builder> {
        private int _result_value;
        public List<RoomBanner> banners;
        public String prompt;
        public AdvertiseRetCode result;
        public long sequence;
        public long version;

        public Builder() {
            this.banners = Internal.newMutableList();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._result_value = r1;
            return r1;
        }

        public Builder banners(List<RoomBanner> r1) {
            Internal.checkElementsNotNull(r1);
            this.banners = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomBannersConfigRsp build() {
            return new GetRoomBannersConfigRsp(this.result, this._result_value, this.prompt, Long.valueOf(this.sequence), Long.valueOf(this.version), this.banners, super.buildUnknownFields());
        }

        public Builder prompt(String r1) {
            this.prompt = r1;
            return this;
        }

        public Builder result(AdvertiseRetCode r2) {
            this.result = r2;
            if (r2 == AdvertiseRetCode.UNRECOGNIZED) goto L5;
            this._result_value = r2.getValue();
        L5:
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }

        public Builder version(Long r3) {
            this.version = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoomBannersConfigRsp> r0 = ProtoAdapter.newMessageAdapter(GetRoomBannersConfigRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RESULT = AdvertiseRetCode.kRetCodeOK;
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_VERSION = 0L;
    }

    public GetRoomBannersConfigRsp(AdvertiseRetCode r9, int r10, String r11, Long r12, Long r13, List<RoomBanner> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetRoomBannersConfigRsp(AdvertiseRetCode r2, int r3, String r4, Long r5, Long r6, List<RoomBanner> r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_RESULT.getValue();
        this.result = r2;
        this._result_value = r3;
        this.prompt = r4;
        this.sequence = r5;
        this.version = r6;
        this.banners = Internal.immutableCopyOf("banners", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoomBannersConfigRsp) == true) goto L8;
        return false;
    L8:
        GetRoomBannersConfigRsp r6 = (GetRoomBannersConfigRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._result_value), Integer.valueOf(r6._result_value)) == false) goto L23;
        if (Internal.equals(this.prompt, r6.prompt) == false) goto L23;
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L23;
        if (Internal.equals(this.version, r6.version) == false) goto L23;
        if (this.banners.equals(r6.banners) == false) goto L23;
        return true;
    }

    public final int getResultValue() {
        return this._result_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        AdvertiseRetCode r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._result_value) * 37;
        String r6 = this.prompt;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.sequence;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.version;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.banners.hashCode();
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
        r0.result = this.result;
        Builder.access$002(r0, this._result_value);
        r0.prompt = this.prompt;
        r0.sequence = this.sequence.longValue();
        r0.version = this.version.longValue();
        r0.banners = Internal.copyOf(this.banners);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
