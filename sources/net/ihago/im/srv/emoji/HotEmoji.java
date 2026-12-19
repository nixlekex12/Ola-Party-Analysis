package net.ihago.im.srv.emoji;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class HotEmoji extends AndroidMessage<HotEmoji, Builder> {
    public static final ProtoAdapter<HotEmoji> ADAPTER = null;
    public static final Parcelable.Creator<HotEmoji> CREATOR = null;
    public static final String DEFAULT_CREATETIME = "";
    public static final Long DEFAULT_CREATOR = null;
    public static final String DEFAULT_FAVORID = "";
    public static final Integer DEFAULT_FAVORSIZE = null;
    public static final Integer DEFAULT_HEIGHT = null;
    public static final String DEFAULT_NAME = "";
    public static final Integer DEFAULT_RANK = null;
    public static final Integer DEFAULT_SOURCE = null;
    public static final String DEFAULT_URL = "";
    public static final Integer DEFAULT_WIDTH = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String createTime;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long creator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String favorID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer favorSize;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer height;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer rank;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 11)
    public final List<String> tags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer width;

    public static final class Builder extends Message.Builder<HotEmoji, Builder> {
        public String createTime;
        public long creator;
        public String favorID;
        public int favorSize;
        public int height;
        public String name;
        public int rank;
        public int source;
        public List<String> tags;
        public String url;
        public int width;

        public Builder() {
            this.tags = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public HotEmoji build() {
            return new HotEmoji(this.favorID, Integer.valueOf(this.source), this.url, this.name, Integer.valueOf(this.width), Integer.valueOf(this.height), Integer.valueOf(this.favorSize), Integer.valueOf(this.rank), Long.valueOf(this.creator), this.createTime, this.tags, super.buildUnknownFields());
        }

        public Builder createTime(String r1) {
            this.createTime = r1;
            return this;
        }

        public Builder creator(Long r3) {
            this.creator = r3.longValue();
            return this;
        }

        public Builder favorID(String r1) {
            this.favorID = r1;
            return this;
        }

        public Builder favorSize(Integer r1) {
            this.favorSize = r1.intValue();
            return this;
        }

        public Builder height(Integer r1) {
            this.height = r1.intValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder rank(Integer r1) {
            this.rank = r1.intValue();
            return this;
        }

        public Builder source(Integer r1) {
            this.source = r1.intValue();
            return this;
        }

        public Builder tags(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.tags = r1;
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }

        public Builder width(Integer r1) {
            this.width = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<HotEmoji> r0 = ProtoAdapter.newMessageAdapter(HotEmoji.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SOURCE = 0;
        DEFAULT_WIDTH = 0;
        DEFAULT_HEIGHT = 0;
        DEFAULT_FAVORSIZE = 0;
        DEFAULT_RANK = 0;
        DEFAULT_CREATOR = 0L;
    }

    public HotEmoji(String r14, Integer r15, String r16, String r17, Integer r18, Integer r19, Integer r20, Integer r21, Long r22, String r23, List<String> r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public HotEmoji(String r2, Integer r3, String r4, String r5, Integer r6, Integer r7, Integer r8, Integer r9, Long r10, String r11, List<String> r12, ByteString r13) {
        super(ADAPTER, r13);
        this.favorID = r2;
        this.source = r3;
        this.url = r4;
        this.name = r5;
        this.width = r6;
        this.height = r7;
        this.favorSize = r8;
        this.rank = r9;
        this.creator = r10;
        this.createTime = r11;
        this.tags = Internal.immutableCopyOf("tags", r12);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof HotEmoji) == true) goto L8;
        return false;
    L8:
        HotEmoji r6 = (HotEmoji) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.favorID, r6.favorID) == false) goto L33;
        if (Internal.equals(this.source, r6.source) == false) goto L33;
        if (Internal.equals(this.url, r6.url) == false) goto L33;
        if (Internal.equals(this.name, r6.name) == false) goto L33;
        if (Internal.equals(this.width, r6.width) == false) goto L33;
        if (Internal.equals(this.height, r6.height) == false) goto L33;
        if (Internal.equals(this.favorSize, r6.favorSize) == false) goto L33;
        if (Internal.equals(this.rank, r6.rank) == false) goto L33;
        if (Internal.equals(this.creator, r6.creator) == false) goto L33;
        if (Internal.equals(this.createTime, r6.createTime) == false) goto L33;
        if (this.tags.equals(r6.tags) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.favorID;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.source;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.name;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.width;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.height;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.favorSize;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.rank;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.creator;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.createTime;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = ((r29 + r3) * 37) + this.tags.hashCode();
        this.hashCode = r31;
        return r31;
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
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
    L45:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.favorID = this.favorID;
        r0.source = this.source.intValue();
        r0.url = this.url;
        r0.name = this.name;
        r0.width = this.width.intValue();
        r0.height = this.height.intValue();
        r0.favorSize = this.favorSize.intValue();
        r0.rank = this.rank.intValue();
        r0.creator = this.creator.longValue();
        r0.createTime = this.createTime;
        r0.tags = Internal.copyOf(this.tags);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
