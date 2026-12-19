package net.ihago.base.tag;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class Topic extends AndroidMessage<Topic, Builder> {
    public static final ProtoAdapter<Topic> ADAPTER = null;
    public static final Parcelable.Creator<Topic> CREATOR = null;
    public static final String DEFAULT_IMAGE = "";
    public static final Integer DEFAULT_STATUS = null;
    public static final String DEFAULT_TEXT = "";
    public static final String DEFAULT_TID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String tid;

    public static final class Builder extends Message.Builder<Topic, Builder> {
        public String image;
        public int status;
        public String text;
        public String tid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Topic build() {
            return new Topic(this.tid, this.text, this.image, Integer.valueOf(this.status), super.buildUnknownFields());
        }

        public Builder image(String r1) {
            this.image = r1;
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder text(String r1) {
            this.text = r1;
            return this;
        }

        public Builder tid(String r1) {
            this.tid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Topic> r0 = ProtoAdapter.newMessageAdapter(Topic.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STATUS = 0;
    }

    public Topic(String r7, String r8, String r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public Topic(String r2, String r3, String r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.tid = r2;
        this.text = r3;
        this.image = r4;
        this.status = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Topic) == true) goto L8;
        return false;
    L8:
        Topic r6 = (Topic) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.tid, r6.tid) == false) goto L19;
        if (Internal.equals(this.text, r6.text) == false) goto L19;
        if (Internal.equals(this.image, r6.image) == false) goto L19;
        if (Internal.equals(this.status, r6.status) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.tid;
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
        String r9 = this.image;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.status;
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
        r0.tid = this.tid;
        r0.text = this.text;
        r0.image = this.image;
        r0.status = this.status.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
