package net.ihago.money.api.matchpoint;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RainNotify extends AndroidMessage<RainNotify, Builder> {
    public static final ProtoAdapter<RainNotify> ADAPTER = null;
    public static final Parcelable.Creator<RainNotify> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final Integer DEFAULT_DURATION = null;
    public static final String DEFAULT_NICK = "";
    public static final String DEFAULT_PK_ID = "";
    public static final Integer DEFAULT_RAIN_TYPE = null;
    public static final String DEFAULT_ROOM_ID = "";
    public static final String DEFAULT_UID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer duration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String pk_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer rain_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String room_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String uid;

    public static final class Builder extends Message.Builder<RainNotify, Builder> {
        public String avatar;
        public int duration;
        public String nick;
        public String pk_id;
        public int rain_type;
        public String room_id;
        public String uid;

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
        public RainNotify build() {
            return new RainNotify(this.room_id, this.pk_id, Integer.valueOf(this.rain_type), Integer.valueOf(this.duration), this.uid, this.avatar, this.nick, super.buildUnknownFields());
        }

        public Builder duration(Integer r1) {
            this.duration = r1.intValue();
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder pk_id(String r1) {
            this.pk_id = r1;
            return this;
        }

        public Builder rain_type(Integer r1) {
            this.rain_type = r1.intValue();
            return this;
        }

        public Builder room_id(String r1) {
            this.room_id = r1;
            return this;
        }

        public Builder uid(String r1) {
            this.uid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RainNotify> r0 = ProtoAdapter.newMessageAdapter(RainNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RAIN_TYPE = 0;
        DEFAULT_DURATION = 0;
    }

    public RainNotify(String r10, String r11, Integer r12, Integer r13, String r14, String r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public RainNotify(String r2, String r3, Integer r4, Integer r5, String r6, String r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.room_id = r2;
        this.pk_id = r3;
        this.rain_type = r4;
        this.duration = r5;
        this.uid = r6;
        this.avatar = r7;
        this.nick = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RainNotify) == true) goto L8;
        return false;
    L8:
        RainNotify r6 = (RainNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L25;
        if (Internal.equals(this.pk_id, r6.pk_id) == false) goto L25;
        if (Internal.equals(this.rain_type, r6.rain_type) == false) goto L25;
        if (Internal.equals(this.duration, r6.duration) == false) goto L25;
        if (Internal.equals(this.uid, r6.uid) == false) goto L25;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L25;
        if (Internal.equals(this.nick, r6.nick) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.room_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.pk_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.rain_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.duration;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.uid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.avatar;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.nick;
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
        r0.room_id = this.room_id;
        r0.pk_id = this.pk_id;
        r0.rain_type = this.rain_type.intValue();
        r0.duration = this.duration.intValue();
        r0.uid = this.uid;
        r0.avatar = this.avatar;
        r0.nick = this.nick;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
