package net.ihago.active.api.activity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class SendGiftNotify extends AndroidMessage<SendGiftNotify, Builder> {
    public static final ProtoAdapter<SendGiftNotify> ADAPTER = null;
    public static final Parcelable.Creator<SendGiftNotify> CREATOR = null;
    public static final Platform DEFAULT_IGNORE_PLATFORM = null;
    public static final RecvUserType DEFAULT_RECV_TYPE = null;
    public static final Long DEFAULT_RECV_UID = null;
    public static final String DEFAULT_TOKEN = "";
    public static final GiftType DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _ignore_platform_value;
    private int _recv_type_value;
    private int _type_value;

    @WireField(adapter = "net.ihago.active.api.activity.Platform#ADAPTER", tag = 4)
    public final Platform ignore_platform;

    @WireField(adapter = "net.ihago.active.api.activity.RecvUserType#ADAPTER", tag = 5)
    public final RecvUserType recv_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long recv_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String token;

    @WireField(adapter = "net.ihago.active.api.activity.GiftType#ADAPTER", tag = 1)
    public final GiftType type;

    public static final class Builder extends Message.Builder<SendGiftNotify, Builder> {
        private int _ignore_platform_value;
        private int _recv_type_value;
        private int _type_value;
        public Platform ignore_platform;
        public RecvUserType recv_type;
        public long recv_uid;
        public String token;
        public GiftType type;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._ignore_platform_value = r1;
            return r1;
        }

        static /* synthetic */ int access$202(Builder r0, int r1) {
            r0._recv_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SendGiftNotify build() {
            return new SendGiftNotify(this.type, this._type_value, Long.valueOf(this.recv_uid), this.token, this.ignore_platform, this._ignore_platform_value, this.recv_type, this._recv_type_value, super.buildUnknownFields());
        }

        public Builder ignore_platform(Platform r2) {
            this.ignore_platform = r2;
            if (r2 == Platform.UNRECOGNIZED) goto L5;
            this._ignore_platform_value = r2.getValue();
        L5:
            return this;
        }

        public Builder recv_type(RecvUserType r2) {
            this.recv_type = r2;
            if (r2 == RecvUserType.UNRECOGNIZED) goto L5;
            this._recv_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder recv_uid(Long r3) {
            this.recv_uid = r3.longValue();
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }

        public Builder type(GiftType r2) {
            this.type = r2;
            if (r2 == GiftType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<SendGiftNotify> r0 = ProtoAdapter.newMessageAdapter(SendGiftNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = GiftType.Free;
        DEFAULT_RECV_UID = 0L;
        DEFAULT_IGNORE_PLATFORM = Platform.None;
        DEFAULT_RECV_TYPE = RecvUserType.NoUser;
    }

    public SendGiftNotify(GiftType r11, int r12, Long r13, String r14, Platform r15, int r16, RecvUserType r17, int r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public SendGiftNotify(GiftType r2, int r3, Long r4, String r5, Platform r6, int r7, RecvUserType r8, int r9, ByteString r10) {
        super(ADAPTER, r10);
        this._type_value = DEFAULT_TYPE.getValue();
        this._ignore_platform_value = DEFAULT_IGNORE_PLATFORM.getValue();
        DEFAULT_RECV_TYPE.getValue();
        this.type = r2;
        this._type_value = r3;
        this.recv_uid = r4;
        this.token = r5;
        this.ignore_platform = r6;
        this._ignore_platform_value = r7;
        this.recv_type = r8;
        this._recv_type_value = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendGiftNotify) == true) goto L8;
        return false;
    L8:
        SendGiftNotify r6 = (SendGiftNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L27;
        if (Internal.equals(this.recv_uid, r6.recv_uid) == false) goto L27;
        if (Internal.equals(this.token, r6.token) == false) goto L27;
        if (Internal.equals(this.ignore_platform, r6.ignore_platform) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._ignore_platform_value), Integer.valueOf(r6._ignore_platform_value)) == false) goto L27;
        if (Internal.equals(this.recv_type, r6.recv_type) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._recv_type_value), Integer.valueOf(r6._recv_type_value)) == false) goto L27;
        return true;
    }

    public final int getIgnore_platformValue() {
        return this._ignore_platform_value;
    }

    public final int getRecv_typeValue() {
        return this._recv_type_value;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        GiftType r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._type_value) * 37;
        Long r6 = this.recv_uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.token;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Platform r12 = this.ignore_platform;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this._ignore_platform_value) * 37;
        RecvUserType r15 = this.recv_type;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = ((r14 + r3) * 37) + this._recv_type_value;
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
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.recv_uid = this.recv_uid.longValue();
        r0.token = this.token;
        r0.ignore_platform = this.ignore_platform;
        Builder.access$102(r0, this._ignore_platform_value);
        r0.recv_type = this.recv_type;
        Builder.access$202(r0, this._recv_type_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
