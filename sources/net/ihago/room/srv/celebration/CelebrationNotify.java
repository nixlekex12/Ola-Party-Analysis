package net.ihago.room.srv.celebration;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CelebrationNotify extends AndroidMessage<CelebrationNotify, Builder> {
    public static final ProtoAdapter<CelebrationNotify> ADAPTER = null;
    public static final Parcelable.Creator<CelebrationNotify> CREATOR = null;
    public static final Uri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.room.srv.celebration.CustomizedBGChangeNotify#ADAPTER", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final CustomizedBGChangeNotify customized_bg_change_notify;

    @WireField(adapter = "net.ihago.room.srv.celebration.GrantedFreeEasyGiftNotify#ADAPTER", tag = 11)
    public final GrantedFreeEasyGiftNotify granted_free_easy_gift_notify;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.room.srv.celebration.PrivilegeExpiredNotify#ADAPTER", tag = 23)
    public final PrivilegeExpiredNotify privilege_expire_notify;

    @WireField(adapter = "net.ihago.room.srv.celebration.RoomConfChangeNotify#ADAPTER", tag = 21)
    public final RoomConfChangeNotify room_conf_change_notify;

    @WireField(adapter = "net.ihago.room.srv.celebration.Uri#ADAPTER", tag = 2)
    public final Uri uri;

    public static final class Builder extends Message.Builder<CelebrationNotify, Builder> {
        private int _uri_value;
        public CustomizedBGChangeNotify customized_bg_change_notify;
        public GrantedFreeEasyGiftNotify granted_free_easy_gift_notify;
        public Header header;
        public PrivilegeExpiredNotify privilege_expire_notify;
        public RoomConfChangeNotify room_conf_change_notify;
        public Uri uri;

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
        public CelebrationNotify build() {
            return new CelebrationNotify(this.header, this.uri, this._uri_value, this.granted_free_easy_gift_notify, this.room_conf_change_notify, this.customized_bg_change_notify, this.privilege_expire_notify, super.buildUnknownFields());
        }

        public Builder customized_bg_change_notify(CustomizedBGChangeNotify r1) {
            this.customized_bg_change_notify = r1;
            return this;
        }

        public Builder granted_free_easy_gift_notify(GrantedFreeEasyGiftNotify r1) {
            this.granted_free_easy_gift_notify = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder privilege_expire_notify(PrivilegeExpiredNotify r1) {
            this.privilege_expire_notify = r1;
            return this;
        }

        public Builder room_conf_change_notify(RoomConfChangeNotify r1) {
            this.room_conf_change_notify = r1;
            return this;
        }

        public Builder uri(Uri r2) {
            this.uri = r2;
            if (r2 == Uri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<CelebrationNotify> r0 = ProtoAdapter.newMessageAdapter(CelebrationNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = Uri.UriNone;
    }

    public CelebrationNotify(Header r10, Uri r11, int r12, GrantedFreeEasyGiftNotify r13, RoomConfChangeNotify r14, CustomizedBGChangeNotify r15, PrivilegeExpiredNotify r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public CelebrationNotify(Header r2, Uri r3, int r4, GrantedFreeEasyGiftNotify r5, RoomConfChangeNotify r6, CustomizedBGChangeNotify r7, PrivilegeExpiredNotify r8, ByteString r9) {
        super(ADAPTER, r9);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.granted_free_easy_gift_notify = r5;
        this.room_conf_change_notify = r6;
        this.customized_bg_change_notify = r7;
        this.privilege_expire_notify = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CelebrationNotify) == true) goto L8;
        return false;
    L8:
        CelebrationNotify r6 = (CelebrationNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L25;
        if (Internal.equals(this.uri, r6.uri) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L25;
        if (Internal.equals(this.granted_free_easy_gift_notify, r6.granted_free_easy_gift_notify) == false) goto L25;
        if (Internal.equals(this.room_conf_change_notify, r6.room_conf_change_notify) == false) goto L25;
        if (Internal.equals(this.customized_bg_change_notify, r6.customized_bg_change_notify) == false) goto L25;
        if (Internal.equals(this.privilege_expire_notify, r6.privilege_expire_notify) == false) goto L25;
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
        GrantedFreeEasyGiftNotify r9 = this.granted_free_easy_gift_notify;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        RoomConfChangeNotify r12 = this.room_conf_change_notify;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        CustomizedBGChangeNotify r15 = this.customized_bg_change_notify;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        PrivilegeExpiredNotify r18 = this.privilege_expire_notify;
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
        r0.granted_free_easy_gift_notify = this.granted_free_easy_gift_notify;
        r0.room_conf_change_notify = this.room_conf_change_notify;
        r0.customized_bg_change_notify = this.customized_bg_change_notify;
        r0.privilege_expire_notify = this.privilege_expire_notify;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
