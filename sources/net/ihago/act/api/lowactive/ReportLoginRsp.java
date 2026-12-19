package net.ihago.act.api.lowactive;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ReportLoginRsp extends AndroidMessage<ReportLoginRsp, Builder> {
    public static final ProtoAdapter<ReportLoginRsp> ADAPTER = null;
    public static final Parcelable.Creator<ReportLoginRsp> CREATOR = null;
    public static final EStrategy DEFAULT_STRATEGY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _strategy_value;

    @WireField(adapter = "net.ihago.act.api.lowactive.Game#ADAPTER", tag = 3)
    public final Game game;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.act.api.lowactive.Social#ADAPTER", tag = 5)
    public final Social social;

    @WireField(adapter = "net.ihago.act.api.lowactive.EStrategy#ADAPTER", tag = 2)
    public final EStrategy strategy;

    @WireField(adapter = "net.ihago.act.api.lowactive.VoiceRoom#ADAPTER", tag = 4)
    public final VoiceRoom voice_room;

    public static final class Builder extends Message.Builder<ReportLoginRsp, Builder> {
        private int _strategy_value;
        public Game game;
        public Result result;
        public Social social;
        public EStrategy strategy;
        public VoiceRoom voice_room;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._strategy_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReportLoginRsp build() {
            return new ReportLoginRsp(this.result, this.strategy, this._strategy_value, this.game, this.voice_room, this.social, super.buildUnknownFields());
        }

        public Builder game(Game r1) {
            this.game = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder social(Social r1) {
            this.social = r1;
            return this;
        }

        public Builder strategy(EStrategy r2) {
            this.strategy = r2;
            if (r2 == EStrategy.UNRECOGNIZED) goto L5;
            this._strategy_value = r2.getValue();
        L5:
            return this;
        }

        public Builder voice_room(VoiceRoom r1) {
            this.voice_room = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ReportLoginRsp> r0 = ProtoAdapter.newMessageAdapter(ReportLoginRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STRATEGY = EStrategy.EStrategy_Unknown;
    }

    public ReportLoginRsp(Result r9, EStrategy r10, int r11, Game r12, VoiceRoom r13, Social r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public ReportLoginRsp(Result r2, EStrategy r3, int r4, Game r5, VoiceRoom r6, Social r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_STRATEGY.getValue();
        this.result = r2;
        this.strategy = r3;
        this._strategy_value = r4;
        this.game = r5;
        this.voice_room = r6;
        this.social = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReportLoginRsp) == true) goto L8;
        return false;
    L8:
        ReportLoginRsp r6 = (ReportLoginRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.strategy, r6.strategy) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._strategy_value), Integer.valueOf(r6._strategy_value)) == false) goto L23;
        if (Internal.equals(this.game, r6.game) == false) goto L23;
        if (Internal.equals(this.voice_room, r6.voice_room) == false) goto L23;
        if (Internal.equals(this.social, r6.social) == false) goto L23;
        return true;
    }

    public final int getStrategyValue() {
        return this._strategy_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        EStrategy r6 = this.strategy;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._strategy_value) * 37;
        Game r9 = this.game;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        VoiceRoom r12 = this.voice_room;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Social r15 = this.social;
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
        r0.result = this.result;
        r0.strategy = this.strategy;
        Builder.access$002(r0, this._strategy_value);
        r0.game = this.game;
        r0.voice_room = this.voice_room;
        r0.social = this.social;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
