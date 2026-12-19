package net.ihago.act.api.lowactive;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class NotifyFollowGuideMsg extends AndroidMessage<NotifyFollowGuideMsg, Builder> {
    public static final ProtoAdapter<NotifyFollowGuideMsg> ADAPTER = null;
    public static final Parcelable.Creator<NotifyFollowGuideMsg> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_CONTENT_TYPE = null;
    public static final String DEFAULT_FOLLOW_AVATAR = "";
    public static final String DEFAULT_FOLLOW_NAME = "";
    public static final Long DEFAULT_FOLLOW_SEX = null;
    public static final Long DEFAULT_FOLLOW_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long content_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String follow_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String follow_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long follow_sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long follow_uid;

    public static final class Builder extends Message.Builder<NotifyFollowGuideMsg, Builder> {
        public String cid;
        public long content_type;
        public String follow_avatar;
        public String follow_name;
        public long follow_sex;
        public long follow_uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyFollowGuideMsg build() {
            return new NotifyFollowGuideMsg(this.cid, Long.valueOf(this.content_type), Long.valueOf(this.follow_uid), this.follow_name, this.follow_avatar, Long.valueOf(this.follow_sex), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder content_type(Long r3) {
            this.content_type = r3.longValue();
            return this;
        }

        public Builder follow_avatar(String r1) {
            this.follow_avatar = r1;
            return this;
        }

        public Builder follow_name(String r1) {
            this.follow_name = r1;
            return this;
        }

        public Builder follow_sex(Long r3) {
            this.follow_sex = r3.longValue();
            return this;
        }

        public Builder follow_uid(Long r3) {
            this.follow_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyFollowGuideMsg> r0 = ProtoAdapter.newMessageAdapter(NotifyFollowGuideMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CONTENT_TYPE = 0L;
        DEFAULT_FOLLOW_UID = 0L;
        DEFAULT_FOLLOW_SEX = 0L;
    }

    public NotifyFollowGuideMsg(String r9, Long r10, Long r11, String r12, String r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public NotifyFollowGuideMsg(String r2, Long r3, Long r4, String r5, String r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.cid = r2;
        this.content_type = r3;
        this.follow_uid = r4;
        this.follow_name = r5;
        this.follow_avatar = r6;
        this.follow_sex = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyFollowGuideMsg) == true) goto L8;
        return false;
    L8:
        NotifyFollowGuideMsg r6 = (NotifyFollowGuideMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L23;
        if (Internal.equals(this.content_type, r6.content_type) == false) goto L23;
        if (Internal.equals(this.follow_uid, r6.follow_uid) == false) goto L23;
        if (Internal.equals(this.follow_name, r6.follow_name) == false) goto L23;
        if (Internal.equals(this.follow_avatar, r6.follow_avatar) == false) goto L23;
        if (Internal.equals(this.follow_sex, r6.follow_sex) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.content_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.follow_uid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.follow_name;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.follow_avatar;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.follow_sex;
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
        r0.cid = this.cid;
        r0.content_type = this.content_type.longValue();
        r0.follow_uid = this.follow_uid.longValue();
        r0.follow_name = this.follow_name;
        r0.follow_avatar = this.follow_avatar;
        r0.follow_sex = this.follow_sex.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
