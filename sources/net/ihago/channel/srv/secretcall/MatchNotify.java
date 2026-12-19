package net.ihago.channel.srv.secretcall;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MatchNotify extends AndroidMessage<MatchNotify, Builder> {
    public static final ProtoAdapter<MatchNotify> ADAPTER = null;
    public static final Parcelable.Creator<MatchNotify> CREATOR = null;
    public static final Long DEFAULT_HEART_BEAT_INTERVAL = null;
    public static final Integer DEFAULT_INVITE_TYPE = null;
    public static final Integer DEFAULT_MATCH_CHANNEL = null;
    public static final String DEFAULT_MATCH_ID = "";
    public static final String DEFAULT_SID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long heart_beat_interval;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer invite_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer match_channel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String match_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String sid;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final UserInfo user_info;

    public static final class Builder extends Message.Builder<MatchNotify, Builder> {
        public long heart_beat_interval;
        public int invite_type;
        public int match_channel;
        public String match_id;
        public String sid;
        public UserInfo user_info;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MatchNotify build() {
            return new MatchNotify(this.user_info, this.sid, this.match_id, Integer.valueOf(this.match_channel), Integer.valueOf(this.invite_type), Long.valueOf(this.heart_beat_interval), super.buildUnknownFields());
        }

        public Builder heart_beat_interval(Long r3) {
            this.heart_beat_interval = r3.longValue();
            return this;
        }

        public Builder invite_type(Integer r1) {
            this.invite_type = r1.intValue();
            return this;
        }

        public Builder match_channel(Integer r1) {
            this.match_channel = r1.intValue();
            return this;
        }

        public Builder match_id(String r1) {
            this.match_id = r1;
            return this;
        }

        public Builder sid(String r1) {
            this.sid = r1;
            return this;
        }

        public Builder user_info(UserInfo r1) {
            this.user_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MatchNotify> r0 = ProtoAdapter.newMessageAdapter(MatchNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MATCH_CHANNEL = 0;
        DEFAULT_INVITE_TYPE = 0;
        DEFAULT_HEART_BEAT_INTERVAL = 0L;
    }

    public MatchNotify(UserInfo r9, String r10, String r11, Integer r12, Integer r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public MatchNotify(UserInfo r2, String r3, String r4, Integer r5, Integer r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.user_info = r2;
        this.sid = r3;
        this.match_id = r4;
        this.match_channel = r5;
        this.invite_type = r6;
        this.heart_beat_interval = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MatchNotify) == true) goto L8;
        return false;
    L8:
        MatchNotify r6 = (MatchNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.user_info, r6.user_info) == false) goto L23;
        if (Internal.equals(this.sid, r6.sid) == false) goto L23;
        if (Internal.equals(this.match_id, r6.match_id) == false) goto L23;
        if (Internal.equals(this.match_channel, r6.match_channel) == false) goto L23;
        if (Internal.equals(this.invite_type, r6.invite_type) == false) goto L23;
        if (Internal.equals(this.heart_beat_interval, r6.heart_beat_interval) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.user_info;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.sid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.match_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.match_channel;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.invite_type;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.heart_beat_interval;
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
        r0.user_info = this.user_info;
        r0.sid = this.sid;
        r0.match_id = this.match_id;
        r0.match_channel = this.match_channel.intValue();
        r0.invite_type = this.invite_type.intValue();
        r0.heart_beat_interval = this.heart_beat_interval.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
