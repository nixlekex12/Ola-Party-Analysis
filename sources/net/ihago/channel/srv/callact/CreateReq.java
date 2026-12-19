package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CreateReq extends AndroidMessage<CreateReq, Builder> {
    public static final ProtoAdapter<CreateReq> ADAPTER = null;
    public static final Parcelable.Creator<CreateReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_COVER = "";
    public static final String DEFAULT_DESC = "";
    public static final Long DEFAULT_END_AT = null;
    public static final Boolean DEFAULT_IS_ALLOW_GUEST = null;
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_START_AT = null;
    public static final String DEFAULT_THEME_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.callact.AwardConfig#ADAPTER", label = WireField.Label.REPEATED, tag = 9)
    public final List<AwardConfig> award_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String cover;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long end_at;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean is_allow_guest;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long start_at;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String theme_id;

    public static final class Builder extends Message.Builder<CreateReq, Builder> {
        public List<AwardConfig> award_config;
        public String cid;
        public String cover;
        public String desc;
        public long end_at;
        public boolean is_allow_guest;
        public String name;
        public long start_at;
        public String theme_id;

        public Builder() {
            this.award_config = Internal.newMutableList();
        }

        public Builder award_config(List<AwardConfig> r1) {
            Internal.checkElementsNotNull(r1);
            this.award_config = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CreateReq build() {
            return new CreateReq(this.cid, this.name, this.desc, this.cover, Long.valueOf(this.start_at), Long.valueOf(this.end_at), Boolean.valueOf(this.is_allow_guest), this.theme_id, this.award_config, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder cover(String r1) {
            this.cover = r1;
            return this;
        }

        public Builder desc(String r1) {
            this.desc = r1;
            return this;
        }

        public Builder end_at(Long r3) {
            this.end_at = r3.longValue();
            return this;
        }

        public Builder is_allow_guest(Boolean r1) {
            this.is_allow_guest = r1.booleanValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder start_at(Long r3) {
            this.start_at = r3.longValue();
            return this;
        }

        public Builder theme_id(String r1) {
            this.theme_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CreateReq> r0 = ProtoAdapter.newMessageAdapter(CreateReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_START_AT = 0L;
        DEFAULT_END_AT = 0L;
        DEFAULT_IS_ALLOW_GUEST = Boolean.FALSE;
    }

    public CreateReq(String r12, String r13, String r14, String r15, Long r16, Long r17, Boolean r18, String r19, List<AwardConfig> r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public CreateReq(String r2, String r3, String r4, String r5, Long r6, Long r7, Boolean r8, String r9, List<AwardConfig> r10, ByteString r11) {
        super(ADAPTER, r11);
        this.cid = r2;
        this.name = r3;
        this.desc = r4;
        this.cover = r5;
        this.start_at = r6;
        this.end_at = r7;
        this.is_allow_guest = r8;
        this.theme_id = r9;
        this.award_config = Internal.immutableCopyOf("award_config", r10);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CreateReq) == true) goto L8;
        return false;
    L8:
        CreateReq r6 = (CreateReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L29;
        if (Internal.equals(this.name, r6.name) == false) goto L29;
        if (Internal.equals(this.desc, r6.desc) == false) goto L29;
        if (Internal.equals(this.cover, r6.cover) == false) goto L29;
        if (Internal.equals(this.start_at, r6.start_at) == false) goto L29;
        if (Internal.equals(this.end_at, r6.end_at) == false) goto L29;
        if (Internal.equals(this.is_allow_guest, r6.is_allow_guest) == false) goto L29;
        if (Internal.equals(this.theme_id, r6.theme_id) == false) goto L29;
        if (this.award_config.equals(r6.award_config) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.desc;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.cover;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.start_at;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.end_at;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.is_allow_guest;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.theme_id;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = ((r23 + r3) * 37) + this.award_config.hashCode();
        this.hashCode = r25;
        return r25;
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
    L37:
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
        r0.name = this.name;
        r0.desc = this.desc;
        r0.cover = this.cover;
        r0.start_at = this.start_at.longValue();
        r0.end_at = this.end_at.longValue();
        r0.is_allow_guest = this.is_allow_guest.booleanValue();
        r0.theme_id = this.theme_id;
        r0.award_config = Internal.copyOf(this.award_config);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
