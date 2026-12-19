package net.ihago.channel.srv.innerpk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Status extends AndroidMessage<Status, Builder> {
    public static final ProtoAdapter<Status> ADAPTER = null;
    public static final Parcelable.Creator<Status> CREATOR = null;
    public static final Integer DEFAULT_JOIN_TEAM = null;
    public static final Long DEFAULT_LEFT_SECONDS = null;
    public static final Long DEFAULT_PK_FINISH_TIMESTAMP = null;
    public static final String DEFAULT_PK_ID = "";
    public static final String DEFAULT_PUNISH_TEXT = "";
    public static final Integer DEFAULT_STATE = null;
    public static final Integer DEFAULT_WIN_TEAM = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer join_team;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long left_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long pk_finish_timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String pk_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String punish_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer state;

    @WireField(adapter = "net.ihago.channel.srv.innerpk.Teams#ADAPTER", tag = 8)
    public final Teams teams;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer win_team;

    public static final class Builder extends Message.Builder<Status, Builder> {
        public int join_team;
        public long left_seconds;
        public long pk_finish_timestamp;
        public String pk_id;
        public String punish_text;
        public int state;
        public Teams teams;
        public int win_team;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Status build() {
            return new Status(this.pk_id, Integer.valueOf(this.state), Long.valueOf(this.left_seconds), Long.valueOf(this.pk_finish_timestamp), Integer.valueOf(this.join_team), Integer.valueOf(this.win_team), this.punish_text, this.teams, super.buildUnknownFields());
        }

        public Builder join_team(Integer r1) {
            this.join_team = r1.intValue();
            return this;
        }

        public Builder left_seconds(Long r3) {
            this.left_seconds = r3.longValue();
            return this;
        }

        public Builder pk_finish_timestamp(Long r3) {
            this.pk_finish_timestamp = r3.longValue();
            return this;
        }

        public Builder pk_id(String r1) {
            this.pk_id = r1;
            return this;
        }

        public Builder punish_text(String r1) {
            this.punish_text = r1;
            return this;
        }

        public Builder state(Integer r1) {
            this.state = r1.intValue();
            return this;
        }

        public Builder teams(Teams r1) {
            this.teams = r1;
            return this;
        }

        public Builder win_team(Integer r1) {
            this.win_team = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Status> r0 = ProtoAdapter.newMessageAdapter(Status.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STATE = 0;
        DEFAULT_LEFT_SECONDS = 0L;
        DEFAULT_PK_FINISH_TIMESTAMP = 0L;
        DEFAULT_JOIN_TEAM = 0;
        DEFAULT_WIN_TEAM = 0;
    }

    public Status(String r11, Integer r12, Long r13, Long r14, Integer r15, Integer r16, String r17, Teams r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public Status(String r2, Integer r3, Long r4, Long r5, Integer r6, Integer r7, String r8, Teams r9, ByteString r10) {
        super(ADAPTER, r10);
        this.pk_id = r2;
        this.state = r3;
        this.left_seconds = r4;
        this.pk_finish_timestamp = r5;
        this.join_team = r6;
        this.win_team = r7;
        this.punish_text = r8;
        this.teams = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Status) == true) goto L8;
        return false;
    L8:
        Status r6 = (Status) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.pk_id, r6.pk_id) == false) goto L27;
        if (Internal.equals(this.state, r6.state) == false) goto L27;
        if (Internal.equals(this.left_seconds, r6.left_seconds) == false) goto L27;
        if (Internal.equals(this.pk_finish_timestamp, r6.pk_finish_timestamp) == false) goto L27;
        if (Internal.equals(this.join_team, r6.join_team) == false) goto L27;
        if (Internal.equals(this.win_team, r6.win_team) == false) goto L27;
        if (Internal.equals(this.punish_text, r6.punish_text) == false) goto L27;
        if (Internal.equals(this.teams, r6.teams) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.pk_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.state;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.left_seconds;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.pk_finish_timestamp;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.join_team;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.win_team;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.punish_text;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Teams r24 = this.teams;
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
        r0.pk_id = this.pk_id;
        r0.state = this.state.intValue();
        r0.left_seconds = this.left_seconds.longValue();
        r0.pk_finish_timestamp = this.pk_finish_timestamp.longValue();
        r0.join_team = this.join_team.intValue();
        r0.win_team = this.win_team.intValue();
        r0.punish_text = this.punish_text;
        r0.teams = this.teams;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
