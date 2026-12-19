package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserScoreReq extends AndroidMessage<GetUserScoreReq, Builder> {
    public static final ProtoAdapter<GetUserScoreReq> ADAPTER = null;
    public static final Parcelable.Creator<GetUserScoreReq> CREATOR = null;
    public static final Boolean DEFAULT_CHECK_BAN = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean check_ban;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<GetUserScoreReq, Builder> {
        public boolean check_ban;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserScoreReq build() {
            return new GetUserScoreReq(Long.valueOf(this.uid), Boolean.valueOf(this.check_ban), super.buildUnknownFields());
        }

        public Builder check_ban(Boolean r1) {
            this.check_ban = r1.booleanValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserScoreReq> r0 = ProtoAdapter.newMessageAdapter(GetUserScoreReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_CHECK_BAN = Boolean.FALSE;
    }

    public GetUserScoreReq(Long r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetUserScoreReq(Long r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.uid = r2;
        this.check_ban = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserScoreReq) == true) goto L8;
        return false;
    L8:
        GetUserScoreReq r6 = (GetUserScoreReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L15;
        if (Internal.equals(this.check_ban, r6.check_ban) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.check_ban;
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
        r0.uid = this.uid.longValue();
        r0.check_ban = this.check_ban.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
