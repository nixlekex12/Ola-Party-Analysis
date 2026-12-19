package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RecFamily extends AndroidMessage<RecFamily, Builder> {
    public static final ProtoAdapter<RecFamily> ADAPTER = null;
    public static final Parcelable.Creator<RecFamily> CREATOR = null;
    public static final String DEFAULT_FAMILY_LITTLE_MEDAL = "";
    public static final String DEFAULT_FID = "";
    public static final String DEFAULT_JUMP_URL = "";
    public static final Long DEFAULT_LV = null;
    public static final String DEFAULT_LV_NAME = "";
    public static final Boolean DEFAULT_NEW_VERSION = null;
    public static final Long DEFAULT_RANK = null;
    public static final Long DEFAULT_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String family_little_medal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String fid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String lv_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean new_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long rank;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long score;

    public static final class Builder extends Message.Builder<RecFamily, Builder> {
        public String family_little_medal;
        public String fid;
        public String jump_url;
        public long lv;
        public String lv_name;
        public boolean new_version;
        public long rank;
        public long score;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RecFamily build() {
            return new RecFamily(this.fid, Long.valueOf(this.rank), Long.valueOf(this.lv), this.lv_name, Long.valueOf(this.score), this.family_little_medal, this.jump_url, Boolean.valueOf(this.new_version), super.buildUnknownFields());
        }

        public Builder family_little_medal(String r1) {
            this.family_little_medal = r1;
            return this;
        }

        public Builder fid(String r1) {
            this.fid = r1;
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder lv(Long r3) {
            this.lv = r3.longValue();
            return this;
        }

        public Builder lv_name(String r1) {
            this.lv_name = r1;
            return this;
        }

        public Builder new_version(Boolean r1) {
            this.new_version = r1.booleanValue();
            return this;
        }

        public Builder rank(Long r3) {
            this.rank = r3.longValue();
            return this;
        }

        public Builder score(Long r3) {
            this.score = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RecFamily> r0 = ProtoAdapter.newMessageAdapter(RecFamily.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RANK = 0L;
        DEFAULT_LV = 0L;
        DEFAULT_SCORE = 0L;
        DEFAULT_NEW_VERSION = Boolean.FALSE;
    }

    public RecFamily(String r11, Long r12, Long r13, String r14, Long r15, String r16, String r17, Boolean r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public RecFamily(String r2, Long r3, Long r4, String r5, Long r6, String r7, String r8, Boolean r9, ByteString r10) {
        super(ADAPTER, r10);
        this.fid = r2;
        this.rank = r3;
        this.lv = r4;
        this.lv_name = r5;
        this.score = r6;
        this.family_little_medal = r7;
        this.jump_url = r8;
        this.new_version = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RecFamily) == true) goto L8;
        return false;
    L8:
        RecFamily r6 = (RecFamily) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.fid, r6.fid) == false) goto L27;
        if (Internal.equals(this.rank, r6.rank) == false) goto L27;
        if (Internal.equals(this.lv, r6.lv) == false) goto L27;
        if (Internal.equals(this.lv_name, r6.lv_name) == false) goto L27;
        if (Internal.equals(this.score, r6.score) == false) goto L27;
        if (Internal.equals(this.family_little_medal, r6.family_little_medal) == false) goto L27;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L27;
        if (Internal.equals(this.new_version, r6.new_version) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.fid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.rank;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.lv;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.lv_name;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.score;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.family_little_medal;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.jump_url;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Boolean r24 = this.new_version;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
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
        r0.fid = this.fid;
        r0.rank = this.rank.longValue();
        r0.lv = this.lv.longValue();
        r0.lv_name = this.lv_name;
        r0.score = this.score.longValue();
        r0.family_little_medal = this.family_little_medal;
        r0.jump_url = this.jump_url;
        r0.new_version = this.new_version.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
