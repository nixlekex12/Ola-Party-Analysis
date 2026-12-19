package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ItemTypeTopPullDownEnt extends AndroidMessage<ItemTypeTopPullDownEnt, Builder> {
    public static final ProtoAdapter<ItemTypeTopPullDownEnt> ADAPTER = null;
    public static final Parcelable.Creator<ItemTypeTopPullDownEnt> CREATOR = null;
    public static final String DEFAULT_COVERIMG = "";
    public static final String DEFAULT_COVERVIDEO = "";
    public static final String DEFAULT_GID = "";
    public static final Long DEFAULT_ID = null;
    public static final Long DEFAULT_ITEMUITYPE = null;
    public static final String DEFAULT_JUMPURL = "";
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_NPCOUNT = null;
    public static final String DEFAULT_SQUAREIMG = "";
    public static final Integer DEFAULT_TYPE = null;
    public static final Long DEFAULT_VIDEODUR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String coverImg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String coverVideo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long itemUIType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String jumpUrl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long nPCount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String squareImg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long videoDur;

    public static final class Builder extends Message.Builder<ItemTypeTopPullDownEnt, Builder> {
        public String coverImg;
        public String coverVideo;
        public String gid;
        public long id;
        public long itemUIType;
        public String jumpUrl;
        public long nPCount;
        public String name;
        public String squareImg;
        public int type;
        public long videoDur;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ItemTypeTopPullDownEnt build() {
            return new ItemTypeTopPullDownEnt(Long.valueOf(this.id), this.coverImg, this.coverVideo, this.jumpUrl, Long.valueOf(this.nPCount), this.name, this.squareImg, Long.valueOf(this.itemUIType), Long.valueOf(this.videoDur), this.gid, Integer.valueOf(this.type), super.buildUnknownFields());
        }

        public Builder coverImg(String r1) {
            this.coverImg = r1;
            return this;
        }

        public Builder coverVideo(String r1) {
            this.coverVideo = r1;
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder itemUIType(Long r3) {
            this.itemUIType = r3.longValue();
            return this;
        }

        public Builder jumpUrl(String r1) {
            this.jumpUrl = r1;
            return this;
        }

        public Builder nPCount(Long r3) {
            this.nPCount = r3.longValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder squareImg(String r1) {
            this.squareImg = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }

        public Builder videoDur(Long r3) {
            this.videoDur = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ItemTypeTopPullDownEnt> r0 = ProtoAdapter.newMessageAdapter(ItemTypeTopPullDownEnt.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_NPCOUNT = 0L;
        DEFAULT_ITEMUITYPE = 0L;
        DEFAULT_VIDEODUR = 0L;
        DEFAULT_TYPE = 0;
    }

    public ItemTypeTopPullDownEnt(Long r14, String r15, String r16, String r17, Long r18, String r19, String r20, Long r21, Long r22, String r23, Integer r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public ItemTypeTopPullDownEnt(Long r2, String r3, String r4, String r5, Long r6, String r7, String r8, Long r9, Long r10, String r11, Integer r12, ByteString r13) {
        super(ADAPTER, r13);
        this.id = r2;
        this.coverImg = r3;
        this.coverVideo = r4;
        this.jumpUrl = r5;
        this.nPCount = r6;
        this.name = r7;
        this.squareImg = r8;
        this.itemUIType = r9;
        this.videoDur = r10;
        this.gid = r11;
        this.type = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ItemTypeTopPullDownEnt) == true) goto L8;
        return false;
    L8:
        ItemTypeTopPullDownEnt r6 = (ItemTypeTopPullDownEnt) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L33;
        if (Internal.equals(this.coverImg, r6.coverImg) == false) goto L33;
        if (Internal.equals(this.coverVideo, r6.coverVideo) == false) goto L33;
        if (Internal.equals(this.jumpUrl, r6.jumpUrl) == false) goto L33;
        if (Internal.equals(this.nPCount, r6.nPCount) == false) goto L33;
        if (Internal.equals(this.name, r6.name) == false) goto L33;
        if (Internal.equals(this.squareImg, r6.squareImg) == false) goto L33;
        if (Internal.equals(this.itemUIType, r6.itemUIType) == false) goto L33;
        if (Internal.equals(this.videoDur, r6.videoDur) == false) goto L33;
        if (Internal.equals(this.gid, r6.gid) == false) goto L33;
        if (Internal.equals(this.type, r6.type) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L49;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.coverImg;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.coverVideo;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.jumpUrl;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.nPCount;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.name;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.squareImg;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.itemUIType;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.videoDur;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.gid;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Integer r33 = this.type;
        if (r33 == null) goto L47;
        r3 = r33.hashCode();
    L47:
        int r34 = r32 + r3;
        this.hashCode = r34;
        return r34;
    L43:
        r31 = 0;
        goto L44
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
    L49:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id.longValue();
        r0.coverImg = this.coverImg;
        r0.coverVideo = this.coverVideo;
        r0.jumpUrl = this.jumpUrl;
        r0.nPCount = this.nPCount.longValue();
        r0.name = this.name;
        r0.squareImg = this.squareImg;
        r0.itemUIType = this.itemUIType.longValue();
        r0.videoDur = this.videoDur.longValue();
        r0.gid = this.gid;
        r0.type = this.type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
