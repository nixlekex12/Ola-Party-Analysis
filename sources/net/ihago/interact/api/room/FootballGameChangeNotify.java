package net.ihago.interact.api.room;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FootballGameChangeNotify extends AndroidMessage<FootballGameChangeNotify, Builder> {
    public static final ProtoAdapter<FootballGameChangeNotify> ADAPTER = null;
    public static final Parcelable.Creator<FootballGameChangeNotify> CREATOR = null;
    public static final ChangeType DEFAULT_CH_TYPE = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_GID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _ch_type_value;

    @WireField(adapter = "net.ihago.interact.api.room.ChangeType#ADAPTER", tag = 3)
    public final ChangeType ch_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String gid;

    @WireField(adapter = "net.ihago.interact.api.room.ScoreBoard#ADAPTER", tag = 4)
    public final ScoreBoard score;

    @WireField(adapter = "net.ihago.interact.api.room.BallTeam#ADAPTER", tag = 5)
    public final BallTeam team;

    public static final class Builder extends Message.Builder<FootballGameChangeNotify, Builder> {
        private int _ch_type_value;
        public ChangeType ch_type;
        public String cid;
        public String gid;
        public ScoreBoard score;
        public BallTeam team;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._ch_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FootballGameChangeNotify build() {
            return new FootballGameChangeNotify(this.cid, this.gid, this.ch_type, this._ch_type_value, this.score, this.team, super.buildUnknownFields());
        }

        public Builder ch_type(ChangeType r2) {
            this.ch_type = r2;
            if (r2 == ChangeType.UNRECOGNIZED) goto L5;
            this._ch_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder score(ScoreBoard r1) {
            this.score = r1;
            return this;
        }

        public Builder team(BallTeam r1) {
            this.team = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FootballGameChangeNotify> r0 = ProtoAdapter.newMessageAdapter(FootballGameChangeNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CH_TYPE = ChangeType.ChangeTypeNone;
    }

    public FootballGameChangeNotify(String r9, String r10, ChangeType r11, int r12, ScoreBoard r13, BallTeam r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public FootballGameChangeNotify(String r2, String r3, ChangeType r4, int r5, ScoreBoard r6, BallTeam r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_CH_TYPE.getValue();
        this.cid = r2;
        this.gid = r3;
        this.ch_type = r4;
        this._ch_type_value = r5;
        this.score = r6;
        this.team = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FootballGameChangeNotify) == true) goto L8;
        return false;
    L8:
        FootballGameChangeNotify r6 = (FootballGameChangeNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L23;
        if (Internal.equals(this.gid, r6.gid) == false) goto L23;
        if (Internal.equals(this.ch_type, r6.ch_type) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._ch_type_value), Integer.valueOf(r6._ch_type_value)) == false) goto L23;
        if (Internal.equals(this.score, r6.score) == false) goto L23;
        if (Internal.equals(this.team, r6.team) == false) goto L23;
        return true;
    }

    public final int getCh_typeValue() {
        return this._ch_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.gid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        ChangeType r9 = this.ch_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this._ch_type_value) * 37;
        ScoreBoard r12 = this.score;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        BallTeam r15 = this.team;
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
        r0.cid = this.cid;
        r0.gid = this.gid;
        r0.ch_type = this.ch_type;
        Builder.access$002(r0, this._ch_type_value);
        r0.score = this.score;
        r0.team = this.team;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
