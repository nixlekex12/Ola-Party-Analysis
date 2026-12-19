package ikxd.uinfo;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UinfoLoginRes extends AndroidMessage<UinfoLoginRes, Builder> {
    public static final ProtoAdapter<UinfoLoginRes> ADAPTER = null;
    public static final Parcelable.Creator<UinfoLoginRes> CREATOR = null;
    public static final Long DEFAULT_SEX_MUTABLE = null;
    public static final Long DEFAULT_TIMESTAMP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "ikxd.uinfo.LoginInfo#ADAPTER", tag = 2)
    public final LoginInfo login_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long sex_mutable;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long timestamp;

    @WireField(adapter = "ikxd.uinfo.UserInfo#ADAPTER", tag = 1)
    public final UserInfo user_info;

    public static final class Builder extends Message.Builder<UinfoLoginRes, Builder> {
        public LoginInfo login_info;
        public long sex_mutable;
        public long timestamp;
        public UserInfo user_info;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UinfoLoginRes build() {
            return new UinfoLoginRes(this.user_info, this.login_info, Long.valueOf(this.sex_mutable), Long.valueOf(this.timestamp), super.buildUnknownFields());
        }

        public Builder login_info(LoginInfo r1) {
            this.login_info = r1;
            return this;
        }

        public Builder sex_mutable(Long r3) {
            this.sex_mutable = r3.longValue();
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
        ProtoAdapter<UinfoLoginRes> r0 = ProtoAdapter.newMessageAdapter(UinfoLoginRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEX_MUTABLE = 0L;
        DEFAULT_TIMESTAMP = 0L;
    }

    public UinfoLoginRes(UserInfo r7, LoginInfo r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public UinfoLoginRes(UserInfo r2, LoginInfo r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.user_info = r2;
        this.login_info = r3;
        this.sex_mutable = r4;
        this.timestamp = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UinfoLoginRes) == true) goto L8;
        return false;
    L8:
        UinfoLoginRes r6 = (UinfoLoginRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.user_info, r6.user_info) == false) goto L19;
        if (Internal.equals(this.login_info, r6.login_info) == false) goto L19;
        if (Internal.equals(this.sex_mutable, r6.sex_mutable) == false) goto L19;
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.user_info;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        LoginInfo r6 = this.login_info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.sex_mutable;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.timestamp;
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
        r0.user_info = this.user_info;
        r0.login_info = this.login_info;
        r0.sex_mutable = this.sex_mutable.longValue();
        r0.timestamp = this.timestamp.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
