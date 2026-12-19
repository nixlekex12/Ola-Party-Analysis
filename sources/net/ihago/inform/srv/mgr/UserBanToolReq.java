package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UserBanToolReq extends AndroidMessage<UserBanToolReq, Builder> {
    public static final ProtoAdapter<UserBanToolReq> ADAPTER = null;
    public static final Parcelable.Creator<UserBanToolReq> CREATOR = null;
    public static final Integer DEFAULT_BAN_DUR = null;
    public static final Integer DEFAULT_BAN_TYPE = null;
    public static final String DEFAULT_DEVICE = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer ban_dur;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer ban_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String device;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<UserBanToolReq, Builder> {
        public int ban_dur;
        public int ban_type;
        public String device;
        public long uid;

        public Builder() {
        }

        public Builder ban_dur(Integer r1) {
            this.ban_dur = r1.intValue();
            return this;
        }

        public Builder ban_type(Integer r1) {
            this.ban_type = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserBanToolReq build() {
            return new UserBanToolReq(Long.valueOf(this.uid), this.device, Integer.valueOf(this.ban_type), Integer.valueOf(this.ban_dur), super.buildUnknownFields());
        }

        public Builder device(String r1) {
            this.device = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UserBanToolReq> r0 = ProtoAdapter.newMessageAdapter(UserBanToolReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_BAN_TYPE = 0;
        DEFAULT_BAN_DUR = 0;
    }

    public UserBanToolReq(Long r7, String r8, Integer r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public UserBanToolReq(Long r2, String r3, Integer r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uid = r2;
        this.device = r3;
        this.ban_type = r4;
        this.ban_dur = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserBanToolReq) == true) goto L8;
        return false;
    L8:
        UserBanToolReq r6 = (UserBanToolReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.device, r6.device) == false) goto L19;
        if (Internal.equals(this.ban_type, r6.ban_type) == false) goto L19;
        if (Internal.equals(this.ban_dur, r6.ban_dur) == false) goto L19;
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
        String r6 = this.device;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.ban_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.ban_dur;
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
        r0.device = this.device;
        r0.ban_type = this.ban_type.intValue();
        r0.ban_dur = this.ban_dur.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
