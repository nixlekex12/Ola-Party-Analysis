package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetAdvertiseConfigRsp extends AndroidMessage<GetAdvertiseConfigRsp, Builder> {
    public static final ProtoAdapter<GetAdvertiseConfigRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetAdvertiseConfigRsp> CREATOR = null;
    public static final Integer DEFAULT_CONDITION_ID = null;
    public static final String DEFAULT_PROMPT = "";
    public static final AdvertiseRetCode DEFAULT_RESULT = null;
    public static final Long DEFAULT_SEQUENCE = null;
    public static final Long DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _result_value;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.CommonAdvertiseInfo#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 10)
    public final Map<Integer, CommonAdvertiseInfo> ads;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer condition_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 100)
    public final Map<String, String> extras;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String prompt;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.AdvertiseRetCode#ADAPTER", tag = 1)
    public final AdvertiseRetCode result;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.SdkConfig#ADAPTER", tag = 12)
    public final SdkConfig sdk_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 3)
    public final Long sequence;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 4)
    public final Long version;

    public static final class Builder extends Message.Builder<GetAdvertiseConfigRsp, Builder> {
        private int _result_value;
        public Map<Integer, CommonAdvertiseInfo> ads;
        public int condition_id;
        public Map<String, String> extras;
        public String prompt;
        public AdvertiseRetCode result;
        public SdkConfig sdk_config;
        public long sequence;
        public long version;

        public Builder() {
            this.ads = Internal.newMutableMap();
            this.extras = Internal.newMutableMap();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._result_value = r1;
            return r1;
        }

        public Builder ads(Map<Integer, CommonAdvertiseInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.ads = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetAdvertiseConfigRsp build() {
            return new GetAdvertiseConfigRsp(this.result, this._result_value, this.prompt, Long.valueOf(this.sequence), Long.valueOf(this.version), this.ads, Integer.valueOf(this.condition_id), this.sdk_config, this.extras, super.buildUnknownFields());
        }

        public Builder condition_id(Integer r1) {
            this.condition_id = r1.intValue();
            return this;
        }

        public Builder extras(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.extras = r1;
            return this;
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

        public Builder sdk_config(SdkConfig r1) {
            this.sdk_config = r1;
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
        ProtoAdapter<GetAdvertiseConfigRsp> r0 = ProtoAdapter.newMessageAdapter(GetAdvertiseConfigRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RESULT = AdvertiseRetCode.kRetCodeOK;
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_VERSION = 0L;
        DEFAULT_CONDITION_ID = 0;
    }

    public GetAdvertiseConfigRsp(AdvertiseRetCode r12, int r13, String r14, Long r15, Long r16, Map<Integer, CommonAdvertiseInfo> r17, Integer r18, SdkConfig r19, Map<String, String> r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public GetAdvertiseConfigRsp(AdvertiseRetCode r2, int r3, String r4, Long r5, Long r6, Map<Integer, CommonAdvertiseInfo> r7, Integer r8, SdkConfig r9, Map<String, String> r10, ByteString r11) {
        super(ADAPTER, r11);
        DEFAULT_RESULT.getValue();
        this.result = r2;
        this._result_value = r3;
        this.prompt = r4;
        this.sequence = r5;
        this.version = r6;
        this.ads = Internal.immutableCopyOf("ads", r7);
        this.condition_id = r8;
        this.sdk_config = r9;
        this.extras = Internal.immutableCopyOf("extras", r10);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetAdvertiseConfigRsp) == true) goto L8;
        return false;
    L8:
        GetAdvertiseConfigRsp r6 = (GetAdvertiseConfigRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L29;
        if (Internal.equals(Integer.valueOf(this._result_value), Integer.valueOf(r6._result_value)) == false) goto L29;
        if (Internal.equals(this.prompt, r6.prompt) == false) goto L29;
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L29;
        if (Internal.equals(this.version, r6.version) == false) goto L29;
        if (this.ads.equals(r6.ads) == false) goto L29;
        if (Internal.equals(this.condition_id, r6.condition_id) == false) goto L29;
        if (Internal.equals(this.sdk_config, r6.sdk_config) == false) goto L29;
        if (this.extras.equals(r6.extras) == false) goto L29;
        return true;
    }

    public final int getResultValue() {
        return this._result_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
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
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this.ads.hashCode()) * 37;
        Integer r15 = this.condition_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        SdkConfig r18 = this.sdk_config;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = ((r17 + r3) * 37) + this.extras.hashCode();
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
        r0.result = this.result;
        Builder.access$002(r0, this._result_value);
        r0.prompt = this.prompt;
        r0.sequence = this.sequence.longValue();
        r0.version = this.version.longValue();
        r0.ads = Internal.copyOf(this.ads);
        r0.condition_id = this.condition_id.intValue();
        r0.sdk_config = this.sdk_config;
        r0.extras = Internal.copyOf(this.extras);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
