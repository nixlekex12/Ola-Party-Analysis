package net.ihago.room.srv.micup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetTheChanceNotify extends AndroidMessage<GetTheChanceNotify, Builder> {
    public static final ProtoAdapter<GetTheChanceNotify> ADAPTER = null;
    public static final Parcelable.Creator<GetTheChanceNotify> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final Boolean DEFAULT_IS_OVER = null;
    public static final String DEFAULT_NICK = "";
    public static final Integer DEFAULT_ROUND = null;
    public static final Integer DEFAULT_TERM = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean is_over;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer round;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer term;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<GetTheChanceNotify, Builder> {
        public String avatar;
        public boolean is_over;
        public String nick;
        public int round;
        public int term;
        public long uid;

        public Builder() {
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTheChanceNotify build() {
            return new GetTheChanceNotify(Long.valueOf(this.uid), this.nick, this.avatar, Integer.valueOf(this.round), Integer.valueOf(this.term), Boolean.valueOf(this.is_over), super.buildUnknownFields());
        }

        public Builder is_over(Boolean r1) {
            this.is_over = r1.booleanValue();
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder round(Integer r1) {
            this.round = r1.intValue();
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
        ProtoAdapter<GetTheChanceNotify> r0 = ProtoAdapter.newMessageAdapter(GetTheChanceNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_ROUND = 0;
        DEFAULT_TERM = 0;
        DEFAULT_IS_OVER = Boolean.FALSE;
    }

    public GetTheChanceNotify(Long r9, String r10, String r11, Integer r12, Integer r13, Boolean r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetTheChanceNotify(Long r2, String r3, String r4, Integer r5, Integer r6, Boolean r7, ByteString r8) {
        super(ADAPTER, r8);
        this.uid = r2;
        this.nick = r3;
        this.avatar = r4;
        this.round = r5;
        this.term = r6;
        this.is_over = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTheChanceNotify) == true) goto L8;
        return false;
    L8:
        GetTheChanceNotify r6 = (GetTheChanceNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        if (Internal.equals(this.nick, r6.nick) == false) goto L23;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L23;
        if (Internal.equals(this.round, r6.round) == false) goto L23;
        if (Internal.equals(this.term, r6.term) == false) goto L23;
        if (Internal.equals(this.is_over, r6.is_over) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.nick;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.avatar;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.round;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.term;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.is_over;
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
        r0.uid = this.uid.longValue();
        r0.nick = this.nick;
        r0.avatar = this.avatar;
        r0.round = this.round.intValue();
        r0.term = this.term.intValue();
        r0.is_over = this.is_over.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
