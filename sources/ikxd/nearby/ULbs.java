package ikxd.nearby;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ULbs extends AndroidMessage<ULbs, Builder> {
    public static final ProtoAdapter<ULbs> ADAPTER = null;
    public static final Parcelable.Creator<ULbs> CREATOR = null;
    public static final ULbsUri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "ikxd.nearby.ULbsGetNearbyUsersReq#ADAPTER", tag = 5)
    public final ULbsGetNearbyUsersReq get_nearby_users_req;

    @WireField(adapter = "ikxd.nearby.ULbsGetNearbyUsersRes#ADAPTER", tag = 6)
    public final ULbsGetNearbyUsersRes get_nearby_users_res;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "ikxd.nearby.ULbsReportLocationReq#ADAPTER", tag = 3)
    public final ULbsReportLocationReq report_location_req;

    @WireField(adapter = "ikxd.nearby.ULbsReportLocationRes#ADAPTER", tag = 4)
    public final ULbsReportLocationRes report_location_res;

    @WireField(adapter = "ikxd.nearby.ULbsUri#ADAPTER", tag = 2)
    public final ULbsUri uri;

    public static final class Builder extends Message.Builder<ULbs, Builder> {
        private int _uri_value;
        public ULbsGetNearbyUsersReq get_nearby_users_req;
        public ULbsGetNearbyUsersRes get_nearby_users_res;
        public Header header;
        public ULbsReportLocationReq report_location_req;
        public ULbsReportLocationRes report_location_res;
        public ULbsUri uri;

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
        public ULbs build() {
            return new ULbs(this.header, this.uri, this._uri_value, this.report_location_req, this.report_location_res, this.get_nearby_users_req, this.get_nearby_users_res, super.buildUnknownFields());
        }

        public Builder get_nearby_users_req(ULbsGetNearbyUsersReq r1) {
            this.get_nearby_users_req = r1;
            return this;
        }

        public Builder get_nearby_users_res(ULbsGetNearbyUsersRes r1) {
            this.get_nearby_users_res = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder report_location_req(ULbsReportLocationReq r1) {
            this.report_location_req = r1;
            return this;
        }

        public Builder report_location_res(ULbsReportLocationRes r1) {
            this.report_location_res = r1;
            return this;
        }

        public Builder uri(ULbsUri r2) {
            this.uri = r2;
            if (r2 == ULbsUri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<ULbs> r0 = ProtoAdapter.newMessageAdapter(ULbs.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = ULbsUri.kUriULbsUriNone;
    }

    public ULbs(Header r10, ULbsUri r11, int r12, ULbsReportLocationReq r13, ULbsReportLocationRes r14, ULbsGetNearbyUsersReq r15, ULbsGetNearbyUsersRes r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public ULbs(Header r2, ULbsUri r3, int r4, ULbsReportLocationReq r5, ULbsReportLocationRes r6, ULbsGetNearbyUsersReq r7, ULbsGetNearbyUsersRes r8, ByteString r9) {
        super(ADAPTER, r9);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.report_location_req = r5;
        this.report_location_res = r6;
        this.get_nearby_users_req = r7;
        this.get_nearby_users_res = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ULbs) == true) goto L8;
        return false;
    L8:
        ULbs r6 = (ULbs) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L25;
        if (Internal.equals(this.uri, r6.uri) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L25;
        if (Internal.equals(this.report_location_req, r6.report_location_req) == false) goto L25;
        if (Internal.equals(this.report_location_res, r6.report_location_res) == false) goto L25;
        if (Internal.equals(this.get_nearby_users_req, r6.get_nearby_users_req) == false) goto L25;
        if (Internal.equals(this.get_nearby_users_res, r6.get_nearby_users_res) == false) goto L25;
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
        ULbsUri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        ULbsReportLocationReq r9 = this.report_location_req;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        ULbsReportLocationRes r12 = this.report_location_res;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        ULbsGetNearbyUsersReq r15 = this.get_nearby_users_req;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        ULbsGetNearbyUsersRes r18 = this.get_nearby_users_res;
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
        r0.report_location_req = this.report_location_req;
        r0.report_location_res = this.report_location_res;
        r0.get_nearby_users_req = this.get_nearby_users_req;
        r0.get_nearby_users_res = this.get_nearby_users_res;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
