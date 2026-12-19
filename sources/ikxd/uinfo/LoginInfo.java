package ikxd.uinfo;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class LoginInfo extends AndroidMessage<LoginInfo, Builder> {
    public static final ProtoAdapter<LoginInfo> ADAPTER = null;
    public static final Parcelable.Creator<LoginInfo> CREATOR = null;
    public static final Long DEFAULT_FIRST_LOGIN_TIME = null;
    public static final String DEFAULT_LAST_LOGIN_LOCATION = "";
    public static final Long DEFAULT_LAST_LOGIN_TIME = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long first_login_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String last_login_location;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long last_login_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<LoginInfo, Builder> {
        public long first_login_time;
        public String last_login_location;
        public long last_login_time;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LoginInfo build() {
            return new LoginInfo(Long.valueOf(this.uid), Long.valueOf(this.first_login_time), Long.valueOf(this.last_login_time), this.last_login_location, super.buildUnknownFields());
        }

        public Builder first_login_time(Long r3) {
            this.first_login_time = r3.longValue();
            return this;
        }

        public Builder last_login_location(String r1) {
            this.last_login_location = r1;
            return this;
        }

        public Builder last_login_time(Long r3) {
            this.last_login_time = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<LoginInfo> r0 = ProtoAdapter.newMessageAdapter(LoginInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_FIRST_LOGIN_TIME = 0L;
        DEFAULT_LAST_LOGIN_TIME = 0L;
    }

    public LoginInfo(Long r7, Long r8, Long r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public LoginInfo(Long r2, Long r3, Long r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uid = r2;
        this.first_login_time = r3;
        this.last_login_time = r4;
        this.last_login_location = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LoginInfo) == true) goto L8;
        return false;
    L8:
        LoginInfo r6 = (LoginInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.first_login_time, r6.first_login_time) == false) goto L19;
        if (Internal.equals(this.last_login_time, r6.last_login_time) == false) goto L19;
        if (Internal.equals(this.last_login_location, r6.last_login_location) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.first_login_time;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.last_login_time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.last_login_location;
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
        r0.uid = this.uid.longValue();
        r0.first_login_time = this.first_login_time.longValue();
        r0.last_login_time = this.last_login_time.longValue();
        r0.last_login_location = this.last_login_location;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
