package net.ihago.channel.srv.innerpk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Header;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PkNotify extends AndroidMessage<PkNotify, Builder> {
    public static final ProtoAdapter<PkNotify> ADAPTER = null;
    public static final Parcelable.Creator<PkNotify> CREATOR = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.innerpk.ContriShortNotify#ADAPTER", tag = 12)
    public final ContriShortNotify contri_short;

    @WireField(adapter = "net.ihago.channel.srv.innerpk.FinishNotify#ADAPTER", tag = 24)
    public final FinishNotify finish;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.channel.srv.innerpk.PunishNotify#ADAPTER", tag = 23)
    public final PunishNotify punish;

    @WireField(adapter = "net.ihago.channel.srv.innerpk.ReadyNotify#ADAPTER", tag = 20)
    public final ReadyNotify ready;

    @WireField(adapter = "net.ihago.channel.srv.innerpk.ResultNotify#ADAPTER", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final ResultNotify result;

    @WireField(adapter = "net.ihago.channel.srv.innerpk.ScoreNotify#ADAPTER", tag = 11)
    public final ScoreNotify score;

    @WireField(adapter = "net.ihago.channel.srv.innerpk.StartNotify#ADAPTER", tag = 21)
    public final StartNotify start;

    @WireField(adapter = "net.ihago.channel.srv.innerpk.StateAdjustNotify#ADAPTER", tag = 13)
    public final StateAdjustNotify state_adjust;

    @WireField(adapter = "net.ihago.channel.srv.innerpk.TeamsNotify#ADAPTER", tag = 10)
    public final TeamsNotify teams;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 3)
    public final List<Integer> uris;

    public static final class Builder extends Message.Builder<PkNotify, Builder> {
        public ContriShortNotify contri_short;
        public FinishNotify finish;
        public Header header;
        public PunishNotify punish;
        public ReadyNotify ready;
        public ResultNotify result;
        public ScoreNotify score;
        public StartNotify start;
        public StateAdjustNotify state_adjust;
        public TeamsNotify teams;
        public int uri;
        public List<Integer> uris;

        public Builder() {
            this.uris = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PkNotify build() {
            return new PkNotify(this.header, Integer.valueOf(this.uri), this.uris, this.teams, this.score, this.contri_short, this.state_adjust, this.ready, this.start, this.result, this.punish, this.finish, super.buildUnknownFields());
        }

        public Builder contri_short(ContriShortNotify r1) {
            this.contri_short = r1;
            return this;
        }

        public Builder finish(FinishNotify r1) {
            this.finish = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder punish(PunishNotify r1) {
            this.punish = r1;
            return this;
        }

        public Builder ready(ReadyNotify r1) {
            this.ready = r1;
            return this;
        }

        public Builder result(ResultNotify r1) {
            this.result = r1;
            return this;
        }

        public Builder score(ScoreNotify r1) {
            this.score = r1;
            return this;
        }

        public Builder start(StartNotify r1) {
            this.start = r1;
            return this;
        }

        public Builder state_adjust(StateAdjustNotify r1) {
            this.state_adjust = r1;
            return this;
        }

        public Builder teams(TeamsNotify r1) {
            this.teams = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }

        public Builder uris(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.uris = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PkNotify> r0 = ProtoAdapter.newMessageAdapter(PkNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
    }

    public PkNotify(Header r15, Integer r16, List<Integer> r17, TeamsNotify r18, ScoreNotify r19, ContriShortNotify r20, StateAdjustNotify r21, ReadyNotify r22, StartNotify r23, ResultNotify r24, PunishNotify r25, FinishNotify r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public PkNotify(Header r2, Integer r3, List<Integer> r4, TeamsNotify r5, ScoreNotify r6, ContriShortNotify r7, StateAdjustNotify r8, ReadyNotify r9, StartNotify r10, ResultNotify r11, PunishNotify r12, FinishNotify r13, ByteString r14) {
        super(ADAPTER, r14);
        this.header = r2;
        this.uri = r3;
        this.uris = Internal.immutableCopyOf("uris", r4);
        this.teams = r5;
        this.score = r6;
        this.contri_short = r7;
        this.state_adjust = r8;
        this.ready = r9;
        this.start = r10;
        this.result = r11;
        this.punish = r12;
        this.finish = r13;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PkNotify) == true) goto L8;
        return false;
    L8:
        PkNotify r6 = (PkNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L35;
        if (Internal.equals(this.uri, r6.uri) == false) goto L35;
        if (this.uris.equals(r6.uris) == false) goto L35;
        if (Internal.equals(this.teams, r6.teams) == false) goto L35;
        if (Internal.equals(this.score, r6.score) == false) goto L35;
        if (Internal.equals(this.contri_short, r6.contri_short) == false) goto L35;
        if (Internal.equals(this.state_adjust, r6.state_adjust) == false) goto L35;
        if (Internal.equals(this.ready, r6.ready) == false) goto L35;
        if (Internal.equals(this.start, r6.start) == false) goto L35;
        if (Internal.equals(this.result, r6.result) == false) goto L35;
        if (Internal.equals(this.punish, r6.punish) == false) goto L35;
        if (Internal.equals(this.finish, r6.finish) == false) goto L35;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L49;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.uris.hashCode()) * 37;
        TeamsNotify r9 = this.teams;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        ScoreNotify r12 = this.score;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        ContriShortNotify r15 = this.contri_short;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        StateAdjustNotify r18 = this.state_adjust;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        ReadyNotify r21 = this.ready;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        StartNotify r24 = this.start;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        ResultNotify r27 = this.result;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        PunishNotify r30 = this.punish;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        FinishNotify r33 = this.finish;
        if (r33 == null) goto L47;
        r3 = r33.hashCode();
    L47:
        int r34 = r32 + r3;
        this.hashCode = r34;
        return r34;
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
    L49:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.header = this.header;
        r0.uri = this.uri.intValue();
        r0.uris = Internal.copyOf(this.uris);
        r0.teams = this.teams;
        r0.score = this.score;
        r0.contri_short = this.contri_short;
        r0.state_adjust = this.state_adjust;
        r0.ready = this.ready;
        r0.start = this.start;
        r0.result = this.result;
        r0.punish = this.punish;
        r0.finish = this.finish;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
