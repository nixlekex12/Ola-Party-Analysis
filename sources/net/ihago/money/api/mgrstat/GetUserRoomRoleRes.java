package net.ihago.money.api.mgrstat;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserRoomRoleRes extends AndroidMessage<GetUserRoomRoleRes, Builder> {
    public static final ProtoAdapter<GetUserRoomRoleRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserRoomRoleRes> CREATOR = null;
    public static final String DEFAULT_DATA_URL = "";
    public static final Long DEFAULT_SEQUENCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String data_url;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.mgrstat.UserRoomRole#ADAPTER", tag = 3)
    public final UserRoomRole role_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sequence;

    public static final class Builder extends Message.Builder<GetUserRoomRoleRes, Builder> {
        public String data_url;
        public Result result;
        public UserRoomRole role_info;
        public long sequence;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserRoomRoleRes build() {
            return new GetUserRoomRoleRes(this.result, Long.valueOf(this.sequence), this.role_info, this.data_url, super.buildUnknownFields());
        }

        public Builder data_url(String r1) {
            this.data_url = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder role_info(UserRoomRole r1) {
            this.role_info = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserRoomRoleRes> r0 = ProtoAdapter.newMessageAdapter(GetUserRoomRoleRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
    }

    public GetUserRoomRoleRes(Result r7, Long r8, UserRoomRole r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetUserRoomRoleRes(Result r2, Long r3, UserRoomRole r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.sequence = r3;
        this.role_info = r4;
        this.data_url = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserRoomRoleRes) == true) goto L8;
        return false;
    L8:
        GetUserRoomRoleRes r6 = (GetUserRoomRoleRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L19;
        if (Internal.equals(this.role_info, r6.role_info) == false) goto L19;
        if (Internal.equals(this.data_url, r6.data_url) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.sequence;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        UserRoomRole r9 = this.role_info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.data_url;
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
        r0.result = this.result;
        r0.sequence = this.sequence.longValue();
        r0.role_info = this.role_info;
        r0.data_url = this.data_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
