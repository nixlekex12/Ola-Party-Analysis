package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ExtraData extends AndroidMessage<ExtraData, Builder> {
    public static final ProtoAdapter<ExtraData> ADAPTER = null;
    public static final Parcelable.Creator<ExtraData> CREATOR = null;
    public static final Boolean DEFAULT_CHANNEL_TOP_DIGEST = null;
    public static final Boolean DEFAULT_CHANNEL_TOP_POST = null;
    public static final String DEFAULT_IMG_URL = "";
    public static final Boolean DEFAULT_TAG_TOP_DIGEST = null;
    public static final Boolean DEFAULT_TAG_TOP_POST = null;
    public static final String DEFAULT_TEXT = "";
    public static final Boolean DEFAULT_TOP_POST = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean channel_top_digest;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean channel_top_post;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String img_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean tag_top_digest;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean tag_top_post;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean top_post;

    public static final class Builder extends Message.Builder<ExtraData, Builder> {
        public boolean channel_top_digest;
        public boolean channel_top_post;
        public String img_url;
        public boolean tag_top_digest;
        public boolean tag_top_post;
        public String text;
        public boolean top_post;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ExtraData build() {
            return new ExtraData(this.img_url, this.text, Boolean.valueOf(this.top_post), Boolean.valueOf(this.channel_top_post), Boolean.valueOf(this.channel_top_digest), Boolean.valueOf(this.tag_top_post), Boolean.valueOf(this.tag_top_digest), super.buildUnknownFields());
        }

        public Builder channel_top_digest(Boolean r1) {
            this.channel_top_digest = r1.booleanValue();
            return this;
        }

        public Builder channel_top_post(Boolean r1) {
            this.channel_top_post = r1.booleanValue();
            return this;
        }

        public Builder img_url(String r1) {
            this.img_url = r1;
            return this;
        }

        public Builder tag_top_digest(Boolean r1) {
            this.tag_top_digest = r1.booleanValue();
            return this;
        }

        public Builder tag_top_post(Boolean r1) {
            this.tag_top_post = r1.booleanValue();
            return this;
        }

        public Builder text(String r1) {
            this.text = r1;
            return this;
        }

        public Builder top_post(Boolean r1) {
            this.top_post = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ExtraData> r0 = ProtoAdapter.newMessageAdapter(ExtraData.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_TOP_POST = r1;
        DEFAULT_CHANNEL_TOP_POST = r1;
        DEFAULT_CHANNEL_TOP_DIGEST = r1;
        DEFAULT_TAG_TOP_POST = r1;
        DEFAULT_TAG_TOP_DIGEST = r1;
    }

    public ExtraData(String r10, String r11, Boolean r12, Boolean r13, Boolean r14, Boolean r15, Boolean r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public ExtraData(String r2, String r3, Boolean r4, Boolean r5, Boolean r6, Boolean r7, Boolean r8, ByteString r9) {
        super(ADAPTER, r9);
        this.img_url = r2;
        this.text = r3;
        this.top_post = r4;
        this.channel_top_post = r5;
        this.channel_top_digest = r6;
        this.tag_top_post = r7;
        this.tag_top_digest = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ExtraData) == true) goto L8;
        return false;
    L8:
        ExtraData r6 = (ExtraData) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.img_url, r6.img_url) == false) goto L25;
        if (Internal.equals(this.text, r6.text) == false) goto L25;
        if (Internal.equals(this.top_post, r6.top_post) == false) goto L25;
        if (Internal.equals(this.channel_top_post, r6.channel_top_post) == false) goto L25;
        if (Internal.equals(this.channel_top_digest, r6.channel_top_digest) == false) goto L25;
        if (Internal.equals(this.tag_top_post, r6.tag_top_post) == false) goto L25;
        if (Internal.equals(this.tag_top_digest, r6.tag_top_digest) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.img_url;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.text;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.top_post;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.channel_top_post;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.channel_top_digest;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.tag_top_post;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.tag_top_digest;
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
        r0.img_url = this.img_url;
        r0.text = this.text;
        r0.top_post = this.top_post.booleanValue();
        r0.channel_top_post = this.channel_top_post.booleanValue();
        r0.channel_top_digest = this.channel_top_digest.booleanValue();
        r0.tag_top_post = this.tag_top_post.booleanValue();
        r0.tag_top_digest = this.tag_top_digest.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
