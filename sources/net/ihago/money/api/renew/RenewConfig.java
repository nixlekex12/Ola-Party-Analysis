package net.ihago.money.api.renew;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RenewConfig extends AndroidMessage<RenewConfig, Builder> {
    public static final ProtoAdapter<RenewConfig> ADAPTER = null;
    public static final Parcelable.Creator<RenewConfig> CREATOR = null;
    public static final String DEFAULT_DETAIL = "";
    public static final String DEFAULT_EDITER = "";
    public static final Long DEFAULT_FIRST_OFF = null;
    public static final String DEFAULT_NAME = "";
    public static final Boolean DEFAULT_OPEN_OFF = null;
    public static final Long DEFAULT_RENEW_ID = null;
    public static final Long DEFAULT_REWARD_TYPE = null;
    public static final Long DEFAULT_UPDATE_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String detail;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String editer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long first_off;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean open_off;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long renew_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long reward_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long update_time;

    public static final class Builder extends Message.Builder<RenewConfig, Builder> {
        public String detail;
        public String editer;
        public long first_off;
        public String name;
        public boolean open_off;
        public long renew_id;
        public long reward_type;
        public long update_time;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RenewConfig build() {
            return new RenewConfig(Long.valueOf(this.renew_id), this.name, Long.valueOf(this.reward_type), Boolean.valueOf(this.open_off), Long.valueOf(this.first_off), this.detail, this.editer, Long.valueOf(this.update_time), super.buildUnknownFields());
        }

        public Builder detail(String r1) {
            this.detail = r1;
            return this;
        }

        public Builder editer(String r1) {
            this.editer = r1;
            return this;
        }

        public Builder first_off(Long r3) {
            this.first_off = r3.longValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder open_off(Boolean r1) {
            this.open_off = r1.booleanValue();
            return this;
        }

        public Builder renew_id(Long r3) {
            this.renew_id = r3.longValue();
            return this;
        }

        public Builder reward_type(Long r3) {
            this.reward_type = r3.longValue();
            return this;
        }

        public Builder update_time(Long r3) {
            this.update_time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RenewConfig> r0 = ProtoAdapter.newMessageAdapter(RenewConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RENEW_ID = 0L;
        DEFAULT_REWARD_TYPE = 0L;
        DEFAULT_OPEN_OFF = Boolean.FALSE;
        DEFAULT_FIRST_OFF = 0L;
        DEFAULT_UPDATE_TIME = 0L;
    }

    public RenewConfig(Long r11, String r12, Long r13, Boolean r14, Long r15, String r16, String r17, Long r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public RenewConfig(Long r2, String r3, Long r4, Boolean r5, Long r6, String r7, String r8, Long r9, ByteString r10) {
        super(ADAPTER, r10);
        this.renew_id = r2;
        this.name = r3;
        this.reward_type = r4;
        this.open_off = r5;
        this.first_off = r6;
        this.detail = r7;
        this.editer = r8;
        this.update_time = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RenewConfig) == true) goto L8;
        return false;
    L8:
        RenewConfig r6 = (RenewConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.renew_id, r6.renew_id) == false) goto L27;
        if (Internal.equals(this.name, r6.name) == false) goto L27;
        if (Internal.equals(this.reward_type, r6.reward_type) == false) goto L27;
        if (Internal.equals(this.open_off, r6.open_off) == false) goto L27;
        if (Internal.equals(this.first_off, r6.first_off) == false) goto L27;
        if (Internal.equals(this.detail, r6.detail) == false) goto L27;
        if (Internal.equals(this.editer, r6.editer) == false) goto L27;
        if (Internal.equals(this.update_time, r6.update_time) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.renew_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.reward_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.open_off;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.first_off;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.detail;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.editer;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.update_time;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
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
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.renew_id = this.renew_id.longValue();
        r0.name = this.name;
        r0.reward_type = this.reward_type.longValue();
        r0.open_off = this.open_off.booleanValue();
        r0.first_off = this.first_off.longValue();
        r0.detail = this.detail;
        r0.editer = this.editer;
        r0.update_time = this.update_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
