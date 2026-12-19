package net.ihago.channel.srv.roompk;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import java.util.List;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes11.dex */
public final class PkNotify extends AndroidMessage<PkNotify, Builder> {
    public static final ProtoAdapter<PkNotify> ADAPTER = null;
    public static final Parcelable.Creator<PkNotify> CREATOR = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.roompk.AcceptNotify#ADAPTER", tag = 52)
    public final AcceptNotify accept;

    @WireField(adapter = "net.ihago.channel.srv.roompk.AcceptSurrenderNotify#ADAPTER", tag = 61)
    public final AcceptSurrenderNotify accept_surrender;

    @WireField(adapter = "net.ihago.channel.srv.roompk.CancelInviteNotify#ADAPTER", tag = 51)
    public final CancelInviteNotify cancel_invite;

    @WireField(adapter = "net.ihago.channel.srv.roompk.CatchUpNotify#ADAPTER", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final CatchUpNotify catch_up;

    @WireField(adapter = "net.ihago.channel.srv.roompk.CatchUpAdjustNotify#ADAPTER", tag = 14)
    public final CatchUpAdjustNotify catch_up_adjust;

    @WireField(adapter = "net.ihago.channel.srv.roompk.CatchUpFailNotify#ADAPTER", tag = TJ.FLAG_FORCESSE2)
    public final CatchUpFailNotify catch_up_fail;

    @WireField(adapter = "net.ihago.channel.srv.roompk.CatchUpSuccessNotify#ADAPTER", tag = 33)
    public final CatchUpSuccessNotify catch_up_success;

    @WireField(adapter = "net.ihago.channel.srv.roompk.ContriShortNotify#ADAPTER", tag = 12)
    public final ContriShortNotify contri_short;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.channel.srv.roompk.InviteNotify#ADAPTER", tag = 50)
    public final InviteNotify invite;

    @WireField(adapter = "net.ihago.channel.srv.roompk.InviteStatusNotify#ADAPTER", tag = 15)
    public final InviteStatusNotify invite_status;

    @WireField(adapter = "net.ihago.channel.srv.roompk.PunishNotify#ADAPTER", tag = 34)
    public final PunishNotify punish;

    @WireField(adapter = "net.ihago.channel.srv.roompk.ReadyNotify#ADAPTER", tag = AvailableCode.HMS_IS_SPOOF)
    public final ReadyNotify ready;

    @WireField(adapter = "net.ihago.channel.srv.roompk.RejectNotify#ADAPTER", tag = 53)
    public final RejectNotify reject;

    @WireField(adapter = "net.ihago.channel.srv.roompk.RejectSurrenderNotify#ADAPTER", tag = 62)
    public final RejectSurrenderNotify reject_surrender;

    @WireField(adapter = "net.ihago.channel.srv.roompk.ResultNotify#ADAPTER", tag = 35)
    public final ResultNotify result;

    @WireField(adapter = "net.ihago.channel.srv.roompk.ScoreNotify#ADAPTER", tag = 11)
    public final ScoreNotify score;

    @WireField(adapter = "net.ihago.channel.srv.roompk.StartNotify#ADAPTER", tag = 30)
    public final StartNotify start;

    @WireField(adapter = "net.ihago.channel.srv.roompk.StateAdjustNotify#ADAPTER", tag = 13)
    public final StateAdjustNotify state_adjust;

    @WireField(adapter = "net.ihago.channel.srv.roompk.SurrenderNotify#ADAPTER", tag = 60)
    public final SurrenderNotify surrender;

    @WireField(adapter = "net.ihago.channel.srv.roompk.TeamsNotify#ADAPTER", tag = 10)
    public final TeamsNotify teams;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 3)
    public final List<Integer> uris;

    public static final class Builder extends Message.Builder<PkNotify, Builder> {
        public AcceptNotify accept;
        public AcceptSurrenderNotify accept_surrender;
        public CancelInviteNotify cancel_invite;
        public CatchUpNotify catch_up;
        public CatchUpAdjustNotify catch_up_adjust;
        public CatchUpFailNotify catch_up_fail;
        public CatchUpSuccessNotify catch_up_success;
        public ContriShortNotify contri_short;
        public Header header;
        public InviteNotify invite;
        public InviteStatusNotify invite_status;
        public PunishNotify punish;
        public ReadyNotify ready;
        public RejectNotify reject;
        public RejectSurrenderNotify reject_surrender;
        public ResultNotify result;
        public ScoreNotify score;
        public StartNotify start;
        public StateAdjustNotify state_adjust;
        public SurrenderNotify surrender;
        public TeamsNotify teams;
        public int uri;
        public List<Integer> uris;

        public Builder() {
            this.uris = Internal.newMutableList();
        }

        public Builder accept(AcceptNotify r1) {
            this.accept = r1;
            return this;
        }

