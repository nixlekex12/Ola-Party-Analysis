package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyKickOff extends AndroidMessage<NotifyKickOff, Builder> {
    public static final ProtoAdapter<NotifyKickOff> ADAPTER = null;
    public static final Parcelable.Creator<NotifyKickOff> CREATOR = null;
    public static final Long DEFAULT_FROZEN_TIME = null;
    public static final String DEFAULT_NICK = "";
    public static final String DEFAULT_OP_NICK = "";
    public static final Long DEFAULT_OP_UID = null;
    public static final Integer DEFAULT_TYPE = null;
    public static final Long DEFAULT_UID = null;
    public static final Long DEFAULT_VIP_LEVEL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long frozen_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String op_nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long op_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final Map<String, String> reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Integer type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 23)
    public final Long vip_level;

    public static final class Builder extends Message.Builder<NotifyKickOff, Builder> {
        public long frozen_time;
        public String nick;
        public String op_nick;
        public long op_uid;
        public Map<String, String> reason;
        public int type;
        public long uid;
        public long vip_level;

        public Builder() {
            this.reason = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyKickOff build() {
            return new NotifyKickOff(Long.valueOf(this.frozen_time), this.op_nick, this.nick, Long.valueOf(this.op_uid), Long.valueOf(this.uid), this.reason, Integer.valueOf(this.type), Long.valueOf(this.vip_level), super.buildUnknownFields());
        }

        public Builder frozen_time(Long r3) {
            this.frozen_time = r3.longValue();
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder op_nick(String r1) {
            this.op_nick = r1;
            return this;
        }

        public Builder op_uid(Long r3) {
            this.op_uid = r3.longValue();
            return this;
        }

        public Builder reason(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.reason = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder vip_level(Long r3) {
            this.vip_level = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyKickOff> r0 = ProtoAdapter.newMessageAdapter(NotifyKickOff.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FROZEN_TIME = 0L;
        DEFAULT_OP_UID = 0L;
        DEFAULT_UID = 0L;
        DEFAULT_TYPE = 0;
        DEFAULT_VIP_LEVEL = 0L;
    }

    public NotifyKickOff(Long r11, String r12, String r13, Long r14, Long r15, Map<String, String> r16, Integer r17, Long r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public NotifyKickOff(Long r2, String r3, String r4, Long r5, Long r6, Map<String, String> r7, Integer r8, Long r9, ByteString r10) {
        super(ADAPTER, r10);
        this.frozen_time = r2;
        this.op_nick = r3;
        this.nick = r4;
        this.op_uid = r5;
        this.uid = r6;
        this.reason = Internal.immutableCopyOf("reason", r7);
        this.type = r8;
        this.vip_level = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyKickOff) == true) goto L8;
        return false;
    L8:
        NotifyKickOff r6 = (NotifyKickOff) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.frozen_time, r6.frozen_time) == false) goto L27;
        if (Internal.equals(this.op_nick, r6.op_nick) == false) goto L27;
        if (Internal.equals(this.nick, r6.nick) == false) goto L27;
        if (Internal.equals(this.op_uid, r6.op_uid) == false) goto L27;
        if (Internal.equals(this.uid, r6.uid) == false) goto L27;
        if (this.reason.equals(r6.reason) == false) goto L27;
        if (Internal.equals(this.type, r6.type) == false) goto L27;
        if (Internal.equals(this.vip_level, r6.vip_level) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.frozen_time;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.op_nick;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.nick;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.op_uid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.uid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.reason.hashCode()) * 37;
        Integer r18 = this.type;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.vip_level;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.frozen_time = this.frozen_time.longValue();
        r0.op_nick = this.op_nick;
        r0.nick = this.nick;
        r0.op_uid = this.op_uid.longValue();
        r0.uid = this.uid.longValue();
        r0.reason = Internal.copyOf(this.reason);
        r0.type = this.type.intValue();
        r0.vip_level = this.vip_level.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
