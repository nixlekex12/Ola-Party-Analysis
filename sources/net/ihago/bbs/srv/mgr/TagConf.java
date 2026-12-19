package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class TagConf extends AndroidMessage<TagConf, Builder> {
    public static final ProtoAdapter<TagConf> ADAPTER = null;
    public static final Parcelable.Creator<TagConf> CREATOR = null;
    public static final String DEFAULT_GUIDE = "";
    public static final String DEFAULT_GUIDE_ID = "";
    public static final String DEFAULT_GUIDE_IMAGE = "";
    public static final Integer DEFAULT_LIMIT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String guide;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String guide_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String guide_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer limit;

    public static final class Builder extends Message.Builder<TagConf, Builder> {
        public String guide;
        public String guide_id;
        public String guide_image;
        public int limit;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TagConf build() {
            return new TagConf(this.guide, this.guide_id, Integer.valueOf(this.limit), this.guide_image, super.buildUnknownFields());
        }

        public Builder guide(String r1) {
            this.guide = r1;
            return this;
        }

        public Builder guide_id(String r1) {
            this.guide_id = r1;
            return this;
        }

        public Builder guide_image(String r1) {
            this.guide_image = r1;
            return this;
        }

        public Builder limit(Integer r1) {
            this.limit = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TagConf> r0 = ProtoAdapter.newMessageAdapter(TagConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LIMIT = 0;
    }

    public TagConf(String r7, String r8, Integer r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public TagConf(String r2, String r3, Integer r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.guide = r2;
        this.guide_id = r3;
        this.limit = r4;
        this.guide_image = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TagConf) == true) goto L8;
        return false;
    L8:
        TagConf r6 = (TagConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.guide, r6.guide) == false) goto L19;
        if (Internal.equals(this.guide_id, r6.guide_id) == false) goto L19;
        if (Internal.equals(this.limit, r6.limit) == false) goto L19;
        if (Internal.equals(this.guide_image, r6.guide_image) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.guide;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.guide_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.limit;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.guide_image;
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
        r0.guide = this.guide;
        r0.guide_id = this.guide_id;
        r0.limit = this.limit.intValue();
        r0.guide_image = this.guide_image;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
