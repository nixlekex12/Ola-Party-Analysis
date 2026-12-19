package net.ihago.bbs.srv.entity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PostSection extends AndroidMessage<PostSection, Builder> {
    public static final ProtoAdapter<PostSection> ADAPTER = null;
    public static final Parcelable.Creator<PostSection> CREATOR = null;
    public static final ByteString DEFAULT_BLUR_THUMB = null;
    public static final String DEFAULT_CONTENT = "";
    public static final String DEFAULT_EXTENTION = "";
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 10)
    public final ByteString blur_thumb;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String extention;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer type;

    public static final class Builder extends Message.Builder<PostSection, Builder> {
        public ByteString blur_thumb;
        public String content;
        public String extention;
        public int type;

        public Builder() {
        }

        public Builder blur_thumb(ByteString r1) {
            this.blur_thumb = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PostSection build() {
            return new PostSection(Integer.valueOf(this.type), this.content, this.extention, this.blur_thumb, super.buildUnknownFields());
        }

        public Builder content(String r1) {
            this.content = r1;
            return this;
        }

        public Builder extention(String r1) {
            this.extention = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PostSection> r0 = ProtoAdapter.newMessageAdapter(PostSection.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
        DEFAULT_BLUR_THUMB = ByteString.EMPTY;
    }

    public PostSection(Integer r7, String r8, String r9, ByteString r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public PostSection(Integer r2, String r3, String r4, ByteString r5, ByteString r6) {
        super(ADAPTER, r6);
        this.type = r2;
        this.content = r3;
        this.extention = r4;
        this.blur_thumb = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PostSection) == true) goto L8;
        return false;
    L8:
        PostSection r6 = (PostSection) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L19;
        if (Internal.equals(this.content, r6.content) == false) goto L19;
        if (Internal.equals(this.extention, r6.extention) == false) goto L19;
        if (Internal.equals(this.blur_thumb, r6.blur_thumb) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.content;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.extention;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        ByteString r12 = this.blur_thumb;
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
        r0.type = this.type.intValue();
        r0.content = this.content;
        r0.extention = this.extention;
        r0.blur_thumb = this.blur_thumb;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
