package net.ihago.channel.srv.roompk;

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
public final class GetConfigRes extends AndroidMessage<GetConfigRes, Builder> {
    public static final ProtoAdapter<GetConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetConfigRes> CREATOR = null;
    public static final Integer DEFAULT_INVITE_SECONDS = null;
    public static final Integer DEFAULT_MATCH_SECONDS = null;
    public static final Integer DEFAULT_PK_SECONDS = null;
    public static final Integer DEFAULT_SURRENDER_SECONDS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer invite_seconds;

    @WireField(adapter = "net.ihago.channel.srv.roompk.MatchEntry#ADAPTER", tag = 10)
    public final MatchEntry match_entry;

    @WireField(adapter = "net.ihago.channel.srv.roompk.MatchInviteSwitch#ADAPTER", tag = 16)
    public final MatchInviteSwitch match_invite_switch;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 15)
    public final Integer match_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer pk_seconds;

    @WireField(adapter = "net.ihago.channel.srv.roompk.PunishText#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<PunishText> punish_text;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer surrender_seconds;

    public static final class Builder extends Message.Builder<GetConfigRes, Builder> {
        public int invite_seconds;
        public MatchEntry match_entry;
        public MatchInviteSwitch match_invite_switch;
        public int match_seconds;
        public int pk_seconds;
        public List<PunishText> punish_text;
        public Result result;
        public int surrender_seconds;

        public Builder() {
            this.punish_text = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetConfigRes build() {
            return new GetConfigRes(this.result, this.match_entry, this.punish_text, Integer.valueOf(this.invite_seconds), Integer.valueOf(this.pk_seconds), Integer.valueOf(this.surrender_seconds), Integer.valueOf(this.match_seconds), this.match_invite_switch, super.buildUnknownFields());
        }

        public Builder invite_seconds(Integer r1) {
            this.invite_seconds = r1.intValue();
            return this;
        }

        public Builder match_entry(MatchEntry r1) {
            this.match_entry = r1;
            return this;
        }

        public Builder match_invite_switch(MatchInviteSwitch r1) {
            this.match_invite_switch = r1;
            return this;
        }

        public Builder match_seconds(Integer r1) {
            this.match_seconds = r1.intValue();
            return this;
        }

        public Builder pk_seconds(Integer r1) {
            this.pk_seconds = r1.intValue();
            return this;
        }

        public Builder punish_text(List<PunishText> r1) {
            Internal.checkElementsNotNull(r1);
            this.punish_text = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder surrender_seconds(Integer r1) {
            this.surrender_seconds = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_INVITE_SECONDS = 0;
        DEFAULT_PK_SECONDS = 0;
        DEFAULT_SURRENDER_SECONDS = 0;
        DEFAULT_MATCH_SECONDS = 0;
    }

    public GetConfigRes(Result r11, MatchEntry r12, List<PunishText> r13, Integer r14, Integer r15, Integer r16, Integer r17, MatchInviteSwitch r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GetConfigRes(Result r2, MatchEntry r3, List<PunishText> r4, Integer r5, Integer r6, Integer r7, Integer r8, MatchInviteSwitch r9, ByteString r10) {
        super(ADAPTER, r10);
        this.result = r2;
        this.match_entry = r3;
        this.punish_text = Internal.immutableCopyOf("punish_text", r4);
        this.invite_seconds = r5;
        this.pk_seconds = r6;
        this.surrender_seconds = r7;
        this.match_seconds = r8;
        this.match_invite_switch = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetConfigRes) == true) goto L8;
        return false;
    L8:
        GetConfigRes r6 = (GetConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L27;
        if (Internal.equals(this.match_entry, r6.match_entry) == false) goto L27;
        if (this.punish_text.equals(r6.punish_text) == false) goto L27;
        if (Internal.equals(this.invite_seconds, r6.invite_seconds) == false) goto L27;
        if (Internal.equals(this.pk_seconds, r6.pk_seconds) == false) goto L27;
        if (Internal.equals(this.surrender_seconds, r6.surrender_seconds) == false) goto L27;
        if (Internal.equals(this.match_seconds, r6.match_seconds) == false) goto L27;
        if (Internal.equals(this.match_invite_switch, r6.match_invite_switch) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        MatchEntry r6 = this.match_entry;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.punish_text.hashCode()) * 37;
        Integer r9 = this.invite_seconds;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.pk_seconds;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.surrender_seconds;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.match_seconds;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        MatchInviteSwitch r21 = this.match_invite_switch;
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
        r0.result = this.result;
        r0.match_entry = this.match_entry;
        r0.punish_text = Internal.copyOf(this.punish_text);
        r0.invite_seconds = this.invite_seconds.intValue();
        r0.pk_seconds = this.pk_seconds.intValue();
        r0.surrender_seconds = this.surrender_seconds.intValue();
        r0.match_seconds = this.match_seconds.intValue();
        r0.match_invite_switch = this.match_invite_switch;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
