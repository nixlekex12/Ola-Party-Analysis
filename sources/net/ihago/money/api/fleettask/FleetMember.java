package net.ihago.money.api.fleettask;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FleetMember extends AndroidMessage<FleetMember, Builder> {
    public static final ProtoAdapter<FleetMember> ADAPTER = null;
    public static final Parcelable.Creator<FleetMember> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final Integer DEFAULT_IS_LEADER = null;
    public static final String DEFAULT_NICK = "";
    public static final Long DEFAULT_SCORE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer is_leader;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<FleetMember, Builder> {
        public String avatar;
        public int is_leader;
        public String nick;
        public long score;
        public long uid;

        public Builder() {
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FleetMember build() {
            return new FleetMember(Long.valueOf(this.uid), this.nick, this.avatar, Long.valueOf(this.score), Integer.valueOf(this.is_leader), super.buildUnknownFields());
        }

        public Builder is_leader(Integer r1) {
            this.is_leader = r1.intValue();
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder score(Long r3) {
            this.score = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FleetMember> r0 = ProtoAdapter.newMessageAdapter(FleetMember.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_SCORE = 0L;
        DEFAULT_IS_LEADER = 0;
    }

    public FleetMember(Long r8, String r9, String r10, Long r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public FleetMember(Long r2, String r3, String r4, Long r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.uid = r2;
        this.nick = r3;
        this.avatar = r4;
        this.score = r5;
        this.is_leader = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FleetMember) == true) goto L8;
        return false;
    L8:
        FleetMember r6 = (FleetMember) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.nick, r6.nick) == false) goto L21;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L21;
        if (Internal.equals(this.score, r6.score) == false) goto L21;
        if (Internal.equals(this.is_leader, r6.is_leader) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.nick;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.avatar;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.score;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.is_leader;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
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
        r0.nick = this.nick;
        r0.avatar = this.avatar;
        r0.score = this.score.longValue();
        r0.is_leader = this.is_leader.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
