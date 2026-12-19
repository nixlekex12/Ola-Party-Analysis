package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AdvertiseConfig extends AndroidMessage<AdvertiseConfig, Builder> {
    public static final ProtoAdapter<AdvertiseConfig> ADAPTER = null;
    public static final Parcelable.Creator<AdvertiseConfig> CREATOR = null;
    public static final AdvertiseUri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.GetAdvertiseConfigReq#ADAPTER", tag = 101)
    public final GetAdvertiseConfigReq get_ad_config_req;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.GetAdvertiseConfigRsp#ADAPTER", tag = LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY)
    public final GetAdvertiseConfigRsp get_ad_config_rsp;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.GetRoomBannersConfigReq#ADAPTER", tag = 103)
    public final GetRoomBannersConfigReq get_rb_config_req;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.GetRoomBannersConfigRsp#ADAPTER", tag = LocationRequest.PRIORITY_LOW_POWER)
    public final GetRoomBannersConfigRsp get_rb_config_rsp;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.AdvertiseUri#ADAPTER", tag = 2)
    public final AdvertiseUri uri;

    public static final class Builder extends Message.Builder<AdvertiseConfig, Builder> {
        private int _uri_value;
        public GetAdvertiseConfigReq get_ad_config_req;
        public GetAdvertiseConfigRsp get_ad_config_rsp;
        public GetRoomBannersConfigReq get_rb_config_req;
        public GetRoomBannersConfigRsp get_rb_config_rsp;
        public Header header;
        public AdvertiseUri uri;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AdvertiseConfig build() {
            return new AdvertiseConfig(this.header, this.uri, this._uri_value, this.get_ad_config_req, this.get_ad_config_rsp, this.get_rb_config_req, this.get_rb_config_rsp, super.buildUnknownFields());
        }

        public Builder get_ad_config_req(GetAdvertiseConfigReq r1) {
            this.get_ad_config_req = r1;
            return this;
        }

        public Builder get_ad_config_rsp(GetAdvertiseConfigRsp r1) {
            this.get_ad_config_rsp = r1;
            return this;
        }

        public Builder get_rb_config_req(GetRoomBannersConfigReq r1) {
            this.get_rb_config_req = r1;
            return this;
        }

        public Builder get_rb_config_rsp(GetRoomBannersConfigRsp r1) {
            this.get_rb_config_rsp = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder uri(AdvertiseUri r2) {
            this.uri = r2;
            if (r2 == AdvertiseUri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<AdvertiseConfig> r0 = ProtoAdapter.newMessageAdapter(AdvertiseConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = AdvertiseUri.kUriNone;
    }

    public AdvertiseConfig(Header r10, AdvertiseUri r11, int r12, GetAdvertiseConfigReq r13, GetAdvertiseConfigRsp r14, GetRoomBannersConfigReq r15, GetRoomBannersConfigRsp r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public AdvertiseConfig(Header r2, AdvertiseUri r3, int r4, GetAdvertiseConfigReq r5, GetAdvertiseConfigRsp r6, GetRoomBannersConfigReq r7, GetRoomBannersConfigRsp r8, ByteString r9) {
        super(ADAPTER, r9);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.get_ad_config_req = r5;
        this.get_ad_config_rsp = r6;
        this.get_rb_config_req = r7;
        this.get_rb_config_rsp = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AdvertiseConfig) == true) goto L8;
        return false;
    L8:
        AdvertiseConfig r6 = (AdvertiseConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L25;
        if (Internal.equals(this.uri, r6.uri) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L25;
        if (Internal.equals(this.get_ad_config_req, r6.get_ad_config_req) == false) goto L25;
        if (Internal.equals(this.get_ad_config_rsp, r6.get_ad_config_rsp) == false) goto L25;
        if (Internal.equals(this.get_rb_config_req, r6.get_rb_config_req) == false) goto L25;
        if (Internal.equals(this.get_rb_config_rsp, r6.get_rb_config_rsp) == false) goto L25;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        AdvertiseUri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        GetAdvertiseConfigReq r9 = this.get_ad_config_req;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        GetAdvertiseConfigRsp r12 = this.get_ad_config_rsp;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        GetRoomBannersConfigReq r15 = this.get_rb_config_req;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        GetRoomBannersConfigRsp r18 = this.get_rb_config_rsp;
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
        r0.header = this.header;
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.get_ad_config_req = this.get_ad_config_req;
        r0.get_ad_config_rsp = this.get_ad_config_rsp;
        r0.get_rb_config_req = this.get_rb_config_req;
        r0.get_rb_config_rsp = this.get_rb_config_rsp;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
