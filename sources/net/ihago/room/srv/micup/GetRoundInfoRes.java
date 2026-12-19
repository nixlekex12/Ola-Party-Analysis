package net.ihago.room.srv.micup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRoundInfoRes extends AndroidMessage<GetRoundInfoRes, Builder> {
    public static final ProtoAdapter<GetRoundInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRoundInfoRes> CREATOR = null;
    public static final Boolean DEFAULT_IS_SUCCESS = null;
    public static final Integer DEFAULT_MAX_ROUND = null;
    public static final Integer DEFAULT_ROUND = null;
    public static final RoundStatus DEFAULT_STATUS = null;
    public static final Integer DEFAULT_TERM = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _status_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 17)
    public final Boolean is_success;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer max_round;

    @WireField(adapter = "net.ihago.room.srv.micup.PlayerInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<PlayerInfo> players;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result res;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer round;

    @WireField(adapter = "net.ihago.room.srv.micup.SongLibTypeInfo#ADAPTER", tag = 18)
    public final SongLibTypeInfo song_lib_type;

    @WireField(adapter = "net.ihago.room.srv.micup.SongInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 15)
    public final List<SongInfo> songs;

    @WireField(adapter = "net.ihago.room.srv.micup.RoundStatus#ADAPTER", tag = 13)
    public final RoundStatus status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer term;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 16)
    public final Long uid;

    public static final class Builder extends Message.Builder<GetRoundInfoRes, Builder> {
        private int _status_value;
        public boolean is_success;
        public int max_round;
        public List<PlayerInfo> players;
        public Result res;
        public int round;
        public SongLibTypeInfo song_lib_type;
        public List<SongInfo> songs;
        public RoundStatus status;
        public int term;
        public long uid;

        public Builder() {
            this.players = Internal.newMutableList();
            this.songs = Internal.newMutableList();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._status_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoundInfoRes build() {
            return new GetRoundInfoRes(this.res, Integer.valueOf(this.round), this.players, Integer.valueOf(this.term), this.status, this._status_value, Integer.valueOf(this.max_round), this.songs, Long.valueOf(this.uid), Boolean.valueOf(this.is_success), this.song_lib_type, super.buildUnknownFields());
        }

        public Builder is_success(Boolean r1) {
            this.is_success = r1.booleanValue();
            return this;
        }

        public Builder max_round(Integer r1) {
            this.max_round = r1.intValue();
            return this;
        }

        public Builder players(List<PlayerInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.players = r1;
            return this;
        }

        public Builder res(Result r1) {
            this.res = r1;
            return this;
        }

        public Builder round(Integer r1) {
            this.round = r1.intValue();
            return this;
        }

        public Builder song_lib_type(SongLibTypeInfo r1) {
            this.song_lib_type = r1;
            return this;
        }

        public Builder songs(List<SongInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.songs = r1;
            return this;
        }

        public Builder status(RoundStatus r2) {
            this.status = r2;
            if (r2 == RoundStatus.UNRECOGNIZED) goto L5;
            this._status_value = r2.getValue();
        L5:
            return this;
        }

        public Builder term(Integer r1) {
            this.term = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoundInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetRoundInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ROUND = 0;
        DEFAULT_TERM = 0;
        DEFAULT_STATUS = RoundStatus.NotStart;
        DEFAULT_MAX_ROUND = 0;
        DEFAULT_UID = 0L;
        DEFAULT_IS_SUCCESS = Boolean.FALSE;
    }

    public GetRoundInfoRes(Result r14, Integer r15, List<PlayerInfo> r16, Integer r17, RoundStatus r18, int r19, Integer r20, List<SongInfo> r21, Long r22, Boolean r23, SongLibTypeInfo r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public GetRoundInfoRes(Result r2, Integer r3, List<PlayerInfo> r4, Integer r5, RoundStatus r6, int r7, Integer r8, List<SongInfo> r9, Long r10, Boolean r11, SongLibTypeInfo r12, ByteString r13) {
        super(ADAPTER, r13);
        this._status_value = DEFAULT_STATUS.getValue();
        this.res = r2;
        this.round = r3;
        this.players = Internal.immutableCopyOf("players", r4);
        this.term = r5;
        this.status = r6;
        this._status_value = r7;
        this.max_round = r8;
        this.songs = Internal.immutableCopyOf("songs", r9);
        this.uid = r10;
        this.is_success = r11;
        this.song_lib_type = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoundInfoRes) == true) goto L8;
        return false;
    L8:
        GetRoundInfoRes r6 = (GetRoundInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.res, r6.res) == false) goto L33;
        if (Internal.equals(this.round, r6.round) == false) goto L33;
        if (this.players.equals(r6.players) == false) goto L33;
        if (Internal.equals(this.term, r6.term) == false) goto L33;
        if (Internal.equals(this.status, r6.status) == false) goto L33;
        if (Internal.equals(Integer.valueOf(this._status_value), Integer.valueOf(r6._status_value)) == false) goto L33;
        if (Internal.equals(this.max_round, r6.max_round) == false) goto L33;
        if (this.songs.equals(r6.songs) == false) goto L33;
        if (Internal.equals(this.uid, r6.uid) == false) goto L33;
        if (Internal.equals(this.is_success, r6.is_success) == false) goto L33;
        if (Internal.equals(this.song_lib_type, r6.song_lib_type) == false) goto L33;
        return true;
    }

    public final int getStatusValue() {
        return this._status_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.res;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.round;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.players.hashCode()) * 37;
        Integer r9 = this.term;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        RoundStatus r12 = this.status;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this._status_value) * 37;
        Integer r15 = this.max_round;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.songs.hashCode()) * 37;
        Long r18 = this.uid;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.is_success;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        SongLibTypeInfo r24 = this.song_lib_type;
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
        r0.res = this.res;
        r0.round = this.round.intValue();
        r0.players = Internal.copyOf(this.players);
        r0.term = this.term.intValue();
        r0.status = this.status;
        Builder.access$002(r0, this._status_value);
        r0.max_round = this.max_round.intValue();
        r0.songs = Internal.copyOf(this.songs);
        r0.uid = this.uid.longValue();
        r0.is_success = this.is_success.booleanValue();
        r0.song_lib_type = this.song_lib_type;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
