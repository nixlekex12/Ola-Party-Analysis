package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ChatBubble2DExtend extends AndroidMessage<ChatBubble2DExtend, Builder> {
    public static final ProtoAdapter<ChatBubble2DExtend> ADAPTER = null;
    public static final Parcelable.Creator<ChatBubble2DExtend> CREATOR = null;
    public static final ExpireType2D DEFAULT_EXPIRE_TYPE = null;
    public static final Long DEFAULT_HEIGHT = null;
    public static final Long DEFAULT_PRIVILEGE_TYPE = null;
    public static final String DEFAULT_URL_H5 = "";
    public static final Long DEFAULT_WIDTH = null;
    public static final Long DEFAULT_X = null;
    public static final Long DEFAULT_Y = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _expire_type_value;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ExpireType2D#ADAPTER", tag = 2)
    public final ExpireType2D expire_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long height;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long privilege_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String url_h5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long width;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long x;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long y;

    public static final class Builder extends Message.Builder<ChatBubble2DExtend, Builder> {
        private int _expire_type_value;
        public ExpireType2D expire_type;
        public long height;
        public long privilege_type;
        public String url_h5;
        public long width;
        public long x;
        public long y;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._expire_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChatBubble2DExtend build() {
            return new ChatBubble2DExtend(Long.valueOf(this.privilege_type), this.expire_type, this._expire_type_value, this.url_h5, Long.valueOf(this.width), Long.valueOf(this.height), Long.valueOf(this.x), Long.valueOf(this.y), super.buildUnknownFields());
        }

        public Builder expire_type(ExpireType2D r2) {
            this.expire_type = r2;
            if (r2 == ExpireType2D.UNRECOGNIZED) goto L5;
            this._expire_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder height(Long r3) {
            this.height = r3.longValue();
            return this;
        }

        public Builder privilege_type(Long r3) {
            this.privilege_type = r3.longValue();
            return this;
        }

        public Builder url_h5(String r1) {
            this.url_h5 = r1;
            return this;
        }

        public Builder width(Long r3) {
            this.width = r3.longValue();
            return this;
        }

        public Builder x(Long r3) {
            this.x = r3.longValue();
            return this;
        }

        public Builder y(Long r3) {
            this.y = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ChatBubble2DExtend> r0 = ProtoAdapter.newMessageAdapter(ChatBubble2DExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PRIVILEGE_TYPE = 0L;
        DEFAULT_EXPIRE_TYPE = ExpireType2D.ExpireType2DNone;
        DEFAULT_WIDTH = 0L;
        DEFAULT_HEIGHT = 0L;
        DEFAULT_X = 0L;
        DEFAULT_Y = 0L;
    }

    public ChatBubble2DExtend(Long r11, ExpireType2D r12, int r13, String r14, Long r15, Long r16, Long r17, Long r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public ChatBubble2DExtend(Long r2, ExpireType2D r3, int r4, String r5, Long r6, Long r7, Long r8, Long r9, ByteString r10) {
        super(ADAPTER, r10);
        DEFAULT_EXPIRE_TYPE.getValue();
        this.privilege_type = r2;
        this.expire_type = r3;
        this._expire_type_value = r4;
        this.url_h5 = r5;
        this.width = r6;
        this.height = r7;
        this.x = r8;
        this.y = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChatBubble2DExtend) == true) goto L8;
        return false;
    L8:
        ChatBubble2DExtend r6 = (ChatBubble2DExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.privilege_type, r6.privilege_type) == false) goto L27;
        if (Internal.equals(this.expire_type, r6.expire_type) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._expire_type_value), Integer.valueOf(r6._expire_type_value)) == false) goto L27;
        if (Internal.equals(this.url_h5, r6.url_h5) == false) goto L27;
        if (Internal.equals(this.width, r6.width) == false) goto L27;
        if (Internal.equals(this.height, r6.height) == false) goto L27;
        if (Internal.equals(this.x, r6.x) == false) goto L27;
        if (Internal.equals(this.y, r6.y) == false) goto L27;
        return true;
    }

    public final int getExpire_typeValue() {
        return this._expire_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.privilege_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ExpireType2D r6 = this.expire_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._expire_type_value) * 37;
        String r9 = this.url_h5;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.width;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.height;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.x;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.y;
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
        r0.privilege_type = this.privilege_type.longValue();
        r0.expire_type = this.expire_type;
        Builder.access$002(r0, this._expire_type_value);
        r0.url_h5 = this.url_h5;
        r0.width = this.width.longValue();
        r0.height = this.height.longValue();
        r0.x = this.x.longValue();
        r0.y = this.y.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
