package net.ihago.channel.srv.roompk;

import android.os.Parcelable;
import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes11.dex */
public final class Status extends AndroidMessage<Status, Builder> {
    public static final ProtoAdapter<Status> ADAPTER = null;
    public static final Parcelable.Creator<Status> CREATOR = null;
    public static final String DEFAULT_CATCH_UP_CID = "";
    public static final String DEFAULT_CATCH_UP_ID = "";
    public static final Long DEFAULT_CATCH_UP_LEFT_SECONDS = null;
    public static final String DEFAULT_CUSTOM_PUNISH_MSG = "";
    public static final Long DEFAULT_DANGER_SEAT = null;
    public static final Boolean DEFAULT_IS_JOIN = null;
    public static final Long DEFAULT_LEFT_SECONDS = null;
    public static final Long DEFAULT_PERCENT = null;
    public static final String DEFAULT_PK_ID = "";
    public static final String DEFAULT_PUNISH_ID = "";
    public static final Integer DEFAULT_STATE = null;
    public static final Long DEFAULT_STATE_LEFT_SECONDS = null;
    public static final Long DEFAULT_STATE_PK_FINISH_TIMESTAMP = null;
    public static final Long DEFAULT_WINNING_STREAK = null;
    public static final String DEFAULT_WIN_CID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 30)
    public final String catch_up_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = TJ.FLAG_FORCESSE2)
    public final String catch_up_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 33)
    public final Long catch_up_left_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String custom_punish_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final Long danger_seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean is_join;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long left_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long percent;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String pk_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String punish_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer state;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long state_left_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long state_pk_finish_timestamp;

    @WireField(adapter = "net.ihago.channel.srv.roompk.Teams#ADAPTER", tag = 3)
    public final Teams teams;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = BuildConfig.VERSION_CODE)
    public final String win_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 41)
    public final Long winning_streak;

    public static final class Builder extends Message.Builder<Status, Builder> {
        public String catch_up_cid;
        public String catch_up_id;
        public long catch_up_left_seconds;
        public String custom_punish_msg;
        public long danger_seat;
        public boolean is_join;
        public long left_seconds;
        public long percent;
        public String pk_id;
        public String punish_id;
        public int state;
        public long state_left_seconds;
        public long state_pk_finish_timestamp;
        public Teams teams;
        public String win_cid;
        public long winning_streak;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Status build() {
            return new Status(this, super.buildUnknownFields());
        }

        public Builder catch_up_cid(String r1) {
            this.catch_up_cid = r1;
            return this;
        }

        public Builder catch_up_id(String r1) {
            this.catch_up_id = r1;
            return this;
        }

        public Builder catch_up_left_seconds(Long r3) {
            this.catch_up_left_seconds = r3.longValue();
            return this;
        }

        public Builder custom_punish_msg(String r1) {
            this.custom_punish_msg = r1;
            return this;
        }

        public Builder danger_seat(Long r3) {
            this.danger_seat = r3.longValue();
            return this;
        }

        public Builder is_join(Boolean r1) {
            this.is_join = r1.booleanValue();
            return this;
        }

        public Builder left_seconds(Long r3) {
            this.left_seconds = r3.longValue();
            return this;
        }

        public Builder percent(Long r3) {
            this.percent = r3.longValue();
            return this;
        }

        public Builder pk_id(String r1) {
            this.pk_id = r1;
            return this;
        }

        public Builder punish_id(String r1) {
            this.punish_id = r1;
            return this;
        }

        public Builder state(Integer r1) {
            this.state = r1.intValue();
            return this;
        }

        public Builder state_left_seconds(Long r3) {
            this.state_left_seconds = r3.longValue();
            return this;
        }

        public Builder state_pk_finish_timestamp(Long r3) {
            this.state_pk_finish_timestamp = r3.longValue();
            return this;
        }

        public Builder teams(Teams r1) {
            this.teams = r1;
            return this;
        }

        public Builder win_cid(String r1) {
            this.win_cid = r1;
            return this;
        }

        public Builder winning_streak(Long r3) {
            this.winning_streak = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Status> r0 = ProtoAdapter.newMessageAdapter(Status.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STATE = 0;
        DEFAULT_LEFT_SECONDS = 0L;
        DEFAULT_STATE_LEFT_SECONDS = 0L;
        DEFAULT_IS_JOIN = Boolean.FALSE;
        DEFAULT_STATE_PK_FINISH_TIMESTAMP = 0L;
        DEFAULT_PERCENT = 0L;
        DEFAULT_DANGER_SEAT = 0L;
        DEFAULT_CATCH_UP_LEFT_SECONDS = 0L;
        DEFAULT_WINNING_STREAK = 0L;
    }

    public Status(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.pk_id = r3.pk_id;
        this.state = Integer.valueOf(r3.state);
        this.teams = r3.teams;
        this.left_seconds = Long.valueOf(r3.left_seconds);
        this.state_left_seconds = Long.valueOf(r3.state_left_seconds);
        this.punish_id = r3.punish_id;
        this.is_join = Boolean.valueOf(r3.is_join);
        this.state_pk_finish_timestamp = Long.valueOf(r3.state_pk_finish_timestamp);
        this.custom_punish_msg = r3.custom_punish_msg;
        this.percent = Long.valueOf(r3.percent);
        this.catch_up_cid = r3.catch_up_cid;
        this.danger_seat = Long.valueOf(r3.danger_seat);
        this.catch_up_id = r3.catch_up_id;
        this.catch_up_left_seconds = Long.valueOf(r3.catch_up_left_seconds);
        this.win_cid = r3.win_cid;
        this.winning_streak = Long.valueOf(r3.winning_streak);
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
    L43:
        return false;
    L11:
        if (Internal.equals(this.pk_id, r6.pk_id) == false) goto L43;
        if (Internal.equals(this.state, r6.state) == false) goto L43;
        if (Internal.equals(this.teams, r6.teams) == false) goto L43;
        if (Internal.equals(this.left_seconds, r6.left_seconds) == false) goto L43;
        if (Internal.equals(this.state_left_seconds, r6.state_left_seconds) == false) goto L43;
        if (Internal.equals(this.punish_id, r6.punish_id) == false) goto L43;
        if (Internal.equals(this.is_join, r6.is_join) == false) goto L43;
        if (Internal.equals(this.state_pk_finish_timestamp, r6.state_pk_finish_timestamp) == false) goto L43;
        if (Internal.equals(this.custom_punish_msg, r6.custom_punish_msg) == false) goto L43;
        if (Internal.equals(this.percent, r6.percent) == false) goto L43;
        if (Internal.equals(this.catch_up_cid, r6.catch_up_cid) == false) goto L43;
        if (Internal.equals(this.danger_seat, r6.danger_seat) == false) goto L43;
        if (Internal.equals(this.catch_up_id, r6.catch_up_id) == false) goto L43;
        if (Internal.equals(this.catch_up_left_seconds, r6.catch_up_left_seconds) == false) goto L43;
        if (Internal.equals(this.win_cid, r6.win_cid) == false) goto L43;
        if (Internal.equals(this.winning_streak, r6.winning_streak) == false) goto L43;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L69;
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
        Teams r9 = this.teams;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.left_seconds;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.state_left_seconds;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.punish_id;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.is_join;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.state_pk_finish_timestamp;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.custom_punish_msg;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.percent;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.catch_up_cid;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.danger_seat;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.catch_up_id;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Long r42 = this.catch_up_left_seconds;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        String r45 = this.win_cid;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Long r48 = this.winning_streak;
        if (r48 == null) goto L67;
        r3 = r48.hashCode();
    L67:
        int r49 = r47 + r3;
        this.hashCode = r49;
        return r49;
    L63:
        r46 = 0;
        goto L64
    L59:
        r43 = 0;
        goto L60
    L55:
        r40 = 0;
        goto L56
    L51:
        r37 = 0;
        goto L52
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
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
    L69:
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
        r0.teams = this.teams;
        r0.left_seconds = this.left_seconds.longValue();
        r0.state_left_seconds = this.state_left_seconds.longValue();
        r0.punish_id = this.punish_id;
        r0.is_join = this.is_join.booleanValue();
        r0.state_pk_finish_timestamp = this.state_pk_finish_timestamp.longValue();
        r0.custom_punish_msg = this.custom_punish_msg;
        r0.percent = this.percent.longValue();
        r0.catch_up_cid = this.catch_up_cid;
        r0.danger_seat = this.danger_seat.longValue();
        r0.catch_up_id = this.catch_up_id;
        r0.catch_up_left_seconds = this.catch_up_left_seconds.longValue();
        r0.win_cid = this.win_cid;
        r0.winning_streak = this.winning_streak.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
