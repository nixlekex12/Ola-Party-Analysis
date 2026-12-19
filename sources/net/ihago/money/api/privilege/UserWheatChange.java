package net.ihago.money.api.privilege;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UserWheatChange extends AndroidMessage<UserWheatChange, Builder> {
    public static final ProtoAdapter<UserWheatChange> ADAPTER = null;
    public static final Parcelable.Creator<UserWheatChange> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_EXPIRE_TS = null;
    public static final Boolean DEFAULT_IS_SHOW = null;
    public static final Long DEFAULT_UID = null;
    public static final String DEFAULT_VERSION = "";
    public static final Long DEFAULT_WHEAT_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long expire_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean is_show;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long wheat_id;

    public static final class Builder extends Message.Builder<UserWheatChange, Builder> {
        public String cid;
        public long expire_ts;
        public boolean is_show;
        public long uid;
        public String version;
        public long wheat_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserWheatChange build() {
            return new UserWheatChange(this.version, Long.valueOf(this.uid), Long.valueOf(this.wheat_id), Long.valueOf(this.expire_ts), this.cid, Boolean.valueOf(this.is_show), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder expire_ts(Long r3) {
            this.expire_ts = r3.longValue();
            return this;
        }

        public Builder is_show(Boolean r1) {
            this.is_show = r1.booleanValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder version(String r1) {
            this.version = r1;
            return this;
        }

        public Builder wheat_id(Long r3) {
            this.wheat_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UserWheatChange> r0 = ProtoAdapter.newMessageAdapter(UserWheatChange.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_WHEAT_ID = 0L;
        DEFAULT_EXPIRE_TS = 0L;
        DEFAULT_IS_SHOW = Boolean.FALSE;
    }

    public UserWheatChange(String r9, Long r10, Long r11, Long r12, String r13, Boolean r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public UserWheatChange(String r2, Long r3, Long r4, Long r5, String r6, Boolean r7, ByteString r8) {
        super(ADAPTER, r8);
        this.version = r2;
        this.uid = r3;
        this.wheat_id = r4;
        this.expire_ts = r5;
        this.cid = r6;
        this.is_show = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserWheatChange) == true) goto L8;
        return false;
    L8:
        UserWheatChange r6 = (UserWheatChange) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.version, r6.version) == false) goto L23;
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        if (Internal.equals(this.wheat_id, r6.wheat_id) == false) goto L23;
        if (Internal.equals(this.expire_ts, r6.expire_ts) == false) goto L23;
        if (Internal.equals(this.cid, r6.cid) == false) goto L23;
        if (Internal.equals(this.is_show, r6.is_show) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.version;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.wheat_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.expire_ts;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.cid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.is_show;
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
        r0.version = this.version;
        r0.uid = this.uid.longValue();
        r0.wheat_id = this.wheat_id.longValue();
        r0.expire_ts = this.expire_ts.longValue();
        r0.cid = this.cid;
        r0.is_show = this.is_show.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