        public Builder accept_surrender(AcceptSurrenderNotify r1) {
            this.accept_surrender = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PkNotify build() {
            return new PkNotify(this, super.buildUnknownFields());
        }

        public Builder cancel_invite(CancelInviteNotify r1) {
            this.cancel_invite = r1;
            return this;
        }

        public Builder catch_up(CatchUpNotify r1) {
            this.catch_up = r1;
            return this;
        }

        public Builder catch_up_adjust(CatchUpAdjustNotify r1) {
            this.catch_up_adjust = r1;
            return this;
        }

        public Builder catch_up_fail(CatchUpFailNotify r1) {
            this.catch_up_fail = r1;
            return this;
        }

        public Builder catch_up_success(CatchUpSuccessNotify r1) {
            this.catch_up_success = r1;
            return this;
        }

        public Builder contri_short(ContriShortNotify r1) {
            this.contri_short = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder invite(InviteNotify r1) {
            this.invite = r1;
            return this;
        }

        public Builder invite_status(InviteStatusNotify r1) {
            this.invite_status = r1;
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

        public Builder reject(RejectNotify r1) {
            this.reject = r1;
            return this;
        }

        public Builder reject_surrender(RejectSurrenderNotify r1) {
            this.reject_surrender = r1;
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

        public Builder surrender(SurrenderNotify r1) {
            this.surrender = r1;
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

    public PkNotify(Builder r2, ByteString r3) {
        super(ADAPTER, r3);
        this.header = r2.header;
        this.uri = Integer.valueOf(r2.uri);
        this.uris = Internal.immutableCopyOf("uris", r2.uris);
        this.teams = r2.teams;
        this.score = r2.score;
        this.contri_short = r2.contri_short;
        this.state_adjust = r2.state_adjust;
        this.catch_up_adjust = r2.catch_up_adjust;
        this.invite_status = r2.invite_status;
        this.ready = r2.ready;
        this.start = r2.start;
        this.catch_up = r2.catch_up;
        this.catch_up_fail = r2.catch_up_fail;
        this.catch_up_success = r2.catch_up_success;
        this.result = r2.result;
        this.punish = r2.punish;
        this.invite = r2.invite;
        this.cancel_invite = r2.cancel_invite;
        this.accept = r2.accept;
        this.reject = r2.reject;
        this.surrender = r2.surrender;
        this.accept_surrender = r2.accept_surrender;
        this.reject_surrender = r2.reject_surrender;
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
    L57:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L57;
        if (Internal.equals(this.uri, r6.uri) == false) goto L57;
        if (this.uris.equals(r6.uris) == false) goto L57;
        if (Internal.equals(this.teams, r6.teams) == false) goto L57;
        if (Internal.equals(this.score, r6.score) == false) goto L57;
        if (Internal.equals(this.contri_short, r6.contri_short) == false) goto L57;
        if (Internal.equals(this.state_adjust, r6.state_adjust) == false) goto L57;
        if (Internal.equals(this.catch_up_adjust, r6.catch_up_adjust) == false) goto L57;
        if (Internal.equals(this.invite_status, r6.invite_status) == false) goto L57;
        if (Internal.equals(this.ready, r6.ready) == false) goto L57;
        if (Internal.equals(this.start, r6.start) == false) goto L57;
        if (Internal.equals(this.catch_up, r6.catch_up) == false) goto L57;
        if (Internal.equals(this.catch_up_fail, r6.catch_up_fail) == false) goto L57;
        if (Internal.equals(this.catch_up_success, r6.catch_up_success) == false) goto L57;
        if (Internal.equals(this.result, r6.result) == false) goto L57;
        if (Internal.equals(this.punish, r6.punish) == false) goto L57;
        if (Internal.equals(this.invite, r6.invite) == false) goto L57;
        if (Internal.equals(this.cancel_invite, r6.cancel_invite) == false) goto L57;
        if (Internal.equals(this.accept, r6.accept) == false) goto L57;
        if (Internal.equals(this.reject, r6.reject) == false) goto L57;
        if (Internal.equals(this.surrender, r6.surrender) == false) goto L57;
        if (Internal.equals(this.accept_surrender, r6.accept_surrender) == false) goto L57;
        if (Internal.equals(this.reject_surrender, r6.reject_surrender) == false) goto L57;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L93;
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
        CatchUpAdjustNotify r21 = this.catch_up_adjust;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        InviteStatusNotify r24 = this.invite_status;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        ReadyNotify r27 = this.ready;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        StartNotify r30 = this.start;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        CatchUpNotify r33 = this.catch_up;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        CatchUpFailNotify r36 = this.catch_up_fail;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        CatchUpSuccessNotify r39 = this.catch_up_success;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        ResultNotify r42 = this.result;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        PunishNotify r45 = this.punish;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        InviteNotify r48 = this.invite;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        CancelInviteNotify r51 = this.cancel_invite;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        AcceptNotify r54 = this.accept;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        RejectNotify r57 = this.reject;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        SurrenderNotify r60 = this.surrender;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        AcceptSurrenderNotify r63 = this.accept_surrender;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        RejectSurrenderNotify r66 = this.reject_surrender;
        if (r66 == null) goto L91;
        r3 = r66.hashCode();
    L91:
        int r67 = r65 + r3;
        this.hashCode = r67;
        return r67;
    L87:
        r64 = 0;
        goto L88
    L83:
        r61 = 0;
        goto L84
    L79:
        r58 = 0;
        goto L80
    L75:
        r55 = 0;
        goto L76
    L71:
        r52 = 0;
        goto L72
    L67:
        r49 = 0;
        goto L68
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
    L93:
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
        r0.catch_up_adjust = this.catch_up_adjust;
        r0.invite_status = this.invite_status;
        r0.ready = this.ready;
        r0.start = this.start;
        r0.catch_up = this.catch_up;
        r0.catch_up_fail = this.catch_up_fail;
        r0.catch_up_success = this.catch_up_success;
        r0.result = this.result;
        r0.punish = this.punish;
        r0.invite = this.invite;
        r0.cancel_invite = this.cancel_invite;
        r0.accept = this.accept;
        r0.reject = this.reject;
        r0.surrender = this.surrender;
        r0.accept_surrender = this.accept_surrender;
        r0.reject_surrender = this.reject_surrender;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
