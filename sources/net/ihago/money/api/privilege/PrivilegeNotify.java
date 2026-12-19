package net.ihago.money.api.privilege;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PrivilegeNotify extends AndroidMessage<PrivilegeNotify, Builder> {
    public static final ProtoAdapter<PrivilegeNotify> ADAPTER = null;
    public static final Parcelable.Creator<PrivilegeNotify> CREATOR = null;
    public static final Uri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.money.api.privilege.PrivilegeUpdate#ADAPTER", tag = 3)
    public final PrivilegeUpdate privilege_update;

    @WireField(adapter = "net.ihago.money.api.privilege.UpSeatUserHat#ADAPTER", tag = 10)
    public final UpSeatUserHat up_seat_hat;

    @WireField(adapter = "net.ihago.money.api.privilege.Uri#ADAPTER", tag = 2)
    public final Uri uri;

    @WireField(adapter = "net.ihago.money.api.privilege.UserHatChange#ADAPTER", tag = 11)
    public final UserHatChange user_hat_change;

    @WireField(adapter = "net.ihago.money.api.privilege.UserWheatChange#ADAPTER", tag = 12)
    public final UserWheatChange user_wheat_change;

    public static final class Builder extends Message.Builder<PrivilegeNotify, Builder> {
        private int _uri_value;
        public Header header;
        public PrivilegeUpdate privilege_update;
        public UpSeatUserHat up_seat_hat;
        public Uri uri;
        public UserHatChange user_hat_change;
        public UserWheatChange user_wheat_change;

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
        public PrivilegeNotify build() {
            return new PrivilegeNotify(this.header, this.uri, this._uri_value, this.privilege_update, this.up_seat_hat, this.user_hat_change, this.user_wheat_change, super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder privilege_update(PrivilegeUpdate r1) {
            this.privilege_update = r1;
            return this;
        }

        public Builder up_seat_hat(UpSeatUserHat r1) {
            this.up_seat_hat = r1;
            return this;
        }

        public Builder uri(Uri r2) {
            this.uri = r2;
            if (r2 == Uri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }

        public Builder user_hat_change(UserHatChange r1) {
            this.user_hat_change = r1;
            return this;
        }

        public Builder user_wheat_change(UserWheatChange r1) {
            this.user_wheat_change = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PrivilegeNotify> r0 = ProtoAdapter.newMessageAdapter(PrivilegeNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = Uri.UriNone;
    }

    public PrivilegeNotify(Header r10, Uri r11, int r12, PrivilegeUpdate r13, UpSeatUserHat r14, UserHatChange r15, UserWheatChange r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public PrivilegeNotify(Header r2, Uri r3, int r4, PrivilegeUpdate r5, UpSeatUserHat r6, UserHatChange r7, UserWheatChange r8, ByteString r9) {
        super(ADAPTER, r9);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.privilege_update = r5;
        this.up_seat_hat = r6;
        this.user_hat_change = r7;
        this.user_wheat_change = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PrivilegeNotify) == true) goto L8;
        return false;
    L8:
        PrivilegeNotify r6 = (PrivilegeNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L25;
        if (Internal.equals(this.uri, r6.uri) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L25;
        if (Internal.equals(this.privilege_update, r6.privilege_update) == false) goto L25;
        if (Internal.equals(this.up_seat_hat, r6.up_seat_hat) == false) goto L25;
        if (Internal.equals(this.user_hat_change, r6.user_hat_change) == false) goto L25;
        if (Internal.equals(this.user_wheat_change, r6.user_wheat_change) == false) goto L25;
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
        Uri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        PrivilegeUpdate r9 = this.privilege_update;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        UpSeatUserHat r12 = this.up_seat_hat;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        UserHatChange r15 = this.user_hat_change;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        UserWheatChange r18 = this.user_wheat_change;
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
        r0.privilege_update = this.privilege_update;
        r0.up_seat_hat = this.up_seat_hat;
        r0.user_hat_change = this.user_hat_change;
        r0.user_wheat_change = this.user_wheat_change;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
