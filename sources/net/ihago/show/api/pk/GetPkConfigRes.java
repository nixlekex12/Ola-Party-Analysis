package net.ihago.show.api.pk;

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
public final class GetPkConfigRes extends AndroidMessage<GetPkConfigRes, Builder> {
    public static final ProtoAdapter<GetPkConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPkConfigRes> CREATOR = null;
    public static final Long DEFAULT_DURATION = null;
    public static final Boolean DEFAULT_ENABLE_MATCH_INVITE = null;
    public static final Boolean DEFAULT_SHOW_MATCH_INVITE_SWITCH = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long duration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 14)
    public final Boolean enable_match_invite;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 11)
    public final List<String> punish_text;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean show_match_invite_switch;

    @WireField(adapter = "net.ihago.show.api.pk.PkUserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<PkUserInfo> users;

    public static final class Builder extends Message.Builder<GetPkConfigRes, Builder> {
        public long duration;
        public boolean enable_match_invite;
        public List<String> punish_text;
        public Result result;
        public boolean show_match_invite_switch;
        public List<PkUserInfo> users;

        public Builder() {
            this.punish_text = Internal.newMutableList();
            this.users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPkConfigRes build() {
            return new GetPkConfigRes(this.result, Long.valueOf(this.duration), this.punish_text, this.users, Boolean.valueOf(this.show_match_invite_switch), Boolean.valueOf(this.enable_match_invite), super.buildUnknownFields());
        }

        public Builder duration(Long r3) {
            this.duration = r3.longValue();
            return this;
        }

        public Builder enable_match_invite(Boolean r1) {
            this.enable_match_invite = r1.booleanValue();
            return this;
        }

        public Builder punish_text(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.punish_text = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder show_match_invite_switch(Boolean r1) {
            this.show_match_invite_switch = r1.booleanValue();
            return this;
        }

        public Builder users(List<PkUserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPkConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetPkConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DURATION = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_SHOW_MATCH_INVITE_SWITCH = r1;
        DEFAULT_ENABLE_MATCH_INVITE = r1;
    }

    public GetPkConfigRes(Result r9, Long r10, List<String> r11, List<PkUserInfo> r12, Boolean r13, Boolean r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetPkConfigRes(Result r2, Long r3, List<String> r4, List<PkUserInfo> r5, Boolean r6, Boolean r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.duration = r3;
        this.punish_text = Internal.immutableCopyOf("punish_text", r4);
        this.users = Internal.immutableCopyOf("users", r5);
        this.show_match_invite_switch = r6;
        this.enable_match_invite = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPkConfigRes) == true) goto L8;
        return false;
    L8:
        GetPkConfigRes r6 = (GetPkConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.duration, r6.duration) == false) goto L23;
        if (this.punish_text.equals(r6.punish_text) == false) goto L23;
        if (this.users.equals(r6.users) == false) goto L23;
        if (Internal.equals(this.show_match_invite_switch, r6.show_match_invite_switch) == false) goto L23;
        if (Internal.equals(this.enable_match_invite, r6.enable_match_invite) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.duration;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((((r5 + r7) * 37) + this.punish_text.hashCode()) * 37) + this.users.hashCode()) * 37;
        Boolean r9 = this.show_match_invite_switch;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.enable_match_invite;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.duration = this.duration.longValue();
        r0.punish_text = Internal.copyOf(this.punish_text);
        r0.users = Internal.copyOf(this.users);
        r0.show_match_invite_switch = this.show_match_invite_switch.booleanValue();
        r0.enable_match_invite = this.enable_match_invite.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
