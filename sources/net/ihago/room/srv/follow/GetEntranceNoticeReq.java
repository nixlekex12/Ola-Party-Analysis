package net.ihago.room.srv.follow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetEntranceNoticeReq extends AndroidMessage<GetEntranceNoticeReq, Builder> {
    public static final ProtoAdapter<GetEntranceNoticeReq> ADAPTER = null;
    public static final Parcelable.Creator<GetEntranceNoticeReq> CREATOR = null;
    public static final String DEFAULT_APP_VERSION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String app_version;

    @WireField(adapter = "net.ihago.room.srv.follow.User#ADAPTER", tag = 1)
    public final User user;

    public static final class Builder extends Message.Builder<GetEntranceNoticeReq, Builder> {
        public String app_version;
        public User user;

        public Builder() {
        }

        public Builder app_version(String r1) {
            this.app_version = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetEntranceNoticeReq build() {
            return new GetEntranceNoticeReq(this.user, this.app_version, super.buildUnknownFields());
        }

        public Builder user(User r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetEntranceNoticeReq> r0 = ProtoAdapter.newMessageAdapter(GetEntranceNoticeReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetEntranceNoticeReq(User r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetEntranceNoticeReq(User r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.user = r2;
        this.app_version = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetEntranceNoticeReq) == true) goto L8;
        return false;
    L8:
        GetEntranceNoticeReq r6 = (GetEntranceNoticeReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.user, r6.user) == false) goto L15;
        if (Internal.equals(this.app_version, r6.app_version) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        User r2 = this.user;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.app_version;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.user = this.user;
        r0.app_version = this.app_version;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
