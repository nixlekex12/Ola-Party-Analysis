package net.ihago.money.api.chatbubble;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ChatbubbleConf extends AndroidMessage<ChatbubbleConf, Builder> {
    public static final ProtoAdapter<ChatbubbleConf> ADAPTER = null;
    public static final Parcelable.Creator<ChatbubbleConf> CREATOR = null;
    public static final Integer DEFAULT_EXPIRE_TYPE = null;
    public static final Integer DEFAULT_ID = null;
    public static final String DEFAULT_NEW_URL = "";
    public static final Integer DEFAULT_PRIVILEGE_TYPE = null;
    public static final String DEFAULT_URL = "";
    public static final Integer DEFAULT_VALID_SECS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer expire_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String new_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer privilege_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer valid_secs;

    public static final class Builder extends Message.Builder<ChatbubbleConf, Builder> {
        public int expire_type;
        public int id;
        public String new_url;
        public int privilege_type;
        public String url;
        public int valid_secs;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChatbubbleConf build() {
            return new ChatbubbleConf(Integer.valueOf(this.id), Integer.valueOf(this.privilege_type), Integer.valueOf(this.expire_type), Integer.valueOf(this.valid_secs), this.url, this.new_url, super.buildUnknownFields());
        }

        public Builder expire_type(Integer r1) {
            this.expire_type = r1.intValue();
            return this;
        }

        public Builder id(Integer r1) {
            this.id = r1.intValue();
            return this;
        }

        public Builder new_url(String r1) {
            this.new_url = r1;
            return this;
        }

        public Builder privilege_type(Integer r1) {
            this.privilege_type = r1.intValue();
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }

        public Builder valid_secs(Integer r1) {
            this.valid_secs = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ChatbubbleConf> r0 = ProtoAdapter.newMessageAdapter(ChatbubbleConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0;
        DEFAULT_PRIVILEGE_TYPE = 0;
        DEFAULT_EXPIRE_TYPE = 0;
        DEFAULT_VALID_SECS = 0;
    }

    public ChatbubbleConf(Integer r9, Integer r10, Integer r11, Integer r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public ChatbubbleConf(Integer r2, Integer r3, Integer r4, Integer r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.id = r2;
        this.privilege_type = r3;
        this.expire_type = r4;
        this.valid_secs = r5;
        this.url = r6;
        this.new_url = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChatbubbleConf) == true) goto L8;
        return false;
    L8:
        ChatbubbleConf r6 = (ChatbubbleConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L23;
        if (Internal.equals(this.privilege_type, r6.privilege_type) == false) goto L23;
        if (Internal.equals(this.expire_type, r6.expire_type) == false) goto L23;
        if (Internal.equals(this.valid_secs, r6.valid_secs) == false) goto L23;
        if (Internal.equals(this.url, r6.url) == false) goto L23;
        if (Internal.equals(this.new_url, r6.new_url) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.privilege_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.expire_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.valid_secs;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.new_url;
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
        r0.id = this.id.intValue();
        r0.privilege_type = this.privilege_type.intValue();
        r0.expire_type = this.expire_type.intValue();
        r0.valid_secs = this.valid_secs.intValue();
        r0.url = this.url;
        r0.new_url = this.new_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
