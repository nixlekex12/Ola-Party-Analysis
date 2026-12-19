package ikxd.uinfo;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UinfoUpdateRes extends AndroidMessage<UinfoUpdateRes, Builder> {
    public static final ProtoAdapter<UinfoUpdateRes> ADAPTER = null;
    public static final Parcelable.Creator<UinfoUpdateRes> CREATOR = null;
    public static final Long DEFAULT_TIMESTAMP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "ikxd.uinfo.ReasonInfo#ADAPTER", tag = 3)
    public final ReasonInfo reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long timestamp;

    @WireField(adapter = "ikxd.uinfo.UserInfo#ADAPTER", tag = 1)
    public final UserInfo user_info;

    public static final class Builder extends Message.Builder<UinfoUpdateRes, Builder> {
        public ReasonInfo reason;
        public long timestamp;
        public UserInfo user_info;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UinfoUpdateRes build() {
            return new UinfoUpdateRes(this.user_info, Long.valueOf(this.timestamp), this.reason, super.buildUnknownFields());
        }

        public Builder reason(ReasonInfo r1) {
            this.reason = r1;
            return this;
        }

        public Builder timestamp(Long r3) {
            this.timestamp = r3.longValue();
            return this;
        }

        public Builder user_info(UserInfo r1) {
            this.user_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UinfoUpdateRes> r0 = ProtoAdapter.newMessageAdapter(UinfoUpdateRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TIMESTAMP = 0L;
    }

    public UinfoUpdateRes(UserInfo r2, Long r3, ReasonInfo r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public UinfoUpdateRes(UserInfo r2, Long r3, ReasonInfo r4, ByteString r5) {
        super(ADAPTER, r5);
        this.user_info = r2;
        this.timestamp = r3;
        this.reason = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UinfoUpdateRes) == true) goto L8;
        return false;
    L8:
        UinfoUpdateRes r6 = (UinfoUpdateRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.user_info, r6.user_info) == false) goto L17;
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L17;
        if (Internal.equals(this.reason, r6.reason) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.user_info;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.timestamp;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        ReasonInfo r9 = this.reason;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.user_info = this.user_info;
        r0.timestamp = this.timestamp.longValue();
        r0.reason = this.reason;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
