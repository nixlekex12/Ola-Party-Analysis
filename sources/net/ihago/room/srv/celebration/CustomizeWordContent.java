package net.ihago.room.srv.celebration;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CustomizeWordContent extends AndroidMessage<CustomizeWordContent, Builder> {
    public static final ProtoAdapter<CustomizeWordContent> ADAPTER = null;
    public static final Parcelable.Creator<CustomizeWordContent> CREATOR = null;
    public static final String DEFAULT_CURRENT_CONTENT = "";
    public static final String DEFAULT_SERIAL = "";
    public static final Long DEFAULT_WORD_MODIFIER_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String current_content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String serial;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long word_modifier_uid;

    public static final class Builder extends Message.Builder<CustomizeWordContent, Builder> {
        public String current_content;
        public String serial;
        public long word_modifier_uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CustomizeWordContent build() {
            return new CustomizeWordContent(this.current_content, this.serial, Long.valueOf(this.word_modifier_uid), super.buildUnknownFields());
        }

        public Builder current_content(String r1) {
            this.current_content = r1;
            return this;
        }

        public Builder serial(String r1) {
            this.serial = r1;
            return this;
        }

        public Builder word_modifier_uid(Long r3) {
            this.word_modifier_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CustomizeWordContent> r0 = ProtoAdapter.newMessageAdapter(CustomizeWordContent.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_WORD_MODIFIER_UID = 0L;
    }

    public CustomizeWordContent(String r2, String r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public CustomizeWordContent(String r2, String r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.current_content = r2;
        this.serial = r3;
        this.word_modifier_uid = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CustomizeWordContent) == true) goto L8;
        return false;
    L8:
        CustomizeWordContent r6 = (CustomizeWordContent) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.current_content, r6.current_content) == false) goto L17;
        if (Internal.equals(this.serial, r6.serial) == false) goto L17;
        if (Internal.equals(this.word_modifier_uid, r6.word_modifier_uid) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.current_content;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.serial;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.word_modifier_uid;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.current_content = this.current_content;
        r0.serial = this.serial;
        r0.word_modifier_uid = this.word_modifier_uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
